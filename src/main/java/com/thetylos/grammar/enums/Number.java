package com.thetylos.grammar.enums;

public enum Number {
    SINGULAR("singular"),
    PLURAL("plural");

    private final String displayName;

    Number(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
