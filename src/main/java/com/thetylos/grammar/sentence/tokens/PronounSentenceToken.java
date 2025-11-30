package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.tokens.PronounGrammarToken;

import java.util.Map;

public class PronounSentenceToken extends SentenceToken {
    public PronounSentenceToken(PronounGrammarToken pronounGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(pronounGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.PRONOUN);
    }

    @Override
    public String getText() {
        if (this.grammarToken instanceof  PronounGrammarToken pronounGrammarToken) {
            return applyCapitalization(pronounGrammarToken.getCase((PronounCase) getAttribute(Attribute.PRONOUN_CASE)));
        }
        return super.getText();
    }
}
