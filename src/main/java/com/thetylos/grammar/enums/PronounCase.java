package com.thetylos.grammar.enums;

public enum PronounCase {
    SUBJECTIVE("subjective"),
    OBJECTIVE("objective"),
    POSSESSIVE("possessive");

    private final String displayName;

    PronounCase(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
