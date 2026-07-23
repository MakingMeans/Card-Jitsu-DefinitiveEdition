package com.retrocard.model;

public class Card {
    private int id;
    private Element element;
    private CardColor color;
    private int value;
    private String imagePath;
    private boolean is_unlocked;

    public Card(int id, Element element, CardColor color, int value, String imagePath, boolean is_unlocked) {
        this.id = id;
        this.element = element;
        this.color = color;
        this.value = value;
        this.imagePath = imagePath;
        this.is_unlocked = is_unlocked;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Element getElement() {
        return element;
    }

    public void setElement(Element element) {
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

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public boolean isUnlocked() {
        return is_unlocked;
    }

    public void setUnlocked(boolean is_unlocked) {
        this.is_unlocked = is_unlocked;
    }
}
