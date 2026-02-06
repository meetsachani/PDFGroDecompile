package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

public final class zzamv implements zzamz {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final zzem zzc = new zzem(new byte[7], 7);
    private final zzen zzd = new zzen(Arrays.copyOf(zza, 10));
    @Nullable
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzafb zzi;
    private zzafb zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzp = -1;
    private int zzq = -1;
    private int zzr;
    private boolean zzs;
    private long zzt = C.TIME_UNSET;
    private int zzu;
    private long zzv = C.TIME_UNSET;
    private zzafb zzw;
    private long zzx;

    public zzamv(boolean z, @Nullable String str, int i, String str2) {
        this.zzb = z;
        this.zze = str;
        this.zzf = i;
        this.zzg = str2;
        zzh();
    }

    public static boolean zzf(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzh();
    }

    private final void zzh() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzi() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private final void zzj(zzafb zzafb, long j, int i, int i2) {
        this.zzk = 4;
        this.zzl = i;
        this.zzw = zzafb;
        this.zzx = j;
        this.zzu = i2;
    }

    private final boolean zzk(zzen zzen, byte[] bArr, int i) {
        int min = Math.min(zzen.zza(), i - this.zzl);
        zzen.zzH(bArr, this.zzl, min);
        int i2 = this.zzl + min;
        this.zzl = i2;
        return i2 == i;
    }

