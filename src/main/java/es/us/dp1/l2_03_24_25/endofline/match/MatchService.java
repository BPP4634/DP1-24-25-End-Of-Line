package es.us.dp1.l2_03_24_25.endofline.match;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.LessThanZeroMatch;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.builder.MatchBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.state.EnergyType;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@Service
public class MatchService {

    MatchRepository matchRepository;

    CardService cardService;

    StateService stateService;

    UserService userService;

    MatchBuilderDirector builder;

    @Autowired
    public MatchService(MatchRepository matchRepository, CardService cardService, StateService stateService,
            MatchBuilderDirector builder, UserService userService) {
        this.matchRepository = matchRepository;
        this.cardService = cardService;
        this.stateService = stateService;
        this.userService = userService;
        this.builder = builder;
    }

    @Transactional(readOnly = true)
    public Page<Match> findAll(Pageable pageable, User user, Integer authorityId) {
        return matchRepository.findAllByAuthority(pageable, user, authorityId);
    }

    @Transactional(readOnly = true)
    public Page<Match> findAllByFilter(String filter, Pageable pageable) {
        User currentUser = userService.findCurrentUser();
        Page<Match> matches = Page.empty(pageable);
        if (filter == null) {
            matches = findAll(pageable, currentUser, currentUser.getAuthority().getId());
        } else if (filter.equals("active")) {
            matches = matchRepository.findByEndDateIsNull(currentUser, pageable, currentUser.getAuthority().getId());
        } else if (filter.equals("joinable")) {
            matches = matchRepository.findByStatusEsperando(currentUser, pageable);
        } else if (filter.equals("invitations")) {
            matches = matchRepository.findInvitations(currentUser, pageable);
        } else if (filter.equals("watchable")) {
            matches = matchRepository.findWatchable(currentUser, pageable, currentUser.getAuthority().getId());
        } else if (filter.equals("finished")) {
            matches = matchRepository.findByEndDateIsNotNull(currentUser, pageable, currentUser.getAuthority().getId());
        }
        return matches;
    }

    @Transactional(readOnly = true)
    public Match findMatchById(Integer id) throws DataAccessException {
        return matchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Match", "ID", id));
    }

    @Transactional(readOnly = true)
    public List<Match> findMatchesOfUser(User user, String filter, Pageable pageable) {
        Integer userId = user.getId();
        List<Match> matches = new ArrayList<>();
        if (filter.equals("created")) {
            matches = matchRepository.findByCreatorIdAndEndDateIsNotNull(userId, pageable);
        } else if (filter.equals("played")) {
            matches = matchRepository.findAllMatchesPlayedByUser(userId, pageable);
        } else if (filter.equals("started")) {
            Match possibleMatch = findCurrentMatchOfPlayer(user);
            if (possibleMatch != null) {
                matches.add(possibleMatch);
            }
        }
        return matches;
    }

    @Transactional
    public Match initializeMatch(CreateMatch match, User creator) {
        List<User> guests = match.getMatchGuests().stream().map(g -> userService.findUserByUsername(g)).toList();
        Match result = builder.getBuilder()
                .withName(match.getName())
                .withCreator(creator)
                .withMaxPlayers(match.getMaxPlayers())
                .withMatchGuests(guests)
                .withMode(match.getMode())
                .build();
        result = saveMatch(result);
        return result;
    }

    @Transactional
    public Match addNewPlayer(Match match, User player) {
        Boolean isNotPlaying = findCurrentMatchOfPlayer(player) == null;
        List<User> matchGuests = match.getMatchGuests();
        if ((isNotPlaying && matchGuests.isEmpty())
                || (isNotPlaying && matchGuests.contains(player))) {
            match.getPlayers().add(player);
        } else {
            throw new MoreThanOneMatchException("No se puede unir al jugador " + player.getUsername());
        }
        return matchRepository.save(match);
    }

