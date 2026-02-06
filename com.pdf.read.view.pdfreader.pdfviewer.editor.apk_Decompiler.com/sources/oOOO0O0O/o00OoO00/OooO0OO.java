package oOOO0O0O.o00oOo00;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public final class OooO0OO implements C3125OooO0o0 {
    private static final int CLEAN_UP_INTERVAL = 10;
    private final LinkedHashMap<MemoryCache$Key, ArrayList<OooO0O0>> cache = new LinkedHashMap<>();
    private int operationsSinceCleanUp;

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0028, code lost:
        r2 = r2.HISPj7KHQ7();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r8 = this;
            r0 = 0
            r8.operationsSinceCleanUp = r0
            java.util.LinkedHashMap<coil.memory.MemoryCache$Key, java.util.ArrayList<oOOO0O0O.o00oOo00.OooO0O0>> r1 = r8.cache
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x000d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0068
            java.lang.Object r2 = r1.next()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            r4 = 1
            if (r3 > r4) goto L_0x003c
            java.lang.Object r2 = oOOO0O0O.oO0oO0.OooOO0.o0000(r2)
            oOOO0O0O.o00oOo00.OooO0O0 r2 = (oOOO0O0O.o00oOo00.OooO0O0) r2
            if (r2 == 0) goto L_0x0035
            java.lang.ref.WeakReference r2 = r2.HISPj7KHQ7()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r2.get()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            goto L_0x0036
        L_0x0035:
            r2 = 0
        L_0x0036:
            if (r2 != 0) goto L_0x000d
            r1.remove()
            goto L_0x000d
        L_0x003c:
            int r3 = r2.size()
            r4 = r0
            r5 = r4
        L_0x0042:
            if (r4 >= r3) goto L_0x005e
            int r6 = r4 - r5
            java.lang.Object r7 = r2.get(r6)
            oOOO0O0O.o00oOo00.OooO0O0 r7 = (oOOO0O0O.o00oOo00.OooO0O0) r7
            java.lang.ref.WeakReference r7 = r7.HISPj7KHQ7()
            java.lang.Object r7 = r7.get()
            if (r7 != 0) goto L_0x005b
            r2.remove(r6)
            int r5 = r5 + 1
        L_0x005b:
            int r4 = r4 + 1
            goto L_0x0042
        L_0x005e:
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x000d
            r1.remove()
            goto L_0x000d
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOo00.OooO0OO.HISPj7KHQ7():void");
    }

    public final synchronized void OooOOO0(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i) {
        try {
            LinkedHashMap<MemoryCache$Key, ArrayList<OooO0O0>> linkedHashMap = this.cache;
            ArrayList<OooO0O0> arrayList = linkedHashMap.get(memoryCache$Key);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(memoryCache$Key, arrayList);
            }
            ArrayList arrayList2 = arrayList;
            int identityHashCode = System.identityHashCode(bitmap);
            OooO0O0 oooO0O0 = new OooO0O0(identityHashCode, new WeakReference(bitmap), map, i);
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    arrayList2.add(oooO0O0);
                    break;
                }
                OooO0O0 oooO0O02 = (OooO0O0) arrayList2.get(i2);
                if (i < oooO0O02.DxDJysLV5r()) {
                    i2++;
                } else if (oooO0O02.eyd3OXAZgV() == identityHashCode && oooO0O02.HISPj7KHQ7().get() == bitmap) {
                    arrayList2.set(i2, oooO0O0);
                } else {
                    arrayList2.add(i2, oooO0O0);
                }
            }
            int i3 = this.operationsSinceCleanUp;
            this.operationsSinceCleanUp = i3 + 1;
            if (i3 >= 10) {
                HISPj7KHQ7();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized oOOO0O0O.o00oOo00.C3122DxDJysLV5r cWbN6pumKk(coil.memory.MemoryCache$Key r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.LinkedHashMap<coil.memory.MemoryCache$Key, java.util.ArrayList<oOOO0O0O.o00oOo00.OooO0O0>> r0 = r6.cache     // Catch:{ all -> 0x0031 }
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x0031 }
            java.util.ArrayList r7 = (java.util.ArrayList) r7     // Catch:{ all -> 0x0031 }
            r0 = 0
            if (r7 != 0) goto L_0x000e
            monitor-exit(r6)
            return r0
        L_0x000e:
            int r1 = r7.size()     // Catch:{ all -> 0x0031 }
            r2 = 0
        L_0x0013:
            if (r2 >= r1) goto L_0x003b
            java.lang.Object r3 = r7.get(r2)     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o00oOo00.OooO0O0 r3 = (oOOO0O0O.o00oOo00.OooO0O0) r3     // Catch:{ all -> 0x0031 }
            java.lang.ref.WeakReference r4 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x0031 }
            java.lang.Object r4 = r4.get()     // Catch:{ all -> 0x0031 }
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch:{ all -> 0x0031 }
            if (r4 == 0) goto L_0x0033
            oOOO0O0O.o00oOo00.DxDJysLV5r r5 = new oOOO0O0O.o00oOo00.DxDJysLV5r     // Catch:{ all -> 0x0031 }
            java.util.Map r3 = r3.Wja3o2vx62()     // Catch:{ all -> 0x0031 }
            r5.<init>(r4, r3)     // Catch:{ all -> 0x0031 }
            goto L_0x0034
        L_0x0031:
            r7 = move-exception
            goto L_0x004a
        L_0x0033:
            r5 = r0
        L_0x0034:
            if (r5 == 0) goto L_0x0038
            r0 = r5
            goto L_0x003b
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0013
        L_0x003b:
            int r7 = r6.operationsSinceCleanUp     // Catch:{ all -> 0x0031 }
            int r1 = r7 + 1
            r6.operationsSinceCleanUp = r1     // Catch:{ all -> 0x0031 }
            r1 = 10
            if (r7 < r1) goto L_0x0048
            r6.HISPj7KHQ7()     // Catch:{ all -> 0x0031 }
        L_0x0048:
            monitor-exit(r6)
            return r0
        L_0x004a:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOo00.OooO0OO.cWbN6pumKk(coil.memory.MemoryCache$Key):oOOO0O0O.o00oOo00.DxDJysLV5r");
    }

    public final synchronized void eyd3OXAZgV(int i) {
        if (i >= 10 && i != 20) {
            HISPj7KHQ7();
        }
    }
}
