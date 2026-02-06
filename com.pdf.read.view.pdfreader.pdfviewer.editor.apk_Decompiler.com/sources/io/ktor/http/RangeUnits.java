package io.ktor.http;

import org.jetbrains.annotations.NotNull;

public enum RangeUnits {
    Bytes("bytes"),
    None("none");
    
    @NotNull
    private final String unitToken;

    private RangeUnits(String str) {
        this.unitToken = str;
    }

    @NotNull
    public final String getUnitToken() {
        return this.unitToken;
    }
}
