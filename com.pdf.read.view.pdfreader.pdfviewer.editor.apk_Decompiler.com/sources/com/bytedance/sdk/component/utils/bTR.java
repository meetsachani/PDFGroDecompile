package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class bTR {

    /* renamed from: com.bytedance.sdk.component.utils.bTR$1  reason: invalid class name */
    public static class AnonymousClass1 implements Comparator<File> {
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            throw null;
        }
    }

    public static final class Is implements Comparator<File> {
        private Is() {
        }

        private int Is(long j, long j2) {
            int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i < 0) {
                return -1;
            }
            return i == 0 ? 0 : 1;
        }

        public /* synthetic */ Is(AnonymousClass1 r1) {
            this();
        }

        /* renamed from: Is */
        public int compare(File file, File file2) {
            return Is(file.lastModified(), file2.lastModified());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0044, code lost:
        if (r4 != null) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] EM(java.io.File r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x0047
            boolean r1 = r7.isFile()
            if (r1 == 0) goto L_0x0047
            boolean r1 = r7.exists()
            if (r1 == 0) goto L_0x0047
            boolean r1 = r7.canRead()
            if (r1 == 0) goto L_0x0047
            long r1 = r7.length()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0047
            long r1 = r7.length()     // Catch:{ all -> 0x0043 }
            java.lang.Long r3 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0043 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ all -> 0x0043 }
            r4.<init>(r7)     // Catch:{ all -> 0x0043 }
            int r7 = r3.intValue()     // Catch:{ all -> 0x0044 }
            byte[] r7 = new byte[r7]     // Catch:{ all -> 0x0044 }
            int r3 = r4.read(r7)     // Catch:{ all -> 0x0044 }
            long r5 = (long) r3
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x003f
            r4.close()     // Catch:{ all -> 0x003e }
        L_0x003e:
            return r7
        L_0x003f:
            r4.close()     // Catch:{ all -> 0x0047 }
            goto L_0x0047
        L_0x0043:
            r4 = r0
        L_0x0044:
            if (r4 == 0) goto L_0x0047
            goto L_0x003f
        L_0x0047:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.bTR.EM(java.io.File):byte[]");
    }

    public static void Eq(File file) {
        if (file != null && file.exists()) {
            if (file.isFile()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            } else {
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            Eq(file2);
                        } else {
                            try {
                                file2.delete();
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                }
                try {
                    file.delete();
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public static File Is(Context context, boolean z, String str, String str2) {
        String vDE = vDE(context);
        if (z) {
            str = Is(context) + "-" + str;
        }
        if (vDE != null) {
            String str3 = File.separator;
            if (!vDE.endsWith(str3)) {
                vDE = C2371HISPj7KHQ7.OyIbF7L6XB(vDE, str3);
            }
        }
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(vDE, str);
        File file = new File(OyIbF7L6XB);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(OyIbF7L6XB, str2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void eV(java.io.File r5) throws java.io.IOException {
        /*
            long r0 = r5.length()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x000e
            rJU(r5)
            return
        L_0x000e:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = "rwd"
            r2.<init>(r5, r3)     // Catch:{ all -> 0x0029 }
            r3 = 1
            long r0 = r0 - r3
            r2.seek(r0)     // Catch:{ all -> 0x002a }
            byte r5 = r2.readByte()     // Catch:{ all -> 0x002a }
            r2.seek(r0)     // Catch:{ all -> 0x002a }
            r2.write(r5)     // Catch:{ all -> 0x002a }
            r2.close()
            return
        L_0x0029:
            r2 = 0
        L_0x002a:
            if (r2 == 0) goto L_0x002f
            r2.close()
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.bTR.eV(java.io.File):void");
    }

    private static void rJU(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file ".concat(String.valueOf(file)));
        }
    }

    private static String vDE(Context context) {
        File cacheDir;
        if (context == null || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        return cacheDir.getPath();
    }

    public static void vDE(File file) throws IOException {
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(currentTimeMillis)) {
                eV(file);
                if (file.lastModified() < currentTimeMillis) {
                    new Date(file.lastModified()).toString();
                    file.getAbsolutePath();
                }
            }
        }
    }

    public static File Is(Context context, boolean z, String str) {
        String absolutePath = context.getCacheDir().getAbsolutePath();
        if (z) {
            str = Is(context) + "-" + str;
        }
        if (absolutePath != null) {
            String str2 = File.separator;
            if (!absolutePath.endsWith(str2)) {
                absolutePath = C2371HISPj7KHQ7.OyIbF7L6XB(absolutePath, str2);
            }
        }
        File file = new File(C2371HISPj7KHQ7.OyIbF7L6XB(absolutePath, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static List<File> Is(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new Is((AnonymousClass1) null));
        return asList;
    }

    public static String Is(Context context) {
        String Is2 = HO.Is(context);
        return (TextUtils.isEmpty(Is2) || !Is2.contains(":")) ? Is2 : Is2.replace(":", "-");
    }
}
