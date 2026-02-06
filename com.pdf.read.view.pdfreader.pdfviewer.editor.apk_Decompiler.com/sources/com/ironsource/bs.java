package com.ironsource;

import com.ironsource.mediationsdk.model.Placement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class bs {
    private static final int o = 0;
    private ArrayList<Placement> a;

    /* renamed from: b  reason: collision with root package name */
    private g4 f4652b;
    private int c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private long h;
    private boolean i;
    private boolean j;
    private boolean k;
    private Placement l;
    private o5 m;
    private boolean n;

    public bs() {
        this.a = new ArrayList<>();
        this.f4652b = new g4();
    }

    public Placement a() {
        Iterator<Placement> it2 = this.a.iterator();
        while (it2.hasNext()) {
            Placement next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.l;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.f;
    }

    public boolean d() {
        return this.n;
    }

    public ArrayList<Placement> e() {
        return this.a;
    }

    public boolean f() {
        return this.i;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.e;
    }

    public long i() {
        return TimeUnit.SECONDS.toMillis((long) this.e);
    }

    public boolean j() {
        return this.d;
    }

    public o5 k() {
        return this.m;
    }

    public long l() {
        return this.h;
    }

    public g4 m() {
        return this.f4652b;
    }

    public boolean n() {
        return this.k;
    }

    public boolean o() {
        return this.j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RewardedVideoConfigurations{parallelLoad=");
        sb.append(this.c);
        sb.append(", bidderExclusive=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.d, '}');
    }

    public bs(int i2, boolean z, int i3, int i4, g4 g4Var, o5 o5Var, int i5, boolean z2, long j2, boolean z3, boolean z4, boolean z5) {
        this.a = new ArrayList<>();
        this.c = i2;
        this.d = z;
        this.e = i3;
        this.f4652b = g4Var;
        this.f = i4;
        this.m = o5Var;
        this.g = i5;
        this.n = z2;
        this.h = j2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
    }

    public Placement a(String str) {
        Iterator<Placement> it2 = this.a.iterator();
        while (it2.hasNext()) {
            Placement next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(Placement placement) {
        if (placement != null) {
            this.a.add(placement);
            if (this.l == null || placement.isPlacementId(0)) {
                this.l = placement;
            }
        }
    }
}
