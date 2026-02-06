package com.google.android.gms.internal.ads;

final class zzavn implements Runnable {
    final /* synthetic */ zzavo zza;

    public zzavn(zzavo zzavo) {
        this.zza = zzavo;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:11|(2:12|13)|(2:17|18)|19|20|21|22|23) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0037 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzavo r0 = r6.zza
            java.lang.Boolean r1 = r0.zzb
            if (r1 == 0) goto L_0x0007
            return
        L_0x0007:
            android.os.ConditionVariable r1 = com.google.android.gms.internal.ads.zzavo.zzc
            monitor-enter(r1)
            java.lang.Boolean r0 = r0.zzb     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            monitor-exit(r1)     // Catch:{ all -> 0x0012 }
            return
        L_0x0012:
            r0 = move-exception
            goto L_0x0048
        L_0x0014:
            r0 = 0
            com.google.android.gms.internal.ads.zzbeo r2 = com.google.android.gms.internal.ads.zzbde.zzcO     // Catch:{ IllegalStateException -> 0x0022 }
            java.lang.Object r2 = r2.zze()     // Catch:{ IllegalStateException -> 0x0022 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ IllegalStateException -> 0x0022 }
            boolean r2 = r2.booleanValue()     // Catch:{ IllegalStateException -> 0x0022 }
            goto L_0x0023
        L_0x0022:
            r2 = r0
        L_0x0023:
            if (r2 == 0) goto L_0x0036
            com.google.android.gms.internal.ads.zzavo r3 = r6.zza     // Catch:{ all -> 0x0037 }
            com.google.android.gms.internal.ads.zzawx r3 = r3.zze     // Catch:{ all -> 0x0037 }
            android.content.Context r3 = r3.zza     // Catch:{ all -> 0x0037 }
            java.lang.String r4 = "ADSHIELD"
            r5 = 0
            com.google.android.gms.internal.ads.zzfqi r3 = com.google.android.gms.internal.ads.zzfqi.zzb(r3, r4, r5)     // Catch:{ all -> 0x0037 }
            com.google.android.gms.internal.ads.zzavo.zza = r3     // Catch:{ all -> 0x0037 }
        L_0x0036:
            r0 = r2
        L_0x0037:
            com.google.android.gms.internal.ads.zzavo r2 = r6.zza     // Catch:{ all -> 0x0012 }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x0012 }
            r2.zzb = r0     // Catch:{ all -> 0x0012 }
            android.os.ConditionVariable r0 = com.google.android.gms.internal.ads.zzavo.zzc     // Catch:{ all -> 0x0012 }
            r0.open()     // Catch:{ all -> 0x0012 }
            monitor-exit(r1)     // Catch:{ all -> 0x0012 }
            return
        L_0x0048:
            monitor-exit(r1)     // Catch:{ all -> 0x0012 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzavn.run():void");
    }
}
