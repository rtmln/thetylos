package com.thetylos.grammar.enums;

public enum Transitivity {
    INTRANSITIVE("intransitive"), // acts on zero objects, "She sleeps."
    TRANSITIVE("transitive"), // acts on one object, "She reads a book."
    DITRANSITIVE("ditransitive"); // acts on two objects, "She gave him a book."

    private final String displayName;

    Transitivity(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
