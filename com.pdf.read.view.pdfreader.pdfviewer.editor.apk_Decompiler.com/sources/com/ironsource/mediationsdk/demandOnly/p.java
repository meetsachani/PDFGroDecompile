package com.ironsource.mediationsdk.demandOnly;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface p {

    public static class a implements p {
        @NotNull
        private final String a;

        public a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "plumbus");
            this.a = str;
        }

        @NotNull
        public String value() {
            return this.a;
        }
    }

    public static final class b extends a {
        public b() {
            super("");
        }
    }

    @NotNull
    String value();
}
