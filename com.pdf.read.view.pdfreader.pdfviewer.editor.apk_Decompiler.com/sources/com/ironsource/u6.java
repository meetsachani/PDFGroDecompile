package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class u6 {
    private static final int p = 0;
    private g4 a;

    /* renamed from: b  reason: collision with root package name */
    private int f5268b;
    private long c;
    private boolean d;
    private ArrayList<h7> e;
    private h7 f;
    private int g;
    private int h;
    private o5 i;
    private boolean j;
    private long k;
    private boolean l;
    private boolean m;
    private boolean n;
    private long o;

    public u6() {
        this.a = new g4();
        this.e = new ArrayList<>();
    }

    public int a() {
        return this.f5268b;
    }

    public long b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public o5 d() {
        return this.i;
    }

    public long e() {
        return this.k;
    }

    public int f() {
        return this.h;
    }

    public g4 g() {
        return this.a;
    }

    public int h() {
        return this.g;
    }

    @NotNull
    public h7 i() {
        Iterator<h7> it2 = this.e.iterator();
        while (it2.hasNext()) {
            h7 next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        h7 h7Var = this.f;
        return h7Var != null ? h7Var : new lb();
    }

    public long j() {
        return this.o;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.l;
    }

    public boolean m() {
        return this.n;
    }

    public boolean n() {
        return this.m;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BannerConfigurations{parallelLoad=");
        sb.append(this.f5268b);
        sb.append(", bidderExclusive=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.d, '}');
    }

    public u6(int i2, long j2, boolean z, g4 g4Var, int i3, o5 o5Var, int i4, boolean z2, long j3, boolean z3, boolean z4, boolean z5, long j4) {
        this.e = new ArrayList<>();
        this.f5268b = i2;
        this.c = j2;
        this.d = z;
        this.a = g4Var;
        this.g = i3;
        this.h = i4;
        this.i = o5Var;
        this.j = z2;
        this.k = j3;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        this.o = j4;
    }

    public h7 a(String str) {
        Iterator<h7> it2 = this.e.iterator();
        while (it2.hasNext()) {
            h7 next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(h7 h7Var) {
        if (h7Var != null) {
            this.e.add(h7Var);
            if (this.f == null || h7Var.isPlacementId(0)) {
                this.f = h7Var;
            }
        }
    }
}
