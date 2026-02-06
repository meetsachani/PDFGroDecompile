package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import org.json.JSONArray;
import org.json.JSONObject;

public class t5 extends w4 {
    private static final AtomicBoolean p = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final String g;
    /* access modifiers changed from: private */
    public final MaxAdFormat h;
    private final JSONObject i;
    private final List j;
    /* access modifiers changed from: private */
    public final a.C0012a k;
    /* access modifiers changed from: private */
    public final WeakReference l;
    private final String m;
    private long n;
    /* access modifiers changed from: private */
    public final List o;

    public class b extends w4 {
        /* access modifiers changed from: private */
        public final long g;
        /* access modifiers changed from: private */
        public final int h;
        /* access modifiers changed from: private */
        public final q2 i;
        /* access modifiers changed from: private */
        public final List j;

        public class a extends z2 {
            public a(a.C0012a aVar) {
                super(aVar);
            }

            public void onAdLoadFailed(String str, MaxError maxError) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                o unused = b.this.c;
                if (o.a()) {
                    o g = b.this.c;
                    String f = b.this.f3570b;
                    StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Ad failed to load in ", " ms for ", elapsedRealtime);
                    OooOO0o.append(t5.this.h.getLabel());
                    OooOO0o.append(" ad unit ");
                    OooOO0o.append(t5.this.g);
                    OooOO0o.append(" with error: ");
                    OooOO0o.append(maxError);
                    g.a(f, OooOO0o.toString());
                }
                b bVar = b.this;
                bVar.b("failed to load ad: " + maxError.getCode());
                b bVar2 = b.this;
                bVar2.a(bVar2.i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, elapsedRealtime, maxError);
                if (b.this.h < b.this.j.size() - 1) {
                    b bVar3 = b.this;
                    b.this.a.q0().a((w4) new b(bVar3.h + 1, b.this.j), r5.b.MEDIATION);
                    return;
                }
                t5.this.b((MaxError) new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
            }

