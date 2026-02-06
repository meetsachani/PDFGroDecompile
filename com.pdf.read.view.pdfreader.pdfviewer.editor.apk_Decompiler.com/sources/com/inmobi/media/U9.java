package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class U9 {
    public final C5796e6 a;

    public U9(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        this.a = C5781d6.a(context, str);
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        C5796e6.a(this.a, str, str2, false, 4, (Object) null);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        C5796e6.a(this.a, str, str2, false, 4, (Object) null);
        a(System.currentTimeMillis() / ((long) 1000));
    }

    public final boolean c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.a.a(str);
    }

    public final void a(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        C5796e6.a(this.a, str, z, false, 4, (Object) null);
    }

    @Nullable
    public final String a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        C5796e6 e6Var = this.a;
        e6Var.getClass();
        return e6Var.a.getString(str, (String) null);
    }

    public final long b() {
        C5796e6 e6Var = this.a;
        e6Var.getClass();
        return e6Var.a.getLong("last_ts", 0);
    }

    public final void a(long j) {
        C5796e6.a(this.a, "last_ts", j, false, 4, (Object) null);
    }

    public final boolean b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        C5796e6 e6Var = this.a;
        e6Var.getClass();
        return e6Var.a.contains(str);
    }

    public final void a() {
        this.a.b();
    }
}
