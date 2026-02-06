package com.ironsource;

import com.vungle.ads.internal.signals.SignalManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum o8 {
    Day("d", SignalManager.TWENTY_FOUR_HOURS_MILLIS),
    Hour("h", 3600000),
    Second("s", 1000);
    
    @NotNull
    public static final a c = null;
    /* access modifiers changed from: private */
    @NotNull
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5037b;

    public static final class a {
        private a() {
        }

        @Nullable
        public final o8 a(@Nullable String str) {
            for (o8 o8Var : o8.values()) {
                if (C8255OooO0o0.OooO0o(o8Var.a, str)) {
                    return o8Var;
                }
            }
            return null;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        c = new a((C8263OyIbF7L6XB) null);
    }

    private o8(String str, long j) {
        this.a = str;
        this.f5037b = j;
    }

    public final long a(@Nullable Integer num) {
        return ((long) (num != null ? num.intValue() : 1)) * this.f5037b;
    }
}
