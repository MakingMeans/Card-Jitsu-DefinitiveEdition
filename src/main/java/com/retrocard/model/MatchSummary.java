package com.retrocard.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

import com.retrocard.model.enums.BattleResult;
import com.retrocard.model.enums.MatchType;

public class MatchSummary {
    private UUID id;
    private LocalDateTime date;
    private MatchType type;
    private BattleResult result;
    private String opponent;
    private Duration duration;

    public MatchSummary(UUID id, LocalDateTime date, MatchType type, BattleResult result,
                        String opponent, Duration duration) {
        this.id = id;
        this.date = date;
        this.type = type;
        this.result = result;
        this.opponent = opponent;
        this.duration = duration;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public MatchType getType() {
        return type;
    }

    public void setType(MatchType type) {
        this.type = type;
    }

    public BattleResult getResult() {
        return result;
    }

    public void setResult(BattleResult result) {
        this.result = result;
    }

    public String getOpponent() {
        return opponent;
    }

    public void setOpponent(String opponent) {
        this.opponent = opponent;
    }

    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }
}
