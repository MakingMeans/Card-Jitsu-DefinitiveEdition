package com.retrocard.model;

import com.retrocard.model.enums.RewardType;

public class Reward {
    private RewardType type;
    private String id;
    private String name;

    public Reward(RewardType type, String id, String name) {
        this.type = type;
        this.id = id;
        this.name = name;
    }

    public RewardType getType() {
        return type;
    }

    public void setType(RewardType type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
