package com.ping.comed.collect;

import java.lang.ref.ReferenceQueue;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oOo00Oo0.o0000;
import oOOO0O0O.oOo00Oo0.o0000O0O;

public final class OooOOO implements o0000O0O {
    public final OooO0OO o0000OO;
    public volatile o0000O0O o0000OO0 = MapMakerInternalMap.unset();

    public OooOOO(OooO0OO oooO0OO) {
        this.o0000OO = oooO0OO;
    }

    public final o0000O0O BsUTWEAMAI(ReferenceQueue referenceQueue, Object obj, o0000 o0000) {
        return this;
    }

    public final boolean DxDJysLV5r() {
        return true;
    }

    public final o0000 HISPj7KHQ7() {
        return null;
    }

    public final void R7N8DF4OVS(o0000O0O o0000o0o) {
        synchronized (this) {
            try {
                if (this.o0000OO0 == MapMakerInternalMap.UNSET) {
                    this.o0000OO0 = o0000o0o;
                    notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0024, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0025, code lost:
        r3 = r1;
        r1 = r0;
        r0 = r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62() {
        /*
            r4 = this;
            oOOO0O0O.oOo00Oo0.o0000O0O r0 = r4.o0000OO0
            oOOO0O0O.oOo00Oo0.o0000O0O r1 = com.ping.comed.collect.MapMakerInternalMap.UNSET
            if (r0 != r1) goto L_0x0034
            r0 = 0
            monitor-enter(r4)     // Catch:{ all -> 0x0029 }
            r1 = r0
        L_0x0009:
            oOOO0O0O.oOo00Oo0.o0000O0O r0 = r4.o0000OO0     // Catch:{ all -> 0x0013 }
            oOOO0O0O.oOo00Oo0.o0000O0O r2 = com.ping.comed.collect.MapMakerInternalMap.UNSET     // Catch:{ all -> 0x0013 }
            if (r0 != r2) goto L_0x0017
            r4.wait()     // Catch:{ InterruptedException -> 0x0015 }
            goto L_0x0009
        L_0x0013:
            r0 = move-exception
            goto L_0x0022
        L_0x0015:
            r1 = 1
            goto L_0x0009
        L_0x0017:
            monitor-exit(r4)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0034
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L_0x0034
        L_0x0022:
            monitor-exit(r4)     // Catch:{ all -> 0x0013 }
            throw r0     // Catch:{ all -> 0x0024 }
        L_0x0024:
            r0 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
            goto L_0x002a
        L_0x0029:
            r1 = move-exception
        L_0x002a:
            if (r0 == 0) goto L_0x0033
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x0033:
            throw r1
        L_0x0034:
            oOOO0O0O.oOo00Oo0.o0000O0O r0 = r4.o0000OO0
            java.lang.Object r0 = r0.Wja3o2vx62()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.OooOOO.Wja3o2vx62():java.lang.Object");
    }

    public final void eyd3OXAZgV(o0000O0O o0000o0o) {
        R7N8DF4OVS(o0000o0o);
    }

    public final Object get() {
        return null;
    }
}
