package es.us.dp1.l2_03_24_25.endofline.match;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidMatchStartException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.LessThanZeroMatch;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.builder.MatchBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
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
    public List<Match> findAll(Pageable pageable) {
        return (List<Match>) matchRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<Match> findAllByFilter(String filter, Pageable pageable) {
        List<Match> matches = new ArrayList<>();
        if (filter == null) {
            return findAll(pageable);
        } else if (filter.equals("active")) {
            return matchRepository.findByEndDateIsNull(pageable);
        } else if (filter.equals("joinable")) {
            return matchRepository.findByStatusEsperando(pageable);
        } else if (filter.equals("watchable")) {
            return matchRepository.findWatchable(pageable);
        } else if (filter.equals("finished")) {
            return matchRepository.findByEndDateIsNotNull(pageable);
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
        Match result = builder.ofType(match.getMode())
                .withName(match.getName())
                .withCreator(creator)
                .withMaxPlayers(match.getMaxPlayers())
                .build();
        result = saveMatch(result);
        return result;
    }

    @Transactional
    public Match addNewPlayer(Match match, User player) {
        Boolean isNotPlaying = findCurrentMatchOfPlayer(player) == null;
        if (isNotPlaying) {
            match.getPlayers().add(player);
        } else {
            throw new MoreThanOneMatchException("No se puede unir al jugador " + player.getUsername());
        }
        return matchRepository.save(match);
    }

    @Transactional
    public void removePlayerFromMatch(Match match, User playerToRemove, User actualPlayer) {
        if (match != null && match.getPlayers().contains(playerToRemove)) {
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
                markLoserFromMatch(match, playerToRemove);
                if (partidaNoPuedeContinuar) {
                    match.setEndDate(Date.from(Instant.now()));
                }
                matchRepository.save(match);
            } else {
                throw new NotTheCreatorException(match.getName(), playerToRemove.getUsername(),
                        actualPlayer.getUsername());
            }
        } else {
            throw new LessThanZeroMatch("No puedes salir de una partida si no estas en ninguna.");
        }
    }

    @Transactional
    public Match startMatch(Match matchToStart, Date actualDate, User actualPlayer) {
        if (matchToStart != null) {
            if (matchToStart.getCreator().equals(actualPlayer)) {
                if (matchToStart.players.size() > 1) {
                    matchToStart.setStartDate(actualDate);
                    List<User> players = new ArrayList<>(matchToStart.getPlayers());
                    cardService.initialCards(matchToStart, players);
                    matchToStart.setRound(1);
                    List<User> matchOrder = userService.orderPlayers(matchToStart, players);
                    matchToStart.setMatchOrder(matchOrder);
                    List<User> playersOrdered = new ArrayList<>(new ArrayList<>(matchOrder));
                    for (User player : playersOrdered) {
                        stateService.saveServiceOfPlayerInMatch(player, matchToStart);
                        cardService.chargeHand(matchToStart, player);
                    }
                    stateService.startTurnOfPlayer(matchToStart, playersOrdered.get(0));
                    Match matchStarted = matchRepository.save(matchToStart);
                    return matchStarted;
                } else {
                    throw new InvalidMatchStartException();
                }
            } else {
                throw new NotTheCreatorException(matchToStart.getName(), actualPlayer.getUsername());
            }
        } else {
            throw new LessThanZeroMatch("No puedes empezar una partida si no estás en ninguna partida");
        }
    }

    @Transactional(readOnly = true)
    public Match findCurrentMatchOfPlayer(User user) {
        Integer userId = user.getId();
        Optional<Match> matchFound = matchRepository.findByPlayersIdAndEndDateIsNull(userId);
        return matchFound.orElse(null);
    }

    @Transactional
    public void checkGameOver(Match match) {
        List<User> players = new ArrayList<>(match.getMatchOrder());
        User playerNow = players.get(match.getTurn());
        State sp = stateService.getTurnOfPlayer(match, playerNow);
        List<Card> allCardsPlaced = cardService.getAllCards(match, true);
        if (sp.getStartTime().isAfter(LocalDateTime.now().plusSeconds(60))) {
            markLoserFromMatch(match, playerNow);
        }
        for (User p : players) {
            Card lastPlacedCard = cardService.getLastCardPlaced(match, p);
            Integer rotationLPC = lastPlacedCard.getRotation();
            Set<Integer> realOutputs = lastPlacedCard.getRawCard().getOutputs().stream().map(e -> (e + rotationLPC) % 4)
                    .collect(Collectors.toSet());
            Set<Integer> impossiblePositions = cardService.getImpossiblePositions(allCardsPlaced, lastPlacedCard,
                    match.getBoardSize(), 1);
            if (impossiblePositions.containsAll(realOutputs)) {
                markLoserFromMatch(match, p);
            }
        }
        players.removeAll(match.getLosers());
        if (players.size() < 2) {
            finishMatch(match, players);
        }
    }

    private void markLoserFromMatch(Match match, User loser) {
        if (match != null && match.getMatchOrder().contains(loser)) {
            List<User> losers = match.getLosers();
            if (!losers.contains(loser)) {
                losers.add(loser);
                match.setLosers(losers);
                loser.setMatchesLost(loser.getMatchesLost() + 1);
                matchRepository.save(match);
            }
        } else {
            throw new LessThanZeroMatch("No puedes perder una partida si no estas en ninguna.");
        }
    }

    @Transactional
    public void finishMatch(Match match, List<User> playersRemaining) {
        if (playersRemaining.size() == 1) {
            User winner = playersRemaining.get(0);
            match.setWinner(winner);
            winner.setMatchesWon(winner.getMatchesWon()+1);
            userService.saveUser(winner);
        }
        match.setEndDate(Date.from(Instant.now()));
        matchRepository.save(match);
    }

    @Transactional
    public void updateNewTurn(Match match) {
        match.setTurn(match.getTurn() + 1);
        List<User> players = match.getMatchOrder();
        Boolean matchIsEnded = false;
        if (match.getTurn() >= players.size()) {
            match.setRound(match.getRound() + 1);
            match.setTurn(0);
            players.removeAll(match.getLosers());
            if (players.size() <= 1) {
                finishMatch(match, players);
                matchIsEnded = true;
            } else {
                match.setMatchOrder(userService.orderPlayers(match, players));
                for (User player : players) {
                    cardService.chargeHand(match, player);
                }
            }
        }
        if (!matchIsEnded) {
            stateService.startTurnOfPlayer(match, players.get(match.getTurn()));
            checkGameOver(match);
            User nextPlayer = players.get(match.getTurn());
            if (match.getLosers().contains(nextPlayer)) {
                updateNewTurn(match);
            }
        }
        matchRepository.save(match);
    }

    @Transactional
    public Match saveMatch(Match match) throws DataAccessException {
        return matchRepository.save(match);
    }

    @Transactional
    public void deleteMatch(Match match) throws DataAccessException {
        matchRepository.delete(match);
    }

}
