package com.bykv.vk.openvk.preload.geckox.a;

import com.bykv.vk.openvk.preload.falconx.a.a;
import com.bykv.vk.openvk.preload.geckox.utils.b;
import com.bykv.vk.openvk.preload.geckox.utils.f;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class c {
    public c(Field field) {
        a.a(field);
    }

    public static void a(final String str) {
        f.a().execute(new Runnable() {
            public final void run() {
                try {
                    c.c(str);
                } catch (Throwable th) {
                    com.bykv.vk.openvk.preload.geckox.utils.a.a((Throwable) new RuntimeException("delete old channel version failed，path：" + str, th));
                }
            }
        });
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:5|6|7|8|9|10|12|13|14) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x003e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(java.lang.String r4) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x004c }
            r0.<init>()     // Catch:{ all -> 0x004c }
            r0.append(r4)     // Catch:{ all -> 0x004c }
            java.lang.String r1 = java.io.File.separator     // Catch:{ all -> 0x004c }
            r0.append(r1)     // Catch:{ all -> 0x004c }
            java.lang.String r2 = "update.lock"
            r0.append(r2)     // Catch:{ all -> 0x004c }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x004c }
            com.bykv.vk.openvk.preload.geckox.g.a r0 = com.bykv.vk.openvk.preload.geckox.g.a.a(r0)     // Catch:{ all -> 0x004c }
            r2 = 1
            if (r0 != 0) goto L_0x001e
            return r2
        L_0x001e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0042 }
            r3.<init>()     // Catch:{ all -> 0x0042 }
            r3.append(r4)     // Catch:{ all -> 0x0042 }
            r3.append(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = "select.lock"
            r3.append(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0042 }
            com.bykv.vk.openvk.preload.geckox.g.b r1 = com.bykv.vk.openvk.preload.geckox.g.b.a(r1)     // Catch:{ all -> 0x0042 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x003e }
            r3.<init>(r4)     // Catch:{ all -> 0x003e }
            com.bykv.vk.openvk.preload.geckox.utils.b.c(r3)     // Catch:{ all -> 0x003e }
        L_0x003e:
            r1.a()     // Catch:{ all -> 0x0042 }
            goto L_0x0044
        L_0x0042:
            r4 = move-exception
            goto L_0x0048
        L_0x0044:
            r0.a()     // Catch:{ all -> 0x004c }
            return r2
        L_0x0048:
            r0.a()     // Catch:{ all -> 0x004c }
            throw r4     // Catch:{ all -> 0x004c }
        L_0x004c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.a.c.b(java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052 A[Catch:{ all -> 0x004d, all -> 0x008e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void c(java.lang.String r4) throws java.lang.Exception {
        /*
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r4)
            java.lang.String r1 = java.io.File.separator
            r0.append(r1)
            java.lang.String r2 = "update.lock"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.bykv.vk.openvk.preload.geckox.g.a r0 = com.bykv.vk.openvk.preload.geckox.g.a.a(r0)
            if (r0 == 0) goto L_0x009f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r2.<init>()     // Catch:{ all -> 0x008e }
            r2.append(r4)     // Catch:{ all -> 0x008e }
            r2.append(r1)     // Catch:{ all -> 0x008e }
            java.lang.String r1 = "select.lock"
            r2.append(r1)     // Catch:{ all -> 0x008e }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x008e }
            com.bykv.vk.openvk.preload.geckox.g.b r1 = com.bykv.vk.openvk.preload.geckox.g.b.a(r1)     // Catch:{ all -> 0x008e }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x004d }
            r2.<init>(r4)     // Catch:{ all -> 0x004d }
            com.bykv.vk.openvk.preload.geckox.a.c$2 r4 = new com.bykv.vk.openvk.preload.geckox.a.c$2     // Catch:{ all -> 0x004d }
            r4.<init>()     // Catch:{ all -> 0x004d }
            java.io.File[] r4 = r2.listFiles(r4)     // Catch:{ all -> 0x004d }
            if (r4 == 0) goto L_0x004f
            int r2 = r4.length     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x004f
            int r2 = r4.length     // Catch:{ all -> 0x004d }
            r3 = 1
            if (r2 != r3) goto L_0x0048
            goto L_0x004f
        L_0x0048:
            java.util.List r4 = a((java.io.File[]) r4)     // Catch:{ all -> 0x004d }
            goto L_0x0050
        L_0x004d:
            r4 = move-exception
            goto L_0x0097
        L_0x004f:
            r4 = 0
        L_0x0050:
            if (r4 == 0) goto L_0x0090
            boolean r2 = r4.isEmpty()     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x0059
            goto L_0x0090
        L_0x0059:
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x004d }
        L_0x005d:
            boolean r2 = r4.hasNext()     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x0087
            java.lang.Object r2 = r4.next()     // Catch:{ all -> 0x004d }
            java.io.File r2 = (java.io.File) r2     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r3.<init>()     // Catch:{ all -> 0x004d }
            java.lang.String r2 = r2.getAbsolutePath()     // Catch:{ all -> 0x004d }
            r3.append(r2)     // Catch:{ all -> 0x004d }
            java.lang.String r2 = java.io.File.separator     // Catch:{ all -> 0x004d }
            r3.append(r2)     // Catch:{ all -> 0x004d }
            java.lang.String r2 = "using.lock"
            r3.append(r2)     // Catch:{ all -> 0x004d }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x004d }
            com.bykv.vk.openvk.preload.geckox.g.c.c(r2)     // Catch:{ all -> 0x004d }
            goto L_0x005d
        L_0x0087:
            r1.a()     // Catch:{ all -> 0x008e }
            r0.a()
            return
        L_0x008e:
            r4 = move-exception
            goto L_0x009b
        L_0x0090:
            r1.a()     // Catch:{ all -> 0x008e }
            r0.a()
            return
        L_0x0097:
            r1.a()     // Catch:{ all -> 0x008e }
            throw r4     // Catch:{ all -> 0x008e }
        L_0x009b:
            r0.a()
            throw r4
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.a.c.c(java.lang.String):void");
    }

    private static List<File> a(File[] fileArr) {
        long j;
        File file;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = fileArr.length;
        File file2 = null;
        long j2 = -1;
        for (int i = 0; i < length; i++) {
            file = fileArr[i];
            String name = file.getName();
            if (name.endsWith("--updating")) {
                arrayList.add(file);
            } else if (name.endsWith("--pending-delete")) {
                a(file);
            } else {
                try {
                    long parseLong = Long.parseLong(name);
                    if (parseLong > j2) {
                        if (file2 != null) {
                            try {
                                arrayList2.add(file2);
                            } catch (Exception unused) {
                                j2 = parseLong;
                            }
                        }
                        file2 = file;
                        j2 = parseLong;
                    } else {
                        arrayList2.add(file);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File file3 = (File) it2.next();
            String name2 = file3.getName();
            int indexOf = name2.indexOf("--updating");
            if (indexOf == -1) {
                a(file3);
            } else {
                try {
                    j = Long.parseLong(name2.substring(0, indexOf));
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    j = -1;
                }
                if (j <= j2) {
                    a(file3);
                }
            }
        }
        return arrayList2;
        a(file);
    }

    private static void a(final File file) {
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new Runnable() {
            public final void run() {
                b.a(file);
            }
        });
    }
}
