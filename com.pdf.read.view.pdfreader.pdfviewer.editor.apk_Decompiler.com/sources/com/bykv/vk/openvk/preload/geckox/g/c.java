package com.bykv.vk.openvk.preload.geckox.g;

import android.os.Process;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public final class c {
    private static final Map<String, Pair<FileLock, AtomicLong>> a = new HashMap();

    public static void a(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = a;
        synchronized (map) {
            try {
                Pair pair = map.get(str);
                if (pair == null) {
                    Pair pair2 = new Pair(FileLock.a(str, Process.myPid()), new AtomicLong(0));
                    map.put(str, pair2);
                    pair = pair2;
                }
                ((AtomicLong) pair.second).incrementAndGet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = a;
        synchronized (map) {
            try {
                Pair pair = map.get(str);
                if (pair != null) {
                    int i = (((AtomicLong) pair.second).decrementAndGet() > 0 ? 1 : (((AtomicLong) pair.second).decrementAndGet() == 0 ? 0 : -1));
                    if (i < 0) {
                        throw new RuntimeException("using.lock count illegal");
                    } else if (i == 0) {
                        ((FileLock) pair.first).a();
                        map.remove(str);
                    }
                } else {
                    throw new RuntimeException("using.lock illegal state");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(java.lang.String r6) throws java.lang.Exception {
        /*
            java.util.Map<java.lang.String, android.util.Pair<com.bykv.vk.openvk.preload.geckox.utils.FileLock, java.util.concurrent.atomic.AtomicLong>> r0 = a
            monitor-enter(r0)
            com.bykv.vk.openvk.preload.geckox.utils.FileLock r1 = com.bykv.vk.openvk.preload.geckox.utils.FileLock.b(r6)     // Catch:{ all -> 0x000b }
            if (r1 != 0) goto L_0x000d
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r6 = move-exception
            goto L_0x006c
        L_0x000d:
            java.lang.Object r2 = r0.get(r6)     // Catch:{ all -> 0x000b }
            android.util.Pair r2 = (android.util.Pair) r2     // Catch:{ all -> 0x000b }
            if (r2 == 0) goto L_0x002f
            java.lang.Object r2 = r2.second     // Catch:{ all -> 0x000b }
            java.util.concurrent.atomic.AtomicLong r2 = (java.util.concurrent.atomic.AtomicLong) r2     // Catch:{ all -> 0x000b }
            long r2 = r2.get()     // Catch:{ all -> 0x000b }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x002f
            r1.a()     // Catch:{ all -> 0x000b }
            int r1 = android.os.Process.myPid()     // Catch:{ all -> 0x000b }
            com.bykv.vk.openvk.preload.geckox.utils.FileLock.a(r6, r1)     // Catch:{ all -> 0x000b }
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x002f:
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x000b }
            r2.<init>(r6)     // Catch:{ all -> 0x000b }
            java.io.File r6 = r2.getParentFile()     // Catch:{ all -> 0x000b }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x000b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x000b }
            r3.<init>()     // Catch:{ all -> 0x000b }
            java.lang.String r4 = r6.getAbsolutePath()     // Catch:{ all -> 0x000b }
            r3.append(r4)     // Catch:{ all -> 0x000b }
            java.lang.String r4 = "--pending-delete"
            r3.append(r4)     // Catch:{ all -> 0x000b }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x000b }
            r2.<init>(r3)     // Catch:{ all -> 0x000b }
            boolean r6 = r6.renameTo(r2)     // Catch:{ all -> 0x000b }
            if (r6 == 0) goto L_0x006a
            r1.a()     // Catch:{ all -> 0x000b }
            r1.b()     // Catch:{ all -> 0x000b }
            com.bykv.vk.openvk.preload.geckox.utils.c r6 = com.bykv.vk.openvk.preload.geckox.utils.c.a()     // Catch:{ all -> 0x000b }
            com.bykv.vk.openvk.preload.geckox.g.c$1 r1 = new com.bykv.vk.openvk.preload.geckox.g.c$1     // Catch:{ all -> 0x000b }
            r1.<init>(r2)     // Catch:{ all -> 0x000b }
            r6.execute(r1)     // Catch:{ all -> 0x000b }
        L_0x006a:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x006c:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.g.c.c(java.lang.String):void");
    }
}
