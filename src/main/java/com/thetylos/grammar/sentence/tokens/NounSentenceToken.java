package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.NounGrammarToken;

import java.util.Map;

public class NounSentenceToken extends SentenceToken {
    public NounSentenceToken(NounGrammarToken nounGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(nounGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.NOUN);
    }

    @Override
    public String getText() {
        if (this.grammarToken instanceof NounGrammarToken nounGrammarToken) {
            return applyCapitalization(nounGrammarToken.getForm((Number) getAttribute(Attribute.NUMBER)));
        }
        return super.getText();
    }
}

