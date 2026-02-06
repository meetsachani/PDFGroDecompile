package com.bytedance.sdk.component.eV.EM.Eq.Is.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bTR;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is {
    private int Is;
    private File vDE;

    private Is(int i, File file) {
        this.Is = i;
        this.vDE = file;
    }

    private static void EM(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private void Eq(File file) {
        if (file != null) {
            try {
                bTR.vDE(file);
            } catch (Throwable unused) {
            }
        }
    }

    public static Is Is(int i, File file) {
        try {
            Is is = new Is(i, file);
            if (file != null) {
                file.mkdirs();
            }
            return is;
        } catch (Throwable unused) {
            return null;
        }
    }

    private List<File> vDE(File file) {
        List<File> Is2 = Is(file);
        if (Is2 == null || Is2.isEmpty()) {
            return null;
        }
        final HashMap hashMap = new HashMap();
        for (File next : Is2) {
            hashMap.put(next, Long.valueOf(next.lastModified()));
        }
        Collections.sort(Is2, new Comparator<File>() {
            /* renamed from: Is */
            public int compare(File file, File file2) {
                if (file == null && file2 == null) {
                    return 0;
                }
                if (file == null) {
                    return 1;
                }
                if (file2 == null) {
                    return -1;
                }
                return Long.compare(((Long) hashMap.get(file2)).longValue(), ((Long) hashMap.get(file)).longValue());
            }
        });
        return Is2;
    }

    private File Eq(String str) {
        return new File(this.vDE, C2371HISPj7KHQ7.OyIbF7L6XB(str, ".temp"));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0017, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0018, code lost:
        r0 = null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0019 */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[ExcHandler: all (unused java.lang.Throwable), SYNTHETIC, Splitter:B:9:0x000c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.io.InputStream Is(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.Is     // Catch:{ all -> 0x001e }
            r1 = 0
            if (r0 > 0) goto L_0x0008
            monitor-exit(r2)
            return r1
        L_0x0008:
            java.io.File r3 = r2.vDE((java.lang.String) r3)     // Catch:{ all -> 0x001e }
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0018, all -> 0x0016 }
            r0.<init>(r3)     // Catch:{ FileNotFoundException -> 0x0018, all -> 0x0016 }
            r2.Eq((java.io.File) r3)     // Catch:{ FileNotFoundException -> 0x0019, all -> 0x0016 }
            monitor-exit(r2)
            return r0
        L_0x0016:
            monitor-exit(r2)
            return r1
        L_0x0018:
            r0 = r1
        L_0x0019:
            com.bytedance.sdk.component.utils.nO.Is(r0)     // Catch:{ all -> 0x001e }
            monitor-exit(r2)
            return r1
        L_0x001e:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is.Is(java.lang.String):java.io.InputStream");
    }

    private File vDE(String str) {
        return new File(this.vDE, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006d, code lost:
        r7.mkdirs();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00a9, code lost:
        return false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:28:0x004e, B:36:0x0069] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x004e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x0069 */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x006d A[Catch:{ all -> 0x0071 }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:41:0x0073=Splitter:B:41:0x0073, B:15:0x002c=Splitter:B:15:0x002c, B:28:0x004e=Splitter:B:28:0x004e} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean Is(java.lang.String r7, byte[] r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.Is     // Catch:{ all -> 0x0046 }
            r1 = 0
            if (r0 <= 0) goto L_0x00a8
            if (r7 == 0) goto L_0x00a8
            if (r8 != 0) goto L_0x000c
            goto L_0x00a8
        L_0x000c:
            java.io.File r0 = r6.Eq((java.lang.String) r7)     // Catch:{ all -> 0x0046 }
            r2 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0069, all -> 0x004e }
            r5.<init>(r0)     // Catch:{ FileNotFoundException -> 0x0069, all -> 0x004e }
            r5.write(r8)     // Catch:{ FileNotFoundException -> 0x004c, all -> 0x004a }
            boolean r8 = r0.exists()     // Catch:{ FileNotFoundException -> 0x004c, all -> 0x004a }
            r4 = 1
            if (r8 == 0) goto L_0x002c
            java.io.File r7 = r6.vDE((java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x004c, all -> 0x004a }
            r6.Is(r0, r7, r4)     // Catch:{ FileNotFoundException -> 0x004c, all -> 0x004a }
        L_0x002c:
            com.bytedance.sdk.component.utils.nO.Is(r5)     // Catch:{ all -> 0x0046 }
            java.io.File r7 = r6.vDE     // Catch:{ all -> 0x0046 }
            java.util.List r7 = r6.Is((java.io.File) r7)     // Catch:{ all -> 0x0046 }
            if (r7 == 0) goto L_0x0048
            int r7 = r7.size()     // Catch:{ all -> 0x0046 }
            int r8 = r6.Is     // Catch:{ all -> 0x0046 }
            if (r7 <= r8) goto L_0x0048
            double r7 = (double) r8     // Catch:{ all -> 0x0046 }
            double r7 = r7 * r2
            int r7 = (int) r7     // Catch:{ all -> 0x0046 }
            r6.Is((int) r7)     // Catch:{ all -> 0x0046 }
            goto L_0x0048
        L_0x0046:
            r7 = move-exception
            goto L_0x00aa
        L_0x0048:
            monitor-exit(r6)
            return r4
        L_0x004a:
            r4 = r5
            goto L_0x004e
        L_0x004c:
            r4 = r5
            goto L_0x0069
        L_0x004e:
            com.bytedance.sdk.component.utils.nO.Is(r4)     // Catch:{ all -> 0x0046 }
            java.io.File r7 = r6.vDE     // Catch:{ all -> 0x0046 }
            java.util.List r7 = r6.Is((java.io.File) r7)     // Catch:{ all -> 0x0046 }
            if (r7 == 0) goto L_0x0067
            int r7 = r7.size()     // Catch:{ all -> 0x0046 }
            int r8 = r6.Is     // Catch:{ all -> 0x0046 }
            if (r7 <= r8) goto L_0x0067
            double r7 = (double) r8     // Catch:{ all -> 0x0046 }
            double r7 = r7 * r2
            int r7 = (int) r7     // Catch:{ all -> 0x0046 }
            r6.Is((int) r7)     // Catch:{ all -> 0x0046 }
        L_0x0067:
            monitor-exit(r6)
            return r1
        L_0x0069:
            java.io.File r7 = r6.vDE     // Catch:{ all -> 0x0071 }
            if (r7 == 0) goto L_0x0073
            r7.mkdirs()     // Catch:{ all -> 0x0071 }
            goto L_0x0073
        L_0x0071:
            r7 = move-exception
            goto L_0x008e
        L_0x0073:
            com.bytedance.sdk.component.utils.nO.Is(r4)     // Catch:{ all -> 0x0046 }
            java.io.File r7 = r6.vDE     // Catch:{ all -> 0x0046 }
            java.util.List r7 = r6.Is((java.io.File) r7)     // Catch:{ all -> 0x0046 }
            if (r7 == 0) goto L_0x008c
            int r7 = r7.size()     // Catch:{ all -> 0x0046 }
            int r8 = r6.Is     // Catch:{ all -> 0x0046 }
            if (r7 <= r8) goto L_0x008c
            double r7 = (double) r8     // Catch:{ all -> 0x0046 }
            double r7 = r7 * r2
            int r7 = (int) r7     // Catch:{ all -> 0x0046 }
            r6.Is((int) r7)     // Catch:{ all -> 0x0046 }
        L_0x008c:
            monitor-exit(r6)
            return r1
        L_0x008e:
            com.bytedance.sdk.component.utils.nO.Is(r4)     // Catch:{ all -> 0x0046 }
            java.io.File r8 = r6.vDE     // Catch:{ all -> 0x0046 }
            java.util.List r8 = r6.Is((java.io.File) r8)     // Catch:{ all -> 0x0046 }
            if (r8 == 0) goto L_0x00a7
            int r8 = r8.size()     // Catch:{ all -> 0x0046 }
            int r0 = r6.Is     // Catch:{ all -> 0x0046 }
            if (r8 <= r0) goto L_0x00a7
            double r0 = (double) r0     // Catch:{ all -> 0x0046 }
            double r0 = r0 * r2
            int r8 = (int) r0     // Catch:{ all -> 0x0046 }
            r6.Is((int) r8)     // Catch:{ all -> 0x0046 }
        L_0x00a7:
            throw r7     // Catch:{ all -> 0x0046 }
        L_0x00a8:
            monitor-exit(r6)
            return r1
        L_0x00aa:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is.Is(java.lang.String, byte[]):boolean");
    }

    private List<File> Is(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        File[] listFiles = file.listFiles();
                        if (listFiles != null) {
                            if (listFiles.length != 0) {
                                List<File> asList = Arrays.asList(listFiles);
                                ArrayList arrayList = new ArrayList();
                                for (File file2 : asList) {
                                    if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && !file2.getName().endsWith(".temp")) {
                                        arrayList.add(file2);
                                    }
                                }
                                return arrayList;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Is(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.Is     // Catch:{ all -> 0x0031 }
            if (r4 <= r0) goto L_0x0007
            monitor-exit(r3)
            return
        L_0x0007:
            java.io.File r0 = r3.vDE     // Catch:{ all -> 0x0031 }
            java.util.List r0 = r3.vDE((java.io.File) r0)     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x002f
            int r1 = r0.size()     // Catch:{ all -> 0x0031 }
            if (r1 <= r4) goto L_0x002f
        L_0x0015:
            int r1 = r0.size()     // Catch:{ all -> 0x0031 }
            if (r4 >= r1) goto L_0x002f
            java.lang.Object r1 = r0.get(r4)     // Catch:{ all -> 0x0031 }
            java.io.File r1 = (java.io.File) r1     // Catch:{ all -> 0x0031 }
            if (r1 == 0) goto L_0x002c
            boolean r2 = r1.exists()     // Catch:{ all -> 0x0031 }
            if (r2 == 0) goto L_0x002c
            r1.delete()     // Catch:{ all -> 0x0031 }
        L_0x002c:
            int r4 = r4 + 1
            goto L_0x0015
        L_0x002f:
            monitor-exit(r3)
            return
        L_0x0031:
            monitor-exit(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is.Is(int):void");
    }

    private void Is(File file, File file2, boolean z) throws IOException {
        if (z) {
            EM(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
