package com.retrocard.model;

import java.util.List;

import com.retrocard.model.enums.BeltType;

public class Progression {
    private int current_XP;
    private BeltType current_belt;
    private List<String> claimed_rewards;


    public Progression(int current_XP, BeltType current_belt, List<String> claimed_rewards) {
        this.current_XP = current_XP;
        this.current_belt = current_belt;
        this.claimed_rewards = claimed_rewards;
    }

    public int getCurrentXP() {
        return current_XP;
    }

    public void setCurrentXP(int current_XP) {
        this.current_XP = current_XP;
    }

    public BeltType getCurrentBelt() {
        return current_belt;
    }

    public void setCurrentBelt(BeltType current_belt) {
        this.current_belt = current_belt;
    }

    public List<String> getClaimedRewards() {
        return claimed_rewards;
    }

    public void setClaimedRewards(List<String> claimedRewards) {
        this.claimed_rewards = claimedRewards;
    }
}
