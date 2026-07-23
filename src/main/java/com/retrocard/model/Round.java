package com.retrocard.model;

import com.retrocard.model.enums.BattleResult;

public class Round {
    private Card player_one_card;
    private Card player_two_card;
    private BattleResult result;

    public Round(Card player_one_card, Card player_two_card, BattleResult result) {
        this.player_one_card = player_one_card;
        this.player_two_card = player_two_card;
        this.result = result;
    }

    public Card getPlayerOneCard() {
        return player_one_card;
    }

    public void setPlayerOneCard(Card player_one_card) {
        this.player_one_card = player_one_card;
    }

    public Card getPlayerTwoCard() {
        return player_two_card;
    }

    public void setPlayerTwoCard(Card player_two_card) {
        this.player_two_card = player_two_card;
    }

    public BattleResult getResult() {
        return result;
    }

    public void setResult(BattleResult result) {
        this.result = result;
    }
}