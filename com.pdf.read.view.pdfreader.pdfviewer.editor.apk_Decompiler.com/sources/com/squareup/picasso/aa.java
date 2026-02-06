package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

class aa {
    final HandlerThread a;

    /* renamed from: b  reason: collision with root package name */
    final d f6855b;
    final Handler c;
    long d;
    long e;
    long f;
    long g;
    long h;
    long i;
    long j;
    long k;
    int l;
    int m;
    int n;

    public static class a extends Handler {
        private final aa a;

        public a(Looper looper, aa aaVar) {
            super(looper);
            this.a = aaVar;
        }

        public void handleMessage(final Message message) {
            int i = message.what;
            if (i == 0) {
                this.a.d();
            } else if (i == 1) {
                this.a.e();
            } else if (i == 2) {
                this.a.b((long) message.arg1);
            } else if (i == 3) {
                this.a.c((long) message.arg1);
            } else if (i != 4) {
                Picasso.HANDLER.post(new Runnable() {
                    public void run() {
                        throw new AssertionError("Unhandled stats message." + message.what);
                    }
                });
            } else {
                this.a.a((Long) message.obj);
            }
        }
    }

    public aa(d dVar) {
        this.f6855b = dVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.a = handlerThread;
        handlerThread.start();
        ag.a(handlerThread.getLooper());
        this.c = new a(handlerThread.getLooper(), this);
    }

    private static long a(int i2, long j2) {
        return j2 / ((long) i2);
    }

    public void b() {
        this.c.sendEmptyMessage(1);
    }

    public void c() {
        this.a.quit();
    }

    public void d() {
        this.d++;
    }

    public void e() {
        this.e++;
    }

    public ab f() {
        return new ab(this.f6855b.b(), this.f6855b.a(), this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, System.currentTimeMillis());
    }

    public void a() {
        this.c.sendEmptyMessage(0);
    }

    public void b(long j2) {
        int i2 = this.m + 1;
        this.m = i2;
        long j3 = this.g + j2;
        this.g = j3;
        this.j = a(i2, j3);
    }

    public void c(long j2) {
        this.n++;
        long j3 = this.h + j2;
        this.h = j3;
        this.k = a(this.m, j3);
    }

    public void a(long j2) {
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j2)));
    }

    public void b(Bitmap bitmap) {
        a(bitmap, 3);
    }

    public void a(Bitmap bitmap) {
        a(bitmap, 2);
    }

    private void a(Bitmap bitmap, int i2) {
        int a2 = ag.a(bitmap);
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(i2, a2, 0));
    }

    public void a(Long l2) {
        this.l++;
        long longValue = l2.longValue() + this.f;
        this.f = longValue;
        this.i = a(this.l, longValue);
    }
}