    @Transactional
    public void removePlayerFromMatch(Match match, User playerToRemove, User actualPlayer) {
        Boolean playerHasPrivileges = actualPlayer.equals(playerToRemove)
                || match.getCreator().equals(actualPlayer);
        Boolean partidaEmpezada = match.getStatus().equals(MatchStatus.EMPEZADO);
        Boolean partidaNoPuedeContinuar = match.getCreator().equals(playerToRemove);
        if (playerHasPrivileges && !partidaEmpezada) {
            match.getPlayers().remove(playerToRemove);
            matchRepository.save(match);
            if (partidaNoPuedeContinuar) {
                matchRepository.delete(match);
            }
        } else if (actualPlayer.equals(playerToRemove) && partidaEmpezada) {
            markLoserFromMatch(match, playerToRemove, true);
            Boolean matchIsEnded = checkFinishMatch(match, new ArrayList<>(match.getMatchOrder()));
            if (match.getMatchOrder().get(match.getTurn()).equals(playerToRemove) && !matchIsEnded) {
                updateNewTurn(match);
            }
            matchRepository.save(match);
        } else {
            throw new NotTheCreatorException(match.getName(), playerToRemove.getUsername(), actualPlayer.getUsername());
        }
    }

    @Transactional
    public Match startMatch(Match matchToStart) {
        matchToStart.setStartDate(Date.from(Instant.now()));
        List<User> players = new ArrayList<>(matchToStart.getPlayers());
        cardService.initialCards(matchToStart, players);
        matchToStart.setRound(1);
        List<User> matchOrder = userService.orderPlayers(matchToStart, players);
        matchToStart.setMatchOrder(matchOrder);
        List<User> playersOrdered = new ArrayList<>(matchOrder);
        for (User player : playersOrdered) {
            stateService.saveServiceOfPlayerInMatch(player, matchToStart);
            cardService.chargeHand(matchToStart, player);
        }
        stateService.startTurnOfPlayer(matchToStart, playersOrdered.get(0));
        Match matchStarted = matchRepository.save(matchToStart);
        return matchStarted;
    }

    @Transactional(readOnly = true)
    public Match findCurrentMatchOfPlayer(User user) {
        Integer userId = user.getId();
        Optional<Match> matchFound = matchRepository.findByPlayersIdAndNotLosersIdAndEndDateIsNull(userId);
        return matchFound.orElse(null);
    }

    @Transactional
    public void checkTimeHasPassed(Match match) {
        List<User> players = new ArrayList<>(match.getMatchOrder());
        User playerNow = players.get(match.getTurn());
        State sp = stateService.getTurnOfPlayer(match, playerNow);
        LocalDateTime maxTime = sp.getStartTime().plusSeconds(63);
        LocalDateTime realTime = LocalDateTime.now();
        if (realTime.isAfter(maxTime)) {
            markLoserFromMatch(match, playerNow, false);
            checkFinishMatch(match, players);
        }
        if (realTime.isAfter(maxTime.plusSeconds(5))) {
            updateNewTurn(match);
        }
    }

    @Transactional
    public Boolean checkFinishMatch(Match match, List<User> players) {
        players.removeAll(match.getLosers());
        Boolean matchIsEnded=false;
        if (match.getMode().equals(MatchMode.BATTLEROYALE) && players.size() < 2) {
                finishMatch(match, players);
                matchIsEnded=true;
        } else {
            Integer teamsPlaying = players.stream().map(e -> teamOfPlayer(match, e)).distinct().toList().size();
            if (teamsPlaying < 2) {
                finishMatch(match, players);
                matchIsEnded=true;
            }
        }
        return matchIsEnded;
    }

    private String teamOfPlayer(Match match, User player) {
        Double halfOfList = match.getPlayers().size() / 2.;
        return match.getPlayers().indexOf(player) < halfOfList ? "J1" : "J2";
    }

