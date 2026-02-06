package com.bytedance.sdk.component.eV.EM.Eq.Is;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Eq<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> Is = new LinkedHashMap<>(0, 0.75f, true);
    private int vDE;

    public Eq(int i) {
        this.vDE = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0027, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized V Is(K r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            if (r3 != 0) goto L_0x0006
            monitor-exit(r2)
            return r0
        L_0x0006:
            int r1 = r2.vDE     // Catch:{ all -> 0x0024 }
            if (r1 > 0) goto L_0x000c
            monitor-exit(r2)
            return r0
        L_0x000c:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r1 = r2.Is     // Catch:{ all -> 0x0024 }
            java.lang.Object r1 = r1.get(r3)     // Catch:{ all -> 0x0024 }
            java.lang.ref.SoftReference r1 = (java.lang.ref.SoftReference) r1     // Catch:{ all -> 0x0024 }
            if (r1 == 0) goto L_0x0026
            java.lang.Object r0 = r1.get()     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x001e
            monitor-exit(r2)
            return r0
        L_0x001e:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r1 = r2.Is     // Catch:{ all -> 0x0024 }
            r1.remove(r3)     // Catch:{ all -> 0x0024 }
            goto L_0x0026
        L_0x0024:
            r3 = move-exception
            goto L_0x0028
        L_0x0026:
            monitor-exit(r2)
            return r0
        L_0x0028:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Eq.Is(java.lang.Object):java.lang.Object");
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", new Object[]{Integer.valueOf(this.vDE), Integer.valueOf(this.Is.size())});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Is(K r3, V r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.vDE     // Catch:{ all -> 0x002c }
            if (r0 > 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            if (r3 == 0) goto L_0x0030
            if (r4 != 0) goto L_0x000c
            goto L_0x0030
        L_0x000c:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r2.Is     // Catch:{ all -> 0x002c }
            java.lang.ref.SoftReference r1 = new java.lang.ref.SoftReference     // Catch:{ all -> 0x002c }
            r1.<init>(r4)     // Catch:{ all -> 0x002c }
            r0.put(r3, r1)     // Catch:{ all -> 0x002c }
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r3 = r2.Is     // Catch:{ all -> 0x002c }
            int r3 = r3.size()     // Catch:{ all -> 0x002c }
            int r4 = r2.vDE     // Catch:{ all -> 0x002c }
            if (r3 <= r4) goto L_0x002e
            double r3 = (double) r4     // Catch:{ all -> 0x002c }
            r0 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r3 = r3 * r0
            int r3 = (int) r3     // Catch:{ all -> 0x002c }
            r2.Is((int) r3)     // Catch:{ all -> 0x002c }
            goto L_0x002e
        L_0x002c:
            r3 = move-exception
            goto L_0x0032
        L_0x002e:
            monitor-exit(r2)
            return
        L_0x0030:
            monitor-exit(r2)
            return
        L_0x0032:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Eq.Is(java.lang.Object, java.lang.Object):void");
    }

    public synchronized void Is(int i) {
        int size = this.Is.size() - i;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.Is.entrySet().iterator();
            for (int i2 = 0; i2 < size; i2++) {
                it2.next();
                it2.remove();
            }
        }
        if (i != 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it3 = this.Is.entrySet().iterator();
            while (it3.hasNext()) {
                if (((SoftReference) it3.next().getValue()).get() == null) {
                    it3.remove();
                }
            }
        }
    }
}
