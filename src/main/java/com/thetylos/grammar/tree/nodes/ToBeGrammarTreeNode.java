package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.sentence.tokens.ToBeSentenceToken;
import com.thetylos.grammar.enums.*;
import com.thetylos.grammar.factories.ToBeFactory;

import java.util.HashMap;
import java.util.Map;

public class ToBeGrammarTreeNode extends GrammarTreeNode {

    public ToBeGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        ToBeSentenceToken toBeToken = new ToBeSentenceToken(ToBeFactory.TO_BE, attributes);
        sentenceTokens.put(toBeToken.getText(), toBeToken);
        return sentenceTokens;
    }
}
