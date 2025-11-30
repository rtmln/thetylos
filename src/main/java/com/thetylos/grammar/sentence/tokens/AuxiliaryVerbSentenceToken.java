package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.VerbGrammarToken;

import java.util.Map;

public class AuxiliaryVerbSentenceToken extends SentenceToken {
    private VerbGrammarToken verbGrammarToken;

    public AuxiliaryVerbSentenceToken(VerbGrammarToken verbGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(verbGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.VERB);
        this.verbGrammarToken = verbGrammarToken;
    }

    public String getFormForSubject(Number number, Person person) {
        return verbGrammarToken.getFormForSubject(number, person);
    }

    public VerbGrammarToken getVerb() {
        return this.verbGrammarToken;
    }

    @Override
    public String getText() {
        return applyCapitalization(this.verbGrammarToken.getBase());
    }
}
