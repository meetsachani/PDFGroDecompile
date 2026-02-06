package oOOO0O0O.o0O0OO0O;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class OooO0O0 {
    private final Map<Object, OooO00o> cache = new LinkedHashMap(100, 0.75f, true);
    private long currentSize;
    private final long initialMaxSize;
    private long maxSize;

    public OooO0O0(long j) {
        this.initialMaxSize = j;
        this.maxSize = j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004d, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object BsUTWEAMAI(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.eyd3OXAZgV(r9)     // Catch:{ all -> 0x0012 }
            long r1 = (long) r0     // Catch:{ all -> 0x0012 }
            long r3 = r7.maxSize     // Catch:{ all -> 0x0012 }
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto L_0x0014
            r7.DxDJysLV5r(r8, r9)     // Catch:{ all -> 0x0012 }
            monitor-exit(r7)
            return r4
        L_0x0012:
            r8 = move-exception
            goto L_0x004e
        L_0x0014:
            if (r9 == 0) goto L_0x001b
            long r5 = r7.currentSize     // Catch:{ all -> 0x0012 }
            long r5 = r5 + r1
            r7.currentSize = r5     // Catch:{ all -> 0x0012 }
        L_0x001b:
            java.util.Map<java.lang.Object, oOOO0O0O.o0O0OO0O.OooO00o> r1 = r7.cache     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0021
            r2 = r4
            goto L_0x0026
        L_0x0021:
            oOOO0O0O.o0O0OO0O.OooO00o r2 = new oOOO0O0O.o0O0OO0O.OooO00o     // Catch:{ all -> 0x0012 }
            r2.<init>(r9, r0)     // Catch:{ all -> 0x0012 }
        L_0x0026:
            java.lang.Object r0 = r1.put(r8, r2)     // Catch:{ all -> 0x0012 }
            oOOO0O0O.o0O0OO0O.OooO00o r0 = (oOOO0O0O.o0O0OO0O.OooO00o) r0     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0043
            long r1 = r7.currentSize     // Catch:{ all -> 0x0012 }
            int r3 = r0.Wja3o2vx62     // Catch:{ all -> 0x0012 }
            long r5 = (long) r3     // Catch:{ all -> 0x0012 }
            long r1 = r1 - r5
            r7.currentSize = r1     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0012 }
            boolean r9 = r1.equals(r9)     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0043
            java.lang.Object r9 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0012 }
            r7.DxDJysLV5r(r8, r9)     // Catch:{ all -> 0x0012 }
        L_0x0043:
            long r8 = r7.maxSize     // Catch:{ all -> 0x0012 }
            r7.cWbN6pumKk(r8)     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x004c
            java.lang.Object r4 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0012 }
        L_0x004c:
            monitor-exit(r7)
            return r4
        L_0x004e:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0OO0O.OooO0O0.BsUTWEAMAI(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public void DxDJysLV5r(Object obj, Object obj2) {
    }

    public final synchronized Object HISPj7KHQ7(Object obj) {
        OooO00o oooO00o;
        oooO00o = this.cache.get(obj);
        return oooO00o != null ? oooO00o.HISPj7KHQ7 : null;
    }

    public final synchronized Object R7N8DF4OVS(Object obj) {
        OooO00o remove = this.cache.remove(obj);
        if (remove == null) {
            return null;
        }
        this.currentSize -= (long) remove.Wja3o2vx62;
        return remove.HISPj7KHQ7;
    }

    public final synchronized long Wja3o2vx62() {
        return this.maxSize;
    }

    public final synchronized void cWbN6pumKk(long j) {
        while (this.currentSize > j) {
            Iterator<Map.Entry<Object, OooO00o>> it2 = this.cache.entrySet().iterator();
            Map.Entry next = it2.next();
            OooO00o oooO00o = (OooO00o) next.getValue();
            this.currentSize -= (long) oooO00o.Wja3o2vx62;
            Object key = next.getKey();
            it2.remove();
            DxDJysLV5r(key, oooO00o.HISPj7KHQ7);
        }
    }

    public int eyd3OXAZgV(Object obj) {
        return 1;
    }
}
