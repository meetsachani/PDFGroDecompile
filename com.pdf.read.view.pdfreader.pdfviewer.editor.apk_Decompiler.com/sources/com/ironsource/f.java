package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;

public abstract class f<T> {
    private Object a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private Timer f4745b;
    protected long c;
    protected T d;

    public class a extends TimerTask {
        public a() {
        }

        public void run() {
            f.this.b();
        }
    }

    public f() {
    }

    public void a(T t) {
        if (!a() && t != null) {
            this.d = t;
            c();
            synchronized (this.a) {
                Timer timer = new Timer();
                this.f4745b = timer;
                timer.schedule(new a(), this.c);
            }
        }
    }

    public abstract void b();

    public void c() {
        synchronized (this.a) {
            try {
                Timer timer = this.f4745b;
                if (timer != null) {
                    timer.cancel();
                    this.f4745b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        this.d = null;
    }

    public f(long j) {
        this.c = j;
    }

    public boolean a() {
        return this.c <= 0;
    }
}
