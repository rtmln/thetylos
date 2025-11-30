package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.tokens.PrepositionGrammarToken;
import com.thetylos.grammar.enums.Attribute;

import java.util.Map;

public class PrepositionSentenceToken extends SentenceToken {
    public PrepositionSentenceToken(PrepositionGrammarToken prepositionGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(prepositionGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.PREPOSITION);
    }
}
