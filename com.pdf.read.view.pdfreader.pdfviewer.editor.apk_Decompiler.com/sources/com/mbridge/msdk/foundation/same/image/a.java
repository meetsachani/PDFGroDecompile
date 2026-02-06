package com.mbridge.msdk.foundation.same.image;

public class a {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0030 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0039 A[SYNTHETIC, Splitter:B:24:0x0039] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0049 A[SYNTHETIC, Splitter:B:32:0x0049] */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.io.InputStream a(android.graphics.Bitmap r4) {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x002a, all -> 0x0028 }
            r1.<init>()     // Catch:{ Exception -> 0x002a, all -> 0x0028 }
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ Exception -> 0x0026, all -> 0x0024 }
            r3 = 100
            r4.compress(r2, r3, r1)     // Catch:{ Exception -> 0x0026, all -> 0x0024 }
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0026, all -> 0x0024 }
            byte[] r2 = r1.toByteArray()     // Catch:{ Exception -> 0x0026, all -> 0x0024 }
            r4.<init>(r2)     // Catch:{ Exception -> 0x0026, all -> 0x0024 }
            r1.close()     // Catch:{ Exception -> 0x001a }
            goto L_0x0022
        L_0x001a:
            r0 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x0022
            r0.printStackTrace()
        L_0x0022:
            r0 = r4
            goto L_0x0045
        L_0x0024:
            r4 = move-exception
            goto L_0x0047
        L_0x0026:
            r4 = move-exception
            goto L_0x002c
        L_0x0028:
            r4 = move-exception
            goto L_0x0046
        L_0x002a:
            r4 = move-exception
            r1 = r0
        L_0x002c:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0037
            r4.printStackTrace()     // Catch:{ all -> 0x0034 }
            goto L_0x0037
        L_0x0034:
            r4 = move-exception
            r0 = r1
            goto L_0x0046
        L_0x0037:
            if (r1 == 0) goto L_0x0045
            r1.close()     // Catch:{ Exception -> 0x003d }
            goto L_0x0045
        L_0x003d:
            r4 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x0045
            r4.printStackTrace()
        L_0x0045:
            return r0
        L_0x0046:
            r1 = r0
        L_0x0047:
            if (r1 == 0) goto L_0x0055
            r1.close()     // Catch:{ Exception -> 0x004d }
            goto L_0x0055
        L_0x004d:
            r0 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x0055
            r0.printStackTrace()
        L_0x0055:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.image.a.a(android.graphics.Bitmap):java.io.InputStream");
    }
}
