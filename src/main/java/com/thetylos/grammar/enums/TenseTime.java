package com.thetylos.grammar.enums;

public enum TenseTime {
    PRESENT("present"),
    FUTURE("future"),
    PAST("past");

    private final String displayName;

    TenseTime(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
