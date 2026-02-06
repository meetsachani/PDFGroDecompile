package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;

public final class zzazx {
    private final Object zza = new Object();
    private zzazv zzb = null;
    private boolean zzc = false;

    @Nullable
    public final Activity zza() {
        synchronized (this.zza) {
            try {
                zzazv zzazv = this.zzb;
                if (zzazv == null) {
                    return null;
                }
                Activity zza2 = zzazv.zza();
                return zza2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final Context zzb() {
        synchronized (this.zza) {
            try {
                zzazv zzazv = this.zzb;
                if (zzazv == null) {
                    return null;
                }
                Context zzb2 = zzazv.zzb();
                return zzb2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(zzazw zzazw) {
        synchronized (this.zza) {
            try {
                if (this.zzb == null) {
                    this.zzb = new zzazv();
                }
                this.zzb.zzf(zzazw);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0037, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.zza
            monitor-enter(r0)
            boolean r1 = r3.zzc     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x0036
            android.content.Context r1 = r4.getApplicationContext()     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x000e
            r1 = r4
        L_0x000e:
            boolean r2 = r1 instanceof android.app.Application     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0017
            android.app.Application r1 = (android.app.Application) r1     // Catch:{ all -> 0x0015 }
            goto L_0x0018
        L_0x0015:
            r4 = move-exception
            goto L_0x0038
        L_0x0017:
            r1 = 0
        L_0x0018:
            if (r1 != 0) goto L_0x0023
            java.lang.String r4 = "Can not cast Context to Application"
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0015 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r4)     // Catch:{ all -> 0x0015 }
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x0023:
            com.google.android.gms.internal.ads.zzazv r2 = r3.zzb     // Catch:{ all -> 0x0015 }
            if (r2 != 0) goto L_0x002e
            com.google.android.gms.internal.ads.zzazv r2 = new com.google.android.gms.internal.ads.zzazv     // Catch:{ all -> 0x0015 }
            r2.<init>()     // Catch:{ all -> 0x0015 }
            r3.zzb = r2     // Catch:{ all -> 0x0015 }
        L_0x002e:
            com.google.android.gms.internal.ads.zzazv r2 = r3.zzb     // Catch:{ all -> 0x0015 }
            r2.zzg(r1, r4)     // Catch:{ all -> 0x0015 }
            r4 = 1
            r3.zzc = r4     // Catch:{ all -> 0x0015 }
        L_0x0036:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x0038:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzazx.zzd(android.content.Context):void");
    }

    public final void zze(zzazw zzazw) {
        synchronized (this.zza) {
            try {
                zzazv zzazv = this.zzb;
                if (zzazv != null) {
                    zzazv.zzh(zzazw);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
