package com.retrocard.model;

public class Outfit {
    private Cosmetic head;
    private Cosmetic face;
    private Cosmetic body;
    private Cosmetic hand;
    private Cosmetic feet;
    private Cosmetic background;

    public Outfit(Cosmetic head, Cosmetic face, Cosmetic body, Cosmetic hand, Cosmetic feet, Cosmetic background) {
        this.head = head;
        this.face = face;
        this.body = body;
        this.hand = hand;
        this.feet = feet;
        this.background = background;
    }

    public Cosmetic getHead() {
        return head;
    }

    public void setHead(Cosmetic head) {
        this.head = head;
    }

    public Cosmetic getFace() {
        return face;
    }

    public void setFace(Cosmetic face) {
        this.face = face;
    }

    public Cosmetic getBody() {
        return body;
    }

    public void setBody(Cosmetic body) {
        this.body = body;
    }

    public Cosmetic getHand() {
        return hand;
    }

    public void setHand(Cosmetic hand) {
        this.hand = hand;
    }

    public Cosmetic getFeet() {
        return feet;
    }

    public void setFeet(Cosmetic feet) {
        this.feet = feet;
    }

    public Cosmetic getBackground() {
        return background;
    }

    public void setBackground(Cosmetic background) {
        this.background = background;
    }
}
