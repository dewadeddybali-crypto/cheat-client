package com.odeclient.module;

public enum Category {
    HUD("HUD"),
    RENDER("Render"),
    WORLD("World");

    public final String label;

    Category(String label) {
        this.label = label;
    }
}
