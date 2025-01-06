package es.us.dp1.l2_03_24_25.endofline.statistic;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GlobalStatistics {

    Integer totalMatchesPlayed;

    Integer avgMatchesPlayedByPlayer;

    Integer maxMatchesPlayedByPlayer;

    List<String> playersThatPlayedMoreMatches;

    //Integer minMatchesPlayedByPlayer;

    //String playerThatPlayedLessMatches;

    Integer avgNumberOfPlayersInMatch;

    Integer avgNumberOfPlayersInBattleRoyale;

    Integer avgNumberOfPlayersInCooperative;

    Integer maxMatchesWonByPlayer;

    List<String> playersThatWonMoreMatches;

    Integer totalCardsPlacedInGame;

    Integer avgCardsPlaced;

    Integer maxCardsPlacedByPlayer;

    List<String> playersThatPlacedMoreCards;

    //In seconds
    Integer totalPlayTime;

    Integer totalPlayTimeByPlayer;

    Integer avgPlayTimeByPlayer;

    Integer maxPlayTimeByPlayer;
    
    List<String> playersThatPlayedMoreTime;

    //Integer minPlayTimeByPlayer;

    //String playerThatPlayedLessTime;

    Integer minTimeByPlayerInOneMatch;
    
    List<String> playersThatPlayedFaster;

    Integer maxTimeByPlayerInOneMatch;
    
    List<String> playersThatPlayedSlower;




    
}
