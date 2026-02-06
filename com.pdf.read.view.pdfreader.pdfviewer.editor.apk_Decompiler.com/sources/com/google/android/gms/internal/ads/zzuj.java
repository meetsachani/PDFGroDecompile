package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

public final class zzuj implements zzwa {
    private final zzaea zza;
    @Nullable
    private zzadv zzb;
    @Nullable
    private zzadw zzc;

    public zzuj(zzaea zzaea) {
        this.zza = zzaea;
    }

    public final int zza(zzaer zzaer) throws IOException {
        zzadv zzadv = this.zzb;
        zzadv.getClass();
        zzadw zzadw = this.zzc;
        zzadw.getClass();
        return zzadv.zzb(zzadw, zzaer);
    }

    public final long zzb() {
        zzadw zzadw = this.zzc;
        if (zzadw != null) {
            return zzadw.zzf();
        }
        return -1;
    }

    public final void zzc() {
        zzadv zzadv = this.zzb;
        if (zzadv != null && (zzadv instanceof zzaie)) {
            ((zzaie) zzadv).zza();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        if (r0.zzf() != r11) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004f, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0075, code lost:
        if (r0.zzf() != r11) goto L_0x004f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(com.google.android.gms.internal.ads.zzl r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, com.google.android.gms.internal.ads.zzady r15) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzadl r6 = new com.google.android.gms.internal.ads.zzadl
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.zzc = r6
            com.google.android.gms.internal.ads.zzadv r8 = r7.zzb
            if (r8 == 0) goto L_0x0010
            return
        L_0x0010:
            com.google.android.gms.internal.ads.zzaea r8 = r7.zza
            com.google.android.gms.internal.ads.zzadv[] r8 = r8.zza(r9, r10)
            int r10 = r8.length
            com.google.android.gms.internal.ads.zzfyn r13 = com.google.android.gms.internal.ads.zzfyq.zzi(r10)
            r14 = 0
            r0 = 1
            if (r10 != r0) goto L_0x0024
            r8 = r8[r14]
            r7.zzb = r8
            goto L_0x007f
        L_0x0024:
            r1 = r14
        L_0x0025:
            if (r1 >= r10) goto L_0x007b
            r2 = r8[r1]
            boolean r3 = r2.zzi(r6)     // Catch:{ EOFException -> 0x006b, all -> 0x0038 }
            if (r3 == 0) goto L_0x003a
            r7.zzb = r2     // Catch:{ EOFException -> 0x006b, all -> 0x0038 }
            com.google.android.gms.internal.ads.zzdd.zzf(r0)
            r6.zzj()
            goto L_0x007b
        L_0x0038:
            r8 = move-exception
            goto L_0x0057
        L_0x003a:
            java.util.List r2 = r2.zzd()     // Catch:{ EOFException -> 0x006b, all -> 0x0038 }
            r13.zzh(r2)     // Catch:{ EOFException -> 0x006b, all -> 0x0038 }
            com.google.android.gms.internal.ads.zzadv r2 = r7.zzb
            if (r2 != 0) goto L_0x004d
            long r2 = r6.zzf()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x004f
        L_0x004d:
            r2 = r0
            goto L_0x0050
        L_0x004f:
            r2 = r14
        L_0x0050:
            com.google.android.gms.internal.ads.zzdd.zzf(r2)
            r6.zzj()
            goto L_0x0078
        L_0x0057:
            com.google.android.gms.internal.ads.zzadv r9 = r7.zzb
            if (r9 != 0) goto L_0x0063
            long r9 = r6.zzf()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L_0x0064
        L_0x0063:
            r14 = r0
        L_0x0064:
            com.google.android.gms.internal.ads.zzdd.zzf(r14)
            r6.zzj()
            throw r8
        L_0x006b:
            com.google.android.gms.internal.ads.zzadv r2 = r7.zzb
            if (r2 != 0) goto L_0x004d
            long r2 = r6.zzf()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x004f
            goto L_0x004d
        L_0x0078:
            int r1 = r1 + 1
            goto L_0x0025
        L_0x007b:
            com.google.android.gms.internal.ads.zzadv r10 = r7.zzb
            if (r10 == 0) goto L_0x0085
        L_0x007f:
            com.google.android.gms.internal.ads.zzadv r8 = r7.zzb
            r8.zze(r15)
            return
        L_0x0085:
            com.google.android.gms.internal.ads.zzxl r10 = new com.google.android.gms.internal.ads.zzxl
            com.google.android.gms.internal.ads.zzfyq r8 = com.google.android.gms.internal.ads.zzfyq.zzm(r8)
            com.google.android.gms.internal.ads.zzui r11 = new com.google.android.gms.internal.ads.zzui
            r11.<init>()
            java.util.List r8 = com.google.android.gms.internal.ads.zzfzg.zzc(r8, r11)
            java.util.Iterator r8 = r8.iterator()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = ", "
            com.google.android.gms.internal.ads.zzfvh.zzc(r11, r8, r12)
            java.lang.String r8 = r11.toString()
            java.lang.String r11 = "None of the available extractors ("
            java.lang.String r12 = ") could read the stream."
            java.lang.String r8 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r11, r8, r12)
            com.google.android.gms.internal.ads.zzfyq r11 = r13.zzi()
            r10.<init>(r8, r9, r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuj.zzd(com.google.android.gms.internal.ads.zzl, android.net.Uri, java.util.Map, long, long, com.google.android.gms.internal.ads.zzady):void");
    }

    public final void zze() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    public final void zzf(long j, long j2) {
        zzadv zzadv = this.zzb;
        zzadv.getClass();
        zzadv.zzf(j, j2);
    }
}
