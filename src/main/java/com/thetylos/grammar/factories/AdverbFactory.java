package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.AdverbGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class AdverbFactory {
    private static class AdverbData {
        String token;
    }

    private static final AdverbFactory INSTANCE = new AdverbFactory();

    private final Map<String, AdverbGrammarToken> adverbs;

    private AdverbFactory() {
        this.adverbs = loadAdverbs();
    }

    public static AdverbFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, AdverbGrammarToken> loadAdverbs() {
        try (InputStream inputStream = AdverbFactory.class.getResourceAsStream("/grammar/Adverbs.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<AdverbData>>(){}.getType();
            List<AdverbData> adverbDataList = gson.fromJson(reader, listType);

            return adverbDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new AdverbGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Adverbs.json.", e);
        }
    }

    public AdverbGrammarToken get(String token) {
        AdverbGrammarToken adverbGrammarToken = adverbs.get(token);
        if (adverbGrammarToken == null) {
            throw new IllegalArgumentException("No adverb found for token: " + token + ".");
        }
        return adverbGrammarToken;
    }
}
