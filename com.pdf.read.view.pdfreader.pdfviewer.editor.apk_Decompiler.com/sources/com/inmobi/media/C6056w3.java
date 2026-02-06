package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00ooOO.C3393OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.w3  reason: case insensitive filesystem */
public final class C6056w3 extends yd {
    public final C5810f5 n;
    public final String o = "w3";
    public final ViewTreeObserver.OnPreDrawListener p;
    public final WeakReference q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6056w3(sd sdVar, Activity activity, C5810f5 f5Var) {
        super(sdVar, (byte) 1, f5Var);
        C8255OooO0o0.OooOOO0(sdVar, "visibilityChecker");
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.n = f5Var;
        View decorView = activity.getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "getDecorView(...)");
        this.q = new WeakReference(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            C3393OooOo0o oooOo0o = new C3393OooOo0o(this, 1);
            this.p = oooOo0o;
            viewTreeObserver.addOnPreDrawListener(oooOo0o);
        } else if (f5Var != null) {
            ((C5825g5) f5Var).b("w3", "Visibility Tracker was unable to track views because the  root view tree observer was not alive");
        }
    }

    public static final boolean a(C6056w3 w3Var) {
        C8255OooO0o0.OooOOO0(w3Var, "this$0");
        w3Var.g();
        return true;
    }

    public final void b() {
        C5810f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "unregisterPreDrawListener");
        }
        View view = (View) this.q.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.p);
            }
        }
        super.b();
    }

    public final int c() {
        return 100;
    }

    public final void d() {
    }

    public final void e() {
        C5810f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        }
        if (!this.i.get()) {
            C5810f5 f5Var2 = this.n;
            if (f5Var2 != null) {
                String str2 = this.o;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).c(str2, "unregisterPreDrawListener");
            }
            View view = (View) this.q.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.p);
                }
            }
            super.e();
        }
    }

    public final void f() {
        C5810f5 f5Var = this.n;
        if (f5Var != null) {
            String str = this.o;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        }
        if (this.i.get()) {
            View view = (View) this.q.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(this.p);
                } else {
                    C5810f5 f5Var2 = this.n;
                    if (f5Var2 != null) {
                        String str2 = this.o;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        ((C5825g5) f5Var2).b(str2, "Visibility Tracker was unable to track views because the root view tree observer was not alive");
                    }
                }
            }
            super.f();
        }
    }
}
