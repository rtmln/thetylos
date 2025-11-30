package com.thetylos.logic;

import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.factories.*;
import com.thetylos.logic.interfaces.WithActions;
import com.thetylos.logic.interfaces.WithActionsUpon;
import com.thetylos.logic.interfaces.WithActionUponObjects;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LogicEngine {
    public static void initialize() {
        Factory.WITH_ACTIONS_SET.size();
        Factory.WITH_ACTIONS_UPON_SET.size();
        Factory.WITH_ACTION_UPON_OBJECTS_SET.size();
    }

    public static Map<Action, Double> getActions(GrammarToken grammarToken) {
        Set<WithActions> withActions = Factory.getWithActions(grammarToken);
        Map<Action, Double> actions = new HashMap<>();
        for (WithActions withActionsItem : withActions) {
            actions.putAll(withActionsItem.getActions());
        }
        return actions;
    }

    public static Map<Action, Double> getActionsUpon(GrammarToken grammarToken) {
        Set<WithActionsUpon> withActionsUpon = Factory.getWithActionsUpon(grammarToken);
        Map<Action, Double> actions = new HashMap<>();
        for (WithActionsUpon withActionsUponItem : withActionsUpon) {
            actions.putAll(withActionsUponItem.getActionsUpon());
        }
        return actions;
    }

    public static Map<Object, Double> getActionUponObjects(GrammarToken grammarToken) {
        Set<WithActionUponObjects> withActionUponObjects = Factory.getWithActionUponObjects(grammarToken);
        Map<Object, Double> objects = new HashMap<>();
        for (WithActionUponObjects withActionUponObjectsItem : withActionUponObjects) {
            objects.putAll(withActionUponObjectsItem.getActionUponObjects());
        }
        return objects;
    }

    public static Map<Determiner, Double> getCompatibleDeterminers(GrammarToken grammarToken) {
        Set<Object> objects = ObjectFactory.getInstance().get(grammarToken);
        Map<Determiner, Double> compatibleDeterminers = new HashMap<>();
        for (Object object : objects) {
            compatibleDeterminers.putAll(object.getCompatibleDeterminers());
        }
        return compatibleDeterminers;
    }

    public static Map<Adjective, Double> getCompatibleAdjectives(GrammarToken grammarToken) {
        Set<Object> objects = ObjectFactory.getInstance().get(grammarToken);
        Map<Adjective, Double> compatibleAdjectives = new HashMap<>();
        for (Object object : objects) {
            compatibleAdjectives.putAll(object.getCompatibleAdjectives());
        }
        return compatibleAdjectives;
    }

    public static Map<Object, Double> getParents(GrammarToken grammarToken) {
        Set<Object> objects = ObjectFactory.getInstance().get(grammarToken);
        Map<Object, Double> parents = new HashMap<>();
        for (Object object : objects) {
            parents.putAll(object.getParents());
        }
        return parents;
    }

    public static Map<Object, Double> get(GrammarToken grammarToken) {
        Set<Object> objects = ObjectFactory.getInstance().get(grammarToken);
        Map<Object, Double> objectsMap = new HashMap<>();
        for (Object object : objects) {
            objectsMap.put(object, 0.0);
        }
        return objectsMap;
    }
}
