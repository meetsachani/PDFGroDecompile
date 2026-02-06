package com.facebook.internal;

import org.jetbrains.annotations.NotNull;

public enum GamingAction {
    ContextChoose("context_choose"),
    JoinTournament("join_tournament");
    
    @NotNull
    private final String rawValue;

    private GamingAction(String str) {
        this.rawValue = str;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
