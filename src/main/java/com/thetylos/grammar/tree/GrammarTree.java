package com.thetylos.grammar.tree;

import com.thetylos.grammar.definitions.PresentSimpleActive;
import com.thetylos.grammar.tree.nodes.GrammarTreeNode;
import com.thetylos.grammar.tree.nodes.RootGrammarTreeNode;

public class GrammarTree {
    private final RootGrammarTreeNode root;

    public GrammarTree() {
        this.root = new RootGrammarTreeNode();
        buildTree(root);
    }

    public GrammarTree(RootGrammarTreeNode root) {
        this.root = root;
    }

    public GrammarTreeNode getRoot() {
        return root;
    }

    private static void buildTree(GrammarTreeNode node) {
        PresentSimpleActive.build(node);
    }
}
