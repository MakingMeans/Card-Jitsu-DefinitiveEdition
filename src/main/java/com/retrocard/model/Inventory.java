package com.retrocard.model;

import java.util.List;

public class Inventory {
    private List<Card> owned_cards;
    private List<Cosmetic> owned_items;
    private Outfit current_outfit;

    public Inventory(List<Card> owned_cards, List<Cosmetic> owned_items, Outfit current_outfit) {
        this.owned_cards = owned_cards;
        this.owned_items = owned_items;
        this.current_outfit = current_outfit;
    }

    public List<Card> getOwnedCards() {
        return owned_cards;
    }

    public void setOwnedCards(List<Card> owned_cards) {
        this.owned_cards = owned_cards;
    }

    public List<Cosmetic> getOwned_items() {
        return owned_items;
    }

    public void setOwned_items(List<Cosmetic> owned_items) {
        this.owned_items = owned_items;
    }

    public Outfit getCurrent_outfit() {
        return current_outfit;
    }

    public void setCurrent_outfit(Outfit current_outfit) {
        this.current_outfit = current_outfit;
    }
}
