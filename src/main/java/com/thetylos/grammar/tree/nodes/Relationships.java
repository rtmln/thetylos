package com.thetylos.grammar.tree.nodes;

import com.thetylos.grammar.enums.Relationship;

import java.util.HashMap;
import java.util.Map;

public class Relationships {
    private final Map<GrammarTreeNode, Map<Relationship, GrammarTreeNode>> data;

    public Relationships() {
        this.data = new HashMap<>();
    }

    public void add(GrammarTreeNode node1, Relationship relationship, GrammarTreeNode node2) {
        this.data.putIfAbsent(node1, new HashMap<>());
        this.data.get(node1).put(relationship, node2);
    }

    public Map<Relationship, GrammarTreeNode> get(GrammarTreeNode node) {
        return this.data.getOrDefault(node, new HashMap<>());
    }
}
