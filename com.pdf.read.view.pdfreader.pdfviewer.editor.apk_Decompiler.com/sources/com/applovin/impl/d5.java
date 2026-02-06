package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.q4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d5 extends w4 {
    private static JSONObject l;
    private static final Object m = new Object();
    private static final Map n = C0810OooO0o.OooOOO0();
    private final String g;
    private final MaxAdFormat h;
    private final Map i;
    private final Context j;
    private final b k;

    public interface b {
        void a(JSONArray jSONArray);
    }

    public static class c implements q4.a, Runnable {
        private final b a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f3297b;
        private int c;
        private final AtomicBoolean d;
        private final Collection e;
        private final k f;
        private final o g;

        public void a(q4 q4Var) {
            boolean z;
            synchronized (this.f3297b) {
                this.e.add(q4Var);
                int i = this.c - 1;
                this.c = i;
                z = i < 1;
            }
            if (z && this.d.compareAndSet(false, true)) {
                if (!a7.h() || !((Boolean) this.f.a(l4.N)).booleanValue()) {
                    a();
                } else {
                    this.f.q0().a((w4) new f6(this.f, "handleSignalCollectionCompleted", new eyd3OXAZgV(this, 0)), r5.b.MEDIATION);
                }
            }
        }

        public void run() {
            if (this.d.compareAndSet(false, true)) {
                a();
            }
        }

        private c(int i, b bVar, k kVar) {
            this.c = i;
            this.a = bVar;
            this.f = kVar;
            this.g = kVar.O();
            this.f3297b = new Object();
            this.e = new ArrayList(i);
            this.d = new AtomicBoolean();
        }

        /* access modifiers changed from: private */
        public void a() {
            ArrayList arrayList;
            synchronized (this.f3297b) {
                arrayList = new ArrayList(this.e);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                q4 q4Var = (q4) it2.next();
                try {
                    JSONObject jSONObject = new JSONObject();
                    r4 f2 = q4Var.f();
                    jSONObject.put("name", f2.c());
                    jSONObject.put("class", f2.b());
                    jSONObject.put("adapter_version", q4Var.a());
                    jSONObject.put("sdk_version", q4Var.d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError c2 = q4Var.c();
                    if (c2 != null) {
                        jSONObject2.put("error_message", c2.getMessage());
                    } else {
                        jSONObject2.put("signal", q4Var.e());
                    }
                    jSONObject2.put("signal_collection_time_ms", q4Var.b());
                    jSONObject2.put("is_cached", q4Var.g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (o.a()) {
                        o oVar = this.g;
                        oVar.a("TaskCollectSignals", "Collected signal from " + f2);
                    }
                } catch (JSONException e2) {
                    if (o.a()) {
                        this.g.a("TaskCollectSignals", "Failed to create signal data", e2);
                    }
                    this.f.E().a("TaskCollectSignals", "createSignalsData", (Throwable) e2);
                }
            }
            a(jSONArray);
        }

        private void a(JSONArray jSONArray) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public d5(String str, MaxAdFormat maxAdFormat, Map map, Context context, k kVar, b bVar) {
        super("TaskCollectSignals", kVar);
        this.g = str;
        this.h = maxAdFormat;
        this.i = map;
        this.j = context;
        this.k = bVar;
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) {
        c cVar = new c(jSONArray.length(), this.k, this.a);
        this.a.q0().a((w4) new f6(this.a, "timeoutCollectSignal", cVar), r5.b.TIMEOUT, ((Long) this.a.a(g3.T6)).longValue());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(new r4(this.i, jSONArray.getJSONObject(i2), jSONObject, this.a), (q4.a) cVar);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) {
        Set set = (Set) n.get(this.g);
        if (set == null || set.isEmpty()) {
            a("No signal providers found for ad unit: " + this.g, (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", (String) null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        a(jSONArray2, jSONObject);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r4 = this;
            java.lang.Object r0 = m     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            monitor-enter(r0)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            org.json.JSONObject r1 = l     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = "signal_providers"
            r3 = 0
            org.json.JSONArray r1 = com.applovin.impl.sdk.utils.JsonUtils.getJSONArray(r1, r2, r3)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            if (r1 == 0) goto L_0x0030
            int r0 = r1.length()     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r0 <= 0) goto L_0x0030
            java.util.Map r0 = n     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            int r0 = r0.size()     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r0 <= 0) goto L_0x002a
            org.json.JSONObject r0 = l     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            r4.b((org.json.JSONArray) r1, (org.json.JSONObject) r0)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            goto L_0x002f
        L_0x0023:
            r0 = move-exception
            goto L_0x0078
        L_0x0025:
            r0 = move-exception
            goto L_0x008b
        L_0x0027:
            r0 = move-exception
            goto L_0x009e
        L_0x002a:
            org.json.JSONObject r0 = l     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            r4.a((org.json.JSONArray) r1, (org.json.JSONObject) r0)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
        L_0x002f:
            return
        L_0x0030:
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r0 == 0) goto L_0x003f
            com.applovin.impl.sdk.o r0 = r4.c     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            java.lang.String r1 = r4.f3570b     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            java.lang.String r2 = "Unable to find cached signal providers, fetching signal providers from SharedPreferences."
            r0.k(r1, r2)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
        L_0x003f:
            com.applovin.impl.sdk.k r0 = r4.a     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            com.applovin.impl.n4 r1 = com.applovin.impl.n4.D     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            java.lang.String r2 = "{}"
            java.lang.Object r0 = r0.a((com.applovin.impl.n4) r1, (java.lang.Object) r2)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            java.lang.String r0 = "signal_providers"
            org.json.JSONArray r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONArray(r1, r0, r3)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r0 == 0) goto L_0x006f
            int r2 = r0.length()     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r2 != 0) goto L_0x005f
            goto L_0x006f
        L_0x005f:
            java.util.Map r2 = n     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            int r2 = r2.size()     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            if (r2 <= 0) goto L_0x006b
            r4.b((org.json.JSONArray) r0, (org.json.JSONObject) r1)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            goto L_0x00b0
        L_0x006b:
            r4.a((org.json.JSONArray) r0, (org.json.JSONObject) r1)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            goto L_0x00b0
        L_0x006f:
            java.lang.String r0 = "No signal providers found"
            r4.a((java.lang.String) r0, (java.lang.Throwable) r3)     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
            return
        L_0x0075:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            throw r1     // Catch:{ JSONException -> 0x0027, InterruptedException -> 0x0025, all -> 0x0023 }
        L_0x0078:
            java.lang.String r1 = "Failed to collect signals"
            r4.a((java.lang.String) r1, (java.lang.Throwable) r0)
            com.applovin.impl.sdk.k r1 = r4.a
            com.applovin.impl.m1 r1 = r1.E()
            java.lang.String r2 = "TaskCollectSignals"
            java.lang.String r3 = "collectSignals"
            r1.a((java.lang.String) r2, (java.lang.String) r3, (java.lang.Throwable) r0)
            goto L_0x00b0
        L_0x008b:
            java.lang.String r1 = "Failed to wait for signals"
            r4.a((java.lang.String) r1, (java.lang.Throwable) r0)
            com.applovin.impl.sdk.k r1 = r4.a
            com.applovin.impl.m1 r1 = r1.E()
            java.lang.String r2 = "TaskCollectSignals"
            java.lang.String r3 = "waitForSignals"
            r1.a((java.lang.String) r2, (java.lang.String) r3, (java.lang.Throwable) r0)
            goto L_0x00b0
        L_0x009e:
            java.lang.String r1 = "Failed to parse signals JSON"
            r4.a((java.lang.String) r1, (java.lang.Throwable) r0)
            com.applovin.impl.sdk.k r1 = r4.a
            com.applovin.impl.m1 r1 = r1.E()
            java.lang.String r2 = "TaskCollectSignals"
            java.lang.String r3 = "parseSignalsJSON"
            r1.a((java.lang.String) r2, (java.lang.String) r3, (java.lang.Throwable) r0)
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.d5.run():void");
    }

    private void a(r4 r4Var, q4.a aVar) {
        if (r4Var.r()) {
            AppLovinSdkUtils.runOnUiThread(new SJowARcXwM(this, 15, r4Var, aVar));
            return;
        }
        this.a.X().collectSignal(this.g, this.h, r4Var, this.j, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(r4 r4Var, q4.a aVar) {
        this.a.X().collectSignal(this.g, this.h, r4Var, this.j, aVar);
    }

    private void a(String str, Throwable th) {
        if (o.a()) {
            o oVar = this.c;
            String str2 = this.f3570b;
            oVar.a(str2, "No signals collected: " + str, th);
        }
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(new JSONArray());
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (m) {
            l = jSONObject;
        }
    }

    public static void a(JSONObject jSONObject, k kVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    n.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, (List) null)));
                }
            }
        } catch (JSONException e) {
            o.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e);
            kVar.E().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", (Throwable) e);
        }
    }
}
