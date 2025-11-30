package com.thetylos.grammar.enums;

public enum Countability {
    COUNTABLE("countable"),
    UNCOUNTABLE("uncountable");

    private final String displayName;

    Countability(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
