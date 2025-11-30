package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.sentence.tokens.SentenceToken;
import com.thetylos.grammar.enums.Attribute;

import java.util.*;

public abstract class GrammarTreeNode implements Iterable<GrammarTreeNode> {
    protected final Map<Attribute, Enum<?>> attributes;
    private SentenceToken sentenceToken;
    private final Set<GrammarTreeNode> children;
    protected final GrammarTreeNode parent;
    protected Map<String, SentenceToken> tokens;
    private Boolean sentenceTokenSetAsInput;

    public GrammarTreeNode(GrammarTreeNode parent, Map<Attribute, Enum<?>> attributes) {
        this.parent = parent;
        this.attributes = new HashMap<>();
        if (attributes != null) {
            this.attributes.putAll(attributes);
        }
        this.children = new HashSet<>();
        this.tokens = new HashMap<>();
    }

    public SentenceToken getSentenceToken() {
        return sentenceToken;
    }

    public void setSentenceToken(SentenceToken sentenceToken, Boolean input) {
        this.sentenceToken = sentenceToken;
        this.sentenceTokenSetAsInput = input;
    }

    public Boolean isSentenceTokenSetAsInput() {
        return this.sentenceTokenSetAsInput;
    }

    public GrammarTreeNode getParent() {
        return this.parent;
    }

    public GrammarTreeNode addChild(GrammarTreeNode child) {
        for(GrammarTreeNode existingChild : this.children) {
            if (existingChild.equals(child)) {
                return existingChild;
            }
        }
        this.children.add(child);
        return child;
    }

    public SentenceToken findMatchingSentenceToken(String string) {
        return this.tokens.get(string);
    }

    public SentenceToken findPartiallyMatchingSentenceToken(String string) {
        for (Map.Entry<String, SentenceToken> entry : this.tokens.entrySet()) {
            if (entry.getKey().startsWith(string)) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "GrammarTreeNode{" +
                "attributes=" + attributes +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        GrammarTreeNode that = (GrammarTreeNode) obj;
        return Objects.equals(this.attributes, that.attributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributes);
    }

    @Override
    public Iterator<GrammarTreeNode> iterator() {
        return this.children.iterator();
    }

    public boolean hasChildren() {
        return !this.children.isEmpty();
    }

    public Set<SentenceToken> getSentenceTokens() {
        return new HashSet<>(this.tokens.values());
    }
}
