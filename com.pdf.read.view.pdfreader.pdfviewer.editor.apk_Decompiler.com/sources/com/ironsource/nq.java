package com.ironsource;

public class nq {
    private boolean a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5027b;
    private boolean c;
    private rq d;
    private int e;
    private int f;

    public static class b {
        private boolean a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5028b = false;
        private boolean c = false;
        private rq d = null;
        private int e = 0;
        private int f = 0;

        public b a(boolean z) {
            this.a = z;
            return this;
        }

        public b a(boolean z, int i) {
            this.c = z;
            this.f = i;
            return this;
        }

        public b a(boolean z, rq rqVar, int i) {
            this.f5028b = z;
            if (rqVar == null) {
                rqVar = rq.PER_DAY;
            }
            this.d = rqVar;
            this.e = i;
            return this;
        }

        public nq a() {
            return new nq(this.a, this.f5028b, this.c, this.d, this.e, this.f);
        }
    }

    private nq(boolean z, boolean z2, boolean z3, rq rqVar, int i, int i2) {
        this.a = z;
        this.f5027b = z2;
        this.c = z3;
        this.d = rqVar;
        this.e = i;
        this.f = i2;
    }

    public rq a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.f;
    }

    public boolean d() {
        return this.f5027b;
    }

    public boolean e() {
        return this.a;
    }

    public boolean f() {
        return this.c;
    }
}
