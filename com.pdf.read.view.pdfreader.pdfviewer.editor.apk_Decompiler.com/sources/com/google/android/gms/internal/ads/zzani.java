package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

public final class zzani implements zzamz {
    private final zzaod zza;
    private String zzb;
    private zzafb zzc;
    private zzanh zzd;
    private boolean zze;
    private final boolean[] zzf = new boolean[3];
    private final zzanr zzg = new zzanr(32, 128);
    private final zzanr zzh = new zzanr(33, 128);
    private final zzanr zzi = new zzanr(34, 128);
    private final zzanr zzj = new zzanr(39, 128);
    private final zzanr zzk = new zzanr(40, 128);
    private long zzl;
    private long zzm = C.TIME_UNSET;
    private final zzen zzn = new zzen();

    public zzani(zzaod zzaod, String str) {
        this.zza = zzaod;
    }

    private final void zzf(long j, int i, int i2, long j2) {
        int i3 = i2;
        long j3 = j2;
        this.zzd.zza(j, i, this.zze);
        if (!this.zze) {
            zzanr zzanr = this.zzg;
            zzanr.zzd(i3);
            zzanr zzanr2 = this.zzh;
            zzanr2.zzd(i3);
            zzanr zzanr3 = this.zzi;
            zzanr3.zzd(i3);
            if (zzanr.zze() && zzanr2.zze() && zzanr3.zze()) {
                String str = this.zzb;
                int i4 = zzanr.zzb;
                byte[] bArr = new byte[(zzanr2.zzb + i4 + zzanr3.zzb)];
                boolean z = false;
                System.arraycopy(zzanr.zza, 0, bArr, 0, i4);
                System.arraycopy(zzanr2.zza, 0, bArr, zzanr.zzb, zzanr2.zzb);
                System.arraycopy(zzanr3.zza, 0, bArr, zzanr.zzb + zzanr2.zzb, zzanr3.zzb);
                String str2 = null;
                zzfp zzd2 = zzfv.zzd(zzanr2.zza, 3, zzanr2.zzb, (zzfs) null);
                zzfk zzfk = zzd2.zzb;
                if (zzfk != null) {
                    int i5 = zzfk.zzf;
                    int[] iArr = zzfk.zze;
                    int i6 = zzfk.zzd;
                    str2 = zzdk.zzd(zzfk.zza, zzfk.zzb, zzfk.zzc, i6, iArr, i5);
                }
                zzx zzx = new zzx();
                zzx.zzS(str);
                zzx.zzG("video/mp2t");
                zzx.zzah(MimeTypes.VIDEO_H265);
                zzx.zzE(str2);
                zzx.zzam(zzd2.zze);
                zzx.zzQ(zzd2.zzf);
                zzx.zzK(zzd2.zzg);
                zzx.zzJ(zzd2.zzh);
                zzi zzi2 = new zzi();
                zzi2.zzc(zzd2.zzk);
                zzi2.zzb(zzd2.zzl);
                zzi2.zzd(zzd2.zzm);
                zzi2.zzf(zzd2.zzc + 8);
                zzi2.zza(zzd2.zzd + 8);
                zzx.zzF(zzi2.zzg());
                zzx.zzad(zzd2.zzi);
                zzx.zzY(zzd2.zzj);
                zzx.zzZ(zzd2.zza + 1);
                zzx.zzT(Collections.singletonList(bArr));
                zzz zzan = zzx.zzan();
                this.zzc.zzm(zzan);
                int i7 = zzan.zzq;
                if (i7 != -1) {
                    z = true;
                }
                zzfvp.zzl(z);
                this.zza.zzf(i7);
                this.zze = true;
            }
        }
        zzanr zzanr4 = this.zzj;
        if (zzanr4.zzd(i3)) {
            int zzc2 = zzfv.zzc(zzanr4.zza, zzanr4.zzb);
            zzen zzen = this.zzn;
            zzen.zzJ(zzanr4.zza, zzc2);
            zzen.zzM(5);
            this.zza.zzc(j3, zzen);
        }
        zzanr zzanr5 = this.zzk;
        if (zzanr5.zzd(i3)) {
            int zzc3 = zzfv.zzc(zzanr5.zza, zzanr5.zzb);
            zzen zzen2 = this.zzn;
            zzen2.zzJ(zzanr5.zza, zzc3);
            zzen2.zzM(5);
            this.zza.zzc(j3, zzen2);
        }
    }

