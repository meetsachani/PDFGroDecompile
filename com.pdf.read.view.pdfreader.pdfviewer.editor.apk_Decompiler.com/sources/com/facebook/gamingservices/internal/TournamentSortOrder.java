package com.facebook.gamingservices.internal;

import org.jetbrains.annotations.NotNull;

public enum TournamentSortOrder {
    LowerIsBetter("LOWER_IS_BETTER"),
    HigherIsBetter("HIGHER_IS_BETTER");
    
    @NotNull
    private final String rawValue;

    private TournamentSortOrder(String str) {
        this.rawValue = str;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }

    @NotNull
    public String toString() {
        return this.rawValue;
    }
}
