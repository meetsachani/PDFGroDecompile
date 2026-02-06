package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;

public final class zzdjx implements GestureDetector.OnGestureListener {
    private final zzdio zza;
    private final zzdjp zzb;

    public zzdjx(zzdio zzdio, zzdjp zzdjp) {
        this.zza = zzdio;
        this.zzb = zzdjp;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0076, code lost:
        return false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a A[Catch:{ all -> 0x002a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean onFling(android.view.MotionEvent r7, android.view.MotionEvent r8, float r9, float r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.google.android.gms.internal.ads.zzdio r0 = r6.zza     // Catch:{ all -> 0x002a }
            r1 = 0
            if (r0 != 0) goto L_0x0008
            goto L_0x0075
        L_0x0008:
            float r2 = java.lang.Math.abs(r9)     // Catch:{ all -> 0x002a }
            float r3 = java.lang.Math.abs(r10)     // Catch:{ all -> 0x002a }
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r3 = -1
            r4 = 1148846080(0x447a0000, float:1000.0)
            r5 = 0
            if (r2 <= 0) goto L_0x0040
            int r10 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r10 <= 0) goto L_0x002c
            float r8 = r8.getX()     // Catch:{ all -> 0x002a }
            float r7 = r7.getX()     // Catch:{ all -> 0x002a }
            float r8 = r8 - r7
            float r8 = r8 / r9
            float r8 = r8 * r4
            int r7 = (int) r8     // Catch:{ all -> 0x002a }
            r3 = 1
            goto L_0x0064
        L_0x002a:
            r7 = move-exception
            goto L_0x0077
        L_0x002c:
            int r10 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r10 >= 0) goto L_0x003e
            float r8 = r8.getX()     // Catch:{ all -> 0x002a }
            float r7 = r7.getX()     // Catch:{ all -> 0x002a }
            float r8 = r8 - r7
            float r8 = r8 / r9
            float r8 = r8 * r4
            int r7 = (int) r8     // Catch:{ all -> 0x002a }
            r3 = 2
            goto L_0x0064
        L_0x003e:
            r7 = r1
            goto L_0x0064
        L_0x0040:
            int r9 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r9 <= 0) goto L_0x0053
            float r8 = r8.getY()     // Catch:{ all -> 0x002a }
            float r7 = r7.getY()     // Catch:{ all -> 0x002a }
            float r8 = r8 - r7
            float r8 = r8 / r10
            float r8 = r8 * r4
            int r7 = (int) r8     // Catch:{ all -> 0x002a }
            r3 = 8
            goto L_0x0064
        L_0x0053:
            int r9 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r9 >= 0) goto L_0x003e
            float r8 = r8.getY()     // Catch:{ all -> 0x002a }
            float r7 = r7.getY()     // Catch:{ all -> 0x002a }
            float r8 = r8 - r7
            float r8 = r8 / r10
            float r8 = r8 * r4
            int r7 = (int) r8     // Catch:{ all -> 0x002a }
            r3 = 4
        L_0x0064:
            int r8 = r0.zza()     // Catch:{ all -> 0x002a }
            if (r3 != r8) goto L_0x0075
            com.google.android.gms.internal.ads.zzdjp r8 = r6.zzb     // Catch:{ all -> 0x002a }
            android.widget.FrameLayout r8 = r8.zzr()     // Catch:{ all -> 0x002a }
            r0.zzF(r8, r7)     // Catch:{ all -> 0x002a }
            monitor-exit(r6)
            return r1
        L_0x0075:
            monitor-exit(r6)
            return r1
        L_0x0077:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdjx.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    public final void onLongPress(MotionEvent motionEvent) {
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    public final void onShowPress(MotionEvent motionEvent) {
    }

    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
