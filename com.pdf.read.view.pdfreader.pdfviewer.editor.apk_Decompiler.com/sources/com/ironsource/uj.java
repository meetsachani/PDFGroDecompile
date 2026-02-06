package com.ironsource;

import com.ironsource.mediationsdk.model.InterstitialPlacement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class uj {
    private static final int n = 0;
    private ArrayList<InterstitialPlacement> a;

    /* renamed from: b  reason: collision with root package name */
    private g4 f5277b;
    private int c;
    private boolean d;
    private int e;
    private int f;
    private o5 g;
    private boolean h;
    private long i;
    private boolean j;
    private boolean k;
    private boolean l;
    private InterstitialPlacement m;

    public uj() {
        this.a = new ArrayList<>();
        this.f5277b = new g4();
        this.g = new o5();
    }

    public InterstitialPlacement a() {
        Iterator<InterstitialPlacement> it2 = this.a.iterator();
        while (it2.hasNext()) {
            InterstitialPlacement next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.m;
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.e;
    }

    public long e() {
        return TimeUnit.SECONDS.toMillis((long) this.e);
    }

    public boolean f() {
        return this.d;
    }

    public o5 g() {
        return this.g;
    }

    public long h() {
        return this.i;
    }

    public g4 i() {
        return this.f5277b;
    }

    public boolean j() {
        return this.h;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.l;
    }

    public boolean m() {
        return this.k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InterstitialConfigurations{parallelLoad=");
        sb.append(this.c);
        sb.append(", bidderExclusive=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.d, '}');
    }

    public uj(int i2, boolean z, int i3, g4 g4Var, o5 o5Var, int i4, boolean z2, long j2, boolean z3, boolean z4, boolean z5) {
        this.a = new ArrayList<>();
        this.c = i2;
        this.d = z;
        this.e = i3;
        this.f5277b = g4Var;
        this.g = o5Var;
        this.j = z3;
        this.k = z4;
        this.f = i4;
        this.h = z2;
        this.i = j2;
        this.l = z5;
    }

    public InterstitialPlacement a(String str) {
        Iterator<InterstitialPlacement> it2 = this.a.iterator();
        while (it2.hasNext()) {
            InterstitialPlacement next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(InterstitialPlacement interstitialPlacement) {
        if (interstitialPlacement != null) {
            this.a.add(interstitialPlacement);
            if (this.m == null || interstitialPlacement.isPlacementId(0)) {
                this.m = interstitialPlacement;
            }
        }
    }
}
