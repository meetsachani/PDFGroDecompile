package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

public final class zzow implements zzpf {
    public static final zzfwh zza = new zzou();
    private static final Random zzb = new Random();
    /* access modifiers changed from: private */
    public final zzbk zzc;
    /* access modifiers changed from: private */
    public final zzbj zzd;
    private final HashMap zze;
    private zzpe zzf;
    private zzbl zzg;
    @Nullable
    private String zzh;
    private long zzi;

    public zzow() {
        throw null;
    }

    /* access modifiers changed from: private */
    public final long zzl() {
        zzov zzov = (zzov) this.zze.get(this.zzh);
        return (zzov == null || zzov.zzd == -1) ? this.zzi + 1 : zzov.zzd;
    }

    private final zzov zzm(int i, @Nullable zzvh zzvh) {
        int i2;
        HashMap hashMap = this.zze;
        long j = Long.MAX_VALUE;
        zzov zzov = null;
        for (zzov zzov2 : hashMap.values()) {
            zzov2.zzg(i, zzvh);
            if (zzov2.zzj(i, zzvh)) {
                long zzb2 = zzov2.zzd;
                if (zzb2 == -1 || zzb2 < j) {
                    zzov = zzov2;
                    j = zzb2;
                } else if (i2 == 0) {
                    String str = zzex.zza;
                    if (!(zzov.zze == null || zzov2.zze == null)) {
                        zzov = zzov2;
                    }
                }
            }
        }
        if (zzov != null) {
            return zzov;
        }
        String zzn = zzn();
        zzov zzov3 = new zzov(this, zzn, i, zzvh);
        hashMap.put(zzn, zzov3);
        return zzov3;
    }

    /* access modifiers changed from: private */
    public static String zzn() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private final void zzo(zzov zzov) {
        if (zzov.zzd != -1) {
            this.zzi = zzov.zzd;
        }
        this.zzh = null;
    }

    private final void zzp(zzmp zzmp) {
        if (zzmp.zzb.zzo()) {
            String str = this.zzh;
            if (str != null) {
                zzov zzov = (zzov) this.zze.get(str);
                zzov.getClass();
                zzo(zzov);
                return;
            }
            return;
        }
        zzov zzov2 = (zzov) this.zze.get(this.zzh);
        int i = zzmp.zzc;
        zzvh zzvh = zzmp.zzd;
        zzov zzm = zzm(i, zzvh);
        this.zzh = zzm.zzb;
        zzi(zzmp);
        if (zzvh != null && zzvh.zzb()) {
            if (zzov2 != null) {
                if (zzov2.zzd == zzvh.zzd && zzov2.zze != null && zzov2.zze.zzb == zzvh.zzb && zzov2.zze.zzc == zzvh.zzc) {
                    return;
                }
            }
            String unused = zzm(i, new zzvh(zzvh.zza, zzvh.zzd)).zzb;
            String unused2 = zzm.zzb;
        }
    }

    @Nullable
    public final synchronized String zze() {
        return this.zzh;
    }

    public final synchronized String zzf(zzbl zzbl, zzvh zzvh) {
        return zzm(zzbl.zzn(zzvh.zza, this.zzd).zzc, zzvh).zzb;
    }

