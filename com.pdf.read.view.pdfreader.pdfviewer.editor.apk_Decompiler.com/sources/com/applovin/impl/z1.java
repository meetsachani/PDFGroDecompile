package com.applovin.impl;

import android.os.Build;
import android.text.TextUtils;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.Thread;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class z1 {
    private static final int f = ((int) TimeUnit.SECONDS.toMillis(30));
    private static volatile ExecutorService g;
    private static final Object h = new Object();
    protected final k a;

    /* renamed from: b  reason: collision with root package name */
    protected final o f3589b;
    private final y1.b c;
    private final Map d = C0810OooO0o.OooOOO0();
    private final Set e = Collections.synchronizedSet(new HashSet());

    public class a implements ThreadFactory {

        /* renamed from: com.applovin.impl.z1$a$a  reason: collision with other inner class name */
        public class C0025a implements Thread.UncaughtExceptionHandler {
            public C0025a() {
            }

            public void uncaughtException(Thread thread, Throwable th) {
                z1.this.a.O();
                if (o.a()) {
                    z1.this.a.O().a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        public a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) z1.this.a.a(l4.Q)).intValue());
            thread.setUncaughtExceptionHandler(new C0025a());
            return thread;
        }
    }

    public z1(k kVar, y1.b bVar) {
        this.a = kVar;
        this.f3589b = kVar.O();
        this.c = bVar;
        a();
    }

    private void a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = Executors.newFixedThreadPool(1, new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c4 A[Catch:{ all -> 0x00e7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c(com.applovin.impl.y1 r9, java.util.List r10) {
        /*
            r8 = this;
            java.lang.String r0 = "HealthEventsReporter"
            com.applovin.impl.y1$b r1 = r9.a()
            com.applovin.impl.y1$b r2 = com.applovin.impl.y1.b.AD
            if (r1 == r2) goto L_0x00f6
            com.applovin.impl.y1$b r1 = r9.a()
            com.applovin.impl.y1$b r2 = com.applovin.impl.y1.b.MEDIATED_AD
            if (r1 == r2) goto L_0x00f6
            com.applovin.impl.y1$b r1 = r9.a()
            com.applovin.impl.y1$b r2 = com.applovin.impl.y1.b.USER_SESSION
            if (r1 != r2) goto L_0x001c
            goto L_0x00f6
        L_0x001c:
            com.applovin.impl.sdk.k r1 = r8.a
            com.applovin.impl.l4 r2 = com.applovin.impl.l4.z
            java.lang.Object r1 = r1.a((com.applovin.impl.l4) r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            double r1 = (double) r1
            boolean r1 = com.applovin.impl.a7.a((double) r1)
            if (r1 != 0) goto L_0x0032
            return
        L_0x0032:
            java.util.Iterator r10 = r10.iterator()
        L_0x0036:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L_0x00f6
            java.lang.Object r1 = r10.next()
            java.util.Map r1 = (java.util.Map) r1
            r2 = 0
            java.net.URL r3 = r8.a((com.applovin.impl.y1) r9, (java.util.Map) r1)     // Catch:{ all -> 0x00ba }
            java.net.URLConnection r3 = r3.openConnection()     // Catch:{ all -> 0x00ba }
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch:{ all -> 0x00ba }
            int r2 = f     // Catch:{ all -> 0x00a4 }
            r3.setConnectTimeout(r2)     // Catch:{ all -> 0x00a4 }
            r3.setReadTimeout(r2)     // Catch:{ all -> 0x00a4 }
            r2 = 0
            r3.setDefaultUseCaches(r2)     // Catch:{ all -> 0x00a4 }
            r3.setAllowUserInteraction(r2)     // Catch:{ all -> 0x00a4 }
            r3.setUseCaches(r2)     // Catch:{ all -> 0x00a4 }
            r4 = 1
            r3.setInstanceFollowRedirects(r4)     // Catch:{ all -> 0x00a4 }
            r3.setDoOutput(r2)     // Catch:{ all -> 0x00a4 }
            java.lang.String r2 = "POST"
            r3.setRequestMethod(r2)     // Catch:{ all -> 0x00a4 }
            java.lang.String r2 = "AppLovin-Event-Type"
            java.lang.String r4 = r9.b()     // Catch:{ all -> 0x00a4 }
            r3.setRequestProperty(r2, r4)     // Catch:{ all -> 0x00a4 }
            int r2 = r3.getResponseCode()     // Catch:{ all -> 0x00a4 }
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00a4 }
            if (r4 == 0) goto L_0x00a6
            com.applovin.impl.sdk.o r4 = r8.f3589b     // Catch:{ all -> 0x00a4 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a4 }
            r5.<init>()     // Catch:{ all -> 0x00a4 }
            java.lang.String r6 = r9.b()     // Catch:{ all -> 0x00a4 }
            r5.append(r6)     // Catch:{ all -> 0x00a4 }
            java.lang.String r6 = " reported with code "
            r5.append(r6)     // Catch:{ all -> 0x00a4 }
            r5.append(r2)     // Catch:{ all -> 0x00a4 }
            java.lang.String r2 = " and extra parameters "
            r5.append(r2)     // Catch:{ all -> 0x00a4 }
            r5.append(r1)     // Catch:{ all -> 0x00a4 }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x00a4 }
            r4.a((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ all -> 0x00a4 }
            goto L_0x00a6
        L_0x00a4:
            r2 = move-exception
            goto L_0x00be
        L_0x00a6:
            java.util.Map r2 = r8.d     // Catch:{ all -> 0x00a4 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00a4 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x00a4 }
            r2.put(r9, r4)     // Catch:{ all -> 0x00a4 }
            com.applovin.impl.sdk.k r1 = r8.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r3, (com.applovin.impl.sdk.k) r1)
            goto L_0x0036
        L_0x00ba:
            r3 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
        L_0x00be:
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00e7 }
            if (r4 == 0) goto L_0x00e9
            com.applovin.impl.sdk.o r4 = r8.f3589b     // Catch:{ all -> 0x00e7 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e7 }
            r5.<init>()     // Catch:{ all -> 0x00e7 }
            java.lang.String r6 = "Failed to report "
            r5.append(r6)     // Catch:{ all -> 0x00e7 }
            java.lang.String r6 = r9.b()     // Catch:{ all -> 0x00e7 }
            r5.append(r6)     // Catch:{ all -> 0x00e7 }
            java.lang.String r6 = " with extra parameters "
            r5.append(r6)     // Catch:{ all -> 0x00e7 }
            r5.append(r1)     // Catch:{ all -> 0x00e7 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x00e7 }
            r4.d(r0, r1, r2)     // Catch:{ all -> 0x00e7 }
            goto L_0x00e9
        L_0x00e7:
            r9 = move-exception
            goto L_0x00f0
        L_0x00e9:
            com.applovin.impl.sdk.k r1 = r8.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r3, (com.applovin.impl.sdk.k) r1)
            goto L_0x0036
        L_0x00f0:
            com.applovin.impl.sdk.k r10 = r8.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r3, (com.applovin.impl.sdk.k) r10)
            throw r9
        L_0x00f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z1.c(com.applovin.impl.y1, java.util.List):void");
    }

    public void d(y1 y1Var, Map map) {
        a(y1Var, map, 0);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x009b A[Catch:{ all -> 0x00b1 }] */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r6, com.applovin.impl.y1 r7, org.json.JSONObject r8) {
        /*
            r5 = this;
            java.lang.String r0 = "HealthEventsReporter"
            java.lang.String r1 = "Failed to report "
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch:{ all -> 0x0094 }
            r3.<init>(r6)     // Catch:{ all -> 0x0094 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0094 }
            java.lang.String r8 = "UTF-8"
            byte[] r6 = r6.getBytes(r8)     // Catch:{ all -> 0x0094 }
            java.net.URLConnection r8 = r3.openConnection()     // Catch:{ all -> 0x0094 }
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch:{ all -> 0x0094 }
            int r2 = f     // Catch:{ all -> 0x007e }
            r8.setConnectTimeout(r2)     // Catch:{ all -> 0x007e }
            r8.setReadTimeout(r2)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = "Content-Type"
            java.lang.String r3 = "application/json; charset=utf-8"
            r8.setRequestProperty(r2, r3)     // Catch:{ all -> 0x007e }
            r2 = 0
            r8.setDefaultUseCaches(r2)     // Catch:{ all -> 0x007e }
            r8.setAllowUserInteraction(r2)     // Catch:{ all -> 0x007e }
            r8.setUseCaches(r2)     // Catch:{ all -> 0x007e }
            r2 = 1
            r8.setInstanceFollowRedirects(r2)     // Catch:{ all -> 0x007e }
            r8.setDoOutput(r2)     // Catch:{ all -> 0x007e }
            int r2 = r6.length     // Catch:{ all -> 0x007e }
            r8.setFixedLengthStreamingMode(r2)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = "POST"
            r8.setRequestMethod(r2)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = "AppLovin-Event-Type"
            java.lang.String r3 = r7.b()     // Catch:{ all -> 0x007e }
            r8.setRequestProperty(r2, r3)     // Catch:{ all -> 0x007e }
            java.io.OutputStream r2 = r8.getOutputStream()     // Catch:{ all -> 0x007e }
            r2.write(r6)     // Catch:{ all -> 0x007e }
            r2.close()     // Catch:{ all -> 0x007e }
            int r6 = r8.getResponseCode()     // Catch:{ all -> 0x007e }
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x007e }
            if (r2 == 0) goto L_0x0081
            com.applovin.impl.sdk.o r2 = r5.f3589b     // Catch:{ all -> 0x007e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r3.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r4 = r7.b()     // Catch:{ all -> 0x007e }
            r3.append(r4)     // Catch:{ all -> 0x007e }
            java.lang.String r4 = " reported with code "
            r3.append(r4)     // Catch:{ all -> 0x007e }
            r3.append(r6)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = r3.toString()     // Catch:{ all -> 0x007e }
            r2.a((java.lang.String) r0, (java.lang.String) r6)     // Catch:{ all -> 0x007e }
            goto L_0x0081
        L_0x007e:
            r6 = move-exception
            r2 = r8
            goto L_0x0095
        L_0x0081:
            java.util.Map r6 = r5.d     // Catch:{ all -> 0x007e }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x007e }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x007e }
            r6.put(r7, r2)     // Catch:{ all -> 0x007e }
            com.applovin.impl.sdk.k r6 = r5.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r8, (com.applovin.impl.sdk.k) r6)
            goto L_0x00b8
        L_0x0094:
            r6 = move-exception
        L_0x0095:
            boolean r8 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00b1 }
            if (r8 == 0) goto L_0x00b3
            com.applovin.impl.sdk.o r8 = r5.f3589b     // Catch:{ all -> 0x00b1 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b1 }
            r3.<init>(r1)     // Catch:{ all -> 0x00b1 }
            java.lang.String r7 = r7.b()     // Catch:{ all -> 0x00b1 }
            r3.append(r7)     // Catch:{ all -> 0x00b1 }
            java.lang.String r7 = r3.toString()     // Catch:{ all -> 0x00b1 }
            r8.d(r0, r7, r6)     // Catch:{ all -> 0x00b1 }
            goto L_0x00b3
        L_0x00b1:
            r6 = move-exception
            goto L_0x00b9
        L_0x00b3:
            com.applovin.impl.sdk.k r6 = r5.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r2, (com.applovin.impl.sdk.k) r6)
        L_0x00b8:
            return
        L_0x00b9:
            com.applovin.impl.sdk.k r7 = r5.a
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r2, (com.applovin.impl.sdk.k) r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z1.a(java.lang.String, com.applovin.impl.y1, org.json.JSONObject):void");
    }

    private void d(y1 y1Var, List list) {
        String str = (String) this.a.a(l4.A);
        if (!TextUtils.isEmpty(str)) {
            double a2 = y1Var.a(this.a);
            if (a7.a(a2)) {
                if (((Boolean) this.a.a(l4.G)).booleanValue()) {
                    a(str, y1Var, a(y1Var, a2, list));
                    return;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    g.execute(new C3377HISPj7KHQ7(4, str, (Object) this, (Object) y1Var, (Object) a(y1Var, a2, Collections.singletonList((Map) it2.next()))));
                }
            }
        }
    }

    public void a(y1 y1Var, String str) {
        a(y1Var, str, (Map) new HashMap());
    }

    public void a(y1 y1Var, String str, Map map) {
        map.put("source", str);
        d(y1Var, map);
    }

    public void a(y1 y1Var, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.e.add(str2)) {
            map.put("source", str);
            a(y1Var, str, map);
        }
    }

    public void a(y1 y1Var, Map map, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        a(y1Var, (List) arrayList, j);
    }

    public void a(y1 y1Var, List list, long j) {
        if (!a(y1Var, j)) {
            try {
                if (a7.h()) {
                    g.execute(new SJowARcXwM(this, 24, y1Var, list));
                } else {
                    b(y1Var, list);
                }
            } catch (Throwable th) {
                if (o.a()) {
                    o oVar = this.f3589b;
                    oVar.d("HealthEventsReporter", "Failed to report " + y1Var.b() + " with extra parameters collection " + list, th);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void b(y1 y1Var, List list) {
        if (!AppLovinSdkUtils.isEmulator()) {
            if (o.a()) {
                o oVar = this.f3589b;
                oVar.a("HealthEventsReporter", "Reporting " + y1Var.b() + " with extra parameters collection " + list);
            }
            if (this.c != y1Var.a()) {
                g1.a("Health event " + y1Var.b() + " category: " + y1Var.a() + " does not match the reporter category: " + this.c, new Object[0]);
            }
            c(y1Var, list);
            d(y1Var, list);
        }
    }

    private Map c(y1 y1Var, Map map) {
        HashMap hashMap = new HashMap(map);
        if (y1Var == y1.u0) {
            hashMap.remove("details");
        }
        return hashMap;
    }

    private Map b(y1 y1Var, Map map) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", y1Var.b());
        if (y1Var == y1.q0 || y1Var == y1.F0 || y1Var == y1.D0) {
            if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(a8.d()), hashMap);
                CollectionUtils.putStringIfValid("wvv", a8.c(), hashMap);
                CollectionUtils.putStringIfValid("wvpn", a8.b(), hashMap);
            }
            CollectionUtils.putStringIfValid("oglv", this.a.B().I(), hashMap);
        }
        Map L = this.a.B().L();
        hashMap.put(ne.G, String.valueOf(L.get(ne.G)));
        hashMap.put("country_code", String.valueOf(L.get("country_code")));
        hashMap.put("cc", this.a.w().getCountryCode());
        hashMap.put("applovin_random_token", this.a.h0());
        hashMap.put("compass_random_token", this.a.v());
        hashMap.put("model", Build.MODEL);
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("revision", Build.DEVICE);
        hashMap.put(ne.E, Build.VERSION.RELEASE);
        hashMap.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", i.b(), hashMap);
        hashMap.put(ne.u, (String) this.a.a(l4.t));
        b(hashMap);
        a(hashMap);
        if (map != null) {
            hashMap.putAll(c(y1Var, map));
        }
        return hashMap;
    }

    private URL a(y1 y1Var, Map map) {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error?");
        Iterator it2 = b(y1Var, map).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String encode = URLEncoder.encode((String) entry.getKey(), C.UTF8_NAME);
            String encode2 = URLEncoder.encode((String) entry.getValue(), C.UTF8_NAME);
            sb.append(encode);
            sb.append(d9.i.f4696b);
            sb.append(encode2);
            if (it2.hasNext()) {
                sb.append(d9.i.c);
            }
        }
        return new URL(sb.toString());
    }

    private JSONObject a(y1 y1Var, double d2, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (y1Var == y1.q0 || y1Var == y1.F0 || y1Var == y1.D0) {
            if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(a8.d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", a8.c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", a8.b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.a.B().I());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map L = this.a.B().L();
        JsonUtils.putObject(jSONObject2, ne.G, L.get(ne.G));
        JsonUtils.putObject(jSONObject2, ne.E, L.get(ne.E));
        JsonUtils.putObject(jSONObject2, "brand", L.get("brand"));
        JsonUtils.putObject(jSONObject2, "model", L.get("model"));
        JsonUtils.putObject(jSONObject2, "revision", L.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", L.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.a.w().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.a.h0());
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(i.b()));
        Map D = this.a.B().D();
        JsonUtils.putObject(jSONObject2, "sdk_version", D.get("sdk_version"));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.a.a(l4.B3));
        JsonUtils.putObject(jSONObject2, "app_version", D.get("app_version"));
        JsonUtils.putObject(jSONObject2, "package_name", D.get("package_name"));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) D.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, ne.u, this.a.a(l4.t));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.a.V());
        SessionTracker m0 = this.a.m0();
        JsonUtils.putObject(jSONObject2, "app_state", m0.getCurrentApplicationState().b());
        JsonUtils.putObject(jSONObject2, "app_state_duration_ms", Long.valueOf(m0.getCurrentApplicationStateDurationMillis()));
        JsonUtils.putObject(jSONObject2, SDKAnalyticsEvents.PARAMETER_SESSION_ID, m0.getSessionId());
        JsonUtils.putObject(jSONObject2, "session_duration_ms", Long.valueOf(System.currentTimeMillis() - k.n()));
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Map map = (Map) it2.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", (double) System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", y1Var.b());
            JsonUtils.putDouble(jSONObject3, "weight", d2);
            JsonUtils.putString(jSONObject3, "level", "DEBUG");
            a(map);
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(java.util.Map r6) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 0
            android.content.Context r2 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x0018 }
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch:{ all -> 0x0018 }
            android.content.Context r3 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ all -> 0x0018 }
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r1)     // Catch:{ all -> 0x0019 }
            goto L_0x001a
        L_0x0018:
            r3 = r0
        L_0x0019:
            r2 = 0
        L_0x001a:
            java.lang.String r4 = "package_name"
            r6.put(r4, r3)
            if (r2 == 0) goto L_0x0023
            java.lang.String r0 = r2.versionName
        L_0x0023:
            java.lang.String r3 = "app_version"
            r6.put(r3, r0)
            if (r2 == 0) goto L_0x002c
            int r1 = r2.versionCode
        L_0x002c:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "app_version_code"
            r6.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z1.b(java.util.Map):void");
    }

    private void a(Map map) {
        if (map != null) {
            Object a2 = this.a.I().a();
            if (a2 instanceof b) {
                map.put("fs_ad_network", "AppLovin");
                map.put("fs_ad_creative_id", Long.toString(((b) a2).getAdIdNumber()));
            } else if (a2 instanceof q2) {
                q2 q2Var = (q2) a2;
                map.put("fs_ad_network", q2Var.getNetworkName());
                map.put("fs_ad_creative_id", q2Var.getCreativeId());
            } else {
                map.put("fs_ad_network", "None");
                map.put("fs_ad_creative_id", "None");
            }
        }
    }

    private boolean a(y1 y1Var, long j) {
        Long l = (Long) this.d.get(y1Var);
        return System.currentTimeMillis() - (l != null ? l.longValue() : -1) < j;
    }
}
