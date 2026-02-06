package com.applovin.impl.sdk;

import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class NativeCrashReporter implements g.d {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3485b;
    private static boolean c;
    private static final NativeCrashReporter d = new NativeCrashReporter();
    private final HashMap a = new HashMap();

    private NativeCrashReporter() {
    }

    public static void a(k kVar) {
        if (kVar != null) {
            if (((Boolean) kVar.a(l4.g4)).booleanValue() || a7.i(k.o())) {
                if (a()) {
                    List c2 = kVar.c(l4.h4);
                    int[] iArr = new int[c2.size()];
                    for (int i = 0; i < c2.size(); i++) {
                        try {
                            iArr[i] = Integer.parseInt((String) c2.get(i));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    File file = new File(k.o().getCacheDir(), "al-reports");
                    if (file.exists()) {
                        a(file, kVar);
                    } else if (!file.mkdir()) {
                        kVar.O();
                        if (o.a()) {
                            kVar.O().b("NativeCrashReporter", "Failed to create reports directory");
                            return;
                        }
                        return;
                    }
                    try {
                        NativeCrashReporter nativeCrashReporter = d;
                        nativeCrashReporter.enable(file.getAbsolutePath(), iArr, ((Boolean) kVar.a(l4.i4)).booleanValue());
                        if (((Boolean) kVar.a(l4.j4)).booleanValue()) {
                            HashSet hashSet = new HashSet();
                            hashSet.add(g.c.LOADING);
                            hashSet.add(g.c.LOAD);
                            hashSet.add(g.c.SHOW);
                            hashSet.add(g.c.CLICK);
                            hashSet.add(g.c.SHOW_ERROR);
                            hashSet.add(g.c.DESTROY);
                            kVar.l().a((g.d) nativeCrashReporter, (Set) hashSet);
                        }
                    } catch (Throwable th) {
                        kVar.O();
                        if (o.a()) {
                            kVar.O().a("NativeCrashReporter", "Failed to enable native crash reporter", th);
                        }
                        kVar.E().a("NativeCrashReporter", "enableInstance", th);
                    }
                }
            } else if (c) {
                try {
                    g l = kVar.l();
                    NativeCrashReporter nativeCrashReporter2 = d;
                    l.a((g.d) nativeCrashReporter2);
                    nativeCrashReporter2.disable();
                } catch (Throwable th2) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().a("NativeCrashReporter", "Failed to disable native crash reporter", th2);
                    }
                    kVar.E().a("NativeCrashReporter", "disableInstance", th2);
                }
            }
        }
    }

    private native void disable();

    private native void enable(String str, int[] iArr, boolean z);

    private native void updateAdInfo(String str);

    private static boolean a() {
        if (!f3485b) {
            f3485b = true;
            try {
                System.loadLibrary("applovin-native-crash-reporter");
                c = true;
            } catch (Throwable th) {
                o.b("NativeCrashReporter", "Failed to load native crash reporter library", th);
            }
        }
        return c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c5 A[Catch:{ all -> 0x00e9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(java.io.File r16, com.applovin.impl.sdk.k r17) {
        /*
            java.lang.String r1 = "Failed to delete native crash report: "
            java.io.File[] r2 = r16.listFiles()
            if (r2 != 0) goto L_0x0009
            return
        L_0x0009:
            int r3 = r2.length
            r4 = 0
            r5 = r4
        L_0x000c:
            if (r5 >= r3) goto L_0x010e
            r6 = r2[r5]
            com.applovin.impl.sdk.m r0 = r17.H()
            java.lang.String r0 = r0.f(r6)
            boolean r7 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r0)
            java.lang.String r8 = "NativeCrashReporter"
            if (r7 == 0) goto L_0x009d
            java.lang.String r7 = "@@@@@"
            java.lang.String[] r0 = r0.split(r7)
            int r7 = r0.length
            r9 = 3
            if (r7 != r9) goto L_0x009d
            r7 = r0[r4]     // Catch:{ all -> 0x004e }
            r9 = 1
            r9 = r0[r9]     // Catch:{ all -> 0x004e }
            org.json.JSONArray r10 = new org.json.JSONArray     // Catch:{ all -> 0x004e }
            r11 = 2
            r0 = r0[r11]     // Catch:{ all -> 0x004e }
            r10.<init>(r0)     // Catch:{ all -> 0x004e }
            int r0 = r10.length()     // Catch:{ all -> 0x004e }
            java.lang.String r11 = "error_message"
            if (r0 != 0) goto L_0x0050
            java.util.HashMap r0 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r11, r7)     // Catch:{ all -> 0x004e }
            com.applovin.impl.m1 r7 = r17.E()     // Catch:{ all -> 0x004e }
            com.applovin.impl.y1 r10 = com.applovin.impl.y1.z0     // Catch:{ all -> 0x004e }
            r7.a((com.applovin.impl.y1) r10, (java.lang.String) r9, (java.util.Map) r0)     // Catch:{ all -> 0x004e }
            goto L_0x00bf
        L_0x004e:
            r0 = move-exception
            goto L_0x008a
        L_0x0050:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x004e }
            int r12 = r10.length()     // Catch:{ all -> 0x004e }
            r0.<init>(r12)     // Catch:{ all -> 0x004e }
            r12 = r4
        L_0x005a:
            int r13 = r10.length()     // Catch:{ all -> 0x004e }
            if (r12 >= r13) goto L_0x007e
            r13 = 0
            org.json.JSONObject r13 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONArray) r10, (int) r12, (org.json.JSONObject) r13)     // Catch:{ all -> 0x004e }
            if (r13 != 0) goto L_0x0068
            goto L_0x007b
        L_0x0068:
            java.util.HashMap r14 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r11, r7)     // Catch:{ all -> 0x004e }
            java.lang.String r15 = "source"
            r14.put(r15, r9)     // Catch:{ all -> 0x004e }
            java.util.Map r13 = com.applovin.impl.sdk.utils.JsonUtils.toStringMap(r13)     // Catch:{ all -> 0x004e }
            r14.putAll(r13)     // Catch:{ all -> 0x004e }
            r0.add(r14)     // Catch:{ all -> 0x004e }
        L_0x007b:
            int r12 = r12 + 1
            goto L_0x005a
        L_0x007e:
            com.applovin.impl.m1 r7 = r17.E()     // Catch:{ all -> 0x004e }
            com.applovin.impl.y1 r9 = com.applovin.impl.y1.z0     // Catch:{ all -> 0x004e }
            r10 = 0
            r7.a((com.applovin.impl.y1) r9, (java.util.List) r0, (long) r10)     // Catch:{ all -> 0x004e }
            goto L_0x00bf
        L_0x008a:
            r17.O()
            boolean r7 = com.applovin.impl.sdk.o.a()
            if (r7 == 0) goto L_0x00bf
            com.applovin.impl.sdk.o r7 = r17.O()
            java.lang.String r9 = "Failed to symbolicate native crash report"
            r7.a(r8, r9, r0)
            goto L_0x00bf
        L_0x009d:
            r17.O()
            boolean r0 = com.applovin.impl.sdk.o.a()
            if (r0 == 0) goto L_0x00bf
            com.applovin.impl.sdk.o r0 = r17.O()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to read native crash error report: "
            r7.<init>(r9)
            java.lang.String r9 = r6.getAbsolutePath()
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r0.b(r8, r7)
        L_0x00bf:
            boolean r0 = r6.delete()     // Catch:{ all -> 0x00e9 }
            if (r0 != 0) goto L_0x010a
            r17.O()     // Catch:{ all -> 0x00e9 }
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00e9 }
            if (r0 == 0) goto L_0x010a
            com.applovin.impl.sdk.o r0 = r17.O()     // Catch:{ all -> 0x00e9 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e9 }
            r7.<init>()     // Catch:{ all -> 0x00e9 }
            r7.append(r1)     // Catch:{ all -> 0x00e9 }
            java.lang.String r9 = r6.getAbsolutePath()     // Catch:{ all -> 0x00e9 }
            r7.append(r9)     // Catch:{ all -> 0x00e9 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x00e9 }
            r0.b(r8, r7)     // Catch:{ all -> 0x00e9 }
            goto L_0x010a
        L_0x00e9:
            r0 = move-exception
            r17.O()
            boolean r7 = com.applovin.impl.sdk.o.a()
            if (r7 == 0) goto L_0x010a
            com.applovin.impl.sdk.o r7 = r17.O()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r1)
            java.lang.String r6 = r6.getAbsolutePath()
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r7.a(r8, r6, r0)
        L_0x010a:
            int r5 = r5 + 1
            goto L_0x000c
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.NativeCrashReporter.a(java.io.File, com.applovin.impl.sdk.k):void");
    }

    public void a(g.b bVar) {
        String h = bVar.h();
        if (bVar.i() == g.c.DESTROY) {
            this.a.remove(h);
        } else if (this.a.containsKey(h)) {
            JsonUtils.putString((JSONObject) this.a.get(h), "operation", bVar.i().toString());
        } else {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "ad_unit_id", bVar.a());
            JsonUtils.putString(jSONObject, FirebaseAnalytics.Param.AD_FORMAT, bVar.g());
            JsonUtils.putString(jSONObject, "network_name", bVar.c());
            JsonUtils.putString(jSONObject, "adapter_class", bVar.b());
            JsonUtils.putString(jSONObject, "adapter_version", bVar.d());
            JsonUtils.putString(jSONObject, "bcode", bVar.e());
            JsonUtils.putString(jSONObject, CampaignEx.JSON_KEY_CREATIVE_ID, bVar.f());
            JsonUtils.putString(jSONObject, "operation", bVar.i().toString());
            this.a.put(h, jSONObject);
        }
        try {
            updateAdInfo(new JSONArray(this.a.values()).toString());
        } catch (Throwable unused) {
        }
    }
}