    @Transactional
    public void checkGameOver(Match match, List<Card> placedCards) {
        List<User> players = new ArrayList<>(match.getMatchOrder());
        List<Card> allCardsPlaced = cardService.getAllCards(match, true);
        Integer round = match.getRound();
        for (User player : players) {
            Boolean playerHasPlayed = checkPlayerHasPlayed(player, match);
            Boolean playerHasPossiblePositions = false;
            Boolean playerHasPossiblePositionsUsingReverse = false;
            Boolean playerHasPossiblePositionsUsingJumpTeamMate = false;
            State state = stateService.getTurnOfPlayer(match, player);
            playerHasPossiblePositions = checkPossiblePositions(match, player, allCardsPlaced, state);
            if (state.getEnergy() > 0 && (round >= 3
                    || playerHasPlayed && round == 2)) {
                state.setEnergyType(EnergyType.REVERSE);
                playerHasPossiblePositionsUsingReverse = checkPossiblePositions(match, player,
                        allCardsPlaced, state);
                state.setEnergyType(null);
                if (match.getMode().equals(MatchMode.COOPERATIVE)) {
                    playerHasPossiblePositionsUsingJumpTeamMate = checkPossiblePositionsForCooperative(match, player,
                            allCardsPlaced);
                }
            }
            if ((!playerHasPossiblePositions && round < 2)
                    || (!playerHasPossiblePositions && !playerHasPossiblePositionsUsingReverse)
                    || (!playerHasPossiblePositions && !playerHasPossiblePositionsUsingReverse
                            && !playerHasPossiblePositionsUsingJumpTeamMate
                            && match.getMode().equals(MatchMode.COOPERATIVE))) {
                markLoserFromMatch(match, player, false);
            }
        }
        if (placedCards != null) {
            User playerThatHasPlayedRightNow = players.get(match.getTurn());
            Integer numOfCardsPlacedByPlayer = placedCards.size();
            Integer shouldPlayCards = match.getMaxNumberOfCardsToPlaceByRound();
            State state = stateService.getTurnOfPlayer(match, playerThatHasPlayedRightNow);
            EnergyType energyType = state.getEnergyType();
            if (energyType != null) {
                if (energyType.equals(EnergyType.BRAKE)) {
                    shouldPlayCards--;
                } else if (energyType.equals(EnergyType.ACCELERATION)) {
                    shouldPlayCards++;
                }
            }
            if (numOfCardsPlacedByPlayer < shouldPlayCards) {
                markLoserFromMatch(match, playerThatHasPlayedRightNow, false);
            }
        }

        checkFinishMatch(match, players);
    }

    private Boolean checkPlayerHasPlayed(User player, Match match) {
        List<User> playersThatAlreadyPlayed = new ArrayList<>(match.getMatchOrder()).subList(0, match.getTurn() + 1);
        return playersThatAlreadyPlayed.contains(player);
    }

    private Boolean checkPossiblePositions(Match match, User p, List<Card> allCardsPlaced, State state) {
        Boolean playerHasPossiblePositions = true;
        Boolean ultima = true;
        if (state.getEnergyType()!=null && state.getEnergyType().equals(EnergyType.REVERSE)) {
            ultima = false;
        }
        Card lastPlacedCard = cardService.getLastCardPlaced(match, p, ultima);
        Integer rotationLPC = lastPlacedCard.getRotation();
        Set<Integer> realOutputs = lastPlacedCard.getRawCard().getOutputs().stream().map(e -> (e + rotationLPC) % 4)
                .collect(Collectors.toSet());
        Set<Integer> impossiblePositions = cardService.getImpossiblePositions(allCardsPlaced, lastPlacedCard,
                match.getBoardSize(), 1);
        if (impossiblePositions.containsAll(realOutputs)) {
            playerHasPossiblePositions = false;
        }
        return playerHasPossiblePositions;
    }

    private Boolean checkPossiblePositionsForCooperative(Match match, User p, List<Card> allCardsPlaced) {
        Boolean playerHasPossiblePositionsUsingJumpTeamMate = true;
        Card lastPlacedCard = cardService.getLastCardPlaced(match, p, true);
        List<Card> allCardsPlacedOfSameColor = allCardsPlaced.stream()
                .filter(e -> e.getColor().equals(lastPlacedCard.getColor())).collect(Collectors.toList());
        Integer rotationLPC = lastPlacedCard.getRotation();
        Set<Integer> realOutputs = lastPlacedCard.getRawCard().getOutputs().stream().map(e -> (e + rotationLPC) % 4)
                .collect(Collectors.toSet());
        Integer boardSize = match.getBoardSize();
        Set<Integer> impossiblePositions = cardService.getImpossiblePositionsCooperative(allCardsPlaced,
                allCardsPlacedOfSameColor,
                lastPlacedCard, boardSize);
        if (impossiblePositions.containsAll(realOutputs)) {
            playerHasPossiblePositionsUsingJumpTeamMate = false;
        }
        return playerHasPossiblePositionsUsingJumpTeamMate;
    }

