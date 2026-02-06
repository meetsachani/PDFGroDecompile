package com.ironsource;

import java.io.InputStream;
import java.net.URL;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ka implements w8 {
    @NotNull
    public static final ka a = new ka();

    private ka() {
    }

    @NotNull
    public InputStream a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        InputStream openStream = new URL(str).openStream();
        C8255OooO0o0.OooOO0o(openStream, "URL(url).openStream()");
        return openStream;
    }
}
