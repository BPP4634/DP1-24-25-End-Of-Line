package es.us.dp1.l2_03_24_25.endofline.statistic.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.statistic.GlobalStatistics;

@BuilderPattern.ConcreteBuilder(participants = {GlobalStatistics.class})
public class GlobalStatisticsBuilder extends AbstractGlobalStatisticsBuilder {

    @Override
    public GlobalStatistics build() {
        GlobalStatistics result = new GlobalStatistics();
        result.setTotalPlayers(totalPlayers);
        
        result.setTotalMatchesPlayed(totalMatchesPlayed);
        result.setMaxMatchesPlayedByPlayer(maxMatchesPlayedByPlayer);
        result.setPlayersThatPlayedMoreMatches(playersThatPlayedMoreMatches);
        result.setMaxMatchesWonByPlayer(maxMatchesWonByPlayer);
        result.setPlayersThatWonMoreMatches(playersThatWonMoreMatches);

        result.setAvgNumberOfPlayersInMatch(avgNumberOfPlayersInMatch);
        result.setAvgNumberOfPlayersInBattleRoyale(avgNumberOfPlayersInBattleRoyale);
        result.setAvgNumberOfPlayersInCooperative(avgNumberOfPlayersInCooperative);

        result.setTotalCardsPlacedInGame(totalCardsPlacedInGame);
        result.setMaxCardsPlacedByPlayer(maxCardsPlacedByPlayer);
        result.setPlayersThatPlacedMoreCards(playersThatPlacedMoreCards);

        result.setTotalPlayTimeByPlayer(totalPlayTimeByPlayer);
        result.setMaxPlayTimeByPlayer(maxPlayTimeByPlayer);
        result.setPlayersThatPlayedMoreTime(playersThatPlayedMoreTime);

        result.setMinTimeByPlayerInOneMatch(minTimeByPlayerInOneMatch);
        result.setPlayersThatPlayedFaster(playersThatPlayedFaster);

        result.setRankingOfMorePlayedGames(rankingOfMorePlayedGames);
        result.setRankingOfMoreWonGames(rankingOfMoreWonGames);

        return result;
    }

}
