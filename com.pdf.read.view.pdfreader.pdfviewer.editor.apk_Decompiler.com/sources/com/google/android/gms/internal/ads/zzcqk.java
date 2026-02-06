package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class zzcqk implements zzazd {
    @Nullable
    private final zzcfg zza;
    private final Executor zzb;
    private final AtomicReference zzc = new AtomicReference();

    public zzcqk(@Nullable zzcfg zzcfg, Executor executor) {
        this.zza = zzcfg;
        this.zzb = executor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzdr(com.google.android.gms.internal.ads.zzazc r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzcfg r0 = r3.zza     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0052
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzmY     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0036 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0036 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r1 != 0) goto L_0x0018
            goto L_0x0052
        L_0x0018:
            boolean r4 = r4.zzj     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x0038
            java.util.concurrent.atomic.AtomicReference r4 = r3.zzc     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0036 }
            java.lang.Object r4 = r4.getAndSet(r1)     // Catch:{ all -> 0x0036 }
            boolean r4 = r1.equals(r4)     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x0052
            java.util.concurrent.Executor r4 = r3.zzb     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzcqi r1 = new com.google.android.gms.internal.ads.zzcqi     // Catch:{ all -> 0x0036 }
            r1.<init>(r0)     // Catch:{ all -> 0x0036 }
            r4.execute(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r3)
            return
        L_0x0036:
            r4 = move-exception
            goto L_0x0054
        L_0x0038:
            java.util.concurrent.atomic.AtomicReference r4 = r3.zzc     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0036 }
            java.lang.Object r4 = r4.getAndSet(r1)     // Catch:{ all -> 0x0036 }
            boolean r4 = r1.equals(r4)     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x0052
            java.util.concurrent.Executor r4 = r3.zzb     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzcqj r1 = new com.google.android.gms.internal.ads.zzcqj     // Catch:{ all -> 0x0036 }
            r1.<init>(r0)     // Catch:{ all -> 0x0036 }
            r4.execute(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r3)
            return
        L_0x0052:
            monitor-exit(r3)
            return
        L_0x0054:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcqk.zzdr(com.google.android.gms.internal.ads.zzazc):void");
    }
}
