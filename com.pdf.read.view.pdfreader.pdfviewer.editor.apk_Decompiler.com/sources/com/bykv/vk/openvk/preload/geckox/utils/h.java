package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.Closeable;
import java.io.InputStream;
import java.util.Arrays;

public final class h {
    private static byte[] a = {80, 75, 3, 4};

    /* renamed from: b  reason: collision with root package name */
    private static byte[] f4054b = {80, 75, 5, 6};

    /* JADX WARNING: type inference failed for: r3v5, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.io.InputStream r6, java.lang.String r7, java.lang.String r8) throws java.lang.Exception {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x0101 }
            r1.<init>(r7)     // Catch:{ all -> 0x0101 }
            java.lang.String r7 = r1.getCanonicalPath()     // Catch:{ all -> 0x0101 }
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream     // Catch:{ all -> 0x0101 }
            r1.<init>(r6)     // Catch:{ all -> 0x0101 }
            r2 = 0
        L_0x0010:
            java.util.zip.ZipEntry r3 = r1.getNextEntry()     // Catch:{ all -> 0x0064 }
            if (r3 == 0) goto L_0x00d2
            java.lang.String r2 = r3.getName()     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = "__MACOSX/"
            boolean r4 = r2.startsWith(r4)     // Catch:{ all -> 0x0064 }
            if (r4 != 0) goto L_0x00cf
            java.lang.String r4 = ".DS_Store"
            boolean r4 = r2.equals(r4)     // Catch:{ all -> 0x0064 }
            if (r4 != 0) goto L_0x00cf
            java.lang.String r4 = "../"
            boolean r4 = r2.contains(r4)     // Catch:{ all -> 0x0064 }
            if (r4 == 0) goto L_0x0034
            goto L_0x00cf
        L_0x0034:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0064 }
            r4.<init>()     // Catch:{ all -> 0x0064 }
            r4.append(r8)     // Catch:{ all -> 0x0064 }
            java.lang.String r5 = java.io.File.separator     // Catch:{ all -> 0x0064 }
            r4.append(r5)     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0064 }
            boolean r4 = r2.startsWith(r4)     // Catch:{ all -> 0x0064 }
            if (r4 == 0) goto L_0x00bf
            boolean r3 = r3.isDirectory()     // Catch:{ all -> 0x0064 }
            if (r3 == 0) goto L_0x0084
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x0064 }
            r3.<init>(r7, r2)     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r3.getCanonicalPath()     // Catch:{ all -> 0x0064 }
            boolean r4 = r4.startsWith(r7)     // Catch:{ all -> 0x0064 }
            if (r4 == 0) goto L_0x0068
            r3.mkdirs()     // Catch:{ all -> 0x0064 }
            goto L_0x00cf
        L_0x0064:
            r6 = move-exception
            r0 = r1
            goto L_0x0102
        L_0x0068:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ all -> 0x0064 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0064 }
            java.lang.String r0 = "directory traversal, dir:"
            r7.<init>(r0)     // Catch:{ all -> 0x0064 }
            r7.append(r2)     // Catch:{ all -> 0x0064 }
            java.lang.String r0 = ", channel:"
            r7.append(r0)     // Catch:{ all -> 0x0064 }
            r7.append(r8)     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0064 }
            r6.<init>(r7)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x0084:
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x0064 }
            r3.<init>(r7, r2)     // Catch:{ all -> 0x0064 }
            java.lang.String r3 = r3.getCanonicalPath()     // Catch:{ all -> 0x0064 }
            boolean r4 = r3.startsWith(r7)     // Catch:{ all -> 0x0064 }
            if (r4 == 0) goto L_0x00b3
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x0064 }
            r2.<init>(r3)     // Catch:{ all -> 0x0064 }
            java.io.File r3 = r2.getParentFile()     // Catch:{ all -> 0x0064 }
            r3.mkdirs()     // Catch:{ all -> 0x0064 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x00ae }
            r3.<init>(r2)     // Catch:{ all -> 0x00ae }
            com.bykv.vk.openvk.preload.geckox.utils.b.a(r1, r3)     // Catch:{ all -> 0x00ab }
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r3)     // Catch:{ all -> 0x0064 }
            goto L_0x00cf
        L_0x00ab:
            r6 = move-exception
            r0 = r3
            goto L_0x00af
        L_0x00ae:
            r6 = move-exception
        L_0x00af:
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r0)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x00b3:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = "directory traversal, file name:"
            java.lang.String r7 = r7.concat(r2)     // Catch:{ all -> 0x0064 }
            r6.<init>(r7)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x00bf:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = "the zip package outermost folder is not named by channel channel:"
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = r7.concat(r8)     // Catch:{ all -> 0x0064 }
            r6.<init>(r7)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x00cf:
            r2 = 1
            goto L_0x0010
        L_0x00d2:
            if (r2 != 0) goto L_0x00fd
            r6.reset()     // Catch:{ all -> 0x0064 }
            boolean r6 = a(r6)     // Catch:{ all -> 0x0064 }
            if (r6 != 0) goto L_0x00ed
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = "not zip file  channel:"
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = r7.concat(r8)     // Catch:{ all -> 0x0064 }
            r6.<init>(r7)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x00ed:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = "unzip file: channel:"
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = r7.concat(r8)     // Catch:{ all -> 0x0064 }
            r6.<init>(r7)     // Catch:{ all -> 0x0064 }
            throw r6     // Catch:{ all -> 0x0064 }
        L_0x00fd:
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r1)
            return
        L_0x0101:
            r6 = move-exception
        L_0x0102:
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.utils.h.a(java.io.InputStream, java.lang.String, java.lang.String):void");
    }

    private static boolean a(InputStream inputStream) throws Exception {
        try {
            byte[] bArr = new byte[4];
            boolean z = false;
            if (inputStream.read(bArr, 0, 4) == 4) {
                if (Arrays.equals(a, bArr) || Arrays.equals(f4054b, bArr)) {
                    z = true;
                }
                return z;
            }
            CloseableUtils.close((Closeable) inputStream);
            return false;
        } finally {
            CloseableUtils.close((Closeable) inputStream);
        }
    }
}
