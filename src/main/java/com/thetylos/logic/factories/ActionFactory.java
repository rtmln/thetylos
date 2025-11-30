package com.thetylos.logic.factories;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.factories.Factory;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.Action;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class ActionFactory {
    private static class GrammarTokenData {
        String type;
        String value;
    }

    private static class ActionData {
        String token;
        GrammarTokenData grammarToken;
        Map<String, Double> actionsUpon;
    }

    private static final ActionFactory INSTANCE = new ActionFactory();

    private final Map<String, Action> actions;
    private final Set<ActionData> actionsData;

    private ActionFactory() {
        this.actionsData = loadActionData();
        this.actions = createActions(actionsData);
        initializeActionsUpon(actionsData);
        for (Action action : actions.values()) {
            action.initializeActionsUpon();
        }
    }

    public static ActionFactory getInstance() {
        return INSTANCE;
    }

    private Set<ActionData> loadActionData() {
        try (InputStream inputStream = ActionFactory.class.getResourceAsStream("/logic/Actions.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type setType = new TypeToken<Set<ActionData>>(){}.getType();
            return gson.fromJson(reader, setType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Actions.json.", e);
        }
    }

    private Map<String, Action> createActions(Set<ActionData> actionsData) {
        return actionsData.stream()
            .collect(Collectors.toMap(
                data -> data.token,
                this::createAction
            ));
    }

    private void initializeActionsUpon(Set<ActionData> actionsData) {
        for (ActionData data : actionsData) {
            if (data.actionsUpon != null && !data.actionsUpon.isEmpty()) {
                Action action = actions.get(data.token);
                for (Map.Entry<String, Double> entry : data.actionsUpon.entrySet()) {
                    Action actionUpon = actions.get(entry.getKey());
                    if (actionUpon != null) {
                        action.addActionUpon(actionUpon, entry.getValue());
                    }
                }
            }
        }
    }

    private Action createAction(ActionData data) {
        GrammarTokenType grammarTokenType = GrammarTokenType.valueOf(data.grammarToken.type);
        GrammarToken grammarToken = Factory.get(grammarTokenType, data.grammarToken.value);

        return new Action() {
            {
                setGrammarToken(grammarToken);
            }
        };
    }

    public Action get(String token) {
        Action action = actions.get(token);
        if (action == null) {
            throw new IllegalArgumentException("No action found for token: " + token + ".");
        }
        return action;
    }

    public Iterable<Action> getActions() {
        return Collections.unmodifiableCollection(actions.values());
    }
}
