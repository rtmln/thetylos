package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;

public class ProperNounGrammarToken extends GrammarToken {

    private final Number number;

    public ProperNounGrammarToken(String text) {
        super(text);
        this.number = Number.SINGULAR;
    }

    public Number getNumber() {
        return this.number;
    }
}
