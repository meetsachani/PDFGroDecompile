package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.a1;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b3;
import com.applovin.impl.e1;
import com.applovin.impl.e2;
import com.applovin.impl.e4;
import com.applovin.impl.f;
import com.applovin.impl.f3;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h5;
import com.applovin.impl.i;
import com.applovin.impl.j3;
import com.applovin.impl.k3;
import com.applovin.impl.k4;
import com.applovin.impl.l2;
import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.impl.m0;
import com.applovin.impl.m1;
import com.applovin.impl.m4;
import com.applovin.impl.m6;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.e;
import com.applovin.impl.mediation.g;
import com.applovin.impl.n0;
import com.applovin.impl.n3;
import com.applovin.impl.n4;
import com.applovin.impl.o4;
import com.applovin.impl.p0;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.q5;
import com.applovin.impl.r2;
import com.applovin.impl.r5;
import com.applovin.impl.s6;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u7;
import com.applovin.impl.w3;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.impl.y6;
import com.applovin.impl.y7;
import com.applovin.impl.z0;
import com.applovin.impl.z6;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.appevents.Wja3o2vx62;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3407Wja3o2vx62;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3431eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

public class k {
    public static k C0;
    protected static Context D0;
    private static boolean E0;
    private static final long F0 = System.currentTimeMillis();
    private static final boolean G0;
    private static volatile com.applovin.impl.c H0;
    private static final Object I0 = new Object();
    private final AtomicReference A = new AtomicReference();
    private final w4 A0 = new f6(this, true, "scheduleAdLoadIntegrationError", new C3407Wja3o2vx62(4, this));
    private final AtomicReference B = new AtomicReference();
    private final w4 B0 = new f6(this, true, "sdkInit", new C3407Wja3o2vx62(5, this));
    private final AtomicReference C = new AtomicReference();
    private final AtomicReference D = new AtomicReference();
    private final AtomicReference E = new AtomicReference();
    private final AtomicReference F = new AtomicReference();
    private final AtomicReference G = new AtomicReference();
    private final AtomicReference H = new AtomicReference();
    private final AtomicReference I = new AtomicReference();
    private final AtomicReference J = new AtomicReference();
    private final AtomicReference K = new AtomicReference();
    private final AtomicReference L = new AtomicReference();
    private final AtomicReference M = new AtomicReference();
    private final AtomicReference N = new AtomicReference();
    private final AtomicReference O = new AtomicReference();
    private final AtomicReference P = new AtomicReference();
    private final AtomicReference Q = new AtomicReference();
    private final AtomicReference R = new AtomicReference();
    private final AtomicReference S = new AtomicReference();
    private final AtomicReference T = new AtomicReference();
    private final AtomicReference U = new AtomicReference();
    private final AtomicReference V = new AtomicReference();
    private final AtomicReference W = new AtomicReference();
    private final AtomicReference X = new AtomicReference();
    private final AtomicReference Y = new AtomicReference();
    private final AtomicReference Z = new AtomicReference();
    private String a;
    private final AtomicReference a0 = new AtomicReference();

    /* renamed from: b  reason: collision with root package name */
    private String f3508b;
    private final AtomicReference b0 = new AtomicReference();
    private WeakReference c;
    private final AtomicReference c0 = new AtomicReference();
    private final long d;
    private final AtomicReference d0 = new AtomicReference();
    private long e;
    private final AtomicReference e0 = new AtomicReference();
    private long f;
    private final AtomicReference f0 = new AtomicReference();
    private Long g;
    private final AtomicReference g0 = new AtomicReference();
    private long h;
    private final AtomicReference h0 = new AtomicReference();
    /* access modifiers changed from: private */
    public final AtomicBoolean i = new AtomicBoolean();
    /* access modifiers changed from: private */
    public e i0;
    private final AppLovinSdkSettings j;
    private final AtomicReference j0 = new AtomicReference();
    private MaxSegmentCollection k;
    /* access modifiers changed from: private */
    public List k0;
    private String l;
    /* access modifiers changed from: private */
    public final Object l0 = new Object();
    private final AtomicReference m = new AtomicReference();
    private final AtomicBoolean m0 = new AtomicBoolean(true);
    private final AtomicReference n = new AtomicReference();
    private final AtomicBoolean n0 = new AtomicBoolean();
    private final AtomicReference o = new AtomicReference();
    /* access modifiers changed from: private */
    public final AtomicBoolean o0 = new AtomicBoolean();
    private final AtomicReference p = new AtomicReference();
    /* access modifiers changed from: private */
    public boolean p0 = false;
    private volatile AppLovinSdk q;
    private boolean q0 = false;
    private final o r = new o(this);
    private boolean r0 = false;
    private final f s = new f(this);
    private boolean s0 = false;
    private final r2 t = new r2(this);
    private int t0 = 0;
    private final m1 u = new m1(this);
    private String u0;
    private final y6 v = new y6(this);
    private AppLovinSdkInitializationConfiguration v0;
    private final AtomicReference w = new AtomicReference();
    private final Object w0 = new Object();
    private final AtomicReference x = new AtomicReference();
    /* access modifiers changed from: private */
    public SdkConfigurationImpl x0 = new SdkConfigurationImpl(this);
    private final AtomicReference y = new AtomicReference();
    private AppLovinSdk.SdkInitializationListener y0;
    private final AtomicReference z = new AtomicReference();
    private AppLovinSdk.SdkInitializationListener z0;