    public final synchronized void zzg(zzmp zzmp) {
        zzpe zzpe;
        try {
            String str = this.zzh;
            if (str != null) {
                zzov zzov = (zzov) this.zze.get(str);
                zzov.getClass();
                zzo(zzov);
            }
            Iterator it2 = this.zze.values().iterator();
            while (it2.hasNext()) {
                zzov zzov2 = (zzov) it2.next();
                it2.remove();
                if (zzov2.zzf && (zzpe = this.zzf) != null) {
                    zzpe.zzv(zzmp, zzov2.zzb, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zzh(zzpe zzpe) {
        this.zzf = zzpe;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzi(com.google.android.gms.internal.ads.zzmp r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzpe r0 = r9.zzf     // Catch:{ all -> 0x003d }
            r0.getClass()
            com.google.android.gms.internal.ads.zzbl r0 = r10.zzb     // Catch:{ all -> 0x003d }
            boolean r1 = r0.zzo()     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0010
            goto L_0x00b6
        L_0x0010:
            com.google.android.gms.internal.ads.zzvh r1 = r10.zzd     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0040
            long r2 = r9.zzl()     // Catch:{ all -> 0x003d }
            long r4 = r1.zzd     // Catch:{ all -> 0x003d }
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x00b6
            java.util.HashMap r2 = r9.zze     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r9.zzh     // Catch:{ all -> 0x003d }
            java.lang.Object r2 = r2.get(r3)     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzov r2 = (com.google.android.gms.internal.ads.zzov) r2     // Catch:{ all -> 0x003d }
            if (r2 == 0) goto L_0x0040
            long r3 = r2.zzd     // Catch:{ all -> 0x003d }
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0040
            int r2 = r2.zzc     // Catch:{ all -> 0x003d }
            int r3 = r10.zzc     // Catch:{ all -> 0x003d }
            if (r2 != r3) goto L_0x00b6
            goto L_0x0040
        L_0x003d:
            r10 = move-exception
            goto L_0x00b8
        L_0x0040:
            int r2 = r10.zzc     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzov r3 = r9.zzm(r2, r1)     // Catch:{ all -> 0x003d }
            java.lang.String r4 = r9.zzh     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x0050
            java.lang.String r4 = r3.zzb     // Catch:{ all -> 0x003d }
            r9.zzh = r4     // Catch:{ all -> 0x003d }
        L_0x0050:
            r4 = 1
            if (r1 == 0) goto L_0x008a
            boolean r5 = r1.zzb()     // Catch:{ all -> 0x003d }
            if (r5 == 0) goto L_0x008a
            java.lang.Object r5 = r1.zza     // Catch:{ all -> 0x003d }
            long r6 = r1.zzd     // Catch:{ all -> 0x003d }
            int r1 = r1.zzb     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzvh r8 = new com.google.android.gms.internal.ads.zzvh     // Catch:{ all -> 0x003d }
            r8.<init>(r5, r6, r1)     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzov r2 = r9.zzm(r2, r8)     // Catch:{ all -> 0x003d }
            boolean r6 = r2.zzf     // Catch:{ all -> 0x003d }
            if (r6 != 0) goto L_0x008a
            r2.zzf = true     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzbj r6 = r9.zzd     // Catch:{ all -> 0x003d }
            r0.zzn(r5, r6)     // Catch:{ all -> 0x003d }
            r6.zzg(r1)     // Catch:{ all -> 0x003d }
            r0 = 0
            long r5 = com.google.android.gms.internal.ads.zzex.zzv(r0)     // Catch:{ all -> 0x003d }
            long r7 = com.google.android.gms.internal.ads.zzex.zzv(r0)     // Catch:{ all -> 0x003d }
            long r5 = r5 + r7
            java.lang.Math.max(r0, r5)     // Catch:{ all -> 0x003d }
            java.lang.String unused = r2.zzb     // Catch:{ all -> 0x003d }
        L_0x008a:
            boolean r0 = r3.zzf     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x0096
            r3.zzf = true     // Catch:{ all -> 0x003d }
            java.lang.String unused = r3.zzb     // Catch:{ all -> 0x003d }
        L_0x0096:
            java.lang.String r0 = r3.zzb     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r9.zzh     // Catch:{ all -> 0x003d }
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x00b6
            boolean r0 = r3.zzg     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x00b6
            r3.zzg = true     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.zzpe r0 = r9.zzf     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r3.zzb     // Catch:{ all -> 0x003d }
            r0.zzu(r10, r1)     // Catch:{ all -> 0x003d }
            monitor-exit(r9)
            return
        L_0x00b6:
            monitor-exit(r9)
            return
        L_0x00b8:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzow.zzi(com.google.android.gms.internal.ads.zzmp):void");
    }

    public final synchronized void zzj(zzmp zzmp, int i) {
        try {
            this.zzf.getClass();
            Iterator it2 = this.zze.values().iterator();
            while (it2.hasNext()) {
                zzov zzov = (zzov) it2.next();
                if (zzov.zzk(zzmp)) {
                    it2.remove();
                    if (zzov.zzf) {
                        boolean equals = zzov.zzb.equals(this.zzh);
                        boolean z = false;
                        if (i == 0 && equals && zzov.zzg) {
                            z = true;
                        }
                        if (equals) {
                            zzo(zzov);
                        }
                        this.zzf.zzv(zzmp, zzov.zzb, z);
                    }
                }
            }
            zzp(zzmp);
        } finally {
        }
    }

    public final synchronized void zzk(zzmp zzmp) {
        try {
            this.zzf.getClass();
            zzbl zzbl = this.zzg;
            this.zzg = zzmp.zzb;
            Iterator it2 = this.zze.values().iterator();
            while (it2.hasNext()) {
                zzov zzov = (zzov) it2.next();
                if (zzov.zzl(zzbl, this.zzg)) {
                    if (zzov.zzk(zzmp)) {
                    }
                }
                it2.remove();
                if (zzov.zzf) {
                    if (zzov.zzb.equals(this.zzh)) {
                        zzo(zzov);
                    }
                    this.zzf.zzv(zzmp, zzov.zzb, false);
                }
            }
            zzp(zzmp);
        } finally {
        }
    }

    public zzow(zzfwh zzfwh) {
        this.zzc = new zzbk();
        this.zzd = new zzbj();
        this.zze = new HashMap();
        this.zzg = zzbl.zza;
        this.zzi = -1;
    }
}
