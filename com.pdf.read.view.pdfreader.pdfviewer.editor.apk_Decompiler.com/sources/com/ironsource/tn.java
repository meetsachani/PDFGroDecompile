package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class tn {
    @NotNull
    public static final a m = new a((C8263OyIbF7L6XB) null);
    private static final int n = 0;
    private final boolean a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private g4 f5259b;
    private int c;
    private long d;
    private boolean e;
    @NotNull
    private final ArrayList<eo> f = new ArrayList<>();
    @Nullable
    private eo g;
    private int h;
    @NotNull
    private o5 i;
    private long j;
    private boolean k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public tn(int i2, long j2, boolean z, @NotNull g4 g4Var, @NotNull o5 o5Var, int i3, long j3, boolean z2, boolean z3, boolean z4) {
        C8255OooO0o0.OooOOO0(g4Var, "events");
        C8255OooO0o0.OooOOO0(o5Var, "auctionSettings");
        this.a = z4;
        this.c = i2;
        this.d = j2;
        this.e = z;
        this.f5259b = g4Var;
        this.h = i3;
        this.i = o5Var;
        this.j = j3;
        this.k = z2;
        this.l = z3;
    }

    @Nullable
    public final eo a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        Iterator<eo> it2 = this.f.iterator();
        while (it2.hasNext()) {
            eo next = it2.next();
            if (C8255OooO0o0.OooO0o(next.getPlacementName(), str)) {
                return next;
            }
        }
        return null;
    }

    public final int b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    @NotNull
    public final o5 d() {
        return this.i;
    }

    @Nullable
    public final eo e() {
        Iterator<eo> it2 = this.f.iterator();
        while (it2.hasNext()) {
            eo next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.g;
    }

    public final int f() {
        return this.h;
    }

    @NotNull
    public final g4 g() {
        return this.f5259b;
    }

    public final long h() {
        return this.j;
    }

    public final boolean i() {
        return this.k;
    }

    public final boolean j() {
        return this.a;
    }

    public final boolean k() {
        return this.l;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("NativeAdConfigurations{parallelLoad=");
        sb.append(this.c);
        sb.append(", bidderExclusive=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.e, '}');
    }

    public final void a(int i2) {
        this.c = i2;
    }

    public final void b(int i2) {
        this.h = i2;
    }

    public final void c(boolean z) {
        this.l = z;
    }

    public final void a(long j2) {
        this.d = j2;
    }

    public final void b(long j2) {
        this.j = j2;
    }

    public final void a(@Nullable eo eoVar) {
        if (eoVar != null) {
            this.f.add(eoVar);
            if (this.g == null || eoVar.getPlacementId() == 0) {
                this.g = eoVar;
            }
        }
    }

    public final void b(boolean z) {
        this.k = z;
    }

    public final void a(@NotNull g4 g4Var) {
        C8255OooO0o0.OooOOO0(g4Var, "<set-?>");
        this.f5259b = g4Var;
    }

    public final void a(@NotNull o5 o5Var) {
        C8255OooO0o0.OooOOO0(o5Var, "<set-?>");
        this.i = o5Var;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final boolean a() {
        return this.e;
    }
}
