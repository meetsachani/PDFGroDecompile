package com.applovin.impl;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o00ooOO.OooOo;

public class t7 {
    private final o a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3534b = new Object();
    private final Rect c = new Rect();
    private final Handler d;
    private final Runnable e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private final WeakReference g;
    private final long h;
    private WeakReference i = new WeakReference((Object) null);
    private WeakReference j = new WeakReference((Object) null);
    private int k;
    private float l;
    private float m;
    private long n;
    private long o = Long.MIN_VALUE;

    public interface a {
        void onLogVisibilityImpression();
    }

    public t7(View view, k kVar, a aVar) {
        this.a = kVar.O();
        this.h = ((Long) kVar.a(l4.w1)).longValue();
        this.d = new Handler(Looper.getMainLooper());
        this.g = new WeakReference(view);
        this.e = new C3406SJowARcXwM(16, this, new WeakReference(aVar));
        this.f = new OooOo(this, view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(WeakReference weakReference) {
        View view = (View) this.g.get();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View view2 = (View) this.j.get();
        if (viewGroup != null && view2 != null) {
            if (a(viewGroup, view2)) {
                if (o.a()) {
                    this.a.a("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
                }
                b();
                a aVar = (a) weakReference.get();
                if (aVar != null) {
                    aVar.onLogVisibilityImpression();
                    return;
                }
                return;
            }
            a();
        }
    }

    private void c(View view) {
        View b2 = r7.b((View) this.g.get());
        if (b2 == null) {
            b2 = r7.b(view);
        }
        if (b2 != null) {
            ViewTreeObserver viewTreeObserver = b2.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                this.i = new WeakReference(viewTreeObserver);
                viewTreeObserver.addOnPreDrawListener(this.f);
            } else if (o.a()) {
                this.a.k("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
            }
        } else if (o.a()) {
            this.a.a("VisibilityTracker", "Unable to set view tree observer due to no root view.");
        }
    }

    public void b() {
        synchronized (this.f3534b) {
            this.d.removeMessages(0);
            b((View) this.g.get());
            this.o = Long.MIN_VALUE;
            this.j.clear();
        }
    }

    private boolean b(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || !view2.getGlobalVisibleRect(this.c)) {
            return false;
        }
        long pxToDp = (long) (AppLovinSdkUtils.pxToDp(view2.getContext(), this.c.height()) * AppLovinSdkUtils.pxToDp(view2.getContext(), this.c.width()));
        if (pxToDp < ((long) this.k)) {
            return false;
        }
        if ((((float) pxToDp) / ((float) ((long) (AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getHeight()) * AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getWidth()))))) * 100.0f < this.l) {
            return false;
        }
        if ((((float) ((long) (this.c.height() * this.c.width()))) / ((float) ((long) (view2.getHeight() * view2.getWidth())))) * 100.0f < this.m) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        a();
        b(view);
        return true;
    }

    public void a(y2 y2Var) {
        View l0;
        if (y2Var instanceof s2) {
            l0 = y2Var.y();
        } else if (y2Var instanceof u2) {
            l0 = ((u2) y2Var).l0();
        } else {
            return;
        }
        a(y2Var.d0(), y2Var.f0(), y2Var.g0(), y2Var.h0(), l0);
    }

    private void b(View view) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.i.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.f);
            } else if (o.a()) {
                this.a.a("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (o.a()) {
            this.a.a("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.i.clear();
    }

    public void a(int i2, float f2, float f3, long j2, View view) {
        synchronized (this.f3534b) {
            try {
                if (o.a()) {
                    o oVar = this.a;
                    oVar.a("VisibilityTracker", "Tracking visibility for " + view);
                }
                b();
                WeakReference weakReference = new WeakReference(view);
                this.j = weakReference;
                this.k = i2;
                this.l = f2;
                this.m = f3;
                this.n = j2;
                c((View) weakReference.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a() {
        this.d.postDelayed(this.e, this.h);
    }

    private boolean a(View view, View view2) {
        if (!b(view, view2)) {
            return false;
        }
        if (this.o == Long.MIN_VALUE) {
            this.o = SystemClock.uptimeMillis();
        }
        if (SystemClock.uptimeMillis() - this.o >= this.n) {
            return true;
        }
        return false;
    }
}
