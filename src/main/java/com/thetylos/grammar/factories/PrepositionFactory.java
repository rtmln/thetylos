package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.PrepositionGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class PrepositionFactory {
    private static class PrepositionData {
        String token;
    }

    private static final PrepositionFactory INSTANCE = new PrepositionFactory();

    private final Map<String, PrepositionGrammarToken> prepositions;

    private PrepositionFactory() {
        this.prepositions = loadPrepositions();
    }

    public static PrepositionFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, PrepositionGrammarToken> loadPrepositions() {
        try (InputStream inputStream = PrepositionFactory.class.getResourceAsStream("/grammar/Prepositions.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<PrepositionData>>(){}.getType();
            List<PrepositionData> prepositionDataList = gson.fromJson(reader, listType);

            return prepositionDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new PrepositionGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Prepositions.json.", e);
        }
    }

    public PrepositionGrammarToken get(String token) {
        PrepositionGrammarToken prepositionGrammarToken = prepositions.get(token);
        if (prepositionGrammarToken == null) {
            throw new IllegalArgumentException("No preposition found for token: " + token + ".");
        }
        return prepositionGrammarToken;
    }

    public Iterable<PrepositionGrammarToken> getPrepositions() {
        return Collections.unmodifiableCollection(prepositions.values());
    }
}
