package com.retrocard.model;

import com.retrocard.model.enums.BattleResult;
import com.retrocard.model.enums.Difficulty;
import com.retrocard.model.enums.MatchType;

public class Battle {
    private Player player_one;
    private Player player_two;
    private MatchType match_type;
    private Difficulty difficulty;
    private Player current_turn;
    private int current_round;
    private BattleResult battle_result;

    public Battle(Player player_one, Player player_two, MatchType match_type, Difficulty difficulty) {
        this.player_one = player_one;
        this.player_two = player_two;
        this.match_type = match_type;
        this.difficulty = difficulty;
        this.current_turn = player_one;
        this.current_round = 1;
        this.battle_result = null;
    }

    public Player getPlayerOne() {
        return player_one;
    }

    public void setPlayerOne(Player player_one) {
        this.player_one = player_one;
    }
    
    public Player getPlayerTwo() {
        return player_two;
    }

    public void setPlayerTwo(Player player_two) {
        this.player_two = player_two;
    }

    public MatchType getMatchType() {
        return match_type;
    }

    public void setMatchType(MatchType match_type) {
        this.match_type = match_type;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Player getCurrentTurn() {
        return current_turn;
    }

    public void setCurrentTurn(Player current_turn) {
        this.current_turn = current_turn;
    }

    public int getCurrentRound() {
        return current_round;
    }

    public void nextRound() {
        this.current_round++;
    }

    public BattleResult getBattleResult() {
        return battle_result;
    }

    public void setBattleResult(BattleResult battle_result) {
        this.battle_result = battle_result;
    }
}
