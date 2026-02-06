package com.ironsource;

import com.ironsource.m2;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.NotNull;

public class o2 {
    private final m2 a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final hn f5034b;
    private final ym c = c();
    private Timer d;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            o2.this.f5034b.b();
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        public void run() {
            o2.this.f5034b.b();
        }
    }

    public o2(m2 m2Var, @NotNull hn hnVar) {
        this.a = m2Var;
        this.f5034b = hnVar;
    }

    private ym c() {
        return new ym(new a(), com.ironsource.lifecycle.b.d(), new ew());
    }

    private synchronized void j() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
    }

    public m2 b() {
        return this.a;
    }

    public boolean d() {
        return this.a.c() > 0;
    }

    public void e() {
        if (this.a.e()) {
            IronLog.INTERNAL.verbose();
            b(this.a.c());
        }
    }

    public void f() {
        if (this.a.a() == m2.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            b(this.a.d());
        }
    }

    public void g() {
        if (this.a.e()) {
            IronLog.INTERNAL.verbose();
            b(0);
        }
    }

    public void h() {
        if (this.a.a() == m2.a.AUTOMATIC_LOAD_WHILE_SHOW && this.a.d() >= 0) {
            IronLog.INTERNAL.verbose();
            b(this.a.d());
        }
    }

    public void i() {
        ym ymVar = this.c;
        if (ymVar != null) {
            ymVar.b();
        }
    }

    public void k() {
        if (this.a.a() == m2.a.MANUAL_WITH_AUTOMATIC_RELOAD && this.a.b() > 0) {
            IronLog.INTERNAL.verbose();
            a(this.a.b());
        }
    }

    private synchronized void b(long j) {
        j();
        Timer timer = new Timer();
        this.d = timer;
        timer.schedule(new b(), j);
    }

    public void a() {
        if (this.a.a() == m2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            IronLog.INTERNAL.verbose();
            i();
        }
    }

    public void a(long j) {
        ym ymVar = this.c;
        if (ymVar != null) {
            ymVar.a(j);
        }
    }
}
