package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Attribute;
import com.thetylos.grammar.enums.SentenceType;
import com.thetylos.grammar.sentence.tokens.PunctuationSentenceToken;
import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.factories.PunctuationFactory;

import java.util.HashMap;
import java.util.Map;

public class PunctuationGrammarTreeNode extends GrammarTreeNode {
    public PunctuationGrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        super(parent, attributes);
        tokens = compileSentenceTokens(this.attributes);
    }

    private static Map<String, SentenceToken> compileSentenceTokens(Map<Attribute, Enum<?>> attributes) {
        HashMap<String, SentenceToken> sentenceTokens = new HashMap<>();
        SentenceType sentenceType = (SentenceType) attributes.get(Attribute.SENTENCE_TYPE);
        PunctuationSentenceToken punctuationSentenceToken;
        switch (sentenceType) {
            case COMMAND:
                punctuationSentenceToken = new PunctuationSentenceToken(PunctuationFactory.getInstance().get("."));
                sentenceTokens.put(punctuationSentenceToken.getText(), punctuationSentenceToken);
                break;
            case EXCLAMATION:
                punctuationSentenceToken = new PunctuationSentenceToken(PunctuationFactory.getInstance().get("!"));
                sentenceTokens.put(punctuationSentenceToken.getText(), punctuationSentenceToken);
                break;
            case QUESTION:
                punctuationSentenceToken = new PunctuationSentenceToken(PunctuationFactory.getInstance().get("?"));
                sentenceTokens.put(punctuationSentenceToken.getText(), punctuationSentenceToken);
                break;
            case STATEMENT:
                punctuationSentenceToken = new PunctuationSentenceToken(PunctuationFactory.getInstance().get("."));
                sentenceTokens.put(punctuationSentenceToken.getText(), punctuationSentenceToken);
                break;
            default:
                break;
        }
        return sentenceTokens;
    }
}
