package com.pgl.ssdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public static long a = 28800;

    /* renamed from: b  reason: collision with root package name */
    public static int f6829b = 5;

    public static long a(long j, InputStream inputStream) throws IOException {
        if (j != -1) {
            return j;
        }
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return j2;
            }
            j2 += (long) read;
        }
    }

    public static long b() {
        Context b2 = z.b();
        if (b2 == null) {
            return 0;
        }
        long a2 = x0.a(b2, "pgl_frt", 0);
        if (a2 != 0) {
            return a2;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        x0.b(b2, "pgl_frt", currentTimeMillis);
        return currentTimeMillis;
    }

    public static synchronized void c() {
        synchronized (f.class) {
            try {
                if (d()) {
                    String c = v.c();
                    if (!TextUtils.isEmpty(c)) {
                        File file = new File(c);
                        if (file.exists()) {
                            JSONObject a2 = a(file, true);
                            a2.put("apk_info", v.b());
                            a2.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, b0.d(z.b()));
                            PglSSManager instance = PglSSManager.getInstance();
                            if (instance != null) {
                                PglSSCallBack pglCallBack = instance.getPglCallBack();
                                if (pglCallBack != null) {
                                    pglCallBack.reportSoftDecData("detailed_app_info", a2.toString());
                                }
                            } else {
                                u0.a(String.valueOf(a2));
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static boolean d() {
        int a2 = x0.a(z.b(), "pgl_is_hit", 0);
        u0.a("hitsTimes " + a2);
        if (a2 > 0) {
            return false;
        }
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - b();
        u0.a("runningTime ".concat(String.valueOf(currentTimeMillis)));
        if (currentTimeMillis < a) {
            return false;
        }
        x0.b(z.b(), "pgl_is_hit", 1);
        return e();
    }

    private static boolean e() {
        boolean z = f6829b == 100;
        return !z ? ((int) ((Math.random() * 100.0d) + 1.0d)) <= f6829b : z;
    }

    public static void a(JSONObject jSONObject, String str, List<String> list, boolean z) {
        if (jSONObject != null && list != null && !list.isEmpty()) {
            if (z) {
                try {
                    jSONObject.put(str + "_size", list.size());
                } catch (JSONException unused) {
                    return;
                }
            }
            jSONObject.put(str, n.a(list));
        }
    }

    private static JSONObject a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String next : list) {
            if (next.endsWith(".png")) {
                arrayList2.add(next.substring(0, next.lastIndexOf(".png")));
            } else if (next.endsWith(".xml")) {
                arrayList.add(next.substring(0, next.lastIndexOf(".xml")));
            } else {
                arrayList3.add(next);
            }
        }
        a(jSONObject, "xml", arrayList, true);
        a(jSONObject, "png", arrayList2, true);
        a(jSONObject, "other", arrayList3, true);
        return jSONObject;
    }

    public static JSONObject a() throws JSONException {
        String[] strArr;
        Context b2 = z.b();
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (b2 == null) {
            return jSONObject;
        }
        ApplicationInfo applicationInfo = b2.getApplicationInfo();
        String str = applicationInfo.nativeLibraryDir;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    for (File name : listFiles) {
                        arrayList.add(name.getName());
                    }
                }
                if ("arm64".equals(file.getName())) {
                    a(jSONObject2, "v8a", arrayList, false);
                } else {
                    a(jSONObject2, "v7a", arrayList, false);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("lib", jSONObject2);
                }
            }
        }
        if (!arrayList.isEmpty() || (strArr = applicationInfo.splitPublicSourceDirs) == null) {
            return jSONObject;
        }
        for (String str2 : strArr) {
            if (str2.endsWith("armeabi-v7a.apk") || str2.endsWith("arm64_v8a.apk")) {
                File file2 = new File(str2);
                return file2.exists() ? a(file2, false) : jSONObject;
            }
        }
        return jSONObject;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01a7, code lost:
        if (r8 != null) goto L_0x01aa;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0090 A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0096 A[Catch:{ all -> 0x007e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject a(java.io.File r19, boolean r20) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.util.zip.ZipFile r8 = new java.util.zip.ZipFile     // Catch:{ all -> 0x01a4 }
            r9 = r19
            r8.<init>(r9)     // Catch:{ all -> 0x01a4 }
            java.util.Enumeration r9 = r8.entries()     // Catch:{ all -> 0x0052 }
        L_0x0033:
            boolean r10 = r9.hasMoreElements()     // Catch:{ all -> 0x0052 }
            if (r10 == 0) goto L_0x013c
            java.lang.Object r10 = r9.nextElement()     // Catch:{ all -> 0x0052 }
            java.util.zip.ZipEntry r10 = (java.util.zip.ZipEntry) r10     // Catch:{ all -> 0x0052 }
            if (r10 == 0) goto L_0x0033
            java.lang.String r11 = r10.getName()     // Catch:{ all -> 0x0052 }
            boolean r12 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x0052 }
            if (r12 == 0) goto L_0x0055
            boolean r12 = r10.isDirectory()     // Catch:{ all -> 0x0052 }
            if (r12 != 0) goto L_0x0033
            goto L_0x0055
        L_0x0052:
            r5 = r0
            goto L_0x01a6
        L_0x0055:
            java.lang.String r12 = "/"
            java.lang.String[] r12 = r11.split(r12)     // Catch:{ all -> 0x0052 }
            long r13 = r10.getSize()     // Catch:{ all -> 0x0052 }
            java.lang.String r15 = "res/drawable/"
            boolean r15 = r11.startsWith(r15)     // Catch:{ all -> 0x0052 }
            r19 = r9
            r9 = 2
            if (r15 == 0) goto L_0x0082
            int r15 = r11.length()     // Catch:{ all -> 0x0052 }
            r16 = r0
            r0 = 13
            if (r15 <= r0) goto L_0x0084
            r0 = r12[r9]     // Catch:{ all -> 0x007e }
            r2.add(r0)     // Catch:{ all -> 0x007e }
        L_0x0079:
            r9 = r19
            r0 = r16
            goto L_0x0033
        L_0x007e:
            r5 = r16
            goto L_0x01a6
        L_0x0082:
            r16 = r0
        L_0x0084:
            java.lang.String r0 = "res/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            r15 = 1
            if (r0 == 0) goto L_0x0096
            int r0 = r12.length     // Catch:{ all -> 0x007e }
            if (r0 != r9) goto L_0x0096
            r0 = r12[r15]     // Catch:{ all -> 0x007e }
            r3.add(r0)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x0096:
            java.lang.String r0 = "assets/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            if (r0 == 0) goto L_0x00f7
            int r0 = r12.length     // Catch:{ all -> 0x007e }
            if (r0 < r9) goto L_0x00f7
            r0 = r12[r15]     // Catch:{ all -> 0x007e }
            r1.add(r0)     // Catch:{ all -> 0x007e }
            java.lang.String r0 = "assets/assets/resources/native/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            if (r0 == 0) goto L_0x0079
            int r0 = r12.length     // Catch:{ all -> 0x007e }
            r9 = 6
            if (r0 < r9) goto L_0x0079
            int r0 = r7.length()     // Catch:{ all -> 0x007e }
            r9 = 10
            if (r0 >= r9) goto L_0x0079
            r0 = 4
            r9 = r12[r0]     // Catch:{ all -> 0x007e }
            boolean r9 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x007e }
            if (r9 != 0) goto L_0x00d9
            r9 = r12[r0]     // Catch:{ all -> 0x007e }
            boolean r9 = r7.has(r9)     // Catch:{ all -> 0x007e }
            if (r9 != 0) goto L_0x00d9
            r0 = r12[r0]     // Catch:{ all -> 0x007e }
            java.io.InputStream r9 = r8.getInputStream(r10)     // Catch:{ all -> 0x007e }
            long r9 = a((long) r13, (java.io.InputStream) r9)     // Catch:{ all -> 0x007e }
            r7.put(r0, r9)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x00d9:
            r9 = r12[r0]     // Catch:{ all -> 0x007e }
            boolean r9 = r7.has(r9)     // Catch:{ all -> 0x007e }
            if (r9 == 0) goto L_0x0079
            r9 = r12[r0]     // Catch:{ all -> 0x007e }
            long r17 = r7.getLong(r9)     // Catch:{ all -> 0x007e }
            r0 = r12[r0]     // Catch:{ all -> 0x007e }
            java.io.InputStream r9 = r8.getInputStream(r10)     // Catch:{ all -> 0x007e }
            long r9 = a((long) r13, (java.io.InputStream) r9)     // Catch:{ all -> 0x007e }
            long r9 = r17 + r9
            r7.put(r0, r9)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x00f7:
            java.lang.String r0 = "lib/armeabi/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            if (r0 == 0) goto L_0x010e
            int r0 = r11.length()     // Catch:{ all -> 0x007e }
            r10 = 12
            if (r0 <= r10) goto L_0x010e
            r0 = r12[r9]     // Catch:{ all -> 0x007e }
            r4.add(r0)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x010e:
            java.lang.String r0 = "lib/armeabi-v7a/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            if (r0 == 0) goto L_0x0125
            int r0 = r11.length()     // Catch:{ all -> 0x007e }
            r10 = 16
            if (r0 <= r10) goto L_0x0125
            r0 = r12[r9]     // Catch:{ all -> 0x007e }
            r5.add(r0)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x0125:
            java.lang.String r0 = "lib/arm64-v8a/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x007e }
            if (r0 == 0) goto L_0x0079
            int r0 = r11.length()     // Catch:{ all -> 0x007e }
            r10 = 14
            if (r0 <= r10) goto L_0x0079
            r0 = r12[r9]     // Catch:{ all -> 0x007e }
            r6.add(r0)     // Catch:{ all -> 0x007e }
            goto L_0x0079
        L_0x013c:
            r16 = r0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x007e }
            r0.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r9 = "eabi"
            r10 = 0
            a(r0, r9, r4, r10)     // Catch:{ all -> 0x007e }
            java.lang.String r4 = "v7a"
            a(r0, r4, r5, r10)     // Catch:{ all -> 0x007e }
            java.lang.String r4 = "v8a"
            a(r0, r4, r6, r10)     // Catch:{ all -> 0x007e }
            int r4 = r0.length()     // Catch:{ all -> 0x007e }
            if (r4 <= 0) goto L_0x0161
            java.lang.String r4 = "lib"
            r5 = r16
            r5.put(r4, r0)     // Catch:{ all -> 0x01a6 }
            goto L_0x0163
        L_0x0161:
            r5 = r16
        L_0x0163:
            if (r20 == 0) goto L_0x0170
            int r0 = r0.length()     // Catch:{ all -> 0x01a6 }
            if (r0 > 0) goto L_0x0170
            org.json.JSONObject r0 = a()     // Catch:{ all -> 0x01a6 }
            goto L_0x0171
        L_0x0170:
            r0 = r5
        L_0x0171:
            int r4 = r7.length()     // Catch:{ all -> 0x01a7 }
            if (r4 <= 0) goto L_0x017c
            java.lang.String r4 = "cocos"
            r0.put(r4, r7)     // Catch:{ all -> 0x01a7 }
        L_0x017c:
            java.lang.String r4 = "assets"
            a(r0, r4, r1, r10)     // Catch:{ all -> 0x01a7 }
            org.json.JSONObject r1 = a(r2)     // Catch:{ all -> 0x01a7 }
            if (r1 == 0) goto L_0x0192
            int r2 = r1.length()     // Catch:{ all -> 0x01a7 }
            if (r2 <= 0) goto L_0x0192
            java.lang.String r2 = "drawable"
            r0.put(r2, r1)     // Catch:{ all -> 0x01a7 }
        L_0x0192:
            org.json.JSONObject r1 = a(r3)     // Catch:{ all -> 0x01a7 }
            if (r1 == 0) goto L_0x01aa
            int r2 = r1.length()     // Catch:{ all -> 0x01a7 }
            if (r2 <= 0) goto L_0x01aa
            java.lang.String r2 = "res"
            r0.put(r2, r1)     // Catch:{ all -> 0x01a7 }
            goto L_0x01aa
        L_0x01a4:
            r5 = r0
            r8 = 0
        L_0x01a6:
            r0 = r5
        L_0x01a7:
            if (r8 != 0) goto L_0x01aa
            goto L_0x01ad
        L_0x01aa:
            r8.close()     // Catch:{ IOException -> 0x01ad }
        L_0x01ad:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.f.a(java.io.File, boolean):org.json.JSONObject");
    }
}
