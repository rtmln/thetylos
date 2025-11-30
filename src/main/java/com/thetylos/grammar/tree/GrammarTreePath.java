package com.thetylos.grammar.tree;

import com.thetylos.grammar.tree.nodes.GrammarTreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GrammarTreePath {
    private final GrammarTreeNode root;
    private GrammarTreeNode currentNode;
    private final List<GrammarTreeNode> nodes;

    public GrammarTreePath(GrammarTreeNode root) {
        this.nodes = new ArrayList<>();
        this.root = root;
        addNode(root);
    }

    public GrammarTreePath(GrammarTreePath other) {
        this.root = other.root;
        this.currentNode = other.currentNode;
        this.nodes = new ArrayList<>(other.nodes);
    }

    public GrammarTreeNode getCurrentNode() {
        return this.currentNode;
    }

    public void addNode(GrammarTreeNode node) {
        this.currentNode = node;
        this.nodes.add(node);
    }

    public Iterable<GrammarTreeNode> getNodes() {
        return Collections.unmodifiableList(nodes);
    }
}
