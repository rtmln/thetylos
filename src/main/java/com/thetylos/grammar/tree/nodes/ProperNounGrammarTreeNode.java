package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.Number;
import com.thetylos.grammar.factories.ProperNounFactory;
import com.thetylos.grammar.tokens.ProperNounGrammarToken;
import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.sentence.tokens.ProperNounSentenceToken;

import java.util.HashMap;
import java.util.Map;

public class ProperNounGrammarTreeNode extends GrammarTreeNode {

    public ProperNounGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        this.tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        Number number = (Number) attributes.get(Attribute.NUMBER);

        for (ProperNounGrammarToken properNounGrammarToken : ProperNounFactory.getInstance().getProperNouns(number)) {
            ProperNounSentenceToken properNounToken = new ProperNounSentenceToken(properNounGrammarToken, attributes);
            sentenceTokens.put(properNounToken.getText(), properNounToken);
        }

        return sentenceTokens;
    }
}
