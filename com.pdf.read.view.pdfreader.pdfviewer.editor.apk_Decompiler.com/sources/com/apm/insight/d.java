package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.apm.insight.MonitorCrash;
import com.apm.insight.entity.b;
import com.apm.insight.k.j;
import com.apm.insight.l.m;
import com.ironsource.d9;
import com.ironsource.fl;
import com.ironsource.ne;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    protected static MonitorCrash a;
    private static volatile ConcurrentHashMap<String, d> c = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private MonitorCrash f3171b;

    private d(MonitorCrash monitorCrash) {
        this.f3171b = monitorCrash;
        b.a(this);
        com.apm.insight.j.b.c();
        j.e();
    }

    /* access modifiers changed from: private */
    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f3171b.mConfig.mPackageName == null) {
                Context g = e.g();
                PackageInfo packageInfo = g.getPackageManager().getPackageInfo(g.getPackageName(), 128);
                if (packageInfo != null) {
                    MonitorCrash.Config config = this.f3171b.mConfig;
                    if (config.mVersionInt == -1) {
                        config.mVersionInt = (long) packageInfo.versionCode;
                    }
                    if (config.mVersionStr == null) {
                        config.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f3171b.mConfig.mDeviceId) || "0".equals(this.f3171b.mConfig.mDeviceId)) {
            this.f3171b.mConfig.mDeviceId = e.c().a();
        }
        try {
            jSONObject.put(fl.f4760b, String.valueOf(this.f3171b.mConfig.mAid));
            jSONObject.put("update_version_code", this.f3171b.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f3171b.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f3171b.mConfig.mVersionStr);
            jSONObject.put("channel", this.f3171b.mConfig.mChannel);
            jSONObject.put("package", a.a(this.f3171b.mConfig.mPackageName));
            jSONObject.put("device_id", this.f3171b.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f3171b.mConfig.mUID);
            jSONObject.put("ssid", this.f3171b.mConfig.mSSID);
            jSONObject.put(ne.E, d9.d);
            jSONObject.put("so_list", a.a(this.f3171b.mConfig.mSoList));
            jSONObject.put("thread_list", a.a(this.f3171b.mConfig.mThreadList));
            jSONObject.put("single_upload", 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public final String b() {
        return this.f3171b.mConfig.mAid;
    }

    public final JSONObject c() {
        return d();
    }

    public final boolean a(Object obj) {
        return this.f3171b == obj;
    }

    public static Object a() {
        return a;
    }

    public static void a(Context context, final MonitorCrash monitorCrash) {
        a = monitorCrash;
        d dVar = new d(monitorCrash);
        final com.apm.insight.nativecrash.b a2 = e.a();
        Npth.init(context, new ICommonParams(dVar) {
            private /* synthetic */ d a;

            {
                this.a = r1;
            }

            public final Map<String, Object> getCommonParams() {
                JSONObject a2 = this.a.d();
                HashMap hashMap = new HashMap();
                if (a2 != null) {
                    Iterator<String> keys = a2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        hashMap.put(next, a2.opt(next));
                    }
                }
                return hashMap;
            }

            public final String getDeviceId() {
                return TextUtils.isEmpty(monitorCrash.mConfig.mDeviceId) ? a2.d() : monitorCrash.mConfig.mDeviceId;
            }

            public final List<String> getPatchInfo() {
                return null;
            }

            public final Map<String, Integer> getPluginInfo() {
                return null;
            }

            public final String getSessionId() {
                return null;
            }

            public final long getUserId() {
                return 0;
            }
        });
    }

    public static void a(MonitorCrash monitorCrash) {
        d dVar = new d(monitorCrash);
        if (monitorCrash.mConfig != null) {
            c.put(monitorCrash.mConfig.mAid, dVar);
        }
    }

    public static d a(String str) {
        return c.get(str);
    }

    public final JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th) {
        return a(stackTraceElementArr, th, (String) null);
    }

    public final JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th, String str) {
        String[] strArr = this.f3171b.mConfig.mPackageName;
        if (strArr == null) {
            return new JSONArray().put(new m.a(0, stackTraceElementArr.length).a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        JSONArray a2 = m.a(stackTraceElementArr, strArr);
        if (!(str == null || this.f3171b.mConfig.mThreadList == null || !a.a(a2))) {
            for (String equals : this.f3171b.mConfig.mThreadList) {
                if (TextUtils.equals(equals, str)) {
                    a2.put(new m.a(0, stackTraceElementArr.length).a());
                }
            }
        }
        return a2;
    }

    public final JSONArray a(String[] strArr) {
        if (this.f3171b.config().mPackageName == null) {
            return new JSONArray().put(new m.a(0, strArr.length).a());
        }
        return m.a(strArr, this.f3171b.mConfig.mPackageName);
    }

    public final boolean a(String str, String str2) {
        if (this.f3171b.config().mPackageName == null) {
            return true;
        }
        return b.a(str, a.a(this.f3171b.mConfig.mSoList), str2, a.a(this.f3171b.mConfig.mThreadList));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
        r4 = r1.getUserData(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject a(com.apm.insight.CrashType r4, org.json.JSONArray r5) {
        /*
            r3 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "header"
            org.json.JSONObject r2 = r3.d()     // Catch:{ all -> 0x003b }
            r0.put(r1, r2)     // Catch:{ all -> 0x003b }
            java.lang.String r1 = "line_num"
            r0.put(r1, r5)     // Catch:{ all -> 0x003b }
            if (r4 == 0) goto L_0x003b
            java.lang.String r5 = "custom"
            com.apm.insight.MonitorCrash r1 = r3.f3171b     // Catch:{ all -> 0x003b }
            com.apm.insight.AttachUserData r1 = r1.mCustomData     // Catch:{ all -> 0x003b }
            if (r1 == 0) goto L_0x0029
            java.util.Map r4 = r1.getUserData(r4)     // Catch:{ all -> 0x003b }
            if (r4 == 0) goto L_0x0029
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x003b }
            r1.<init>(r4)     // Catch:{ all -> 0x003b }
            goto L_0x002a
        L_0x0029:
            r1 = 0
        L_0x002a:
            r0.put(r5, r1)     // Catch:{ all -> 0x003b }
            java.lang.String r4 = "filters"
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x003b }
            com.apm.insight.MonitorCrash r1 = r3.f3171b     // Catch:{ all -> 0x003b }
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r1.mTagMap     // Catch:{ all -> 0x003b }
            r5.<init>(r1)     // Catch:{ all -> 0x003b }
            r0.put(r4, r5)     // Catch:{ all -> 0x003b }
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.d.a(com.apm.insight.CrashType, org.json.JSONArray):org.json.JSONObject");
    }
}
