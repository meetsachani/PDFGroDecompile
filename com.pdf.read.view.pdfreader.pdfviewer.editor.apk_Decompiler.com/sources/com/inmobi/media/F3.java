package com.inmobi.media;

import java.util.concurrent.Callable;

public final class F3 implements Callable {
    public final /* synthetic */ L3 a;

    public F3(L3 l3) {
        this.a = l3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r6 = this;
            com.inmobi.media.L3 r0 = r6.a
            monitor-enter(r0)
            com.inmobi.media.L3 r1 = r6.a     // Catch:{ all -> 0x000b }
            java.io.BufferedWriter r2 = r1.j     // Catch:{ all -> 0x000b }
            if (r2 != 0) goto L_0x000d
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            goto L_0x0042
        L_0x000b:
            r1 = move-exception
            goto L_0x0044
        L_0x000d:
            long r2 = r1.i     // Catch:{ all -> 0x000b }
            long r4 = r1.f     // Catch:{ all -> 0x000b }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x002f
            java.util.LinkedHashMap r2 = r1.k     // Catch:{ all -> 0x000b }
            java.util.Set r2 = r2.entrySet()     // Catch:{ all -> 0x000b }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x000b }
            java.lang.Object r2 = r2.next()     // Catch:{ all -> 0x000b }
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x000b }
            java.lang.Object r2 = r2.getKey()     // Catch:{ all -> 0x000b }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x000b }
            r1.d(r2)     // Catch:{ all -> 0x000b }
            goto L_0x000d
        L_0x002f:
            com.inmobi.media.L3 r1 = r6.a     // Catch:{ all -> 0x000b }
            boolean r1 = r1.a()     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x0041
            com.inmobi.media.L3 r1 = r6.a     // Catch:{ all -> 0x000b }
            r1.d()     // Catch:{ all -> 0x000b }
            com.inmobi.media.L3 r1 = r6.a     // Catch:{ all -> 0x000b }
            r2 = 0
            r1.l = r2     // Catch:{ all -> 0x000b }
        L_0x0041:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
        L_0x0042:
            r0 = 0
            return r0
        L_0x0044:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.F3.call():java.lang.Object");
    }
}
