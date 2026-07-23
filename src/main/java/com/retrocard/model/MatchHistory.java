package com.retrocard.model;

import java.util.List;

public class MatchHistory {
    private List<MatchSummary> matches;

    public MatchHistory(List<MatchSummary> matches) {
        this.matches = matches;
    }

    public List<MatchSummary> getMatches() {
        return matches;
    }

    public void setMatches(List<MatchSummary> matches) {
        this.matches = matches;
    }
}
