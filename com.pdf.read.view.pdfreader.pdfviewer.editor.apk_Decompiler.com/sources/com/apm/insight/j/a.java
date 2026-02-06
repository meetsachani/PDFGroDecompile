package com.apm.insight.j;

import android.os.Handler;

public abstract class a implements Runnable {
    private Handler a;

    /* renamed from: b  reason: collision with root package name */
    private final long f3193b = 0;
    private final long c;

    public a(Handler handler, long j) {
        this.a = handler;
        this.c = j;
    }

    public final void a() {
        this.a.post(this);
    }

    public final long b() {
        return this.c;
    }

    public final void a(long j) {
        if (j > 0) {
            this.a.postDelayed(this, j);
        } else {
            this.a.post(this);
        }
    }
}
