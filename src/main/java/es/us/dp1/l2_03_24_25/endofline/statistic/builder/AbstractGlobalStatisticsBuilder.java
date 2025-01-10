package es.us.dp1.l2_03_24_25.endofline.statistic.builder;

import java.util.ArrayList;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;

public abstract class AbstractGlobalStatisticsBuilder implements InterfaceGlobalStatisticsBuilder {

    protected Integer totalPlayers;

    protected Integer totalMatchesPlayed;

    protected Integer maxMatchesPlayedByPlayer;

    protected List<String> playersThatPlayedMoreMatches;

    protected Double avgNumberOfPlayersInMatch;

    protected Double avgNumberOfPlayersInBattleRoyale;

    protected Double avgNumberOfPlayersInCooperative;

    protected Integer maxMatchesWonByPlayer;

    protected List<String> playersThatWonMoreMatches;

    protected Integer totalCardsPlacedInGame;

    protected Integer maxCardsPlacedByPlayer;

    protected List<String> playersThatPlacedMoreCards;

    protected Long totalPlayTimeByPlayer;

    protected Long maxPlayTimeByPlayer;

    protected List<String> playersThatPlayedMoreTime;

    protected Long minTimeByPlayerInOneMatch;

    protected List<String> playersThatPlayedFaster;

    protected List<UserDTO> rankingOfMorePlayedGames;

    protected List<UserDTO> rankingOfMoreWonGames;

    @Override
    public InterfaceGlobalStatisticsBuilder withTotalPlayers(Integer totalPlayers) {
        this.totalPlayers = totalPlayers;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withTotalMatchesPlayed(Integer totalMatchesPlayed) {
        this.totalMatchesPlayed = totalMatchesPlayed;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withMaxMatchesPlayedByPlayer(Integer maxMatchesPlayedByPlayer) {
        this.maxMatchesPlayedByPlayer = maxMatchesPlayedByPlayer;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withPlayersThatPlayedMoreMatches(
            List<String> playersThatPlayedMoreMatches) {
        this.playersThatPlayedMoreMatches = new ArrayList<>(playersThatPlayedMoreMatches);
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInMatch(Double avgNumberOfPlayersInMatch) {
        this.avgNumberOfPlayersInMatch = avgNumberOfPlayersInMatch;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInBattleRoyale(
            Double avgNumberOfPlayersInBattleRoyale) {
        this.avgNumberOfPlayersInBattleRoyale = avgNumberOfPlayersInBattleRoyale;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withAvgNumberOfPlayersInCooperative(
            Double avgNumberOfPlayersInCooperative) {
        this.avgNumberOfPlayersInCooperative = avgNumberOfPlayersInCooperative;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withMaxMatchesWonByPlayer(Integer maxMatchesWonByPlayer) {
        this.maxMatchesWonByPlayer = maxMatchesWonByPlayer;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withPlayersThatWonMoreMatches(List<String> playersThatWonMoreMatches) {
        this.playersThatWonMoreMatches = new ArrayList<>(playersThatWonMoreMatches);
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withTotalCardsPlacedInGame(Integer totalCardsPlacedInGame) {
        this.totalCardsPlacedInGame = totalCardsPlacedInGame;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withMaxCardsPlacedByPlayer(Integer maxCardsPlacedByPlayer) {
        this.maxCardsPlacedByPlayer = maxCardsPlacedByPlayer;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withPlayersThatPlacedMoreCards(List<String> playersThatPlacedMoreCards) {
        this.playersThatPlacedMoreCards = new ArrayList<>(playersThatPlacedMoreCards);
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withTotalPlayTimeByPlayer(Long totalPlayTimeByPlayer) {
        this.totalPlayTimeByPlayer = totalPlayTimeByPlayer;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withMaxPlayTimeByPlayer(Long maxPlayTimeByPlayer) {
        this.maxPlayTimeByPlayer = maxPlayTimeByPlayer;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withPlayersThatPlayedMoreTime(List<String> playersThatPlayedMoreTime) {
        this.playersThatPlayedMoreTime = new ArrayList<>(playersThatPlayedMoreTime);
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withMinTimeByPlayerInOneMatch(Long minTimeByPlayerInOneMatch) {
        this.minTimeByPlayerInOneMatch = minTimeByPlayerInOneMatch;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withPlayersThatPlayedFaster(List<String> playersThatPlayedFaster) {
        this.playersThatPlayedFaster = playersThatPlayedFaster;
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withRankingOfMorePlayedGames(List<UserDTO> rankingOfMorePlayedGames) {
        this.rankingOfMorePlayedGames = new ArrayList<>(rankingOfMorePlayedGames);
        return this;
    }

    @Override
    public InterfaceGlobalStatisticsBuilder withRankingOfMoreWonGames(List<UserDTO> rankingOfMoreWonGames) {
        this.rankingOfMoreWonGames = new ArrayList<>(rankingOfMoreWonGames);
        return this;
    }

}
