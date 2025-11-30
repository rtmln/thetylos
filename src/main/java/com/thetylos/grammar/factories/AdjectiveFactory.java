package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.AdjectiveGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class AdjectiveFactory {
    private static class AdjectiveData {
        String token;
    }

    private static final AdjectiveFactory INSTANCE = new AdjectiveFactory();

    private final Map<String, AdjectiveGrammarToken> adjectives;

    private AdjectiveFactory() {
        this.adjectives = loadAdjectives();
    }

    public static AdjectiveFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, AdjectiveGrammarToken> loadAdjectives() {
        try (InputStream inputStream = AdjectiveFactory.class.getResourceAsStream("/grammar/Adjectives.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<AdjectiveData>>(){}.getType();
            List<AdjectiveData> adjectiveDataList = gson.fromJson(reader, listType);

            return adjectiveDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new AdjectiveGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Adjectives.json.", e);
        }
    }

    public AdjectiveGrammarToken get(String token) {
        AdjectiveGrammarToken adjectiveGrammarToken = adjectives.get(token);
        if (adjectiveGrammarToken == null) {
            throw new IllegalArgumentException("No adjective found for token: " + token + ".");
        }
        return adjectiveGrammarToken;
    }

    public Iterable<AdjectiveGrammarToken> getAdjectives() {
        return Collections.unmodifiableCollection(adjectives.values());
    }
}
