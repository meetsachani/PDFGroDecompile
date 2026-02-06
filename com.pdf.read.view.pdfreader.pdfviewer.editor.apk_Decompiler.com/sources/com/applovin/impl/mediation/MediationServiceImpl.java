package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a2;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b6;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.h;
import com.applovin.impl.h3;
import com.applovin.impl.h6;
import com.applovin.impl.i3;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.p4;
import com.applovin.impl.p5;
import com.applovin.impl.q2;
import com.applovin.impl.q4;
import com.applovin.impl.r4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w4;
import com.applovin.impl.w5;
import com.applovin.impl.y1;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o00ooOo.C3414HISPj7KHQ7;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import oOOO0O0O.o00ooOo.C3417eyd3OXAZgV;
import org.json.JSONObject;

public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3374b;
    private final p4 c;
    private final AtomicReference d = new AtomicReference();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus[] r0 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.DOES_NOT_APPLY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.INITIALIZED_FAILURE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.NOT_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r1 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.INITIALIZING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.MediationServiceImpl.a.<clinit>():void");
        }
    }

    public class b implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, a.C0012a {
        private final q2 a;

        /* renamed from: b  reason: collision with root package name */
        private a.C0012a f3375b;

        public b(q2 q2Var, a.C0012a aVar) {
            this.a = q2Var;
            this.f3375b = aVar;
        }

        public void a(a.C0012a aVar) {
            this.f3375b = aVar;
        }

        public void b(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            l2.b((MaxAdListener) this.f3375b, maxAd);
        }

        public void c(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            o unused = MediationServiceImpl.this.f3374b;
            if (o.a()) {
                MediationServiceImpl.this.f3374b.a("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.a, this.f3375b);
            if (!((Boolean) MediationServiceImpl.this.a.a(g3.P7)).booleanValue() || this.a.u().compareAndSet(false, true)) {
                MediationServiceImpl.this.a.l().a(this.a, g.c.SHOW);
                MediationServiceImpl.this.a.u().b(this.a, "DID_DISPLAY");
                MediationServiceImpl.this.a.p().maybeSendAdEvent(this.a, "DID_DISPLAY");
                if (maxAd.getFormat().isFullscreenAd()) {
                    MediationServiceImpl.this.a.I().a((Object) this.a);
                }
                l2.c((MaxAdListener) this.f3375b, maxAd);
            }
        }

        public void d(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            l2.d((MaxAdListener) this.f3375b, maxAd);
        }

        public void e(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a.l().a(this.a, g.c.HIDE);
            MediationServiceImpl.this.a(this.a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3406SJowARcXwM(26, this, maxAd), maxAd instanceof t2 ? ((t2) maxAd).e0() : 0);
        }

        public void f(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            this.a.X();
            MediationServiceImpl.this.a.l().a(this.a, g.c.LOAD);
            MediationServiceImpl.this.b(this.a);
            l2.f(this.f3375b, maxAd);
        }

        public void onAdClicked(MaxAd maxAd) {
            a(maxAd, (Bundle) null);
        }

        public void onAdCollapsed(MaxAd maxAd) {
            b(maxAd, (Bundle) null);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            a(maxAd, maxError, (Bundle) null);
        }

        public void onAdDisplayed(MaxAd maxAd) {
            c(maxAd, (Bundle) null);
        }

        public void onAdExpanded(MaxAd maxAd) {
            d(maxAd, (Bundle) null);
        }

        public void onAdHidden(MaxAd maxAd) {
            e(maxAd, (Bundle) null);
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            this.a.X();
            MediationServiceImpl.this.b(this.a, maxError, this.f3375b);
        }

        public void onAdLoaded(MaxAd maxAd) {
            f(maxAd, (Bundle) null);
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            a(maxAd, maxReward, (Bundle) null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.a.I().b((Object) maxAd);
            }
            l2.e(this.f3375b, maxAd);
        }

        public void a(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a.l().a(this.a, g.c.CLICK);
            MediationServiceImpl.this.a(this.a, this.f3375b);
            l2.a((MaxAdListener) this.f3375b, maxAd);
        }

        public void a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a(this.a, maxError, (MaxAdListener) this.f3375b);
            if (maxAd.getFormat() == MaxAdFormat.REWARDED && (maxAd instanceof t2)) {
                ((t2) maxAd).c0();
            }
        }

        public void a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.a.a(bundle);
            l2.a((MaxAdListener) this.f3375b, maxAd, maxReward);
            MediationServiceImpl.this.a.q0().a((w4) new b6((t2) maxAd, MediationServiceImpl.this.a), r5.b.OTHER);
        }
    }

    public MediationServiceImpl(k kVar) {
        this.a = kVar;
        this.f3374b = kVar.O();
        this.c = new p4(kVar);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    public void collectSignal(String str, MaxAdFormat maxAdFormat, r4 r4Var, Context context, q4.a aVar) {
        String str2 = str;
        MaxAdFormat maxAdFormat2 = maxAdFormat;
        r4 r4Var2 = r4Var;
        Context context2 = context;
        q4.a aVar2 = aVar;
        if (r4Var2 == null) {
            throw new IllegalArgumentException("No spec specified");
        } else if (context2 == null) {
            throw new IllegalArgumentException("No context specified");
        } else if (aVar2 != null) {
            q4 b2 = this.c.b(r4Var2, str2, maxAdFormat2);
            if (b2 != null) {
                aVar2.a(q4.a(b2));
                return;
            }
            h a2 = this.a.T().a(r4Var2, r4Var.z());
            if (a2 != null) {
                g4 g4Var = new g4("SignalCollection:" + r4Var.c());
                long elapsedRealtime = SystemClock.elapsedRealtime();
                h hVar = a2;
                C3414HISPj7KHQ7 hISPj7KHQ7 = r0;
                Executor executor = g4.i;
                C3414HISPj7KHQ7 hISPj7KHQ72 = new C3414HISPj7KHQ7(this, elapsedRealtime, a2, str, r4Var, maxAdFormat, aVar);
                g4Var.a(executor, (g4.b) hISPj7KHQ7);
                long m = r4Var.m();
                w5.a(m, g4Var, new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + r4Var.c() + ") timed out collecting signal"), "MediationService", this.a);
                Activity u0 = context2 instanceof Activity ? (Activity) context2 : this.a.u0();
                Executor executor2 = executor;
                MaxAdapterParametersImpl a3 = MaxAdapterParametersImpl.a(r4Var2, str, maxAdFormat2);
                if (r4Var.v()) {
                    g4 a4 = this.a.S().a((a3) r4Var2, u0);
                    a4.a(executor2, (Runnable) new C3416Wja3o2vx62(this, g4Var, hVar, a3, r4Var, u0, 0));
                    a4.a(executor2, (g4.a) new OyIbF7L6XB(this, 3, hVar, g4Var));
                    return;
                }
                h hVar2 = hVar;
                if (r4Var.w()) {
                    g4 a5 = this.a.S().a((a3) r4Var2, u0);
                    if (a5.d() && !r4Var.y()) {
                        if (o.a()) {
                            o oVar = this.f3374b;
                            oVar.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVar2.g());
                        }
                        g4Var.a((Object) new MaxErrorImpl("Could not initialize adapter: " + ((String) a5.a())));
                        return;
                    }
                }
                if (o.a()) {
                    o oVar2 = this.f3374b;
                    oVar2.a("MediationService", "Collecting signal for adapter: " + hVar2.g());
                }
                hVar2.a((MaxAdapterSignalCollectionParameters) a3, r4Var2, u0, g4Var);
                return;
            }
            aVar2.a(q4.a(r4Var2, new MaxErrorImpl("Could not load adapter")));
        } else {
            throw new IllegalArgumentException("No callback specified");
        }
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof q2) {
            if (o.a()) {
                o oVar = this.f3374b;
                oVar.d("MediationService", "Destroying " + maxAd);
            }
            q2 q2Var = (q2) maxAd;
            h A = q2Var.A();
            if (A != null) {
                A.a();
                q2Var.t();
            }
            this.a.j().c(q2Var.O());
            this.a.l().a(q2Var, g.c.DESTROY);
        }
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.d.getAndSet((Object) null);
    }

    public void loadAd(String str, String str2, MaxAdFormat maxAdFormat, h hVar, Map<String, Object> map, Map<String, Object> map2, Context context, a.C0012a aVar) {
        String str3 = str;
        a.C0012a aVar2 = aVar;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No Ad Unit ID specified");
        } else if (context == null) {
            throw new IllegalArgumentException("No context specified");
        } else if (aVar2 != null) {
            if (TextUtils.isEmpty(this.a.V())) {
                o.h("AppLovinSdk", "Mediation provider is null. Please set the mediation provider in the AppLovinSdkInitializationConfiguration.Builder when initializing the AppLovinSDK.");
            }
            if (!this.a.B0()) {
                o.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
            }
            List<String> adUnitIds = this.a.K() != null ? this.a.K().getAdUnitIds() : null;
            boolean startsWith = str.startsWith("test_mode");
            if (adUnitIds != null && adUnitIds.size() > 0 && !adUnitIds.contains(str) && !startsWith) {
                if (a7.c(this.a)) {
                    String OooO00o = OooOOO0.OooO00o("Ad Unit ID ", str, " has not been initialized. When you use selective init, any ad units that you do not explicitly specify are excluded from serving ads for the current session. For more information visit our docs: https://developers.applovin.com/en/max/android/overview/advanced-settings#selective-init");
                    if (((Boolean) this.a.a(l4.X5)).booleanValue()) {
                        throw new RuntimeException(OooO00o);
                    } else if (o.a()) {
                        this.f3374b.b("MediationService", OooO00o);
                    }
                }
                this.a.E().a(y1.w0, "uninitialized_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), "uninitialized_ad_unit_id".concat(str));
            }
            this.a.c();
            if (str.length() != 16 && !startsWith && !this.a.i0().startsWith("05TMD")) {
                o.h("MediationService", "Ad unit ID provided for " + maxAdFormat.getLabel() + " is invalid (" + str + "). Expected length: 16 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
            }
            MaxAdFormat maxAdFormat2 = maxAdFormat;
            if (this.a.a(maxAdFormat)) {
                o.h("MediationService", "Ad load failed due to disabled ad format " + maxAdFormat.getLabel());
                l2.a((MaxAdListener) aVar2, str, (MaxError) new MaxErrorImpl(-1, "Disabled ad format " + maxAdFormat.getLabel()));
                return;
            }
            this.a.V0();
            l2.a((MaxAdRequestListener) aVar2, str, true);
            if (this.a.R() != null) {
                this.a.R().a(str, str2, maxAdFormat, hVar, (Map) map, (Map) map2, context, aVar);
            } else {
                this.a.Q().a(str, str2, maxAdFormat, hVar, (Map) map, (Map) map2, context, aVar);
            }
        } else {
            throw new IllegalArgumentException("No listener specified");
        }
    }

    public void loadThirdPartyMediatedAd(String str, q2 q2Var, Activity activity, a.C0012a aVar) {
        g4 g4Var;
        Activity activity2 = activity;
        a.C0012a aVar2 = aVar;
        if (q2Var != null) {
            if (o.a()) {
                this.f3374b.a("MediationService", "Loading " + q2Var + "...");
            }
            this.a.P().a(y1.V, q2Var);
            this.a.l().a(q2Var, g.c.LOADING);
            this.a.u().b(q2Var, "WILL_LOAD");
            this.a.p().maybeSendAdEvent(q2Var, "WILL_LOAD");
            h a2 = this.a.T().a((a3) q2Var);
            if (a2 != null) {
                MaxAdapterParametersImpl a3 = MaxAdapterParametersImpl.a(q2Var);
                if (q2Var.V()) {
                    g4Var = this.a.S().a((a3) q2Var, activity2);
                } else {
                    if (q2Var.W()) {
                        this.a.S().a((a3) q2Var, activity2);
                    }
                    g4Var = null;
                }
                g4 g4Var2 = g4Var;
                q2 a4 = q2Var.a(a2);
                String str2 = str;
                a2.a(str, a4);
                a4.Y();
                if (g4Var2 != null) {
                    Executor executor = g4.i;
                    g4Var2.a(executor, (g4.a) new OyIbF7L6XB(this, 4, q2Var, aVar2));
                    g4Var2.a(executor, (Runnable) new C3417eyd3OXAZgV(this, a2, str, a3, a4, activity, aVar));
                    return;
                }
                a2.a(str, (MaxAdapterResponseParameters) a3, a4, activity, new b(a4, aVar2));
                return;
            }
            String str3 = "Failed to load " + q2Var + ": adapter not loaded";
            o.h("MediationService", str3);
            b(q2Var, new MaxErrorImpl(-5001, str3), aVar2);
            return;
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object a2 = this.a.I().a();
            if (a2 instanceof q2) {
                a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (q2) a2, true);
            }
        }
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, q2 q2Var) {
        a(maxError, q2Var, false);
    }

    public void processAdapterInitializationPostback(a3 a3Var, long j, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        hashMap.put("{INIT_TIME_MS}", String.valueOf(j));
        a("minit", (Map) hashMap, (MaxError) new MaxErrorImpl(str), a3Var);
        Map a2 = a2.a(a3Var);
        CollectionUtils.putStringIfValid("adapter_init_status", String.valueOf(initializationStatus.getCode()), a2);
        CollectionUtils.putStringIfValid("error_message", str, a2);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j), a2);
        switch (a.a[initializationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.a.P().d(y1.O, a2);
                return;
            case 4:
                this.a.P().d(y1.P, a2);
                return;
            case 5:
            case 6:
                this.a.O();
                if (o.a()) {
                    this.a.O().k("MediationService", "Adapter init postback called while the adapter is not fully initialized.");
                }
                this.a.E().a(y1.d, "adapterNotInitializedForPostback", a2);
                return;
            default:
                return;
        }
    }

    public void processCallbackAdImpressionPostback(q2 q2Var, a.C0012a aVar) {
        if (q2Var.M().endsWith("cimp")) {
            this.a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) aVar, (MaxAd) q2Var);
        }
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        a("mcimp", (Map) hashMap, (a3) q2Var);
        this.a.P().a(y1.a0, q2Var);
    }

    public void processRawAdImpression(q2 q2Var, a.C0012a aVar) {
        this.a.u().b(q2Var, "WILL_DISPLAY");
        this.a.p().maybeSendAdEvent(q2Var, "WILL_DISPLAY");
        if (q2Var.M().endsWith("mimp")) {
            this.a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) aVar, (MaxAd) q2Var);
        }
        if (((Boolean) this.a.a(l4.n4)).booleanValue()) {
            this.a.Y().a(h3.d, i3.a(q2Var), Long.valueOf(System.currentTimeMillis() - this.a.L()));
        }
        HashMap hashMap = new HashMap(2);
        if (q2Var instanceof t2) {
            hashMap.put("{TIME_TO_SHOW_MS}", String.valueOf(((t2) q2Var).i0()));
        }
        String emptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        a("mimp", (Map) hashMap, (a3) q2Var);
        this.a.P().a(y1.Z, q2Var);
    }

    public void processViewabilityAdImpressionPostback(y2 y2Var, long j, a.C0012a aVar) {
        if (y2Var.M().endsWith("vimp")) {
            this.a.u().b((q2) y2Var);
            l2.a((MaxAdRevenueListener) aVar, (MaxAd) y2Var);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put("{VIEWABILITY_FLAGS}", String.valueOf(j));
        hashMap.put("{USED_VIEWABILITY_TIMER}", String.valueOf(y2Var.j0()));
        String emptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        a("mvimp", (Map) hashMap, (a3) y2Var);
        this.a.P().a(y1.b0, y2Var);
    }

    public void processWaterfallInfoPostback(String str, MaxAdFormat maxAdFormat, MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl, MaxError maxError, long j, long j2) {
        String str2 = str;
        HashMap hashMap = new HashMap();
        CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, maxAdFormat.getLabel(), hashMap);
        CollectionUtils.putStringIfValid("ad_unit_id", str, hashMap);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j2), hashMap);
        if (maxError != null) {
            hashMap.putAll(a2.a(maxError));
        }
        this.a.P().d(y1.Y, (Map) hashMap);
        if (!CollectionUtils.isEmpty(maxAdWaterfallInfoImpl.getPostbackUrls())) {
            HashMap hashMap2 = new HashMap(8);
            CollectionUtils.putStringIfValid("mcode", maxAdWaterfallInfoImpl.getMCode(), hashMap2);
            CollectionUtils.putStringIfValid("ad_unit_id", str, hashMap2);
            CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, maxAdFormat.getLabel(), hashMap2);
            CollectionUtils.putStringIfValid("name", maxAdWaterfallInfoImpl.getName(), hashMap2);
            CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(j2), hashMap2);
            CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(j), hashMap2);
            CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(maxAdWaterfallInfoImpl.getLatencyMillis()), hashMap2);
            List<MaxNetworkResponseInfo> networkResponses = maxAdWaterfallInfoImpl.getNetworkResponses();
            ArrayList arrayList = new ArrayList(networkResponses.size());
            for (MaxNetworkResponseInfo next : networkResponses) {
                MaxMediatedNetworkInfo mediatedNetwork = next.getMediatedNetwork();
                HashMap hashMap3 = new HashMap(5);
                CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) next).getBCode(), hashMap3);
                hashMap3.put("name", mediatedNetwork.getName());
                CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(next.getLatencyMillis()), hashMap3);
                hashMap3.put("load_state", Integer.valueOf(next.getAdLoadState().ordinal()));
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) next.getError();
                if (maxErrorImpl != null) {
                    HashMap hashMap4 = new HashMap(4);
                    hashMap4.put("error_code", Integer.valueOf(maxErrorImpl.getCode()));
                    hashMap4.put("error_message", maxErrorImpl.getMessage());
                    hashMap4.put("third_party_sdk_error_code", Integer.valueOf(maxErrorImpl.getMediatedNetworkErrorCode()));
                    hashMap4.put("third_party_sdk_error_message", maxErrorImpl.getMediatedNetworkErrorMessage());
                    hashMap3.put("error_info", hashMap4);
                }
                arrayList.add(hashMap3);
            }
            hashMap2.put("ads_info", arrayList);
            a("mwf_info", maxAdWaterfallInfoImpl.getPostbackUrls(), Collections.EMPTY_MAP, hashMap2, (MaxError) null, (a3) null, false);
        }
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.d.set(jSONObject);
    }

    public void showFullscreenAd(t2 t2Var, Activity activity, a.C0012a aVar) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        } else if (activity != null || MaxAdFormat.APP_OPEN == t2Var.getFormat()) {
            this.a.I().a(true);
            h b2 = b(t2Var);
            long k0 = t2Var.k0();
            if (o.a()) {
                o oVar = this.f3374b;
                oVar.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + k0 + "ms...");
            }
            AppLovinSdkUtils.runOnUiThreadDelayed(new OooOo(this, t2Var, b2, activity, aVar, 3), k0);
        } else {
            throw new IllegalArgumentException("No activity specified");
        }
    }

    private h b(t2 t2Var) {
        h A = t2Var.A();
        if (A != null) {
            return A;
        }
        this.a.I().a(false);
        if (o.a()) {
            o oVar = this.f3374b;
            oVar.k("MediationService", "Failed to show " + t2Var + ": adapter not found");
        }
        o.h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + t2Var.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, Activity activity, a.C0012a aVar) {
        a(t2Var);
        hVar.b((q2) t2Var, activity);
        a(t2Var, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.C0012a aVar) {
        a(t2Var);
        hVar.a((q2) t2Var, viewGroup, lifecycle, activity);
        a(t2Var, aVar);
    }

    public void showFullscreenAd(t2 t2Var, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.C0012a aVar) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        } else if (activity != null) {
            this.a.I().a(true);
            h b2 = b(t2Var);
            long k0 = t2Var.k0();
            if (o.a()) {
                o oVar = this.f3374b;
                oVar.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + k0 + "ms...");
            }
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3417eyd3OXAZgV(this, t2Var, b2, viewGroup, lifecycle, activity, aVar), k0);
        } else {
            throw new IllegalArgumentException("No activity specified");
        }
    }

    /* access modifiers changed from: private */
    public void b(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        a(maxError, q2Var);
        destroyAd(q2Var);
        l2.a(maxAdListener, q2Var.getAdUnitId(), maxError);
    }

    private void a(t2 t2Var) {
        if (t2Var.getFormat() == MaxAdFormat.REWARDED) {
            this.a.q0().a((w4) new h6(t2Var, this.a), r5.b.OTHER);
        }
    }

    /* access modifiers changed from: private */
    public void b(q2 q2Var) {
        this.a.u().b(q2Var, "DID_LOAD");
        this.a.p().maybeSendAdEvent(q2Var, "DID_LOAD");
        if (q2Var.M().endsWith("load")) {
            this.a.u().b(q2Var);
        }
        HashMap hashMap = new HashMap(3);
        long G = q2Var.G();
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(G));
        if (q2Var.getFormat().isFullscreenAd()) {
            n.a b2 = this.a.I().b(q2Var.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(b2.a()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(b2.b()));
        }
        a("load", (Map) hashMap, (a3) q2Var);
        Map a2 = a2.a(q2Var);
        a2.put("duration_ms", String.valueOf(G));
        this.a.P().d(y1.W, a2);
    }

    private void a(t2 t2Var, a.C0012a aVar) {
        this.a.I().a(false);
        a(t2Var, (MaxAdListener) aVar);
        if (o.a()) {
            this.f3374b.a("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpression(t2Var, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(q2 q2Var, a.C0012a aVar, String str) {
        String str2 = "Failed to load " + q2Var + ": adapter init failed with error: " + str;
        if (o.a()) {
            this.f3374b.k("MediationService", str2);
        }
        b(q2Var, new MaxErrorImpl(MaxAdapterError.NOT_INITIALIZED.getErrorCode(), "Adapter initialization failed"), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, a.C0012a aVar) {
        hVar.a(str, (MaxAdapterResponseParameters) maxAdapterParametersImpl, q2Var, activity, new b(q2Var, aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(long j, h hVar, String str, r4 r4Var, MaxAdFormat maxAdFormat, q4.a aVar, boolean z, String str2, MaxError maxError) {
        q4 a2;
        String str3 = str;
        r4 r4Var2 = r4Var;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (z) {
            if (o.a()) {
                o oVar = this.f3374b;
                oVar.a("MediationService", "Signal collection successful from: " + hVar.g() + " for Ad Unit ID: " + str3 + " with signal: \"" + str2 + "\"");
            } else {
                String str4 = str2;
            }
            a2 = q4.a(r4Var, hVar, str2, j, elapsedRealtime);
            this.c.a(a2, r4Var2, str3, maxAdFormat);
            HashMap hashMap = new HashMap();
            CollectionUtils.putStringIfValid("network_name", r4Var.c(), hashMap);
            CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), hashMap);
            CollectionUtils.putStringIfValid("adapter_version", hVar.b(), hashMap);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(elapsedRealtime), hashMap);
            CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, String.valueOf(maxAdFormat.getLabel()), hashMap);
            CollectionUtils.putStringIfValid("ad_unit_id", str3, hashMap);
            this.a.P().d(y1.Q, (Map) hashMap);
            h hVar2 = hVar;
        } else {
            if (o.a()) {
                o oVar2 = this.f3374b;
                oVar2.b("MediationService", "Signal collection failed from: " + hVar.g() + " for Ad Unit ID: " + str3 + " with error message: \"" + maxError.getMessage() + "\"");
            }
            a2 = q4.a(r4Var, hVar, maxError, j, elapsedRealtime);
            h hVar3 = hVar;
            a(a2, r4Var2, hVar);
        }
        aVar.a(a2);
        hVar.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(g4 g4Var, h hVar, MaxAdapterParametersImpl maxAdapterParametersImpl, r4 r4Var, Activity activity) {
        if (!g4Var.c()) {
            if (o.a()) {
                o oVar = this.f3374b;
                oVar.a("MediationService", "Collecting signal for now-initialized adapter: " + hVar.g());
            }
            hVar.a((MaxAdapterSignalCollectionParameters) maxAdapterParametersImpl, r4Var, activity, g4Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, g4 g4Var, String str) {
        if (o.a()) {
            o oVar = this.f3374b;
            oVar.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVar.g());
        }
        g4Var.a((Object) new MaxErrorImpl(MaxAdapterError.ERROR_CODE_NOT_INITIALIZED, C0810OooO0o.OooO0o("Could not initialize adapter: ", str)));
    }

    private void a(t2 t2Var, MaxAdListener maxAdListener) {
        Long l = (Long) this.a.a(g3.r7);
        if (l.longValue() > 0) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3377HISPj7KHQ7((Object) this, (Object) t2Var, (Object) l, (Object) maxAdListener, 5), l.longValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, Long l, MaxAdListener maxAdListener) {
        if (!t2Var.u().get()) {
            String str = "Ad (" + t2Var.k() + ") has not been displayed after " + l + "ms. Failing ad display...";
            o.h("MediationService", str);
            a((q2) t2Var, (MaxError) new MaxErrorImpl(-1, str), maxAdListener);
            this.a.I().b((Object) t2Var);
        }
    }

    /* access modifiers changed from: private */
    public void a(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        this.a.l().a(q2Var, g.c.SHOW_ERROR);
        this.a.u().b(q2Var, "DID_FAIL_DISPLAY");
        this.a.p().maybeSendAdEvent(q2Var, "DID_FAIL_DISPLAY");
        a(maxError, q2Var, true);
        if (q2Var.u().compareAndSet(false, true)) {
            l2.a(maxAdListener, (MaxAd) q2Var, maxError);
        }
    }

    private void a(MaxError maxError, q2 q2Var) {
        HashMap hashMap = new HashMap(3);
        long G = q2Var.G();
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(G));
        if (q2Var.getFormat().isFullscreenAd()) {
            n.a b2 = this.a.I().b(q2Var.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(b2.a()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(b2.b()));
        }
        a("mlerr", (Map) hashMap, maxError, (a3) q2Var);
        Map a2 = a2.a(q2Var);
        a2.putAll(a2.a(maxError));
        a2.put("duration_ms", String.valueOf(G));
        this.a.P().d(y1.X, a2);
    }

    /* access modifiers changed from: private */
    public void a(q2 q2Var) {
        this.a.u().b(q2Var, "DID_HIDE");
        this.a.p().maybeSendAdEvent(q2Var, "DID_HIDE");
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        a("mclose", (Map) hashMap, (a3) q2Var);
        this.a.P().a(y1.d0, q2Var);
    }

    /* access modifiers changed from: private */
    public void a(q2 q2Var, a.C0012a aVar) {
        this.a.u().b(q2Var, "DID_CLICKED");
        this.a.u().b(q2Var, "DID_CLICK");
        this.a.p().maybeSendAdEvent(q2Var, "DID_CLICK");
        if (q2Var.M().endsWith("click")) {
            this.a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) aVar, (MaxAd) q2Var);
        }
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        a("mclick", (Map) hashMap, (a3) q2Var);
    }

    private void a(MaxError maxError, q2 q2Var, boolean z) {
        a("mierr", Collections.EMPTY_MAP, maxError, (a3) q2Var, z);
        if (z && q2Var != null) {
            this.a.P().a(y1.c0, q2Var, maxError);
        }
    }

    private void a(q4 q4Var, r4 r4Var, h hVar) {
        long b2 = q4Var.b();
        HashMap hashMap = new HashMap(3);
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(b2));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", hVar.b(), hashMap);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", hVar.i(), hashMap);
        a("serr", (Map) hashMap, q4Var.c(), (a3) r4Var);
        Map a2 = a2.a(q4Var.c());
        CollectionUtils.putStringIfValid("network_name", r4Var.c(), a2);
        CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), a2);
        CollectionUtils.putStringIfValid("adapter_version", hVar.b(), a2);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(b2), a2);
        this.a.P().d(y1.R, a2);
    }

    private void a(String str, Map map, a3 a3Var) {
        a(str, map, (MaxError) null, a3Var);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var) {
        a(str, map, maxError, a3Var, true);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var, boolean z) {
        Map map2 = CollectionUtils.map(map);
        String str2 = "";
        map2.put("{PLACEMENT}", z ? StringUtils.emptyIfNull(a3Var.getPlacement()) : str2);
        map2.put("{CUSTOM_DATA}", z ? StringUtils.emptyIfNull(a3Var.e()) : str2);
        if (a3Var instanceof q2) {
            q2 q2Var = (q2) a3Var;
            if (z) {
                str2 = StringUtils.emptyIfNull(q2Var.getCreativeId());
            }
            map2.put("{CREATIVE_ID}", str2);
        }
        a(str, (List) null, map2, (Map) null, maxError, a3Var, z);
    }

    private void a(String str, List list, Map map, Map map2, MaxError maxError, a3 a3Var, boolean z) {
        this.a.q0().a((w4) new p5(str, list, map, map2, maxError, a3Var, this.a, z), r5.b.OTHER);
    }
}
