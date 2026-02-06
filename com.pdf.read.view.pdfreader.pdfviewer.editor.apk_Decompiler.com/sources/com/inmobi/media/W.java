package com.inmobi.media;

import com.ironsource.d9;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class W {
    @NotNull
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private long f4432b = Long.MIN_VALUE;
    @Nullable
    private Map<String, String> c;
    @Nullable
    private String d;
    @Nullable
    private String e;
    @NotNull
    private final String f = OooOOO0.cWbN6pumKk("toString(...)");
    @NotNull
    private String g = "";
    private boolean h;
    @NotNull
    private String i = "activity";
    @Nullable
    private String j;

    public W(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "mAdType");
        this.a = str;
    }

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }

    @NotNull
    public final W a(long j2) {
        this.f4432b = j2;
        return this;
    }

    @NotNull
    public final W d(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "m10Context");
        this.i = str;
        return this;
    }

    @NotNull
    public final W e(@Nullable String str) {
        this.e = str;
        return this;
    }

    @NotNull
    public final W a(@NotNull Y y) {
        C8255OooO0o0.OooOOO0(y, "placement");
        this.f4432b = y.g();
        this.i = y.j();
        this.c = y.f();
        this.g = y.a();
        return this;
    }

    @NotNull
    public final W b(@Nullable String str) {
        this.j = str;
        return this;
    }

    @NotNull
    public final W c(@Nullable String str) {
        this.d = str;
        return this;
    }

    @NotNull
    public final W a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.h.O);
        this.g = str;
        return this;
    }

    @NotNull
    public final W a(@Nullable Map<String, String> map) {
        this.c = map;
        return this;
    }

    @NotNull
    public final W a(boolean z) {
        this.h = z;
        return this;
    }

    @NotNull
    public final Y a() throws IllegalStateException {
        String str;
        long j2 = this.f4432b;
        if (j2 != Long.MIN_VALUE) {
            Map<String, String> map = this.c;
            if (map == null || (str = map.get("tp")) == null) {
                str = "";
            }
            Y y = new Y(j2, str, this.a, this.e, (C8263OyIbF7L6XB) null);
            y.d = this.d;
            y.a(this.c);
            y.a(this.g);
            y.b(this.i);
            y.g = this.f;
            y.j = this.h;
            y.k = this.j;
            return y;
        }
        throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
    }
}
