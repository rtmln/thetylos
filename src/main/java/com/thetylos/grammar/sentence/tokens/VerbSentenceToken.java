package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.tokens.VerbGrammarToken;
import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.VerbForm;

import java.util.Map;

public class VerbSentenceToken extends SentenceToken {

    public VerbSentenceToken(VerbGrammarToken verbGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(verbGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.VERB);
    }

    @Override
    public String getText() {
        if (this.grammarToken instanceof VerbGrammarToken verbGrammarToken) {
            return applyCapitalization(verbGrammarToken.getForm((VerbForm) getAttribute(Attribute.VERB_FORM)));
        }
        return super.getText();
    }
}
