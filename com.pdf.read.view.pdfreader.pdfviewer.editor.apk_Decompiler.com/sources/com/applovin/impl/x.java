package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;

public class x {
    private static x e;
    private static final Object f = new Object();
    private final Bundle a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3572b;
    private final boolean c;
    private final String d;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0046 A[SYNTHETIC, Splitter:B:22:0x0046] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private x(android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "AndroidManifest"
            r9.<init>()
            r1 = 0
            android.content.pm.PackageManager r2 = r10.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0026, all -> 0x0022 }
            java.lang.String r3 = r10.getPackageName()     // Catch:{ NameNotFoundException -> 0x0026, all -> 0x0022 }
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo(r3, r4)     // Catch:{ NameNotFoundException -> 0x0026, all -> 0x0022 }
            android.os.Bundle r3 = r2.metaData     // Catch:{ NameNotFoundException -> 0x0026, all -> 0x0022 }
            java.lang.String r1 = r2.processName     // Catch:{ NameNotFoundException -> 0x0020 }
            r9.a = r3
            r9.d = r1
            goto L_0x0031
        L_0x001d:
            r10 = move-exception
            goto L_0x00a9
        L_0x0020:
            r2 = move-exception
            goto L_0x0028
        L_0x0022:
            r10 = move-exception
            r3 = r1
            goto L_0x00a9
        L_0x0026:
            r2 = move-exception
            r3 = r1
        L_0x0028:
            java.lang.String r4 = "Failed to get meta data."
            com.applovin.impl.sdk.o.c(r0, r4, r2)     // Catch:{ all -> 0x001d }
            r9.a = r3
            r9.d = r1
        L_0x0031:
            r1 = 0
            android.content.res.AssetManager r10 = r10.getAssets()     // Catch:{ all -> 0x0097 }
            java.lang.String r2 = "AndroidManifest.xml"
            android.content.res.XmlResourceParser r10 = r10.openXmlResourceParser(r2)     // Catch:{ all -> 0x0097 }
            int r2 = r10.getEventType()     // Catch:{ all -> 0x0097 }
            r3 = r1
            r4 = r3
        L_0x0042:
            r5 = 2
            r6 = 1
            if (r5 != r2) goto L_0x008c
            java.lang.String r2 = r10.getName()     // Catch:{ all -> 0x0076 }
            java.lang.String r5 = "application"
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x0076 }
            if (r2 == 0) goto L_0x008c
            r2 = r1
        L_0x0053:
            int r5 = r10.getAttributeCount()     // Catch:{ all -> 0x0076 }
            if (r2 >= r5) goto L_0x008c
            java.lang.String r5 = r10.getAttributeName(r2)     // Catch:{ all -> 0x0076 }
            java.lang.String r7 = r10.getAttributeValue(r2)     // Catch:{ all -> 0x0076 }
            java.lang.String r8 = "networkSecurityConfig"
            boolean r8 = r5.equals(r8)     // Catch:{ all -> 0x0076 }
            if (r8 == 0) goto L_0x0079
            java.lang.String r5 = r7.substring(r6)     // Catch:{ all -> 0x0076 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0076 }
            int r3 = r5.intValue()     // Catch:{ all -> 0x0076 }
            goto L_0x0089
        L_0x0076:
            r10 = move-exception
            r1 = r4
            goto L_0x0099
        L_0x0079:
            java.lang.String r8 = "usesCleartextTraffic"
            boolean r5 = r5.equals(r8)     // Catch:{ all -> 0x0076 }
            if (r5 == 0) goto L_0x0089
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r7)     // Catch:{ all -> 0x0076 }
            boolean r4 = r5.booleanValue()     // Catch:{ all -> 0x0076 }
        L_0x0089:
            int r2 = r2 + 1
            goto L_0x0053
        L_0x008c:
            int r2 = r10.next()     // Catch:{ all -> 0x0076 }
            if (r2 != r6) goto L_0x0042
            r9.f3572b = r3
            r9.c = r4
            goto L_0x00a2
        L_0x0097:
            r10 = move-exception
            r3 = r1
        L_0x0099:
            java.lang.String r2 = "Failed to parse AndroidManifest.xml."
            com.applovin.impl.sdk.o.c(r0, r2, r10)     // Catch:{ all -> 0x00a3 }
            r9.f3572b = r3
            r9.c = r1
        L_0x00a2:
            return
        L_0x00a3:
            r10 = move-exception
            r9.f3572b = r3
            r9.c = r1
            throw r10
        L_0x00a9:
            r9.a = r3
            r9.d = r1
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.x.<init>(android.content.Context):void");
    }

    public static x a(Context context) {
        x xVar;
        synchronized (f) {
            try {
                if (e == null) {
                    e = new x(context);
                }
                xVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    public boolean a(String str) {
        Bundle bundle = this.a;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public boolean a(String str, boolean z) {
        Bundle bundle = this.a;
        return bundle != null ? bundle.getBoolean(str, z) : z;
    }

    public String a() {
        return this.d;
    }
}
