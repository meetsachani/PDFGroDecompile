package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.a2;
import com.applovin.impl.a3;
import com.applovin.impl.g1;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.impl.y4;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3400b;
    private final AtomicBoolean c = new AtomicBoolean();
    private final Set d = new HashSet();
    private final Object e = new Object();
    private final JSONArray f = new JSONArray();
    private final LinkedHashMap g = new LinkedHashMap();
    private final Object h = new Object();
    private final Map i = new HashMap();
    private final Map j = new HashMap();
    private final Object k = new Object();
    private List l;

    public f(k kVar) {
        this.a = kVar;
        this.f3400b = kVar.O();
    }

    public void a(Activity activity) {
        String str;
        if (this.c.compareAndSet(false, true)) {
            String str2 = (String) this.a.a(n4.E);
            if (StringUtils.isValidString(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (this.a.s0().c()) {
                        str = "test_mode_auto_init_adapters";
                    } else {
                        str = "auto_init_adapters";
                    }
                    List<a3> a2 = a(JsonUtils.getJSONArray(jSONObject, str, new JSONArray()), jSONObject);
                    this.l = a2;
                    for (a3 a3Var : a2) {
                        this.i.put(a3Var.b(), a3Var);
                    }
                    long parseLong = StringUtils.parseLong(this.a.n0().getExtraParameters().get("adapter_initialization_delay_ms"), -1);
                    y4 y4Var = new y4(a2, activity, this.a);
                    if (parseLong > 0) {
                        this.a.q0().a((w4) y4Var, r5.b.MEDIATION, parseLong);
                    } else {
                        this.a.q0().a((w4) y4Var);
                    }
                } catch (JSONException e2) {
                    if (o.a()) {
                        this.f3400b.a("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e2);
                    }
                    g1.a((Throwable) e2);
                }
            }
        }
    }

    public JSONArray b() {
        JSONArray shallowCopy;
        synchronized (this.h) {
            shallowCopy = JsonUtils.shallowCopy(this.f);
        }
        return shallowCopy;
    }

    public boolean c() {
        return this.c.get();
    }

    private void c(a3 a3Var) {
        String b2 = a3Var.b();
        synchronized (this.e) {
            try {
                if (!this.d.contains(b2)) {
                    this.d.add(b2);
                    this.a.P().d(y1.N, a2.a(a3Var));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public boolean b(a3 a3Var) {
        boolean containsKey;
        synchronized (this.h) {
            containsKey = this.g.containsKey(a3Var.b());
        }
        return containsKey;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005f, code lost:
        r0 = r11.a.T().a(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (r0 != null) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006b, code lost:
        r10.a((java.lang.Object) "Adapter implementation not found");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0070, code lost:
        return r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0075, code lost:
        if (com.applovin.impl.sdk.o.a() == false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0077, code lost:
        r2 = r11.f3400b;
        r2.d("MediationAdapterInitializationManager", "Initializing adapter " + r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008c, code lost:
        c(r1);
        r0.a((com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters) com.applovin.impl.mediation.MaxAdapterParametersImpl.a(r1), r13, (com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener) new com.facebook.gamingservices.Wja3o2vx62(r10, 27));
        r4 = r1.m();
        com.applovin.impl.w5.a(r4, r10, "The adapter (" + r12.c() + ") timed out initializing", "MediationAdapterInitializationManager", r11.a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00c0, code lost:
        return r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.applovin.impl.g4 a(com.applovin.impl.a3 r12, android.app.Activity r13) {
        /*
            r11 = this;
            java.lang.String r0 = "AdapterInitialization:"
            com.applovin.impl.a3 r1 = r11.a((com.applovin.impl.a3) r12)
            if (r1 != 0) goto L_0x0021
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "AdapterInitialization:"
            r13.<init>(r0)
            java.lang.String r12 = r12.c()
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r13 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.DOES_NOT_APPLY
            com.applovin.impl.g4 r12 = com.applovin.impl.g4.a((java.lang.String) r12, (java.lang.Object) r13)
            return r12
        L_0x0021:
            java.lang.String r2 = r12.b()
            java.lang.Object r3 = r11.k
            monitor-enter(r3)
            java.util.Map r4 = r11.j     // Catch:{ all -> 0x003f }
            java.lang.Object r4 = r4.get(r2)     // Catch:{ all -> 0x003f }
            com.applovin.impl.g4 r4 = (com.applovin.impl.g4) r4     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0044
            boolean r5 = r4.d()     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x0042
            boolean r5 = r1.q()     // Catch:{ all -> 0x003f }
            if (r5 != 0) goto L_0x0044
            goto L_0x0042
        L_0x003f:
            r12 = move-exception
            goto L_0x00c1
        L_0x0042:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            return r4
        L_0x0044:
            com.applovin.impl.g4 r10 = new com.applovin.impl.g4     // Catch:{ all -> 0x003f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x003f }
            r4.<init>(r0)     // Catch:{ all -> 0x003f }
            java.lang.String r0 = r12.c()     // Catch:{ all -> 0x003f }
            r4.append(r0)     // Catch:{ all -> 0x003f }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x003f }
            r10.<init>(r0)     // Catch:{ all -> 0x003f }
            java.util.Map r0 = r11.j     // Catch:{ all -> 0x003f }
            r0.put(r2, r10)     // Catch:{ all -> 0x003f }
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            com.applovin.impl.sdk.k r0 = r11.a
            com.applovin.impl.mediation.g r0 = r0.T()
            com.applovin.impl.mediation.h r0 = r0.a((com.applovin.impl.a3) r1)
            if (r0 != 0) goto L_0x0071
            java.lang.String r12 = "Adapter implementation not found"
            r10.a((java.lang.Object) r12)
            return r10
        L_0x0071:
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x008c
            com.applovin.impl.sdk.o r2 = r11.f3400b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Initializing adapter "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "MediationAdapterInitializationManager"
            r2.d(r4, r3)
        L_0x008c:
            r11.c(r1)
            com.applovin.impl.mediation.MaxAdapterParametersImpl r2 = com.applovin.impl.mediation.MaxAdapterParametersImpl.a((com.applovin.impl.a3) r1)
            com.facebook.gamingservices.Wja3o2vx62 r3 = new com.facebook.gamingservices.Wja3o2vx62
            r4 = 27
            r3.<init>(r10, r4)
            r0.a((com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters) r2, (android.app.Activity) r13, (com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener) r3)
            long r4 = r1.m()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "The adapter ("
            r13.<init>(r0)
            java.lang.String r12 = r12.c()
            r13.append(r12)
            java.lang.String r12 = ") timed out initializing"
            r13.append(r12)
            java.lang.String r7 = r13.toString()
            com.applovin.impl.sdk.k r9 = r11.a
            java.lang.String r8 = "MediationAdapterInitializationManager"
            r6 = r10
            com.applovin.impl.w5.a(r4, r6, r7, r8, r9)
            return r10
        L_0x00c1:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.f.a(com.applovin.impl.a3, android.app.Activity):com.applovin.impl.g4");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(g4 g4Var, MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            g1.a("Adapters should never report a null or INITIALIZING status.", new Object[0]);
            g4Var.a((Object) "Adapter reported INITIALIZING");
        } else if (initializationStatus == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE) {
            g4Var.a((Object) str);
        } else {
            g4Var.b(initializationStatus);
        }
    }

    private a3 a(a3 a3Var) {
        List<a3> list;
        if (((Boolean) this.a.a(g3.O7)).booleanValue()) {
            a3 a3Var2 = (a3) this.i.get(a3Var.b());
            return a3Var2 != null ? a3Var2 : a3Var;
        } else if (!this.a.s0().c() || (list = this.l) == null) {
            return a3Var;
        } else {
            for (a3 a3Var3 : list) {
                if (a3Var3.b().equals(a3Var.b())) {
                    return a3Var3;
                }
            }
            return null;
        }
    }

    public Integer a(String str) {
        Integer num;
        synchronized (this.h) {
            num = (Integer) this.g.get(str);
        }
        return num;
    }

    public Set a() {
        HashSet hashSet;
        synchronized (this.h) {
            hashSet = new HashSet(this.g.keySet());
        }
        return hashSet;
    }

    public void a(a3 a3Var, long j2, MaxAdapter.InitializationStatus initializationStatus, String str) {
        boolean z;
        if (initializationStatus != null && initializationStatus != MaxAdapter.InitializationStatus.INITIALIZING) {
            synchronized (this.h) {
                try {
                    z = !b(a3Var);
                    if (z) {
                        this.g.put(a3Var.b(), Integer.valueOf(initializationStatus.getCode()));
                        JSONObject jSONObject = new JSONObject();
                        JsonUtils.putString(jSONObject, "class", a3Var.b());
                        JsonUtils.putString(jSONObject, "init_status", String.valueOf(initializationStatus.getCode()));
                        JsonUtils.putLong(jSONObject, "init_time_ms", j2);
                        JsonUtils.putString(jSONObject, "error_message", JSONObject.quote(str));
                        this.f.put(jSONObject);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (z) {
                this.a.a(a3Var);
                this.a.X().processAdapterInitializationPostback(a3Var, j2, initializationStatus, str);
                this.a.u().a(initializationStatus, a3Var.b());
            }
        }
    }

    private List a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(new a3(Collections.EMPTY_MAP, JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null), jSONObject, this.a));
        }
        return arrayList;
    }

    public void a(MaxAdapter.InitializationStatus initializationStatus) {
        synchronized (this.h) {
            this.g.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(initializationStatus.getCode()));
        }
        this.a.u().a(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }
}
