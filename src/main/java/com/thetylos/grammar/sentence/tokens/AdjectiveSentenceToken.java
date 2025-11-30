package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.tokens.AdjectiveGrammarToken;
import com.thetylos.grammar.enums.Attribute;

import java.util.Map;

public class AdjectiveSentenceToken extends SentenceToken {
    public AdjectiveSentenceToken(AdjectiveGrammarToken adjectiveGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(adjectiveGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.ADJECTIVE);
    }
}
