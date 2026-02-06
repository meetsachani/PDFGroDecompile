package com.mbridge.msdk.util.timer;

import android.os.CountDownTimer;

public class b {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    private long f6044b;
    private a c;
    private long d = 0;

    public static class a extends CountDownTimer {
        private a a;

        public a(long j, long j2) {
            super(j, j2);
        }

        public void a(a aVar) {
            this.a = aVar;
        }

        public void onFinish() {
            a aVar = this.a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        public void onTick(long j) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.onTick(j);
            }
        }
    }

    public void a() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
            this.c = null;
        }
    }

    public b b(long j) {
        this.d = j;
        return this;
    }

    public void c() {
        if (this.c == null) {
            b();
        }
        this.c.start();
    }

    public void b() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
            this.c = null;
        }
        if (this.f6044b <= 0) {
            this.f6044b = this.d + 1000;
        }
        a aVar2 = new a(this.d, this.f6044b);
        this.c = aVar2;
        aVar2.a(this.a);
    }

    public b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.f6044b = j;
        return this;
    }

    public b a(a aVar) {
        this.a = aVar;
        return this;
    }
}
