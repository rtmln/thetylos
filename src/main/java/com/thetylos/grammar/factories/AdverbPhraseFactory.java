package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.AdverbPhraseGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class AdverbPhraseFactory {
    private static class AdverbPhraseData {
        String token;
    }

    private static final AdverbPhraseFactory INSTANCE = new AdverbPhraseFactory();

    private final Map<String, AdverbPhraseGrammarToken> adverbPhrases;

    private AdverbPhraseFactory() {
        this.adverbPhrases = loadAdverbPhrases();
    }

    public static AdverbPhraseFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, AdverbPhraseGrammarToken> loadAdverbPhrases() {
        try (InputStream inputStream = AdverbPhraseFactory.class.getResourceAsStream("/grammar/AdverbPhrases.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<AdverbPhraseData>>(){}.getType();
            List<AdverbPhraseData> adverbPhraseDataList = gson.fromJson(reader, listType);

            return adverbPhraseDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new AdverbPhraseGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load AdverbPhrases.json.", e);
        }
    }

    public AdverbPhraseGrammarToken get(String token) {
        AdverbPhraseGrammarToken adverbPhraseGrammarToken = adverbPhrases.get(token);
        if (adverbPhraseGrammarToken == null) {
            throw new IllegalArgumentException("No adverb phrase found for token: " + token + ".");
        }
        return adverbPhraseGrammarToken;
    }

    public Iterable<AdverbPhraseGrammarToken> getAdverbPhrases() {
        return Collections.unmodifiableCollection(adverbPhrases.values());
    }
}
