package es.us.dp1.l2_03_24_25.endofline.statistic;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchRepository;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import es.us.dp1.l2_03_24_25.endofline.user.UserRepository;

@Service
public class GlobalStatisticsService {

    MatchRepository matchRepository;
    UserRepository userRepository;
    CardRepository cardRepository;

    @Autowired
    public GlobalStatisticsService(MatchRepository matchRepository, UserRepository userRepository, CardRepository cardRepository){
        this.matchRepository=matchRepository;
        this.userRepository=userRepository;
        this.cardRepository=cardRepository;
    }

    @Transactional(readOnly = true)    
    public GlobalStatistics getGlobalStatistics(){
        GlobalStatistics result = new GlobalStatistics();
        Integer totalMatches = ((List<Match>) matchRepository.findAll()).size();
        Integer totalPlayers = ((List<User>) userRepository.findAll()).size();
        result.setTotalPlayers(totalPlayers);
        
        result.setTotalMatchesPlayed(totalMatches);
        result.setMaxMatchesPlayedByPlayer(userRepository.findMaxMatchesPlayedByPlayer());
        result.setPlayersThatPlayedMoreMatches(userRepository.findPlayersThatPlayedMoreMatches());
        result.setMaxMatchesWonByPlayer(userRepository.findMaxMatchesWonByPlayer());
        result.setPlayersThatWonMoreMatches(userRepository.findPlayersThatWonMoreMatches());

        result.setAvgNumberOfPlayersInMatch(matchRepository.findAvgNumberOfPlayersInMatch());
        result.setAvgNumberOfPlayersInBattleRoyale(matchRepository.findAvgNumberOfPlayersInBattleRoyale());
        result.setAvgNumberOfPlayersInCooperative(matchRepository.findAvgNumberOfPlayersInCooperative());

        Integer totalCards = cardRepository.findAllCardsPlaced().size();
        result.setTotalCardsPlacedInGame(totalCards);
        result.setMaxCardsPlacedByPlayer(userRepository.findMaxCardsPlacedByPlayer());
        result.setPlayersThatPlacedMoreCards(userRepository.findPlayersThatPlacedMoreCards());

        result.setTotalPlayTimeByPlayer(userRepository.findTotalPlayTimeByPlayers());
        result.setMaxPlayTimeByPlayer(userRepository.findMaxPlayTimeByPlayers());
        result.setPlayersThatPlayedMoreTime(userRepository.findPlayersThatPlayedMoreTime());

        result.setMinTimeByPlayerInOneMatch(userRepository.findMinTimeByPlayerInOneMatch());
        result.setPlayersThatPlayedFaster(userRepository.findPlayersThatPlayedFaster());

        result.setRankingOfMorePlayedGames(parserUserList(userRepository.findOrderByMatchesPlayedDesc()));
        result.setRankingOfMoreWonGames(parserUserList(userRepository.findOrderByMatchesWonDesc()));

        return result;
    }

    private List<UserDTO> parserUserList(List<User> userList) {
        return userList.stream().map(u -> new UserDTO(u)).collect(Collectors.toList());
    }


}
