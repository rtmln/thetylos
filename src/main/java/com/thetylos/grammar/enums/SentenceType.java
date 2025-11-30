package com.thetylos.grammar.enums;

public enum SentenceType {
    STATEMENT("statement"), // declarative
    QUESTION("question"), // interrogative
    EXCLAMATION("exclamation"), // exclamatory
    COMMAND("command"); // imperative

    private final String displayName;

    SentenceType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
