package com.thetylos.logic.factories;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.factories.Factory;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.Relation;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class RelationFactory {
    private static class GrammarTokenData {
        String type;
        String value;
    }

    private static class RelationData {
        String token;
        GrammarTokenData grammarToken;
    }

    private static final RelationFactory INSTANCE = new RelationFactory();

    private final Map<String, Relation> relations;

    private RelationFactory() {
        this.relations = loadRelations();
    }

    public static RelationFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, Relation> loadRelations() {
        try (InputStream inputStream = RelationFactory.class.getResourceAsStream("/logic/Relations.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<RelationData>>(){}.getType();
            List<RelationData> relationDataList = gson.fromJson(reader, listType);

            return relationDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    this::createRelation
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Relations.json.", e);
        }
    }

    private Relation createRelation(RelationData data) {
        GrammarTokenData grammarTokenData = data.grammarToken;
        GrammarTokenType grammarTokenType = GrammarTokenType.valueOf(grammarTokenData.type);
        GrammarToken grammarToken = Factory.get(grammarTokenType, grammarTokenData.value);

        return new Relation() {
            {
                setGrammarToken(grammarToken);
            }
        };
    }

    public Relation get(String token) {
        Relation relation = relations.get(token);
        if (relation == null) {
            throw new IllegalArgumentException("No relation found for token: " + token + ".");
        }
        return relation;
    }
}
