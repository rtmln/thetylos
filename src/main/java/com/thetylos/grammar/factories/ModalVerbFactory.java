package com.thetylos.grammar.factories;

import com.thetylos.grammar.tokens.ModalVerbGrammarToken;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class ModalVerbFactory {
    private static class ModalVerbData {
        String token;
    }

    private static final ModalVerbFactory INSTANCE = new ModalVerbFactory();

    private final Map<String, ModalVerbGrammarToken> modalVerbs;

    private ModalVerbFactory() {
        this.modalVerbs = loadModalVerbs();
    }

    public static ModalVerbFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, ModalVerbGrammarToken> loadModalVerbs() {
        try (InputStream inputStream = ModalVerbFactory.class.getResourceAsStream("/grammar/ModalVerbs.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<ModalVerbData>>(){}.getType();
            List<ModalVerbData> modalVerbDataList = gson.fromJson(reader, listType);

            return modalVerbDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> new ModalVerbGrammarToken(data.token)
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load ModalVerbs.json.", e);
        }
    }

    public ModalVerbGrammarToken get(String token) {
        ModalVerbGrammarToken modalVerbGrammarToken = modalVerbs.get(token);
        if (modalVerbGrammarToken == null) {
            throw new IllegalArgumentException("No modal verb found for token: " + token + ".");
        }
        return modalVerbGrammarToken;
    }
}
