package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class C7 extends Q0 {
    public static final /* synthetic */ int P = 0;
    public WeakReference M;
    public boolean N;
    public int O;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7(Context context, Y y, C6047v8 v8Var) {
        super(context, y, v8Var);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y, "placement");
        y.l();
        a(context, y, (E0) v8Var);
    }

    public final void D0() {
        try {
            super.g();
        } catch (Exception e) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("C7", Ed.a(e, C5871j6.a("C7", "TAG", "SDK encountered unexpected error in destroying native ad unit; ")));
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void E0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("C7", "renderAdPostInternetCheck");
        }
        k0();
        try {
            if (o0()) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b("C7", "render ad is blocked");
                    return;
                }
                return;
            }
            S0 s = s();
            s.getClass();
            s.g = SystemClock.elapsedRealtime();
            d0();
        } catch (IllegalStateException e) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).a("C7", "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2134);
        }
    }

    public final byte J() {
        return 0;
    }

    public final void a(int i, Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
    }

    public final void b() {
    }

    public final void c0() {
        if (Z()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("C7", "Ad unit is already destroyed! Returning ...");
                return;
            }
            return;
        }
        E0 r = r();
        if (f0()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("C7", "Some of the dependency libraries for InMobiNative not found");
            }
            if (r != null) {
                r.a((Q0) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
            }
        } else if (1 == Q() || 2 == Q()) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("C7", "An ad load is already in progress");
            }
        } else {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                StringBuilder a = C5871j6.a("C7", "TAG", "Fetching a Native ad for placement id: ");
                a.append(I());
                ((C5825g5) f5Var4).a("C7", a.toString());
            }
            if (4 == Q()) {
                if (!W()) {
                    C5810f5 f5Var5 = this.j;
                    if (f5Var5 != null) {
                        ((C5825g5) f5Var5).a("C7", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    if (r != null) {
                        Context t = t();
                        C5810f5 f5Var6 = this.j;
                        if (f5Var6 != null) {
                            ((C5825g5) f5Var6).c("C7", "setContainerContext");
                        }
                        C6066x k = k();
                        if (k instanceof C6018t7) {
                            ((C6018t7) k).a(t);
                        }
                        C5810f5 f5Var7 = this.j;
                        if (f5Var7 != null) {
                            ((C5825g5) f5Var7).a("C7", "callback - onFetchSuccess");
                        }
                        C5810f5 f5Var8 = this.j;
                        if (f5Var8 != null) {
                            ((C5825g5) f5Var8).a("C7", "callback - onLoadSuccess");
                        }
                        e(r);
                        f(r);
                        return;
                    }
                    return;
                }
                C5810f5 f5Var9 = this.j;
                if (f5Var9 != null) {
                    ((C5825g5) f5Var9).b("C7", "ad is expired - destroy");
                }
                D0();
            }
            e0();
            super.c0();
        }
    }

    public final void j0() {
        if (p0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("C7", "renderAd without internet check");
            }
            E0();
            return;
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("C7", "renderAd");
        }
        a((Function0) new A7(this), (Function1) new B7(this));
    }

    public final HashMap o() {
        HashMap hashMap = new HashMap();
        hashMap.put("a-parentViewWidth", String.valueOf(N3.d().a));
        hashMap.put("a-productVersion", "NS-1.0.0-20160411");
        hashMap.put("trackerType", "url_ping");
        return hashMap;
    }

    public final String q() {
        return "native";
    }

    public final void r0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "signalSuccess");
        }
        A v = v();
        int hashCode = hashCode();
        C5798e8 e8Var = new C5798e8(this);
        v.getClass();
        A.a(hashCode, e8Var);
    }

    public final void a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.a(context);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "setContainerContext");
        }
        C6066x k = k();
        if (k instanceof C6018t7) {
            ((C6018t7) k).a(context);
        }
    }

    public final void b(E0 e0) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "handleAdScreenDisplayed");
        }
        if (Q() == 4) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).d("C7", "AdUnit " + this + " state change - RENDERED");
            }
            d((byte) 6);
        } else if (Q() == 6) {
            this.O++;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("InMobi", "Successfully displayed fullscreen for placement id: " + I());
        }
        if (this.O != 0) {
            return;
        }
        if (e0 != null) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).a("C7", "callback - onAdDisplayed");
            }
            d(e0);
            return;
        }
        C5810f5 f5Var5 = this.j;
        if (f5Var5 != null) {
            ((C5825g5) f5Var5).b("C7", "listener is null. cannot give AdDisplayed callback");
        }
    }

    public final View a(View view, ViewGroup viewGroup, int i) {
        View view2;
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "getAdView");
        }
        View view3 = null;
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("C7", "getPrimaryView called on background thread");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, 2150);
            return null;
        } else if (!C6015t4.a.a()) {
            D0();
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("C7", "dropping because of GDPR");
            }
            return null;
        } else if (W()) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).a("C7", "Ad has expired.");
            }
            D0();
            return null;
        } else if (Q() == 4 || Q() == 6) {
            C6018t7 G = G();
            if (G != null) {
                boolean z = this.N;
                C5810f5 f5Var5 = G.j;
                if (f5Var5 != null) {
                    String str = G.m;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var5).c(str, "showOnLockScreen - " + z);
                }
                G.D = z;
                G.B = i;
                C5923md viewableAd = G.getViewableAd();
                if (viewableAd != null) {
                    view3 = viewableAd.a(view, viewGroup, true);
                }
                this.M = new WeakReference(view3);
                Handler D = D();
                if (D != null) {
                    D.post(new C4504eyd3OXAZgV(19, this, viewableAd));
                }
            }
            return view3;
        } else {
            C5810f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                ((C5825g5) f5Var6).b("C7", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
            }
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
            C5810f5 f5Var7 = this.j;
            if (f5Var7 != null) {
                ((C5825g5) f5Var7).b("C7", "Ad Load is not complete");
            }
            WeakReference weakReference = this.M;
            if (weakReference == null || (view2 = (View) weakReference.get()) == null) {
                return null;
            }
            View view4 = new View(Kb.d());
            view4.setLayoutParams(view2.getLayoutParams());
            return view4;
        }
    }

    public static final void a(C7 c7, C5923md mdVar) {
        C8255OooO0o0.OooOOO0(c7, "this$0");
        C5810f5 f5Var = c7.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("C7", "start tracking for impression");
        }
        if (mdVar != null) {
            mdVar.a((HashMap) null);
        }
    }

    public final void a(C6067x0 x0Var) {
        C8255OooO0o0.OooOOO0(x0Var, "adSet");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "handleAdFetchSuccessful");
        }
        if (Q() == 1) {
            e(x0Var);
        }
        if ("html".equals(E()) || "htmlUrl".equals(E()) || "unknown".equals(E())) {
            a(I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 57);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("C7", "invalid markup. fetch failed");
                return;
            }
            return;
        }
        super.a(x0Var);
    }

    public final void a(E0 e0) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "handleAdScreenDismissed");
        }
        if (Q() == 6) {
            int i = this.O;
            if (i > 0) {
                this.O = i - 1;
            } else {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).d("C7", "AdUnit " + this + " state - READY");
                }
                d((byte) 4);
            }
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("InMobi", "Successfully dismissed fullscreen for placement id: " + I());
        }
        if (this.O == 0 && Q() == 4) {
            if (e0 != null) {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).a("C7", "callback - onAdDismissed");
                }
                e0.b();
            } else {
                C5810f5 f5Var5 = this.j;
                if (f5Var5 != null) {
                    ((C5825g5) f5Var5).b("C7", "Listener was garbage collected. Unable to give callback");
                }
            }
            C5810f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                ((C5825g5) f5Var6).a();
            }
        }
    }

    public final void a(Y y, boolean z) {
        C8255OooO0o0.OooOOO0(y, "placement");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "handleAssetAvailabilityChanged");
        }
        super.a(y, z);
        if (!z) {
            if (!C8255OooO0o0.OooO0o(I(), y)) {
                return;
            }
            if (2 == Q() || 4 == Q()) {
                d((byte) 0);
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).d("C7", "AdUnit " + this + " state - CREATED");
                }
                E0 r = r();
                if (r != null) {
                    r.a((Q0) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                }
            }
        } else if (C8255OooO0o0.OooO0o(I(), y) && 2 == Q() && r() != null && t() != null) {
            if (a0()) {
                c(true);
                f();
                return;
            }
            r0();
        }
    }

    public final void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "onDidParseAfterFetch");
        }
        super.a(z, inMobiAdRequestStatus);
        if (Q() == 2) {
            E0 r = r();
            if (r != null) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("C7", "callback - onFetchSuccess");
                }
                e(r);
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).b("C7", "invalid state - ignore parse callback");
        }
    }

    public final void a(C5834h hVar, boolean z, short s) {
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("C7", "onVastProcessCompleted");
        }
        if (!z) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("C7", C6075x8.a("C7", "TAG", "VAST processing failed - ", s));
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
            return;
        }
        try {
            super.a(hVar, z, s);
        } catch (IllegalStateException e) {
            try {
                C5810f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).b("C7", "Exception while onVastProcessCompleted : " + e.getMessage());
                }
            } catch (Exception e2) {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).a("C7", "Exception while loading ad.", e2);
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 13);
                return;
            }
        }
        C5834h m = m();
        if (m == null) {
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                ((C5825g5) f5Var5).b("C7", "current ad is null. failing");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 55);
            return;
        }
        if (T() != 0) {
            C5810f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                ((C5825g5) f5Var6).c("C7", "start OMID session for current AD");
            }
            a(m);
        } else if (!m.G()) {
            C5810f5 f5Var7 = this.j;
            if (f5Var7 != null) {
                ((C5825g5) f5Var7).c("C7", "start OMID session for HTML ad");
            }
            a(true, (Ya) null);
        }
        if (m.G()) {
            b(true);
            C5810f5 f5Var8 = this.j;
            if (f5Var8 != null) {
                ((C5825g5) f5Var8).c("C7", "handleInterActive");
            }
            V();
        }
    }
}
