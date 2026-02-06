package com.ironsource;

import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class bv {
    @NotNull
    public static final bv a = new bv();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final C8218SJowARcXwM f4654b = HISPj7KHQ7.Wja3o2vx62(a.a);

    public static final class a extends Lambda implements Function0<ls> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final ls invoke() {
            return new ls(16, (Function1) null, (Function1) null, 6, (C8263OyIbF7L6XB) null);
        }
    }

    private bv() {
    }

    private final ls a() {
        return (ls) f4654b.getValue();
    }

    public static /* synthetic */ void a(bv bvVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        bvVar.a(runnable, j);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        a(this, runnable, 0, 2, (Object) null);
    }

    public final void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        a().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
