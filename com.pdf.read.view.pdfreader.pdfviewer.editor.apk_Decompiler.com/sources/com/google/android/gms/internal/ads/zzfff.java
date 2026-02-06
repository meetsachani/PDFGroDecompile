package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfff {
    private final zzfej zza;
    private final zzffd zzb;
    private final zzfef zzc;
    /* access modifiers changed from: private */
    public final ArrayDeque zzd;
    /* access modifiers changed from: private */
    public zzffl zze;
    /* access modifiers changed from: private */
    public int zzf = 1;

    public zzfff(zzfej zzfej, zzfef zzfef, zzffd zzffd) {
        this.zza = zzfej;
        this.zzc = zzfef;
        this.zzb = zzffd;
        this.zzd = new ArrayDeque();
        zzfef.zzb(new zzffa(this));
    }

    public static /* synthetic */ void zzc(zzfff zzfff) {
        synchronized (zzfff) {
            zzfff.zzf = 1;
            zzfff.zzh();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzh() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzgy     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x002d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x002d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.zzbzs r0 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ all -> 0x002d }
            com.google.android.gms.ads.internal.util.zzg r0 = r0.zzi()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzbzm r0 = r0.zzg()     // Catch:{ all -> 0x002d }
            boolean r0 = r0.zzh()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0026
            goto L_0x002f
        L_0x0026:
            java.util.ArrayDeque r0 = r4.zzd     // Catch:{ all -> 0x002d }
            r0.clear()     // Catch:{ all -> 0x002d }
            monitor-exit(r4)
            return
        L_0x002d:
            r0 = move-exception
            goto L_0x006e
        L_0x002f:
            boolean r0 = r4.zzi()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x006c
        L_0x0035:
            java.util.ArrayDeque r0 = r4.zzd     // Catch:{ all -> 0x002d }
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x002d }
            if (r1 != 0) goto L_0x006c
            java.lang.Object r0 = r0.pollFirst()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzffe r0 = (com.google.android.gms.internal.ads.zzffe) r0     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0057
            com.google.android.gms.internal.ads.zzfet r1 = r0.zza()     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x0035
            com.google.android.gms.internal.ads.zzfej r1 = r4.zza     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzfet r2 = r0.zza()     // Catch:{ all -> 0x002d }
            boolean r1 = r1.zze(r2)     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x0035
        L_0x0057:
            com.google.android.gms.internal.ads.zzfej r1 = r4.zza     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzffd r2 = r4.zzb     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzffl r3 = new com.google.android.gms.internal.ads.zzffl     // Catch:{ all -> 0x002d }
            r3.<init>(r1, r2, r0)     // Catch:{ all -> 0x002d }
            r4.zze = r3     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzffb r1 = new com.google.android.gms.internal.ads.zzffb     // Catch:{ all -> 0x002d }
            r1.<init>(r4, r0)     // Catch:{ all -> 0x002d }
            r3.zzd(r1)     // Catch:{ all -> 0x002d }
            monitor-exit(r4)
            return
        L_0x006c:
            monitor-exit(r4)
            return
        L_0x006e:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfff.zzh():void");
    }

    private final synchronized boolean zzi() {
        return this.zze == null;
    }

    @Nullable
    public final synchronized C5537OooOoOO zza(zzffe zzffe) {
        this.zzf = 2;
        if (zzi()) {
            return null;
        }
        return this.zze.zzc(zzffe);
    }

    public final synchronized void zzf(zzffe zzffe) {
        this.zzd.add(zzffe);
    }
}
