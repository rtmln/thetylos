package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.tokens.PunctuationGrammarToken;
import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Capitalization;
import com.thetylos.grammar.enums.GrammarTokenType;

import java.util.HashMap;
import java.util.Map;

public class PunctuationSentenceToken extends SentenceToken {
    public PunctuationSentenceToken(PunctuationGrammarToken punctuationGrammarToken) {
        super(punctuationGrammarToken, createAttributes());
    }

    private static Map<Attribute, Enum<?>> createAttributes() {
        Map<Attribute, Enum<?>> attributes = new HashMap<>();
        attributes.put(Attribute.CAPITALIZATION, Capitalization.NOT_CAPITALIZED);
        attributes.put(Attribute.GRAMMAR_TOKEN, GrammarTokenType.PUNCTUATION);
        return attributes;
    }

    @Override
    public boolean needsSpaceBefore() {
        return false;
    }

    @Override
    public boolean needsSpaceAfter() {
        return false;
    }
}
