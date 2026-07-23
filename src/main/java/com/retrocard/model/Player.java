package com.retrocard.model;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String nickname;
    private Profile profile;
    private Deck deck;
    private List<Card> hand;
    private List<Card> won_cards;
    private int score;

    public Player(String nickname, Profile profile, Deck deck) {
        this.nickname = nickname;
        this.profile = profile;
        this.deck = deck;
        this.hand = new ArrayList<>();
        this.won_cards = new ArrayList<>();
        this.score = 0;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public Deck getDeck() {
        return deck;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public List<Card> getHand() {
        return hand;
    }

    public void setHand(List<Card> hand) {
        this.hand = hand;
    }

    public List<Card> getWonCards() {
        return won_cards;
    }

    public void setWonCards(List<Card> won_cards) {
        this.won_cards = won_cards;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
