package com.thetylos.grammar.tokens;

import com.thetylos.grammar.enums.Number;

public class DemonstrativeGrammarToken extends GrammarToken {
    private final String singular;
    private final String plural;

    public DemonstrativeGrammarToken(String singular, String plural) {
        super(singular);
        this.singular = singular;
        this.plural = plural;
    }

    public String getForm(Number number) {
        return number == Number.SINGULAR ? this.singular : this.plural;
    }
}
