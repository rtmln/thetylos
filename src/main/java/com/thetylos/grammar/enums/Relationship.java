package com.thetylos.grammar.enums;

public enum Relationship {
    DETERMINER_OBJECT("determiner/object"),
    OBJECT_DETERMINER("object/determiner"),
    ACTION_ACTOR("action/object"),
    ACTOR_ACTION("object/action"),
    ACTION_UPON_OBJECT("action upon/object"),
    OBJECT_ACTION_UPON("object/action upon"),
    DESCRIPTION_OBJECT("description/object"),
    OBJECT_DESCRIPTION("object/description"),
    SUBCLASS_SUPERCLASS("subclass/superclass"),
    SUPERCLASS_SUBCLASS("superclass/subclass"),
    OBJECT_ACTOR("object/actor"),
    ACTOR_OBJECT("actor/object"),
    INSTANCE_CLASS("instance/class"),
    CLASS_INSTANCE("class/instance");

    private final String displayName;

    Relationship(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
