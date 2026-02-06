package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

public final class zzang implements zzamz {
    private final zzaod zza;
    private final String zzb = "video/mp2t";
    private final zzanr zzc = new zzanr(7, 128);
    private final zzanr zzd = new zzanr(8, 128);
    private final zzanr zze = new zzanr(6, 128);
    private long zzf;
    private final boolean[] zzg = new boolean[3];
    private String zzh;
    private zzafb zzi;
    private zzanf zzj;
    private boolean zzk;
    private long zzl = C.TIME_UNSET;
    private boolean zzm;
    private final zzen zzn = new zzen();

    public zzang(zzaod zzaod, boolean z, boolean z2, String str) {
        this.zza = zzaod;
    }

    private final void zzf(long j, int i, int i2, long j2) {
        int i3 = i2;
        if (!this.zzk) {
            zzanr zzanr = this.zzc;
            zzanr.zzd(i3);
            zzanr zzanr2 = this.zzd;
            zzanr2.zzd(i3);
            if (!this.zzk) {
                if (zzanr.zze() && zzanr2.zze()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(zzanr.zza, zzanr.zzb));
                    arrayList.add(Arrays.copyOf(zzanr2.zza, zzanr2.zzb));
                    zzfu zzg2 = zzfv.zzg(zzanr.zza, 4, zzanr.zzb);
                    zzft zzf2 = zzfv.zzf(zzanr2.zza, 4, zzanr2.zzb);
                    String zzc2 = zzdk.zzc(zzg2.zza, zzg2.zzb, zzg2.zzc);
                    zzafb zzafb = this.zzi;
                    zzx zzx = new zzx();
                    zzx.zzS(this.zzh);
                    zzx.zzG(this.zzb);
                    zzx.zzah(MimeTypes.VIDEO_H264);
                    zzx.zzE(zzc2);
                    zzx.zzam(zzg2.zze);
                    zzx.zzQ(zzg2.zzf);
                    zzi zzi2 = new zzi();
                    zzi2.zzc(zzg2.zzj);
                    zzi2.zzb(zzg2.zzk);
                    zzi2.zzd(zzg2.zzl);
                    zzi2.zzf(zzg2.zzh + 8);
                    zzi2.zza(zzg2.zzi + 8);
                    zzx.zzF(zzi2.zzg());
                    zzx.zzad(zzg2.zzg);
                    zzx.zzT(arrayList);
                    int i4 = zzg2.zzm;
                    zzx.zzY(i4);
                    zzafb.zzm(zzx.zzan());
                    this.zzk = true;
                    this.zza.zzf(i4);
                    this.zzj.zzb(zzg2);
                    this.zzj.zza(zzf2);
                    zzanr.zzb();
                    zzanr2.zzb();
                }
            } else if (zzanr.zze()) {
                zzfu zzg3 = zzfv.zzg(zzanr.zza, 4, zzanr.zzb);
                this.zza.zzf(zzg3.zzm);
                this.zzj.zzb(zzg3);
                zzanr.zzb();
            } else if (zzanr2.zze()) {
                this.zzj.zza(zzfv.zzf(zzanr2.zza, 4, zzanr2.zzb));
                zzanr2.zzb();
            }
        }
        zzanr zzanr3 = this.zze;
        if (zzanr3.zzd(i3)) {
            int zzc3 = zzfv.zzc(zzanr3.zza, zzanr3.zzb);
            zzen zzen = this.zzn;
            zzen.zzJ(zzanr3.zza, zzc3);
            zzen.zzL(4);
            this.zza.zzc(j2, zzen);
        }
        long j3 = j;
        int i5 = i;
        if (this.zzj.zze(j, i, this.zzk)) {
            this.zzm = false;
        }
    }

    private final void zzg(byte[] bArr, int i, int i2) {
        if (!this.zzk) {
            this.zzc.zza(bArr, i, i2);
            this.zzd.zza(bArr, i, i2);
        }
        this.zze.zza(bArr, i, i2);
    }

    private final void zzh(long j, int i, long j2) {
        if (!this.zzk) {
            this.zzc.zzc(i);
            this.zzd.zzc(i);
        }
        this.zze.zzc(i);
        this.zzj.zzd(j, i, j2, this.zzm);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(com.google.android.gms.internal.ads.zzen r17) {
        /*
            r16 = this;
            r7 = r16
            r8 = 3
            com.google.android.gms.internal.ads.zzafb r0 = r7.zzi
            com.google.android.gms.internal.ads.zzdd.zzb(r0)
            java.lang.String r0 = com.google.android.gms.internal.ads.zzex.zza
            int r0 = r17.zzc()
            int r9 = r17.zzd()
            byte[] r10 = r17.zzN()
            long r1 = r7.zzf
            int r3 = r17.zza()
            long r3 = (long) r3
            long r1 = r1 + r3
            r7.zzf = r1
            com.google.android.gms.internal.ads.zzafb r1 = r7.zzi
            int r2 = r17.zza()
            r3 = r17
            r1.zzr(r3, r2)
        L_0x002b:
            boolean[] r1 = r7.zzg
            int r1 = com.google.android.gms.internal.ads.zzfv.zza(r10, r0, r9, r1)
            if (r1 == r9) goto L_0x006d
            int r2 = r1 + 3
            byte r2 = r10[r2]
            r11 = r2 & 31
            if (r1 <= 0) goto L_0x0045
            int r2 = r1 + -1
            byte r3 = r10[r2]
            if (r3 != 0) goto L_0x0045
            r1 = 4
            r13 = r1
            r12 = r2
            goto L_0x0047
        L_0x0045:
            r12 = r1
            r13 = r8
        L_0x0047:
            int r1 = r12 - r0
            if (r1 <= 0) goto L_0x004e
            r7.zzg(r10, r0, r12)
        L_0x004e:
            int r3 = r9 - r12
            long r4 = r7.zzf
            long r14 = (long) r3
            long r14 = r4 - r14
            if (r1 >= 0) goto L_0x005a
            int r0 = -r1
        L_0x0058:
            r4 = r0
            goto L_0x005c
        L_0x005a:
            r0 = 0
            goto L_0x0058
        L_0x005c:
            long r5 = r7.zzl
            r0 = r16
            r1 = r14
            r0.zzf(r1, r3, r4, r5)
            long r4 = r7.zzl
            r3 = r11
            r0.zzh(r1, r3, r4)
            int r0 = r12 + r13
            goto L_0x002b
        L_0x006d:
            r7.zzg(r10, r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzang.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    public final void zzb(zzady zzady, zzaon zzaon) {
        zzaon.zzc();
        this.zzh = zzaon.zzb();
        zzafb zzw = zzady.zzw(zzaon.zza(), 2);
        this.zzi = zzw;
        this.zzj = new zzanf(zzw, false, false);
        this.zza.zzd(zzady, zzaon);
    }

    public final void zzc(boolean z) {
        zzdd.zzb(this.zzi);
        String str = zzex.zza;
        if (z) {
            this.zza.zze();
            zzf(this.zzf, 0, 0, this.zzl);
            zzh(this.zzf, 9, this.zzl);
            zzf(this.zzf, 0, 0, this.zzl);
        }
    }

    public final void zzd(long j, int i) {
        this.zzl = j;
        int i2 = i & 2;
        this.zzm = (i2 != 0) | this.zzm;
    }

    public final void zze() {
        this.zzf = 0;
        this.zzm = false;
        this.zzl = C.TIME_UNSET;
        zzfv.zzi(this.zzg);
        this.zzc.zzb();
        this.zzd.zzb();
        this.zze.zzb();
        this.zza.zzb();
        zzanf zzanf = this.zzj;
        if (zzanf != null) {
            zzanf.zzc();
        }
    }
}