    private final void zzg(byte[] bArr, int i, int i2) {
        this.zzd.zzb(bArr, i, i2);
        if (!this.zze) {
            this.zzg.zza(bArr, i, i2);
            this.zzh.zza(bArr, i, i2);
            this.zzi.zza(bArr, i, i2);
        }
        this.zzj.zza(bArr, i, i2);
        this.zzk.zza(bArr, i, i2);
    }

    private final void zzh(long j, int i, int i2, long j2) {
        this.zzd.zzd(j, i, i2, j2, this.zze);
        if (!this.zze) {
            this.zzg.zzc(i2);
            this.zzh.zzc(i2);
            this.zzi.zzc(i2);
        }
        this.zzj.zzc(i2);
        this.zzk.zzc(i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(com.google.android.gms.internal.ads.zzen r19) {
        /*
            r18 = this;
            r7 = r18
            r8 = 3
            com.google.android.gms.internal.ads.zzafb r0 = r7.zzc
            com.google.android.gms.internal.ads.zzdd.zzb(r0)
            java.lang.String r0 = com.google.android.gms.internal.ads.zzex.zza
        L_0x000a:
            int r0 = r19.zza()
            if (r0 <= 0) goto L_0x007c
            int r0 = r19.zzc()
            int r9 = r19.zzd()
            byte[] r10 = r19.zzN()
            long r1 = r7.zzl
            int r3 = r19.zza()
            long r3 = (long) r3
            long r1 = r1 + r3
            r7.zzl = r1
            com.google.android.gms.internal.ads.zzafb r1 = r7.zzc
            int r2 = r19.zza()
            r11 = r19
            r1.zzr(r11, r2)
        L_0x0031:
            if (r0 >= r9) goto L_0x000a
            boolean[] r1 = r7.zzf
            int r1 = com.google.android.gms.internal.ads.zzfv.zza(r10, r0, r9, r1)
            if (r1 == r9) goto L_0x0079
            int r2 = r1 + 3
            byte r2 = r10[r2]
            r2 = r2 & 126(0x7e, float:1.77E-43)
            if (r1 <= 0) goto L_0x004d
            int r3 = r1 + -1
            byte r4 = r10[r3]
            if (r4 != 0) goto L_0x004d
            r1 = 4
            r13 = r1
            r12 = r3
            goto L_0x004f
        L_0x004d:
            r12 = r1
            r13 = r8
        L_0x004f:
            int r1 = r12 - r0
            if (r1 <= 0) goto L_0x0056
            r7.zzg(r10, r0, r12)
        L_0x0056:
            int r14 = r9 - r12
            long r3 = r7.zzl
            long r5 = (long) r14
            long r15 = r3 - r5
            if (r1 >= 0) goto L_0x0062
            int r0 = -r1
        L_0x0060:
            r4 = r0
            goto L_0x0064
        L_0x0062:
            r0 = 0
            goto L_0x0060
        L_0x0064:
            int r17 = r2 >> 1
            long r5 = r7.zzm
            r0 = r18
            r1 = r15
            r3 = r14
            r0.zzf(r1, r3, r4, r5)
            long r5 = r7.zzm
            r4 = r17
            r0.zzh(r1, r3, r4, r5)
            int r0 = r12 + r13
            goto L_0x0031
        L_0x0079:
            r7.zzg(r10, r0, r9)
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzani.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    public final void zzb(zzady zzady, zzaon zzaon) {
        zzaon.zzc();
        this.zzb = zzaon.zzb();
        zzafb zzw = zzady.zzw(zzaon.zza(), 2);
        this.zzc = zzw;
        this.zzd = new zzanh(zzw);
        this.zza.zzd(zzady, zzaon);
    }

    public final void zzc(boolean z) {
        zzdd.zzb(this.zzc);
        String str = zzex.zza;
        if (z) {
            this.zza.zze();
            zzf(this.zzl, 0, 0, this.zzm);
            zzh(this.zzl, 0, 48, this.zzm);
        }
    }

    public final void zzd(long j, int i) {
        this.zzm = j;
    }

    public final void zze() {
        this.zzl = 0;
        this.zzm = C.TIME_UNSET;
        zzfv.zzi(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        this.zza.zzb();
        zzanh zzanh = this.zzd;
        if (zzanh != null) {
            zzanh.zzc();
        }
    }
}
