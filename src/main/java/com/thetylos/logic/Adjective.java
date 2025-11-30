package com.thetylos.logic;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.interfaces.WithGrammarTokens;

public class Adjective implements WithGrammarTokens {
    private GrammarToken grammarToken;

    public GrammarToken getGrammarToken() {
        return this.grammarToken;
    }

    protected void setGrammarToken(GrammarToken grammarToken) {
        this.grammarToken = grammarToken;
    }

    @Override
    public boolean is(GrammarToken token) {
        return grammarToken != null && grammarToken.equals(token);
    }
}
