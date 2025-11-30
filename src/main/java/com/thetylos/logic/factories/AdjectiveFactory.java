package com.thetylos.logic.factories;

import com.thetylos.grammar.enums.GrammarTokenType;
import com.thetylos.grammar.factories.Factory;
import com.thetylos.grammar.tokens.GrammarToken;
import com.thetylos.logic.Adjective;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class AdjectiveFactory {
    private static class GrammarTokenData {
        String type;
        String value;
    }

    private static class AdjectiveData {
        String token;
        GrammarTokenData grammarToken;
    }

    private static final AdjectiveFactory INSTANCE = new AdjectiveFactory();

    private final Map<String, Adjective> adjectives;

    private AdjectiveFactory() {
        this.adjectives = loadAdjectives();
    }

    public static AdjectiveFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, Adjective> loadAdjectives() {
        try (InputStream inputStream = AdjectiveFactory.class.getResourceAsStream("/logic/Adjectives.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<AdjectiveData>>(){}.getType();
            List<AdjectiveData> adjectiveDataList = gson.fromJson(reader, listType);

            return adjectiveDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    this::createAdjective
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Adjectives.json.", e);
        }
    }

    private Adjective createAdjective(AdjectiveData data) {
        GrammarTokenData grammarTokenData = data.grammarToken;
        GrammarTokenType grammarTokenType = GrammarTokenType.valueOf(grammarTokenData.type);
        GrammarToken grammarToken = Factory.get(grammarTokenType, grammarTokenData.value);

        return new Adjective() {
            {
                setGrammarToken(grammarToken);
            }
        };
    }

    public Adjective get(String token) {
        Adjective adjective = adjectives.get(token);
        if (adjective == null) {
            throw new IllegalArgumentException("No adjective found for token: " + token + ".");
        }
        return adjective;
    }
}
