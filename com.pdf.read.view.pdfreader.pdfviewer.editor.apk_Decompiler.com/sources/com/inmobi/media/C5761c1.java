package com.inmobi.media;

import java.util.HashMap;

/* renamed from: com.inmobi.media.c1  reason: case insensitive filesystem */
public final class C5761c1 {
    public static final String a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f4469b;
    public static final String c;
    public static final String d;
    public static final HashMap e = new HashMap();
    public static final byte f;

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0066 */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006e A[Catch:{ Error | Exception -> 0x007a }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0096  */
    static {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            e = r0
            r0 = 2
            f = r0
            android.content.Context r1 = com.inmobi.media.Kb.d()
            r2 = 0
            if (r1 == 0) goto L_0x0016
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch:{ Exception -> 0x0066 }
            goto L_0x0017
        L_0x0016:
            r3 = r2
        L_0x0017:
            r4 = 128(0x80, float:1.794E-43)
            if (r3 == 0) goto L_0x0024
            java.lang.String r5 = r1.getPackageName()     // Catch:{ Exception -> 0x0066 }
            android.content.pm.ApplicationInfo r5 = r3.getApplicationInfo(r5, r4)     // Catch:{ Exception -> 0x0066 }
            goto L_0x0025
        L_0x0024:
            r5 = r2
        L_0x0025:
            if (r5 == 0) goto L_0x003e
            java.lang.String r6 = r5.packageName     // Catch:{ Exception -> 0x0066 }
            a = r6     // Catch:{ Exception -> 0x0066 }
            java.lang.CharSequence r5 = r5.loadLabel(r3)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0066 }
            d = r5     // Catch:{ Exception -> 0x0066 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r5 = r3.getInstallerPackageName(r6)     // Catch:{ Exception -> 0x0066 }
            f4469b = r5     // Catch:{ Exception -> 0x0066 }
        L_0x003e:
            if (r3 == 0) goto L_0x0049
            java.lang.String r1 = r1.getPackageName()     // Catch:{ Exception -> 0x0066 }
            android.content.pm.PackageInfo r1 = r3.getPackageInfo(r1, r4)     // Catch:{ Exception -> 0x0066 }
            goto L_0x004a
        L_0x0049:
            r1 = r2
        L_0x004a:
            if (r1 == 0) goto L_0x005e
            java.lang.String r2 = r1.versionName     // Catch:{ Exception -> 0x0066 }
            if (r2 == 0) goto L_0x0056
            int r3 = r2.length()     // Catch:{ Exception -> 0x0066 }
            if (r3 != 0) goto L_0x005e
        L_0x0056:
            long r1 = r1.getLongVersionCode()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r2 = java.lang.String.valueOf(r1)     // Catch:{ Exception -> 0x0066 }
        L_0x005e:
            boolean r1 = com.inmobi.media.C6083y2.a((java.lang.String) r2)     // Catch:{ Exception -> 0x0066 }
            if (r1 == 0) goto L_0x0066
            c = r2     // Catch:{ Exception -> 0x0066 }
        L_0x0066:
            com.inmobi.media.E3 r1 = com.inmobi.media.E3.a     // Catch:{ Error | Exception -> 0x007a }
            boolean r1 = r1.H()     // Catch:{ Error | Exception -> 0x007a }
            if (r1 == 0) goto L_0x0079
            android.security.NetworkSecurityPolicy r1 = android.security.NetworkSecurityPolicy.getInstance()     // Catch:{ Error | Exception -> 0x007a }
            boolean r0 = r1.isCleartextTrafficPermitted()     // Catch:{ Error | Exception -> 0x007a }
            r0 = r0 ^ 1
            goto L_0x007a
        L_0x0079:
            r0 = 0
        L_0x007a:
            f = r0
            java.lang.String r1 = a
            if (r1 == 0) goto L_0x0087
            java.util.HashMap r2 = e
            java.lang.String r3 = "u-appbid"
            r2.put(r3, r1)
        L_0x0087:
            java.lang.String r1 = d
            if (r1 == 0) goto L_0x0092
            java.util.HashMap r2 = e
            java.lang.String r3 = "u-appdnm"
            r2.put(r3, r1)
        L_0x0092:
            java.lang.String r1 = c
            if (r1 == 0) goto L_0x009d
            java.util.HashMap r2 = e
            java.lang.String r3 = "u-appver"
            r2.put(r3, r1)
        L_0x009d:
            java.util.HashMap r1 = e
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "u-appsecure"
            r1.put(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5761c1.<clinit>():void");
    }
}
