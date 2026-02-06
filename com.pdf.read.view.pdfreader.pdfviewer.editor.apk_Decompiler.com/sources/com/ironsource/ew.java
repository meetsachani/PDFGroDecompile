package com.ironsource;

public class ew {
    protected long a;

    /* renamed from: b  reason: collision with root package name */
    protected long f4744b;
    protected long c;

    public long a() {
        return Math.max(0, this.a - System.currentTimeMillis());
    }

    public void b() {
        this.a = 0;
        this.f4744b = 0;
        this.c = 0;
    }

    public void c(long j) {
        this.f4744b = j;
        this.c = 0;
    }

    public void a(long j) {
        this.a = System.currentTimeMillis() + j;
    }

    public void b(long j) {
        this.c = j;
        this.a = (j - this.f4744b) + this.a;
    }
}