    private static final boolean zzl(byte b2, byte b3) {
        return zzf((b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | PublisherCallbacks.NORMAL_FLOW);
    }

    private static final boolean zzm(zzen zzen, byte[] bArr, int i) {
        if (zzen.zza() < i) {
            return false;
        }
        zzen.zzH(bArr, 0, i);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v50, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v54, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v55, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(com.google.android.gms.internal.ads.zzen r21) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r20 = this;
            r6 = r20
            r7 = r21
            r8 = 0
            r9 = -1
            r10 = 2
            r11 = 1
            com.google.android.gms.internal.ads.zzafb r0 = r6.zzi
            r0.getClass()
            java.lang.String r0 = com.google.android.gms.internal.ads.zzex.zza
        L_0x000f:
            int r0 = r21.zza()
            if (r0 <= 0) goto L_0x02c6
            int r0 = r6.zzk
            r1 = 13
            r2 = 7
            r3 = 4
            r4 = 3
            if (r0 == 0) goto L_0x0192
            if (r0 == r11) goto L_0x0159
            r5 = 10
            if (r0 == r10) goto L_0x0131
            if (r0 == r4) goto L_0x006d
            int r0 = r21.zza()
            int r1 = r6.zzu
            int r2 = r6.zzl
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.google.android.gms.internal.ads.zzafb r1 = r6.zzw
            r1.zzr(r7, r0)
            int r1 = r6.zzl
            int r1 = r1 + r0
            r6.zzl = r1
            int r0 = r6.zzu
            if (r1 != r0) goto L_0x000f
            long r0 = r6.zzv
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x004e
            r0 = r11
            goto L_0x004f
        L_0x004e:
            r0 = r8
        L_0x004f:
            com.google.android.gms.internal.ads.zzdd.zzf(r0)
            com.google.android.gms.internal.ads.zzafb r12 = r6.zzw
            long r13 = r6.zzv
            int r0 = r6.zzu
            r17 = 0
            r18 = 0
            r15 = 1
            r16 = r0
            r12.zzt(r13, r15, r16, r17, r18)
            long r0 = r6.zzv
            long r2 = r6.zzx
            long r0 = r0 + r2
            r6.zzv = r0
            r20.zzh()
            goto L_0x000f
        L_0x006d:
            boolean r0 = r6.zzn
            r12 = 5
            if (r11 == r0) goto L_0x0074
            r0 = r12
            goto L_0x0075
        L_0x0074:
            r0 = r2
        L_0x0075:
            com.google.android.gms.internal.ads.zzem r13 = r6.zzc
            byte[] r14 = r13.zza
            boolean r0 = r6.zzk(r7, r14, r0)
            if (r0 == 0) goto L_0x000f
            r13.zzl(r8)
            boolean r0 = r6.zzs
            if (r0 != 0) goto L_0x0110
            int r0 = r13.zzd(r10)
            int r0 = r0 + r11
            if (r0 == r10) goto L_0x00a5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r14 = "Detected audio object type: "
            r5.<init>(r14)
            r5.append(r0)
            java.lang.String r0 = ", but assuming AAC LC."
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r5 = "AdtsReader"
            com.google.android.gms.internal.ads.zzea.zzf(r5, r0)
        L_0x00a5:
            r13.zzn(r12)
            int r0 = r13.zzd(r4)
            int r5 = r6.zzq
            int r12 = r5 >> 1
            r12 = r12 & r2
            r12 = r12 | 16
            byte r12 = (byte) r12
            int r2 = r5 << 7
            int r0 = r0 << r4
            r2 = r2 & 128(0x80, float:1.794E-43)
            r0 = r0 & 120(0x78, float:1.68E-43)
            r0 = r0 | r2
            byte r0 = (byte) r0
            byte[] r2 = new byte[r10]
            r2[r8] = r12
            r2[r11] = r0
            com.google.android.gms.internal.ads.zzacp r0 = com.google.android.gms.internal.ads.zzacr.zza(r2)
            com.google.android.gms.internal.ads.zzx r4 = new com.google.android.gms.internal.ads.zzx
            r4.<init>()
            java.lang.String r5 = r6.zzh
            r4.zzS(r5)
            java.lang.String r5 = r6.zzg
            r4.zzG(r5)
            java.lang.String r5 = "audio/mp4a-latm"
            r4.zzah(r5)
            java.lang.String r5 = r0.zzc
            r4.zzE(r5)
            int r5 = r0.zzb
            r4.zzD(r5)
            int r0 = r0.zza
            r4.zzai(r0)
            java.util.List r0 = java.util.Collections.singletonList(r2)
            r4.zzT(r0)
            java.lang.String r0 = r6.zze
            r4.zzW(r0)
            int r0 = r6.zzf
            r4.zzaf(r0)
            com.google.android.gms.internal.ads.zzz r0 = r4.zzan()
            int r2 = r0.zzH
            long r4 = (long) r2
            r14 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r14 = r14 / r4
            r6.zzt = r14
            com.google.android.gms.internal.ads.zzafb r2 = r6.zzi
            r2.zzm(r0)
            r6.zzs = r11
            goto L_0x0113
        L_0x0110:
            r13.zzn(r5)
        L_0x0113:
            r13.zzn(r3)
            int r0 = r13.zzd(r1)
            int r1 = r0 + -7
            boolean r2 = r6.zzn
            if (r2 == 0) goto L_0x0124
            int r0 = r0 + -9
            r5 = r0
            goto L_0x0125
        L_0x0124:
            r5 = r1
        L_0x0125:
            com.google.android.gms.internal.ads.zzafb r1 = r6.zzi
            long r2 = r6.zzt
            r4 = 0
            r0 = r20
            r0.zzj(r1, r2, r4, r5)
            goto L_0x000f
        L_0x0131:
            com.google.android.gms.internal.ads.zzen r0 = r6.zzd
            byte[] r1 = r0.zzN()
            boolean r1 = r6.zzk(r7, r1, r5)
            if (r1 == 0) goto L_0x000f
            com.google.android.gms.internal.ads.zzafb r1 = r6.zzj
            r1.zzr(r0, r5)
            r1 = 6
            r0.zzL(r1)
            com.google.android.gms.internal.ads.zzafb r1 = r6.zzj
            int r0 = r0.zzl()
            r4 = 10
            int r5 = r0 + 10
            r2 = 0
            r0 = r20
            r0.zzj(r1, r2, r4, r5)
            goto L_0x000f
        L_0x0159:
            int r0 = r21.zza()
            if (r0 == 0) goto L_0x000f
            com.google.android.gms.internal.ads.zzem r0 = r6.zzc
            byte[] r1 = r0.zza
            byte[] r2 = r21.zzN()
            int r4 = r21.zzc()
            byte r2 = r2[r4]
            r1[r8] = r2
            r0.zzl(r10)
            int r0 = r0.zzd(r3)
            int r1 = r6.zzq
            if (r1 == r9) goto L_0x0181
            if (r0 == r1) goto L_0x0181
            r20.zzg()
            goto L_0x000f
        L_0x0181:
            boolean r1 = r6.zzo
            if (r1 != 0) goto L_0x018d
            r6.zzo = r11
            int r1 = r6.zzr
            r6.zzp = r1
            r6.zzq = r0
        L_0x018d:
            r20.zzi()
            goto L_0x000f
        L_0x0192:
            byte[] r0 = r21.zzN()
            int r5 = r21.zzc()
            int r12 = r21.zzd()
        L_0x019e:
            if (r5 >= r12) goto L_0x02bf
            int r13 = r5 + 1
            byte r14 = r0[r5]
            r15 = r14 & 255(0xff, float:3.57E-43)
            int r8 = r6.zzm
            r4 = 512(0x200, float:7.175E-43)
            if (r8 != r4) goto L_0x0266
            byte r8 = (byte) r15
            boolean r8 = zzl(r9, r8)
            if (r8 == 0) goto L_0x0266
            boolean r8 = r6.zzo
            if (r8 != 0) goto L_0x0242
            int r8 = r5 + -1
            r7.zzL(r5)
            com.google.android.gms.internal.ads.zzem r4 = r6.zzc
            byte[] r2 = r4.zza
            boolean r2 = zzm(r7, r2, r11)
            if (r2 != 0) goto L_0x01c9
        L_0x01c6:
            r10 = 7
            goto L_0x0267
        L_0x01c9:
            r4.zzl(r3)
            int r2 = r4.zzd(r11)
            int r1 = r6.zzp
            if (r1 == r9) goto L_0x01d6
            if (r2 != r1) goto L_0x01c6
        L_0x01d6:
            int r1 = r6.zzq
            if (r1 == r9) goto L_0x01f3
            byte[] r1 = r4.zza
            boolean r1 = zzm(r7, r1, r11)
            if (r1 != 0) goto L_0x01e3
            goto L_0x0242
        L_0x01e3:
            r4.zzl(r10)
            int r1 = r4.zzd(r3)
            int r10 = r6.zzq
            if (r1 != r10) goto L_0x01c6
            int r1 = r5 + 1
            r7.zzL(r1)
        L_0x01f3:
            byte[] r1 = r4.zza
            boolean r1 = zzm(r7, r1, r3)
            if (r1 == 0) goto L_0x0242
            r1 = 14
            r4.zzl(r1)
            r1 = 13
            int r4 = r4.zzd(r1)
            r10 = 7
            if (r4 < r10) goto L_0x0267
            byte[] r19 = r21.zzN()
            int r1 = r21.zzd()
            int r8 = r8 + r4
            if (r8 >= r1) goto L_0x0242
            byte r4 = r19[r8]
            if (r4 != r9) goto L_0x022a
            int r8 = r8 + r11
            if (r8 == r1) goto L_0x0242
            byte r1 = r19[r8]
            boolean r4 = zzl(r9, r1)
            if (r4 == 0) goto L_0x0267
            r1 = r1 & 8
            r4 = 3
            int r1 = r1 >> r4
            if (r1 != r2) goto L_0x0267
            goto L_0x0242
        L_0x022a:
            r2 = 73
            if (r4 != r2) goto L_0x0267
            int r2 = r8 + 1
            if (r2 == r1) goto L_0x0242
            byte r2 = r19[r2]
            r4 = 68
            if (r2 != r4) goto L_0x0267
            r2 = 2
            int r8 = r8 + r2
            if (r8 == r1) goto L_0x0242
            byte r1 = r19[r8]
            r2 = 51
            if (r1 != r2) goto L_0x0267
        L_0x0242:
            r0 = r14 & 8
            r1 = 3
            int r0 = r0 >> r1
            r6.zzr = r0
            r0 = r14 & 1
            r0 = r0 ^ r11
            if (r11 == r0) goto L_0x024f
            r0 = 0
            goto L_0x0250
        L_0x024f:
            r0 = r11
        L_0x0250:
            r6.zzn = r0
            boolean r0 = r6.zzo
            if (r0 != 0) goto L_0x025c
            r6.zzk = r11
            r0 = 0
            r6.zzl = r0
            goto L_0x025f
        L_0x025c:
            r20.zzi()
        L_0x025f:
            r7.zzL(r13)
            r8 = 0
            r10 = 2
            goto L_0x000f
        L_0x0266:
            r10 = r2
        L_0x0267:
            int r1 = r6.zzm
            r2 = r1 | r15
            r4 = 329(0x149, float:4.61E-43)
            if (r2 == r4) goto L_0x02b0
            r4 = 511(0x1ff, float:7.16E-43)
            if (r2 == r4) goto L_0x02aa
            r4 = 836(0x344, float:1.171E-42)
            if (r2 == r4) goto L_0x02a2
            r4 = 1075(0x433, float:1.506E-42)
            if (r2 == r4) goto L_0x028d
            r2 = 256(0x100, float:3.59E-43)
            if (r1 == r2) goto L_0x0289
            r6.zzm = r2
            r2 = r10
            r1 = 13
            r4 = 3
            r8 = 0
            r10 = 2
            goto L_0x019e
        L_0x0289:
            r1 = 2
            r2 = 3
            r4 = 0
            goto L_0x02b6
        L_0x028d:
            r1 = 2
            r6.zzk = r1
            r2 = 3
            r6.zzl = r2
            r4 = 0
            r6.zzu = r4
            com.google.android.gms.internal.ads.zzen r0 = r6.zzd
            r0.zzL(r4)
            r7.zzL(r13)
            r10 = r1
            r8 = r4
            goto L_0x000f
        L_0x02a2:
            r1 = 2
            r2 = 3
            r4 = 0
            r5 = 1024(0x400, float:1.435E-42)
        L_0x02a7:
            r6.zzm = r5
            goto L_0x02b6
        L_0x02aa:
            r1 = 2
            r2 = 3
            r4 = 0
            r5 = 512(0x200, float:7.175E-43)
            goto L_0x02a7
        L_0x02b0:
            r1 = 2
            r2 = 3
            r4 = 0
            r5 = 768(0x300, float:1.076E-42)
            goto L_0x02a7
        L_0x02b6:
            r8 = r4
            r5 = r13
            r4 = r2
            r2 = r10
            r10 = r1
            r1 = 13
            goto L_0x019e
        L_0x02bf:
            r4 = r8
            r1 = r10
            r7.zzL(r5)
            goto L_0x000f
        L_0x02c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamv.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    public final void zzb(zzady zzady, zzaon zzaon) {
        zzaon.zzc();
        this.zzh = zzaon.zzb();
        zzafb zzw2 = zzady.zzw(zzaon.zza(), 1);
        this.zzi = zzw2;
        this.zzw = zzw2;
        if (this.zzb) {
            zzaon.zzc();
            zzafb zzw3 = zzady.zzw(zzaon.zza(), 5);
            this.zzj = zzw3;
            zzx zzx2 = new zzx();
            zzx2.zzS(zzaon.zzb());
            zzx2.zzG(this.zzg);
            zzx2.zzah(MimeTypes.APPLICATION_ID3);
            zzw3.zzm(zzx2.zzan());
            return;
        }
        this.zzj = new zzadr();
    }

    public final void zzc(boolean z) {
    }

    public final void zzd(long j, int i) {
        this.zzv = j;
    }

    public final void zze() {
        this.zzv = C.TIME_UNSET;
        zzg();
    }
}
