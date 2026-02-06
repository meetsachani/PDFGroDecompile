package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.ironsource.m5;
import com.ironsource.yq;
import java.util.Map;
import oOOO0O0O.o0oo0OOO.C6539OooOo0;
import oOOO0O0O.o0oo0OOO.C6540OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class S5 extends Mc {
    @Nullable
    private Q5 o;
    private boolean p;

    public static /* synthetic */ void A() {
    }

    /* access modifiers changed from: private */
    public static final void b(S5 s5, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(s5, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = s5.p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks l = s5.l();
        if (l != null) {
            l.onAdLoadSucceeded(adMetaInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(S5 s5) {
        C8255OooO0o0.OooOOO0(s5, "this$0");
        C5810f5 p2 = s5.p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l = s5.l();
        if (l != null) {
            l.onAdDisplayFailed();
        }
        C5810f5 p3 = s5.p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
        s5.y();
    }

    private final void e(AdMetaInfo adMetaInfo) {
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).c("InterstitialUnifiedAdManager", yq.f);
        }
        super.c(adMetaInfo);
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        a((byte) 2);
        s().post(new C6540OooOo00(this, adMetaInfo, 0));
    }

    private final boolean x() {
        byte q = q();
        if (q == 1) {
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, 2147);
            return false;
        } else if (q == 7) {
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, 2168);
            return false;
        } else if (q == 5) {
            if (this.o == null) {
                return false;
            }
            StringBuilder sb = new StringBuilder(Mc.j);
            Q5 q5 = this.o;
            Y y = null;
            sb.append(q5 != null ? q5.I() : null);
            I6.a((byte) 1, "InMobi", sb.toString());
            C5810f5 p4 = p();
            if (p4 != null) {
                StringBuilder sb2 = new StringBuilder(Mc.j);
                Q5 q52 = this.o;
                if (q52 != null) {
                    y = q52.I();
                }
                sb2.append(y);
                ((C5825g5) p4).b("InMobi", sb2.toString());
            }
            a(false, 2148);
            return false;
        } else if (!this.p) {
            return true;
        } else {
            Q5 q53 = this.o;
            if (q53 != null) {
                q53.c(2149);
            }
            I6.a((byte) 1, "InMobi", Mc.k);
            C5810f5 p5 = p();
            if (p5 != null) {
                ((C5825g5) p5).b("InMobi", Mc.k);
            }
            return false;
        }
    }

    private final void y() {
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.b((byte) 4);
        }
    }

    public final boolean B() {
        Q5 q5 = this.o;
        if (q5 != null && 2 == q()) {
            return q5.H0();
        }
        return false;
    }

    public boolean C() {
        return this.o != null;
    }

    public final void D() throws IllegalStateException {
        Q0 j;
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "render");
        }
        Q5 q5 = this.o;
        if (q5 == null) {
            throw new IllegalStateException(Mc.m);
        } else if (q5.H0() && n() != null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).c("InterstitialUnifiedAdManager", "already in ready state");
            }
            AdMetaInfo n = n();
            C8255OooO0o0.OooOO0(n);
            e(n);
        } else if (this.p) {
            C5810f5 p4 = p();
            if (p4 != null) {
                ((C5825g5) p4).b("InMobi", Mc.k);
            }
            I6.a((byte) 1, "InMobi", Mc.k);
            b((Q0) this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            Q5 q52 = this.o;
            if (q52 != null) {
                q52.b(2128);
            }
        } else {
            Q5 q53 = this.o;
            Y y = null;
            C5834h m = q53 != null ? q53.m() : null;
            Q5 q54 = this.o;
            if (q54 != null) {
                y = q54.I();
            }
            boolean a = a("InMobi", String.valueOf(y));
            if (m == null) {
                C5810f5 p5 = p();
                if (p5 != null) {
                    ((C5825g5) p5).b("InterstitialUnifiedAdManager", "ad is null. failure");
                }
                b((Q0) this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q55 = this.o;
                if (q55 != null) {
                    q55.a(2166);
                }
            }
            if (n() == null) {
                C5810f5 p6 = p();
                if (p6 != null) {
                    ((C5825g5) p6).b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
                }
                b((Q0) this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q56 = this.o;
                if (q56 != null) {
                    q56.a(2167);
                }
            }
            if (m != null && a) {
                if (v() && (j = j()) != null) {
                    j.e((byte) 1);
                }
                C5810f5 p7 = p();
                if (p7 != null) {
                    ((C5825g5) p7).d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
                }
                a((byte) 8);
                Q5 q57 = this.o;
                if (q57 != null) {
                    q57.j0();
                }
            }
        }
    }

    public final void E() {
        Q5 q5;
        C5832gc G0;
        Q5 q52 = this.o;
        if ((q52 == null || (G0 = q52.G0()) == null || !G0.f4502b) && (q5 = this.o) != null) {
            q5.K0();
        }
    }

    public final void F() {
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", m5.v);
        }
        Q5 q5 = this.o;
        C5832gc G0 = q5 != null ? q5.G0() : null;
        if (G0 != null) {
            G0.f4502b = true;
        }
        Q5 q52 = this.o;
        if (q52 != null) {
            q52.w0();
        }
        if (!x()) {
            return;
        }
        if (C6015t4.a.a()) {
            Q5 q53 = this.o;
            if (q53 != null && q53.e((byte) 4)) {
                this.p = true;
                Q5 q54 = this.o;
                if (q54 != null) {
                    q54.j(this);
                }
            }
        } else if (this.o != null) {
            a(true, 2141);
        }
    }

    public final void a(@Nullable Q5 q5) {
        this.o = q5;
    }

    public void d() {
        s().post(new C6539OooOo0(this, 2));
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        a((byte) 6);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.g();
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    public void g() {
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        Q0 j = j();
        if (j == null) {
            return;
        }
        if (j.Q() == 6 || j.Q() == 7) {
            j.a((E0) this);
        } else {
            a(true, 2159);
        }
    }

    @Nullable
    public Q0 j() {
        return this.o;
    }

    @Nullable
    public final Q5 z() {
        return this.o;
    }

    private final void a(boolean z, short s) {
        Q5 q5;
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (!(s == 0 || (q5 = this.o) == null)) {
            q5.c(s);
        }
        s().post(new C6539OooOo0(this, 0));
        if (z) {
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            a((byte) 6);
            Q5 q52 = this.o;
            if (q52 != null) {
                q52.g();
            }
        }
        C5810f5 p4 = p();
        if (p4 != null) {
            ((C5825g5) p4).a();
        }
    }

    public void b(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        d(adMetaInfo);
        if (this.o == null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a(2190);
            return;
        }
        super.b(adMetaInfo);
        s().post(new C6540OooOo00(this, adMetaInfo, 1));
    }

    public void c(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).c("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
        }
        if (this.o == null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b("InterstitialUnifiedAdManager", "adUnit is null");
            }
            c((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        e(adMetaInfo);
    }

    public static /* synthetic */ void a(S5 s5, Y9 y9, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "intHtml";
        }
        s5.a(y9, context, z, str);
    }

    public final void a(@NotNull Y9 y9, @NotNull Context context, boolean z, @NotNull String str) {
        Q5 q5;
        Q5 q52;
        C8255OooO0o0.OooOOO0(y9, "pubSettings");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "logType");
        if (this.o == null) {
            this.o = new Q5(context, new W("int").a(y9.a).c(y9.f4446b).a((Map<String, String>) y9.c).e(y9.e).b(y9.f).a(), this);
        }
        if (z) {
            w();
        }
        String str2 = y9.e;
        if (str2 != null) {
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).a();
            }
            a((C5810f5) Ea.a(str, str2, false));
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            C5810f5 p4 = p();
            if (!(p4 == null || (q52 = this.o) == null)) {
                q52.a(p4);
            }
            C5810f5 p5 = p();
            if (p5 != null) {
                ((C5825g5) p5).a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            Q5 q53 = this.o;
            C8255OooO0o0.OooOO0(q53);
            Ea.a(q53, p());
        }
        Q5 q54 = this.o;
        if (q54 != null) {
            q54.a(context);
        }
        Q5 q55 = this.o;
        if (q55 != null) {
            q55.a((Map<String, String>) y9.c);
        }
        Q5 q56 = this.o;
        if (q56 != null) {
            q56.c("activity");
        }
        if (y9.d && (q5 = this.o) != null) {
            q5.F0();
        }
        WatermarkData t = t();
        if (t != null) {
            Q5 q57 = this.o;
            if (q57 != null) {
                q57.a(t);
            }
            C5810f5 p6 = p();
            if (p6 != null) {
                ((C5825g5) p6).c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    public final void c(@NotNull PublisherCallbacks publisherCallbacks) {
        Q5 q5;
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        if (l() == null) {
            b(publisherCallbacks);
        }
        if (C8255OooO0o0.OooO0o(u(), Boolean.FALSE)) {
            Q5 q52 = this.o;
            if (q52 != null) {
                q52.a(2006);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            I6.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
        } else if (this.p) {
            Q5 q53 = this.o;
            if (q53 != null) {
                q53.a(2004);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b("InMobi", Mc.k);
            }
            I6.a((byte) 1, "InMobi", Mc.k);
        } else {
            a(Boolean.TRUE);
            Q5 q54 = this.o;
            if (q54 != null && a("InMobi", String.valueOf(q54.I()), publisherCallbacks) && (q5 = this.o) != null && q5.e(o())) {
                a((byte) 1);
                C5810f5 p4 = p();
                Y y = null;
                if (p4 != null) {
                    StringBuilder sb = new StringBuilder("Fetching an Interstitial ad for placement id: ");
                    Q5 q55 = this.o;
                    sb.append(q55 != null ? q55.I() : null);
                    ((C5825g5) p4).c("InterstitialUnifiedAdManager", sb.toString());
                }
                StringBuilder sb2 = new StringBuilder("Fetching an Interstitial ad for placement id: ");
                Q5 q56 = this.o;
                if (q56 != null) {
                    y = q56.I();
                }
                sb2.append(y);
                I6.a((byte) 2, "InterstitialUnifiedAdManager", sb2.toString());
                Q5 q57 = this.o;
                if (q57 != null) {
                    q57.g((E0) this);
                }
                Q5 q58 = this.o;
                if (q58 != null) {
                    q58.c0();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b(S5 s5) {
        C8255OooO0o0.OooOOO0(s5, "this$0");
        C5810f5 p2 = s5.p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l = s5.l();
        if (l != null) {
            l.onAdDisplayFailed();
        }
        s5.y();
    }

    public void b() {
        s().post(new C6539OooOo0(this, 1));
        C5810f5 p2 = p();
        if (p2 != null) {
            ((C5825g5) p2).d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        a((byte) 0);
        a((Boolean) null);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.g();
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    private final void c(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        byte q = q();
        if (q == 8 || q == 1) {
            b(q0, inMobiAdRequestStatus);
        } else if (q == 2) {
            I6.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, 0);
        } else if (q == 5) {
            I6.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b("InMobi", "Ad will be dismissed, Internal error");
            }
            y();
            b();
        } else {
            I6.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
            C5810f5 p4 = p();
            if (p4 != null) {
                ((C5825g5) p4).b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a(S5 s5, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(s5, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = s5.p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks l = s5.l();
        if (l != null) {
            l.onAdFetchSuccessful(adMetaInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(S5 s5) {
        C8255OooO0o0.OooOOO0(s5, "this$0");
        C5810f5 p2 = s5.p();
        if (p2 != null) {
            ((C5825g5) p2).a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks l = s5.l();
        if (l != null) {
            l.onAdDismissed();
        }
    }

    public void a(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        super.a(adMetaInfo);
        Q0 j = j();
        if (j != null) {
            j.x0();
        }
        this.p = false;
    }

    public void a(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        super.a(watermarkData);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.a(watermarkData);
        }
    }
}
