package com.thetylos.grammar.enums;

public enum Person {
    FIRST("first person"), 
    SECOND("second person"), 
    THIRD("third person"); 

    private final String displayName;

    Person(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
