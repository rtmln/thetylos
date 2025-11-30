package com.thetylos.grammar.enums;

public enum GrammarTokenType {
    ARTICLE("article"),
    NUMBER("number"),
    QUANTIFIER("quantifier"),
    DEMONSTRATIVE("demonstrative"),
    PUNCTUATION("punctuation"),
    NOUN("noun"),
    ADJECTIVE("adjective"),
    PROPER_NOUN("proper noun"),
    PRONOUN("pronoun"),
    PREPOSITION("preposition"),
    ADVERB_PHRASE("adverb phrase"),
    TO_BE("to be"),
    VERB("verb"),
    MODAL_VERB("modal verb");

    private final String displayName;

    GrammarTokenType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
