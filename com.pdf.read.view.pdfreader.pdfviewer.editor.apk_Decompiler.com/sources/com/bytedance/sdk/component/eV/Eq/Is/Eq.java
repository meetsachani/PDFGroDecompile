package com.bytedance.sdk.component.eV.Eq.Is;

import android.util.Log;
import com.ironsource.d9;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

public class Eq<K, V> {
    private int Da;
    private int EM;
    private int Eq;
    private final LinkedHashMap<K, SoftReference<V>> Is;
    private int bTR;
    private int eV;
    private int rJU;
    private int vDE;

    public Eq(int i) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002c, code lost:
        r2 = vDE(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        if (r2 != null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0032, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r4.eV++;
        r1 = r4.Is.put(r5, new java.lang.ref.SoftReference(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0047, code lost:
        if (r1 == null) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        r0 = r1.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004e, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (r0 == null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0052, code lost:
        r4.Is.put(r5, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0058, code lost:
        r4.vDE += Eq(r5, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0061, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0062, code lost:
        if (r0 == null) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0064, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0065, code lost:
        Is(r4.Eq);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006a, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006c, code lost:
        throw r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final V Is(K r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x006f
            monitor-enter(r4)
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r4.Is     // Catch:{ all -> 0x001c }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x001c }
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch:{ all -> 0x001c }
            r1 = 0
            if (r0 == 0) goto L_0x0024
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x001e
            int r5 = r4.bTR     // Catch:{ all -> 0x001c }
            int r5 = r5 + 1
            r4.bTR = r5     // Catch:{ all -> 0x001c }
            monitor-exit(r4)     // Catch:{ all -> 0x001c }
            return r0
        L_0x001c:
            r5 = move-exception
            goto L_0x006d
        L_0x001e:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r4.Is     // Catch:{ all -> 0x001c }
            r2.remove(r5)     // Catch:{ all -> 0x001c }
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            int r2 = r4.Da     // Catch:{ all -> 0x001c }
            int r2 = r2 + 1
            r4.Da = r2     // Catch:{ all -> 0x001c }
            monitor-exit(r4)     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r4.vDE(r5)
            if (r2 != 0) goto L_0x0033
            return r1
        L_0x0033:
            monitor-enter(r4)
            int r1 = r4.eV     // Catch:{ all -> 0x004e }
            int r1 = r1 + 1
            r4.eV = r1     // Catch:{ all -> 0x004e }
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r1 = r4.Is     // Catch:{ all -> 0x004e }
            java.lang.ref.SoftReference r3 = new java.lang.ref.SoftReference     // Catch:{ all -> 0x004e }
            r3.<init>(r2)     // Catch:{ all -> 0x004e }
            java.lang.Object r1 = r1.put(r5, r3)     // Catch:{ all -> 0x004e }
            java.lang.ref.SoftReference r1 = (java.lang.ref.SoftReference) r1     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0050
            java.lang.Object r0 = r1.get()     // Catch:{ all -> 0x004e }
            goto L_0x0050
        L_0x004e:
            r5 = move-exception
            goto L_0x006b
        L_0x0050:
            if (r0 == 0) goto L_0x0058
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r3 = r4.Is     // Catch:{ all -> 0x004e }
            r3.put(r5, r1)     // Catch:{ all -> 0x004e }
            goto L_0x0061
        L_0x0058:
            int r1 = r4.vDE     // Catch:{ all -> 0x004e }
            int r5 = r4.Eq(r5, r2)     // Catch:{ all -> 0x004e }
            int r1 = r1 + r5
            r4.vDE = r1     // Catch:{ all -> 0x004e }
        L_0x0061:
            monitor-exit(r4)     // Catch:{ all -> 0x004e }
            if (r0 == 0) goto L_0x0065
            return r0
        L_0x0065:
            int r5 = r4.Eq
            r4.Is((int) r5)
            return r2
        L_0x006b:
            monitor-exit(r4)
            throw r5
        L_0x006d:
            monitor-exit(r4)
            throw r5
        L_0x006f:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "key == null"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Eq.Is(java.lang.Object):java.lang.Object");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.bTR;
            i2 = this.Da + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", new Object[]{Integer.valueOf(this.Eq), Integer.valueOf(this.bTR), Integer.valueOf(this.Da), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0)});
    }

    public int vDE(K k, V v) {
        return 1;
    }

    public V vDE(K k) {
        return null;
    }

    public final V Is(K k, V v) {
        V v2;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.EM++;
                this.vDE += Eq(k, v);
                SoftReference put = this.Is.put(k, new SoftReference(v));
                if (put != null) {
                    v2 = put.get();
                    if (v2 != null) {
                        this.vDE -= Eq(k, v2);
                    }
                } else {
                    v2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Is(this.Eq);
        return v2;
    }

    public void Is(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.vDE >= 0) {
                        if (this.Is.isEmpty() && this.vDE != 0) {
                            break;
                        } else if (this.vDE > i) {
                            Map.Entry next = this.Is.entrySet().iterator().next();
                            if (next != null) {
                                Object key = next.getKey();
                                SoftReference softReference = (SoftReference) next.getValue();
                                this.Is.remove(key);
                                if (softReference != null) {
                                    this.vDE -= Eq(key, softReference.get());
                                }
                                this.rJU++;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Log.e("LruCache", "oom maybe occured, clear cache. size= " + this.vDE + ", maxSize: " + i);
        this.vDE = 0;
        this.Is.clear();
    }
}
