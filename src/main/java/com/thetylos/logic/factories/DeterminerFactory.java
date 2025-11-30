package com.thetylos.logic.factories;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.factories.Factory;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.Determiner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class DeterminerFactory {
    private static class GrammarTokenData {
        String type;
        String value;
    }

    private static class DeterminerData {
        String token;
        GrammarTokenData grammarToken;
    }

    private static final DeterminerFactory INSTANCE = new DeterminerFactory();

    private final Map<String, Determiner> determiners;

    private DeterminerFactory() {
        this.determiners = loadDeterminers();
    }

    public static DeterminerFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, Determiner> loadDeterminers() {
        try (InputStream inputStream = DeterminerFactory.class.getResourceAsStream("/logic/Determiners.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<DeterminerData>>(){}.getType();
            List<DeterminerData> determinerDataList = gson.fromJson(reader, listType);

            return determinerDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    this::createDeterminer
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Determiners.json.", e);
        }
    }

    private Determiner createDeterminer(DeterminerData data) {
        GrammarTokenData grammarTokenData = data.grammarToken;
        GrammarTokenType grammarTokenType = GrammarTokenType.valueOf(grammarTokenData.type);
        GrammarToken grammarToken = Factory.get(grammarTokenType, grammarTokenData.value);

        return new Determiner() {
            {
                setGrammarToken(grammarToken);
            }
        };
    }

    public Determiner get(String token) {
        Determiner determiner = determiners.get(token);
        if (determiner == null) {
            throw new IllegalArgumentException("No determiner found for token: " + token + ".");
        }
        return determiner;
    }

    public Iterable<Determiner> getDeterminers() {
        return Collections.unmodifiableCollection(determiners.values());
    }
}
