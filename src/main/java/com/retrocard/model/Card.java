package com.retrocard.model;

import com.retrocard.model.enums.CardColor;
import com.retrocard.model.enums.CardElement;

public class Card {
    private int id;
    private CardElement element;
    private CardColor color;
    private int value;
    private String image_path;
    private boolean is_unlocked;

    public Card(int id, CardElement element, CardColor color, int value, String image_path, boolean is_unlocked) {
        this.id = id;
        this.element = element;
        this.color = color;
        this.value = value;
        this.image_path = image_path;
        this.is_unlocked = is_unlocked;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public CardElement getElement() {
        return element;
    }

    public void setElement(CardElement element) {
        this.element = element;
    }

    public CardColor getColor() {
        return color;
    }

    public void setColor(CardColor color) {
        this.color = color;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getImage_path() {
        return image_path;
    }

    public void setImage_path(String image_path) {
        this.image_path = image_path;
    }

    public boolean isUnlocked() {
        return is_unlocked;
    }

    public void setUnlocked(boolean is_unlocked) {
        this.is_unlocked = is_unlocked;
    }
}
