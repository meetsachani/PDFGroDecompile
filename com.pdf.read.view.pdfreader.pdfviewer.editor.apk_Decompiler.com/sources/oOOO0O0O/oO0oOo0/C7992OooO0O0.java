package oOOO0O0O.oO0Ooo0;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO0O0  reason: case insensitive filesystem */
public abstract class C7992OooO0O0 {
    public static final ConcurrentHashMap DxDJysLV5r = new ConcurrentHashMap();
    public static final boolean HISPj7KHQ7;
    public static final int Wja3o2vx62;
    public static final AtomicReference eyd3OXAZgV = new AtomicReference();

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0037 A[LOOP:0: B:17:0x0037->B:25:0x0069, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025 A[SYNTHETIC, Splitter:B:9:0x0025] */
    static {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            eyd3OXAZgV = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            DxDJysLV5r = r0
            java.lang.String r0 = "rx2.purge-enabled"
            r1 = 1
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch:{ all -> 0x0017 }
            if (r0 != 0) goto L_0x0019
        L_0x0017:
            r0 = r1
            goto L_0x001f
        L_0x0019:
            java.lang.String r2 = "true"
            boolean r0 = r2.equals(r0)     // Catch:{ all -> 0x0017 }
        L_0x001f:
            HISPj7KHQ7 = r0
            java.lang.String r2 = "rx2.purge-period-seconds"
            if (r0 == 0) goto L_0x002b
            java.lang.String r0 = java.lang.System.getProperty(r2)     // Catch:{ all -> 0x002b }
            if (r0 != 0) goto L_0x002d
        L_0x002b:
            r0 = r1
            goto L_0x0031
        L_0x002d:
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x002b }
        L_0x0031:
            Wja3o2vx62 = r0
            boolean r0 = HISPj7KHQ7
            if (r0 == 0) goto L_0x006d
        L_0x0037:
            java.util.concurrent.atomic.AtomicReference r0 = eyd3OXAZgV
            java.lang.Object r2 = r0.get()
            java.util.concurrent.ScheduledExecutorService r2 = (java.util.concurrent.ScheduledExecutorService) r2
            if (r2 == 0) goto L_0x0042
            goto L_0x006d
        L_0x0042:
            io.reactivex.internal.schedulers.RxThreadFactory r3 = new io.reactivex.internal.schedulers.RxThreadFactory
            java.lang.String r4 = "RxSchedulerPurge"
            r3.<init>(r4)
            java.util.concurrent.ScheduledExecutorService r5 = java.util.concurrent.Executors.newScheduledThreadPool(r1, r3)
        L_0x004d:
            boolean r3 = r0.compareAndSet(r2, r5)
            if (r3 == 0) goto L_0x0063
            oOOO0O0O.o000oo0o.OooOO0o r6 = new oOOO0O0O.o000oo0o.OooOO0o
            r0 = 3
            r6.<init>(r0)
            int r0 = Wja3o2vx62
            long r9 = (long) r0
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            r7 = r9
            r5.scheduleAtFixedRate(r6, r7, r9, r11)
            goto L_0x006d
        L_0x0063:
            java.lang.Object r3 = r0.get()
            if (r3 == r2) goto L_0x004d
            r5.shutdownNow()
            goto L_0x0037
        L_0x006d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0Ooo0.C7992OooO0O0.<clinit>():void");
    }
}
