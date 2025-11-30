package com.thetylos.grammar.enums;

public enum Gender {
    MASCULINE("masculine"),
    FEMININE("feminine"),
    NEUTER("neuter"),
    BOTH("masculine or feminine");

    private final String displayName;

    Gender(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
