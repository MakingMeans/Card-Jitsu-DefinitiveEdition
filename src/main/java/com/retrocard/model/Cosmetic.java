package com.retrocard.model;

import com.retrocard.model.enums.CosmeticType;

public class Cosmetic {
    private int id;
    private String name;
    private CosmeticType type;
    private String image_path;
    private boolean is_unlocked;

    public Cosmetic(int id, String name, CosmeticType type, String image_path, boolean is_unlocked) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.image_path = image_path;
        this.is_unlocked = is_unlocked;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CosmeticType getType() {
        return type;
    }

    public void setType(CosmeticType type) {
        this.type = type;
    }

    public String getImagePath() {
        return image_path;
    }

    public void setImagePath(String image_path) {
        this.image_path = image_path;
    }

    public boolean isUnlocked() {
        return is_unlocked;
    }

    public void setUnlocked(boolean is_unlocked) {
        this.is_unlocked = is_unlocked;
    }
}
