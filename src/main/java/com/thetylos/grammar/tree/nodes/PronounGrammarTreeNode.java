package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.tokens.PronounGrammarToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.sentence.tokens.PronounSentenceToken;
import com.thetylos.grammar.factories.PronounFactory;

import java.util.HashMap;
import java.util.Map;

public class PronounGrammarTreeNode extends GrammarTreeNode {

    public PronounGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        this.tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        Person person = (Person) attributes.get(Attribute.PERSON);
        Number number = (Number) attributes.get(Attribute.NUMBER);

        for (PronounGrammarToken pronounGrammarToken : PronounFactory.getInstance().getPronouns(person, number)) {
            PronounSentenceToken pronounToken = new PronounSentenceToken(pronounGrammarToken, attributes);
            sentenceTokens.put(pronounToken.getText(), pronounToken);
        }

        return sentenceTokens;
    }
}
