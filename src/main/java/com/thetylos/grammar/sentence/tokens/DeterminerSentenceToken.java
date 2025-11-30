package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.*;

import java.util.Map;

public class DeterminerSentenceToken extends SentenceToken {

    public DeterminerSentenceToken(ArticleGrammarToken articleGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(articleGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.ARTICLE);
    }

    public DeterminerSentenceToken(DemonstrativeGrammarToken demonstrativeGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(demonstrativeGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.DEMONSTRATIVE);
    }

    public DeterminerSentenceToken(PronounGrammarToken pronounGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(pronounGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.PRONOUN);
        setAttribute(Attribute.PRONOUN_CASE, PronounCase.POSSESSIVE);
    }

    public DeterminerSentenceToken(NumberGrammarToken numberGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(numberGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.NUMBER);
    }

    public DeterminerSentenceToken(QuantifierGrammarToken quantifierGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(quantifierGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.QUANTIFIER);
    }

    @Override
    public String getText() {
        if (grammarToken instanceof DemonstrativeGrammarToken demonstrativeGrammarToken) {
            return applyCapitalization(demonstrativeGrammarToken.getForm((Number) getAttribute(Attribute.NUMBER)));
        }
        if (grammarToken instanceof PronounGrammarToken pronounGrammarToken) {
            return applyCapitalization(pronounGrammarToken.getCase((PronounCase) getAttribute(Attribute.PRONOUN_CASE)));
        }
        return super.getText();
    }
}
