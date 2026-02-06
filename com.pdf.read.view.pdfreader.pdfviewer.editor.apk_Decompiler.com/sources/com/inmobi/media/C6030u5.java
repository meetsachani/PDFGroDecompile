package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.u5  reason: case insensitive filesystem */
public abstract class C6030u5 {
    public static final Object a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f4574b = new Object();
    public static boolean c;
    public static boolean d;
    public static JSONObject e;
    public static JSONObject f;

    public static final void a(JSONObject jSONObject) {
        synchronized (f4574b) {
            try {
                Objects.toString(f);
                Objects.toString(jSONObject);
                f = jSONObject;
                d = true;
                Context d2 = Kb.d();
                if (d2 != null) {
                    ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                    C5796e6 a2 = C5781d6.a(d2, "unified_id_info_store");
                    JSONObject jSONObject2 = f;
                    if (jSONObject2 == null) {
                        a2.a("publisher_provided_unified_id");
                    } else {
                        C5796e6.a(a2, "publisher_provided_unified_id", String.valueOf(jSONObject2), false, 4, (Object) null);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:15|16|17|18|19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0036, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0031 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final org.json.JSONObject b() {
        /*
            java.lang.Object r0 = a
            monitor-enter(r0)
            boolean r1 = c     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x000d
            org.json.JSONObject r1 = e     // Catch:{ all -> 0x000b }
            monitor-exit(r0)
            return r1
        L_0x000b:
            r1 = move-exception
            goto L_0x0037
        L_0x000d:
            r1 = 1
            c = r1     // Catch:{ all -> 0x000b }
            android.content.Context r1 = com.inmobi.media.Kb.d()     // Catch:{ all -> 0x000b }
            r2 = 0
            if (r1 == 0) goto L_0x0035
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.C5796e6.f4488b     // Catch:{ all -> 0x000b }
            java.lang.String r3 = "unified_id_info_store"
            com.inmobi.media.e6 r1 = com.inmobi.media.C5781d6.a(r1, r3)     // Catch:{ all -> 0x000b }
            java.lang.String r3 = "ufids"
            android.content.SharedPreferences r1 = r1.a     // Catch:{ all -> 0x000b }
            java.lang.String r1 = r1.getString(r3, r2)     // Catch:{ all -> 0x000b }
            if (r1 != 0) goto L_0x002a
            goto L_0x0035
        L_0x002a:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0031 }
            r2.<init>(r1)     // Catch:{ JSONException -> 0x0031 }
            e = r2     // Catch:{ JSONException -> 0x0031 }
        L_0x0031:
            org.json.JSONObject r1 = e     // Catch:{ all -> 0x000b }
            monitor-exit(r0)
            return r1
        L_0x0035:
            monitor-exit(r0)
            return r2
        L_0x0037:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6030u5.b():org.json.JSONObject");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:9|10|11|(1:13)|14|15|16|17|18|19) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0033 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final org.json.JSONObject a() {
        /*
            java.lang.Object r0 = f4574b
            monitor-enter(r0)
            boolean r1 = d     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0012
            org.json.JSONObject r1 = f     // Catch:{ all -> 0x0010 }
            java.util.Objects.toString(r1)     // Catch:{ all -> 0x0010 }
            org.json.JSONObject r1 = f     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)
            return r1
        L_0x0010:
            r1 = move-exception
            goto L_0x003c
        L_0x0012:
            r1 = 1
            d = r1     // Catch:{ all -> 0x0010 }
            android.content.Context r1 = com.inmobi.media.Kb.d()     // Catch:{ all -> 0x0010 }
            r2 = 0
            if (r1 == 0) goto L_0x002c
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.C5796e6.f4488b     // Catch:{ all -> 0x0010 }
            java.lang.String r3 = "unified_id_info_store"
            com.inmobi.media.e6 r1 = com.inmobi.media.C5781d6.a(r1, r3)     // Catch:{ all -> 0x0010 }
            java.lang.String r3 = "publisher_provided_unified_id"
            android.content.SharedPreferences r1 = r1.a     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = r1.getString(r3, r2)     // Catch:{ all -> 0x0010 }
        L_0x002c:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ NullPointerException | JSONException -> 0x0033 }
            r1.<init>(r2)     // Catch:{ NullPointerException | JSONException -> 0x0033 }
            f = r1     // Catch:{ NullPointerException | JSONException -> 0x0033 }
        L_0x0033:
            org.json.JSONObject r1 = f     // Catch:{ all -> 0x0010 }
            java.util.Objects.toString(r1)     // Catch:{ all -> 0x0010 }
            org.json.JSONObject r1 = f     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)
            return r1
        L_0x003c:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6030u5.a():org.json.JSONObject");
    }

    public static final void b(JSONObject jSONObject) {
        synchronized (a) {
            try {
                e = jSONObject;
                c = true;
                Context d2 = Kb.d();
                if (d2 != null) {
                    ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                    C5796e6 a2 = C5781d6.a(d2, "unified_id_info_store");
                    JSONObject jSONObject2 = e;
                    if (jSONObject2 == null) {
                        a2.a("ufids");
                    } else {
                        C5796e6.a(a2, "ufids", String.valueOf(jSONObject2), false, 4, (Object) null);
                    }
                    SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(d2).edit();
                    JSONObject jSONObject3 = e;
                    if (jSONObject3 == null) {
                        edit.remove("InMobi_unifiedId");
                    } else {
                        edit.putString("InMobi_unifiedId", String.valueOf(jSONObject3));
                    }
                    edit.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
