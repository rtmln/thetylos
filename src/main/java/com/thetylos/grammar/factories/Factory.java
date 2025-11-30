package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.tokens.GrammarToken;

public class Factory {

    private Factory() {
    }

    public static GrammarToken get(GrammarTokenType grammarTokenType, String token) {
        switch (grammarTokenType) {
            case PREPOSITION:
                return PrepositionFactory.getInstance().get(token);
            case NOUN:
                return NounFactory.getInstance().get(token);
            case VERB:
                return VerbFactory.getInstance().get(token);
            case MODAL_VERB:
                return ModalVerbFactory.getInstance().get(token);
            case ADJECTIVE:
                return AdjectiveFactory.getInstance().get(token);
            case ADVERB_PHRASE:
                return AdverbPhraseFactory.getInstance().get(token);
            case PROPER_NOUN:
                return ProperNounFactory.getInstance().get(token);
            case DEMONSTRATIVE:
                return DemonstrativeFactory.getInstance().get(token);
            case NUMBER:
                return NumberFactory.getInstance().get(token);
            case PUNCTUATION:
                return PunctuationFactory.getInstance().get(token);
            case ARTICLE:
                return ArticleFactory.getInstance().get(token);
            case QUANTIFIER:
                return QuantifierFactory.getInstance().get(token);
            case PRONOUN:
                return PronounFactory.getInstance().get(token);
            case TO_BE:
                return ToBeFactory.TO_BE;
            default:
                throw new UnsupportedOperationException("Grammar token type " + grammarTokenType + " is not currently supported");
        }
    }
}
