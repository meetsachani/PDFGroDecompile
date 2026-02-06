package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6535OooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Q5 extends Q0 {
    public int M;
    public boolean N;
    public C5832gc O = new C5832gc();
    public Function0 P;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Q5(@NotNull Context context, @NotNull Y y, @Nullable E0 e0) {
        super(context, y, e0);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y, "adPlacement");
        y.l();
        a(context, y, e0);
        c("activity");
    }

    public static final void c(Q5 q5) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        q5.a(q5.r());
    }

    public static final void d(Q5 q5) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        q5.b(q5.r());
    }

    public static final /* synthetic */ String e() {
        return "Q5";
    }

    public final boolean D0() {
        if (f0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", "Some of the dependency libraries for Interstitial not found");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
            return false;
        }
        E0 r = r();
        if (r == null) {
            return false;
        }
        byte Q = Q();
        if (Q == 1) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("InMobiInterstitial", Mc.n + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, 2008);
        } else if (Q == 7 || Q == 6) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("InMobiInterstitial", Mc.j + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 2010);
        } else if (Q != 2) {
            if (4 == Q()) {
                if (W()) {
                    g();
                } else {
                    C5810f5 f5Var4 = this.j;
                    if (f5Var4 != null) {
                        ((C5825g5) f5Var4).a("Q5", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    E0 r2 = r();
                    if (r2 == null) {
                        C5810f5 f5Var5 = this.j;
                        if (f5Var5 != null) {
                            ((C5825g5) f5Var5).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                        }
                    } else {
                        e(r2);
                        f(r2);
                    }
                    return false;
                }
            }
            e0();
            return true;
        } else if ("html".equals(E()) || "htmlUrl".equals(E())) {
            C5810f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                ((C5825g5) f5Var6).b("InMobiInterstitial", Mc.n + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, 2011);
        } else {
            e(r);
        }
        return false;
    }

    public final boolean E0() {
        C5810f5 f5Var;
        C5834h m = m();
        if (m == null) {
            return false;
        }
        AdConfig j = j();
        C8255OooO0o0.OooOO0(j);
        boolean a = m.a(j.getCacheConfig(q()).getTimeToLive());
        if (a && (f5Var = this.j) != null) {
            ((C5825g5) f5Var).b("Q5", "Top ad has expired, failing show of ad.");
        }
        return !a;
    }

    @Nullable
    public Integer F() {
        AdConfig j = j();
        if (j != null) {
            return Integer.valueOf(j.getMinimumRefreshInterval());
        }
        return null;
    }

    public final void F0() {
        C6066x k = k();
        if (k != null) {
            this.N = true;
            k.e();
        }
    }

    @NotNull
    public final C5832gc G0() {
        return this.O;
    }

    public final boolean H0() {
        return Q() == 4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r1.equals("html") != false) goto L_0x0054;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I0() {
        /*
            r5 = this;
            java.lang.String r0 = "Cannot handle markupType: "
            com.inmobi.media.f5 r1 = r5.j
            java.lang.String r2 = "Q5"
            if (r1 == 0) goto L_0x000f
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r3 = "renderAdPostInternetCheck"
            r1.a(r2, r3)
        L_0x000f:
            r5.k0()
            boolean r1 = r5.o0()     // Catch:{ IllegalStateException -> 0x004a }
            if (r1 == 0) goto L_0x0019
            return
        L_0x0019:
            com.inmobi.media.S0 r1 = r5.s()     // Catch:{ IllegalStateException -> 0x004a }
            r1.getClass()     // Catch:{ IllegalStateException -> 0x004a }
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IllegalStateException -> 0x004a }
            r1.g = r3     // Catch:{ IllegalStateException -> 0x004a }
            r5.d0()     // Catch:{ IllegalStateException -> 0x004a }
            java.lang.String r1 = r5.E()     // Catch:{ IllegalStateException -> 0x004a }
            int r3 = r1.hashCode()     // Catch:{ IllegalStateException -> 0x004a }
            r4 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r3 == r4) goto L_0x0064
            r4 = 3213227(0x3107ab, float:4.50269E-39)
            if (r3 == r4) goto L_0x004c
            r4 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r3 == r4) goto L_0x0041
            goto L_0x006c
        L_0x0041:
            java.lang.String r3 = "htmlUrl"
            boolean r1 = r1.equals(r3)     // Catch:{ IllegalStateException -> 0x004a }
            if (r1 != 0) goto L_0x0054
            goto L_0x006c
        L_0x004a:
            r0 = move-exception
            goto L_0x0092
        L_0x004c:
            java.lang.String r3 = "html"
            boolean r1 = r1.equals(r3)     // Catch:{ IllegalStateException -> 0x004a }
            if (r1 == 0) goto L_0x006c
        L_0x0054:
            android.os.Handler r0 = r5.D()     // Catch:{ IllegalStateException -> 0x004a }
            if (r0 == 0) goto L_0x00aa
            oOOO0O0O.o0oo0OOO.OooOOo r1 = new oOOO0O0O.o0oo0OOO.OooOOo     // Catch:{ IllegalStateException -> 0x004a }
            r3 = 1
            r1.<init>(r5, r3)     // Catch:{ IllegalStateException -> 0x004a }
            r0.post(r1)     // Catch:{ IllegalStateException -> 0x004a }
            goto L_0x00aa
        L_0x0064:
            java.lang.String r3 = "inmobiJson"
            boolean r1 = r1.equals(r3)     // Catch:{ IllegalStateException -> 0x004a }
            if (r1 != 0) goto L_0x0086
        L_0x006c:
            com.inmobi.media.f5 r1 = r5.j     // Catch:{ IllegalStateException -> 0x004a }
            if (r1 == 0) goto L_0x00aa
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x004a }
            r3.<init>(r0)     // Catch:{ IllegalStateException -> 0x004a }
            java.lang.String r0 = r5.E()     // Catch:{ IllegalStateException -> 0x004a }
            r3.append(r0)     // Catch:{ IllegalStateException -> 0x004a }
            java.lang.String r0 = r3.toString()     // Catch:{ IllegalStateException -> 0x004a }
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1     // Catch:{ IllegalStateException -> 0x004a }
            r1.a(r2, r0)     // Catch:{ IllegalStateException -> 0x004a }
            goto L_0x00aa
        L_0x0086:
            com.inmobi.media.f5 r0 = r5.j     // Catch:{ IllegalStateException -> 0x004a }
            if (r0 == 0) goto L_0x00aa
            java.lang.String r1 = "Waiting for Vast Processing"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ IllegalStateException -> 0x004a }
            r0.a(r2, r1)     // Catch:{ IllegalStateException -> 0x004a }
            goto L_0x00aa
        L_0x0092:
            com.inmobi.media.f5 r1 = r5.j
            if (r1 == 0) goto L_0x009d
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r3 = "Exception while loading ad."
            r1.a(r2, r3, r0)
        L_0x009d:
            com.inmobi.ads.InMobiAdRequestStatus r0 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r0.<init>(r1)
            r1 = 1
            r2 = 2134(0x856, float:2.99E-42)
            r5.b((com.inmobi.ads.InMobiAdRequestStatus) r0, (boolean) r1, (short) r2)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q5.I0():void");
    }

    public final byte J() {
        return 1;
    }

    public boolean J0() {
        return 2 == Q();
    }

    public final void K0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "submitAdNotReady " + this);
        }
        C5832gc gcVar = this.O;
        S0 s = s();
        C5834h a = this.A ? a(this.x) : m();
        Boolean bool = null;
        String p = a != null ? a.p() : null;
        C6067x0 y = y();
        if (y != null) {
            bool = y.o();
        }
        Boolean bool2 = bool;
        String E = E();
        byte Q = Q();
        new V(s, p, bool2, E, Q);
        gcVar.getClass();
        HashMap hashMap = new HashMap();
        long j = s.c;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(Q == 0 ? 2204 : Q == 1 ? 2205 : Q == 2 ? 2206 : Q == 3 ? 2207 : Q == 6 ? 2208 : Q == 7 ? 2209 : Q == 8 ? (short) 2242 : 2210));
        if (E != null) {
            hashMap.put("markupType", E);
        }
        if (p != null) {
            hashMap.put("creativeType", "\"" + p + '\"');
        }
        if (bool2 != null) {
            hashMap.put("isRewarded", bool2);
        }
        String a2 = s.a();
        if (a2.length() > 0) {
            hashMap.put("metadataBlob", a2);
        }
        hashMap.put("adType", s.a.q());
        hashMap.put("networkType", E3.q());
        hashMap.put("plId", Long.valueOf(s.a.I().l()));
        hashMap.put("isAdLoaded", Boolean.valueOf(gcVar.a));
        String m = s.a.I().m();
        if (m != null) {
            hashMap.put("plType", m);
        }
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdNotReady", hashMap, C5922mc.SDK);
    }

    public final void L0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("InMobiInterstitial", "Successfully loaded Interstitial ad markup in the WebView for placement id: " + I());
        }
        i();
        r0();
    }

    public void a(int i, @NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
    }

    public final short b(Context context) {
        int i;
        try {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", ">>> Starting InMobiAdActivity to display interstitial ad ...");
            }
            C6066x k = k();
            if (k == null) {
                return 2155;
            }
            if ("unknown".equals(k.getMarkupType())) {
                return 2156;
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            int hashCode = k.hashCode();
            InMobiAdActivity.k.put(hashCode, k);
            Intent intent = new Intent(context, InMobiAdActivity.class);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String uuid = UUID.randomUUID().toString();
                C8255OooO0o0.OooOO0o(uuid, "toString(...)");
                HashMap hashMap = S4.a;
                S4.a.put(uuid, new WeakReference(f5Var2));
                intent.putExtra("loggerCacheKey", uuid);
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", hashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            String E = E();
            if (C8255OooO0o0.OooO0o(E, "html")) {
                i = 200;
            } else {
                i = C8255OooO0o0.OooO0o(E, "htmlUrl") ? 202 : 201;
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", i);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            if (context == null) {
                return 2157;
            }
            if (b0()) {
                if (C() == -1) {
                    a(System.currentTimeMillis());
                }
                if (z() > 0) {
                    intent.setFlags(603979776);
                }
            }
            Kb.a.a(context, intent);
            return 0;
        } catch (Exception e) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            return 2154;
        }
    }

    public void c0() {
        if (D0()) {
            super.c0();
        }
    }

    public void g() {
        super.g();
        this.P = null;
    }

    public final void h(@Nullable E0 e0) {
        short b2 = b(t());
        if (e0 == null) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("InMobiInterstitial", "Listener was garbage collected.Unable to give callback");
            }
        } else if (b2 != 0) {
            a(true, b2);
        } else {
            e0.e();
        }
    }

    public final void i(E0 e0) {
        if (e0 == null) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
            a(true, 2151);
            return;
        }
        Function0 function0 = this.P;
        if (function0 != null) {
            function0.invoke();
        } else if (Q() == 8) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q5", "unload has been called on this ad. Dont show. ");
            }
            I6.a((byte) 2, "Q5", "Failed to show Ad as creative has called unload() on the Ad");
            a(true, 2239);
        } else if (!H0()) {
            I6.a((byte) 2, "InMobiInterstitial", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("Q5", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            I6.a((byte) 1, "Q5", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(true, 2152);
        } else {
            g(e0);
            d((byte) 6);
            if (!"html".equals(E()) && !"htmlUrl".equals(E())) {
                A v = v();
                int hashCode = hashCode();
                J5 j5 = new J5(this, e0);
                v.getClass();
                A.a(hashCode, j5);
            } else if (W()) {
                b(e0, 2153);
                C6066x k = k();
                if (k != null) {
                    k.b();
                }
            } else {
                h(e0);
            }
        }
    }

    public final void j(@Nullable E0 e0) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            i(e0);
        } else {
            ((P6) C5914m4.d.getValue()).a.post(new C6530OooOO0o(4, (Object) this, (Object) e0));
        }
    }

    public void j0() {
        if (p0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", "renderAd without internet check");
            }
            I0();
            return;
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("Q5", "renderAd");
        }
        a((Function0) new O5(this), (Function1) new P5(this));
    }

    public void k0() {
        super.k0();
        this.M = 0;
    }

    public void m(@Nullable Ya ya) {
        super.m(ya);
        if (b0()) {
            int indexOf = this.g.indexOf(ya);
            if (indexOf < A()) {
                C5810f5 f5Var = this.j;
                if (f5Var != null) {
                    StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(indexOf, "Ignoring loaded ad with index ", " as current rendering index is ");
                    OooOO0.append(A());
                    ((C5825g5) f5Var).a("Q5", OooOO0.toString());
                    return;
                }
                return;
            }
            B().add(Integer.valueOf(indexOf));
            int i = 0;
            while (i < indexOf) {
                if (this.g.get(i) == null) {
                    i++;
                } else {
                    return;
                }
            }
            if (Q() == 2) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("Q5", C6075x8.a("Q5", "TAG", "Providing success based on index ", indexOf));
                }
                b((byte) 1);
                h(indexOf);
                L0();
            }
        } else if (Q() == 2) {
            b((byte) 1);
            L0();
        }
    }

    public void o(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (!b0()) {
            C0();
        } else if (!a(ya)) {
            C0();
        }
        super.o(ya);
    }

    @NotNull
    public String q() {
        return "int";
    }

    public void q0() {
        E0 r = r();
        if (r != null) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", "callback - onFetchSuccess");
            }
            e(r);
            return;
        }
        b(2188);
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).b("Q5", "listener is null");
        }
    }

    public void r0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).d("Q5", "AdUnit " + this + " state - READY");
        }
        d((byte) 4);
        S0 s = s();
        s.getClass();
        s.i = SystemClock.elapsedRealtime();
        u0();
        z0();
        this.O.a = true;
        E0 r = r();
        if (r != null && r.a()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q5", "signaling Success");
            }
            f(r);
        }
    }

    @Nullable
    public Ya w() {
        Ya w = super.w();
        if (this.N && w != null) {
            w.e();
        }
        return w;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r0 = r0.f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(com.inmobi.media.Q5 r4) {
        /*
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r4.s0()
            boolean r0 = r4.b0()
            if (r0 == 0) goto L_0x0033
            com.inmobi.media.x0 r0 = r4.y()
            r1 = 1
            if (r0 == 0) goto L_0x0021
            java.util.LinkedList r0 = r0.f()
            if (r0 == 0) goto L_0x0021
            int r0 = r0.size()
        L_0x001f:
            r2 = r1
            goto L_0x0023
        L_0x0021:
            r0 = 0
            goto L_0x001f
        L_0x0023:
            if (r2 >= r0) goto L_0x0033
            int r3 = r4.z()
            int r3 = r3 + r1
            r4.g((int) r3)
            r4.s0()
            int r2 = r2 + 1
            goto L_0x0023
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q5.e(com.inmobi.media.Q5):void");
    }

    public void c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "monetizationContext");
        super.c("activity");
    }

    public synchronized void d(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        super.d(ya);
        Handler D = D();
        if (D != null) {
            D.post(new C6535OooOOo(this, 2));
        }
    }

    public final void a(@NotNull C5832gc gcVar) {
        C8255OooO0o0.OooOOO0(gcVar, "<set-?>");
        this.O = gcVar;
    }

    public void a(@Nullable byte[] bArr) {
        if (D0()) {
            super.a(bArr);
        }
    }

    public static final void a(Q5 q5, E0 e0) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        q5.i(e0);
    }

    public synchronized void e(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        super.e(ya);
        Handler D = D();
        if (D != null) {
            D.post(new C6535OooOOo(this, 3));
        }
    }

    public static final void a(Q5 q5, Ya ya, Context context) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        C8255OooO0o0.OooOOO0(ya, "$renderView");
        int indexOf = q5.g.indexOf(ya);
        ArrayList arrayList = q5.g;
        C8255OooO0o0.OooOOO0(arrayList, "list");
        if (indexOf >= 0 && indexOf < arrayList.size()) {
            short b2 = q5.b(context);
            if (b2 != 0) {
                q5.f(indexOf);
            }
            q5.b(indexOf, b2 == 0);
            Handler D = q5.D();
            if (D != null) {
                D.post(new OooO0OO(q5, indexOf, 11));
            }
        }
    }

    public void a(@NotNull Ya ya, @Nullable Context context) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "closeCurrentPodAd " + this);
        }
        if (b0()) {
            Integer higher = B().higher(Integer.valueOf(this.g.indexOf(ya)));
            if (higher != null) {
                a(higher.intValue(), ya, context);
            } else {
                b();
            }
        }
    }

    public void a(@Nullable E0 e0) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a = C5871j6.a("Q5", "TAG", "handleAdScreenDismissed ");
            a.append(Q());
            ((C5825g5) f5Var).c("Q5", a.toString());
        }
        if (Q() == 7) {
            int i = this.M - 1;
            this.M = i;
            if (i == 1) {
                d((byte) 6);
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).d("Q5", "AdUnit " + this + " state - RENDERED");
                }
            }
        } else if (Q() == 6 || Q() == 8) {
            this.M--;
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).a("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + I());
            }
            if (e0 != null) {
                e0.b();
                return;
            }
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    public void b(@Nullable E0 e0) {
        if (Q() == 6) {
            int i = this.M + 1;
            this.M = i;
            if (i == 1) {
                C5810f5 f5Var = this.j;
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("InMobiInterstitial", "Successfully displayed Interstitial for placement id: " + I());
                }
                if (e0 != null) {
                    b((byte) 4);
                    d(e0);
                    return;
                }
                return;
            }
            d((byte) 7);
        } else if (Q() == 7) {
            this.M++;
        }
    }

    public void a(boolean z, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        String m;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q5", "onDidParseAfterFetch - parsingResult - " + z);
        }
        super.a(z, inMobiAdRequestStatus);
        if (Q() == 2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("InMobiInterstitial", "Interstitial ad successfully fetched for placement id: " + I());
            }
            if (C8255OooO0o0.OooO0o(E(), "inmobiJson") && (m = I().m()) != null) {
                B6 b6 = Ea.a;
                C5810f5 f5Var3 = this.j;
                TelemetryConfig.LoggingConfig loggingConfig = Ea.d.getLoggingConfig();
                if (f5Var3 != null) {
                    B6 a = Ea.a("intNative", m, loggingConfig);
                    double b2 = Ea.b("intNative", m, loggingConfig);
                    C5795e5 e5Var = new C5795e5(a, b2);
                    Objects.toString(e5Var);
                    Ca ca = ((C5825g5) f5Var3).a;
                    if (ca != null) {
                        Objects.toString(e5Var);
                        Objects.toString(ca.i);
                        if (!ca.i.get()) {
                            D6 d6 = ca.e;
                            d6.getClass();
                            C8255OooO0o0.OooOOO0(a, "logLevel");
                            d6.a = a;
                            ca.f.a = b2;
                        }
                    }
                }
            }
            q0();
        }
    }

    public final void b(@Nullable E0 e0, short s) {
        a(true, s);
        d((byte) 0);
    }

    public void b() {
        if (b0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", "Closing the ad as closeAll is called");
            }
            Handler D = D();
            if (D != null) {
                D.post(new C6535OooOOo(this, 0));
            }
        }
    }

    public static final void b(Q5 q5) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        C5810f5 f5Var = q5.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", "clearAdPods " + q5);
        }
        if (q5.A) {
            q5.h();
            q5.g.clear();
            q5.w = 0;
            q5.x = 0;
            q5.z.clear();
        }
        C5810f5 f5Var2 = q5.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).c("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + q5.I());
        }
        if (q5.r() != null) {
            E0 r = q5.r();
            if (r != null) {
                r.b();
                return;
            }
            return;
        }
        C5810f5 f5Var3 = q5.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        }
    }

    public void a(@NotNull C5834h hVar, boolean z, short s) {
        C8255OooO0o0.OooOOO0(hVar, "ad");
        if (!z) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
            return;
        }
        try {
            super.a(hVar, z, s);
        } catch (IllegalStateException e) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                StringBuilder a = C5871j6.a("Q5", "TAG", "Exception while onVastProcessCompleted : ");
                a.append(e.getMessage());
                ((C5825g5) f5Var).b("Q5", a.toString());
            }
        }
        C5834h m = m();
        if (m == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 55);
        } else if (m.G()) {
            b(true);
            V();
        } else {
            a(m);
        }
    }

    public void a(@NotNull Y y, boolean z) {
        C8255OooO0o0.OooOOO0(y, "placement");
        super.a(y, z);
        if (!z) {
            if (!C8255OooO0o0.OooO0o(I(), y)) {
                return;
            }
            if (2 == Q() || 4 == Q()) {
                d((byte) 0);
                C5810f5 f5Var = this.j;
                if (f5Var != null) {
                    ((C5825g5) f5Var).d("Q5", "AdUnit " + this + " state - CREATED");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false, 0);
            }
        } else if (C8255OooO0o0.OooO0o(I(), y) && 2 == Q()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q5", "Asset are ready now");
            }
            if (a0()) {
                c(true);
                f();
                return;
            }
            r0();
        }
    }

    public void a(@Nullable Ya ya, short s) {
        super.a(ya, s);
        if (b0()) {
            int indexOf = this.g.indexOf(ya);
            boolean z = false;
            Q0.a(this, indexOf, false, 2, (Object) null);
            int size = this.g.size();
            boolean z2 = true;
            boolean z3 = true;
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = z2;
                    i = -1;
                    break;
                }
                if (!(i == indexOf || this.g.get(i) == null)) {
                    if (B().contains(Integer.valueOf(i))) {
                        break;
                    }
                    z2 = false;
                    z3 = false;
                }
                i++;
            }
            if (i != -1) {
                if (z3 && Q() == 2) {
                    b((byte) 1);
                    h(i);
                    C5810f5 f5Var = this.j;
                    if (f5Var != null) {
                        StringBuilder a = C5871j6.a("Q5", "TAG", "Providing success based on currIndex ");
                        a.append(A());
                        a.append(" as ");
                        a.append(indexOf);
                        a.append(" failed");
                        ((C5825g5) f5Var).a("Q5", a.toString());
                    }
                    L0();
                }
            } else if (z && Q() == 2) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
            }
        } else if (Q() == 2) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    public void a(int i, @NotNull Ya ya, @Nullable Context context) {
        Ya ya2;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (!b0()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("Q5", "Cannot show an pod ad as isPod is not set.");
            }
        } else if (!B().contains(Integer.valueOf(i)) || i <= this.g.indexOf(ya) || i >= this.g.size() || this.g.get(i) == null || ((ya2 = (Ya) this.g.get(i)) != null && !ya2.m0)) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q5", "Cannot show an pod ad with invalid index passed");
            }
            b(this.g.indexOf(ya), false);
        } else {
            if (context == null) {
                context = t();
            }
            super.a(i, ya, context);
            Handler D = D();
            if (D != null) {
                D.post(new C3429HISPj7KHQ7(this, 23, ya, context));
            }
        }
    }

    public static final void a(Q5 q5, int i) {
        C8255OooO0o0.OooOOO0(q5, "this$0");
        q5.a(i, false);
    }

    public boolean a(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (!b0()) {
            return false;
        }
        if (B().higher(Integer.valueOf(this.g.indexOf(ya))) != null) {
            return true;
        }
        return false;
    }

    public void a(byte b2) {
        if (b2 != 1) {
            super.a(b2);
        } else if (!b0()) {
            super.a(b2);
        } else if (Q() != 2) {
            h();
        } else if (B().isEmpty()) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("Q5", "RenderView time out, none of the ad provided success");
            }
            h();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2139);
        } else {
            b((byte) 1);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a = C5871j6.a("Q5", "TAG", "RenderView time out, providing success based on ");
                a.append(B().first());
                ((C5825g5) f5Var2).a("Q5", a.toString());
            }
            Integer first = B().first();
            C8255OooO0o0.OooOO0o(first, "first(...)");
            h(first.intValue());
            L0();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                if (!B().contains(Integer.valueOf(i))) {
                    Q0.a(this, i, false, 2, (Object) null);
                }
            }
        }
    }

    public void a(@NotNull Ya ya, boolean z) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        super.a(ya, z);
        byte Q = Q();
        if (Q == 4) {
            this.P = new N5(this, z ? (short) 2220 : 2219);
        } else if (Q == 6) {
            short s = z ? (short) 2222 : 2221;
            I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("Q5", "RenderProcess of the WebView has crashed. Please create another adUnit");
            }
            Activity fullScreenActivity = ya.getFullScreenActivity();
            if (fullScreenActivity != null) {
                C5810f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str = Ya.P0;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var2).c(str, "fullScreenActivity is not null and finishing");
                }
                fullScreenActivity.finish();
            }
            if (this.M == 0) {
                a(true, s);
                return;
            }
            ya.a(z, s);
            a(r());
        } else if (Q == 7) {
            short s2 = z ? (short) 2224 : 2223;
            I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("Q5", "RenderProcess of the WebView has crashed. Please create another adUnit");
            }
            ya.a(z, s2);
            Activity fullScreenActivity2 = ya.getFullScreenActivity();
            if (fullScreenActivity2 != null) {
                C5810f5 f5Var4 = ya.i;
                if (f5Var4 != null) {
                    String str2 = Ya.P0;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var4).c(str2, "fullScreenActivity is not null and finishing");
                }
                fullScreenActivity2.finish();
            }
            a(r());
        }
    }
}
