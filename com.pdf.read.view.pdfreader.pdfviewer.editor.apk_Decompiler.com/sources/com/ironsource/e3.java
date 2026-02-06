package com.ironsource;

import java.util.Calendar;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class e3 {
    @NotNull
    private final hu a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qg f4720b;
    @NotNull
    private final String c;
    private final long d = (Calendar.getInstance().getTimeInMillis() / ((long) 1000));

    public e3(@NotNull hu huVar, @NotNull qg qgVar, @NotNull String str) {
        C8255OooO0o0.OooOOO0(huVar, "recordType");
        C8255OooO0o0.OooOOO0(qgVar, "adProvider");
        C8255OooO0o0.OooOOO0(str, "adInstanceId");
        this.a = huVar;
        this.f4720b = qgVar;
        this.c = str;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final qg b() {
        return this.f4720b;
    }

    @NotNull
    public final Map<String, Object> c() {
        return HISPj7KHQ7.SJowARcXwM(new Pair(fl.c, Integer.valueOf(this.f4720b.b())), new Pair("ts", String.valueOf(this.d)));
    }

    @NotNull
    public final Map<String, Object> d() {
        return HISPj7KHQ7.SJowARcXwM(new Pair(fl.f4760b, this.c), new Pair(fl.c, Integer.valueOf(this.f4720b.b())), new Pair("ts", String.valueOf(this.d)), new Pair("rt", Integer.valueOf(this.a.ordinal())));
    }

    @NotNull
    public final hu e() {
        return this.a;
    }

    public final long f() {
        return this.d;
    }
}
