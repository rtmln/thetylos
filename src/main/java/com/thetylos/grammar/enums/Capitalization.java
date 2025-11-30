package com.thetylos.grammar.enums;

public enum Capitalization {
    CAPITALIZED("capitalized"),
    NOT_CAPITALIZED("not capitalized");

    private final String displayName;

    Capitalization(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }
}
