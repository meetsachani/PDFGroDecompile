package com.google.android.gms.internal.ads;

final class zzbzq {
    private final Object zza = new Object();
    private volatile long zzb = 0;
    private volatile int zzc = 1;

    private zzbzq() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza() {
        /*
            r9 = this;
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()
            long r0 = r0.currentTimeMillis()
            java.lang.Object r2 = r9.zza
            monitor-enter(r2)
            int r3 = r9.zzc     // Catch:{ all -> 0x002b }
            r4 = 3
            if (r3 != r4) goto L_0x002d
            long r5 = r9.zzb     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzgj     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.zzbdc r7 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x002b }
            java.lang.Object r3 = r7.zzb(r3)     // Catch:{ all -> 0x002b }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x002b }
            long r7 = r3.longValue()     // Catch:{ all -> 0x002b }
            long r5 = r5 + r7
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x002d
            r0 = 1
            r9.zzc = r0     // Catch:{ all -> 0x002b }
            goto L_0x002d
        L_0x002b:
            r0 = move-exception
            goto L_0x004e
        L_0x002d:
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()
            long r0 = r0.currentTimeMillis()
            java.lang.Object r3 = r9.zza
            monitor-enter(r3)
            int r2 = r9.zzc     // Catch:{ all -> 0x0040 }
            r5 = 2
            if (r2 == r5) goto L_0x0042
            monitor-exit(r3)     // Catch:{ all -> 0x0040 }
            return
        L_0x0040:
            r0 = move-exception
            goto L_0x004c
        L_0x0042:
            r9.zzc = r4     // Catch:{ all -> 0x0040 }
            int r2 = r9.zzc     // Catch:{ all -> 0x0040 }
            if (r2 != r4) goto L_0x004a
            r9.zzb = r0     // Catch:{ all -> 0x0040 }
        L_0x004a:
            monitor-exit(r3)     // Catch:{ all -> 0x0040 }
            return
        L_0x004c:
            monitor-exit(r3)     // Catch:{ all -> 0x0040 }
            throw r0
        L_0x004e:
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbzq.zza():void");
    }

    public /* synthetic */ zzbzq(zzbzr zzbzr) {
    }
}
