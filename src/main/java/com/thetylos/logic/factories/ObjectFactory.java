package com.thetylos.logic.factories;

import com.thetylos.grammar.enums.Countability;
import com.thetylos.grammar.enums.Gender;
import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.factories.Factory;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.*;
import com.thetylos.logic.Object;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class ObjectFactory {
    private static class GrammarTokenData {
        String type;
        String value;
    }

    private static class ObjectData {
        String token;
        GrammarTokenData grammarToken;
        String countability;
        String gender;
        Map<String, Double> actions;
        Map<String, Double> actionsUpon;
        Map<String, Double> parents;
        Map<String, Double> relations;
        Map<String, Double> actionUponObjects;
        Map<String, Double> compatibleAdjectives;
        Map<String, Double> compatibleDeterminers;
    }

    private static final ObjectFactory INSTANCE = new ObjectFactory();

    private final Map<String, Object> objects;
    private final Set<ObjectData> objectsData;

    private ObjectFactory() {
        this.objectsData = loadObjectData();
        this.objects = createObjects(objectsData);
        initializeParents(objectsData);
        initializeRelations(objectsData);
        initializeActions(objectsData);
        initializeActionsUpon(objectsData);
        initializeActionUponObjects(objectsData);
        initializeCompatibleDeterminers(objectsData);
        initializeCompatibleAdjectives(objectsData);
    }

    public static ObjectFactory getInstance() {
        return INSTANCE;
    }

    private Set<ObjectData> loadObjectData() {
        try (InputStream inputStream = ObjectFactory.class.getResourceAsStream("/logic/Objects.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type setType = new TypeToken<Set<ObjectData>>(){}.getType();
            return gson.fromJson(reader, setType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Objects.json.", e);
        }
    }

    private Map<String, Object> createObjects(Set<ObjectData> objectsData) {
        return objectsData.stream()
            .collect(Collectors.toMap(
                data -> data.token,
                this::createObject
            ));
    }

    private Object createObject(ObjectData data) {
        GrammarTokenType grammarTokenType = GrammarTokenType.valueOf(data.grammarToken.type);
        GrammarToken grammarToken = Factory.get(grammarTokenType, data.grammarToken.value);
        Countability countability = Countability.valueOf(data.countability);
        Gender gender = Gender.valueOf(data.gender);

        return new Object(countability, gender, grammarToken);
    }

    private void initializeParents(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.parents != null && !data.parents.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.parents.entrySet()) {
                    Object parent = objects.get(entry.getKey());
                    if (parent != null) {
                        object.addParent(parent, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeRelations(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.relations != null && !data.relations.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.relations.entrySet()) {
                    Relation relation = RelationFactory.getInstance().get(entry.getKey());
                    if (relation != null) {
                        object.addRelation(relation, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeActions(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.actions != null && !data.actions.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.actions.entrySet()) {
                    Action action = ActionFactory.getInstance().get(entry.getKey());
                    if (action != null) {
                        object.addAction(action, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeActionsUpon(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.actionsUpon != null && !data.actionsUpon.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.actionsUpon.entrySet()) {
                    Action action = ActionFactory.getInstance().get(entry.getKey());
                    if (action != null) {
                        object.addActionUpon(action, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeActionUponObjects(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.actionUponObjects != null && !data.actionUponObjects.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.actionUponObjects.entrySet()) {
                    Object actionUponObject = objects.get(entry.getKey());
                    if (actionUponObject != null) {
                        object.addActionUponObject(actionUponObject, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeCompatibleDeterminers(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.compatibleDeterminers != null && !data.compatibleDeterminers.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.compatibleDeterminers.entrySet()) {
                    Determiner determiner = DeterminerFactory.getInstance().get(entry.getKey());
                    if (determiner != null) {
                        object.addCompatibleDeterminer(determiner, entry.getValue());
                    }
                }
            }
        }
    }

    private void initializeCompatibleAdjectives(Set<ObjectData> objectsData) {
        for (ObjectData data : objectsData) {
            if (data.compatibleAdjectives != null && !data.compatibleAdjectives.isEmpty()) {
                Object object = objects.get(data.token);
                for (Map.Entry<String, Double> entry : data.compatibleAdjectives.entrySet()) {
                    Adjective adjective = AdjectiveFactory.getInstance().get(entry.getKey());
                    if (adjective != null) {
                        object.addCompatibleAdjective(adjective, entry.getValue());
                    }
                }
            }
        }
    }

    public Object get(String token) {
        Object object = objects.get(token);
        if (object == null) {
            throw new IllegalArgumentException("No object found for token: " + token + ".");
        }
        return object;
    }

    public Set<Object> get(GrammarToken grammarToken) {
        Set<Object> matchingObjects = new HashSet<>();
        for (Object object : objects.values()) {
            if (object.is(grammarToken)) {
                matchingObjects.add(object);
            }
        }
        return matchingObjects;
    }

    public Iterable<Object> getObjects() {
        return Collections.unmodifiableCollection(objects.values());
    }
}
