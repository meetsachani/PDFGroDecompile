package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class pg implements zv {
    @NotNull
    public static final pg a = new pg();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Handler f5064b = new Handler(Looper.getMainLooper());
    private static boolean c;
    @NotNull
    private static final C8218SJowARcXwM d = HISPj7KHQ7.Wja3o2vx62(a.a);
    @NotNull
    private static final gk e;
    @NotNull
    private static final gk f;
    @NotNull
    private static final gk g;

    public static final class a extends Lambda implements Function0<ls> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final ls invoke() {
            return new ls(0, (Function1) null, (Function1) null, 7, (C8263OyIbF7L6XB) null);
        }
    }

    static {
        gk gkVar = new gk("isadplayer-background");
        gkVar.start();
        gkVar.a();
        e = gkVar;
        gk gkVar2 = new gk("isadplayer-publisher-callbacks");
        gkVar2.start();
        gkVar2.a();
        f = gkVar2;
        gk gkVar3 = new gk("isadplayer-release");
        gkVar3.start();
        gkVar3.a();
        g = gkVar3;
    }

    private pg() {
    }

    private final ls b() {
        return (ls) d.getValue();
    }

    private final boolean f(Runnable runnable) {
        return c && b().getQueue().contains(runnable);
    }

    @Nullable
    public final Looper a() {
        return e.getLooper();
    }

    @NotNull
    public final ThreadPoolExecutor c() {
        return b();
    }

    public final void d(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        c(this, runnable, 0, 2, (Object) null);
    }

    public final void e(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (f(runnable)) {
            b().remove(runnable);
        } else {
            g.b(runnable);
        }
    }

    public static /* synthetic */ void a(pg pgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        pgVar.b(runnable, j);
    }

    public static /* synthetic */ void b(pg pgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        pgVar.c(runnable, j);
    }

    public static /* synthetic */ void c(pg pgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        pgVar.d(runnable, j);
    }

    public final void d(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        f5064b.postDelayed(runnable, j);
    }

    public void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        c(this, runnable, 0, 2, (Object) null);
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        a(this, runnable, 0, 2, (Object) null);
    }

    public final void c(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        b(this, runnable, 0, 2, (Object) null);
    }

    public final boolean d() {
        return c;
    }

    public void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (c) {
            b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            g.a(runnable, j);
        }
    }

    public final void b(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        e.a(runnable, j);
    }

    public final void c(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        f.a(runnable, j);
    }

    public final void a(boolean z) {
        c = z;
    }
}
