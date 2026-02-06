package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class mn extends iq {
    @NotNull
    public static final a d = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String e = "ManualTrigger";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public mn() {
        this(false, 1, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public String b() {
        return e;
    }

    public final void e() {
        a(true);
    }

    public final void f() {
        a(false);
    }

    public mn(boolean z) {
        super(z);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z);
    }
}
