package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public final class b {
    public static boolean a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        Integer valueOf = Integer.valueOf(Process.myPid());
        String thread = Thread.currentThread().toString();
        GeckoLogger.d("gecko-debug-tag", "delete file，pid:", valueOf, ", thread:", thread, ", file:" + file.getAbsolutePath());
        return d(file);
    }

    public static List<File> b(File file) {
        File[] listFiles;
        if (!file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return null;
        }
        List<File> asList = Arrays.asList(listFiles);
        final HashMap hashMap = new HashMap();
        for (File next : asList) {
            hashMap.put(next, Long.valueOf(next.lastModified()));
        }
        Collections.sort(asList, new Comparator<File>() {
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                File file = (File) obj;
                File file2 = (File) obj2;
                if (file == null && file2 == null) {
                    return 0;
                }
                if (file == null) {
                    return 1;
                }
                if (file2 == null) {
                    return -1;
                }
                return Long.compare(((Long) hashMap.get(file)).longValue(), ((Long) hashMap.get(file2)).longValue());
            }
        });
        return asList;
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            for (String file2 : list) {
                if (!c(new File(file, file2))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private static boolean d(File file) {
        boolean z;
        File[] listFiles;
        if (file == null || !file.exists()) {
            return true;
        }
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null) {
            z = true;
        } else {
            z = true;
            for (File d : listFiles) {
                z = z && d(d);
            }
        }
        return z && file.delete();
    }

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = bufferedInputStream.read(bArr);
            if (read != -1) {
                bufferedOutputStream.write(bArr, 0, read);
            } else {
                bufferedOutputStream.flush();
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x002a A[SYNTHETIC, Splitter:B:20:0x002a] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x002f A[SYNTHETIC, Splitter:B:24:0x002f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.io.InputStream r4) {
        /*
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0027 }
            r1.<init>()     // Catch:{ all -> 0x0027 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0027 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ all -> 0x0027 }
            r3.<init>(r4)     // Catch:{ all -> 0x0027 }
            r2.<init>(r3)     // Catch:{ all -> 0x0027 }
        L_0x0010:
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0028 }
            if (r3 == 0) goto L_0x001a
            r1.append(r3)     // Catch:{ all -> 0x0028 }
            goto L_0x0010
        L_0x001a:
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0028 }
            r2.close()     // Catch:{ all -> 0x0021 }
        L_0x0021:
            if (r4 == 0) goto L_0x0026
            r4.close()     // Catch:{ all -> 0x0026 }
        L_0x0026:
            return r0
        L_0x0027:
            r2 = r0
        L_0x0028:
            if (r2 == 0) goto L_0x002d
            r2.close()     // Catch:{ all -> 0x002d }
        L_0x002d:
            if (r4 == 0) goto L_0x0032
            r4.close()     // Catch:{ all -> 0x0032 }
        L_0x0032:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.utils.b.a(java.io.InputStream):java.lang.String");
    }
}
