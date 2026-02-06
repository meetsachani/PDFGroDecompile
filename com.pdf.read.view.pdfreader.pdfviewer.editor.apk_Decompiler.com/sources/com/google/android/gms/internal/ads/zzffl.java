package com.google.android.gms.internal.ads;

import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzffl {
    private final zzffe zza;
    private final C5537OooOoOO zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public zzffl(zzfej zzfej, zzffd zzffd, zzffe zzffe) {
        this.zza = zzffe;
        this.zzb = zzgdn.zzf(zzgdn.zzn(zzffd.zza(zzffe), new zzffj(this, zzffd, zzfej, zzffe), zzffe.zzb()), Exception.class, new zzffk(this, zzffd), zzffe.zzb());
    }

    public static /* synthetic */ C5537OooOoOO zza(zzffl zzffl, zzffd zzffd, Exception exc) {
        synchronized (zzffl) {
            zzffl.zzd = true;
            throw exc;
        }
    }

    public static /* synthetic */ C5537OooOoOO zzb(zzffl zzffl, zzffd zzffd, zzfej zzfej, zzffe zzffe, zzfes zzfes) {
        C5537OooOoOO oooOoOO;
        synchronized (zzffl) {
            try {
                zzffl.zzd = true;
                zzffd.zzb(zzfes);
                if (!zzffl.zzc) {
                    zzfej.zzd(zzffe.zza(), zzfes);
                    oooOoOO = zzgdn.zzh((Object) null);
                } else {
                    oooOoOO = zzgdn.zzh(new zzffc(zzfes, zzffe));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOoOO;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized oOOO0O0O.o0Ooooo0.C5537OooOoOO zzc(com.google.android.gms.internal.ads.zzffe r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.zzd     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x002f
            boolean r0 = r2.zzc     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x000a
            goto L_0x002f
        L_0x000a:
            com.google.android.gms.internal.ads.zzffe r0 = r2.zza     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzfet r1 = r0.zza()     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.zzfet r1 = r3.zza()     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.zzfet r0 = r0.zza()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.zzfet r3 = r3.zza()     // Catch:{ all -> 0x002d }
            boolean r3 = r0.equals(r3)     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x002f
            r3 = 1
            r2.zzc = r3     // Catch:{ all -> 0x002d }
            oOOO0O0O.o0Ooooo0.OooOoOO r3 = r2.zzb     // Catch:{ all -> 0x002d }
            monitor-exit(r2)
            return r3
        L_0x002d:
            r3 = move-exception
            goto L_0x0032
        L_0x002f:
            monitor-exit(r2)
            r3 = 0
            return r3
        L_0x0032:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzffl.zzc(com.google.android.gms.internal.ads.zzffe):oOOO0O0O.o0Ooooo0.OooOoOO");
    }

    public final synchronized void zzd(zzgdj zzgdj) {
        zzffi zzffi = new zzffi();
        zzffe zzffe = this.zza;
        zzgdn.zzr(zzgdn.zzn(this.zzb, zzffi, zzffe.zzb()), zzgdj, zzffe.zzb());
    }
}
