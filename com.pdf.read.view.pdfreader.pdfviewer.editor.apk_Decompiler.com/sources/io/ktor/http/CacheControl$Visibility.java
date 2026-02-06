package io.ktor.http;

import org.jetbrains.annotations.NotNull;

public enum CacheControl$Visibility {
    Public("public"),
    Private("private");
    
    @NotNull
    private final String headerValue;

    private CacheControl$Visibility(String str) {
        this.headerValue = str;
    }

    @NotNull
    public final String getHeaderValue$ktor_http() {
        return this.headerValue;
    }
}
