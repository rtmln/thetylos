package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Person;
import com.thetylos.grammar.enums.Number;

public class ObjectPronounGrammarToken extends GrammarToken {
    private final Number number;
    private final Person person;

    public ObjectPronounGrammarToken(String text, Number number, Person person) {
        super(text);
        this.number = number;
        this.person = person;
    }
}
