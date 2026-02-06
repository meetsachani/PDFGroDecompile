package com.pgl.ssdk;

import java.io.BufferedInputStream;

public class f0 {
    private static void a(byte[] bArr, int i, byte[] bArr2) {
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % bArr2.length]);
        }
    }

    private static String a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception unused) {
            }
        } while (read >= 4096);
        return sb.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r0v4 */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: type inference failed for: r0v7 */
    /* JADX WARNING: type inference failed for: r0v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0067, code lost:
        if (r1 == null) goto L_0x006d;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0039 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004c A[SYNTHETIC, Splitter:B:24:0x004c] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0051 A[SYNTHETIC, Splitter:B:28:0x0051] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x005f A[SYNTHETIC, Splitter:B:40:0x005f] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0064 A[SYNTHETIC, Splitter:B:44:0x0064] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(java.lang.String r5) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x005a, all -> 0x0047 }
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch:{ Exception -> 0x005a, all -> 0x0047 }
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x005b, all -> 0x0045 }
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch:{ Exception -> 0x005b, all -> 0x0045 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x005b, all -> 0x0045 }
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            java.io.InputStream r4 = r1.getInputStream()     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            byte[] r5 = r5.getBytes()     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r2.write(r5)     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r5 = 10
            r2.write(r5)     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r2.flush()     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r2.close()     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r1.waitFor()     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            java.lang.String r0 = a((java.io.BufferedInputStream) r3)     // Catch:{ Exception -> 0x005d, all -> 0x003d }
            r2.close()     // Catch:{ IOException -> 0x0039 }
        L_0x0039:
            r3.close()     // Catch:{ IOException -> 0x006a }
            goto L_0x006a
        L_0x003d:
            r5 = move-exception
        L_0x003e:
            r0 = r2
            goto L_0x004a
        L_0x0040:
            r5 = move-exception
            r3 = r0
            goto L_0x003e
        L_0x0043:
            r3 = r0
            goto L_0x005d
        L_0x0045:
            r5 = move-exception
            goto L_0x0049
        L_0x0047:
            r5 = move-exception
            r1 = r0
        L_0x0049:
            r3 = r0
        L_0x004a:
            if (r0 == 0) goto L_0x004f
            r0.close()     // Catch:{ IOException -> 0x004f }
        L_0x004f:
            if (r3 == 0) goto L_0x0054
            r3.close()     // Catch:{ IOException -> 0x0054 }
        L_0x0054:
            if (r1 == 0) goto L_0x0059
            r1.destroy()
        L_0x0059:
            throw r5
        L_0x005a:
            r1 = r0
        L_0x005b:
            r2 = r0
            r3 = r2
        L_0x005d:
            if (r2 == 0) goto L_0x0062
            r2.close()     // Catch:{ IOException -> 0x0062 }
        L_0x0062:
            if (r3 == 0) goto L_0x0067
            r3.close()     // Catch:{ IOException -> 0x0067 }
        L_0x0067:
            if (r1 != 0) goto L_0x006a
            goto L_0x006d
        L_0x006a:
            r1.destroy()
        L_0x006d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.f0.a(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00dd, code lost:
        if (r9.length() == 0) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e2, code lost:
        return r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String a(android.content.Context r9) {
        /*
            r0 = 0
            java.lang.Class<com.pgl.ssdk.f0> r1 = com.pgl.ssdk.f0.class
            monitor-enter(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d5 }
            r2.<init>()     // Catch:{ all -> 0x00d5 }
            java.io.File r3 = r9.getFilesDir()     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = r3.getAbsolutePath()     // Catch:{ all -> 0x00d5 }
            r2.append(r3)     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = "/dic"
            r2.append(r3)     // Catch:{ all -> 0x00d5 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00d5 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x00d5 }
            r3.<init>(r2)     // Catch:{ all -> 0x00d5 }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x00d5 }
            if (r3 == 0) goto L_0x0050
            java.lang.String r3 = "chmod 777 "
            java.lang.String r4 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = r3.concat(r4)     // Catch:{ all -> 0x00d5 }
            a((java.lang.String) r3)     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = a((java.lang.String) r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r4 = "chmod 600 "
            java.lang.String r5 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r4 = r4.concat(r5)     // Catch:{ all -> 0x00d5 }
            a((java.lang.String) r4)     // Catch:{ all -> 0x00d5 }
            if (r3 == 0) goto L_0x0050
            int r4 = r3.length()     // Catch:{ all -> 0x00d5 }
            if (r4 <= 0) goto L_0x0050
            monitor-exit(r1)
            return r3
        L_0x0050:
            android.content.res.Resources r9 = r9.getResources()     // Catch:{ all -> 0x00d5 }
            android.content.res.AssetManager r9 = r9.getAssets()     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = "dic"
            java.io.InputStream r9 = r9.open(r3)     // Catch:{ all -> 0x00d5 }
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x00d5 }
            r3.<init>()     // Catch:{ all -> 0x00d5 }
            r4 = 4096(0x1000, float:5.74E-42)
            byte[] r5 = new byte[r4]     // Catch:{ all -> 0x00d5 }
        L_0x0067:
            int r6 = r9.read(r5, r0, r4)     // Catch:{ all -> 0x00d5 }
            r7 = -1
            if (r6 == r7) goto L_0x0083
            java.lang.String r7 = "dic"
            java.lang.String r8 = "UTF-8"
            java.nio.charset.Charset r8 = java.nio.charset.Charset.forName(r8)     // Catch:{ all -> 0x00d5 }
            byte[] r7 = r7.getBytes(r8)     // Catch:{ all -> 0x00d5 }
            a(r5, r6, r7)     // Catch:{ all -> 0x00d5 }
            r3.write(r5, r0, r6)     // Catch:{ all -> 0x00d5 }
            goto L_0x0067
        L_0x0081:
            r9 = move-exception
            goto L_0x00e3
        L_0x0083:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ all -> 0x00d5 }
            r9.<init>(r2)     // Catch:{ all -> 0x00d5 }
            byte[] r3 = r3.toByteArray()     // Catch:{ all -> 0x00d5 }
            r9.write(r3)     // Catch:{ all -> 0x00d5 }
            r9.close()     // Catch:{ all -> 0x00d5 }
            java.lang.String r9 = "chmod 777 "
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r9 = r9.concat(r3)     // Catch:{ all -> 0x00d5 }
            a((java.lang.String) r9)     // Catch:{ all -> 0x00d5 }
            java.lang.String r9 = a((java.lang.String) r2)     // Catch:{ all -> 0x00d5 }
            if (r9 == 0) goto L_0x00ab
            int r3 = r9.length()     // Catch:{ all -> 0x00d5 }
            if (r3 != 0) goto L_0x00c7
        L_0x00ab:
            java.io.RandomAccessFile r9 = new java.io.RandomAccessFile     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = "rw"
            r9.<init>(r2, r3)     // Catch:{ all -> 0x00d5 }
            r3 = 1
            byte[] r3 = new byte[r3]     // Catch:{ all -> 0x00d5 }
            r4 = 2
            r3[r0] = r4     // Catch:{ all -> 0x00d5 }
            r4 = 16
            r9.seek(r4)     // Catch:{ all -> 0x00d5 }
            r9.write(r3)     // Catch:{ all -> 0x00d5 }
            r9.close()     // Catch:{ all -> 0x00d5 }
            java.lang.String r9 = a((java.lang.String) r2)     // Catch:{ all -> 0x00d5 }
        L_0x00c7:
            java.lang.String r0 = "chmod 600 "
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r0 = r0.concat(r2)     // Catch:{ all -> 0x00d5 }
            a((java.lang.String) r0)     // Catch:{ all -> 0x00d5 }
            goto L_0x00d7
        L_0x00d5:
            java.lang.String r9 = "0[<!>]EXCEPTION[<!>]"
        L_0x00d7:
            if (r9 == 0) goto L_0x00df
            int r0 = r9.length()     // Catch:{ all -> 0x0081 }
            if (r0 != 0) goto L_0x00e1
        L_0x00df:
            java.lang.String r9 = "0[<!>]ERROR[<!>]"
        L_0x00e1:
            monitor-exit(r1)
            return r9
        L_0x00e3:
            monitor-exit(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.f0.a(android.content.Context):java.lang.String");
    }
}
