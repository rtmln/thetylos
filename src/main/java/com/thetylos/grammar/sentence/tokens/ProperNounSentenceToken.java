package com.thetylos.grammar.sentence.tokens;

import com.thetylos.grammar.enums.Person;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.tokens.ProperNounGrammarToken;

import java.util.Map;

public class ProperNounSentenceToken extends SentenceToken {
    public ProperNounSentenceToken(ProperNounGrammarToken properNounGrammarToken, Map<Attribute, Enum<?>> attributes) {
        super(properNounGrammarToken, attributes);
        setAttribute(Attribute.GRAMMAR_TOKEN, GrammarTokenType.PROPER_NOUN);
        setAttribute(Attribute.NUMBER, properNounGrammarToken.getNumber());
        setAttribute(Attribute.PERSON, Person.THIRD);
    }
}
