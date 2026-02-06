package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3393OooOo0o;

public class s4 {
    private final WeakHashMap a = new WeakHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Object f3469b = new Object();
    private final Handler c = new Handler();
    private boolean d = false;
    private final WeakReference e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private a g;

    public interface a {
        void a(int i, int i2);
    }

    public s4(View view) {
        this.e = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            C3393OooOo0o oooOo0o = new C3393OooOo0o(this, 0);
            this.f = oooOo0o;
            viewTreeObserver.addOnPreDrawListener(oooOo0o);
            return;
        }
        this.f = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean b() {
        d();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        synchronized (this.f3469b) {
            try {
                this.d = false;
                int i = -1;
                int i2 = -1;
                for (Map.Entry entry : this.a.entrySet()) {
                    if (a((View) entry.getKey())) {
                        Integer num = (Integer) entry.getValue();
                        if (i == -1 && i2 == -1) {
                            i = num.intValue();
                            i2 = num.intValue();
                        } else {
                            i = Math.min(i, ((Integer) entry.getValue()).intValue());
                            i2 = Math.max(i2, ((Integer) entry.getValue()).intValue());
                        }
                    }
                }
                a aVar = this.g;
                if (aVar != null) {
                    aVar.a(i, i2);
                }
            } finally {
            }
        }
    }

    private void d() {
        if (!this.d) {
            this.d = true;
            this.c.postDelayed(new C3381OooO0Oo(this, 3), 100);
        }
    }

    public void a() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.g = null;
        View view = (View) this.e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.e.clear();
        }
    }

    public void b(View view) {
        synchronized (this.f3469b) {
            this.a.remove(view);
        }
    }

    public void a(a aVar) {
        this.g = aVar;
    }

    public void a(View view, int i) {
        synchronized (this.f3469b) {
            this.a.put(view, Integer.valueOf(i));
            d();
        }
    }

    private boolean a(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
