package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.grammar.enums.Attribute;

import java.util.Map;

public class QuestionWordSentenceToken extends SentenceToken {
    public QuestionWordSentenceToken(GrammarToken grammarToken, Map<Attribute, Enum<?>> attributes) {
        super(grammarToken, attributes);
    }
}
