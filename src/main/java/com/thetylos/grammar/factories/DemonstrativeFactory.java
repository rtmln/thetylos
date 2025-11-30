package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.DemonstrativeGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class DemonstrativeFactory {
    private static class DemonstrativeData {
        String token;
        String singular;
        String plural;
    }

    private static final DemonstrativeFactory INSTANCE = new DemonstrativeFactory();

    private final Map<String, DemonstrativeGrammarToken> demonstratives;

    private DemonstrativeFactory() {
        this.demonstratives = loadDemonstratives();
    }

    public static DemonstrativeFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, DemonstrativeGrammarToken> loadDemonstratives() {
        try (InputStream inputStream = DemonstrativeFactory.class.getResourceAsStream("/grammar/Demonstratives.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<DemonstrativeData>>(){}.getType();
            List<DemonstrativeData> demonstrativeDataList = gson.fromJson(reader, listType);

            return demonstrativeDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new DemonstrativeGrammarToken(data.singular, data.plural)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Demonstratives.json.", e);
        }
    }

    public DemonstrativeGrammarToken get(String token) {
        DemonstrativeGrammarToken demonstrativeGrammarToken = demonstratives.get(token);
        if (demonstrativeGrammarToken == null) {
            throw new IllegalArgumentException("No demonstrative found for token: " + token + ".");
        }
        return demonstrativeGrammarToken;
    }

    public Iterable<DemonstrativeGrammarToken> getDemonstratives() {
        return Collections.unmodifiableCollection(demonstratives.values());
    }
}
