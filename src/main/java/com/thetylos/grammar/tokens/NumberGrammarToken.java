package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.interfaces.WithNumber;

public class NumberGrammarToken extends GrammarToken implements WithNumber {
    private final String numberText;
    private final Number number;

    public NumberGrammarToken(String text, String numberText, Number number) {
        super(text);
        this.numberText = numberText;
        this.number = number;
    }

    public String getForm(boolean asText) {
        return asText ? getText() : this.numberText;
    }

    @Override
    public Boolean isNumber(Number number) {
        return this.number == number;
    }
}
