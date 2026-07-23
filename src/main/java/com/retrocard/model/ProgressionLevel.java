package com.retrocard.model;

import java.util.List;

import com.retrocard.model.enums.BeltType;

public class ProgressionLevel {
    private BeltType belt;
    private int required_XP;
    private List<Reward> rewards;

    public ProgressionLevel(BeltType belt, int required_XP, List<Reward> rewards) {
        this.belt = belt;
        this.required_XP = required_XP;
        this.rewards = rewards;
    }

    public BeltType getBelt() {
        return belt;
    }

    public void setBelt(BeltType belt) {
        this.belt = belt;
    }

    public int getRequiredXP() {
        return required_XP;
    }

    public void setRequiredXP(int required_XP) {
        this.required_XP = required_XP;
    }

    public List<Reward> getRewards() {
        return rewards;
    }

    public void setRewards(List<Reward> rewards) {
        this.rewards = rewards;
    }
}