    private void markLoserFromMatch(Match match, User loser, Boolean exited) {
        if (match != null && match.getMatchOrder().contains(loser)) {
            List<User> losers = new ArrayList<>(match.getLosers());
            if (!losers.contains(loser)) {
                losers.add(loser);
                if (match.getMode().equals(MatchMode.COOPERATIVE) && exited) {
                    losers.add(loser);
                }
                match.setLosers(losers);
                matchRepository.save(match);
            }
        } else {
            throw new LessThanZeroMatch("No puedes perder una partida si no estas en ninguna.");
        }
    }

    @Transactional
    public void finishMatch(Match match, List<User> playersRemaining) {
        if (playersRemaining.size() == 1 && match.getMode().equals(MatchMode.BATTLEROYALE)) {
            User winner = playersRemaining.get(0);
            match.getWinners().add(winner);
        } else if (match.getMode().equals(MatchMode.COOPERATIVE) && playersRemaining.size() > 0) {
            match.getWinners().addAll(playersRemaining);
            String teamOfPlayersRemaining = playersRemaining.stream().map(e -> teamOfPlayer(match, e)).findFirst()
                    .get();
            List<User> losers = match.getLosers();
            List<User> exitedPlayers = losers.stream().filter(p -> Collections.frequency(losers, p) > 1).toList();
            losers.removeAll(exitedPlayers);
            List<User> losersOfWinnerTeam = losers.stream().filter(e -> teamOfPlayer(match, e).equals(teamOfPlayersRemaining)).toList();
            match.getWinners().addAll(losersOfWinnerTeam);
        }
        match.setEndDate(Date.from(Instant.now()));
        Long gameDuration = (match.getEndDate().getTime()-match.getStartDate().getTime())/1000;
        for (User player: match.getPlayers()) {
            player.setTotalPlayTime(player.getTotalPlayTime()+gameDuration);
            if (player.getRecordGameTime()==null || gameDuration<player.getRecordGameTime()) {
                player.setRecordGameTime(gameDuration);
            }
            userService.saveUser(player);
        }
        matchRepository.save(match);
    }

    @Transactional
    public Match updateNewTurn(Match match) {
        match.setTurn(match.getTurn() + 1);
        List<User> players = new ArrayList<>(match.getMatchOrder());
        Boolean matchIsEnded = false;
        if (match.getTurn() >= players.size()) {
            match.setRound(match.getRound() + 1);
            match.setTurn(0);
            players.removeAll(match.getLosers());
            matchIsEnded=checkFinishMatch(match, players);
            if (!matchIsEnded) {
                match.setMatchOrder(userService.orderPlayers(match, players));
                for (User player : players) {
                    cardService.chargeHand(match, player);
                }
            }
        }
        if (!matchIsEnded) {
            List<User> playersOrder = match.getMatchOrder();
            User nextPlayer = playersOrder.get(match.getTurn());
            if (match.getLosers().contains(nextPlayer)) {
                updateNewTurn(match);
            } else {
                stateService.startTurnOfPlayer(match, nextPlayer);
            }
        }
        matchRepository.save(match);
        return match;
    }

    @Transactional
    public Match saveMatch(Match match) throws DataAccessException {
        return matchRepository.save(match);
    }

    @Transactional
    public void deleteMatch(Match match) throws DataAccessException {
        matchRepository.delete(match);
    }

    @Transactional
    public void checkUserCanBeInMatch(Match match, User user) {
        List<User> players = match.getPlayers();
        Boolean userIsFriendsOfAllPlayers = players.stream().allMatch(p -> p.getFriends().contains(user));
        if (((!match.getMatchGuests().isEmpty() && (!match.getMatchGuests().contains(user) || user.hasAuthority("ADMIN")))
                || (match.getMatchGuests().isEmpty() && !userIsFriendsOfAllPlayers))
                && !match.getPlayers().contains(user)) {

            throw new AccessDeniedException();
        }

    }
}
