package com.mbridge.msdk.video.dynview.util.time;

import android.os.CountDownTimer;

public class b {
    private long a = 0;

    /* renamed from: b  reason: collision with root package name */
    private long f6088b;
    private a c;
    private a d;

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

    public b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.f6088b = j;
        return this;
    }

    public b b(long j) {
        this.a = j;
        return this;
    }

    public void c() {
        if (this.d == null) {
            b();
        }
        this.d.start();
    }

    public b a(a aVar) {
        this.c = aVar;
        return this;
    }

    public void b() {
        a aVar = this.d;
        if (aVar != null) {
            aVar.cancel();
            this.d = null;
        }
        if (this.f6088b <= 0) {
            this.f6088b = this.a + 1000;
        }
        a aVar2 = new a(this.a, this.f6088b);
        this.d = aVar2;
        aVar2.a(this.c);
    }

    public void a(long j, a aVar) {
        this.a = j;
        this.c = aVar;
        b();
        a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    public void a() {
        a aVar = this.d;
        if (aVar != null) {
            aVar.cancel();
            this.d = null;
        }
    }
}