            public void onAdLoaded(MaxAd maxAd) {
                b.this.b("loaded ad");
                long elapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                o unused = b.this.c;
                if (o.a()) {
                    o b2 = b.this.c;
                    String a = b.this.f3570b;
                    StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Ad loaded in ", "ms for ", elapsedRealtime);
                    OooOO0o.append(t5.this.h.getLabel());
                    OooOO0o.append(" ad unit ");
                    OooOO0o.append(t5.this.g);
                    b2.a(a, OooOO0o.toString());
                }
                q2 q2Var = (q2) maxAd;
                b.this.a(q2Var, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, elapsedRealtime, (MaxError) null);
                int c = b.this.h;
                while (true) {
                    c++;
                    if (c < b.this.j.size()) {
                        b bVar = b.this;
                        bVar.a((q2) bVar.j.get(c), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1, (MaxError) null);
                    } else {
                        t5.this.b(q2Var);
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: private */
        public void b(String str) {
        }

        public void run() {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Loading ad " + (this.h + 1) + " of " + this.j.size() + " from " + this.i.c() + " for " + t5.this.h.getLabel() + " ad unit " + t5.this.g);
            }
            b("started to load ad");
            Context context = (Context) t5.this.l.get();
            Activity u0 = context instanceof Activity ? (Activity) context : this.a.u0();
            this.a.a0().b(this.i);
            this.a.X().loadThirdPartyMediatedAd(t5.this.g, this.i, u0, new a(t5.this.k));
        }

        private b(int i2, List list) {
            super(t5.this.f3570b, t5.this.a, t5.this.g);
            this.g = SystemClock.elapsedRealtime();
            this.h = i2;
            this.i = (q2) list.get(i2);
            this.j = list;
        }

        /* access modifiers changed from: private */
        public void a(q2 q2Var, MaxNetworkResponseInfo.AdLoadState adLoadState, long j2, MaxError maxError) {
            MaxNetworkResponseInfo.AdLoadState adLoadState2 = adLoadState;
            t5.this.o.add(new MaxNetworkResponseInfoImpl(adLoadState2, l3.a(q2Var.b()), q2Var.F(), q2Var.T(), j2, q2Var.C(), maxError));
        }
    }

    public t5(String str, MaxAdFormat maxAdFormat, Map map, JSONObject jSONObject, Context context, k kVar, a.C0012a aVar) {
        super("TaskProcessMediationWaterfall", kVar, str);
        this.g = str;
        this.h = maxAdFormat;
        this.i = jSONObject;
        this.k = aVar;
        this.l = new WeakReference(context);
        this.m = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray OooO = C3038OoooO.OooO(jSONObject, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS);
        this.j = new ArrayList(OooO.length());
        for (int i2 = 0; i2 < OooO.length(); i2++) {
            this.j.add(q2.a(map, JsonUtils.getJSONObject(OooO, i2, (JSONObject) null), jSONObject, kVar));
        }
        this.o = new ArrayList(this.j.size());
    }

    public void run() {
        MaxErrorImpl maxErrorImpl;
        this.n = SystemClock.elapsedRealtime();
        if (this.i.optBoolean("is_testing", false) && !this.a.s0().c() && p.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 4));
        }
        if (this.j.size() > 0) {
            if (o.a()) {
                this.c.a(this.f3570b, "Starting waterfall for " + this.h.getLabel() + " ad unit " + this.g + " with " + this.j.size() + " ad(s)...");
            }
            this.a.q0().a((w4) new b(0, this.j));
            return;
        }
        if (o.a()) {
            this.c.k(this.f3570b, "No ads were returned from the server for " + this.h.getLabel() + " ad unit " + this.g);
        }
        a7.a(this.g, this.h, this.i, this.a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.i, "settings", new JSONObject());
        long j2 = JsonUtils.getLong(jSONObject, "alfdcs", 0);
        if (l3.a(this.i, this.g, this.a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Ad Unit ID "), this.g, " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created"));
            if (a7.c(this.a) && ((Boolean) this.a.a(l4.W5)).booleanValue()) {
                j2 = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j2 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(j2);
            C3406SJowARcXwM sJowARcXwM = new C3406SJowARcXwM(15, this, maxErrorImpl);
            if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
                c0.a(millis, this.a, sJowARcXwM);
            } else {
                AppLovinSdkUtils.runOnUiThreadDelayed(sJowARcXwM, millis);
            }
        } else {
            b((MaxError) maxErrorImpl);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        a7.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", (Context) this.a.u0());
    }

    /* access modifiers changed from: private */
    public void b(q2 q2Var) {
        this.a.a0().c(q2Var);
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Waterfall loaded in ", "ms from ", elapsedRealtime);
            OooOO0o.append(q2Var.c());
            OooOO0o.append(" for ");
            OooOO0o.append(this.h.getLabel());
            OooOO0o.append(" ad unit ");
            OooOO0o.append(this.g);
            oVar.d(str, OooOO0o.toString());
        }
        q2Var.a((MaxAdWaterfallInfo) new MaxAdWaterfallInfoImpl(q2Var, elapsedRealtime, this.o, this.m));
        l2.f(this.k, q2Var);
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.o.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.o) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder("======FAILED AD LOADS======\n");
            int i2 = 0;
            while (i2 < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i2);
                i2++;
                sb.append(i2);
                sb.append(") ");
                sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb.append("\n..code: ");
                sb.append(maxNetworkResponseInfo2.getError().getCode());
                sb.append("\n..message: ");
                sb.append(maxNetworkResponseInfo2.getError().getMessage());
                sb.append("\n");
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Waterfall failed in ", "ms for ", elapsedRealtime);
            OooOO0o.append(this.h.getLabel());
            OooOO0o.append(" ad unit ");
            OooOO0o.append(this.g);
            OooOO0o.append(" with error: ");
            OooOO0o.append(maxError);
            oVar.d(str, OooOO0o.toString());
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl((q2) null, JsonUtils.getString(this.i, "waterfall_name", ""), JsonUtils.getString(this.i, "waterfall_test_name", ""), elapsedRealtime, this.o, JsonUtils.optList(JsonUtils.getJSONArray(this.i, "mwf_info_urls", (JSONArray) null), Collections.EMPTY_LIST), this.m));
        l2.a((MaxAdListener) this.k, this.g, maxError);
    }
}
