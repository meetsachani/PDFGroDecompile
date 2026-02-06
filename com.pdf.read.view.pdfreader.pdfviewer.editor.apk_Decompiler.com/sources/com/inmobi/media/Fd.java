package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Fd {
    public static final Fd a = new Fd();

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f4354b = new ConcurrentHashMap();
    public static final AdConfig.WebAssetCacheConfig c;
    public static final Cd d;

    static {
        LinkedHashMap linkedHashMap = K2.a;
        Cd cd = null;
        AdConfig.WebAssetCacheConfig webAssetCache = ((AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null)).getWebAssetCache();
        c = webAssetCache;
        Context d2 = Kb.d();
        if (d2 != null) {
            cd = new Cd(d2, webAssetCache);
        }
        d = cd;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v42, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v43, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v45, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v46, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v49, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v50, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r6v6 */
    /* JADX WARNING: type inference failed for: r6v9 */
    /* JADX WARNING: type inference failed for: r6v21 */
    /* JADX WARNING: type inference failed for: r6v35 */
    /* JADX WARNING: type inference failed for: r6v36 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0220  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x023c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.webkit.WebResourceResponse a(java.lang.String r21, com.inmobi.media.C5810f5 r22) {
        /*
            r20 = this;
            r0 = r21
            r1 = r22
            java.lang.String r2 = "ResourceCacheMiss"
            java.lang.String r3 = "latency"
            java.lang.String r4 = "errorCode"
            java.lang.String r5 = "request for "
            java.lang.String r6 = "waiting for existing request for "
            java.lang.String r7 = "Found in cache in After FutureTask created: "
            java.lang.String r8 = "Found in cache: "
            java.lang.String r9 = "mimeType is "
            java.lang.String r10 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r10)
            com.inmobi.media.Cd r11 = d
            java.lang.String r13 = "WebResourceHandler"
            if (r11 == 0) goto L_0x025c
            com.inmobi.media.L3 r14 = r11.a
            if (r14 == 0) goto L_0x025c
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            r14.put(r10, r0)
            long r15 = java.lang.System.currentTimeMillis()
            java.lang.String r12 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r21)     // Catch:{ TimeoutException -> 0x0211, Exception -> 0x020c }
            boolean r17 = com.inmobi.media.C6083y2.a((java.lang.String) r12)     // Catch:{ TimeoutException -> 0x0211, Exception -> 0x020c }
            if (r17 == 0) goto L_0x0051
            r17 = r4
            android.webkit.MimeTypeMap r4 = android.webkit.MimeTypeMap.getSingleton()     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.lang.String r4 = r4.getMimeTypeFromExtension(r12)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            goto L_0x0054
        L_0x0044:
            r0 = move-exception
            r6 = r2
            r5 = r3
        L_0x0047:
            r3 = r17
            goto L_0x0215
        L_0x004b:
            r6 = r2
            r5 = r3
        L_0x004d:
            r3 = r17
            goto L_0x0231
        L_0x0051:
            r17 = r4
            r4 = 0
        L_0x0054:
            if (r4 == 0) goto L_0x005c
            int r12 = r4.length()     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            if (r12 != 0) goto L_0x005e
        L_0x005c:
            java.lang.String r4 = "text/html"
        L_0x005e:
            if (r1 == 0) goto L_0x007a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r12.<init>(r9)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r12.append(r4)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.lang.String r9 = " for "
            r12.append(r9)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r12.append(r0)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.lang.String r9 = r12.toString()     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r12 = r1
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r12.a(r13, r9)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
        L_0x007a:
            java.io.InputStream r9 = r11.a((java.lang.String) r0, (com.inmobi.media.C5810f5) r1)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.lang.String r12 = "ResourceCacheHit"
            if (r9 == 0) goto L_0x00a2
            if (r1 == 0) goto L_0x008e
            java.lang.String r5 = r8.concat(r0)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r6 = r1
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r6.a(r13, r5)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
        L_0x008e:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r5.<init>()     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            r5.put(r10, r0)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            com.inmobi.media.ic r6 = com.inmobi.media.C5862ic.a     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            com.inmobi.media.mc r6 = com.inmobi.media.C5922mc.SDK     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            com.inmobi.media.C5862ic.b(r12, r5, r6)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            android.webkit.WebResourceResponse r0 = com.inmobi.media.C6083y2.a(r9, r4)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            return r0
        L_0x00a2:
            java.util.concurrent.ConcurrentHashMap r8 = f4354b     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.lang.Object r9 = r8.get(r0)     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            java.util.concurrent.FutureTask r9 = (java.util.concurrent.FutureTask) r9     // Catch:{ TimeoutException -> 0x004b, Exception -> 0x0044 }
            if (r9 == 0) goto L_0x00d3
            r18 = r2
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ TimeoutException -> 0x00cc, Exception -> 0x00c8 }
            r19 = r3
            kotlin.Pair r3 = new kotlin.Pair     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r3.<init>(r2, r9)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            goto L_0x00fe
        L_0x00b8:
            r3 = r17
            r6 = r18
            r5 = r19
            goto L_0x0215
        L_0x00c0:
            r3 = r17
            r6 = r18
            r5 = r19
            goto L_0x0231
        L_0x00c8:
            r0 = move-exception
            r19 = r3
            goto L_0x00b8
        L_0x00cc:
            r5 = r3
        L_0x00cd:
            r3 = r17
            r6 = r18
            goto L_0x0231
        L_0x00d3:
            r18 = r2
            r19 = r3
            java.util.concurrent.FutureTask r2 = new java.util.concurrent.FutureTask     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            oOOO0O0O.o00o0Oo.cWbN6pumKk r3 = new oOOO0O0O.o00o0Oo.cWbN6pumKk     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r9 = r20
            r3.<init>(r9, r0, r1)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r2.<init>(r3)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.Object r3 = r8.putIfAbsent(r0, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.util.concurrent.FutureTask r3 = (java.util.concurrent.FutureTask) r3     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            if (r3 != 0) goto L_0x00f6
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            kotlin.Pair r9 = new kotlin.Pair     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r9.<init>(r3, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
        L_0x00f2:
            r3 = r9
            goto L_0x00fe
        L_0x00f4:
            r0 = move-exception
            goto L_0x00b8
        L_0x00f6:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            kotlin.Pair r9 = new kotlin.Pair     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r9.<init>(r2, r3)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            goto L_0x00f2
        L_0x00fe:
            java.lang.Object r2 = r3.component1()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            boolean r2 = r2.booleanValue()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.Object r3 = r3.component2()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.util.concurrent.FutureTask r3 = (java.util.concurrent.FutureTask) r3     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            if (r2 == 0) goto L_0x011d
            if (r1 == 0) goto L_0x0161
            java.lang.String r2 = r6.concat(r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5 = r1
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5.c(r13, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            goto L_0x0161
        L_0x011d:
            java.io.InputStream r2 = r11.a((java.lang.String) r0, (com.inmobi.media.C5810f5) r1)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            if (r2 == 0) goto L_0x0146
            if (r1 == 0) goto L_0x012f
            java.lang.String r3 = r7.concat(r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5 = r1
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5.a(r13, r3)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
        L_0x012f:
            r8.remove(r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r3.<init>()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r3.put(r10, r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            com.inmobi.media.ic r5 = com.inmobi.media.C5862ic.a     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            com.inmobi.media.mc r5 = com.inmobi.media.C5922mc.SDK     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            com.inmobi.media.C5862ic.b(r12, r3, r5)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            android.webkit.WebResourceResponse r0 = com.inmobi.media.C6083y2.a(r2, r4)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            return r0
        L_0x0146:
            if (r1 == 0) goto L_0x0152
            java.lang.String r2 = r5.concat(r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5 = r1
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r5.c(r13, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
        L_0x0152:
            r3.run()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r8.remove(r0)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.String r2 = "networkType"
            java.lang.String r5 = com.inmobi.media.E3.q()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r14.put(r2, r5)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
        L_0x0161:
            com.inmobi.commons.core.configs.AdConfig$WebAssetCacheConfig r2 = c     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            int r5 = r2.getTimeout()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            long r5 = (long) r5     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            int r2 = r2.getMaxRetries()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r7 = 1
            int r2 = java.lang.Math.max(r7, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            long r7 = (long) r2     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            long r5 = r5 * r7
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.Object r2 = r3.get(r5, r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            com.inmobi.media.qb r2 = (com.inmobi.media.C5981qb) r2     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            byte[] r3 = r2.c     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            java.lang.Integer r5 = r2.d     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            if (r5 != 0) goto L_0x018a
        L_0x0184:
            r6 = r18
            r5 = r19
            goto L_0x01f0
        L_0x018a:
            int r5 = r5.intValue()     // Catch:{ TimeoutException -> 0x00c0, Exception -> 0x00f4 }
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L_0x0184
            if (r3 == 0) goto L_0x0184
            int r3 = r3.length     // Catch:{ TimeoutException -> 0x01ea, Exception -> 0x01e3 }
            if (r3 != 0) goto L_0x0198
            goto L_0x0184
        L_0x0198:
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ TimeoutException -> 0x01ea, Exception -> 0x01e3 }
            long r5 = r5 - r15
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ TimeoutException -> 0x01ea, Exception -> 0x01e3 }
            r5 = r19
            r14.put(r5, r3)     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            java.lang.String r3 = "size"
            byte[] r6 = r2.c     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            if (r6 == 0) goto L_0x01b9
            int r6 = r6.length     // Catch:{ TimeoutException -> 0x00cd, Exception -> 0x01b2 }
            long r6 = (long) r6     // Catch:{ TimeoutException -> 0x00cd, Exception -> 0x01b2 }
            r8 = 1024(0x400, double:5.06E-321)
            long r6 = r6 / r8
            goto L_0x01bb
        L_0x01b2:
            r0 = move-exception
            r3 = r17
            r6 = r18
            goto L_0x0215
        L_0x01b9:
            r6 = 0
        L_0x01bb:
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            r14.put(r3, r6)     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            com.inmobi.media.ic r3 = com.inmobi.media.C5862ic.a     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            com.inmobi.media.mc r3 = com.inmobi.media.C5922mc.SDK     // Catch:{ TimeoutException -> 0x01df, Exception -> 0x01da }
            r6 = r18
            com.inmobi.media.C5862ic.b(r6, r14, r3)     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            byte[] r2 = r2.c     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            r3.<init>(r2)     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            android.webkit.WebResourceResponse r0 = com.inmobi.media.C6083y2.a(r3, r4)     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            return r0
        L_0x01d7:
            r0 = move-exception
            goto L_0x0047
        L_0x01da:
            r0 = move-exception
            r6 = r18
            goto L_0x0047
        L_0x01df:
            r6 = r18
            goto L_0x004d
        L_0x01e3:
            r0 = move-exception
            r6 = r18
            r5 = r19
            goto L_0x0047
        L_0x01ea:
            r6 = r18
            r5 = r19
            goto L_0x004d
        L_0x01f0:
            com.inmobi.media.i9 r2 = r2.a     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            if (r2 == 0) goto L_0x01ff
            com.inmobi.media.c4 r2 = r2.a     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            int r2 = r2.a     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
        L_0x01fc:
            r3 = r17
            goto L_0x0206
        L_0x01ff:
            r2 = 2194(0x892, float:3.074E-42)
            java.lang.Short r2 = java.lang.Short.valueOf(r2)     // Catch:{ TimeoutException -> 0x004d, Exception -> 0x01d7 }
            goto L_0x01fc
        L_0x0206:
            r14.put(r3, r2)     // Catch:{ TimeoutException -> 0x0231, Exception -> 0x020a }
            goto L_0x0247
        L_0x020a:
            r0 = move-exception
            goto L_0x0215
        L_0x020c:
            r0 = move-exception
            r6 = r2
            r5 = r3
            r3 = r4
            goto L_0x0215
        L_0x0211:
            r6 = r2
            r5 = r3
            r3 = r4
            goto L_0x0231
        L_0x0215:
            r2 = 2195(0x893, float:3.076E-42)
            java.lang.Short r2 = java.lang.Short.valueOf(r2)
            r14.put(r3, r2)
            if (r1 == 0) goto L_0x0247
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unhandled exception occurred: "
            r2.<init>(r3)
            java.lang.String r0 = com.inmobi.media.Ed.a(r0, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r13, r0)
            goto L_0x0247
        L_0x0231:
            r2 = 2193(0x891, float:3.073E-42)
            java.lang.Short r2 = java.lang.Short.valueOf(r2)
            r14.put(r3, r2)
            if (r1 == 0) goto L_0x0247
            java.lang.String r2 = "Timeout exception occurred for url: "
            java.lang.String r0 = r2.concat(r0)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r13, r0)
        L_0x0247:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r15
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r14.put(r5, r0)
            com.inmobi.media.ic r0 = com.inmobi.media.C5862ic.a
            com.inmobi.media.mc r0 = com.inmobi.media.C5922mc.SDK
            com.inmobi.media.C5862ic.b(r6, r14, r0)
            r1 = 0
            return r1
        L_0x025c:
            if (r1 == 0) goto L_0x0279
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WebAsset Cache Helper was not Initialized. "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r3 = " for URL: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r13, r0)
        L_0x0279:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Fd.a(java.lang.String, com.inmobi.media.f5):android.webkit.WebResourceResponse");
    }

    public static final C5981qb a(Fd fd, String str, C5810f5 f5Var) {
        C5981qb a2;
        C5859i9 i9Var;
        C8255OooO0o0.OooOOO0(fd, "$this_run");
        C8255OooO0o0.OooOOO0(str, "$url");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("WebResourceHandler", C5820g0.a("downloadResourceFile(): ", str));
        }
        C5876jb jbVar = C5876jb.GET;
        C8255OooO0o0.OooOOO0(jbVar, "method");
        C5861ib ibVar = new C5861ib(str, jbVar);
        AdConfig.WebAssetCacheConfig webAssetCacheConfig = c;
        ibVar.h = Integer.valueOf(webAssetCacheConfig.getTimeout());
        ibVar.i = Integer.valueOf(webAssetCacheConfig.getTimeout());
        ibVar.g = new C5906lb(webAssetCacheConfig.getMaxRetries(), 500);
        C5921mb mbVar = new C5921mb(ibVar);
        do {
            a2 = C5844h9.a(mbVar, (Function2) null);
            i9Var = a2.a;
        } while ((i9Var != null ? i9Var.a : null) == C5764c4.m);
        byte[] bArr = a2.c;
        Integer num = a2.d;
        if (!(num == null || num.intValue() != 200 || bArr == null || bArr.length == 0)) {
            if (f5Var != null) {
                ((C5825g5) f5Var).c("WebResourceHandler", "onSuccessfulResponse: ".concat(str));
            }
            Cd cd = d;
            if (cd != null) {
                String a3 = C5874j9.a(a2.c);
                C8255OooO0o0.OooOOO0(a3, "data");
                if (cd.a != null) {
                    try {
                        String valueOf = String.valueOf(str.hashCode());
                        L3 l3 = cd.a;
                        if (l3 != null) {
                            I3 a4 = l3.a(valueOf);
                            if (a4 != null) {
                                a4.a(str, 0);
                                a4.a(a3, 1);
                                if (a4.c) {
                                    L3.a(a4.d, a4, false);
                                    a4.d.d(a4.a.a);
                                } else {
                                    L3.a(a4.d, a4, true);
                                }
                            } else if (f5Var != null) {
                                ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for ".concat(str));
                            }
                        } else {
                            C8255OooO0o0.Ooooo00("diskLruCache");
                            throw null;
                        }
                    } catch (Exception e) {
                        if (f5Var != null) {
                            ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + str);
                        }
                    }
                } else if (f5Var != null) {
                    ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: ".concat(str));
                }
            }
        }
        return a2;
    }
}
