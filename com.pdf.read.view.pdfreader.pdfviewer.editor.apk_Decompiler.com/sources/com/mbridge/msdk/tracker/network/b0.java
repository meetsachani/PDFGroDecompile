package com.mbridge.msdk.tracker.network;

public abstract class b0 extends Exception {
    public final q a;

    /* renamed from: b  reason: collision with root package name */
    private long f6012b;
    private int c;
    private String d;

    public b0() {
        this.c = 0;
        this.d = "";
        this.a = null;
    }

    public abstract int a();

    public void a(long j) {
        this.f6012b = j;
    }

    public int b() {
        return this.c;
    }

    public void a(int i) {
        this.c = i;
    }

    public b0(q qVar) {
        this.c = 0;
        this.d = "";
        this.a = qVar;
    }

    public b0(String str) {
        super(str);
        this.c = 0;
        this.d = "";
        this.a = null;
    }

    public b0(Throwable th) {
        super(th);
        this.c = 0;
        this.d = "";
        this.a = null;
    }
}