    public class a implements h5.b {
        public a() {
        }

        public void a(JSONObject jSONObject) {
            boolean isValid = JsonUtils.isValid(jSONObject);
            k.this.c(jSONObject);
            if (((Boolean) k.this.a(g3.C7)).booleanValue()) {
                k kVar = k.this;
                e unused = kVar.i0 = new e(kVar);
            }
            k.this.m().a();
            n0.a(jSONObject, isValid, k.this);
            Boolean bool = JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE);
            k.this.U().a(bool.booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            k.this.E().b();
            k kVar2 = k.this;
            List unused2 = kVar2.k0 = kVar2.a(jSONObject);
            if (isValid) {
                k.this.x0.setEnabledAmazonAdUnitIds(CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", "")));
            }
            k.this.s0().a(jSONObject);
            k.this.b(jSONObject);
            l2.b(((Boolean) k.this.a(l4.S5)).booleanValue());
            l2.a(((Boolean) k.this.a(l4.T5)).booleanValue());
            k.this.Q0();
            if (!((Boolean) k.this.a(l4.V2)).booleanValue() || isValid || !n0.a(k.o())) {
                k.this.O0();
                return;
            }
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            k.this.T0();
        }
    }

    public class b implements p0.c {
        public b() {
        }

        public void a(p0.b bVar) {
            k.this.O();
            if (o.a()) {
                o O = k.this.O();
                O.a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + bVar);
            }
            k.this.o0.set(bVar.b());
            if (bVar.a()) {
                k.this.O();
                if (o.a()) {
                    k.this.O().a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
                }
                k.this.S0();
                k.this.R0();
                return;
            }
            k.this.c("Initializing SDK in MAX environment...");
        }
    }

    public class c implements h5.b {
        public c() {
        }

        public void a(JSONObject jSONObject) {
            k.this.c(jSONObject);
            k.this.i.set(false);
            k.this.O0();
        }
    }

    public class d implements n3.a {
        final /* synthetic */ n3 a;

        public d(n3 n3Var) {
            this.a = n3Var;
        }

        public void a() {
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (k.this.l0) {
                try {
                    if (!k.this.p0) {
                        k.this.S0();
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.a.b(this);
        }

        public void b() {
        }
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new Wja3o2vx62(6));
            G0 = true;
        } catch (Throwable unused) {
            G0 = false;
        }
    }

    public k(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        C0 = this;
        this.j = appLovinSdkSettings;
        this.d = System.currentTimeMillis();
        this.p0 = true;
        if (F0()) {
            D0 = context.getApplicationContext();
            if (context instanceof Activity) {
                this.c = new WeakReference((Activity) context);
                return;
            }
            return;
        }
        throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://developers.applovin.com/en/android/overview/integration");
    }

