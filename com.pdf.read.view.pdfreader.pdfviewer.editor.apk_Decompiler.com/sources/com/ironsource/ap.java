package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ap implements ar {
    @NotNull
    private final String a;

    public static final class a {
        @NotNull
        public static final a a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f4637b = "IronSource";

        private a() {
        }
    }

    public ap(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "networkInstanceId");
        this.a = str;
    }

    @NotNull
    public String value() {
        if (this.a.length() == 0) {
            return "";
        }
        if (C8255OooO0o0.OooO0o(this.a, "0") || C8255OooO0o0.OooO0o(this.a, "IronSource")) {
            return "IronSource";
        }
        return "IronSource_" + this.a;
    }
}
