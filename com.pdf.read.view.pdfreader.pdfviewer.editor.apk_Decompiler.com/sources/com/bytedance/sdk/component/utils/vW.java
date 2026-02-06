package com.bytedance.sdk.component.utils;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class vW {
    public static List<File> Is(String str, String str2) throws IOException {
        return Is(str, str2, (String) null);
    }

    private static boolean vDE(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!Is(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static List<File> Is(String str, String str2, String str3) throws IOException {
        return Is(Is(str), Is(str2), str3);
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:7:0x001b=Splitter:B:7:0x001b, B:18:0x003e=Splitter:B:18:0x003e} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<java.io.File> Is(java.io.File r6, java.io.File r7, java.lang.String r8) throws java.io.IOException {
        /*
            if (r6 == 0) goto L_0x006d
            if (r7 != 0) goto L_0x0005
            goto L_0x006d
        L_0x0005:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile
            r1.<init>(r6)
            java.util.Enumeration r6 = r1.entries()
            boolean r2 = vDE((java.lang.String) r8)     // Catch:{ all -> 0x003c }
            java.lang.String r3 = "../"
            if (r2 == 0) goto L_0x003e
        L_0x001b:
            boolean r8 = r6.hasMoreElements()     // Catch:{ all -> 0x003c }
            if (r8 == 0) goto L_0x0065
            java.lang.Object r8 = r6.nextElement()     // Catch:{ all -> 0x003c }
            java.util.zip.ZipEntry r8 = (java.util.zip.ZipEntry) r8     // Catch:{ all -> 0x003c }
            java.lang.String r2 = r8.getName()     // Catch:{ all -> 0x003c }
            boolean r4 = r2.contains(r3)     // Catch:{ all -> 0x003c }
            if (r4 == 0) goto L_0x0032
            goto L_0x001b
        L_0x0032:
            boolean r8 = Is(r7, r0, r1, r8, r2)     // Catch:{ all -> 0x003c }
            if (r8 != 0) goto L_0x001b
            r1.close()
            return r0
        L_0x003c:
            r6 = move-exception
            goto L_0x0069
        L_0x003e:
            boolean r2 = r6.hasMoreElements()     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x0065
            java.lang.Object r2 = r6.nextElement()     // Catch:{ all -> 0x003c }
            java.util.zip.ZipEntry r2 = (java.util.zip.ZipEntry) r2     // Catch:{ all -> 0x003c }
            java.lang.String r4 = r2.getName()     // Catch:{ all -> 0x003c }
            boolean r5 = r4.contains(r3)     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x0055
            goto L_0x003e
        L_0x0055:
            boolean r5 = r4.contains(r8)     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x003e
            boolean r2 = Is(r7, r0, r1, r2, r4)     // Catch:{ all -> 0x003c }
            if (r2 != 0) goto L_0x003e
            r1.close()
            return r0
        L_0x0065:
            r1.close()
            return r0
        L_0x0069:
            r1.close()
            throw r6
        L_0x006d:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.vW.Is(java.io.File, java.io.File, java.lang.String):java.util.List");
    }

    private static boolean vDE(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean Is(java.io.File r2, java.util.List<java.io.File> r3, java.util.zip.ZipFile r4, java.util.zip.ZipEntry r5, java.lang.String r6) throws java.io.IOException {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r6)
            r3.add(r0)
            boolean r2 = r5.isDirectory()
            if (r2 == 0) goto L_0x0013
            boolean r2 = Is((java.io.File) r0)
            return r2
        L_0x0013:
            boolean r2 = vDE((java.io.File) r0)
            r3 = 0
            if (r2 != 0) goto L_0x001b
            return r3
        L_0x001b:
            r2 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ all -> 0x0053 }
            r6.<init>(r0)     // Catch:{ all -> 0x0053 }
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch:{ all -> 0x004f }
            java.io.InputStream r4 = r4.getInputStream(r5)     // Catch:{ all -> 0x004f }
            r0.<init>(r4)     // Catch:{ all -> 0x004f }
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x004b }
            r4.<init>(r6)     // Catch:{ all -> 0x004b }
            r2 = 8192(0x2000, float:1.14794E-41)
            byte[] r2 = new byte[r2]     // Catch:{ all -> 0x003e }
        L_0x0033:
            int r5 = r0.read(r2)     // Catch:{ all -> 0x003e }
            r1 = -1
            if (r5 == r1) goto L_0x0040
            r4.write(r2, r3, r5)     // Catch:{ all -> 0x003e }
            goto L_0x0033
        L_0x003e:
            r2 = move-exception
            goto L_0x0058
        L_0x0040:
            r0.close()
            r4.close()
            r6.close()
            r2 = 1
            return r2
        L_0x004b:
            r3 = move-exception
            r4 = r2
        L_0x004d:
            r2 = r3
            goto L_0x0058
        L_0x004f:
            r3 = move-exception
            r4 = r2
            r0 = r4
            goto L_0x004d
        L_0x0053:
            r3 = move-exception
            r4 = r2
            r6 = r4
            r0 = r6
            goto L_0x004d
        L_0x0058:
            if (r0 == 0) goto L_0x005d
            r0.close()
        L_0x005d:
            if (r4 == 0) goto L_0x0062
            r4.close()
        L_0x0062:
            if (r6 == 0) goto L_0x0067
            r6.close()
        L_0x0067:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.vW.Is(java.io.File, java.util.List, java.util.zip.ZipFile, java.util.zip.ZipEntry, java.lang.String):boolean");
    }

    private static boolean Is(File file) {
        if (file != null) {
            return file.exists() ? file.isDirectory() : file.mkdirs();
        }
        return false;
    }

    private static File Is(String str) {
        if (vDE(str)) {
            return null;
        }
        return new File(str);
    }
}
