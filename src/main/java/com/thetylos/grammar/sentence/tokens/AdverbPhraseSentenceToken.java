package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.tokens.AdverbPhraseGrammarToken;
import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.GrammarTokenType;

import java.util.Map;

public class AdverbPhraseSentenceToken extends SentenceToken {

    public AdverbPhraseSentenceToken(AdverbPhraseGrammarToken adverbPhraseGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(adverbPhraseGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.ADVERB_PHRASE);
    }
}
