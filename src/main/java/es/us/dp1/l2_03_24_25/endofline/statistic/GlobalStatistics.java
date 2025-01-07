package es.us.dp1.l2_03_24_25.endofline.statistic;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GlobalStatistics {

    Integer totalPlayers;

    Integer totalMatchesPlayed;

    Integer maxMatchesPlayedByPlayer;

    List<String> playersThatPlayedMoreMatches;

    Double avgNumberOfPlayersInMatch;

    Double avgNumberOfPlayersInBattleRoyale;

    Double avgNumberOfPlayersInCooperative;

    Integer maxMatchesWonByPlayer;

    List<String> playersThatWonMoreMatches;

    Integer totalCardsPlacedInGame;

    Integer maxCardsPlacedByPlayer;

    List<String> playersThatPlacedMoreCards;

    //In seconds

    Long totalPlayTimeByPlayer;

    Long maxPlayTimeByPlayer;
    
    List<String> playersThatPlayedMoreTime;

    Long minTimeByPlayerInOneMatch;
    
    List<String> playersThatPlayedFaster;

    List<UserDTO> rankingOfMorePlayedGames;

    List<UserDTO> rankingOfMoreWonGames;

    
}
