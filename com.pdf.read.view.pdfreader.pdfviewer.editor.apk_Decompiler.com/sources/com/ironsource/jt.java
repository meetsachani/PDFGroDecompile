package com.ironsource;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class jt implements ht {
    @NotNull
    private final gi a;

    public static final class a {
        @NotNull
        public static final a a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f4865b = "sessionNumber";
        @NotNull
        public static final String c = "firstSessionTimestamp";

        private a() {
        }
    }

    public jt() {
        this((gi) null, 1, (C8263OyIbF7L6XB) null);
    }

    public long a(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "context");
        return this.a.b(context, "firstSessionTimestamp", j);
    }

    public int b(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        return this.a.b(context, a.f4865b, i);
    }

    public jt(@NotNull gi giVar) {
        C8255OooO0o0.OooOOO0(giVar, "sdkSharedPref");
        this.a = giVar;
    }

    public void a(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.a.a(context, a.f4865b, i);
    }

    public void b(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.a.a(context, "firstSessionTimestamp", j);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt(gi giVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new lt() : giVar);
    }
}
