package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h;
import com.applovin.impl.i;
import com.applovin.impl.l2;
import com.applovin.impl.m3;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.o1;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.internal.OooO0o;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooOoO.C3420DxDJysLV5r;
import oOOO0O0O.o00ooOoO.C3423eyd3OXAZgV;

public class MaxFullscreenAdImpl extends a implements a.C0016a, i.b {
    private final a a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference f3380b;
    private final b c;
    private final com.applovin.impl.mediation.b d;
    /* access modifiers changed from: private */
    public final Object e = new Object();
    /* access modifiers changed from: private */
    public t2 f = null;
    private c g = c.IDLE;
    /* access modifiers changed from: private */
    public final AtomicBoolean h = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final AtomicBoolean i = new AtomicBoolean();
    private boolean j;
    /* access modifiers changed from: private */
    public boolean k;
    private String l;
    private String m;
    private WeakReference n = new WeakReference((Object) null);
    private WeakReference o = new WeakReference((Object) null);
    private WeakReference p = new WeakReference((Object) null);

    public interface a {
        Activity getActivity();
    }

    public enum c {
        IDLE,
        LOADING,
        READY,
        SHOWING,
        DESTROYED
    }

    public MaxFullscreenAdImpl(String str, MaxAdFormat maxAdFormat, a aVar, String str2, k kVar, Context context) {
        super(str, maxAdFormat, str2, kVar);
        this.a = aVar;
        this.c = createAdListenerWrapper();
        this.d = new com.applovin.impl.mediation.b(kVar);
        this.f3380b = new WeakReference(context);
        kVar.j().a((i.b) this);
        o.g(str2, "Created new " + str2 + " (" + this + ")");
    }

    public b createAdListenerWrapper() {
        return new b();
    }

    public void destroy() {
        a(c.DESTROYED, (Runnable) new C3381OooO0Oo(this, 12));
    }

