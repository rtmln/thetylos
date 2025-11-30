package com.thetylos.logic.factories;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.Action;
import com.thetylos.logic.Object;
import com.thetylos.logic.interfaces.WithActions;
import com.thetylos.logic.interfaces.WithActionsUpon;
import com.thetylos.logic.interfaces.WithActionUponObjects;
import com.thetylos.logic.interfaces.WithGrammarTokens;

import java.util.HashSet;
import java.util.Set;

public class Factory {
    public static final Set<WithActions> WITH_ACTIONS_SET;
    public static final Set<WithActionsUpon> WITH_ACTIONS_UPON_SET;
    public static final Set<WithActionUponObjects> WITH_ACTION_UPON_OBJECTS_SET;

    static {
        WITH_ACTIONS_SET = new HashSet<>();
        WITH_ACTIONS_UPON_SET = new HashSet<>();
        WITH_ACTION_UPON_OBJECTS_SET = new HashSet<>();
        for (Object object : ObjectFactory.getInstance().getObjects()) {
            WITH_ACTIONS_SET.add(object);
            WITH_ACTIONS_UPON_SET.add(object);
            WITH_ACTION_UPON_OBJECTS_SET.add(object);
        }
        for(Action action : ActionFactory.getInstance().getActions()) {
            WITH_ACTIONS_UPON_SET.add(action);
        }
    }

    private Factory() {
    }

    public static Set<WithActions> getWithActions(GrammarToken grammarToken) {
        Set<WithActions> withActions = new HashSet<>();
        for (WithActions withActionsCandidate : WITH_ACTIONS_SET) {
            if (withActionsCandidate instanceof WithGrammarTokens withGrammarTokens) {
                if (withGrammarTokens.is(grammarToken)) {
                    withActions.add(withActionsCandidate);
                }
            }
        }
        return withActions;
    }

    public static Set<WithActionsUpon> getWithActionsUpon(GrammarToken grammarToken) {
        Set<WithActionsUpon> withActionsUpon = new HashSet<>();
        for (WithActionsUpon withActionsUponCandidate : WITH_ACTIONS_UPON_SET) {
            if (withActionsUponCandidate instanceof WithGrammarTokens withGrammarTokens) {
                if (withGrammarTokens.is(grammarToken)) {
                    withActionsUpon.add(withActionsUponCandidate);
                }
            }
        }
        return withActionsUpon;
    }

    public static Set<WithActionUponObjects> getWithActionUponObjects(GrammarToken grammarToken) {
        Set<WithActionUponObjects> withActionUponObjects = new HashSet<>();
        for (WithActionUponObjects withActionUponObjectsCandidate : WITH_ACTION_UPON_OBJECTS_SET) {
            if (withActionUponObjectsCandidate instanceof WithGrammarTokens withGrammarTokens) {
                if (withGrammarTokens.is(grammarToken)) {
                    withActionUponObjects.add(withActionUponObjectsCandidate);
                }
            }
        }
        return withActionUponObjects;
    }
}
