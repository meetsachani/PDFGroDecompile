package oOOO0O0O.OooOo0;

import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: oOOO0O0O.OooOo0.SJowARcXwM  reason: case insensitive filesystem */
public class C0449SJowARcXwM {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final LinkedHashMap<Object, Object> map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public C0449SJowARcXwM(int i) {
        if (i > 0) {
            this.maxSize = i;
            this.map = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final Object HISPj7KHQ7(Object obj) {
        if (obj != null) {
            synchronized (this) {
                try {
                    Object obj2 = this.map.get(obj);
                    if (obj2 != null) {
                        this.hitCount++;
                        return obj2;
                    }
                    this.missCount++;
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new NullPointerException("key == null");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0091, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0096
            if (r4 == 0) goto L_0x0096
            monitor-enter(r2)
            int r0 = r2.putCount     // Catch:{ all -> 0x0020 }
            int r0 = r0 + 1
            r2.putCount = r0     // Catch:{ all -> 0x0020 }
            int r0 = r2.size     // Catch:{ all -> 0x0020 }
            int r0 = r0 + 1
            r2.size = r0     // Catch:{ all -> 0x0020 }
            java.util.LinkedHashMap<java.lang.Object, java.lang.Object> r0 = r2.map     // Catch:{ all -> 0x0020 }
            java.lang.Object r3 = r0.put(r3, r4)     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x0023
            int r4 = r2.size     // Catch:{ all -> 0x0020 }
            int r4 = r4 + -1
            r2.size = r4     // Catch:{ all -> 0x0020 }
            goto L_0x0023
        L_0x0020:
            r3 = move-exception
            goto L_0x0094
        L_0x0023:
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            int r4 = r2.maxSize
        L_0x0026:
            monitor-enter(r2)
            int r0 = r2.size     // Catch:{ all -> 0x0038 }
            if (r0 < 0) goto L_0x0073
            java.util.LinkedHashMap<java.lang.Object, java.lang.Object> r0 = r2.map     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            int r0 = r2.size     // Catch:{ all -> 0x0038 }
            if (r0 != 0) goto L_0x0073
            goto L_0x003a
        L_0x0038:
            r3 = move-exception
            goto L_0x0092
        L_0x003a:
            int r0 = r2.size     // Catch:{ all -> 0x0038 }
            if (r0 <= r4) goto L_0x0071
            java.util.LinkedHashMap<java.lang.Object, java.lang.Object> r0 = r2.map     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x0047
            goto L_0x0071
        L_0x0047:
            java.util.LinkedHashMap<java.lang.Object, java.lang.Object> r0 = r2.map     // Catch:{ all -> 0x0038 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0038 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r0.next()     // Catch:{ all -> 0x0038 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0038 }
            java.lang.Object r1 = r0.getKey()     // Catch:{ all -> 0x0038 }
            r0.getValue()     // Catch:{ all -> 0x0038 }
            java.util.LinkedHashMap<java.lang.Object, java.lang.Object> r0 = r2.map     // Catch:{ all -> 0x0038 }
            r0.remove(r1)     // Catch:{ all -> 0x0038 }
            int r0 = r2.size     // Catch:{ all -> 0x0038 }
            int r0 = r0 + -1
            r2.size = r0     // Catch:{ all -> 0x0038 }
            int r0 = r2.evictionCount     // Catch:{ all -> 0x0038 }
            int r0 = r0 + 1
            r2.evictionCount = r0     // Catch:{ all -> 0x0038 }
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            goto L_0x0026
        L_0x0071:
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            return r3
        L_0x0073:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0038 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0038 }
            r4.<init>()     // Catch:{ all -> 0x0038 }
            java.lang.Class r0 = r2.getClass()     // Catch:{ all -> 0x0038 }
            java.lang.String r0 = r0.getName()     // Catch:{ all -> 0x0038 }
            r4.append(r0)     // Catch:{ all -> 0x0038 }
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r4.append(r0)     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0038 }
            r3.<init>(r4)     // Catch:{ all -> 0x0038 }
            throw r3     // Catch:{ all -> 0x0038 }
        L_0x0092:
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            throw r3
        L_0x0094:
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            throw r3
        L_0x0096:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "key == null || value == null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0449SJowARcXwM.Wja3o2vx62(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final String toString() {
        String str;
        synchronized (this) {
            try {
                int i = this.hitCount;
                int i2 = this.missCount + i;
                int i3 = i2 != 0 ? (i * 100) / i2 : 0;
                Locale locale = Locale.US;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + i3 + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
