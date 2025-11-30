package com.thetylos.grammar.enums;

public enum TenseAspect {
    SIMPLE("simple"),
    CONTINUOUS("continuous"),
    PERFECT("perfect"),
    PERFECT_CONTINUOUS("perfect continuous");

    private final String displayName;

    TenseAspect(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
