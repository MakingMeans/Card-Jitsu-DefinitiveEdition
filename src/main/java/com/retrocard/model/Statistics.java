package com.retrocard.model;

public class Statistics {
    private int victories;
    private int defeats;
    private int highest_winning_streak;
    private int current_winning_streak;
    private int battles_against_players;
    private int battles_against_machine;
    private int cards_unlocked;
    private int cosmetics_unlocked;
    private int playtime_seconds;

    public Statistics(int victories, int defeats, int highest_winning_streak, int current_winning_streak,
                      int battles_against_players, int battles_against_machine, int cards_unlocked,
                      int cosmetics_unlocked, int playtime_seconds) {
        this.victories = victories;
        this.defeats = defeats;
        this.highest_winning_streak = highest_winning_streak;
        this.current_winning_streak = current_winning_streak;
        this.battles_against_players = battles_against_players;
        this.battles_against_machine = battles_against_machine;
        this.cards_unlocked = cards_unlocked;
        this.cosmetics_unlocked = cosmetics_unlocked;
        this.playtime_seconds = playtime_seconds;
    }

    public int getVictories() {
        return victories;
    }

    public void setVictories(int victories) {
        this.victories = victories;
    }

    public int getDefeats() {
        return defeats;
    }

    public void setDefeats(int defeats) {
        this.defeats = defeats;
    }

    public int getHighestWinningStreak() {
        return highest_winning_streak;
    }

    public void setHighestWinningStreak(int highest_winning_streak) {
        this.highest_winning_streak = highest_winning_streak;
    }

    public int getCurrentWinningStreak() {
        return current_winning_streak;
    }

    public void setCurrentWinningStreak(int current_winning_streak) {
        this.current_winning_streak = current_winning_streak;
    }

    public int getBattlesAgainstPlayers() {
        return battles_against_players;
    }

    public void setBattlesAgainstPlayers(int battles_against_players) {
        this.battles_against_players = battles_against_players;
    }

    public int getBattlesAgainstMachine() {
        return battles_against_machine;
    }

    public void setBattlesAgainstMachine(int battles_against_machine) {
        this.battles_against_machine = battles_against_machine;
    }

    public int getCardsUnlocked() {
        return cards_unlocked;
    }

    public void setCardsUnlocked(int cards_unlocked) {
        this.cards_unlocked = cards_unlocked;
    }

    public int getCosmeticsUnlocked() {
        return cosmetics_unlocked;
    }

    public void setCosmeticsUnlocked(int cosmetics_unlocked) {
        this.cosmetics_unlocked = cosmetics_unlocked;
    }

    public int getPlaytimeSeconds() {
        return playtime_seconds;
    }

    public void setPlaytimeSeconds(int playtime_seconds) {
        this.playtime_seconds = playtime_seconds;
    }
}
