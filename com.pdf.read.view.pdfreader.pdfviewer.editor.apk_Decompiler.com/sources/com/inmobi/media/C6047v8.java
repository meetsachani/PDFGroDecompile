package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.ironsource.d9;
import com.ironsource.sv;
import java.util.Map;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.o0oo0OOO.C6565OoooOOO;
import oOOO0O0O.o0oo0OOO.o000oOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.v8  reason: case insensitive filesystem */
public final class C6047v8 extends Mc {
    @NotNull
    private final String o = "InMobi";
    private final String p = "v8";
    @Nullable
    private C7 q;

    public C6047v8(@NotNull PublisherCallbacks publisherCallbacks) {
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        b(publisherCallbacks);
    }

    public static /* synthetic */ void a(C6047v8 v8Var, Y9 y9, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "native";
        }
        v8Var.a(y9, context, z, str);
    }

    @Nullable
    public final String A() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null) {
            return null;
        }
        return n7.c;
    }

    @Nullable
    public final String B() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null) {
            return null;
        }
        return n7.f;
    }

    public final float C() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (!(c7 == null || (k = c7.k()) == null)) {
            Object dataModel = k.getDataModel();
            P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
            if (!(p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null)) {
                return n7.e;
            }
        }
        return 0.0f;
    }

    @Nullable
    public final String D() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null) {
            return null;
        }
        return n7.a;
    }

    @Nullable
    public final JSONObject E() {
        C6066x k;
        O7 o7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null) {
            return null;
        }
        return o7.a;
    }

    public final boolean F() {
        C7 c7 = this.q;
        return c7 != null && c7.Q() == 4;
    }

    public final boolean G() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (!(c7 == null || (k = c7.k()) == null)) {
            Object dataModel = k.getDataModel();
            P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
            if (!(p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null)) {
                return n7.g;
            }
        }
        return false;
    }

    public boolean H() {
        return this.q != null;
    }

    @Nullable
    public final Boolean I() {
        C7 c7 = this.q;
        if (c7 != null) {
            return Boolean.valueOf(c7.k() instanceof A8);
        }
        return null;
    }

    public final void J() {
        C7 c7;
        if (C8255OooO0o0.OooO0o(u(), Boolean.FALSE)) {
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).b(this.o, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        C7 c72 = this.q;
        if (c72 != null && a(this.o, String.valueOf(c72.I()), l()) && (c7 = this.q) != null && c7.e((byte) 1)) {
            C5810f5 p3 = p();
            if (p3 != null) {
                String str = this.p;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) p3).a(str, "internal load timer started");
            }
            a((byte) 1);
            C7 c73 = this.q;
            if (c73 != null) {
                c73.c0();
            }
        }
    }

    public final void K() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "pause called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            C5810f5 f5Var = c7.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).c("C7", d9.h.t0);
            }
            if (c7.Q() == 4 && !(c7.t() instanceof Activity)) {
                C6066x k = c7.k();
                C6018t7 t7Var = k instanceof C6018t7 ? (C6018t7) k : null;
                if (t7Var != null) {
                    t7Var.l();
                }
            }
        }
    }

    public final void L() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).c(str, "reportAdClickAndOpenLandingPage");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            C5810f5 f5Var = c7.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).c("C7", "reportAdClickAndOpenLandingPage");
            }
            C6066x k = c7.k();
            if (k != null) {
                C6018t7 t7Var = k instanceof C6018t7 ? (C6018t7) k : null;
                P7 p7 = t7Var != null ? t7Var.f4569b : null;
                if (p7 instanceof P7) {
                    O7 o7 = p7.p;
                    D7 d7 = o7 != null ? o7.c : null;
                    if (d7 != null) {
                        C5810f5 f5Var2 = c7.j;
                        if (f5Var2 != null) {
                            ((C5825g5) f5Var2).a("C7", "reporting ad click and opening landing page");
                        }
                        t7Var.a((View) null, d7);
                        t7Var.a(d7, true);
                        return;
                    }
                    return;
                }
                return;
            }
            C5810f5 f5Var3 = c7.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("C7", "container is null. ignoring");
            }
        }
    }

    public final void M() {
        C5908ld ldVar;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "resume called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            C5810f5 f5Var = c7.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).c("C7", d9.h.u0);
            }
            if (c7.Q() == 4 && !(c7.t() instanceof Activity)) {
                C6066x k = c7.k();
                C6018t7 t7Var = k instanceof C6018t7 ? (C6018t7) k : null;
                if (t7Var != null) {
                    C5810f5 f5Var2 = t7Var.j;
                    if (f5Var2 != null) {
                        String str2 = t7Var.m;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        ((C5825g5) f5Var2).c(str2, d9.h.u0);
                    }
                    t7Var.u = false;
                    C6019t8 a = C6018t7.a(t7Var.g());
                    if (a != null) {
                        a.c();
                    }
                    t7Var.p();
                    Context d = t7Var.d();
                    if (d != null && (ldVar = t7Var.p) != null) {
                        ldVar.a(d, (byte) 0);
                    }
                }
            }
        }
    }

    public final void N() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).c(str, "takeAction");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            C6018t7 G = c7.G();
            if (G != null) {
                C5810f5 f5Var = G.j;
                if (f5Var != null) {
                    String str2 = G.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var).c(str2, "takeAction");
                }
                D7 d7 = G.E;
                String str3 = G.F;
                Intent intent = G.G;
                Context context = (Context) G.x.get();
                if (d7 != null && str3 != null) {
                    G.a(d7, d7.g, str3, (C6017t6) null);
                } else if (intent != null && context != null) {
                    Kb.a.a(context, intent);
                }
            }
        } else {
            C5810f5 p3 = p();
            if (p3 != null) {
                String str4 = this.p;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) p3).b(str4, "InMobiNative is not initialized. Ignoring takeAction");
            }
        }
    }

    public void b(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).c(str, "onAdFetchSuccess");
        }
        d(adMetaInfo);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        C7 c7 = this.q;
        if (c7 == null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                String str2 = this.p;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) p3).b(str2, "adunit is null. load failed.");
            }
            a((Q0) null, inMobiAdRequestStatus);
        } else if (c7.m() == null) {
            C5810f5 p4 = p();
            if (p4 != null) {
                String str3 = this.p;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) p4).b(str3, "adObject is null. load failed");
            }
            a((Q0) null, inMobiAdRequestStatus);
        } else {
            super.b(adMetaInfo);
            s().post(new C6565OoooOOO(this, adMetaInfo, 1));
            if (!F()) {
                C5810f5 p5 = p();
                if (p5 != null) {
                    String str4 = this.p;
                    C8255OooO0o0.OooOO0o(str4, "TAG");
                    ((C5825g5) p5).a(str4, "ad is ready. start ad render");
                }
                C7 c72 = this.q;
                if (c72 != null) {
                    c72.j0();
                }
            }
        }
    }

    public void c(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).b(str, "onAdLoadSucceeded");
        }
        super.c(adMetaInfo);
        a((byte) 2);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = this.p;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) p3).d(str2, "AdManager state - LOADED");
        }
        s().post(new C6565OoooOOO(this, adMetaInfo, 0));
    }

    public void d() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).b(str, sv.e);
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    public void f() {
        s().post(new o000oOoO(this, 0));
    }

    public void i() {
        s().post(new o000oOoO(this, 2));
    }

    @Nullable
    public Q0 j() {
        return this.q;
    }

    public final void x() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "destroy called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            c7.D0();
        }
        this.q = null;
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    @Nullable
    public final String y() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null) {
            return null;
        }
        return n7.d;
    }

    @Nullable
    public final String z() {
        C6066x k;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (k = c7.k()) == null) {
            return null;
        }
        Object dataModel = k.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.f4398b) == null) {
            return null;
        }
        return n7.f4392b;
    }

    public final void a(@NotNull Y9 y9, @NotNull Context context, boolean z, @NotNull String str) {
        C7 c7;
        C8255OooO0o0.OooOOO0(y9, "pubSettings");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "logType");
        C7 c72 = this.q;
        String str2 = "others";
        if (c72 == null) {
            W a = new W("native").a(y9.a);
            if (context instanceof Activity) {
                str2 = "activity";
            }
            this.q = new C7(context, a.d(str2).c(y9.f4446b).a((Map<String, String>) y9.c).a(y9.d).e(y9.e).b(y9.f).a(), this);
        } else {
            c72.a(context);
            C7 c73 = this.q;
            if (c73 != null) {
                if (context instanceof Activity) {
                    str2 = "activity";
                }
                c73.c(str2);
            }
        }
        if (z) {
            w();
        }
        String str3 = y9.e;
        if (str3 != null) {
            C5810f5 p2 = p();
            if (p2 != null) {
                ((C5825g5) p2).a();
            }
            a((C5810f5) Ea.a(str, str3, false));
            C5810f5 p3 = p();
            if (!(p3 == null || (c7 = this.q) == null)) {
                c7.a(p3);
            }
            C5810f5 p4 = p();
            if (p4 != null) {
                String str4 = this.p;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) p4).a(str4, "adding mNativeAdUnit to referenceTracker");
            }
            C7 c74 = this.q;
            C8255OooO0o0.OooOO0(c74);
            Ea.a(c74, p());
        }
        C5810f5 p5 = p();
        if (p5 != null) {
            String str5 = this.p;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) p5).a(str5, "load called");
        }
        C7 c75 = this.q;
        if (c75 != null) {
            c75.a((Map<String, String>) y9.c);
        }
    }

    public void c() {
        s().post(new o000oOoO(this, 1));
    }

    /* access modifiers changed from: private */
    public static final void c(C6047v8 v8Var) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onVideoSkipped");
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onVideoSkipped();
        }
    }

    /* access modifiers changed from: private */
    public static final void b(C6047v8 v8Var, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onAdLoadSucceeded(adMetaInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void b(C6047v8 v8Var) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onVideoCompleted");
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onVideoCompleted();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(C6047v8 v8Var, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public final void a(@NotNull Y9 y9, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(y9, "pubSettings");
        C8255OooO0o0.OooOOO0(context, "context");
        if (this.q == null) {
            a(this, y9, context, false, (String) null, 8, (Object) null);
        }
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = this.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).c(str, "showOnLockScreen");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            c7.N = true;
        }
    }

    /* access modifiers changed from: private */
    public static final void a(C6047v8 v8Var) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback - onAdImpressed");
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onAdImpressed();
        }
    }

    public void a(boolean z) {
        s().post(new C2023OooOO0O(10, this, z));
    }

    /* access modifiers changed from: private */
    public static final void a(C6047v8 v8Var, boolean z) {
        C8255OooO0o0.OooOOO0(v8Var, "this$0");
        C5810f5 p2 = v8Var.p();
        if (p2 != null) {
            String str = v8Var.p;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) p2).a(str, "callback -onAudioStateChanged - " + z);
        }
        PublisherCallbacks l = v8Var.l();
        if (l != null) {
            l.onAudioStateChanged(z);
        }
    }
}