    public boolean isReady() {
        boolean z;
        synchronized (this.e) {
            try {
                t2 t2Var = this.f;
                z = t2Var != null && t2Var.U() && this.g == c.READY;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!z) {
            this.sdk.I().c(this.adUnitId);
        }
        return z;
    }

    public void loadAd() {
        loadAd(h.PUBLISHER_INITIATED);
    }

    public void onAdExpired(o1 o1Var) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Ad expired " + getAdUnitId());
        }
        this.h.set(true);
        a aVar = this.a;
        Activity activity = aVar != null ? aVar.getActivity() : null;
        if (activity == null && (activity = this.sdk.e().b()) == null) {
            c();
            this.c.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
            return;
        }
        this.extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
        this.sdk.X().loadAd(this.adUnitId, (String) null, this.adFormat, h.EXPIRED, this.localExtraParameters, this.extraParameters, activity, this.c);
    }

    public void onCreativeIdGenerated(String str, String str2) {
        t2 t2Var = this.f;
        if (t2Var != null && t2Var.O().equalsIgnoreCase(str)) {
            this.f.h(str2);
            l2.b(this.adReviewListener, str2, (MaxAd) this.f);
        }
    }

    public void showAd(String str, String str2, Activity activity) {
        t2 t2Var;
        List b2 = this.sdk.s0().b();
        if (!this.sdk.s0().d() || b2 == null || (t2Var = this.f) == null || b2.contains(t2Var.c())) {
            if (activity == null) {
                activity = this.sdk.u0();
            }
            Activity activity2 = activity;
            if (a(activity2, str)) {
                a(c.SHOWING, (Runnable) new C3377HISPj7KHQ7(9, str, (Object) this, (Object) str2, (Object) activity2));
                return;
            }
            return;
        }
        String str3 = "Attempting to show ad from <" + this.f.c() + "> which is not in the list of selected ad networks " + b2;
        o.h(this.tag, str3);
        a(c.IDLE, (Runnable) new C3423eyd3OXAZgV(this, str3, 2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append("{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        Object obj = this.adListener;
        if (obj == this.a) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", revenueListener=");
        sb.append(this.revenueListener);
        sb.append(", requestListener");
        sb.append(this.requestListener);
        sb.append(", adReviewListener");
        sb.append(this.adReviewListener);
        sb.append(", isReady=");
        sb.append(isReady());
        sb.append('}');
        return sb.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        synchronized (this.e) {
            try {
                if (this.f != null) {
                    if (o.a()) {
                        o oVar = this.logger;
                        String str = this.tag;
                        oVar.a(str, "Destroying ad for '" + this.adUnitId + "'; current ad: " + this.f + "...");
                    }
                    this.sdk.X().destroyAd(this.f);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.sdk.j().b((i.b) this);
        this.d.a();
        super.destroy();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        t2 t2Var = this.f;
        a((MaxAd) t2Var);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb.append(t2Var);
            sb.append(", error=");
            sb.append(maxErrorImpl);
            sb.append("), listener=");
            C3038OoooO.OooOOOO(sb, this.adListener, oVar, str2);
        }
        l2.a(this.adListener, (MaxAd) t2Var, (MaxError) maxErrorImpl, true);
        this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, t2Var);
    }

    /* access modifiers changed from: private */
    public void d() {
        Activity activity = (Activity) this.n.get();
        if (activity == null) {
            activity = this.sdk.u0();
        }
        Activity activity2 = activity;
        if (this.j) {
            showAd(this.l, this.m, (ViewGroup) this.o.get(), (Lifecycle) this.p.get(), activity2);
            return;
        }
        showAd(this.l, this.m, activity2);
    }

    public void loadAd(h hVar) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Loading ad for '" + this.adUnitId + "'...");
        }
        if (this.g == c.DESTROYED) {
            boolean c2 = a7.c(this.sdk);
            this.sdk.E().a(y1.w0, "attemptingToLoadDestroyedAd", (Map) CollectionUtils.hashMap("details", "debug=" + c2));
            if (c2) {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (isReady()) {
            if (o.a()) {
                o oVar2 = this.logger;
                String str2 = this.tag;
                oVar2.a(str2, "An ad is already loaded for '" + this.adUnitId + "'");
            }
            if (o.a()) {
                o oVar3 = this.logger;
                String str3 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                sb.append(this.f);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, this.adListener, oVar3, str3);
            }
            l2.f(this.adListener, (MaxAd) this.f, true);
            return;
        }
        a aVar = this.a;
        a(c.LOADING, (Runnable) new C3377HISPj7KHQ7((Object) this, aVar != null ? aVar.getActivity() : null, (Object) (Context) this.f3380b.get(), (Object) hVar, 8));
    }

    public class b implements MaxAdListener, MaxAdRevenueListener, a.C0012a {
        public b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(String str, MaxError maxError) {
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str2 = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoadFailed(adUnitId=");
                sb.append(str);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str2);
            }
            l2.a(MaxFullscreenAdImpl.this.adListener, str, maxError, true);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(MaxAd maxAd) {
            if (MaxFullscreenAdImpl.this.k) {
                MaxFullscreenAdImpl.this.d();
                return;
            }
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str);
            }
            l2.f(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        public void onAdClicked(MaxAd maxAd) {
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdClicked(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str);
            }
            l2.a(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            boolean h = MaxFullscreenAdImpl.this.k;
            boolean unused = MaxFullscreenAdImpl.this.k = false;
            MaxFullscreenAdImpl.this.a(c.IDLE, (Runnable) new OooO0o(1, this, maxAd, (t2) maxAd, maxError, h));
        }

        public void onAdDisplayed(MaxAd maxAd) {
            t2 t2Var = (t2) maxAd;
            boolean unused = MaxFullscreenAdImpl.this.k = false;
            MaxFullscreenAdImpl.this.sdk.f().a((o1) t2Var);
            Integer num = (Integer) MaxFullscreenAdImpl.this.sdk.a(g3.M7);
            if (num.intValue() > 0) {
                MaxFullscreenAdImpl.this.sdk.q0().b(new f6(MaxFullscreenAdImpl.this.sdk, "ReportAdHiddenCallbackNotCalled", new C3419BsUTWEAMAI(0, this, t2Var)), r5.b.TIMEOUT, TimeUnit.SECONDS.toMillis((long) num.intValue()));
            }
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayed(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str);
            }
            l2.c(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        public void onAdHidden(MaxAd maxAd) {
            boolean unused = MaxFullscreenAdImpl.this.k = false;
            MaxFullscreenAdImpl.this.a(c.IDLE, (Runnable) new C3420DxDJysLV5r(this, maxAd, 0));
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxFullscreenAdImpl.this.c();
            MaxFullscreenAdImpl.this.a(c.IDLE, (Runnable) new SJowARcXwM(this, 29, str, maxError));
        }

        public void onAdLoaded(MaxAd maxAd) {
            t2 b2;
            synchronized (MaxFullscreenAdImpl.this.e) {
                b2 = MaxFullscreenAdImpl.this.f;
            }
            MaxFullscreenAdImpl.this.sdk.I().a(MaxFullscreenAdImpl.this.adUnitId);
            MaxFullscreenAdImpl.this.a((t2) maxAd);
            if (MaxFullscreenAdImpl.this.h.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.extraParameters.remove("expired_ad_ad_unit_id");
                if (MaxFullscreenAdImpl.this.i.compareAndSet(true, false)) {
                    MaxFullscreenAdImpl.this.d();
                }
                o oVar = MaxFullscreenAdImpl.this.logger;
                if (o.a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    o oVar2 = maxFullscreenAdImpl.logger;
                    String str = maxFullscreenAdImpl.tag;
                    oVar2.a(str, "MaxAdListener.onExpiredAdReloaded(expiredAd=" + b2 + ", newAd=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.expirationListener);
                }
                l2.a(MaxFullscreenAdImpl.this.expirationListener, (MaxAd) b2, maxAd, true);
                return;
            }
            MaxFullscreenAdImpl.this.a(c.READY, (Runnable) new C3420DxDJysLV5r(this, maxAd, 1));
        }

        public void onAdRequestStarted(String str) {
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str2 = maxFullscreenAdImpl.tag;
                StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("MaxAdRequestListener.onAdRequestStarted(adUnitId=", str, "), listener=");
                OooOOO0.append(MaxFullscreenAdImpl.this.requestListener);
                oVar2.a(str2, OooOOO0.toString());
            }
            l2.a(MaxFullscreenAdImpl.this.requestListener, str, true);
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                oVar2.a(str, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.revenueListener);
            }
            l2.a(MaxFullscreenAdImpl.this.revenueListener, maxAd, true);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(t2 t2Var) {
            if (!t2Var.w().get()) {
                MaxFullscreenAdImpl.this.sdk.P().a(y1.e0, t2Var);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.a(maxAd);
            o oVar = MaxFullscreenAdImpl.this.logger;
            if (o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                o oVar2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdHidden(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str);
            }
            l2.e(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd, boolean z, t2 t2Var, MaxError maxError) {
            boolean z2;
            MaxFullscreenAdImpl.this.a(maxAd);
            if (MaxFullscreenAdImpl.this.sdk.R() != null) {
                z2 = MaxFullscreenAdImpl.this.sdk.R().e(MaxFullscreenAdImpl.this.adUnitId);
            } else {
                z2 = MaxFullscreenAdImpl.this.sdk.Q().d(MaxFullscreenAdImpl.this.adUnitId);
            }
            if (z || !t2Var.q0() || !z2) {
                o oVar = MaxFullscreenAdImpl.this.logger;
                if (o.a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    o oVar2 = maxFullscreenAdImpl.logger;
                    String str = maxFullscreenAdImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb.append(maxAd);
                    sb.append(", error=");
                    sb.append(maxError);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxFullscreenAdImpl.this.adListener, oVar2, str);
                }
                l2.a(MaxFullscreenAdImpl.this.adListener, maxAd, maxError, true);
                return;
            }
            AppLovinSdkUtils.runOnUiThread(true, new C3381OooO0Oo(this, 13));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a() {
            boolean unused = MaxFullscreenAdImpl.this.k = true;
            MaxFullscreenAdImpl.this.loadAd();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=android.app.Activity, code=android.content.Context, for r10v0, types: [android.app.Activity] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void a(android.content.Context r10, android.content.Context r11, com.applovin.impl.h r12) {
        /*
            r9 = this;
            if (r10 == 0) goto L_0x0004
        L_0x0002:
            r7 = r10
            goto L_0x001c
        L_0x0004:
            if (r11 == 0) goto L_0x0008
            r7 = r11
            goto L_0x001c
        L_0x0008:
            com.applovin.impl.sdk.k r10 = r9.sdk
            android.app.Activity r10 = r10.u0()
            if (r10 == 0) goto L_0x0017
            com.applovin.impl.sdk.k r10 = r9.sdk
            android.app.Activity r10 = r10.u0()
            goto L_0x0002
        L_0x0017:
            android.content.Context r10 = com.applovin.impl.sdk.k.o()
            goto L_0x0002
        L_0x001c:
            com.applovin.impl.sdk.k r10 = r9.sdk
            com.applovin.impl.mediation.MediationServiceImpl r0 = r10.X()
            java.lang.String r1 = r9.adUnitId
            com.applovin.mediation.MaxAdFormat r3 = r9.adFormat
            java.util.Map<java.lang.String, java.lang.Object> r5 = r9.localExtraParameters
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.extraParameters
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b r8 = r9.c
            r2 = 0
            r4 = r12
            r0.loadAd(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.a(android.app.Activity, android.content.Context, com.applovin.impl.h):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, Activity activity) {
        a(str, str2);
        this.j = false;
        this.n = new WeakReference(activity);
        this.sdk.X().showFullscreenAd(this.f, activity, this.c);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        t2 t2Var;
        if (viewGroup == null || lifecycle == null) {
            o.h(this.tag, "Attempting to show ad with null containerView or lifecycle.");
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
            if (o.a()) {
                o oVar = this.logger;
                String str3 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(this.f);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, this.adListener, oVar, str3);
            }
            l2.a(this.adListener, (MaxAd) this.f, (MaxError) maxErrorImpl, true);
            this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
        } else if (viewGroup.isShown() || !((Boolean) this.sdk.a(g3.H7)).booleanValue()) {
            List b2 = this.sdk.s0().b();
            if (!this.sdk.s0().d() || b2 == null || (t2Var = this.f) == null || b2.contains(t2Var.c())) {
                if (activity == null) {
                    activity = this.sdk.u0();
                }
                Activity activity2 = activity;
                if (a(activity2, str)) {
                    a(c.SHOWING, (Runnable) new C3416Wja3o2vx62(this, str, str2, activity2, viewGroup, lifecycle));
                    return;
                }
                return;
            }
            String str4 = "Attempting to show ad from <" + this.f.c() + "> which is not in the list of selected ad networks " + b2;
            o.h(this.tag, str4);
            a(c.IDLE, (Runnable) new C3423eyd3OXAZgV(this, str4, 0));
        } else {
            o.h(this.tag, "Attempting to show ad when containerView and/or its ancestors are not visible");
            MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-1, "Attempting to show ad when containerView and/or its ancestors are not visible");
            l2.a(this.adListener, (MaxAd) this.f, (MaxError) maxErrorImpl2, true);
            this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        t2 t2Var = this.f;
        a((MaxAd) t2Var);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb.append(t2Var);
            sb.append(", error=");
            sb.append(maxErrorImpl);
            sb.append("), listener=");
            C3038OoooO.OooOOOO(sb, this.adListener, oVar, str2);
        }
        l2.a(this.adListener, (MaxAd) t2Var, (MaxError) maxErrorImpl, true);
        this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, t2Var);
    }

    /* access modifiers changed from: private */
    public void c() {
        t2 t2Var;
        if (this.h.compareAndSet(true, false)) {
            synchronized (this.e) {
                t2Var = this.f;
                this.f = null;
            }
            this.sdk.X().destroyAd(t2Var);
            this.extraParameters.remove("expired_ad_ad_unit_id");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        a(str, str2);
        this.j = true;
        this.n = new WeakReference(activity);
        this.o = new WeakReference(viewGroup);
        this.p = new WeakReference(lifecycle);
        this.sdk.X().showFullscreenAd(this.f, viewGroup, lifecycle, activity, this.c);
    }

    private boolean a(Activity activity, String str) {
        if (activity != null || MaxAdFormat.APP_OPEN == this.adFormat) {
            if (this.g == c.DESTROYED) {
                boolean c2 = a7.c(this.sdk);
                this.sdk.E().a(y1.w0, "attemptingToShowDestroyedAd", (Map) CollectionUtils.hashMap("details", "debug=" + c2));
                if (c2) {
                    throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + this.adUnitId);
                }
            }
            if (!isReady()) {
                String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Attempting to show ad before it is ready - please check ad readiness using "), this.tag, "#isReady()");
                o.h(this.tag, OooO0oO);
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, OooO0oO);
                m3 m3Var = new m3(this.adUnitId, this.adFormat, str);
                if (o.a()) {
                    o oVar = this.logger;
                    String str2 = this.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb.append(m3Var);
                    sb.append(", error=");
                    sb.append(maxErrorImpl);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, this.adListener, oVar, str2);
                }
                l2.a(this.adListener, (MaxAd) m3Var, (MaxError) maxErrorImpl, true);
                if (this.f != null) {
                    this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
                }
                return false;
            }
            Long l2 = (Long) this.sdk.a(g3.s7);
            Long l3 = (Long) this.sdk.a(g3.l7);
            if (l2.longValue() <= 0 || (this.f.getTimeToLiveMillis() >= l3.longValue() && !this.h.get())) {
                if (a7.a(k.o()) != 0 && this.sdk.n0().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
                    if (a7.c(this.sdk)) {
                        throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                    } else if (((Boolean) this.sdk.a(g3.G7)).booleanValue()) {
                        o.h(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                        MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                        if (o.a()) {
                            o oVar2 = this.logger;
                            String str3 = this.tag;
                            StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                            sb2.append(this.f);
                            sb2.append(", error=");
                            sb2.append(maxErrorImpl2);
                            sb2.append("), listener=");
                            C3038OoooO.OooOOOO(sb2, this.adListener, oVar2, str3);
                        }
                        l2.a(this.adListener, (MaxAd) this.f, (MaxError) maxErrorImpl2, true);
                        this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f);
                        return false;
                    }
                }
                if (!this.sdk.I().d() && !this.sdk.I().c()) {
                    return true;
                }
                o.h(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
                MaxErrorImpl maxErrorImpl3 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
                if (o.a()) {
                    o oVar3 = this.logger;
                    String str4 = this.tag;
                    StringBuilder sb3 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb3.append(this.f);
                    sb3.append(", error=");
                    sb3.append(maxErrorImpl3);
                    sb3.append("), listener=");
                    C3038OoooO.OooOOOO(sb3, this.adListener, oVar3, str4);
                }
                l2.a(this.adListener, (MaxAd) this.f, (MaxError) maxErrorImpl3, true);
                this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl3, this.f);
                return false;
            }
            this.i.set(true);
            this.sdk.q0().a((w4) new f6(this.sdk, "handleShowOnLoadTimeoutError", new C3423eyd3OXAZgV(this, str, 1)), r5.b.TIMEOUT, l2.longValue());
            return false;
        }
        throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (this.i.compareAndSet(true, false)) {
            o.h(this.tag, "Failed to show an ad. Failed to load an ad in time to show.");
            this.sdk.I().c(this.adUnitId);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
            m3 m3Var = new m3(this.adUnitId, this.adFormat, str);
            if (o.a()) {
                o oVar = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(m3Var);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, this.adListener, oVar, str2);
            }
            l2.a(this.adListener, (MaxAd) m3Var, (MaxError) maxErrorImpl, true);
            if (this.f != null) {
                this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
            }
        }
    }

    private void a(String str, String str2) {
        this.d.e(this.f);
        this.f.g(str);
        this.f.f(str2);
        this.l = str;
        this.m = str2;
        this.sdk.z().d(this.f);
        if (o.a()) {
            o oVar = this.logger;
            String str3 = this.tag;
            oVar.a(str3, "Showing ad for '" + this.adUnitId + "'; loaded ad: " + this.f + "...");
        }
        a(this.f);
    }

    private void a() {
        t2 t2Var;
        synchronized (this.e) {
            t2Var = this.f;
            this.f = null;
        }
        this.sdk.X().destroyAd(t2Var);
    }

    /* access modifiers changed from: private */
    public void a(t2 t2Var) {
        if (this.sdk.f().a(t2Var, this)) {
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Handle ad loaded for regular ad: " + t2Var);
            }
            this.f = t2Var;
            return;
        }
        if (o.a()) {
            this.logger.a(this.tag, "Loaded an expired ad, running expire logic...");
        }
        onAdExpired(t2Var);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0157 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0182 A[Catch:{ all -> 0x0030 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c r11, java.lang.Runnable r12) {
        /*
            r10 = this;
            java.lang.String r0 = "Not allowed to transition from "
            java.lang.String r1 = "Transitioning from "
            java.lang.String r2 = "Unknown state: "
            java.lang.String r3 = "Unable to transition to: "
            java.lang.String r4 = "Unable to transition to: "
            java.lang.String r5 = "Unable to transition to: "
            java.lang.String r6 = "Unable to transition to: "
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r7 = r10.g
            java.lang.Object r8 = r10.e
            monitor-enter(r8)
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r9 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.IDLE     // Catch:{ all -> 0x0030 }
            if (r7 != r9) goto L_0x004e
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.LOADING     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x001d
            goto L_0x0111
        L_0x001d:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.DESTROYED     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x0023
            goto L_0x0111
        L_0x0023:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.SHOWING     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x0033
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "No ad is loading or loaded"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0030:
            r11 = move-exception
            goto L_0x01ac
        L_0x0033:
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r4.<init>(r6)     // Catch:{ all -> 0x0030 }
            r4.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0030 }
            r2.b(r3, r4)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x004e:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r6 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.LOADING     // Catch:{ all -> 0x0030 }
            if (r7 != r6) goto L_0x0095
            if (r11 != r9) goto L_0x0056
            goto L_0x0111
        L_0x0056:
            if (r11 != r6) goto L_0x0061
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "An ad is already loading"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0061:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.READY     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x0067
            goto L_0x0111
        L_0x0067:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.SHOWING     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x0074
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "An ad is not ready to be shown yet"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0074:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.DESTROYED     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x007a
            goto L_0x0111
        L_0x007a:
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r4.<init>(r5)     // Catch:{ all -> 0x0030 }
            r4.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0030 }
            r2.b(r3, r4)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0095:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r5 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.READY     // Catch:{ all -> 0x0030 }
            if (r7 != r5) goto L_0x00e0
            if (r11 != r9) goto L_0x009d
            goto L_0x0111
        L_0x009d:
            if (r11 != r6) goto L_0x00a8
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "An ad is already loaded"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x00a8:
            if (r11 != r5) goto L_0x00bb
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = "An ad is already marked as ready"
            r2.b(r3, r4)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x00bb:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.SHOWING     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x00c0
            goto L_0x0111
        L_0x00c0:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.DESTROYED     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x00c5
            goto L_0x0111
        L_0x00c5:
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r5.<init>(r4)     // Catch:{ all -> 0x0030 }
            r5.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = r5.toString()     // Catch:{ all -> 0x0030 }
            r2.b(r3, r4)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x00e0:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r4 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.SHOWING     // Catch:{ all -> 0x0030 }
            if (r7 != r4) goto L_0x012d
            if (r11 != r9) goto L_0x00e7
            goto L_0x0111
        L_0x00e7:
            if (r11 != r6) goto L_0x00f1
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "Can not load another ad while the ad is showing"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x00f1:
            if (r11 != r5) goto L_0x0103
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = "An ad is already showing, ignoring"
            r2.b(r3, r4)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0103:
            if (r11 != r4) goto L_0x010d
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "The ad is already showing, not showing another one"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x010d:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.DESTROYED     // Catch:{ all -> 0x0030 }
            if (r11 != r2) goto L_0x0113
        L_0x0111:
            r2 = 1
            goto L_0x0155
        L_0x0113:
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r2 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r5.<init>(r3)     // Catch:{ all -> 0x0030 }
            r5.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x0030 }
            r2.b(r4, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x012d:
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r3 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.c.DESTROYED     // Catch:{ all -> 0x0030 }
            if (r7 != r3) goto L_0x0139
            java.lang.String r2 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "No operations are allowed on a destroyed instance"
            com.applovin.impl.sdk.o.h(r2, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0154
        L_0x0139:
            boolean r3 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r3 == 0) goto L_0x0154
            com.applovin.impl.sdk.o r3 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r5.<init>(r2)     // Catch:{ all -> 0x0030 }
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r2 = r10.g     // Catch:{ all -> 0x0030 }
            r5.append(r2)     // Catch:{ all -> 0x0030 }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x0030 }
            r3.b(r4, r2)     // Catch:{ all -> 0x0030 }
        L_0x0154:
            r2 = 0
        L_0x0155:
            if (r2 == 0) goto L_0x0182
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r0 == 0) goto L_0x017f
            com.applovin.impl.sdk.o r0 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r4.<init>(r1)     // Catch:{ all -> 0x0030 }
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r1 = r10.g     // Catch:{ all -> 0x0030 }
            r4.append(r1)     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = " to "
            r4.append(r1)     // Catch:{ all -> 0x0030 }
            r4.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = "..."
            r4.append(r1)     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0030 }
            r0.a((java.lang.String) r3, (java.lang.String) r1)     // Catch:{ all -> 0x0030 }
        L_0x017f:
            r10.g = r11     // Catch:{ all -> 0x0030 }
            goto L_0x01a5
        L_0x0182:
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x01a5
            com.applovin.impl.sdk.o r1 = r10.logger     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r10.tag     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r4.<init>(r0)     // Catch:{ all -> 0x0030 }
            com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c r0 = r10.g     // Catch:{ all -> 0x0030 }
            r4.append(r0)     // Catch:{ all -> 0x0030 }
            java.lang.String r0 = " to "
            r4.append(r0)     // Catch:{ all -> 0x0030 }
            r4.append(r11)     // Catch:{ all -> 0x0030 }
            java.lang.String r11 = r4.toString()     // Catch:{ all -> 0x0030 }
            r1.k(r3, r11)     // Catch:{ all -> 0x0030 }
        L_0x01a5:
            monitor-exit(r8)     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x01ab
            r12.run()
        L_0x01ab:
            return
        L_0x01ac:
            monitor-exit(r8)     // Catch:{ all -> 0x0030 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.a(com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c, java.lang.Runnable):void");
    }

    /* access modifiers changed from: private */
    public void a(MaxAd maxAd) {
        this.sdk.f().a((o1) (t2) maxAd);
        this.d.a();
        a();
        this.sdk.a0().a((q2) maxAd);
    }
}
