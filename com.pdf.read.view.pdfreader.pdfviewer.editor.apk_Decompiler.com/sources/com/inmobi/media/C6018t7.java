package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.facebook.share.internal.ShareConstants;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.HISPj7KHQ7;
import kotlin.text.Regex;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oo0OOO.C6560OoooO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.t7  reason: case insensitive filesystem */
public class C6018t7 implements C6066x, Application.ActivityLifecycleCallbacks {
    public boolean A;
    public int B;
    public C6018t7 C;
    public boolean D;
    public D7 E;
    public String F;
    public Intent G;
    public Ya H;
    public Ya I;
    public C6018t7 J;
    public byte K;
    public C6004s7 L;
    public final A M;
    public final C5962p7 N;
    public final C5902l7 O;
    public final C5977q7 P;
    public final C5887k7 Q;
    public LinkedHashMap R;
    public final String S;
    public final C5947o7 T;
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final P7 f4569b;
    public final String c;
    public final Set d;
    public final long e;
    public final boolean f;
    public final String g;
    public final Z2 h;
    public final C6031u6 i;
    public final C5810f5 j;
    public final C8218SJowARcXwM k = HISPj7KHQ7.Wja3o2vx62(C5932n7.a);
    public final C5990r7 l = new C5990r7(this);
    public final String m = "t7";
    public final HashSet n = new HashSet();
    public final ArrayList o = new ArrayList();
    public C5908ld p;
    public C5783d8 q;
    public boolean r;
    public final AdConfig s;
    public boolean t;
    public boolean u;
    public C6018t7 v;
    public O0 w;
    public WeakReference x;
    public int y;
    public WeakReference z;

    public C6018t7(Context context, byte b2, P7 p7, String str, Set set, AdConfig adConfig, long j2, boolean z2, String str2, Z2 z22, C6031u6 u6Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(p7, "mNativeDataModel");
        C8255OooO0o0.OooOOO0(str, "impressionId");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        C8255OooO0o0.OooOOO0(str2, "creativeId");
        this.a = b2;
        this.f4569b = p7;
        this.c = str;
        this.d = set;
        this.e = j2;
        this.f = z2;
        this.g = str2;
        this.h = z22;
        this.i = u6Var;
        this.j = f5Var;
        this.s = adConfig;
        this.v = this;
        this.x = new WeakReference((Object) null);
        this.y = -1;
        this.N = new C5962p7(this);
        this.O = new C5902l7(this);
        this.P = new C5977q7(this);
        this.Q = new C5887k7(this);
        this.x = new WeakReference(context);
        Kb.a(context, (Application.ActivityLifecycleCallbacks) this);
        H7 h7 = p7.e;
        if (h7 != null) {
            h7.y = System.currentTimeMillis();
        }
        this.K = -1;
        this.M = A.a;
        new Handler(Looper.getMainLooper()).post(new C6560OoooO(this, 0));
        this.S = "native";
        this.T = new C5947o7(this);
    }

    public final D7 a(P7 p7, D7 d7) {
        C8255OooO0o0.OooOOO0(d7, "asset");
        if (p7 == null) {
            return null;
        }
        String str = d7.h;
        if (str.length() == 0) {
            d7.k = 0;
            return d7;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        if (strArr.length == 1) {
            d7.k = a(strArr[0]);
            return d7;
        }
        D7 m2 = p7.m(strArr[0]);
        if (m2 == null) {
            return a(p7.g, d7);
        }
        if (m2.equals(d7)) {
            return null;
        }
        m2.k = a(strArr[1]);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str2 = this.m;
            ((C5825g5) f5Var).a(str2, OooOOO0.OooO0OO(C5871j6.a(str2, "TAG", "Referenced asset ("), m2.f4341b, ')'));
        }
        return m2;
    }

    public final D7 b(P7 p7, D7 d7) {
        C5810f5 f5Var;
        if (p7 == null) {
            return null;
        }
        String str = d7.p;
        String str2 = d7.q;
        D7 a2 = a(d7, p7, str);
        if (a2 == null) {
            a2 = a(d7, p7, str2);
        }
        if (!(a2 == null || (f5Var = this.j) == null)) {
            String str3 = this.m;
            ((C5825g5) f5Var).a(str3, OooOOO0.OooO0OO(C5871j6.a(str3, "TAG", "Referenced asset ("), a2.f4341b, ')'));
        }
        return a2;
    }

    public final boolean c() {
        return this.t;
    }

    public final Context d() {
        Activity f2 = f();
        return f2 != null ? f2 : (Context) this.x.get();
    }

    public final void e() {
    }

