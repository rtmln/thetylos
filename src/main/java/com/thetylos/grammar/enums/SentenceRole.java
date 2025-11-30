package com.thetylos.grammar.enums;

public enum SentenceRole {
    DETERMINER("determiner"),
    SUBJECT("subject"),
    ACTION("action"),
    OBJECT("object"),
    CLASS("instance"),
    INDIRECT_OBJECT("indirect object"),
    DESCRIPTION("description"),
    END("end"),
    META("meta");

    private final String displayName;

    SentenceRole(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }

    public static String getName() {
        return "sentence part type";
    }
}
