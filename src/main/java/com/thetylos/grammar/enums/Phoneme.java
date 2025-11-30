package com.thetylos.grammar.enums;

public enum Phoneme {
    VOWEL("vowel"),
    CONSONANT("consonant");

    private final String displayName;

    Phoneme(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
