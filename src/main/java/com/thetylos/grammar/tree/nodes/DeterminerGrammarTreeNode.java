package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.factories.*;
import com.thetylos.grammar.tokens.*;
import com.thetylos.grammar.sentence.tokens.DeterminerSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;

import java.util.HashMap;
import java.util.Map;

public class DeterminerGrammarTreeNode extends GrammarTreeNode {

    public DeterminerGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        Number number = (Number) attributes.get(Attribute.NUMBER);
        Countability countability = (Countability) attributes.get(Attribute.COUNTABILITY);
        DeterminerSentenceToken determinerSentenceToken;

        for (ArticleGrammarToken articleGrammarToken : ArticleFactory.getInstance().getArticles(number, countability)) {
            determinerSentenceToken = new DeterminerSentenceToken(articleGrammarToken, attributes);
            sentenceTokens.put(determinerSentenceToken.getText(), determinerSentenceToken);
        }
        for (DemonstrativeGrammarToken demonstrativeGrammarToken : DemonstrativeFactory.getInstance().getDemonstratives()) {
            determinerSentenceToken = new DeterminerSentenceToken(demonstrativeGrammarToken, attributes);
            sentenceTokens.put(determinerSentenceToken.getText(), determinerSentenceToken);
        }
        for (PronounGrammarToken pronounGrammarToken : PronounFactory.getInstance().getPronouns()) {
            determinerSentenceToken = new DeterminerSentenceToken(pronounGrammarToken, attributes);
            sentenceTokens.put(determinerSentenceToken.getText(), determinerSentenceToken);
        }
        for (QuantifierGrammarToken quantifierGrammarToken : QuantifierFactory.getInstance().getQuantifiers(number, countability)) {
            determinerSentenceToken = new DeterminerSentenceToken(quantifierGrammarToken, attributes);
            sentenceTokens.put(determinerSentenceToken.getText(), determinerSentenceToken);
        }
        for (NumberGrammarToken numberGrammarToken : NumberFactory.getInstance().getNumbers(number)) {
            determinerSentenceToken = new DeterminerSentenceToken(numberGrammarToken, attributes);
            sentenceTokens.put(determinerSentenceToken.getText(), determinerSentenceToken);
        }

        return sentenceTokens;
    }
}
