package com.ironsource;

import android.util.Log;
import java.util.Timer;
import java.util.TimerTask;

public class ym {
    private static final String g = "ym";
    /* access modifiers changed from: private */
    public final com.ironsource.lifecycle.b a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Runnable f5364b;
    /* access modifiers changed from: private */
    public final ew c;
    private final Object d = new Object();
    private Timer e;
    /* access modifiers changed from: private */
    public final uk f = new a();

    public class a implements uk {
        public a() {
        }

        public void a() {
        }

        public void b() {
            ym.this.c.c(System.currentTimeMillis());
            ym.this.c();
        }

        public void c() {
            ym.this.c.b(System.currentTimeMillis());
            ym ymVar = ym.this;
            ymVar.b(ymVar.c.a());
        }

        public void d() {
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        public void run() {
            ym.this.a.b(ym.this.f);
            ym.this.c.b();
            ym.this.f5364b.run();
        }
    }

    public ym(Runnable runnable, com.ironsource.lifecycle.b bVar, ew ewVar) {
        this.f5364b = runnable;
        this.a = bVar;
        this.c = ewVar;
    }

    public void b() {
        c();
        this.a.b(this.f);
        this.c.b();
    }

    /* access modifiers changed from: private */
    public void b(long j) {
        synchronized (this.d) {
            c();
            Timer timer = new Timer();
            this.e = timer;
            timer.schedule(new b(), j);
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        synchronized (this.d) {
            try {
                Timer timer = this.e;
                if (timer != null) {
                    timer.cancel();
                    this.e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        a(0);
    }

    public void a(long j) {
        if (j < 0) {
            Log.d(g, "cannot start timer with delay < 0");
            return;
        }
        this.a.a(this.f);
        this.c.a(j);
        if (this.a.e()) {
            this.c.c(System.currentTimeMillis());
        } else {
            b(j);
        }
    }
}
