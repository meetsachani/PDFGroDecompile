package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o0oo0OOO.C6531OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class P1 extends Mc {
    @NotNull
    private final String o = "InMobi";
    private final String p = "P1";
    @Nullable
    private K1 q;
    @Nullable
    private K1 r;
    @Nullable
    private K1 s;
    @Nullable
    private K1 t;

    private final boolean I() {
        K1 k1 = this.s;
        Byte valueOf = k1 != null ? Byte.valueOf(k1.Q()) : null;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).c(str, "shouldUseForegroundUnit " + this + " state - " + valueOf);
        }
        return (valueOf != null && valueOf.byteValue() == 4) || (valueOf != null && valueOf.byteValue() == 7) || (valueOf != null && valueOf.byteValue() == 6);
    }

    private final void J() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "submitAdShowFail ", this));
        }
        Q0 j = j();
        if (j != null) {
            j.c(2239);
        }
    }

    public final int A() {
        AdConfig j;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "defaultRefreshInterval ", this));
        }
        Q0 j2 = j();
        if (j2 == null || (j = j2.j()) == null) {
            return -1;
        }
        return j.getDefaultRefreshInterval();
    }

    public final boolean B() {
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        C8255OooO0o0.OooO0o(this.s, this.q);
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        C8255OooO0o0.OooO0o(this.t, this.q);
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        C8255OooO0o0.OooO0o(this.s, this.r);
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        C8255OooO0o0.OooO0o(this.t, this.r);
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        K1 k1 = this.q;
        if (k1 != null) {
            k1.E0();
        }
        K1 k12 = this.q;
        if (k12 != null) {
            k12.Q();
        }
        Objects.toString(this.q);
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        K1 k13 = this.r;
        if (k13 != null) {
            k13.E0();
        }
        K1 k14 = this.r;
        if (k14 != null) {
            k14.Q();
        }
        Objects.toString(this.r);
        K1 k15 = this.s;
        if (k15 != null) {
            return k15.E0();
        }
        return false;
    }

    public final boolean C() {
        C5834h m;
        K1 k1 = this.s;
        if (k1 == null || (m = k1.m()) == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(m.p(), MimeTypes.BASE_TYPE_AUDIO);
    }

    public boolean D() {
        return (this.q == null || this.r == null) ? false : true;
    }

    public final void E() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).a(str, O1.a(str, "TAG", "pause ", this));
        }
        K1 k1 = this.s;
        if (k1 != null) {
            k1.F0();
        }
    }

    public final void F() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        K1 k1 = this.q;
        if (k1 != null) {
            k1.H0();
        }
        K1 k12 = this.r;
        if (k12 != null) {
            k12.H0();
        }
    }

    public final void G() throws IllegalStateException {
        K1 k1;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).a(str, O1.a(str, "TAG", "render ", this));
        }
        K1 k12 = this.t;
        if (k12 == null) {
            throw new IllegalStateException(Mc.m);
        } else if (a(this.o, k12.I().toString())) {
            if (v() && (k1 = this.t) != null) {
                k1.e((byte) 1);
            }
            a((byte) 8);
            k12.j0();
        }
    }

    public final void H() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).a(str, O1.a(str, "TAG", "resume ", this));
        }
        K1 k1 = this.s;
        if (k1 != null) {
            k1.G0();
        }
    }

    public final void K() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "swapAdUnits ", this));
        }
        K1 k1 = this.s;
        if (k1 == null) {
            this.s = this.q;
            this.t = this.r;
        } else if (k1.equals(this.q)) {
            this.s = this.r;
            this.t = this.q;
        } else if (k1.equals(this.r)) {
            this.s = this.q;
            this.t = this.r;
        }
    }

    public final void L() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        K1 k1 = this.q;
        if (k1 != null) {
            k1.J0();
        }
        K1 k12 = this.r;
        if (k12 != null) {
            k12.J0();
        }
    }

    public final void a(@NotNull Context context, @NotNull Y9 y9, @NotNull String str, @NotNull String str2) {
        String str3;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y9, "pubSettings");
        C8255OooO0o0.OooOOO0(str, d9.h.O);
        C8255OooO0o0.OooOOO0(str2, "logType");
        C8255OooO0o0.OooOO0o(this.p, "TAG");
        W w = new W("banner");
        if (context instanceof Activity) {
            str3 = "activity";
        } else {
            str3 = "others";
        }
        Y a = w.d(str3).a(y9.a).c(y9.f4446b).a((Map<String, String>) y9.c).a(str).a(y9.d).e(y9.e).b(y9.f).a();
        String str4 = y9.e;
        if (str4 != null) {
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).a();
            }
            a((C5810f5) Ea.a(str2, str4, false));
        }
        K1 k1 = this.q;
        if (k1 == null || this.r == null) {
            this.q = new K1(context, a, this);
            K1 k12 = new K1(context, a, this);
            this.r = k12;
            this.t = this.q;
            this.s = k12;
        } else {
            k1.a(context, a, (E0) this);
            K1 k13 = this.r;
            if (k13 != null) {
                k13.a(context, a, (E0) this);
            }
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            K1 k14 = this.q;
            if (k14 != null) {
                k14.a(p3);
            }
            K1 k15 = this.r;
            if (k15 != null) {
                k15.a(p3);
            }
            C5810f5 p4 = p();
            if (p4 != null) {
                String str5 = this.p;
                C8255OooO0o0.OooOO0o(str5, "TAG");
                ((C5825g5) p4).a(str5, "adding mBannerAdUnit1 to reference tracker");
            }
            B6 b6 = Ea.a;
            K1 k16 = this.q;
            C8255OooO0o0.OooOO0(k16);
            Ea.a(k16, p());
            C5810f5 p5 = p();
            if (p5 != null) {
                String str6 = this.p;
                C8255OooO0o0.OooOO0o(str6, "TAG");
                ((C5825g5) p5).a(str6, "adding mBannerAdUnit2 to reference tracker");
            }
            K1 k17 = this.r;
            C8255OooO0o0.OooOO0(k17);
            Ea.a(k17, p());
        }
        WatermarkData t2 = t();
        if (t2 != null) {
            K1 k18 = this.q;
            if (k18 != null) {
                k18.a(t2);
            }
            K1 k19 = this.r;
            if (k19 != null) {
                k19.a(t2);
            }
        }
    }

    public void b(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "onAdFetchSuccess ", this));
        }
        d(adMetaInfo);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        K1 k1 = this.t;
        if ((k1 != null ? k1.m() : null) == null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                String str2 = this.p;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) p3).b(str2, "backgroundAdUnit ad object is null");
            }
            a((Q0) null, inMobiAdRequestStatus);
            b(2189);
            return;
        }
        C5810f5 p4 = p();
        if (p4 != null) {
            String str3 = this.p;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) p4).a(str3, "Ad fetch successful, calling loadAd()");
        }
        super.b(adMetaInfo);
        s().post(new C6531OooOOO(this, adMetaInfo, 0));
    }

    public void c(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "onAdLoadSucceeded ", this));
        }
        super.c(adMetaInfo);
        a((byte) 0);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).a(str2, "Ad load successful, providing callback");
        }
        s().post(new C6531OooOOO(this, adMetaInfo, 1));
    }

    @Nullable
    public Q0 j() {
        return I() ? this.s : this.t;
    }

    public final boolean x() {
        K1 k1;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "canProceedForSuccess ", this));
        }
        if (!(this.s == null || (k1 = this.t) == null)) {
            k1.Q();
        }
        return true;
    }

    public final boolean y() {
        K1 k1;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "canScheduleRefresh ", this));
        }
        K1 k12 = this.t;
        if (k12 == null) {
            return false;
        }
        Byte valueOf = Byte.valueOf(k12.Q());
        if (valueOf.byteValue() != 4 && valueOf.byteValue() != 1 && valueOf.byteValue() != 2 && ((k1 = this.s) == null || k1.Q() != 7)) {
            return true;
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).a(str2, "Ignoring an attempt to schedule refresh when an ad is already loading or active.");
        }
        return false;
    }

    public final void z() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).a(str, O1.a(str, "TAG", "clear ", this));
        }
        L();
        K1 k1 = this.q;
        if (k1 != null) {
            k1.g();
        }
        this.q = null;
        K1 k12 = this.r;
        if (k12 != null) {
            k12.g();
        }
        this.r = null;
        a((C5810f5) null);
        this.s = null;
        this.t = null;
        a((Boolean) null);
    }

    /* access modifiers changed from: private */
    public static final void b(P1 p1, AdMetaInfo adMetaInfo) {
        Unit unit;
        C8255OooO0o0.OooOOO0(p1, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = p1.p();
        if (p2 != null) {
            String str = p1.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks l = p1.l();
        if (l != null) {
            l.onAdLoadSucceeded(adMetaInfo);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            p1.b(2184);
        }
    }

    public void b() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "onAdDismissed ", this));
        }
        a((byte) 0);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).d(str2, "AdManager state - CREATED");
        }
        super.b();
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b(android.widget.RelativeLayout r6) {
        /*
            r5 = this;
            com.inmobi.media.f5 r0 = r5.p()
            if (r0 == 0) goto L_0x0015
            java.lang.String r1 = r5.p
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "displayInternal "
            java.lang.String r2 = com.inmobi.media.O1.a(r1, r2, r3, r5)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r1, r2)
        L_0x0015:
            com.inmobi.media.K1 r0 = r5.s
            if (r0 != 0) goto L_0x001a
            return
        L_0x001a:
            com.inmobi.media.x r0 = r0.k()
            boolean r1 = r0 instanceof com.inmobi.media.Ya
            r2 = 0
            if (r1 == 0) goto L_0x0026
            com.inmobi.media.Ya r0 = (com.inmobi.media.Ya) r0
            goto L_0x0027
        L_0x0026:
            r0 = r2
        L_0x0027:
            if (r0 != 0) goto L_0x002a
            return
        L_0x002a:
            com.inmobi.media.md r1 = r0.getViewableAd()
            com.inmobi.media.K1 r3 = r5.s
            if (r3 == 0) goto L_0x0042
            com.inmobi.media.Y r3 = r3.I()
            if (r3 == 0) goto L_0x0042
            boolean r3 = r3.p()
            r4 = 1
            if (r3 != r4) goto L_0x0042
            r0.e()
        L_0x0042:
            android.view.View r3 = r1.d()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r1.a((java.util.HashMap) r4)
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0059
            r2 = r0
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L_0x0059:
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            if (r2 != 0) goto L_0x0065
            r6.addView(r3, r0)
            goto L_0x006b
        L_0x0065:
            r2.removeAllViews()
            r2.addView(r3, r0)
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P1.b(android.widget.RelativeLayout):void");
    }

    /* access modifiers changed from: private */
    public static final void a(P1 p1, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(p1, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = p1.p();
        if (p2 != null) {
            String str = p1.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks l = p1.l();
        if (l != null) {
            l.onAdFetchSuccessful(adMetaInfo);
            return;
        }
        C5810f5 p3 = p1.p();
        if (p3 != null) {
            String str2 = p1.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).b(str2, "callback null");
        }
    }

    public void a(int i, int i2, @Nullable Ya ya) {
        ViewParent viewParent;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "onShowNextPodAd ", this));
        }
        super.a(i, i2, ya);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            ((C5825g5) p3).a(str2, C6075x8.a(str2, "TAG", "on Show next pod ad index: ", i));
        }
        InMobiBanner inMobiBanner = null;
        if (ya != null) {
            try {
                viewParent = ya.getParent();
            } catch (Exception unused) {
                K1 k1 = this.s;
                if (k1 != null) {
                    k1.f(i2);
                }
                K1 k12 = this.s;
                if (k12 != null) {
                    k12.b(i2, false);
                    return;
                }
                return;
            }
        } else {
            viewParent = null;
        }
        if (viewParent instanceof InMobiBanner) {
            inMobiBanner = (InMobiBanner) viewParent;
        }
        if (inMobiBanner != null) {
            K1 k13 = this.s;
            if (k13 != null) {
                k13.b(i2, true);
            }
            b((RelativeLayout) inMobiBanner);
            s().post(new OooO0OO(this, i2, 10));
            return;
        }
        K1 k14 = this.s;
        if (k14 != null) {
            k14.f(i2);
        }
        K1 k15 = this.s;
        if (k15 != null) {
            k15.b(i2, false);
        }
    }

    public final void b(short s2) {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "submitAdLoadFailed ", this));
        }
        Q0 j = j();
        if (j != null) {
            j.b(s2);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(P1 p1, int i) {
        C8255OooO0o0.OooOOO0(p1, "this$0");
        K1 k1 = p1.s;
        if (k1 != null) {
            k1.a(i, false);
        }
    }

    public final void a(@NotNull PublisherCallbacks publisherCallbacks, @NotNull String str, boolean z) {
        K1 k1;
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        C8255OooO0o0.OooOOO0(str, d9.h.O);
        C5810f5 p2 = p();
        if (p2 != null) {
            String str2 = this.p;
            ((C5825g5) p2).c(str2, O1.a(str2, "TAG", "load 1 ", this));
        }
        if (C8255OooO0o0.OooO0o(u(), Boolean.FALSE)) {
            b((Q0) this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            K1 k12 = this.t;
            if (k12 != null) {
                k12.a(2006);
            }
            I6.a((byte) 1, this.o, "Cannot call load() API after calling load(byte[])");
            C5810f5 p3 = p();
            if (p3 != null) {
                String str3 = this.p;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) p3).b(str3, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        if (l() == null) {
            b(publisherCallbacks);
        }
        K1 k13 = this.t;
        if (k13 != null && a(this.o, String.valueOf(k13.I()), publisherCallbacks) && (k1 = this.t) != null && k1.e(o())) {
            C5810f5 p4 = p();
            if (p4 != null) {
                String str4 = this.p;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) p4).d(str4, "AdManager state - LOADING");
            }
            a((byte) 1);
            d((AdMetaInfo) null);
            K1 k14 = this.t;
            C8255OooO0o0.OooOO0(k14);
            k14.e(str);
            K1 k15 = this.t;
            C8255OooO0o0.OooOO0(k15);
            k15.e(z);
        }
    }

    public void a(@Nullable byte[] bArr, @NotNull PublisherCallbacks publisherCallbacks) {
        K1 k1;
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).a(str, O1.a(str, "TAG", "load 2 ", this));
        }
        if (C8255OooO0o0.OooO0o(u(), Boolean.TRUE)) {
            I6.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            C5810f5 p3 = p();
            if (p3 != null) {
                String str2 = this.p;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) p3).b(str2, "Cannot call load(byte[]) API after load() API is called");
                return;
            }
            return;
        }
        a(Boolean.FALSE);
        a((byte) 1);
        b(publisherCallbacks);
        if (this.t != null) {
            K1 k12 = this.s;
            if ((k12 == null || !k12.Y()) && (k1 = this.t) != null && k1.e((byte) 1)) {
                C5810f5 p4 = p();
                if (p4 != null) {
                    String str3 = this.p;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    ((C5825g5) p4).a(str3, "timer started - load banner");
                }
                K1 k13 = this.t;
                if (k13 != null) {
                    k13.e0();
                }
                K1 k14 = this.t;
                if (k14 != null) {
                    k14.a(bArr);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull android.widget.RelativeLayout r7) {
        /*
            r6 = this;
            java.lang.String r0 = "banner"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            com.inmobi.media.f5 r0 = r6.p()
            if (r0 == 0) goto L_0x001a
            java.lang.String r1 = r6.p
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "displayAd "
            java.lang.String r2 = com.inmobi.media.O1.a(r1, r2, r3, r6)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r1, r2)
        L_0x001a:
            com.inmobi.media.K1 r0 = r6.s
            r1 = 0
            if (r0 == 0) goto L_0x0024
            com.inmobi.media.x r0 = r0.k()
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            boolean r2 = r0 instanceof com.inmobi.media.Ya
            if (r2 == 0) goto L_0x002c
            com.inmobi.media.Ya r0 = (com.inmobi.media.Ya) r0
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            if (r0 != 0) goto L_0x0030
            return
        L_0x0030:
            com.inmobi.media.md r2 = r0.getViewableAd()
            com.inmobi.media.K1 r3 = r6.s
            if (r3 == 0) goto L_0x0048
            com.inmobi.media.Y r3 = r3.I()
            if (r3 == 0) goto L_0x0048
            boolean r3 = r3.p()
            r4 = 1
            if (r3 != r4) goto L_0x0048
            r0.e()
        L_0x0048:
            android.view.ViewParent r0 = r0.getParent()
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0053
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x0053:
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r3 = -1
            r0.<init>(r3, r3)
            android.view.View r4 = r2.d()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r2.a((java.util.HashMap) r5)
            com.inmobi.media.K1 r2 = r6.t
            if (r2 == 0) goto L_0x006c
            r2.F0()
        L_0x006c:
            com.inmobi.media.K1 r2 = r6.s
            if (r2 == 0) goto L_0x0095
            byte r2 = r2.Q()
            r5 = 8
            if (r2 != r5) goto L_0x0095
            android.view.View r2 = new android.view.View
            android.content.Context r4 = r7.getContext()
            r2.<init>(r4)
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            r4.<init>(r3, r3)
            r2.setLayoutParams(r4)
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2.setBackgroundColor(r3)
            a((android.view.ViewGroup) r1, (android.widget.RelativeLayout) r7, (android.widget.RelativeLayout.LayoutParams) r0, (android.view.View) r2)
            r6.J()
            goto L_0x0098
        L_0x0095:
            a((android.view.ViewGroup) r1, (android.widget.RelativeLayout) r7, (android.widget.RelativeLayout.LayoutParams) r0, (android.view.View) r4)
        L_0x0098:
            com.inmobi.media.K1 r7 = r6.t
            if (r7 == 0) goto L_0x009f
            r7.g()
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P1.a(android.widget.RelativeLayout):void");
    }

    private static final void a(ViewGroup viewGroup, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams, View view) {
        if (viewGroup == null) {
            relativeLayout.addView(view, layoutParams);
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
    }

    public void a(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        super.a(watermarkData);
        K1 k1 = this.q;
        if (k1 != null) {
            k1.a(watermarkData);
        }
        K1 k12 = this.r;
        if (k12 != null) {
            k12.a(watermarkData);
        }
    }

    public final int a(int i, int i2) {
        AdConfig j;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "getRefreshInterval ", this));
        }
        K1 k1 = this.t;
        if (k1 == null || (j = k1.j()) == null) {
            return i2;
        }
        return i < j.getMinimumRefreshInterval() ? j.getMinimumRefreshInterval() : i;
    }

    public final boolean a(long j) {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            ((C5825g5) p2).c(str, O1.a(str, "TAG", "checkForRefreshRate ", this));
        }
        K1 k1 = this.t;
        if (k1 == null) {
            return false;
        }
        AdConfig j2 = k1.j();
        C8255OooO0o0.OooOO0(j2);
        int minimumRefreshInterval = j2.getMinimumRefreshInterval();
        if (SystemClock.elapsedRealtime() - j >= ((long) (minimumRefreshInterval * 1000))) {
            return true;
        }
        a(2175);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).b(str2, "Early refresh request");
        }
        K1 k12 = this.t;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST);
        b((Q0) k12, inMobiAdRequestStatus.setCustomMessage("Ad cannot be refreshed before " + minimumRefreshInterval + " seconds"));
        String str3 = this.p;
        C8255OooO0o0.OooOO0o(str3, "TAG");
        StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
        sb.append(minimumRefreshInterval);
        sb.append(" seconds (AdPlacement Id = ");
        K1 k13 = this.t;
        Y y = null;
        sb.append(k13 != null ? k13.I() : null);
        sb.append(')');
        I6.a((byte) 1, str3, sb.toString());
        C5810f5 p4 = p();
        if (p4 != null) {
            String str4 = this.p;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            StringBuilder sb2 = new StringBuilder("Ad cannot be refreshed before ");
            sb2.append(minimumRefreshInterval);
            sb2.append(" seconds (AdPlacement Id = ");
            K1 k14 = this.t;
            if (k14 != null) {
                y = k14.I();
            }
            sb2.append(y);
            sb2.append(')');
            ((C5825g5) p4).b(str4, sb2.toString());
        }
        return false;
    }
}
