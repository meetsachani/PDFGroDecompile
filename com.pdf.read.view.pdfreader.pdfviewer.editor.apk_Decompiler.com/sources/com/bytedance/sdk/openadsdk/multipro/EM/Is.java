package com.bytedance.sdk.openadsdk.multipro.EM;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.rJU;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import java.util.HashSet;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is {
    public static HashSet<String> Is = new HashSet<String>() {
        {
            add("app_id");
            add("tt_gdpr");
            add("keywords");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    private static String EM() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), EM.vDE, "/t_sp/");
    }

    private static Context Eq() {
        return uQ.Is();
    }

    public static boolean Is() {
        return uQ.Is() != null;
    }

    private static rJU vDE() {
        try {
            if (Is()) {
                return com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void Is(java.lang.String r4, java.lang.String r5, java.lang.Boolean r6) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.multipro.EM.Is> r0 = com.bytedance.sdk.openadsdk.multipro.EM.Is.class
            monitor-enter(r0)
            boolean r1 = Is()     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x000b
            monitor-exit(r0)
            return
        L_0x000b:
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x001a
            android.content.Context r1 = Eq()     // Catch:{ all -> 0x0053 }
            com.bytedance.sdk.openadsdk.multipro.EM.vDE.Is((android.content.Context) r1, (java.lang.String) r4, (java.lang.String) r5, r6)     // Catch:{ all -> 0x0053 }
            monitor-exit(r0)
            return
        L_0x001a:
            com.bytedance.sdk.component.rJU.Is.rJU r1 = vDE()     // Catch:{ all -> 0x0053 }
            if (r1 == 0) goto L_0x0051
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0053 }
            r2.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = EM()     // Catch:{ all -> 0x0053 }
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = "boolean/"
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            r2.append(r5)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = vDE(r4)     // Catch:{ all -> 0x0053 }
            r2.append(r4)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x0053 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0053 }
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch:{ all -> 0x0053 }
            r5.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r2 = "value"
            r5.put(r2, r6)     // Catch:{ all -> 0x0053 }
            r6 = 0
            r1.Is(r4, r5, r6, r6)     // Catch:{ all -> 0x0053 }
        L_0x0051:
            monitor-exit(r0)
            return
        L_0x0053:
            monitor-exit(r0)
            return
        L_0x0055:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.EM.Is.Is(java.lang.String, java.lang.String, java.lang.Boolean):void");
    }

    private static String vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String vDE(String str, String str2, String str3) {
        if (!Is()) {
            return str3;
        }
        try {
            if (!vDE.Eq()) {
                return Is(Eq(), str, str2, str3);
            }
            rJU vDE = vDE();
            if (vDE != null) {
                String Is2 = vDE.Is(Uri.parse(EM() + "string/" + str2 + vDE(str)));
                return (Is2 == null || Is2.equals("null")) ? str3 : Is2;
            }
        } catch (Throwable unused) {
        }
    }

    public static void vDE(String str, String str2) {
        if (Is()) {
            try {
                if (!vDE.Eq()) {
                    vDE.vDE(Eq(), str, str2);
                    return;
                }
                rJU vDE = vDE();
                if (vDE != null) {
                    vDE.Is(Uri.parse(EM() + "long/" + str2 + vDE(str)), (String) null, (String[]) null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void Is(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.multipro.EM.Is> r0 = com.bytedance.sdk.openadsdk.multipro.EM.Is.class
            monitor-enter(r0)
            boolean r1 = Is()     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x000b
            monitor-exit(r0)
            return
        L_0x000b:
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x001a
            android.content.Context r1 = Eq()     // Catch:{ all -> 0x0053 }
            com.bytedance.sdk.openadsdk.multipro.EM.vDE.Is((android.content.Context) r1, (java.lang.String) r4, (java.lang.String) r5, r6)     // Catch:{ all -> 0x0053 }
            monitor-exit(r0)
            return
        L_0x001a:
            com.bytedance.sdk.component.rJU.Is.rJU r1 = vDE()     // Catch:{ all -> 0x0053 }
            if (r1 == 0) goto L_0x0051
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0053 }
            r2.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = EM()     // Catch:{ all -> 0x0053 }
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = "string/"
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            r2.append(r5)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = vDE(r4)     // Catch:{ all -> 0x0053 }
            r2.append(r4)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x0053 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0053 }
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch:{ all -> 0x0053 }
            r5.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r2 = "value"
            r5.put(r2, r6)     // Catch:{ all -> 0x0053 }
            r6 = 0
            r1.Is(r4, r5, r6, r6)     // Catch:{ all -> 0x0053 }
        L_0x0051:
            monitor-exit(r0)
            return
        L_0x0053:
            monitor-exit(r0)
            return
        L_0x0055:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.EM.Is.Is(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void Is(java.lang.String r4, java.lang.String r5, java.lang.Integer r6) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.multipro.EM.Is> r0 = com.bytedance.sdk.openadsdk.multipro.EM.Is.class
            monitor-enter(r0)
            boolean r1 = Is()     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x000b
            monitor-exit(r0)
            return
        L_0x000b:
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x001a
            android.content.Context r1 = Eq()     // Catch:{ all -> 0x0053 }
            com.bytedance.sdk.openadsdk.multipro.EM.vDE.Is((android.content.Context) r1, (java.lang.String) r4, (java.lang.String) r5, r6)     // Catch:{ all -> 0x0053 }
            monitor-exit(r0)
            return
        L_0x001a:
            com.bytedance.sdk.component.rJU.Is.rJU r1 = vDE()     // Catch:{ all -> 0x0053 }
            if (r1 == 0) goto L_0x0051
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0053 }
            r2.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = EM()     // Catch:{ all -> 0x0053 }
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = "int/"
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            r2.append(r5)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = vDE(r4)     // Catch:{ all -> 0x0053 }
            r2.append(r4)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x0053 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0053 }
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch:{ all -> 0x0053 }
            r5.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r2 = "value"
            r5.put(r2, r6)     // Catch:{ all -> 0x0053 }
            r6 = 0
            r1.Is(r4, r5, r6, r6)     // Catch:{ all -> 0x0053 }
        L_0x0051:
            monitor-exit(r0)
            return
        L_0x0053:
            monitor-exit(r0)
            return
        L_0x0055:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.EM.Is.Is(java.lang.String, java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void Is(java.lang.String r4, java.lang.String r5, java.lang.Long r6) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.multipro.EM.Is> r0 = com.bytedance.sdk.openadsdk.multipro.EM.Is.class
            monitor-enter(r0)
            boolean r1 = Is()     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x000b
            monitor-exit(r0)
            return
        L_0x000b:
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x001a
            android.content.Context r1 = Eq()     // Catch:{ all -> 0x0053 }
            com.bytedance.sdk.openadsdk.multipro.EM.vDE.Is((android.content.Context) r1, (java.lang.String) r4, (java.lang.String) r5, r6)     // Catch:{ all -> 0x0053 }
            monitor-exit(r0)
            return
        L_0x001a:
            com.bytedance.sdk.component.rJU.Is.rJU r1 = vDE()     // Catch:{ all -> 0x0053 }
            if (r1 == 0) goto L_0x0051
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0053 }
            r2.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = EM()     // Catch:{ all -> 0x0053 }
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            java.lang.String r3 = "long/"
            r2.append(r3)     // Catch:{ all -> 0x0053 }
            r2.append(r5)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = vDE(r4)     // Catch:{ all -> 0x0053 }
            r2.append(r4)     // Catch:{ all -> 0x0053 }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x0053 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0053 }
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch:{ all -> 0x0053 }
            r5.<init>()     // Catch:{ all -> 0x0053 }
            java.lang.String r2 = "value"
            r5.put(r2, r6)     // Catch:{ all -> 0x0053 }
            r6 = 0
            r1.Is(r4, r5, r6, r6)     // Catch:{ all -> 0x0053 }
        L_0x0051:
            monitor-exit(r0)
            return
        L_0x0053:
            monitor-exit(r0)
            return
        L_0x0055:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.EM.Is.Is(java.lang.String, java.lang.String, java.lang.Long):void");
    }

    public static String Is(Context context, String str, String str2, String str3) {
        String Is2 = Is(str, str2);
        if (VH.bTR(Is2)) {
            return com.bytedance.sdk.component.Is.Is(context, Is2).Is(str2, str3);
        }
        SharedPreferences Is3 = vDE.Is(context, Is2);
        if (Is3 == null) {
            return str3;
        }
        return Is3.getString(str2, str3);
    }

    public static String Is(String str, String str2) {
        return Is.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int Is(String str, String str2, int i) {
        if (!Is()) {
            return i;
        }
        try {
            if (!vDE.Eq()) {
                return Is(Eq(), str, str2, i);
            }
            rJU vDE = vDE();
            if (vDE != null) {
                String Is2 = vDE.Is(Uri.parse(EM() + "int/" + str2 + vDE(str)));
                if (Is2 != null) {
                    if (!Is2.equals("null")) {
                        return Integer.parseInt(Is2);
                    }
                }
            }
            return i;
        } catch (Throwable unused) {
        }
    }

    public static int Is(Context context, String str, String str2, int i) {
        String Is2 = Is(str, str2);
        if (VH.bTR(Is2)) {
            return com.bytedance.sdk.component.Is.Is(context, Is2).Is(str2, i);
        }
        SharedPreferences Is3 = vDE.Is(context, Is2);
        if (Is3 == null) {
            return i;
        }
        return Is3.getInt(str2, i);
    }

    public static float Is(Context context, String str, String str2, float f) {
        String Is2 = Is(str, str2);
        if (VH.bTR(Is2)) {
            return com.bytedance.sdk.component.Is.Is(context, Is2).Is(str2, f);
        }
        SharedPreferences Is3 = vDE.Is(context, Is2);
        if (Is3 == null) {
            return f;
        }
        return Is3.getFloat(str2, f);
    }

    public static boolean Is(String str, String str2, boolean z) {
        if (!Is()) {
            return z;
        }
        try {
            if (!vDE.Eq()) {
                return Is(Eq(), str, str2, z);
            }
            rJU vDE = vDE();
            if (vDE != null) {
                String Is2 = vDE.Is(Uri.parse(EM() + "boolean/" + str2 + vDE(str)));
                if (Is2 != null) {
                    if (!Is2.equals("null")) {
                        return Boolean.parseBoolean(Is2);
                    }
                }
            }
            return z;
        } catch (Throwable unused) {
        }
    }

    public static boolean Is(Context context, String str, String str2, boolean z) {
        String Is2 = Is(str, str2);
        if (VH.bTR(Is2)) {
            return com.bytedance.sdk.component.Is.Is(context, Is2).Is(str2, z);
        }
        SharedPreferences Is3 = vDE.Is(context, Is2);
        if (Is3 == null) {
            return z;
        }
        return Is3.getBoolean(str2, z);
    }

    public static long Is(String str, String str2, long j) {
        if (!Is()) {
            return j;
        }
        try {
            if (!vDE.Eq()) {
                return Is(Eq(), str, str2, j);
            }
            rJU vDE = vDE();
            if (vDE != null) {
                String Is2 = vDE.Is(Uri.parse(EM() + "long/" + str2 + vDE(str)));
                if (Is2 != null) {
                    if (!Is2.equals("null")) {
                        return Long.parseLong(Is2);
                    }
                }
            }
            return j;
        } catch (Throwable unused) {
        }
    }

    public static long Is(Context context, String str, String str2, long j) {
        String Is2 = Is(str, str2);
        if (VH.bTR(Is2)) {
            return com.bytedance.sdk.component.Is.Is(context, Is2).Is(str2, j);
        }
        SharedPreferences Is3 = vDE.Is(context, Is2);
        if (Is3 == null) {
            return j;
        }
        return Is3.getLong(str2, j);
    }

    public static void Is(String str) {
        if (Is()) {
            try {
                if (!vDE.Eq()) {
                    vDE.vDE(Eq(), str);
                    return;
                }
                rJU vDE = vDE();
                if (vDE != null) {
                    vDE.Is(Uri.parse(EM() + "clean" + vDE(str)), (String) null, (String[]) null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
