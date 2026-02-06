package com.ironsource;

import com.ironsource.lifecycle.b;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

public class zm implements uk {
    private String a = "INTERNAL";

    /* renamed from: b  reason: collision with root package name */
    private Timer f5388b;
    private boolean c;
    private Long d;
    private long e;
    /* access modifiers changed from: private */
    public Runnable f;

    public class a extends TimerTask {
        public a() {
        }

        public void run() {
            zm.this.f.run();
        }
    }

    public zm(long j, Runnable runnable, boolean z) {
        this.e = j;
        this.f = runnable;
        this.c = false;
        this.d = null;
        if (z) {
            g();
        }
    }

    private synchronized void f() {
        Timer timer = this.f5388b;
        if (timer != null) {
            timer.cancel();
            this.f5388b = null;
        }
    }

    private synchronized void h() {
        if (this.f5388b == null) {
            Timer timer = new Timer();
            this.f5388b = timer;
            timer.schedule(new a(), this.e);
            Calendar.getInstance().setTimeInMillis(this.d.longValue());
        }
    }

    public void b() {
        if (this.f5388b != null) {
            f();
        }
    }

    public void c() {
        Long l;
        if (this.f5388b == null && (l = this.d) != null) {
            long longValue = l.longValue() - System.currentTimeMillis();
            this.e = longValue;
            if (longValue <= 0) {
                e();
                this.f.run();
                return;
            }
            h();
        }
    }

    public void d() {
    }

    public void e() {
        f();
        this.c = false;
        this.d = null;
        b.d().b((uk) this);
    }

    public void g() {
        if (!this.c) {
            this.c = true;
            b.d().a((uk) this);
            this.d = Long.valueOf(System.currentTimeMillis() + this.e);
            if (!b.d().e()) {
                h();
            }
        }
    }

    public void a() {
    }
}
