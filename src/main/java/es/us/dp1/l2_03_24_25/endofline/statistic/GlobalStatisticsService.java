package es.us.dp1.l2_03_24_25.endofline.statistic;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchRepository;
import es.us.dp1.l2_03_24_25.endofline.statistic.builder.GlobalStatisticsBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import es.us.dp1.l2_03_24_25.endofline.user.UserRepository;

@Service
public class GlobalStatisticsService {

    MatchRepository matchRepository;
    UserRepository userRepository;
    CardRepository cardRepository;
    GlobalStatisticsBuilderDirector builder;

    @Autowired
    public GlobalStatisticsService(MatchRepository matchRepository, UserRepository userRepository,
            GlobalStatisticsBuilderDirector builder, CardRepository cardRepository) {
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
        this.cardRepository = cardRepository;
        this.builder = builder;
    }

    @Transactional(readOnly = true)
    public GlobalStatistics getGlobalStatistics() {
        Integer totalMatches = ((List<Match>) matchRepository.findAll()).size();
        Integer totalPlayers = ((List<User>) userRepository.findAll()).size();
        Integer totalCards = cardRepository.findAllCardsPlaced().size();

        return builder.getBuilder().withTotalPlayers(totalPlayers)
                .withTotalMatchesPlayed(totalMatches)
                .withMaxMatchesPlayedByPlayer(userRepository.findMaxMatchesPlayedByPlayer())
                .withPlayersThatPlayedMoreMatches(userRepository.findPlayersThatPlayedMoreMatches())
                .withMaxMatchesWonByPlayer(userRepository.findMaxMatchesWonByPlayer())
                .withPlayersThatWonMoreMatches(userRepository.findPlayersThatWonMoreMatches())

                .withAvgNumberOfPlayersInMatch(matchRepository.findAvgNumberOfPlayersInMatch())
                .withAvgNumberOfPlayersInBattleRoyale(matchRepository.findAvgNumberOfPlayersInBattleRoyale())
                .withAvgNumberOfPlayersInCooperative(matchRepository.findAvgNumberOfPlayersInCooperative())

                .withTotalCardsPlacedInGame(totalCards)
                .withMaxCardsPlacedByPlayer(userRepository.findMaxCardsPlacedByPlayer())
                .withPlayersThatPlacedMoreCards(userRepository.findPlayersThatPlacedMoreCards())

                .withTotalPlayTimeByPlayer(userRepository.findTotalPlayTimeByPlayers())
                .withMaxPlayTimeByPlayer(userRepository.findMaxPlayTimeByPlayers())
                .withPlayersThatPlayedMoreTime(userRepository.findPlayersThatPlayedMoreTime())

                .withMinTimeByPlayerInOneMatch(userRepository.findMinTimeByPlayerInOneMatch())
                .withPlayersThatPlayedFaster(userRepository.findPlayersThatPlayedFaster())

                .withRankingOfMorePlayedGames(parserUserList(userRepository.findOrderByMatchesPlayedDesc()))
                .withRankingOfMoreWonGames(parserUserList(userRepository.findOrderByMatchesWonDesc())).build();
    }

    private List<UserDTO> parserUserList(List<User> userList) {
        return userList.stream().map(u -> new UserDTO(u)).collect(Collectors.toList());
    }

}
