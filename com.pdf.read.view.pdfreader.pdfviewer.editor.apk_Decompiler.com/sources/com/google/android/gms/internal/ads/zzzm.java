package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;

public final class zzzm {
    private int zza;
    private int zzb;
    private int zzc = 0;
    private zzzf[] zzd = new zzzf[100];

    public zzzm(boolean z, int i) {
    }

    public final synchronized int zza() {
        return this.zzb * 65536;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.internal.ads.zzzf zzb() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.zzb     // Catch:{ all -> 0x001a }
            int r0 = r0 + 1
            r4.zzb = r0     // Catch:{ all -> 0x001a }
            int r0 = r4.zzc     // Catch:{ all -> 0x001a }
            if (r0 <= 0) goto L_0x001c
            com.google.android.gms.internal.ads.zzzf[] r1 = r4.zzd     // Catch:{ all -> 0x001a }
            int r0 = r0 + -1
            r4.zzc = r0     // Catch:{ all -> 0x001a }
            r2 = r1[r0]     // Catch:{ all -> 0x001a }
            r2.getClass()
            r3 = 0
            r1[r0] = r3     // Catch:{ all -> 0x001a }
            goto L_0x002d
        L_0x001a:
            r0 = move-exception
            goto L_0x003a
        L_0x001c:
            com.google.android.gms.internal.ads.zzzf r2 = new com.google.android.gms.internal.ads.zzzf     // Catch:{ all -> 0x001a }
            r0 = 65536(0x10000, float:9.18355E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x001a }
            r1 = 0
            r2.<init>(r0, r1)     // Catch:{ all -> 0x001a }
            int r0 = r4.zzb     // Catch:{ all -> 0x001a }
            com.google.android.gms.internal.ads.zzzf[] r1 = r4.zzd     // Catch:{ all -> 0x001a }
            int r3 = r1.length     // Catch:{ all -> 0x001a }
            if (r0 > r3) goto L_0x002f
        L_0x002d:
            monitor-exit(r4)
            return r2
        L_0x002f:
            int r3 = r3 + r3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r3)     // Catch:{ all -> 0x001a }
            com.google.android.gms.internal.ads.zzzf[] r0 = (com.google.android.gms.internal.ads.zzzf[]) r0     // Catch:{ all -> 0x001a }
            r4.zzd = r0     // Catch:{ all -> 0x001a }
            monitor-exit(r4)
            return r2
        L_0x003a:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzm.zzb():com.google.android.gms.internal.ads.zzzf");
    }

    public final synchronized void zzc(zzzf zzzf) {
        zzzf[] zzzfArr = this.zzd;
        int i = this.zzc;
        this.zzc = i + 1;
        zzzfArr[i] = zzzf;
        this.zzb--;
        notifyAll();
    }

    public final synchronized void zzd(@Nullable zzzg zzzg) {
        while (zzzg != null) {
            try {
                zzzf[] zzzfArr = this.zzd;
                int i = this.zzc;
                this.zzc = i + 1;
                zzzfArr[i] = zzzg.zzc();
                this.zzb--;
                zzzg = zzzg.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i) {
        int i2 = this.zza;
        this.zza = i;
        if (i < i2) {
            zzg();
        }
    }

    public final synchronized void zzg() {
        int i = this.zza;
        String str = zzex.zza;
        int max = Math.max(0, ((i + Settings.DEFAULT_INITIAL_WINDOW_SIZE) / 65536) - this.zzb);
        int i2 = this.zzc;
        if (max < i2) {
            Arrays.fill(this.zzd, max, i2, (Object) null);
            this.zzc = max;
        }
    }
}
