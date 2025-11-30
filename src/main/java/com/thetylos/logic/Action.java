package com.thetylos.logic;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.interfaces.WithActionsUpon;
import com.thetylos.logic.interfaces.WithGrammarTokens;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Action implements WithActionsUpon, WithGrammarTokens {
    private GrammarToken grammarToken;
    private final HashMap<Action, Double> actionsUpon = new HashMap<>();

    public GrammarToken getGrammarToken() {
        return this.grammarToken;
    }

    protected void setGrammarToken(GrammarToken grammarToken) {
        this.grammarToken = grammarToken;
    }

    @Override
    public boolean is(GrammarToken token) {
        return this.grammarToken != null && this.grammarToken.equals(token);
    }

    public void addActionUpon(Action action, Double weight) {
        this.actionsUpon.put(action, weight);
    }

    @Override
    public Map<Action, Double> getActionsUpon() {
        return Collections.unmodifiableMap(this.actionsUpon);
    }

    public void initializeActionsUpon() {
    }
}
