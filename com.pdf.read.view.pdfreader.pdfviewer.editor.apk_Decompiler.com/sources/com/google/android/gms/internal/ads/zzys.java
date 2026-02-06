package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzys extends zzyp {
    private final boolean zze;
    private final zzyi zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final boolean zzs;
    private final boolean zzt;
    private final int zzu;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x00ac A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x00fb A[EDGE_INSN: B:134:0x00fb->B:73:0x00fb ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zzys(int r5, com.google.android.gms.internal.ads.zzbm r6, int r7, com.google.android.gms.internal.ads.zzyi r8, int r9, @androidx.annotation.Nullable java.lang.String r10, int r11, boolean r12) {
        /*
            r4 = this;
            r4.<init>(r5, r6, r7)
            r4.zzf = r8
            boolean r5 = r8.zzI
            r6 = 1
            if (r6 == r5) goto L_0x000d
            r5 = 16
            goto L_0x000f
        L_0x000d:
            r5 = 24
        L_0x000f:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r11 = -1
            r0 = 0
            if (r12 == 0) goto L_0x0020
            com.google.android.gms.internal.ads.zzz r1 = r4.zzd
            int r2 = r1.zzv
            if (r2 == r11) goto L_0x0022
            int r3 = r8.zza
            if (r2 > r3) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r1 = r0
            goto L_0x0040
        L_0x0022:
            int r2 = r1.zzw
            if (r2 == r11) goto L_0x002a
            int r3 = r8.zzb
            if (r2 > r3) goto L_0x0020
        L_0x002a:
            float r2 = r1.zzz
            int r3 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0037
            int r3 = r8.zzc
            float r3 = (float) r3
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 > 0) goto L_0x0020
        L_0x0037:
            int r1 = r1.zzj
            if (r1 == r11) goto L_0x003f
            int r2 = r8.zzd
            if (r1 > r2) goto L_0x0020
        L_0x003f:
            r1 = r6
        L_0x0040:
            r4.zze = r1
            if (r12 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.zzz r12 = r4.zzd
            int r1 = r12.zzv
            if (r1 == r11) goto L_0x004f
            if (r1 < 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r12 = r0
            goto L_0x0067
        L_0x004f:
            int r1 = r12.zzw
            if (r1 == r11) goto L_0x0055
            if (r1 < 0) goto L_0x004d
        L_0x0055:
            float r1 = r12.zzz
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0060
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x004d
        L_0x0060:
            int r12 = r12.zzj
            if (r12 == r11) goto L_0x0066
            if (r12 < 0) goto L_0x004d
        L_0x0066:
            r12 = r6
        L_0x0067:
            r4.zzg = r12
            boolean r12 = com.google.android.gms.internal.ads.zzmb.zza(r9, r0)
            r4.zzh = r12
            com.google.android.gms.internal.ads.zzz r12 = r4.zzd
            float r1 = r12.zzz
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x007f
            r7 = 1092616192(0x41200000, float:10.0)
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x007f
            r7 = r6
            goto L_0x0080
        L_0x007f:
            r7 = r0
        L_0x0080:
            r4.zzi = r7
            int r7 = r12.zzj
            r4.zzj = r7
            int r7 = r12.zza()
            r4.zzk = r7
            r7 = r0
        L_0x008d:
            com.google.android.gms.internal.ads.zzfyq r12 = r8.zzn
            int r12 = r12.size()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r7 >= r12) goto L_0x00ac
            com.google.android.gms.internal.ads.zzz r12 = r4.zzd
            com.google.android.gms.internal.ads.zzfyq r2 = r8.zzn
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            int r12 = com.google.android.gms.internal.ads.zzyu.zzc(r12, r2, r0)
            if (r12 <= 0) goto L_0x00a9
            goto L_0x00ae
        L_0x00a9:
            int r7 = r7 + 1
            goto L_0x008d
        L_0x00ac:
            r12 = r0
            r7 = r1
        L_0x00ae:
            r4.zzm = r7
            r4.zzn = r12
            com.google.android.gms.internal.ads.zzz r7 = r4.zzd
            int r7 = r7.zzf
            int r7 = com.google.android.gms.internal.ads.zzyu.zzb(r7, r0)
            r4.zzo = r7
            com.google.android.gms.internal.ads.zzz r7 = r4.zzd
            int r7 = r7.zzf
            if (r7 == 0) goto L_0x00c5
            r7 = r7 & r6
            if (r7 == 0) goto L_0x00c7
        L_0x00c5:
            r7 = r6
            goto L_0x00c8
        L_0x00c7:
            r7 = r0
        L_0x00c8:
            r4.zzp = r7
            java.lang.String r7 = com.google.android.gms.internal.ads.zzyu.zzh(r10)
            if (r7 != 0) goto L_0x00d2
            r7 = r6
            goto L_0x00d3
        L_0x00d2:
            r7 = r0
        L_0x00d3:
            com.google.android.gms.internal.ads.zzz r12 = r4.zzd
            int r7 = com.google.android.gms.internal.ads.zzyu.zzc(r12, r10, r7)
            r4.zzq = r7
            r7 = r0
        L_0x00dc:
            com.google.android.gms.internal.ads.zzfyq r10 = r8.zzm
            int r10 = r10.size()
            if (r7 >= r10) goto L_0x00fb
            com.google.android.gms.internal.ads.zzz r10 = r4.zzd
            java.lang.String r10 = r10.zzo
            if (r10 == 0) goto L_0x00f8
            com.google.android.gms.internal.ads.zzfyq r12 = r8.zzm
            java.lang.Object r12 = r12.get(r7)
            boolean r10 = r10.equals(r12)
            if (r10 == 0) goto L_0x00f8
            r1 = r7
            goto L_0x00fb
        L_0x00f8:
            int r7 = r7 + 1
            goto L_0x00dc
        L_0x00fb:
            r4.zzl = r1
            r7 = r9 & 384(0x180, float:5.38E-43)
            r8 = 128(0x80, float:1.794E-43)
            if (r7 != r8) goto L_0x0105
            r7 = r6
            goto L_0x0106
        L_0x0105:
            r7 = r0
        L_0x0106:
            r4.zzs = r7
            r7 = r9 & 64
            r8 = 64
            if (r7 != r8) goto L_0x0110
            r7 = r6
            goto L_0x0111
        L_0x0110:
            r7 = r0
        L_0x0111:
            r4.zzt = r7
            com.google.android.gms.internal.ads.zzz r7 = r4.zzd
            java.lang.String r8 = r7.zzo
            r10 = 2
            if (r8 != 0) goto L_0x011d
        L_0x011a:
            r1 = r0
            goto L_0x016c
        L_0x011d:
            int r12 = r8.hashCode()
            r1 = 4
            r2 = 3
            switch(r12) {
                case -1851077871: goto L_0x014f;
                case -1662735862: goto L_0x0145;
                case -1662541442: goto L_0x013b;
                case 1331836730: goto L_0x0131;
                case 1599127257: goto L_0x0127;
                default: goto L_0x0126;
            }
        L_0x0126:
            goto L_0x0159
        L_0x0127:
            java.lang.String r12 = "video/x-vnd.on2.vp9"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0159
            r8 = r2
            goto L_0x015a
        L_0x0131:
            java.lang.String r12 = "video/avc"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0159
            r8 = r1
            goto L_0x015a
        L_0x013b:
            java.lang.String r12 = "video/hevc"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0159
            r8 = r10
            goto L_0x015a
        L_0x0145:
            java.lang.String r12 = "video/av01"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0159
            r8 = r6
            goto L_0x015a
        L_0x014f:
            java.lang.String r12 = "video/dolby-vision"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0159
            r8 = r0
            goto L_0x015a
        L_0x0159:
            r8 = r11
        L_0x015a:
            if (r8 == 0) goto L_0x016b
            if (r8 == r6) goto L_0x016c
            if (r8 == r10) goto L_0x0169
            if (r8 == r2) goto L_0x0167
            if (r8 == r1) goto L_0x0165
            goto L_0x011a
        L_0x0165:
            r1 = r6
            goto L_0x016c
        L_0x0167:
            r1 = r10
            goto L_0x016c
        L_0x0169:
            r1 = r2
            goto L_0x016c
        L_0x016b:
            r1 = 5
        L_0x016c:
            r4.zzu = r1
            int r8 = r7.zzf
            r8 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L_0x0176
        L_0x0174:
            r6 = r0
            goto L_0x019e
        L_0x0176:
            com.google.android.gms.internal.ads.zzyi r8 = r4.zzf
            boolean r12 = r8.zzR
            boolean r12 = com.google.android.gms.internal.ads.zzmb.zza(r9, r12)
            if (r12 != 0) goto L_0x0181
            goto L_0x0174
        L_0x0181:
            boolean r12 = r4.zze
            if (r12 != 0) goto L_0x018a
            boolean r8 = r8.zzG
            if (r8 != 0) goto L_0x018a
            goto L_0x0174
        L_0x018a:
            boolean r8 = com.google.android.gms.internal.ads.zzmb.zza(r9, r0)
            if (r8 == 0) goto L_0x019e
            boolean r8 = r4.zzg
            if (r8 == 0) goto L_0x019e
            if (r12 == 0) goto L_0x019e
            int r7 = r7.zzj
            if (r7 == r11) goto L_0x019e
            r5 = r5 & r9
            if (r5 == 0) goto L_0x019e
            r6 = r10
        L_0x019e:
            r4.zzr = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzys.<init>(int, com.google.android.gms.internal.ads.zzbm, int, com.google.android.gms.internal.ads.zzyi, int, java.lang.String, int, boolean):void");
    }

    public static /* synthetic */ int zza(zzys zzys, zzys zzys2) {
        zzgab zza = (!zzys.zze || !zzys.zzh) ? zzyu.zzc.zza() : zzyu.zzc;
        zzfyf zzj2 = zzfyf.zzj();
        boolean z = zzys.zzf.zzB;
        return zzj2.zzc(Integer.valueOf(zzys.zzk), Integer.valueOf(zzys2.zzk), zza).zzc(Integer.valueOf(zzys.zzj), Integer.valueOf(zzys2.zzj), zza).zza();
    }

    public static /* synthetic */ int zzd(zzys zzys, zzys zzys2) {
        zzfyf zzc = zzfyf.zzj().zzd(zzys.zzh, zzys2.zzh).zzc(Integer.valueOf(zzys.zzm), Integer.valueOf(zzys2.zzm), zzgab.zzc().zza()).zzb(zzys.zzn, zzys2.zzn).zzb(zzys.zzo, zzys2.zzo).zzd(zzys.zzp, zzys2.zzp).zzb(zzys.zzq, zzys2.zzq).zzd(zzys.zzi, zzys2.zzi).zzd(zzys.zze, zzys2.zze).zzd(zzys.zzg, zzys2.zzg).zzc(Integer.valueOf(zzys.zzl), Integer.valueOf(zzys2.zzl), zzgab.zzc().zza());
        boolean z = zzys.zzs;
        zzfyf zzd = zzc.zzd(z, zzys2.zzs);
        boolean z2 = zzys.zzt;
        zzfyf zzd2 = zzd.zzd(z2, zzys2.zzt);
        if (z && z2) {
            zzd2 = zzd2.zzb(zzys.zzu, zzys2.zzu);
        }
        return zzd2.zza();
    }

    public final int zzb() {
        return this.zzr;
    }

    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzyp) {
        zzys zzys = (zzys) zzyp;
        if (!Objects.equals(this.zzd.zzo, zzys.zzd.zzo)) {
            return false;
        }
        boolean z = this.zzf.zzJ;
        return this.zzs == zzys.zzs && this.zzt == zzys.zzt;
    }
}
