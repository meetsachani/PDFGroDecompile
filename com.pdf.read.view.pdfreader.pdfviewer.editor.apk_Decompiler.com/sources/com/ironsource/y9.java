package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum y9 {
    IADS("iads"),
    UADS("uads"),
    SHARED("shared"),
    NONE("none");
    
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5359b = null;
    @NotNull
    private final String a;

    public static final class a {
        private a() {
        }

        @NotNull
        public final y9 a(@Nullable String str) {
            y9 y9Var;
            y9[] values = y9.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    y9Var = null;
                    break;
                }
                y9Var = values[i];
                if (C8255OooO0o0.OooO0o(y9Var.b(), str)) {
                    break;
                }
                i++;
            }
            return y9Var == null ? y9.NONE : y9Var;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        f5359b = new a((C8263OyIbF7L6XB) null);
    }

    private y9(String str) {
        this.a = str;
    }

    @NotNull
    public static final y9 a(@Nullable String str) {
        return f5359b.a(str);
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
