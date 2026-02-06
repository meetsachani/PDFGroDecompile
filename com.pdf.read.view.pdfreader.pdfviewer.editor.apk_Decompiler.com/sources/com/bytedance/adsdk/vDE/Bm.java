package com.bytedance.adsdk.vDE;

import com.ironsource.d9;
import java.util.LinkedHashMap;
import java.util.Locale;

public class Bm<K, V> {
    private int Da;
    private int EM;
    private int Eq;
    private final LinkedHashMap<K, V> Is;
    private int bTR;
    private int eV;
    private int rJU;
    private int vDE;

    public Bm(int i) {
        if (i > 0) {
            this.Eq = i;
            this.Is = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int Eq(K k, V v) {
        int vDE2 = vDE(k, v);
        if (vDE2 >= 0) {
            return vDE2;
        }
        throw new IllegalStateException("Negative size: " + k + d9.i.f4696b + v);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        r0 = vDE(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r0 != null) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0024, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r3.eV++;
        r1 = r3.Is.put(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (r1 == null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        r3.Is.put(r4, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0039, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003b, code lost:
        r3.vDE += Eq(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (r1 == null) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0048, code lost:
        Is(r3.Eq);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004d, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x004f, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final V Is(K r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0052
            monitor-enter(r3)
            java.util.LinkedHashMap<K, V> r0 = r3.Is     // Catch:{ all -> 0x0013 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0015
            int r4 = r3.bTR     // Catch:{ all -> 0x0013 }
            int r4 = r4 + 1
            r3.bTR = r4     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            return r0
        L_0x0013:
            r4 = move-exception
            goto L_0x0050
        L_0x0015:
            int r0 = r3.Da     // Catch:{ all -> 0x0013 }
            int r0 = r0 + 1
            r3.Da = r0     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            java.lang.Object r0 = r3.vDE(r4)
            if (r0 != 0) goto L_0x0024
            r4 = 0
            return r4
        L_0x0024:
            monitor-enter(r3)
            int r1 = r3.eV     // Catch:{ all -> 0x0039 }
            int r1 = r1 + 1
            r3.eV = r1     // Catch:{ all -> 0x0039 }
            java.util.LinkedHashMap<K, V> r1 = r3.Is     // Catch:{ all -> 0x0039 }
            java.lang.Object r1 = r1.put(r4, r0)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x003b
            java.util.LinkedHashMap<K, V> r2 = r3.Is     // Catch:{ all -> 0x0039 }
            r2.put(r4, r1)     // Catch:{ all -> 0x0039 }
            goto L_0x0044
        L_0x0039:
            r4 = move-exception
            goto L_0x004e
        L_0x003b:
            int r2 = r3.vDE     // Catch:{ all -> 0x0039 }
            int r4 = r3.Eq(r4, r0)     // Catch:{ all -> 0x0039 }
            int r2 = r2 + r4
            r3.vDE = r2     // Catch:{ all -> 0x0039 }
        L_0x0044:
            monitor-exit(r3)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0048
            return r1
        L_0x0048:
            int r4 = r3.Eq
            r3.Is((int) r4)
            return r0
        L_0x004e:
            monitor-exit(r3)
            throw r4
        L_0x0050:
            monitor-exit(r3)
            throw r4
        L_0x0052:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "key == null"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Bm.Is(java.lang.Object):java.lang.Object");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            int i5 = this.bTR;
            int i6 = this.Da + i5;
            i = i6 != 0 ? (i5 * 100) / i6 : 0;
            Locale locale = Locale.US;
            i2 = this.Eq;
            i3 = this.bTR;
            i4 = this.Da;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + i2 + ",hits=" + i3 + ",misses=" + i4 + ",hitRate=" + i + "%]";
    }

    public int vDE(K k, V v) {
        return 1;
    }

    public V vDE(K k) {
        return null;
    }

    public final V Is(K k, V v) {
        V put;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.EM++;
                this.vDE += Eq(k, v);
                put = this.Is.put(k, v);
                if (put != null) {
                    this.vDE -= Eq(k, put);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Is(this.Eq);
        return put;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006f, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(int r4) {
        /*
            r3 = this;
        L_0x0000:
            monitor-enter(r3)
            int r0 = r3.vDE     // Catch:{ all -> 0x0012 }
            if (r0 < 0) goto L_0x0051
            java.util.LinkedHashMap<K, V> r0 = r3.Is     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            int r0 = r3.vDE     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0051
            goto L_0x0014
        L_0x0012:
            r4 = move-exception
            goto L_0x0070
        L_0x0014:
            int r0 = r3.vDE     // Catch:{ all -> 0x0012 }
            if (r0 <= r4) goto L_0x004f
            java.util.LinkedHashMap<K, V> r0 = r3.Is     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0021
            goto L_0x004f
        L_0x0021:
            java.util.LinkedHashMap<K, V> r0 = r3.Is     // Catch:{ all -> 0x0012 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0012 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.next()     // Catch:{ all -> 0x0012 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.getKey()     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0012 }
            java.util.LinkedHashMap<K, V> r2 = r3.Is     // Catch:{ all -> 0x0012 }
            r2.remove(r1)     // Catch:{ all -> 0x0012 }
            int r2 = r3.vDE     // Catch:{ all -> 0x0012 }
            int r0 = r3.Eq(r1, r0)     // Catch:{ all -> 0x0012 }
            int r2 = r2 - r0
            r3.vDE = r2     // Catch:{ all -> 0x0012 }
            int r0 = r3.rJU     // Catch:{ all -> 0x0012 }
            int r0 = r0 + 1
            r3.rJU = r0     // Catch:{ all -> 0x0012 }
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            goto L_0x0000
        L_0x004f:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            return
        L_0x0051:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0012 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0012 }
            r0.<init>()     // Catch:{ all -> 0x0012 }
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = r1.getName()     // Catch:{ all -> 0x0012 }
            r0.append(r1)     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch:{ all -> 0x0012 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0012 }
            r4.<init>(r0)     // Catch:{ all -> 0x0012 }
            throw r4     // Catch:{ all -> 0x0012 }
        L_0x0070:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Bm.Is(int):void");
    }
}
