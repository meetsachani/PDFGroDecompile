package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.o0oo0OOO.C6569OyIbF7L6XB;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class K1 extends Q0 implements Application.ActivityLifecycleCallbacks {
    public final String M = "K1";
    public final String N = "InMobi";
    public boolean O;
    public int P;
    public final L1 Q = new L1();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public K1(@NotNull Context context, @NotNull Y y, @Nullable E0 e0) {
        super(context, y, e0);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y, "placement");
        y.l();
        a(context, y, e0);
    }

    public static final void c(K1 k1) {
        C8255OooO0o0.OooOOO0(k1, "this$0");
        C5810f5 f5Var = k1.j;
        if (f5Var != null) {
            String str = k1.M;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "start loading html ad");
        }
        k1.s0();
    }

    public static final void e(K1 k1) {
        C8255OooO0o0.OooOOO0(k1, "this$0");
        try {
            if (k1.Q() == 6) {
                k1.P++;
                k1.d((byte) 7);
                C5810f5 f5Var = k1.j;
                if (f5Var != null) {
                    String str = k1.M;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).d(str, "AdUnit " + k1 + " state - ACTIVE");
                }
                C5810f5 f5Var2 = k1.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).c(k1.N, "Successfully displayed banner ad for placement Id : " + k1.I());
                }
                E0 r = k1.r();
                if (r != null) {
                    k1.d(r);
                }
            } else if (k1.Q() == 7) {
                k1.P++;
            }
        } catch (Exception e) {
            C5810f5 f5Var3 = k1.j;
            if (f5Var3 != null) {
                String str2 = k1.M;
                ((C5825g5) f5Var3).b(str2, Ed.a(e, C5871j6.a(str2, "TAG", "BannerAdUnit.onAdScreenDisplayed threw unexpected error: ")));
            }
        }
    }

    public static final void f(K1 k1) {
        C8255OooO0o0.OooOOO0(k1, "this$0");
        try {
            if (k1.Q() == 4) {
                k1.d((byte) 6);
                C5810f5 f5Var = k1.j;
                if (f5Var != null) {
                    String str = k1.M;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).d(str, "AdUnit " + k1 + " state - RENDERED");
                }
            }
        } catch (Exception e) {
            C5810f5 f5Var2 = k1.j;
            if (f5Var2 != null) {
                String str2 = k1.M;
                ((C5825g5) f5Var2).b(str2, Ed.a(e, C5871j6.a(str2, "TAG", "BannerAdUnit.onRenderViewVisible threw unexpected error: ")));
            }
        }
    }

    public static final void g(K1 k1) {
        LinkedList<C5834h> f;
        C8255OooO0o0.OooOOO0(k1, "this$0");
        if (k1.b0()) {
            k1.a(System.currentTimeMillis());
            C6067x0 y = k1.y();
            if (!(y == null || (f = y.f()) == null)) {
                int i = 0;
                for (T next : f) {
                    int i2 = i + 1;
                    if (i >= 0) {
                        C5834h hVar = (C5834h) next;
                        k1.B().add(Integer.valueOf(i));
                        i = i2;
                    } else {
                        OooOO0O.o00oO0O();
                        throw null;
                    }
                }
            }
        }
        k1.s0();
    }

    public boolean D0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "canProceedToLoad ", this));
        }
        if (f0()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.M;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
            return false;
        } else if (1 == Q() || 2 == Q()) {
            I6.a((byte) 1, this.N, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String str3 = this.M;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            }
            if (1 == Q()) {
                a(2008);
            } else {
                a(2011);
            }
            return false;
        } else if (7 == Q()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 2010);
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String str4 = this.M;
                StringBuilder a = C5871j6.a(str4, "TAG", Mc.j);
                a.append(I().l());
                ((C5825g5) f5Var4).b(str4, a.toString());
            }
            return false;
        } else {
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                String str5 = this.N;
                ((C5825g5) f5Var5).c(str5, "Fetching a Banner ad for placement id: " + I());
            }
            e0();
            return true;
        }
    }

    public final boolean E0() {
        return Q() == 7;
    }

    public final void F0() {
        C5923md viewableAd;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "onPause ", this));
        }
        byte Q2 = Q();
        if (Q2 == 4 || Q2 == 6 || Q2 == 7) {
            C6066x k = k();
            Context t = t();
            if (k != null && t != null && (viewableAd = k.getViewableAd()) != null) {
                viewableAd.a(t, (byte) 1);
            }
        }
    }

    public final void G0() {
        C5923md viewableAd;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "onResume ", this));
        }
        byte Q2 = Q();
        if (Q2 == 4 || Q2 == 6 || Q2 == 7) {
            C6066x k = k();
            Context t = t();
            if (k != null && t != null && (viewableAd = k.getViewableAd()) != null) {
                viewableAd.a(t, (byte) 0);
            }
        }
    }

    public final void H0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        Context t = t();
        if (t != null) {
            Kb.a(t, (Application.ActivityLifecycleCallbacks) this);
        }
    }

    public final void I0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "renderAdPostInternetCheck");
        }
        try {
            if (!o0()) {
                S0 s = s();
                s.getClass();
                s.g = SystemClock.elapsedRealtime();
                d0();
                Handler D = D();
                if (D != null) {
                    D.post(new C6569OyIbF7L6XB(this, 4));
                }
            }
        } catch (IllegalStateException e) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.M;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2134);
        }
    }

    public final byte J() {
        return 0;
    }

    public final void J0() {
        Application application;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        Context t = t();
        Activity activity = t instanceof Activity ? (Activity) t : null;
        if (activity != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void c0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "load ", this));
        }
        if (D0()) {
            super.c0();
        }
    }

    public synchronized void d(@NotNull Ya ya) {
        try {
            C8255OooO0o0.OooOOO0(ya, "renderView");
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.M;
                ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "onAdScreenDismissed ", this));
            }
            super.d(ya);
            Handler D = D();
            if (D != null) {
                D.post(new C6569OyIbF7L6XB(this, 1));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean f0() {
        C5810f5 f5Var = this.j;
        if (f5Var == null) {
            return false;
        }
        String str = this.M;
        ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "missingPrerequisitesForAd ", this));
        return false;
    }

    public void i(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onRenderViewVisible ", this));
        }
        super.i(ya);
        Handler D = D();
        if (D != null) {
            D.post(new C6569OyIbF7L6XB(this, 2));
        }
    }

    public void j0() {
        if (p0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.M;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).a(str, "renderAd without internet check");
            }
            I0();
            return;
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str2 = this.M;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "renderAd");
        }
        a((Function0) new I1(this), (Function1) new J1(this));
    }

    public final void m(Ya ya) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "handleRenderViewSignaledAdReady ", this));
        }
        super.m(ya);
        if (b0() && this.g.indexOf(ya) > 0 && Q() == 6) {
            b((byte) 1);
            Ya ya2 = (Ya) this.g.get(A());
            if (ya2 != null) {
                ya2.a(true);
            }
        } else if (Q() == 2) {
            b((byte) 1);
            d((byte) 4);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.M;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).d(str2, "AdUnit " + this + " state - READY");
            }
            S0 s = s();
            s.getClass();
            s.i = SystemClock.elapsedRealtime();
            u0();
            z0();
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String str3 = this.N;
                ((C5825g5) f5Var3).c(str3, "Successfully loaded Banner ad markup in the WebView for placement id: " + I());
            }
            E0 r = r();
            if (r != null) {
                f(r);
            } else {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    String str4 = this.M;
                    C8255OooO0o0.OooOO0o(str4, "TAG");
                    ((C5825g5) f5Var4).b(str4, "AdUnit listener is null");
                }
            }
            i();
        } else {
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                String str5 = this.M;
                StringBuilder a = C5871j6.a(str5, "TAG", "AdUnit is not in available state, ignoring the ad ready signal - ");
                a.append(Q());
                ((C5825g5) f5Var5).a(str5, a.toString());
            }
        }
    }

    public void o(@NotNull Ya ya) {
        int indexOf;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (!b0() || (indexOf = this.g.indexOf(ya)) <= A() || ya.z == qd.VISIBLE) {
            C0();
            super.o(ya);
            return;
        }
        B().remove(Integer.valueOf(indexOf));
    }

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityCreated ", this));
        }
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityDestroyed ", this));
        }
        Context t = t();
        if (C8255OooO0o0.OooO0o(t, activity)) {
            C8255OooO0o0.OooOO0O(t, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) t).getApplication().unregisterActivityLifecycleCallbacks(this);
            g();
        }
    }

    public void onActivityPaused(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityPaused ", this));
        }
    }

    public void onActivityResumed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityResumed ", this));
        }
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivitySaveInstanceState ", this));
        }
    }

    public void onActivityStarted(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityStarted ", this));
        }
        if (C8255OooO0o0.OooO0o(t(), activity)) {
            G0();
        }
    }

    public void onActivityStopped(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onActivityStopped ", this));
        }
        if (C8255OooO0o0.OooO0o(t(), activity)) {
            F0();
        }
    }

    @NotNull
    public String q() {
        return "banner";
    }

    @Nullable
    public Ya w() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "htmlAdContainer getter ", this));
        }
        Ya w = super.w();
        if (I().p() && w != null) {
            w.e();
        }
        return w;
    }

    public void a(boolean z, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        E0 r;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        super.a(z, inMobiAdRequestStatus);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "onDidParseAfterFetch ", this));
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str2 = this.N;
            ((C5825g5) f5Var2).c(str2, "Banner ad fetch successful for placement id: " + I());
        }
        if (Q() == 2 && (r = r()) != null) {
            e(r);
        }
    }

    public void b() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "closeAll ", this));
        }
    }

    public static final void d(K1 k1) {
        C8255OooO0o0.OooOOO0(k1, "this$0");
        try {
            if (k1.Q() == 7) {
                int i = k1.P - 1;
                k1.P = i;
                if (i == 0) {
                    k1.d((byte) 6);
                    E0 r = k1.r();
                    if (r != null) {
                        r.b();
                    }
                }
            }
        } catch (Exception e) {
            C5810f5 f5Var = k1.j;
            if (f5Var != null) {
                String str = k1.M;
                ((C5825g5) f5Var).b(str, Ed.a(e, C5871j6.a(str, "TAG", "BannerAdUnit.onAdScreenDismissed threw unexpected error: ")));
            }
        }
    }

    public void g() {
        this.Q.a = false;
        super.g();
    }

    public final HashMap o() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).c(str, H1.a(str, "TAG", "adSpecificRequestParams getter ", this));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("u-rt", this.O ? "1" : "0");
        hashMap.put("mk-ad-slot", I().a());
        return hashMap;
    }

    public static final void a(K1 k1, Ya ya, int i) {
        C8255OooO0o0.OooOOO0(k1, "this$0");
        C8255OooO0o0.OooOOO0(ya, "$renderView");
        int indexOf = k1.g.indexOf(ya);
        try {
            E0 r = k1.r();
            C5810f5 f5Var = k1.j;
            if (f5Var != null) {
                String str = k1.M;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "callback onShowNextPodAd");
            }
            if (r != null) {
                r.a(i, indexOf, ya);
            }
        } catch (Exception unused) {
            k1.b(indexOf, false);
            k1.f(indexOf);
        }
    }

    public final void e(boolean z) {
        C5810f5 f5Var;
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str = this.M;
            ((C5825g5) f5Var2).a(str, H1.a(str, "TAG", "load ", this));
        }
        if (z && (f5Var = this.j) != null) {
            String str2 = this.N;
            ((C5825g5) f5Var).c(str2, "Initiating Banner refresh for placement id: " + I());
        }
        this.O = z;
        c0();
    }

    public final void a(Ya ya, short s) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "handleRenderViewSignaledAdFailed ", this));
        }
        super.a(ya, s);
        if (b0()) {
            int indexOf = this.g.indexOf(ya);
            Q0.a(this, indexOf, false, 2, (Object) null);
            if (indexOf > 0 && Q() == 6) {
                b((byte) 1);
                Ya ya2 = (Ya) this.g.get(A());
                if (ya2 != null) {
                    ya2.a(false);
                }
            }
        }
        if (Q() == 2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.N;
                ((C5825g5) f5Var2).c(str2, "Failed to load the Banner markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    public synchronized void e(@NotNull Ya ya) {
        try {
            C8255OooO0o0.OooOOO0(ya, "renderView");
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.M;
                ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "onAdScreenDisplayed ", this));
            }
            super.e(ya);
            Handler D = D();
            if (D != null) {
                D.post(new C6569OyIbF7L6XB(this, 3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(@Nullable String str) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str2 = this.M;
            ((C5825g5) f5Var).c(str2, H1.a(str2, "TAG", "setAdSize ", this));
        }
        Y I = I();
        C8255OooO0o0.OooOO0(str);
        I.a(str);
    }

    public void a(int i, @NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            ((C5825g5) f5Var).a(str, H1.a(str, "TAG", "loadPodAd ", this));
        }
        if (!B().contains(Integer.valueOf(i)) || i <= this.g.indexOf(ya)) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.M;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "No more ads present in pod adSet or current adSet is not pod adSet");
            }
            ArrayList arrayList = this.g;
            Ya ya2 = (Ya) arrayList.get(arrayList.indexOf(ya));
            if (ya2 != null) {
                ya2.a(false);
                return;
            }
            return;
        }
        g(i);
        Handler D = D();
        if (D != null) {
            D.post(new C6569OyIbF7L6XB(this, 0));
        }
    }

    public void a(int i, @NotNull Ya ya, @Nullable Context context) {
        Ya ya2;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.M;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "showPodAdAtIndex " + this + " index - " + i);
        }
        if (!b0()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.M;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Cannot show an pod ad as isPod is not set.");
            }
            ArrayList arrayList = this.g;
            Ya ya3 = (Ya) arrayList.get(arrayList.indexOf(ya));
            if (ya3 != null) {
                ya3.b(false);
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            String str3 = this.M;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var3).c(str3, "isInValidShowPodIndex " + i + ' ' + B() + ' ' + this.g.indexOf(ya) + ' ' + this + ' ');
        }
        if (!B().contains(Integer.valueOf(i)) || i <= this.g.indexOf(ya) || this.g.get(i) == null || ((ya2 = (Ya) this.g.get(i)) != null && !ya2.m0)) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String str4 = this.M;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).b(str4, "Cannot show an pod ad with invalid index passed");
            }
            ArrayList arrayList2 = this.g;
            Ya ya4 = (Ya) arrayList2.get(arrayList2.indexOf(ya));
            if (ya4 != null) {
                ya4.b(false);
                return;
            }
            return;
        }
        super.a(i, ya, context);
        Handler D = D();
        if (D != null) {
            D.post(new C0588OooO0o0((Object) this, (Object) ya, i, 11));
        }
    }

    public void a(@NotNull B1 b1) {
        C8255OooO0o0.OooOOO0(b1, "audioStatusInternal");
        E0 r = r();
        if (r != null) {
            r.a(b1);
        }
        L1 l1 = this.Q;
        l1.getClass();
        if (!l1.a && b1 == B1.e) {
            l1.a = true;
            C5750b5 b5Var = C5750b5.c;
            b5Var.a = System.currentTimeMillis();
            b5Var.f4408b++;
        }
    }

    public void a(boolean z) {
        C5750b5 b5Var = C5750b5.c;
        Context d = Kb.d();
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6 a = C5781d6.a(d, "banner_audio_pref_file");
            int i = a.a.getInt("user_mute_count", 0);
            C5796e6.a(a, "user_mute_count", z ? Math.max(0, i - 1) : i + 1, false, 4, (Object) null);
        }
    }

    public void a(@NotNull Ya ya, boolean z) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        super.a(ya, z);
        byte Q2 = Q();
        short s = 2227;
        if (Q2 == 4 || Q2 == 6) {
            byte Q3 = Q();
            if (Q3 == 4) {
                s = z ? (short) 2220 : 2219;
            } else if (Q3 == 6) {
                s = z ? (short) 2222 : 2221;
            }
            m0();
            ya.a(z, s);
        } else if (Q2 == 7) {
            if (Q() == 7) {
                s = z ? (short) 2224 : 2223;
            }
            ya.a(z, s);
        }
    }
}
