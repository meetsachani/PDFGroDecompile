package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class yd {
    public final WeakHashMap a;

    /* renamed from: b  reason: collision with root package name */
    public final sd f4596b;
    public final Handler c;
    public final byte d;
    public final C5810f5 e;
    public final int f = 50;
    public final ArrayList g = new ArrayList(50);
    public long h;
    public final AtomicBoolean i = new AtomicBoolean(true);
    public ud j;
    public final C8218SJowARcXwM k = HISPj7KHQ7.Wja3o2vx62(new wd(this));
    public final C8218SJowARcXwM l = HISPj7KHQ7.Wja3o2vx62(new xd(this));
    public boolean m;

    public yd(sd sdVar, byte b2, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(sdVar, "visibilityChecker");
        WeakHashMap weakHashMap = new WeakHashMap(10);
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.f4596b = sdVar;
        this.c = handler;
        this.d = b2;
        this.e = f5Var;
    }

    public final void a(View view, Object obj, int i2) {
        C8255OooO0o0.OooOOO0(view, "view");
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "add view to tracker - minPercent - " + i2 + "  " + this);
        }
        vd vdVar = (vd) this.a.get(view);
        if (vdVar == null) {
            vdVar = new vd();
            this.a.put(view, vdVar);
            this.h++;
        }
        vdVar.a = i2;
        long j2 = this.h;
        vdVar.f4584b = j2;
        vdVar.c = view;
        vdVar.d = obj;
        long j3 = (long) this.f;
        if (j2 % j3 == 0) {
            long j4 = j2 - j3;
            for (Map.Entry entry : this.a.entrySet()) {
                View view2 = (View) entry.getKey();
                if (((vd) entry.getValue()).f4584b < j4) {
                    this.g.add(view2);
                }
            }
            Iterator it2 = this.g.iterator();
            while (it2.hasNext()) {
                View view3 = (View) it2.next();
                C8255OooO0o0.OooOO0(view3);
                a(view3);
            }
            this.g.clear();
        }
        if (this.a.size() == 1) {
            f();
        }
    }

    public void b() {
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "destroy " + this);
        }
        a();
        this.j = null;
        this.i.set(true);
    }

    public abstract int c();

    public abstract void d();

    public void e() {
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "pause " + this);
        }
        ((td) this.k.getValue()).run();
        this.c.removeCallbacksAndMessages((Object) null);
        this.m = false;
        this.i.set(true);
    }

    public void f() {
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "resume " + this);
        }
        this.i.set(false);
        g();
    }

    public final void g() {
        if (!this.m && !this.i.get()) {
            this.m = true;
            ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).schedule((Runnable) this.l.getValue(), (long) c(), TimeUnit.MILLISECONDS);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "removed view from tracker " + this);
        }
        if (((vd) this.a.remove(view)) != null) {
            this.h--;
            if (this.a.isEmpty()) {
                e();
            }
        }
    }

    public final void a() {
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "clear " + this);
        }
        this.a.clear();
        this.c.removeMessages(0);
        this.m = false;
    }
}
