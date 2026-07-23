package com.retrocard.model;

import java.util.UUID;

public class Profile {
    private UUID id;
    private String nickname;
    private Progression progression;
    private Statistics statistics;
    private Deck current_deck;
    private Inventory inventory;

    public Profile(UUID id, String nickname, Progression progression,
                Statistics statistics, Deck current_deck, Inventory inventory) {
        this.id = id;
        this.nickname = nickname;
        this.progression = progression;
        this.statistics = statistics;
        this.current_deck = current_deck;
        this.inventory = inventory;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Progression getProgression() {
        return progression;
    }

    public void setProgression(Progression progression) {
        this.progression = progression;
    }

    public Statistics getStatistics() {
        return statistics;
    }

    public void setStatistics(Statistics statistics) {
        this.statistics = statistics;
    }

    public Deck getCurrent_deck() {
        return current_deck;
    }

    public void setCurrent_deck(Deck current_deck) {
        this.current_deck = current_deck;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
