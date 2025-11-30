package com.thetylos.grammar.factories;

import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.tokens.ArticleGrammarToken;
import com.thetylos.grammar.enums.Countability;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class ArticleFactory {
    private static class ArticleData {
        String token;
        Set<String> countabilities;
        Set<String> numbers;
    }

    private static final ArticleFactory INSTANCE = new ArticleFactory();

    private final Map<String, ArticleGrammarToken> articles;

    private ArticleFactory() {
        this.articles = loadArticles();
    }

    public static ArticleFactory getInstance() {
        return INSTANCE;
    }

    private Map<String, ArticleGrammarToken> loadArticles() {
        try (InputStream inputStream = ArticleFactory.class.getResourceAsStream("/grammar/Articles.json");
             InputStreamReader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            Type listType = new TypeToken<List<ArticleData>>(){}.getType();
            List<ArticleData> articleDataList = gson.fromJson(reader, listType);

            return articleDataList.stream()
                .collect(Collectors.toMap(
                    data -> data.token,
                    data -> {
                        Set<Countability> countabilities = data.countabilities.stream()
                            .map(Countability::valueOf)
                            .collect(Collectors.toSet());
                        Set<Number> numbers = data.numbers.stream()
                            .map(Number::valueOf)
                            .collect(Collectors.toSet());
                        return new ArticleGrammarToken(
                            data.token,
                            countabilities,
                            numbers
                        );
                    }
                ));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Articles.json.", e);
        }
    }

    public ArticleGrammarToken get(String token) {
        ArticleGrammarToken articleGrammarToken = articles.get(token);
        if (articleGrammarToken == null) {
            throw new IllegalArgumentException("No article found for token: " + token + ".");
        }
        return articleGrammarToken;
    }

    public Iterable<ArticleGrammarToken> getArticles(Number number, Countability countability) {
        return articles.values().stream()
            .filter(articleGrammarToken -> articleGrammarToken.isNumber(number))
            .filter(articleGrammarToken -> articleGrammarToken.isCountability(countability))
            .collect(Collectors.toSet());
    }
}
