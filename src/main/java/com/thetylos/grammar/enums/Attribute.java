package com.thetylos.grammar.enums;

public enum Attribute {
    GRAMMAR_TOKEN("grammar token"),
    CAPITALIZATION("capitalization"),
    SENTENCE_ROLE("sentence role"),
    NUMBER("number"),
    PERSON("person"),
    COUNTABILITY("countability"),
    TENSE_TIME("tense time"),
    VERB_FORM("verb form"),
    TRANSITIVITY("transitivity"),
    PRONOUN_CASE("pronoun case"),
    SENTENCE_TYPE("sentence type");

    private final String displayName;

    Attribute(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }
}
