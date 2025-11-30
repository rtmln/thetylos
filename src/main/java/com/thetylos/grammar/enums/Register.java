package com.thetylos.grammar.enums;

public enum Register {
    FORMAL("formal"), // professional, official
    STANDARD("standard"), // neutral
    INFORMAL("informal"), // conversational
    FAMILIAR("familiar"), // close relationship, intimate
    COLLOQUIAL("colloquial"), // slang, very casual
    TECHNICAL("technical"), // specialized terminology
    LITERARY("literary"), // artistic, poetic
    ARCHAIC("archaic"), // old-fashioned, historical
    JOURNALISTIC("journalistic"); // reportive

    private final String displayName;

    Register(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
