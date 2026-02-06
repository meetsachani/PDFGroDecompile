package com.mbridge.msdk.foundation.same.buffer;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.json.JSONObject;

public class a {
    private final LinkedHashMap<String, JSONObject> a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5565b;
    private int c;

    public a(int i) {
        if (i > 0) {
            this.f5565b = i;
            this.a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int b(String str, JSONObject jSONObject) {
        return 1;
    }

    public final boolean a(String str, JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.c += b(str, jSONObject);
                JSONObject put = this.a.put(str, jSONObject);
                if (put != null) {
                    this.c -= b(str, put);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        a(this.f5565b);
        return true;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", new Object[]{Integer.valueOf(this.f5565b)});
    }

    public final JSONObject a(String str) {
        JSONObject jSONObject;
        if (str != null) {
            synchronized (this) {
                jSONObject = this.a.get(str);
            }
            return jSONObject;
        }
        throw new NullPointerException("key == null");
    }

    public Collection<String> a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:20|21|22|23) */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0052 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(int r4) {
        /*
            r3 = this;
        L_0x0000:
            monitor-enter(r3)
            int r0 = r3.c     // Catch:{ all -> 0x0012 }
            if (r0 < 0) goto L_0x0056
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r3.a     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            int r0 = r3.c     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0056
            goto L_0x0014
        L_0x0012:
            r4 = move-exception
            goto L_0x0075
        L_0x0014:
            int r0 = r3.c     // Catch:{ all -> 0x0012 }
            if (r0 <= r4) goto L_0x0054
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r3.a     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0021
            goto L_0x0054
        L_0x0021:
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r3.a     // Catch:{ all -> 0x0012 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0012 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.next()     // Catch:{ all -> 0x0012 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0035
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            goto L_0x0055
        L_0x0035:
            java.lang.Object r1 = r0.getKey()     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0012 }
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch:{ all -> 0x0012 }
            int r0 = r3.b(r1, r0)     // Catch:{ all -> 0x0052 }
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r2 = r3.a     // Catch:{ all -> 0x0052 }
            java.lang.Object r1 = r2.remove(r1)     // Catch:{ all -> 0x0052 }
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch:{ all -> 0x0052 }
            int r1 = r3.c     // Catch:{ all -> 0x0052 }
            int r1 = r1 - r0
            r3.c = r1     // Catch:{ all -> 0x0052 }
        L_0x0052:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            goto L_0x0000
        L_0x0054:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
        L_0x0055:
            return
        L_0x0056:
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
        L_0x0075:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.buffer.a.a(int):void");
    }
}
