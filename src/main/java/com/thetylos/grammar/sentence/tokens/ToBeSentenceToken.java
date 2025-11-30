package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.ToBeVerbGrammarToken;

import java.util.Map;

public class ToBeSentenceToken extends SentenceToken {
    private final ToBeVerbGrammarToken toBeVerbGrammarToken;

    public ToBeSentenceToken(ToBeVerbGrammarToken toBeVerbGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(toBeVerbGrammarToken, attributes);
        this.toBeVerbGrammarToken = toBeVerbGrammarToken;
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.TO_BE);
    }

    @Override
    public String getText() {
        return applyCapitalization(this.toBeVerbGrammarToken.getForm(
            (Person) getAttribute(Attribute.PERSON),
            (Number) getAttribute(Attribute.NUMBER),
            (TenseTime) getAttribute(Attribute.TENSE_TIME)
        ));
    }
}