    private void A0() {
        Context context = D0;
        o O2 = O();
        o4 p02 = p0();
        p0 y2 = y();
        a(context);
        m0();
        j();
        p();
        c0();
        S().a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.a(this);
        String str = this.a;
        if (str == null || str.length() != 86) {
            o.h("AppLovinSdk", "SDK key provided is invalid (" + this.a + "). Expected length: 86 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (StringUtils.isValidString(this.f3508b) && this.f3508b.length() != 36) {
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Axon event key length "), this.f3508b, " is invalid - expected 36");
            if (!a7.c(this)) {
                o.h("AppLovinSdk", OooO0oO);
            } else {
                throw new IllegalArgumentException(OooO0oO);
            }
        }
        if (y2.l()) {
            String str2 = "Terms Flow has been replaced. " + y2.g();
            if (!a7.c(this)) {
                o.h("AppLovinSdk", str2);
            } else {
                throw new IllegalStateException(str2);
            }
        }
        if (a7.i()) {
            o.h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!a7.b(this)) {
            o.h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (a7.k(context)) {
            this.j.setVerboseLogging(true);
        }
        o0().a(l4.k, Boolean.valueOf(this.j.isVerboseLoggingEnabled()));
        l3.d(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        n4 n4Var = n4.c;
        if (TextUtils.isEmpty((String) p02.a(n4Var, (Object) null, defaultSharedPreferences))) {
            this.r0 = true;
            p02.b(n4Var, (Object) Boolean.toString(true), defaultSharedPreferences);
        } else {
            p02.b(n4Var, (Object) Boolean.toString(false), defaultSharedPreferences);
        }
        n4 n4Var2 = n4.d;
        if (((Boolean) p02.a(n4Var2, Boolean.FALSE)).booleanValue()) {
            if (o.a()) {
                O2.a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.s0 = true;
        } else {
            if (o.a()) {
                O2.a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            p02.b(n4Var2, Boolean.TRUE);
            p02.b(n4.r, Boolean.valueOf(y2.j()));
        }
        n4 n4Var3 = n4.e;
        this.f = ((Long) p02.a(n4Var3, 0L)).longValue() + 1;
        p0().b(n4Var3, Long.valueOf(this.f));
        n4 n4Var4 = n4.f;
        this.g = (Long) p02.a(n4Var4, (Object) null);
        p0().b(n4Var4, Long.valueOf(F0));
        n4 n4Var5 = n4.g;
        String str3 = (String) p02.a(n4Var5, (Object) null);
        if (StringUtils.isValidString(str3)) {
            if (AppLovinSdk.VERSION_CODE > a7.g(str3)) {
                p02.b(n4Var5, AppLovinSdk.VERSION);
            }
        } else {
            p02.b(n4Var5, AppLovinSdk.VERSION);
        }
        v0().d(y1.e, CollectionUtils.map("details", "isInitProviderContextSet=" + E0));
    }

    public static boolean F0() {
        return G0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0() {
        if (!q0().d()) {
            O();
            if (o.a()) {
                O().a("AppLovinSdk", "Timing out adapters init...");
            }
            q0().e();
            b(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0() {
        r5 q02 = q0();
        int i2 = this.t0 + 1;
        this.t0 = i2;
        q02.a((w4) new h5(i2, this, new c()), r5.b.CORE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0() {
        if (G0()) {
            e2.b(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0() {
        synchronized (this.l0) {
            try {
                boolean a2 = n0.a(o());
                if (!G0()) {
                    O();
                    if (o.a()) {
                        o O2 = O();
                        O2.a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + V());
                    }
                }
                if (!((Boolean) a(l4.W2)).booleanValue() || a2) {
                    S0();
                }
                if (((Boolean) a(l4.V2)).booleanValue() && !a2) {
                    O();
                    if (o.a()) {
                        O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    T0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private r N0() {
        if (!e4.f(D0)) {
            return null;
        }
        try {
            return new r(this);
        } catch (Throwable th) {
            o.b("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void O0() {
        Long l2 = (Long) a(l4.e3);
        if (l2.longValue() >= 0 && this.i.compareAndSet(false, true)) {
            u7.a(l2.longValue(), false, this, new C3407Wja3o2vx62(3, this));
        }
    }

    /* access modifiers changed from: private */
    public void Q0() {
        if (!G0()) {
            c("Initializing SDK in non-MAX environment...");
        } else if (!this.n0.compareAndSet(false, true)) {
            c("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else if (!y().j()) {
            c("Consent flow is not enabled. Initializing SDK in MAX environment...");
        } else {
            y().a(u0(), (p0.c) new b());
        }
    }

    /* access modifiers changed from: private */
    public void T0() {
        n3 c02 = c0();
        c02.a((n3.a) new d(c02));
    }

    private Map W() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) a(l4.Y3)));
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    public static long n() {
        return F0;
    }

    public static Context o() {
        return D0;
    }

    public a1 A() {
        Object obj = this.V.get();
        if (obj == null) {
            synchronized (this.V) {
                try {
                    obj = this.V.get();
                    if (obj == null) {
                        obj = new a1(this);
                        this.V.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.V) {
            obj = null;
        }
        return (a1) obj;
    }

    public l B() {
        Object obj = this.A.get();
        if (obj == null) {
            synchronized (this.A) {
                try {
                    obj = this.A.get();
                    if (obj == null) {
                        obj = new l(this);
                        this.A.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.A) {
            obj = null;
        }
        return (l) obj;
    }

    public boolean B0() {
        boolean z2;
        synchronized (this.l0) {
            z2 = this.q0;
        }
        return z2;
    }

    public e1 C() {
        Object obj = this.E.get();
        if (obj == null) {
            synchronized (this.E) {
                try {
                    obj = this.E.get();
                    if (obj == null) {
                        obj = new e1(this);
                        this.E.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.E) {
            obj = null;
        }
        return (e1) obj;
    }

    public boolean C0() {
        return this.r0;
    }

    public String D() {
        return this.u0;
    }

    public boolean D0() {
        boolean z2;
        synchronized (this.w0) {
            z2 = this.v0 != null;
        }
        return z2;
    }

    public m1 E() {
        return this.u;
    }

    public boolean E0() {
        boolean z2;
        synchronized (this.l0) {
            z2 = this.p0;
        }
        return z2;
    }

    public String F() {
        return w0().d();
    }

    public EventServiceImpl G() {
        Object obj = this.o.get();
        if (obj == null) {
            synchronized (this.o) {
                try {
                    obj = this.o.get();
                    if (obj == null) {
                        obj = new EventServiceImpl(this);
                        this.o.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.o) {
            obj = null;
        }
        return (EventServiceImpl) obj;
    }

    public boolean G0() {
        return StringUtils.containsIgnoreCase(V(), AppLovinMediationProvider.MAX);
    }

    public m H() {
        Object obj = this.H.get();
        if (obj == null) {
            synchronized (this.H) {
                try {
                    obj = this.H.get();
                    if (obj == null) {
                        obj = new m(this);
                        this.H.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.H) {
            obj = null;
        }
        return (m) obj;
    }

    public boolean H0() {
        return a7.a("com.unity3d.player.UnityPlayerActivity");
    }

    public n I() {
        Object obj = this.J.get();
        if (obj == null) {
            synchronized (this.J) {
                try {
                    obj = this.J.get();
                    if (obj == null) {
                        obj = new n(this);
                        this.J.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.J) {
            obj = null;
        }
        return (n) obj;
    }

    public Activity J() {
        WeakReference weakReference;
        if (!((Boolean) a(l4.m4)).booleanValue() || (weakReference = this.c) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public AppLovinSdkInitializationConfiguration K() {
        return this.v0;
    }

    public long L() {
        return this.d;
    }

    public Long M() {
        return this.g;
    }

    public void M0() {
        b(false);
    }

    public long N() {
        return this.f;
    }

    public o O() {
        return this.r;
    }

    public r2 P() {
        return this.t;
    }

    public void P0() {
        if (!StringUtils.isValidString(this.l)) {
            this.l = AppLovinMediationProvider.MAX;
        }
    }

    public com.applovin.impl.mediation.d Q() {
        Object obj = this.h0.get();
        if (obj == null) {
            synchronized (this.h0) {
                try {
                    obj = this.h0.get();
                    if (obj == null) {
                        obj = new com.applovin.impl.mediation.d(this);
                        this.h0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.h0) {
            obj = null;
        }
        return (com.applovin.impl.mediation.d) obj;
    }

    public e R() {
        return this.i0;
    }

    public void R0() {
        u().a();
    }

    public com.applovin.impl.mediation.f S() {
        Object obj = this.c0.get();
        if (obj == null) {
            synchronized (this.c0) {
                try {
                    obj = this.c0.get();
                    if (obj == null) {
                        obj = new com.applovin.impl.mediation.f(this);
                        this.c0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.c0) {
            obj = null;
        }
        return (com.applovin.impl.mediation.f) obj;
    }

    public void S0() {
        synchronized (this.l0) {
            this.p0 = true;
            q0().f();
            d();
        }
    }

    public g T() {
        Object obj = this.b0.get();
        if (obj == null) {
            synchronized (this.b0) {
                try {
                    obj = this.b0.get();
                    if (obj == null) {
                        obj = new g(this);
                        this.b0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.b0) {
            obj = null;
        }
        return (g) obj;
    }

    public f3 U() {
        Object obj = this.f0.get();
        if (obj == null) {
            synchronized (this.f0) {
                try {
                    obj = this.f0.get();
                    if (obj == null) {
                        obj = new f3(this);
                        this.f0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.f0) {
            obj = null;
        }
        return (f3) obj;
    }

    public void U0() {
        o.h("AppLovinSdk", "Resetting SDK state...");
        o0().a();
        o0().e();
        if (this.m0.compareAndSet(true, false)) {
            S0();
        } else {
            this.m0.set(true);
        }
    }

    public String V() {
        return this.l;
    }

    public void V0() {
        if (!StringUtils.isValidString(this.u0)) {
            this.u0 = AppLovinMediationProvider.MAX;
            O();
            if (o.a()) {
                O().a("AppLovinSdk", "Detected mediation provider: MAX");
            }
        }
    }

    public void W0() {
        z().n();
    }

    public MediationServiceImpl X() {
        Object obj = this.d0.get();
        if (obj == null) {
            synchronized (this.d0) {
                try {
                    obj = this.d0.get();
                    if (obj == null) {
                        obj = new MediationServiceImpl(this);
                        this.d0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.d0) {
            obj = null;
        }
        return (MediationServiceImpl) obj;
    }

    public void X0() {
        a((Map) null);
    }

    public j3 Y() {
        Object obj = this.z.get();
        if (obj == null) {
            synchronized (this.z) {
                try {
                    obj = this.z.get();
                    if (obj == null) {
                        obj = new j3(this);
                        this.z.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.z) {
            obj = null;
        }
        return (j3) obj;
    }

    public void Y0() {
        if (AppLovinMediationProvider.ADMOB.equalsIgnoreCase(this.l) && ((Boolean) a(l4.C3)).booleanValue()) {
            String str = (String) a(l4.B3);
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = new StringBuilder();
                String str2 = AppLovinSdk.VERSION;
                sb.append(str2);
                sb.append(".");
                if (!str.startsWith(sb.toString())) {
                    String OooO00o = C2371HISPj7KHQ7.OooO00o("Mismatched AdMob adapter (", str, ") and AppLovin SDK (", str2, ") versions detected, which may cause compatibility issues.");
                    o.h("AppLovinSdk", OooO00o);
                    AppLovinSdkUtils.runOnUiThread(true, new C3419BsUTWEAMAI(3, this, OooO00o));
                }
            }
        }
    }

    public k3 Z() {
        Object obj = this.e0.get();
        if (obj == null) {
            synchronized (this.e0) {
                try {
                    obj = this.e0.get();
                    if (obj == null) {
                        obj = new k3();
                        this.e0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.e0) {
            obj = null;
        }
        return (k3) obj;
    }

    public p a0() {
        Object obj = this.g0.get();
        if (obj == null) {
            synchronized (this.g0) {
                try {
                    obj = this.g0.get();
                    if (obj == null) {
                        obj = new p(this);
                        this.g0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.g0) {
            obj = null;
        }
        return (p) obj;
    }

    public AppLovinNativeAdService b0() {
        Object obj = this.n.get();
        if (obj == null) {
            synchronized (this.n) {
                try {
                    obj = this.n.get();
                    if (obj == null) {
                        obj = new AppLovinNativeAdService(this);
                        this.n.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.n) {
            obj = null;
        }
        return (AppLovinNativeAdService) obj;
    }

    public n3 c0() {
        Object obj = this.M.get();
        if (obj == null) {
            synchronized (this.M) {
                try {
                    obj = this.M.get();
                    if (obj == null) {
                        obj = new n3(o());
                        this.M.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.M) {
            obj = null;
        }
        return (n3) obj;
    }

    public w3 d0() {
        Object obj = this.T.get();
        if (obj == null) {
            synchronized (this.T) {
                try {
                    obj = this.T.get();
                    if (obj == null) {
                        obj = new w3(this);
                        this.T.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.T) {
            obj = null;
        }
        return (w3) obj;
    }

    public com.applovin.impl.sdk.network.b e0() {
        Object obj = this.Z.get();
        if (obj == null) {
            synchronized (this.Z) {
                try {
                    obj = this.Z.get();
                    if (obj == null) {
                        obj = new com.applovin.impl.sdk.network.b(this);
                        this.Z.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.Z) {
            obj = null;
        }
        return (com.applovin.impl.sdk.network.b) obj;
    }

    public PostbackServiceImpl f0() {
        Object obj = this.Y.get();
        if (obj == null) {
            synchronized (this.Y) {
                try {
                    obj = this.Y.get();
                    if (obj == null) {
                        obj = new PostbackServiceImpl(this);
                        this.Y.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.Y) {
            obj = null;
        }
        return (PostbackServiceImpl) obj;
    }

    public r g0() {
        Object obj = this.B.get();
        if (obj == null) {
            synchronized (this.B) {
                try {
                    obj = this.B.get();
                    if (obj == null) {
                        obj = N0();
                        if (obj == null) {
                            obj = this.B;
                        }
                        this.B.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.B) {
            obj = null;
        }
        return (r) obj;
    }

    public String h0() {
        return w0().a();
    }

    public e i() {
        Object obj = this.F.get();
        if (obj == null) {
            synchronized (this.F) {
                try {
                    obj = this.F.get();
                    if (obj == null) {
                        obj = new e(this);
                        this.F.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.F) {
            obj = null;
        }
        return (e) obj;
    }

    public String i0() {
        return this.a;
    }

    public i j() {
        Object obj = this.a0.get();
        if (obj == null) {
            synchronized (this.a0) {
                try {
                    obj = this.a0.get();
                    if (obj == null) {
                        obj = new i(this);
                        this.a0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.a0) {
            obj = null;
        }
        return (i) obj;
    }

    public MaxSegmentCollectionImpl j0() {
        return (MaxSegmentCollectionImpl) this.k;
    }

    public AppLovinAdServiceImpl k() {
        Object obj = this.m.get();
        if (obj == null) {
            synchronized (this.m) {
                try {
                    obj = this.m.get();
                    if (obj == null) {
                        obj = new AppLovinAdServiceImpl(this);
                        this.m.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.m) {
            obj = null;
        }
        return (AppLovinAdServiceImpl) obj;
    }

    public Map k0() {
        MaxSegmentCollectionImpl j02 = j0();
        if (j02 == null) {
            return null;
        }
        return j02.getJsonData();
    }

    public g l() {
        Object obj = this.K.get();
        if (obj == null) {
            synchronized (this.K) {
                try {
                    obj = this.K.get();
                    if (obj == null) {
                        obj = new g(this);
                        this.K.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.K) {
            obj = null;
        }
        return (g) obj;
    }

    public k4 l0() {
        Object obj = this.O.get();
        if (obj == null) {
            synchronized (this.O) {
                try {
                    obj = this.O.get();
                    if (obj == null) {
                        obj = new k4(this);
                        this.O.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.O) {
            obj = null;
        }
        return (k4) obj;
    }

    public h m() {
        Object obj = this.X.get();
        if (obj == null) {
            synchronized (this.X) {
                try {
                    obj = this.X.get();
                    if (obj == null) {
                        obj = new h(this);
                        this.X.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.X) {
            obj = null;
        }
        return (h) obj;
    }

    public SessionTracker m0() {
        Object obj = this.I.get();
        if (obj == null) {
            synchronized (this.I) {
                try {
                    obj = this.I.get();
                    if (obj == null) {
                        obj = new SessionTracker(this);
                        this.I.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.I) {
            obj = null;
        }
        return (SessionTracker) obj;
    }

    public AppLovinSdkSettings n0() {
        return this.j;
    }

    public m4 o0() {
        Object obj = this.x.get();
        if (obj == null) {
            synchronized (this.x) {
                try {
                    obj = this.x.get();
                    if (obj == null) {
                        obj = new m4(this);
                        this.x.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.x) {
            obj = null;
        }
        return (m4) obj;
    }

    public ArrayService p() {
        Object obj = this.U.get();
        if (obj == null) {
            synchronized (this.U) {
                try {
                    obj = this.U.get();
                    if (obj == null) {
                        obj = new ArrayService(this);
                        this.U.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.U) {
            obj = null;
        }
        return (ArrayService) obj;
    }

    public o4 p0() {
        Object obj = this.C.get();
        if (obj == null) {
            synchronized (this.C) {
                try {
                    obj = this.C.get();
                    if (obj == null) {
                        obj = new o4(this);
                        this.C.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.C) {
            obj = null;
        }
        return (o4) obj;
    }

    public i q() {
        Object obj = this.P.get();
        if (obj == null) {
            synchronized (this.P) {
                try {
                    obj = this.P.get();
                    if (obj == null) {
                        obj = new i(this);
                        this.P.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.P) {
            obj = null;
        }
        return (i) obj;
    }

    public r5 q0() {
        Object obj = this.w.get();
        if (obj == null) {
            synchronized (this.w) {
                try {
                    obj = this.w.get();
                    if (obj == null) {
                        obj = new r5(this);
                        this.w.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.w) {
            obj = null;
        }
        return (r5) obj;
    }

    public String r() {
        return this.f3508b;
    }

    public m6 r0() {
        Object obj = this.R.get();
        if (obj == null) {
            synchronized (this.R) {
                try {
                    obj = this.R.get();
                    if (obj == null) {
                        obj = new m6(this);
                        this.R.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.R) {
            obj = null;
        }
        return (m6) obj;
    }

    public String s() {
        return w0().b();
    }

    public s6 s0() {
        Object obj = this.j0.get();
        if (obj == null) {
            synchronized (this.j0) {
                try {
                    obj = this.j0.get();
                    if (obj == null) {
                        obj = new s6(this);
                        this.j0.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.j0) {
            obj = null;
        }
        return (s6) obj;
    }

    public CmpServiceImpl t() {
        Object obj = this.p.get();
        if (obj == null) {
            synchronized (this.p) {
                try {
                    obj = this.p.get();
                    if (obj == null) {
                        obj = new CmpServiceImpl(this);
                        this.p.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.p) {
            obj = null;
        }
        return (CmpServiceImpl) obj;
    }

    public long t0() {
        if (this.h == 0) {
            return -1;
        }
        return System.currentTimeMillis() - this.h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CoreSdk{sdkKey='");
        sb.append(this.a);
        sb.append("', enabled=");
        sb.append(this.q0);
        sb.append(", isFirstSession=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.r0, '}');
    }

    public j u() {
        Object obj = this.N.get();
        if (obj == null) {
            synchronized (this.N) {
                try {
                    obj = this.N.get();
                    if (obj == null) {
                        obj = new j(this);
                        this.N.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.N) {
            obj = null;
        }
        return (j) obj;
    }

    public Activity u0() {
        Activity b2 = a(o()).b();
        return b2 != null ? b2 : J();
    }

    public String v() {
        return w0().c();
    }

    public y6 v0() {
        return this.v;
    }

    public SdkConfigurationImpl w() {
        return this.x0;
    }

    public z6 w0() {
        Object obj = this.D.get();
        if (obj == null) {
            synchronized (this.D) {
                try {
                    obj = this.D.get();
                    if (obj == null) {
                        obj = new z6(this);
                        this.D.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.D) {
            obj = null;
        }
        return (z6) obj;
    }

    public m0 x() {
        Object obj = this.y.get();
        if (obj == null) {
            synchronized (this.y) {
                try {
                    obj = this.y.get();
                    if (obj == null) {
                        obj = new m0(this);
                        this.y.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.y) {
            obj = null;
        }
        return (m0) obj;
    }

    public y7 x0() {
        Object obj = this.L.get();
        if (obj == null) {
            synchronized (this.L) {
                try {
                    obj = this.L.get();
                    if (obj == null) {
                        obj = new y7(this);
                        this.L.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.L) {
            obj = null;
        }
        return (y7) obj;
    }

    public p0 y() {
        Object obj = this.Q.get();
        if (obj == null) {
            synchronized (this.Q) {
                try {
                    obj = this.Q.get();
                    if (obj == null) {
                        obj = new p0(this);
                        this.Q.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.Q) {
            obj = null;
        }
        return (p0) obj;
    }

    public AppLovinSdk y0() {
        return this.q;
    }

    public z0 z() {
        Object obj = this.S.get();
        if (obj == null) {
            synchronized (this.S) {
                try {
                    obj = this.S.get();
                    if (obj == null) {
                        obj = new z0(this);
                        this.S.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.S) {
            obj = null;
        }
        return (z0) obj;
    }

    public boolean z0() {
        return this.s0;
    }

    private void d() {
        r5 q02 = q0();
        int i2 = this.t0 + 1;
        this.t0 = i2;
        q02.a((w4) new h5(i2, this, new a()), r5.b.CORE);
    }

    public com.applovin.impl.c e() {
        return a(D0);
    }

    public a f() {
        Object obj = this.G.get();
        if (obj == null) {
            synchronized (this.G) {
                try {
                    obj = this.G.get();
                    if (obj == null) {
                        obj = new a(this);
                        this.G.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.G) {
            obj = null;
        }
        return (a) obj;
    }

    public f g() {
        return this.s;
    }

    public d h() {
        Object obj = this.W.get();
        if (obj == null) {
            synchronized (this.W) {
                try {
                    obj = this.W.get();
                    if (obj == null) {
                        obj = new d(this);
                        this.W.set(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (obj == this.W) {
            obj = null;
        }
        return (d) obj;
    }

    public static void b(Context context) {
        if (context != null) {
            D0 = context.getApplicationContext();
            E0 = true;
        }
    }

    /* access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        if (JsonUtils.isValid(jSONObject)) {
            this.h = System.currentTimeMillis();
            n0.c(jSONObject, this);
            n0.b(jSONObject, this);
            n0.a(jSONObject, this);
            b3.f(jSONObject, this);
            b3.d(jSONObject, this);
            b3.e(jSONObject, this);
            b3.g(jSONObject, this);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        A0();
        this.j.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            o.g("AppLovinSdk", "Setting plugin version: ".concat(pluginVersion));
            o0().a(l4.B3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) a(l4.s)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        r5 q02 = q0();
        w4 w4Var = this.A0;
        r5.b bVar = r5.b.CORE;
        q02.a(w4Var, bVar);
        q0().a(this.B0, bVar);
    }

    public void a(AppLovinSdk appLovinSdk) {
        this.q = appLovinSdk;
    }

    public static String a(String str) {
        return a(str, (List) null);
    }

    public static String a(int i2) {
        return a(i2, (List) null);
    }

    public static String a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context o2 = o();
        return a(o2.getResources().getIdentifier(str, "string", o2.getPackageName()), list);
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", str);
        }
        q0().a((w4) new q5(this));
    }

    public static String a(int i2, List list) {
        String string = o().getResources().getString(i2);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        for (String h2 : JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList())) {
            o.h("AppLovinSdk", h2);
        }
    }

    public void c() {
        synchronized (this.l0) {
            try {
                if (!this.p0 && !this.q0) {
                    S0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.applovin.impl.c a(Context context) {
        if (H0 == null) {
            synchronized (I0) {
                try {
                    if (H0 == null) {
                        H0 = new com.applovin.impl.c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return H0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        if (!a7.c(this)) {
            HashMap hashMap = new HashMap();
            hashMap.put("details", AppLovinMediationProvider.ADMOB);
            hashMap.put("error_message", str);
            E().a(y1.w0, "adapterVersionMismatch", (Map) hashMap);
            return;
        }
        throw new IllegalStateException(str);
    }

    public List c(l4 l4Var) {
        return o0().c(l4Var);
    }

    public void c(n4 n4Var) {
        p0().b(n4Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.sdk.AppLovinSdkInitializationConfiguration r5, com.applovin.sdk.AppLovinSdk.SdkInitializationListener r6) {
        /*
            r4 = this;
            java.lang.String r0 = "AppLovin SDK already initialized with configuration: "
            java.lang.Object r1 = r4.w0
            monitor-enter(r1)
            com.applovin.sdk.AppLovinSdkInitializationConfiguration r2 = r4.v0     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0038
            java.lang.String r5 = "AppLovinSdk"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r2.<init>(r0)     // Catch:{ all -> 0x0034 }
            com.applovin.sdk.AppLovinSdkInitializationConfiguration r0 = r4.v0     // Catch:{ all -> 0x0034 }
            r2.append(r0)     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = ". Ignoring the provided initialization configuration."
            r2.append(r0)     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0034 }
            com.applovin.impl.sdk.o.h(r5, r0)     // Catch:{ all -> 0x0034 }
            boolean r5 = r4.B0()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x0036
            if (r6 == 0) goto L_0x0036
            oOOO0O0O.o00ooo0.eyd3OXAZgV r5 = new oOOO0O0O.o00ooo0.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            r0 = 0
            r5.<init>(r4, r6, r0)     // Catch:{ all -> 0x0034 }
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThread(r5)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x0034:
            r5 = move-exception
            goto L_0x0065
        L_0x0036:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x0038:
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0034 }
            r4.e = r2     // Catch:{ all -> 0x0034 }
            r4.v0 = r5     // Catch:{ all -> 0x0034 }
            r4.y0 = r6     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r5.getSdkKey()     // Catch:{ all -> 0x0034 }
            r4.a = r6     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r5.getAxonEventKey()     // Catch:{ all -> 0x0034 }
            r4.f3508b = r6     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r5.getMediationProvider()     // Catch:{ all -> 0x0034 }
            r4.l = r6     // Catch:{ all -> 0x0034 }
            com.applovin.mediation.MaxSegmentCollection r6 = r5.getSegmentCollection()     // Catch:{ all -> 0x0034 }
            r4.k = r6     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o00ooOoO.BsUTWEAMAI r6 = new oOOO0O0O.o00ooOoO.BsUTWEAMAI     // Catch:{ all -> 0x0034 }
            r0 = 2
            r6.<init>(r0, r4, r5)     // Catch:{ all -> 0x0034 }
            com.applovin.impl.a7.a((java.lang.Runnable) r6)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x0065:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.k.a(com.applovin.sdk.AppLovinSdkInitializationConfiguration, com.applovin.sdk.AppLovinSdk$SdkInitializationListener):void");
    }

    public void b(boolean z2) {
        AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (!y().i() && (sdkInitializationListener = this.y0) != null) {
            if (B0()) {
                this.y0 = null;
                this.z0 = null;
                S().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
            } else if (this.z0 != sdkInitializationListener) {
                S().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
                if (((Boolean) a(l4.p)).booleanValue()) {
                    this.y0 = null;
                } else {
                    this.z0 = sdkInitializationListener;
                }
            } else {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "enabled", B0());
            JsonUtils.putBoolean(jSONObject, com.ironsource.e4.f, z2);
            JsonUtils.putBoolean(jSONObject, "consent_flow_shown", this.o0.get());
            HashMap hashMap = new HashMap();
            hashMap.put("duration_ms", String.valueOf(System.currentTimeMillis() - this.e));
            hashMap.put("details", jSONObject.toString());
            this.v.d(y1.i, (Map) hashMap);
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3431eyd3OXAZgV(this, sdkInitializationListener, 1), Math.max(0, ((Long) a(l4.q)).longValue()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.x0);
    }

    /* access modifiers changed from: private */
    public List a(JSONObject jSONObject) {
        List<String> asList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(asList.size());
        for (String formatFromString : asList) {
            MaxAdFormat formatFromString2 = MaxAdFormat.formatFromString(formatFromString);
            if (formatFromString2 != null) {
                arrayList.add(formatFromString2);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.x0);
    }

    public void a(boolean z2) {
        synchronized (this.l0) {
            this.p0 = false;
            this.q0 = z2;
        }
        if (z2) {
            List a2 = l3.a(this);
            if (a2.isEmpty()) {
                q0().e();
                M0();
                return;
            }
            Long l2 = (Long) a(g3.L6);
            f6 f6Var = new f6(this, true, "timeoutInitAdapters", new C3407Wja3o2vx62(2, this));
            O();
            if (o.a()) {
                o O2 = O();
                O2.a("AppLovinSdk", "Waiting for required adapters to init: " + a2 + " - timing out in " + l2 + "ms...");
            }
            q0().a(f6Var, r5.b.TIMEOUT, l2.longValue(), true);
        }
    }

    public List b(l4 l4Var) {
        return o0().b(l4Var);
    }

    public void b(n4 n4Var, Object obj) {
        p0().b(n4Var, obj);
    }

    public Object b(n4 n4Var) {
        return p0().a(n4Var);
    }

    public String b() {
        if (StringUtils.isValidString(this.u0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map W2 = W();
        List c2 = c(l4.a4);
        Boolean bool = (Boolean) a(l4.b4);
        if (W2.isEmpty() && !bool.booleanValue()) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Integer num = (Integer) a(l4.Z3);
            int length = stackTrace.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                if (num.intValue() <= 0) {
                    break;
                }
                String className = stackTraceElement.getClassName();
                Iterator it2 = c2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (className.startsWith((String) it2.next())) {
                            break;
                        }
                    } else {
                        for (Map.Entry entry : W2.entrySet()) {
                            if (className.startsWith((String) entry.getKey())) {
                                this.u0 = (String) entry.getValue();
                                O();
                                if (o.a()) {
                                    o O2 = O();
                                    O2.a("AppLovinSdk", "Detected mediation provider: " + this.u0);
                                }
                                return null;
                            }
                        }
                        if (bool.booleanValue()) {
                            arrayList.add(className);
                        }
                        num = Integer.valueOf(num.intValue() - 1);
                    }
                }
                i2++;
            }
        } catch (Throwable th) {
            E().a("AppLovinSdk", "detectMediationProvider", th);
        }
        this.u0 = "unknown";
        O();
        if (o.a()) {
            O().k("AppLovinSdk", "Unable to detect mediation provider");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String join = StringUtils.join(",", arrayList);
        if (!((Boolean) a(l4.c4)).booleanValue()) {
            return join;
        }
        E().a(y1.d, "detectMediationProvider", (Map) CollectionUtils.hashMap("details", join));
        return null;
    }

    public void a(a3 a3Var) {
        if (!q0().d()) {
            List a2 = l3.a(this);
            if (a2.size() > 0 && S().a().containsAll(a2)) {
                O();
                if (o.a()) {
                    O().a("AppLovinSdk", "All required adapters initialized");
                }
                q0().e();
                M0();
            }
        }
    }

    public boolean a(MaxAdFormat maxAdFormat) {
        List list = this.k0;
        return list != null && list.size() > 0 && !this.k0.contains(maxAdFormat);
    }

    public void a() {
        String str = (String) p0().a(n4.g, (Object) null);
        if (StringUtils.isValidString(str) && AppLovinSdk.VERSION_CODE < a7.g(str)) {
            o.h("AppLovinSdk", OooOOO0.OooO0Oo(new StringBuilder("Current version ("), AppLovinSdk.VERSION, ") is older than earlier installed version (", str, "), which may cause compatibility issues."));
        }
    }

    public Object a(l4 l4Var) {
        return o0().a(l4Var);
    }

    public boolean a(l4 l4Var, MaxAdFormat maxAdFormat) {
        return b(l4Var).contains(maxAdFormat);
    }

    public void a(Map map) {
        U().a(map);
    }

    public void a(Uri uri) {
        C().a(uri);
    }

    public void a(String str, Object obj, SharedPreferences.Editor editor) {
        p0().a(str, obj, editor);
    }

    public Object a(n4 n4Var) {
        return a(n4Var, (Object) null);
    }

    public Object a(n4 n4Var, Object obj) {
        return p0().a(n4Var, obj);
    }

    public Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return o4.a(str, obj, cls, sharedPreferences);
    }

    public void a(SharedPreferences sharedPreferences) {
        p0().a(sharedPreferences);
    }
}
