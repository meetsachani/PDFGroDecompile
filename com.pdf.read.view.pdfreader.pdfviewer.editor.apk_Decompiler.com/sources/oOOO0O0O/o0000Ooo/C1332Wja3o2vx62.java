package oOOO0O0O.o0000oOO;

import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import oOOO0O0O.o000.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0000oOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1332Wja3o2vx62 {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final LinkedHashSet<Object> keySet = new LinkedHashSet<>();
    private final HashMap<Object, Object> map = new HashMap<>(0, 0.75f);
    private int maxSize = 16;
    private int missCount;
    private final DxDJysLV5r monitor = new Object();
    private int putCount;
    private int size;

    public final int DxDJysLV5r() {
        int i;
        synchronized (this.monitor) {
            i = this.size;
        }
        return i;
    }

    public final Object HISPj7KHQ7(Object obj) {
        synchronized (this.monitor) {
            Object obj2 = this.map.get(obj);
            if (obj2 != null) {
                this.keySet.remove(obj);
                this.keySet.add(obj);
                this.hitCount++;
                return obj2;
            }
            this.missCount++;
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c9, code lost:
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x00ce
            if (r7 == 0) goto L_0x00ce
            oOOO0O0O.o000.DxDJysLV5r r1 = r5.monitor
            monitor-enter(r1)
            int r2 = r5.putCount     // Catch:{ all -> 0x0027 }
            int r2 = r2 + 1
            r5.putCount = r2     // Catch:{ all -> 0x0027 }
            int r2 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0027 }
            int r2 = r2 + 1
            r5.size = r2     // Catch:{ all -> 0x0027 }
            java.util.HashMap<java.lang.Object, java.lang.Object> r2 = r5.map     // Catch:{ all -> 0x0027 }
            java.lang.Object r7 = r2.put(r6, r7)     // Catch:{ all -> 0x0027 }
            if (r7 == 0) goto L_0x002a
            int r2 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0027 }
            int r2 = r2 + -1
            r5.size = r2     // Catch:{ all -> 0x0027 }
            goto L_0x002a
        L_0x0027:
            r6 = move-exception
            goto L_0x00cc
        L_0x002a:
            java.util.LinkedHashSet<java.lang.Object> r2 = r5.keySet     // Catch:{ all -> 0x0027 }
            boolean r2 = r2.contains(r6)     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x0037
            java.util.LinkedHashSet<java.lang.Object> r2 = r5.keySet     // Catch:{ all -> 0x0027 }
            r2.remove(r6)     // Catch:{ all -> 0x0027 }
        L_0x0037:
            java.util.LinkedHashSet<java.lang.Object> r2 = r5.keySet     // Catch:{ all -> 0x0027 }
            r2.add(r6)     // Catch:{ all -> 0x0027 }
            monitor-exit(r1)
            int r6 = r5.maxSize
        L_0x003f:
            oOOO0O0O.o000.DxDJysLV5r r1 = r5.monitor
            monitor-enter(r1)
            int r2 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0057 }
            if (r2 < 0) goto L_0x00c2
            java.util.HashMap<java.lang.Object, java.lang.Object> r2 = r5.map     // Catch:{ all -> 0x0057 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0057 }
            if (r2 == 0) goto L_0x005a
            int r2 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0057 }
            if (r2 != 0) goto L_0x00c2
            goto L_0x005a
        L_0x0057:
            r6 = move-exception
            goto L_0x00ca
        L_0x005a:
            java.util.HashMap<java.lang.Object, java.lang.Object> r2 = r5.map     // Catch:{ all -> 0x0057 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0057 }
            java.util.LinkedHashSet<java.lang.Object> r3 = r5.keySet     // Catch:{ all -> 0x0057 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0057 }
            if (r2 != r3) goto L_0x00c2
            int r2 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0057 }
            if (r2 <= r6) goto L_0x00b0
            java.util.HashMap<java.lang.Object, java.lang.Object> r2 = r5.map     // Catch:{ all -> 0x0057 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0057 }
            if (r2 != 0) goto L_0x00b0
            java.util.LinkedHashSet<java.lang.Object> r2 = r5.keySet     // Catch:{ all -> 0x0057 }
            java.lang.Object r2 = oOOO0O0O.oO0oO0.OooOO0.o0000Ooo(r2)     // Catch:{ all -> 0x0057 }
            java.util.HashMap<java.lang.Object, java.lang.Object> r3 = r5.map     // Catch:{ all -> 0x0057 }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ all -> 0x0057 }
            if (r3 == 0) goto L_0x00a8
            java.util.HashMap<java.lang.Object, java.lang.Object> r4 = r5.map     // Catch:{ all -> 0x0057 }
            java.util.Map r4 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0O0(r4)     // Catch:{ all -> 0x0057 }
            r4.remove(r2)     // Catch:{ all -> 0x0057 }
            java.util.LinkedHashSet<java.lang.Object> r4 = r5.keySet     // Catch:{ all -> 0x0057 }
            java.util.Collection r4 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OyIbF7L6XB(r4)     // Catch:{ all -> 0x0057 }
            r4.remove(r2)     // Catch:{ all -> 0x0057 }
            int r4 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0057 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ all -> 0x0057 }
            int r4 = r4 + -1
            r5.size = r4     // Catch:{ all -> 0x0057 }
            int r4 = r5.evictionCount     // Catch:{ all -> 0x0057 }
            int r4 = r4 + 1
            r5.evictionCount = r4     // Catch:{ all -> 0x0057 }
            goto L_0x00b2
        L_0x00a8:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0057 }
            java.lang.String r7 = "inconsistent state"
            r6.<init>(r7)     // Catch:{ all -> 0x0057 }
            throw r6     // Catch:{ all -> 0x0057 }
        L_0x00b0:
            r2 = r0
            r3 = r2
        L_0x00b2:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0057 }
            monitor-exit(r1)
            if (r2 != 0) goto L_0x00ba
            if (r3 != 0) goto L_0x00ba
            return r7
        L_0x00ba:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            goto L_0x003f
        L_0x00c2:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0057 }
            java.lang.String r7 = "map/keySet size inconsistency"
            r6.<init>(r7)     // Catch:{ all -> 0x0057 }
            throw r6     // Catch:{ all -> 0x0057 }
        L_0x00ca:
            monitor-exit(r1)
            throw r6
        L_0x00cc:
            monitor-exit(r1)
            throw r6
        L_0x00ce:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000oOO.C1332Wja3o2vx62.Wja3o2vx62(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object eyd3OXAZgV(Object obj) {
        Object remove;
        obj.getClass();
        synchronized (this.monitor) {
            try {
                remove = this.map.remove(obj);
                this.keySet.remove(obj);
                if (remove != null) {
                    this.size = DxDJysLV5r() - 1;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return remove;
    }

    public final String toString() {
        String str;
        synchronized (this.monitor) {
            try {
                int i = this.hitCount;
                int i2 = this.missCount + i;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
