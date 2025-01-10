package es.us.dp1.l2_03_24_25.endofline.statistic.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.statistic.GlobalStatistics;
import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;

@BuilderPattern.Builder
public interface InterfaceGlobalStatisticsBuilder {

    InterfaceGlobalStatisticsBuilder withTotalPlayers(Integer totalPlayers);

    InterfaceGlobalStatisticsBuilder withTotalMatchesPlayed(Integer totalMatchesPlayed);

    InterfaceGlobalStatisticsBuilder withMaxMatchesPlayedByPlayer(Integer maxMatchesPlayedByPlayer);

    InterfaceGlobalStatisticsBuilder withPlayersThatPlayedMoreMatches(List<String> playersThatPlayedMoreMatches);

    InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInMatch(Double avgNumberOfPlayersInMatch);

    InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInBattleRoyale(Double avgNumberOfPlayersInBattleRoyale);

    InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInCooperative(Double avgNumberOfPlayersInCooperative);

    InterfaceGlobalStatisticsBuilder withMaxMatchesWonByPlayer(Integer maxMatchesWonByPlayer);

    InterfaceGlobalStatisticsBuilder withPlayersThatWonMoreMatches(List<String> playersThatWonMoreMatches);

    InterfaceGlobalStatisticsBuilder withTotalCardsPlacedInGame(Integer totalCardsPlacedInGame);

    InterfaceGlobalStatisticsBuilder withMaxCardsPlacedByPlayer(Integer maxCardsPlacedByPlayer);

    InterfaceGlobalStatisticsBuilder withPlayersThatPlacedMoreCards(List<String> playersThatPlacedMoreCards);

    InterfaceGlobalStatisticsBuilder withTotalPlayTimeByPlayer(Long totalPlayTimeByPlayer);

    InterfaceGlobalStatisticsBuilder withMaxPlayTimeByPlayer(Long maxPlayTimeByPlayer);

    InterfaceGlobalStatisticsBuilder withPlayersThatPlayedMoreTime(List<String> playersThatPlayedMoreTime);

    InterfaceGlobalStatisticsBuilder withMinTimeByPlayerInOneMatch(Long minTimeByPlayerInOneMatch);

    InterfaceGlobalStatisticsBuilder withPlayersThatPlayedFaster(List<String> playersThatPlayedFaster);

    InterfaceGlobalStatisticsBuilder withRankingOfMorePlayedGames(List<UserDTO> rankingOfMorePlayedGames);

    InterfaceGlobalStatisticsBuilder withRankingOfMoreWonGames(List<UserDTO> rankingOfMoreWonGames);

    GlobalStatistics build();

}
