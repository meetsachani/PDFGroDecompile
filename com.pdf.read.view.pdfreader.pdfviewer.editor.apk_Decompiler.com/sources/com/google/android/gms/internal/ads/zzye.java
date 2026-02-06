package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

final class zzye extends zzyp implements Comparable {
    private final int zze;
    private final boolean zzf;
    @Nullable
    private final String zzg;
    private final zzyi zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final boolean zzw;

    /* JADX WARNING: Removed duplicated region for block: B:107:0x0109 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x012e A[EDGE_INSN: B:108:0x012e->B:75:0x012e ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ee A[LOOP:1: B:56:0x00eb->B:58:0x00ee, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0159  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zzye(int r8, com.google.android.gms.internal.ads.zzbm r9, int r10, com.google.android.gms.internal.ads.zzyi r11, int r12, boolean r13, com.google.android.gms.internal.ads.zzfvq r14, int r15) {
        /*
            r7 = this;
            r15 = 64
            r7.<init>(r8, r9, r10)
            r7.zzh = r11
            boolean r8 = r11.zzP
            r9 = 1
            if (r9 == r8) goto L_0x000f
            r8 = 16
            goto L_0x0011
        L_0x000f:
            r8 = 24
        L_0x0011:
            com.google.android.gms.internal.ads.zzz r10 = r7.zzd
            java.lang.String r10 = r10.zzd
            java.lang.String r10 = com.google.android.gms.internal.ads.zzyu.zzh(r10)
            r7.zzg = r10
            r10 = 0
            boolean r0 = com.google.android.gms.internal.ads.zzmb.zza(r12, r10)
            r7.zzi = r0
            r0 = r10
        L_0x0023:
            com.google.android.gms.internal.ads.zzfyq r1 = r11.zzp
            int r1 = r1.size()
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 >= r1) goto L_0x0041
            com.google.android.gms.internal.ads.zzz r1 = r7.zzd
            com.google.android.gms.internal.ads.zzfyq r3 = r11.zzp
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            int r1 = com.google.android.gms.internal.ads.zzyu.zzc(r1, r3, r10)
            if (r1 <= 0) goto L_0x003f
            goto L_0x0043
        L_0x003f:
            int r0 = r0 + r9
            goto L_0x0023
        L_0x0041:
            r1 = r10
            r0 = r2
        L_0x0043:
            r7.zzk = r0
            r7.zzj = r1
            com.google.android.gms.internal.ads.zzz r0 = r7.zzd
            int r0 = r0.zzf
            int r0 = com.google.android.gms.internal.ads.zzyu.zzb(r0, r10)
            r7.zzl = r0
            com.google.android.gms.internal.ads.zzz r0 = r7.zzd
            int r1 = r0.zzf
            if (r1 == 0) goto L_0x005a
            r1 = r1 & r9
            if (r1 == 0) goto L_0x005c
        L_0x005a:
            r1 = r9
            goto L_0x005d
        L_0x005c:
            r1 = r10
        L_0x005d:
            r7.zzm = r1
            int r1 = r0.zze
            r1 = r1 & r9
            if (r9 == r1) goto L_0x0066
            r1 = r10
            goto L_0x0067
        L_0x0066:
            r1 = r9
        L_0x0067:
            r7.zzp = r1
            java.lang.String r1 = r0.zzo
            r3 = 2
            r4 = -1
            if (r1 != 0) goto L_0x0071
        L_0x006f:
            r1 = r10
            goto L_0x00ac
        L_0x0071:
            int r5 = r1.hashCode()
            r6 = -2123537834(0xffffffff816d6256, float:-4.3600578E-38)
            if (r5 == r6) goto L_0x0099
            r6 = 187078297(0xb269699, float:3.2083734E-32)
            if (r5 == r6) goto L_0x008f
            r6 = 1504698186(0x59afdf4a, float:6.1879537E15)
            if (r5 == r6) goto L_0x0085
            goto L_0x00a3
        L_0x0085:
            java.lang.String r5 = "audio/iamf"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00a3
            r1 = r3
            goto L_0x00a4
        L_0x008f:
            java.lang.String r5 = "audio/ac4"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00a3
            r1 = r9
            goto L_0x00a4
        L_0x0099:
            java.lang.String r5 = "audio/eac3-joc"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00a3
            r1 = r10
            goto L_0x00a4
        L_0x00a3:
            r1 = r4
        L_0x00a4:
            if (r1 == 0) goto L_0x00ab
            if (r1 == r9) goto L_0x00ab
            if (r1 == r3) goto L_0x00ab
            goto L_0x006f
        L_0x00ab:
            r1 = r9
        L_0x00ac:
            r7.zzw = r1
            int r1 = r0.zzG
            r7.zzq = r1
            int r5 = r0.zzH
            r7.zzr = r5
            int r5 = r0.zzj
            r7.zzs = r5
            if (r5 == r4) goto L_0x00c3
            int r6 = r11.zzs
            if (r5 > r6) goto L_0x00c1
            goto L_0x00c3
        L_0x00c1:
            r14 = r10
            goto L_0x00d0
        L_0x00c3:
            if (r1 == r4) goto L_0x00c9
            int r5 = r11.zzr
            if (r1 > r5) goto L_0x00c1
        L_0x00c9:
            boolean r14 = r14.zza(r0)
            if (r14 == 0) goto L_0x00c1
            r14 = r9
        L_0x00d0:
            r7.zzf = r14
            java.lang.String r14 = com.google.android.gms.internal.ads.zzex.zza
            android.content.res.Resources r14 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r14 = r14.getConfiguration()
            android.os.LocaleList r14 = r14.getLocales()
            java.lang.String r14 = r14.toLanguageTags()
            java.lang.String r0 = ","
            java.lang.String[] r14 = r14.split(r0, r4)
            r0 = r10
        L_0x00eb:
            int r1 = r14.length
            if (r0 >= r1) goto L_0x00f8
            r1 = r14[r0]
            java.lang.String r1 = com.google.android.gms.internal.ads.zzex.zzE(r1)
            r14[r0] = r1
            int r0 = r0 + r9
            goto L_0x00eb
        L_0x00f8:
            r0 = r10
        L_0x00f9:
            int r1 = r14.length
            if (r0 >= r1) goto L_0x0109
            com.google.android.gms.internal.ads.zzz r1 = r7.zzd
            r5 = r14[r0]
            int r1 = com.google.android.gms.internal.ads.zzyu.zzc(r1, r5, r10)
            if (r1 <= 0) goto L_0x0107
            goto L_0x010b
        L_0x0107:
            int r0 = r0 + r9
            goto L_0x00f9
        L_0x0109:
            r1 = r10
            r0 = r2
        L_0x010b:
            r7.zzn = r0
            r7.zzo = r1
            r14 = r10
        L_0x0110:
            com.google.android.gms.internal.ads.zzfyq r0 = r11.zzt
            int r0 = r0.size()
            if (r14 >= r0) goto L_0x012e
            com.google.android.gms.internal.ads.zzz r0 = r7.zzd
            java.lang.String r0 = r0.zzo
            if (r0 == 0) goto L_0x012c
            com.google.android.gms.internal.ads.zzfyq r1 = r11.zzt
            java.lang.Object r1 = r1.get(r14)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x012c
            r2 = r14
            goto L_0x012e
        L_0x012c:
            int r14 = r14 + r9
            goto L_0x0110
        L_0x012e:
            r7.zzt = r2
            r11 = r12 & 384(0x180, float:5.38E-43)
            r14 = 128(0x80, float:1.794E-43)
            if (r11 != r14) goto L_0x0138
            r11 = r9
            goto L_0x0139
        L_0x0138:
            r11 = r10
        L_0x0139:
            r7.zzu = r11
            r11 = r12 & 64
            if (r11 != r15) goto L_0x0141
            r11 = r9
            goto L_0x0142
        L_0x0141:
            r11 = r10
        L_0x0142:
            r7.zzv = r11
            com.google.android.gms.internal.ads.zzyi r11 = r7.zzh
            boolean r14 = r11.zzR
            boolean r14 = com.google.android.gms.internal.ads.zzmb.zza(r12, r14)
            if (r14 != 0) goto L_0x0150
        L_0x014e:
            r9 = r10
            goto L_0x0175
        L_0x0150:
            boolean r14 = r7.zzf
            if (r14 != 0) goto L_0x0159
            boolean r15 = r11.zzK
            if (r15 != 0) goto L_0x0159
            goto L_0x014e
        L_0x0159:
            com.google.android.gms.internal.ads.zzbp r15 = r11.zzu
            int r15 = r15.zzb
            boolean r10 = com.google.android.gms.internal.ads.zzmb.zza(r12, r10)
            if (r10 == 0) goto L_0x0175
            if (r14 == 0) goto L_0x0175
            com.google.android.gms.internal.ads.zzz r10 = r7.zzd
            int r10 = r10.zzj
            if (r10 == r4) goto L_0x0175
            boolean r10 = r11.zzT
            if (r10 != 0) goto L_0x0171
            if (r13 != 0) goto L_0x0175
        L_0x0171:
            r8 = r8 & r12
            if (r8 == 0) goto L_0x0175
            r9 = r3
        L_0x0175:
            r7.zze = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzye.<init>(int, com.google.android.gms.internal.ads.zzbm, int, com.google.android.gms.internal.ads.zzyi, int, boolean, com.google.android.gms.internal.ads.zzfvq, int):void");
    }

    /* renamed from: zza */
    public final int compareTo(zzye zzye) {
        boolean z = this.zzf;
        zzgab zza = (!z || !this.zzi) ? zzyu.zzc.zza() : zzyu.zzc;
        zzfyf zzc = zzfyf.zzj().zzd(this.zzi, zzye.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzye.zzk), zzgab.zzc().zza()).zzb(this.zzj, zzye.zzj).zzb(this.zzl, zzye.zzl).zzd(this.zzp, zzye.zzp).zzd(this.zzm, zzye.zzm).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzye.zzn), zzgab.zzc().zza()).zzb(this.zzo, zzye.zzo).zzd(z, zzye.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzye.zzt), zzgab.zzc().zza());
        boolean z2 = this.zzh.zzB;
        zzfyf zzc2 = zzc.zzd(this.zzu, zzye.zzu).zzd(this.zzv, zzye.zzv).zzd(this.zzw, zzye.zzw).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzye.zzq), zza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzye.zzr), zza);
        if (Objects.equals(this.zzg, zzye.zzg)) {
            zzc2 = zzc2.zzc(Integer.valueOf(this.zzs), Integer.valueOf(zzye.zzs), zza);
        }
        return zzc2.zza();
    }

    public final int zzb() {
        return this.zze;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r1 = r0.zzo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r0 = r0.zzH;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ boolean zzc(com.google.android.gms.internal.ads.zzyp r6) {
        /*
            r5 = this;
            com.google.android.gms.internal.ads.zzyi r0 = r5.zzh
            com.google.android.gms.internal.ads.zzye r6 = (com.google.android.gms.internal.ads.zzye) r6
            boolean r0 = r0.zzN
            com.google.android.gms.internal.ads.zzz r0 = r5.zzd
            int r1 = r0.zzG
            r2 = -1
            if (r1 == r2) goto L_0x0035
            com.google.android.gms.internal.ads.zzz r3 = r6.zzd
            int r4 = r3.zzG
            if (r1 != r4) goto L_0x0035
            java.lang.String r1 = r0.zzo
            if (r1 == 0) goto L_0x0035
            java.lang.String r4 = r3.zzo
            boolean r1 = android.text.TextUtils.equals(r1, r4)
            if (r1 == 0) goto L_0x0035
            int r0 = r0.zzH
            if (r0 == r2) goto L_0x0035
            int r1 = r3.zzH
            if (r0 != r1) goto L_0x0035
            boolean r0 = r5.zzu
            boolean r1 = r6.zzu
            if (r0 != r1) goto L_0x0035
            boolean r0 = r5.zzv
            boolean r6 = r6.zzv
            if (r0 != r6) goto L_0x0035
            r6 = 1
            return r6
        L_0x0035:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzye.zzc(com.google.android.gms.internal.ads.zzyp):boolean");
    }
}