    public final Activity f() {
        WeakReference weakReference = this.z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final View g() {
        C5908ld ldVar = this.p;
        if (ldVar != null) {
            return ldVar.b();
        }
        return null;
    }

    public final AdConfig getAdConfig() {
        return this.s;
    }

    public final String getAdType() {
        return this.S;
    }

    public String getCreativeId() {
        return this.g;
    }

    public final Object getDataModel() {
        return this.f4569b;
    }

    public C6052w getFullScreenEventsListener() {
        return this.N;
    }

    public String getImpressionId() {
        return this.c;
    }

    public final String getMarkupType() {
        return "inmobiJson";
    }

    public final byte getPlacementType() {
        return this.a;
    }

    public View getVideoContainerView() {
        return null;
    }

    public C5923md getViewableAd() {
        Context j2 = j();
        if (this.p == null && j2 != null) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "fireLoadedAndServedBeacons");
            }
            H7 h7 = this.f4569b.e;
            if (h7 != null) {
                HashMap a2 = a((D7) h7);
                a((byte) 1, (Map) a2);
                a((byte) 2, (Map) a2);
            }
            this.p = new C5988r5(j2, this, new C5953od(this, this.H, this.j), this.j);
            Set<Hc> set = this.d;
            if (set != null) {
                for (Hc hc : set) {
                    try {
                        if (hc.a == 3) {
                            C5810f5 f5Var2 = this.j;
                            if (f5Var2 != null) {
                                String str2 = this.m;
                                C8255OooO0o0.OooOO0o(str2, "TAG");
                                ((C5825g5) f5Var2).a(str2, "OMID tracker");
                            }
                            Object obj = hc.f4360b.get("omidAdSession");
                            C6104z9 z9Var = obj instanceof C6104z9 ? (C6104z9) obj : null;
                            C5908ld ldVar = this.p;
                            if (z9Var == null || ldVar == null) {
                                C5810f5 f5Var3 = this.j;
                                if (f5Var3 != null) {
                                    String str3 = this.m;
                                    C8255OooO0o0.OooOO0o(str3, "TAG");
                                    ((C5825g5) f5Var3).b(str3, "Did not find a OMID ad session; the OMID decorator will not be applied.");
                                }
                            } else {
                                this.p = this.K == 0 ? new D9(this, ldVar, z9Var, this.j) : new E9(this, ldVar, z9Var, this.j);
                            }
                        }
                    } catch (Exception e2) {
                        C5810f5 f5Var4 = this.j;
                        if (f5Var4 != null) {
                            String str4 = this.m;
                            ((C5825g5) f5Var4).b(str4, Ed.a(e2, C5871j6.a(str4, "TAG", "Exception occurred while creating the Display viewable ad : ")));
                        }
                        C6058w5 w5Var = C6058w5.a;
                        C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                    }
                }
            }
        }
        return this.p;
    }

    public final C5783d8 h() {
        C5908ld ldVar = this.p;
        X7 x7 = null;
        X7 c2 = ldVar != null ? ldVar.c() : null;
        if (c2 instanceof X7) {
            x7 = c2;
        }
        if (x7 != null) {
            this.q = x7.e;
        }
        return this.q;
    }

    public rd i() {
        return this.T;
    }

    public final Context j() {
        return (1 == this.a || k()) ? f() : (Context) this.x.get();
    }

    public boolean k() {
        return this.a == 0 && f() != null;
    }

    public void l() {
        C5908ld ldVar;
        Z0 z0;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, d9.h.t0);
        }
        this.u = true;
        C6019t8 a2 = a(g());
        if (a2 != null) {
            a2.b();
        }
        C5783d8 h2 = h();
        if (!(h2 == null || (z0 = h2.l) == null)) {
            z0.a();
        }
        Context d2 = d();
        if (d2 != null && (ldVar = this.p) != null) {
            ldVar.a(d2, (byte) 1);
        }
    }

    public final void m() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "reportFirstPageRendered");
        }
        H7 b2 = this.f4569b.b(0);
        if (!this.n.contains(0) && b2 != null && !this.t) {
            this.n.add(0);
            b2.y = System.currentTimeMillis();
            if (this.r) {
                HashMap a2 = a((D7) b2);
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "Page-view impression record request");
                }
                b2.a("page_view", a2, (C5902l7) null, this.j);
                return;
            }
            this.o.add(b2);
        }
    }

    public boolean n() {
        return false;
    }

    public final void o() {
        new Handler(Looper.getMainLooper()).post(new C6560OoooO(this, 1));
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onActivityDestroyed");
        }
        C5908ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.a((Context) activity, (byte) 2);
        }
        Z2 z2 = this.h;
        if (z2 != null) {
            z2.b();
        }
        Context context = (Context) this.x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public final void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        C5908ld ldVar;
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (C8255OooO0o0.OooO0o(d(), activity)) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, d9.h.u0);
            }
            this.u = false;
            C6019t8 a2 = a(g());
            if (a2 != null) {
                a2.c();
            }
            p();
            Context d2 = d();
            if (d2 != null && (ldVar = this.p) != null) {
                ldVar.a(d2, (byte) 0);
            }
        }
    }

    public final void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (C8255OooO0o0.OooO0o(d(), activity)) {
            l();
        }
    }

    public final void p() {
        Z0 z0;
        C5783d8 h2 = h();
        if (h2 != null && (z0 = h2.l) != null && !z0.c) {
            z0.c = true;
            z0.a(z0.f4449b);
        }
    }

    public final void q() {
        O0 o0;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "unlockRewards");
        }
        if (n()) {
            this.A = true;
            HashMap hashMap = this.f4569b.h;
            if (hashMap != null && (o0 = this.w) != null) {
                C5810f5 f5Var2 = o0.a.j;
                if (f5Var2 != null) {
                    String e2 = Q0.e();
                    C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                    ((C5825g5) f5Var2).a(e2, "onAdRewardsUnlocked");
                }
                if (!o0.a.Z()) {
                    E0 e0 = (E0) o0.f4395b.get();
                    if (e0 != null) {
                        e0.b((Map) new HashMap(hashMap));
                        return;
                    }
                    C5810f5 f5Var3 = o0.a.j;
                    if (f5Var3 != null) {
                        ((C5825g5) f5Var3).b("InMobi", "Listener was garbage collected.Unable to give callback");
                    }
                }
            }
        }
    }

    public final void setFullScreenActivityContext(Activity activity) {
        this.z = new WeakReference(activity);
    }

    public static final void d(C6018t7 t7Var) {
        C8255OooO0o0.OooOOO0(t7Var, "this$0");
        t7Var.A = true;
        t7Var.b((D7) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v27, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: com.inmobi.media.C8} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(com.inmobi.media.D7 r15) {
        /*
            r14 = this;
            java.lang.String r0 = "Action 3 not valid for asset of type: "
            java.lang.String r1 = "asset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            com.inmobi.media.f5 r1 = r14.j
            java.lang.String r2 = "TAG"
            if (r1 == 0) goto L_0x0019
            java.lang.String r3 = r14.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r4 = "triggerAssetAction"
            r1.c(r3, r4)
        L_0x0019:
            byte r1 = r15.k
            if (r1 != 0) goto L_0x001f
            goto L_0x0240
        L_0x001f:
            r3 = 5
            if (r1 != r3) goto L_0x0024
            goto L_0x0240
        L_0x0024:
            java.lang.String r3 = "window.imraid.broadcastEvent('skip');"
            java.lang.String r4 = "skipToInterActive"
            r5 = 2
            r6 = 1
            if (r1 != r5) goto L_0x006a
            r14.A = r6
            com.inmobi.media.Ya r0 = r14.H
            if (r0 == 0) goto L_0x0043
            com.inmobi.media.f5 r1 = r0.i
            if (r1 == 0) goto L_0x0040
            java.lang.String r5 = com.inmobi.media.Ya.P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r5, r4)
        L_0x0040:
            r0.b((java.lang.String) r3)
        L_0x0043:
            android.view.View r0 = r14.g()
            com.inmobi.media.t8 r0 = a((android.view.View) r0)
            if (r0 == 0) goto L_0x0050
            r0.b()
        L_0x0050:
            r14.b((com.inmobi.media.D7) r15)
            com.inmobi.media.Z2 r15 = r14.h
            if (r15 == 0) goto L_0x0240
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.g
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x0240
            com.inmobi.media.d3 r0 = r15.d
            r0.h = r6
            java.lang.String r15 = r15.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r15)
            goto L_0x0240
        L_0x006a:
            r7 = 3
            java.lang.String r8 = "event"
            java.lang.String r9 = "InMobi"
            if (r1 != r7) goto L_0x016f
            com.inmobi.media.Ya r1 = r14.H     // Catch:{ Exception -> 0x0086 }
            if (r1 == 0) goto L_0x008e
            com.inmobi.media.f5 r3 = r1.i     // Catch:{ Exception -> 0x0086 }
            if (r3 == 0) goto L_0x0089
            java.lang.String r4 = com.inmobi.media.Ya.P0     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = "replayToInterActive"
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ Exception -> 0x0086 }
            r3.a(r4, r7)     // Catch:{ Exception -> 0x0086 }
            goto L_0x0089
        L_0x0086:
            r15 = move-exception
            goto L_0x0148
        L_0x0089:
            java.lang.String r3 = "window.imraid.broadcastEvent('replay');"
            r1.b((java.lang.String) r3)     // Catch:{ Exception -> 0x0086 }
        L_0x008e:
            android.view.View r1 = r14.g()     // Catch:{ Exception -> 0x0086 }
            r3 = 0
            if (r1 == 0) goto L_0x00a6
            android.view.ViewParent r4 = r1.getParent()     // Catch:{ Exception -> 0x0086 }
            boolean r7 = r4 instanceof android.view.ViewGroup     // Catch:{ Exception -> 0x0086 }
            if (r7 == 0) goto L_0x00a0
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4     // Catch:{ Exception -> 0x0086 }
            goto L_0x00a1
        L_0x00a0:
            r4 = r3
        L_0x00a1:
            if (r4 == 0) goto L_0x00a6
            r4.removeView(r1)     // Catch:{ Exception -> 0x0086 }
        L_0x00a6:
            com.inmobi.media.t7 r1 = r14.v     // Catch:{ Exception -> 0x0086 }
            boolean r4 = r1 instanceof com.inmobi.media.C6018t7     // Catch:{ Exception -> 0x0086 }
            if (r4 == 0) goto L_0x00ae
            r4 = r1
            goto L_0x00af
        L_0x00ae:
            r4 = r3
        L_0x00af:
            if (r4 == 0) goto L_0x00d9
            android.view.View r4 = r4.g()     // Catch:{ Exception -> 0x0086 }
            com.inmobi.media.t8 r4 = a((android.view.View) r4)     // Catch:{ Exception -> 0x0086 }
            if (r4 == 0) goto L_0x00d9
            android.animation.ValueAnimator r7 = r4.n     // Catch:{ Exception -> 0x0086 }
            if (r7 == 0) goto L_0x00d9
            boolean r10 = r7.isRunning()     // Catch:{ Exception -> 0x0086 }
            if (r10 != r6) goto L_0x00d9
            long r10 = r4.f     // Catch:{ Exception -> 0x0086 }
            r12 = 1000(0x3e8, float:1.401E-42)
            long r12 = (long) r12     // Catch:{ Exception -> 0x0086 }
            long r10 = r10 * r12
            r7.setCurrentPlayTime(r10)     // Catch:{ Exception -> 0x0086 }
            r7 = 360(0x168, float:5.04E-43)
            float r7 = (float) r7     // Catch:{ Exception -> 0x0086 }
            r10 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 * r10
            r4.l = r7     // Catch:{ Exception -> 0x0086 }
            r4.invalidate()     // Catch:{ Exception -> 0x0086 }
        L_0x00d9:
            java.lang.String r4 = "VIDEO"
            java.lang.String r7 = r15.c     // Catch:{ Exception -> 0x0086 }
            boolean r4 = r4.equals(r7)     // Catch:{ Exception -> 0x0086 }
            if (r4 != 0) goto L_0x0100
            com.inmobi.media.f5 r1 = r14.j     // Catch:{ Exception -> 0x0086 }
            if (r1 == 0) goto L_0x00ff
            java.lang.String r3 = r14.m     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)     // Catch:{ Exception -> 0x0086 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0086 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r15 = r15.c     // Catch:{ Exception -> 0x0086 }
            r4.append(r15)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r15 = r4.toString()     // Catch:{ Exception -> 0x0086 }
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1     // Catch:{ Exception -> 0x0086 }
            r1.b(r3, r15)     // Catch:{ Exception -> 0x0086 }
        L_0x00ff:
            return
        L_0x0100:
            boolean r15 = r1 instanceof com.inmobi.media.A8     // Catch:{ Exception -> 0x0086 }
            if (r15 == 0) goto L_0x0240
            com.inmobi.media.A8 r1 = (com.inmobi.media.A8) r1     // Catch:{ Exception -> 0x0086 }
            android.view.View r15 = r1.getVideoContainerView()     // Catch:{ Exception -> 0x0086 }
            boolean r0 = r15 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x0086 }
            if (r0 == 0) goto L_0x0111
            com.inmobi.media.M8 r15 = (com.inmobi.media.M8) r15     // Catch:{ Exception -> 0x0086 }
            goto L_0x0112
        L_0x0111:
            r15 = r3
        L_0x0112:
            if (r15 == 0) goto L_0x0240
            com.inmobi.media.L8 r15 = r15.getVideoView()     // Catch:{ Exception -> 0x0086 }
            java.lang.Object r0 = r15.getTag()     // Catch:{ Exception -> 0x0086 }
            boolean r1 = r0 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x0086 }
            if (r1 == 0) goto L_0x0123
            r3 = r0
            com.inmobi.media.C8 r3 = (com.inmobi.media.C8) r3     // Catch:{ Exception -> 0x0086 }
        L_0x0123:
            if (r3 == 0) goto L_0x0133
            boolean r0 = r3.c()     // Catch:{ Exception -> 0x0086 }
            if (r0 == 0) goto L_0x012f
            r15.k()     // Catch:{ Exception -> 0x0086 }
            goto L_0x013e
        L_0x012f:
            r15.c()     // Catch:{ Exception -> 0x0086 }
            goto L_0x013e
        L_0x0133:
            byte r0 = r14.a     // Catch:{ Exception -> 0x0086 }
            if (r6 != r0) goto L_0x013b
            r15.k()     // Catch:{ Exception -> 0x0086 }
            goto L_0x013e
        L_0x013b:
            r15.c()     // Catch:{ Exception -> 0x0086 }
        L_0x013e:
            if (r3 == 0) goto L_0x0143
            r14.a((com.inmobi.media.C8) r3)     // Catch:{ Exception -> 0x0086 }
        L_0x0143:
            r15.start()     // Catch:{ Exception -> 0x0086 }
            goto L_0x0240
        L_0x0148:
            com.inmobi.media.f5 r0 = r14.j
            if (r0 == 0) goto L_0x015d
            java.lang.String r1 = r14.m
            java.lang.String r3 = "Encountered unexpected error in handling replay action on video: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r2, r3)
            java.lang.String r2 = com.inmobi.media.Ed.a(r15, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x015d:
            java.lang.String r0 = "SDK encountered unexpected error in replaying video"
            com.inmobi.media.I6.a((byte) r5, (java.lang.String) r9, (java.lang.String) r0)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r15 = com.inmobi.media.C5765c5.a(r15, r8)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r15)
            goto L_0x0240
        L_0x016f:
            if (r1 != r6) goto L_0x01b9
            com.inmobi.media.Ya r15 = r14.H     // Catch:{ Exception -> 0x0186 }
            if (r15 == 0) goto L_0x018d
            com.inmobi.media.f5 r0 = r15.i     // Catch:{ Exception -> 0x0186 }
            if (r0 == 0) goto L_0x0188
            java.lang.String r1 = com.inmobi.media.Ya.P0     // Catch:{ Exception -> 0x0186 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x0186 }
            java.lang.String r3 = "closeToInterActive"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x0186 }
            r0.a(r1, r3)     // Catch:{ Exception -> 0x0186 }
            goto L_0x0188
        L_0x0186:
            r15 = move-exception
            goto L_0x0192
        L_0x0188:
            java.lang.String r0 = "window.imraid.broadcastEvent('close');"
            r15.b((java.lang.String) r0)     // Catch:{ Exception -> 0x0186 }
        L_0x018d:
            r14.a()     // Catch:{ Exception -> 0x0186 }
            goto L_0x0240
        L_0x0192:
            com.inmobi.media.f5 r0 = r14.j
            if (r0 == 0) goto L_0x01a7
            java.lang.String r1 = r14.m
            java.lang.String r3 = "Encountered unexpected error in handling exit action on video: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r2, r3)
            java.lang.String r2 = com.inmobi.media.Ed.a(r15, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x01a7:
            java.lang.String r0 = "SDK encountered unexpected error in exiting video"
            com.inmobi.media.I6.a((byte) r5, (java.lang.String) r9, (java.lang.String) r0)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r15 = com.inmobi.media.C5765c5.a(r15, r8)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r15)
            goto L_0x0240
        L_0x01b9:
            r0 = 4
            if (r1 != r0) goto L_0x0219
            byte r15 = r14.a     // Catch:{ Exception -> 0x01d1 }
            if (r15 != 0) goto L_0x0240
            com.inmobi.media.f5 r15 = r14.j     // Catch:{ Exception -> 0x01d1 }
            if (r15 == 0) goto L_0x01d3
            java.lang.String r0 = r14.m     // Catch:{ Exception -> 0x01d1 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)     // Catch:{ Exception -> 0x01d1 }
            java.lang.String r1 = "launchFullscreen"
            com.inmobi.media.g5 r15 = (com.inmobi.media.C5825g5) r15     // Catch:{ Exception -> 0x01d1 }
            r15.c(r0, r1)     // Catch:{ Exception -> 0x01d1 }
            goto L_0x01d3
        L_0x01d1:
            r15 = move-exception
            goto L_0x01f3
        L_0x01d3:
            com.inmobi.media.t7 r15 = c((com.inmobi.media.C6018t7) r14)     // Catch:{ Exception -> 0x01d1 }
            if (r15 != 0) goto L_0x01da
            goto L_0x0240
        L_0x01da:
            com.inmobi.media.O0 r0 = r15.w     // Catch:{ Exception -> 0x01d1 }
            if (r0 == 0) goto L_0x01e1
            r0.e()     // Catch:{ Exception -> 0x01d1 }
        L_0x01e1:
            com.inmobi.media.A r0 = r14.M     // Catch:{ Exception -> 0x01d1 }
            int r1 = r14.hashCode()     // Catch:{ Exception -> 0x01d1 }
            com.inmobi.media.m7 r3 = new com.inmobi.media.m7     // Catch:{ Exception -> 0x01d1 }
            r3.<init>(r14, r15)     // Catch:{ Exception -> 0x01d1 }
            r0.getClass()     // Catch:{ Exception -> 0x01d1 }
            com.inmobi.media.A.a(r1, r3)     // Catch:{ Exception -> 0x01d1 }
            goto L_0x0240
        L_0x01f3:
            com.inmobi.media.f5 r0 = r14.j
            if (r0 == 0) goto L_0x0208
            java.lang.String r1 = r14.m
            java.lang.String r3 = "Encountered unexpected error in handling fullscreen action "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r2, r3)
            java.lang.String r2 = com.inmobi.media.Ed.a(r15, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x0208:
            java.lang.String r0 = "SDK encountered unexpected error in launching fullscreen ad"
            com.inmobi.media.I6.a((byte) r5, (java.lang.String) r9, (java.lang.String) r0)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r15 = com.inmobi.media.C5765c5.a(r15, r8)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r15)
            goto L_0x0240
        L_0x0219:
            r14.A = r6
            com.inmobi.media.Ya r0 = r14.H
            if (r0 == 0) goto L_0x0230
            com.inmobi.media.f5 r1 = r0.i
            if (r1 == 0) goto L_0x022d
            java.lang.String r5 = com.inmobi.media.Ya.P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r5, r4)
        L_0x022d:
            r0.b((java.lang.String) r3)
        L_0x0230:
            android.view.View r0 = r14.g()
            com.inmobi.media.t8 r0 = a((android.view.View) r0)
            if (r0 == 0) goto L_0x023d
            r0.b()
        L_0x023d:
            r14.b((com.inmobi.media.D7) r15)
        L_0x0240:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6018t7.c(com.inmobi.media.D7):void");
    }

    public void b(View view) {
        O0 o0;
        if (!this.r && !this.t) {
            this.r = true;
            Z2 z2 = this.h;
            if (z2 != null) {
                z2.a();
            }
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).a(str, "A viewable impression is reported on ad view.");
            }
            H7 h7 = this.f4569b.e;
            if (h7 != null) {
                h7.a("Impression", a((D7) h7), this.O, this.j);
            }
            m();
            Iterator it2 = this.o.iterator();
            while (it2.hasNext()) {
                D7 d7 = (D7) it2.next();
                HashMap a2 = a(d7);
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "Page-view impression record request");
                }
                d7.a("page_view", a2, (C5902l7) null, this.j);
            }
            this.o.clear();
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 0);
            }
            C6018t7 c2 = c(this);
            if (c2 != null && (o0 = c2.w) != null) {
                o0.f();
            }
        }
    }

    public final void a(Context context) {
        this.x = new WeakReference(context);
        Kb.a(context, (Application.ActivityLifecycleCallbacks) this);
    }

    public static final void a(C6018t7 t7Var) {
        C8255OooO0o0.OooOOO0(t7Var, "this$0");
        A a2 = t7Var.M;
        int hashCode = t7Var.hashCode();
        C5977q7 q7Var = t7Var.P;
        a2.getClass();
        A.a(hashCode, q7Var);
    }

    public final void a(byte b2, Map map) {
        H7 h7;
        if (!this.t && b2 != 0 && b2 != 3) {
            if (b2 == 1) {
                H7 h72 = this.f4569b.e;
                if (h72 != null) {
                    C5810f5 f5Var = this.j;
                    if (f5Var != null) {
                        String str = this.m;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        ((C5825g5) f5Var).a(str, "reportAdLoad");
                    }
                    h72.a("load", (HashMap) map, (C5902l7) null, this.j);
                }
            } else if (b2 == 2 && (h7 = this.f4569b.e) != null) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "reportAdServed");
                }
                h7.a("client_fill", (HashMap) map, (C5902l7) null, this.j);
            }
        }
    }

    public static final void b(C6018t7 t7Var) {
        C8255OooO0o0.OooOOO0(t7Var, "$it");
        A a2 = t7Var.M;
        int hashCode = t7Var.hashCode();
        C5977q7 q7Var = t7Var.P;
        a2.getClass();
        A.a(hashCode, q7Var);
    }

    public final void a(View view, D7 d7) {
        String str;
        O0 o0;
        C8255OooO0o0.OooOOO0(d7, "asset");
        if (!this.t) {
            m();
            D7 b2 = b(this.f4569b, d7);
            if (b2 != null) {
                HashMap a2 = a(b2);
                a(b2, a2);
                if (!b2.equals(d7)) {
                    a(d7, a2);
                }
            } else {
                C5810f5 f5Var = this.j;
                if (f5Var != null) {
                    String str2 = this.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var).b(str2, "Couldn't find an asset reference for this asset click URL");
                }
                a(d7, a(d7));
            }
            C6018t7 c2 = c(this);
            if (c2 != null) {
                String str3 = d7.p;
                if (str3 != null) {
                    int length = str3.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 <= length) {
                        boolean z3 = C8255OooO0o0.OooOOo(str3.charAt(!z2 ? i2 : length), 32) <= 0;
                        if (!z2) {
                            if (!z3) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else if (!z3) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    str = C5857i7.a(length, 1, str3, i2);
                } else {
                    str = null;
                }
                if (C6083y2.a(str) && (o0 = c2.w) != null) {
                    o0.a();
                }
                D7 a3 = a(this.f4569b, d7);
                if (a3 != null) {
                    if (view != null && ShareConstants.VIDEO_URL.equals(a3.c) && 5 == a3.k) {
                        view.setVisibility(4);
                        d7.v = 4;
                    }
                    c(a3);
                    return;
                }
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str4 = this.m;
                    C8255OooO0o0.OooOO0o(str4, "TAG");
                    ((C5825g5) f5Var2).b(str4, "Couldn't find an asset reference for this asset action! Ignoring the asset action ...");
                }
            }
        }
    }

    public final void b(D7 d7) {
        C5923md viewableAd;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "showEndCard");
        }
        C6018t7 t7Var = this.J;
        if (t7Var == null || g() == null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.m;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "End card container is null; end card will not be shown");
            }
            I6.a((byte) 2, "InMobi", "Failed to show end card");
            a();
            return;
        }
        try {
            View g2 = g();
            C5743ad adVar = null;
            ViewGroup viewGroup = g2 instanceof ViewGroup ? (ViewGroup) g2 : null;
            View a2 = (viewGroup == null || (viewableAd = t7Var.getViewableAd()) == null) ? null : viewableAd.a((View) null, viewGroup, false);
            if (a2 != null) {
                if (viewGroup != null) {
                    viewGroup.addView(a2);
                }
                a2.setClickable(true);
                t7Var.p();
                if (d7 instanceof C8) {
                    C5893kd d2 = ((C8) d7).d();
                    if (d2 != null) {
                        adVar = ((C5878jd) d2).j;
                    }
                    if (adVar != null) {
                        adVar.g = true;
                        return;
                    }
                    return;
                }
                return;
            }
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String str3 = this.m;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "Could not inflate the end card. Closing the ad");
            }
            a();
        } catch (Exception e2) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String str4 = this.m;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).a(str4, "Failed to show end card Exception", e2);
            }
            a();
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public void b() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "destroyContainer");
        }
        if (!this.t) {
            this.t = true;
            Z2 z2 = this.h;
            if (z2 != null) {
                z2.b();
            }
            this.y = -1;
            C6018t7 t7Var = this.C;
            if (t7Var != null) {
                t7Var.a();
            }
            this.w = null;
            C5783d8 h2 = h();
            if (h2 != null) {
                Z0 z0 = h2.l;
                Iterator it2 = z0.f4449b.iterator();
                while (it2.hasNext()) {
                    ((Y0) it2.next()).a.cancel();
                }
                z0.f4449b.clear();
                h2.n = true;
                h2.i.clear();
                h2.p = null;
                C5903l8 l8Var = h2.j;
                if (l8Var != null) {
                    l8Var.destroy();
                }
                h2.j = null;
            }
            this.q = null;
            this.o.clear();
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.e();
            }
            C5908ld ldVar2 = this.p;
            if (ldVar2 != null) {
                ldVar2.a();
            }
            Context context = (Context) this.x.get();
            if (context instanceof Activity) {
                ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
            }
            this.x.clear();
            WeakReference weakReference = this.z;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.H = null;
            C6018t7 t7Var2 = this.J;
            if (t7Var2 != null) {
                t7Var2.b();
            }
            this.J = null;
            A a2 = this.M;
            int hashCode = hashCode();
            a2.getClass();
            SparseArray sparseArray = A.f4327b;
            sparseArray.remove(hashCode);
            sparseArray.size();
        }
    }

    public final D7 a(D7 d7, P7 p7, String str) {
        if (C6055w2.a((Context) this.x.get(), str) || str == null || str.length() == 0) {
            return d7;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        D7 m2 = p7.m(strArr[0]);
        if (m2 == null) {
            return b(p7.g, d7);
        }
        if (m2.equals(d7)) {
            return null;
        }
        if (strArr.length <= 2) {
            m2.l = 1;
        } else {
            m2.l = M7.a(strArr[2]);
        }
        return m2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007a, code lost:
        if (r7.equals("replay") == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0083, code lost:
        if (r7.equals("reload") == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0087, code lost:
        return 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte a(java.lang.String r7) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            java.lang.String r2 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r7 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o(r0, r1, r7, r0, r2)
            int r0 = r7.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x0013:
            if (r3 > r0) goto L_0x0038
            if (r4 != 0) goto L_0x0019
            r5 = r3
            goto L_0x001a
        L_0x0019:
            r5 = r0
        L_0x001a:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r5, r6)
            if (r5 > 0) goto L_0x0028
            r5 = r1
            goto L_0x0029
        L_0x0028:
            r5 = r2
        L_0x0029:
            if (r4 != 0) goto L_0x0032
            if (r5 != 0) goto L_0x002f
            r4 = r1
            goto L_0x0013
        L_0x002f:
            int r3 = r3 + 1
            goto L_0x0013
        L_0x0032:
            if (r5 != 0) goto L_0x0035
            goto L_0x0038
        L_0x0035:
            int r0 = r0 + -1
            goto L_0x0013
        L_0x0038:
            java.lang.String r7 = com.inmobi.media.C5857i7.a(r0, r1, r7, r3)
            int r0 = r7.hashCode()
            switch(r0) {
                case -934641255: goto L_0x007d;
                case -934524953: goto L_0x0074;
                case 0: goto L_0x006e;
                case 3127582: goto L_0x0065;
                case 3443508: goto L_0x005a;
                case 3532159: goto L_0x004f;
                case 110066619: goto L_0x0044;
                default: goto L_0x0043;
            }
        L_0x0043:
            goto L_0x0085
        L_0x0044:
            java.lang.String r0 = "fullscreen"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x004d
            goto L_0x0085
        L_0x004d:
            r1 = 4
            goto L_0x0088
        L_0x004f:
            java.lang.String r0 = "skip"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0058
            goto L_0x0085
        L_0x0058:
            r1 = 2
            goto L_0x0088
        L_0x005a:
            java.lang.String r0 = "play"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0063
            goto L_0x0085
        L_0x0063:
            r1 = 5
            goto L_0x0088
        L_0x0065:
            java.lang.String r0 = "exit"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0088
            goto L_0x0085
        L_0x006e:
            java.lang.String r0 = ""
            r7.equals(r0)
            goto L_0x0085
        L_0x0074:
            java.lang.String r0 = "replay"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0087
            goto L_0x0085
        L_0x007d:
            java.lang.String r0 = "reload"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0087
        L_0x0085:
            r1 = r2
            goto L_0x0088
        L_0x0087:
            r1 = 3
        L_0x0088:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6018t7.a(java.lang.String):byte");
    }

    public final void a(D7 d7, boolean z2) {
        D7 d72 = d7;
        C8255OooO0o0.OooOOO0(d72, "asset");
        P7 p7 = this.f4569b;
        if (p7.q && !this.t) {
            D7 b2 = b(p7, d72);
            if (b2 != null) {
                HashMap a2 = a(b2);
                String str = d72.g;
                C8255OooO0o0.OooOOO0(str, "<set-?>");
                b2.g = str;
                String str2 = null;
                C6017t6 t6Var = ((TelemetryConfig.LandingPageConfig) this.k.getValue()).getNativeEnabled() ? new C6017t6(this.i, C5901l6.a(b2.p), 0, 12) : null;
                C5901l6.a(C5841h6.LPClickStart, t6Var, (Integer) null, 12);
                if (ShareConstants.VIDEO_URL.equals(b2.c) || b2.f) {
                    C5810f5 f5Var = this.j;
                    if (f5Var != null) {
                        String str3 = this.m;
                        C8255OooO0o0.OooOO0o(str3, "TAG");
                        ((C5825g5) f5Var).a(str3, "Asset interaction requested");
                    }
                    String str4 = b2.g;
                    C5908ld ldVar = this.p;
                    if (ldVar != null) {
                        ldVar.a((byte) 4);
                    }
                    if ("NO_ACTION".equals(str4)) {
                        C5901l6.a(C5841h6.LPStartFailed, t6Var, (Integer) 10, 8);
                        return;
                    }
                    String str5 = b2.p;
                    if (2 == b2.l) {
                        C5893kd d2 = ((C8) b2).d();
                        C5743ad adVar = d2 != null ? ((C5878jd) d2).j : null;
                        String str6 = adVar != null ? adVar.c : null;
                        if (str6 != null) {
                            int length = str6.length() - 1;
                            int i2 = 0;
                            boolean z3 = false;
                            while (i2 <= length) {
                                boolean z4 = C8255OooO0o0.OooOOo(str6.charAt(!z3 ? i2 : length), 32) <= 0;
                                if (!z3) {
                                    if (!z4) {
                                        z3 = true;
                                    } else {
                                        i2++;
                                    }
                                } else if (!z4) {
                                    break;
                                } else {
                                    length--;
                                }
                            }
                            str2 = C5857i7.a(length, 1, str6, i2);
                        }
                        if (C6083y2.a(str2)) {
                            str5 = str6;
                        }
                    }
                    if (!C6055w2.a(d(), str5)) {
                        C5810f5 f5Var2 = this.j;
                        if (f5Var2 != null) {
                            String str7 = this.m;
                            C8255OooO0o0.OooOO0o(str7, "TAG");
                            ((C5825g5) f5Var2).b(str7, "Invalid url:" + str5 + " will use fallback");
                        }
                        str5 = b2.q;
                        if (!C6055w2.a(d(), str5)) {
                            C5810f5 f5Var3 = this.j;
                            if (f5Var3 != null) {
                                String str8 = this.m;
                                ((C5825g5) f5Var3).b(str8, C5886k6.a(str8, "TAG", "Invalid fallback url:", str5));
                            }
                            C5901l6.a(C5841h6.LPStartFailed, t6Var, (Integer) 3, 8);
                            return;
                        }
                    }
                    boolean z5 = C5964p9.a;
                    C8255OooO0o0.OooOO0(str5);
                    String a3 = C5964p9.a(str5, a2);
                    Z2 z22 = this.h;
                    if (z22 != null && !z22.g.get()) {
                        z22.d.g = 1;
                        C8255OooO0o0.OooOO0(z22.c);
                    }
                    if (!this.D || z2) {
                        a(b2, str4, a3, t6Var);
                        return;
                    }
                    C6018t7 c2 = c(this);
                    if (c2 != null) {
                        O0 o0 = c2.w;
                        if (o0 != null) {
                            if (!"INAPP".equals(str4) || !C6055w2.a(a3)) {
                                o0.g();
                            } else {
                                o0.e();
                            }
                        }
                        this.E = b2;
                        this.F = a3;
                        return;
                    }
                    return;
                }
                return;
            }
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String str9 = this.m;
                C8255OooO0o0.OooOO0o(str9, "TAG");
                ((C5825g5) f5Var4).b(str9, "Couldn't find an asset reference for this asset click URL");
            }
        }
    }

    public static C6018t7 c(C6018t7 t7Var) {
        C6018t7 t7Var2 = null;
        if (t7Var == null) {
            return null;
        }
        if (t7Var.f() != null || t7Var.equals(t7Var.v)) {
            return t7Var;
        }
        C6018t7 t7Var3 = t7Var.v;
        if (t7Var3 instanceof C6018t7) {
            t7Var2 = t7Var3;
        }
        return c(t7Var2);
    }

    public final void a(D7 d7, HashMap hashMap) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "Click impression record requested");
        }
        if (2 == d7.l) {
            C8 c8 = d7 instanceof C8 ? (C8) d7 : null;
            C5893kd d2 = c8 != null ? c8.d() : null;
            C5743ad adVar = d2 != null ? ((C5878jd) d2).j : null;
            if ((adVar != null ? adVar.c : null) == null || d7.p == null) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "reportAdClick");
                }
                d7.a("click", hashMap, (C5902l7) null, this.j);
            } else if (!adVar.f.isEmpty()) {
                Iterator it2 = adVar.a("click").iterator();
                while (it2.hasNext()) {
                    D7.a((C6033u8) it2.next(), hashMap, (C5902l7) null, this.j);
                }
            }
        } else {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String str3 = this.m;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "reportAdClick");
            }
            d7.a("click", hashMap, (C5902l7) null, this.j);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
        if ("card_scrollable".equalsIgnoreCase(r1.f4341b) != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.HashMap a(com.inmobi.media.D7 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "asset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 4
            r0.<init>(r1)
            boolean r1 = r8.t
            if (r1 == 0) goto L_0x0010
            return r0
        L_0x0010:
            boolean r1 = r9 instanceof com.inmobi.media.H7
            java.lang.String r2 = "card_scrollable"
            if (r1 == 0) goto L_0x0022
            r1 = r9
            com.inmobi.media.H7 r1 = (com.inmobi.media.H7) r1
            java.lang.String r3 = r1.f4341b
            boolean r3 = r2.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0022
            goto L_0x003f
        L_0x0022:
            com.inmobi.media.H7 r9 = r9.r
            boolean r1 = r9 instanceof com.inmobi.media.H7
            r3 = 0
            if (r1 == 0) goto L_0x002b
            r1 = r9
            goto L_0x002c
        L_0x002b:
            r1 = r3
        L_0x002c:
            if (r1 == 0) goto L_0x003e
            java.lang.String r9 = r1.f4341b
            boolean r9 = r2.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x0037
            goto L_0x003f
        L_0x0037:
            com.inmobi.media.H7 r1 = r1.r
            boolean r9 = r1 instanceof com.inmobi.media.H7
            if (r9 == 0) goto L_0x002b
            goto L_0x002c
        L_0x003e:
            r1 = r3
        L_0x003f:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            if (r1 == 0) goto L_0x004e
            long r6 = r1.y
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x004e
            r2 = r6
        L_0x004e:
            com.inmobi.media.P7 r9 = r8.f4569b
            com.inmobi.media.H7 r9 = r9.e
            if (r9 == 0) goto L_0x0056
            long r4 = r9.y
        L_0x0056:
            java.lang.String r9 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "$LTS"
            r0.put(r1, r9)
            java.lang.String r9 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "$STS"
            r0.put(r1, r9)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "$TS"
            r0.put(r1, r9)
            com.inmobi.media.P7 r9 = r8.f4569b
            java.util.Map r9 = r9.t
            if (r9 != 0) goto L_0x0080
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
        L_0x0080:
            r0.putAll(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6018t7.a(com.inmobi.media.D7):java.util.HashMap");
    }

    public static C6019t8 a(View view) {
        KeyEvent.Callback findViewWithTag = view != null ? view.findViewWithTag("timerView") : null;
        if (findViewWithTag instanceof C6019t8) {
            return (C6019t8) findViewWithTag;
        }
        return null;
    }

    public final void a(C8 c8) {
        C5893kd d2 = c8.d();
        C5743ad adVar = d2 != null ? ((C5878jd) d2).j : null;
        if (adVar != null && adVar.g) {
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).a(str, "Invoking close end card trackers.");
            }
            Iterator it2 = adVar.a("closeEndCard").iterator();
            while (it2.hasNext()) {
                D7.a((C6033u8) it2.next(), a((D7) c8), (C5902l7) null, this.j);
            }
            adVar.g = false;
        }
    }

    public final void a() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "dismissCurrentViewContainer");
        }
        if (!this.t) {
            try {
                C6018t7 c2 = c(this);
                if (c2 != null) {
                    c2.q();
                    InMobiAdActivity.k.remove(c2.hashCode());
                    if (c2 instanceof A8) {
                        View videoContainerView = c2.getVideoContainerView();
                        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m8 != null) {
                            L8 videoView = m8.getVideoView();
                            Object tag = videoView.getTag();
                            if (tag instanceof C8) {
                                HashMap hashMap = ((C8) tag).t;
                                hashMap.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                                hashMap.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                                D7 d7 = ((C8) tag).w;
                                if (d7 instanceof C8) {
                                    ((C8) d7).a((C8) tag);
                                }
                                a((C8) tag);
                            }
                        }
                    }
                    WeakReference weakReference = c2.z;
                    Context context = weakReference != null ? (Activity) weakReference.get() : null;
                    if (context instanceof InMobiAdActivity) {
                        ((InMobiAdActivity) context).e = true;
                        ((InMobiAdActivity) context).finish();
                        int i2 = this.y;
                        if (i2 != -1) {
                            ((InMobiAdActivity) context).overridePendingTransition(0, i2);
                        }
                    }
                    C6018t7 t7Var = this.v;
                    if (!(t7Var instanceof C6018t7)) {
                        t7Var = null;
                    }
                    if (t7Var != null) {
                        t7Var.C = null;
                        new Handler(Looper.getMainLooper()).post(new C6560OoooO(t7Var, 2));
                    }
                }
            } catch (Exception e2) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    ((C5825g5) f5Var2).b(str2, Ed.a(e2, C5871j6.a(str2, "TAG", "Encountered unexpected error in handling exit action on video: ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x010c A[Catch:{ Exception -> 0x0117 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x010d A[Catch:{ Exception -> 0x0117 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.inmobi.media.D7 r20, java.lang.String r21, java.lang.String r22, com.inmobi.media.C6017t6 r23) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r21
            r10 = r22
            r11 = r23
            java.lang.String r3 = "asset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)
            java.lang.String r3 = "interactionMode"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.lang.String r3 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r3)
            com.inmobi.media.f5 r3 = r1.j
            java.lang.String r12 = "TAG"
            if (r3 == 0) goto L_0x002b
            java.lang.String r4 = r1.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r12)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r5 = "openUrl"
            r3.c(r4, r5)
        L_0x002b:
            java.lang.String r3 = "EMBEDDED"
            boolean r3 = r3.equals(r2)
            java.lang.String r4 = "IN_CUSTOM"
            r13 = 12
            r14 = 8
            r15 = 0
            if (r3 == 0) goto L_0x005f
            if (r11 != 0) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r11.g = r4
        L_0x003f:
            java.lang.Integer r0 = r1.a((java.lang.String) r10, (com.inmobi.media.D7) r0, (com.inmobi.media.C6017t6) r11)
            if (r0 == 0) goto L_0x0055
            int r0 = r0.intValue()
            com.inmobi.media.h6 r2 = com.inmobi.media.C5841h6.LPBrowserOpenFailed
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r2, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r0, (int) r14)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0056
        L_0x0055:
            r0 = r15
        L_0x0056:
            if (r0 != 0) goto L_0x01a8
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r15, (int) r13)
            goto L_0x01a8
        L_0x005f:
            java.lang.String r3 = "INAPP"
            boolean r2 = r3.equals(r2)
            java.lang.String r9 = "EX_NATIVE"
            if (r2 == 0) goto L_0x0144
            com.inmobi.media.f5 r2 = r1.j
            if (r2 == 0) goto L_0x0079
            java.lang.String r3 = r1.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r5 = "openUrlInCCT"
            r2.c(r3, r5)
        L_0x0079:
            java.lang.ref.WeakReference r2 = r1.x
            java.lang.Object r2 = r2.get()
            r8 = r2
            android.content.Context r8 = (android.content.Context) r8
            if (r8 != 0) goto L_0x0086
            goto L_0x01a8
        L_0x0086:
            android.app.Activity r2 = r19.f()
            if (r2 != 0) goto L_0x0093
            com.inmobi.media.O0 r2 = r1.w
            if (r2 == 0) goto L_0x0093
            r2.e()
        L_0x0093:
            java.lang.String r2 = com.inmobi.media.C6000s3.a(r8)
            com.inmobi.commons.core.configs.AdConfig r3 = r1.s     // Catch:{ Exception -> 0x00c6 }
            boolean r3 = r3.isCCTEnabled()     // Catch:{ Exception -> 0x00c6 }
            if (r2 == 0) goto L_0x00a1
            if (r3 != 0) goto L_0x00a6
        L_0x00a1:
            r17 = r8
            r18 = r9
            goto L_0x00cc
        L_0x00a6:
            com.inmobi.media.h2 r0 = new com.inmobi.media.h2     // Catch:{ Exception -> 0x00c6 }
            com.inmobi.media.k7 r6 = r1.Q     // Catch:{ Exception -> 0x00c6 }
            com.inmobi.media.r7 r7 = r1.l     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r16 = "NATIVE"
            r4 = 0
            r2 = r0
            r3 = r22
            r5 = r8
            r17 = r8
            r8 = r23
            r18 = r9
            r9 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x00c3 }
            r0.a()     // Catch:{ Exception -> 0x00c3 }
            goto L_0x01a8
        L_0x00c3:
            r0 = move-exception
        L_0x00c4:
            r2 = r0
            goto L_0x0101
        L_0x00c6:
            r0 = move-exception
            r17 = r8
            r18 = r9
            goto L_0x00c4
        L_0x00cc:
            com.inmobi.media.f5 r2 = r1.j     // Catch:{ Exception -> 0x00c3 }
            if (r2 == 0) goto L_0x00dc
            java.lang.String r3 = r1.m     // Catch:{ Exception -> 0x00c3 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)     // Catch:{ Exception -> 0x00c3 }
            java.lang.String r5 = "ChromeCustomTab fallback to Embedded"
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x00c3 }
            r2.a(r3, r5)     // Catch:{ Exception -> 0x00c3 }
        L_0x00dc:
            if (r11 != 0) goto L_0x00df
            goto L_0x00e1
        L_0x00df:
            r11.g = r4     // Catch:{ Exception -> 0x00c3 }
        L_0x00e1:
            java.lang.Integer r0 = r1.a((java.lang.String) r10, (com.inmobi.media.D7) r0, (com.inmobi.media.C6017t6) r11)     // Catch:{ Exception -> 0x00c3 }
            if (r0 == 0) goto L_0x00f7
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x00c3 }
            com.inmobi.media.h6 r2 = com.inmobi.media.C5841h6.LPBrowserOpenFailed     // Catch:{ Exception -> 0x00c3 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x00c3 }
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r2, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r0, (int) r14)     // Catch:{ Exception -> 0x00c3 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x00c3 }
            goto L_0x00f8
        L_0x00f7:
            r0 = r15
        L_0x00f8:
            if (r0 != 0) goto L_0x01a8
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess     // Catch:{ Exception -> 0x00c3 }
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r15, (int) r13)     // Catch:{ Exception -> 0x00c3 }
            goto L_0x01a8
        L_0x0101:
            com.inmobi.media.r7 r0 = r1.l     // Catch:{ Exception -> 0x0117 }
            java.lang.String r3 = "NATIVE"
            r4 = r17
            com.inmobi.media.C6055w2.a((android.content.Context) r4, (java.lang.String) r10, (com.inmobi.media.Aa) r0, (java.lang.String) r3)     // Catch:{ Exception -> 0x0117 }
            if (r11 != 0) goto L_0x010d
            goto L_0x0111
        L_0x010d:
            r3 = r18
            r11.g = r3     // Catch:{ Exception -> 0x0117 }
        L_0x0111:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess     // Catch:{ Exception -> 0x0117 }
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r15, (int) r13)     // Catch:{ Exception -> 0x0117 }
            goto L_0x0133
        L_0x0117:
            r0 = move-exception
            com.inmobi.media.f5 r3 = r1.j
            if (r3 == 0) goto L_0x0128
            java.lang.String r4 = r1.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r12)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r5 = "Exception occurred while opening External "
            r3.a(r4, r5, r0)
        L_0x0128:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPBrowserOpenFailed
            r3 = 9
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r3, (int) r14)
        L_0x0133:
            com.inmobi.media.f5 r0 = r1.j
            if (r0 == 0) goto L_0x01a8
            java.lang.String r3 = r1.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r4 = "Fallback to External while opening cct"
            r0.a(r3, r4, r2)
            goto L_0x01a8
        L_0x0144:
            r3 = r9
            java.lang.String r2 = r0.q
            com.inmobi.media.f5 r4 = r1.j
            if (r4 == 0) goto L_0x0157
            java.lang.String r5 = r1.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r12)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r6 = "openUrlUsingExternalBrowser"
            r4.c(r5, r6)
        L_0x0157:
            java.lang.ref.WeakReference r4 = r1.x
            java.lang.Object r4 = r4.get()
            if (r4 != 0) goto L_0x0160
            goto L_0x01a8
        L_0x0160:
            if (r11 != 0) goto L_0x0163
            goto L_0x0165
        L_0x0163:
            r11.g = r3
        L_0x0165:
            java.lang.ref.WeakReference r3 = r1.x
            java.lang.Object r3 = r3.get()
            android.content.Context r3 = (android.content.Context) r3
            com.inmobi.media.r7 r4 = r1.l
            java.lang.String r3 = com.inmobi.media.C6055w2.a((android.content.Context) r3, (com.inmobi.media.C5990r7) r4, (java.lang.String) r10, (java.lang.String) r2)
            if (r3 == 0) goto L_0x019e
            com.inmobi.media.t7 r4 = c((com.inmobi.media.C6018t7) r19)
            if (r4 != 0) goto L_0x017c
            goto L_0x01a8
        L_0x017c:
            com.inmobi.media.O0 r4 = r4.w
            boolean r5 = r1.D
            if (r5 != 0) goto L_0x0187
            if (r4 == 0) goto L_0x0187
            r4.g()
        L_0x0187:
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0198
            java.util.HashMap r2 = r19.a((com.inmobi.media.D7) r20)
            com.inmobi.media.f5 r3 = r1.j
            java.lang.String r4 = "TRACKER_EVENT_TYPE_FALLBACK_URL"
            r0.a((java.lang.String) r4, (java.util.HashMap) r2, (com.inmobi.media.C5902l7) r15, (com.inmobi.media.C5810f5) r3)
        L_0x0198:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r15, (int) r13)
            goto L_0x01a8
        L_0x019e:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPBrowserOpenFailed
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r11, (java.lang.Integer) r2, (int) r14)
        L_0x01a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6018t7.a(com.inmobi.media.D7, java.lang.String, java.lang.String, com.inmobi.media.t6):void");
    }

    public final Integer a(String str, D7 d7, C6017t6 t6Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(d7, "asset");
        try {
            Context context = (Context) this.x.get();
            if (context == null) {
                return 7;
            }
            if (!C6055w2.a(str)) {
                return 10;
            }
            C5810f5 f5Var = this.j;
            if (f5Var != null) {
                String str2 = this.m;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var).c(str2, "openUrlUsingEmbeddedBrowser");
            }
            InMobiAdActivity.l = null;
            C6004s7 s7Var = this.L;
            if (s7Var == null) {
                s7Var = new C6004s7(this);
                this.L = s7Var;
            }
            InMobiAdActivity.m = s7Var;
            Intent intent = new Intent(context, InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            intent.putExtra(d9.j, this.e);
            intent.putExtra("creativeId", getCreativeId());
            intent.putExtra("impressionId", getImpressionId());
            intent.putExtra("allowAutoRedirection", this.f);
            if (t6Var != null) {
                intent.putExtra("lpTelemetryControlInfo", t6Var);
            }
            if (d7.i) {
                intent.putExtra("supportLockScreen", true);
            }
            Kb.a.a(context, intent);
            return null;
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str3 = this.m;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var2).a(str3, "Error while opening Embedded Browser", e2);
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return 9;
        }
    }
}
