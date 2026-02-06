package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;

public class fs {
    private o5 a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public gs f4781b;
    private Timer c = null;

    public class a extends TimerTask {
        public a() {
        }

        public void run() {
            fs.this.f4781b.b();
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        public void run() {
            fs.this.f4781b.b();
        }
    }

    public fs(o5 o5Var, gs gsVar) {
        this.a = o5Var;
        this.f4781b = gsVar;
    }

    private void d() {
        Timer timer = this.c;
        if (timer != null) {
            timer.cancel();
            this.c = null;
        }
    }

    public void b() {
        synchronized (this) {
            d();
        }
        this.f4781b.b();
    }

    public synchronized void c() {
        d();
        Timer timer = new Timer();
        this.c = timer;
        timer.schedule(new a(), this.a.j());
    }

    public synchronized void a() {
        d();
        Timer timer = new Timer();
        this.c = timer;
        timer.schedule(new b(), this.a.b());
    }
}
