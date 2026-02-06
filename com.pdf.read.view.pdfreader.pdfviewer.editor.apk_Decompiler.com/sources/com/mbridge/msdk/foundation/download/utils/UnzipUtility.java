package com.mbridge.msdk.foundation.download.utils;

public class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    private static final String TAG = "UnzipUtility";

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void extractFile(java.util.zip.ZipInputStream r4, java.lang.String r5) throws java.io.IOException {
        /*
            r3 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r5)
            java.io.File r5 = r0.getParentFile()
            boolean r5 = r5.exists()
            if (r5 != 0) goto L_0x0016
            java.io.File r5 = r0.getParentFile()
            r5.mkdirs()
        L_0x0016:
            r5 = 0
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch:{ IOException -> 0x003d }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x003d }
            r2.<init>(r0)     // Catch:{ IOException -> 0x003d }
            r1.<init>(r2)     // Catch:{ IOException -> 0x003d }
            r5 = 4096(0x1000, float:5.74E-42)
            byte[] r5 = new byte[r5]     // Catch:{ IOException -> 0x0033, all -> 0x0031 }
        L_0x0025:
            int r0 = r4.read(r5)     // Catch:{ IOException -> 0x0033, all -> 0x0031 }
            r2 = -1
            if (r0 == r2) goto L_0x0035
            r2 = 0
            r1.write(r5, r2, r0)     // Catch:{ IOException -> 0x0033, all -> 0x0031 }
            goto L_0x0025
        L_0x0031:
            r4 = move-exception
            goto L_0x0045
        L_0x0033:
            r4 = move-exception
            goto L_0x0039
        L_0x0035:
            r1.close()
            return
        L_0x0039:
            r5 = r1
            goto L_0x003e
        L_0x003b:
            r4 = move-exception
            goto L_0x0044
        L_0x003d:
            r4 = move-exception
        L_0x003e:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x003b }
            r0.<init>(r4)     // Catch:{ all -> 0x003b }
            throw r0     // Catch:{ all -> 0x003b }
        L_0x0044:
            r1 = r5
        L_0x0045:
            if (r1 == 0) goto L_0x004a
            r1.close()
        L_0x004a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.utils.UnzipUtility.extractFile(java.util.zip.ZipInputStream, java.lang.String):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.io.FileOutputStream} */
    /* JADX WARNING: type inference failed for: r9v0, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r9v1 */
    /* JADX WARNING: type inference failed for: r9v2, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r9v3 */
    /* JADX WARNING: type inference failed for: r6v1, types: [java.io.FileOutputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        r14.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0166, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0167, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(TAG, r14.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0174, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0175, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(TAG, r14.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:?, code lost:
        r14.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x018b, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x018c, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(TAG, r14.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0199, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x019a, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(TAG, r14.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:?, code lost:
        return 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:?, code lost:
        return 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:?, code lost:
        return 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x008f, code lost:
        r15 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0090, code lost:
        r0 = r15;
        r15 = r14;
        r14 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00bb, code lost:
        r15 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00bc, code lost:
        r0 = r15;
        r15 = r14;
        r14 = r6;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0162 A[SYNTHETIC, Splitter:B:115:0x0162] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0170 A[SYNTHETIC, Splitter:B:120:0x0170] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0187 A[SYNTHETIC, Splitter:B:128:0x0187] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0195 A[SYNTHETIC, Splitter:B:133:0x0195] */
    /* JADX WARNING: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008f A[ExcHandler: all (r15v17 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:13:0x0031] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int unzip(java.lang.String r14, java.lang.String r15) throws java.io.IOException {
        /*
            r13 = this;
            java.lang.String r0 = "../"
            java.lang.String r1 = ".."
            java.lang.String r2 = "UnzipUtility"
            r3 = -1
            if (r14 == 0) goto L_0x01a2
            if (r15 != 0) goto L_0x000d
            goto L_0x01a2
        L_0x000d:
            java.lang.String r4 = "/"
            boolean r5 = r15.endsWith(r4)
            if (r5 != 0) goto L_0x0019
            java.lang.String r15 = r15.concat(r4)
        L_0x0019:
            java.io.File r4 = new java.io.File
            r4.<init>(r14)
            boolean r14 = r4.exists()
            if (r14 != 0) goto L_0x0026
            r14 = 1
            return r14
        L_0x0026:
            r14 = 0
            java.util.zip.ZipFile r5 = new java.util.zip.ZipFile     // Catch:{ IOException -> 0x0153, all -> 0x014f }
            r5.<init>(r4)     // Catch:{ IOException -> 0x0153, all -> 0x014f }
            java.util.Enumeration r4 = r5.entries()     // Catch:{ IOException -> 0x0153, all -> 0x014f }
            r6 = r14
        L_0x0031:
            boolean r7 = r4.hasMoreElements()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r8 = 0
            if (r7 == 0) goto L_0x012f
            java.lang.Object r7 = r4.nextElement()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            java.util.zip.ZipEntry r7 = (java.util.zip.ZipEntry) r7     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r9 = 2
            if (r7 != 0) goto L_0x005e
            if (r14 == 0) goto L_0x004f
            r14.close()     // Catch:{ IOException -> 0x0047 }
            goto L_0x004f
        L_0x0047:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x004f:
            if (r6 == 0) goto L_0x005d
            r6.close()     // Catch:{ IOException -> 0x0055 }
            goto L_0x005d
        L_0x0055:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x005d:
            return r9
        L_0x005e:
            java.lang.String r10 = r7.getName()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            boolean r11 = android.text.TextUtils.isEmpty(r10)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r11 != 0) goto L_0x0112
            boolean r11 = r10.startsWith(r1)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r11 != 0) goto L_0x0112
            boolean r11 = r10.startsWith(r0)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r11 == 0) goto L_0x0076
            goto L_0x0112
        L_0x0076:
            java.io.File r11 = new java.io.File     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r12.<init>()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r12.append(r15)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r12.append(r10)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            java.lang.String r10 = r12.toString()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r11.<init>(r10)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            java.lang.String r10 = r11.getCanonicalPath()     // Catch:{ IOException -> 0x0095, all -> 0x008f }
            goto L_0x0097
        L_0x008f:
            r15 = move-exception
            r0 = r15
            r15 = r14
            r14 = r6
            goto L_0x0182
        L_0x0095:
            java.lang.String r10 = ""
        L_0x0097:
            boolean r12 = android.text.TextUtils.isEmpty(r10)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r12 != 0) goto L_0x00f5
            boolean r12 = r10.startsWith(r15)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r12 == 0) goto L_0x00f5
            boolean r12 = r10.startsWith(r1)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r12 != 0) goto L_0x00f5
            boolean r10 = r10.startsWith(r0)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r10 == 0) goto L_0x00b0
            goto L_0x00f5
        L_0x00b0:
            boolean r9 = r7.isDirectory()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r9 == 0) goto L_0x00c1
            r11.mkdirs()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            goto L_0x0031
        L_0x00bb:
            r15 = move-exception
            r0 = r15
            r15 = r14
            r14 = r6
            goto L_0x0156
        L_0x00c1:
            java.io.File r9 = r11.getParentFile()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            boolean r9 = r9.exists()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r9 != 0) goto L_0x00d2
            java.io.File r9 = r11.getParentFile()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r9.mkdirs()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
        L_0x00d2:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            r9.<init>(r11)     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            java.io.InputStream r14 = r5.getInputStream(r7)     // Catch:{ IOException -> 0x00ef, all -> 0x00ec }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r6]     // Catch:{ IOException -> 0x00ef, all -> 0x00ec }
        L_0x00df:
            int r10 = r14.read(r7, r8, r6)     // Catch:{ IOException -> 0x00ef, all -> 0x00ec }
            if (r10 == r3) goto L_0x00f2
            r9.write(r7, r8, r10)     // Catch:{ IOException -> 0x00ef, all -> 0x00ec }
            r9.flush()     // Catch:{ IOException -> 0x00ef, all -> 0x00ec }
            goto L_0x00df
        L_0x00ec:
            r15 = move-exception
            goto L_0x0185
        L_0x00ef:
            r15 = move-exception
            goto L_0x0159
        L_0x00f2:
            r6 = r9
            goto L_0x0031
        L_0x00f5:
            if (r14 == 0) goto L_0x0103
            r14.close()     // Catch:{ IOException -> 0x00fb }
            goto L_0x0103
        L_0x00fb:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x0103:
            if (r6 == 0) goto L_0x0111
            r6.close()     // Catch:{ IOException -> 0x0109 }
            goto L_0x0111
        L_0x0109:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x0111:
            return r9
        L_0x0112:
            if (r14 == 0) goto L_0x0120
            r14.close()     // Catch:{ IOException -> 0x0118 }
            goto L_0x0120
        L_0x0118:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x0120:
            if (r6 == 0) goto L_0x012e
            r6.close()     // Catch:{ IOException -> 0x0126 }
            goto L_0x012e
        L_0x0126:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x012e:
            return r9
        L_0x012f:
            r5.close()     // Catch:{ IOException -> 0x00bb, all -> 0x008f }
            if (r14 == 0) goto L_0x0140
            r14.close()     // Catch:{ IOException -> 0x0138 }
            goto L_0x0140
        L_0x0138:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x0140:
            if (r6 == 0) goto L_0x014e
            r6.close()     // Catch:{ IOException -> 0x0146 }
            goto L_0x014e
        L_0x0146:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x014e:
            return r8
        L_0x014f:
            r15 = move-exception
            r0 = r15
            r15 = r14
            goto L_0x0182
        L_0x0153:
            r15 = move-exception
            r0 = r15
            r15 = r14
        L_0x0156:
            r9 = r14
            r14 = r15
            r15 = r0
        L_0x0159:
            java.lang.String r15 = r15.getMessage()     // Catch:{ all -> 0x017e }
            com.mbridge.msdk.foundation.tools.o0.b(r2, r15)     // Catch:{ all -> 0x017e }
            if (r14 == 0) goto L_0x016e
            r14.close()     // Catch:{ IOException -> 0x0166 }
            goto L_0x016e
        L_0x0166:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x016e:
            if (r9 == 0) goto L_0x017c
            r9.close()     // Catch:{ IOException -> 0x0174 }
            goto L_0x017c
        L_0x0174:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x017c:
            r14 = 3
            return r14
        L_0x017e:
            r15 = move-exception
            r0 = r15
            r15 = r14
            r14 = r9
        L_0x0182:
            r9 = r14
            r14 = r15
            r15 = r0
        L_0x0185:
            if (r14 == 0) goto L_0x0193
            r14.close()     // Catch:{ IOException -> 0x018b }
            goto L_0x0193
        L_0x018b:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x0193:
            if (r9 == 0) goto L_0x01a1
            r9.close()     // Catch:{ IOException -> 0x0199 }
            goto L_0x01a1
        L_0x0199:
            r14 = move-exception
            java.lang.String r14 = r14.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r14)
        L_0x01a1:
            throw r15
        L_0x01a2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.utils.UnzipUtility.unzip(java.lang.String, java.lang.String):int");
    }
}
