package com.thetylos.logic.interfaces;

import com.thetylos.logic.Action;

import java.util.Map;

public interface WithActions {
    Map<Action, Double> getActions();
}
