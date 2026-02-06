package com.google.android.gms.internal.ads;

import com.google.logging.type.LogSeverity;

public final class zzacy {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, LogSeverity.EMERGENCY_VALUE, LogSeverity.EMERGENCY_VALUE, 480, 400, 400, 2048};

    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0289, code lost:
        r1 = 11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x02bb, code lost:
        if (r0 == r1) goto L_0x02c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x02bd, code lost:
        if (r0 == 12) goto L_0x02c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x02bf, code lost:
        if (r0 == 13) goto L_0x02c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x02c3, code lost:
        if (r0 != 14) goto L_0x02c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x02c9, code lost:
        if (r2 != false) goto L_0x02cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x02cb, code lost:
        r18 = r18 - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x02cd, code lost:
        if (r3 == 0) goto L_0x02d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x02d0, code lost:
        if (r3 == 1) goto L_0x02d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x02d3, code lost:
        r18 = r18 - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x02d6, code lost:
        r18 = r18 - 4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x02d9  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x02eb  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0330  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzz zza(com.google.android.gms.internal.ads.zzen r19, java.lang.String r20, @androidx.annotation.Nullable java.lang.String r21, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r22) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r0 = 8
            com.google.android.gms.internal.ads.zzem r1 = new com.google.android.gms.internal.ads.zzem
            r1.<init>()
            r2 = r19
            r1.zzj(r2)
            int r2 = r1.zza()
            r3 = 3
            int r4 = r1.zzd(r3)
            r5 = 1
            if (r4 > r5) goto L_0x0337
            r6 = 7
            int r7 = r1.zzd(r6)
            boolean r8 = r1.zzp()
            if (r5 == r8) goto L_0x0027
            r8 = 44100(0xac44, float:6.1797E-41)
            goto L_0x002a
        L_0x0027:
            r8 = 48000(0xbb80, float:6.7262E-41)
        L_0x002a:
            r9 = 4
            r1.zzn(r9)
            r10 = 9
            int r10 = r1.zzd(r10)
            r11 = 16
            if (r7 <= r5) goto L_0x0056
            if (r4 == 0) goto L_0x004f
            boolean r12 = r1.zzp()
            if (r12 == 0) goto L_0x0056
            r1.zzn(r11)
            boolean r12 = r1.zzp()
            if (r12 == 0) goto L_0x0056
            r12 = 128(0x80, float:1.794E-43)
            r1.zzn(r12)
            goto L_0x0056
        L_0x004f:
            java.lang.String r0 = "Invalid AC-4 DSI version: 0"
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0056:
            if (r4 != r5) goto L_0x0069
            boolean r12 = zzg(r1)
            if (r12 == 0) goto L_0x0062
            r1.zzf()
            goto L_0x0069
        L_0x0062:
            java.lang.String r0 = "Invalid AC-4 DSI bitrate."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0069:
            com.google.android.gms.internal.ads.zzacv r12 = new com.google.android.gms.internal.ads.zzacv
            r13 = 0
            r12.<init>(r13)
            r14 = 0
        L_0x0070:
            r13 = 5
            r6 = 2
            if (r14 >= r10) goto L_0x0272
            if (r4 != 0) goto L_0x008a
            boolean r10 = r1.zzp()
            int r16 = r1.zzd(r13)
            int r17 = r1.zzd(r13)
            r15 = r16
            r0 = r17
            r3 = 0
            r9 = 0
            r11 = 0
            goto L_0x00bb
        L_0x008a:
            int r9 = r1.zzd(r0)
            int r3 = r1.zzd(r0)
            r15 = 255(0xff, float:3.57E-43)
            if (r3 != r15) goto L_0x009b
            int r3 = r1.zzd(r11)
            int r3 = r3 + r15
        L_0x009b:
            if (r9 <= r6) goto L_0x00a6
            int r3 = r3 * r0
            r1.zzn(r3)
            int r14 = r14 + r5
            r3 = 3
            r6 = 7
            r9 = 4
            goto L_0x0070
        L_0x00a6:
            int r10 = r1.zza()
            int r10 = r2 - r10
            int r10 = r10 / r0
            int r15 = r1.zzd(r13)
            r11 = 31
            if (r15 != r11) goto L_0x00b7
            r11 = r5
            goto L_0x00b8
        L_0x00b7:
            r11 = 0
        L_0x00b8:
            r0 = r9
            r9 = r10
            r10 = 0
        L_0x00bb:
            r12.zzf = r0
            if (r10 != 0) goto L_0x00c4
            if (r11 != 0) goto L_0x00c4
            r5 = 6
            if (r15 == r5) goto L_0x00c6
        L_0x00c4:
            r5 = 3
            goto L_0x00c9
        L_0x00c6:
            r5 = 7
            goto L_0x01e8
        L_0x00c9:
            int r6 = r1.zzd(r5)
            r12.zzg = r6
            boolean r5 = r1.zzp()
            if (r5 == 0) goto L_0x00d8
            r1.zzn(r13)
        L_0x00d8:
            r5 = 2
            r1.zzn(r5)
            r6 = 1
            if (r4 != r6) goto L_0x00e7
            if (r0 == r6) goto L_0x00e4
            if (r0 != r5) goto L_0x00e7
            r0 = r5
        L_0x00e4:
            r1.zzn(r5)
        L_0x00e7:
            r1.zzn(r13)
            r5 = 10
            r1.zzn(r5)
            r5 = 1
            if (r4 != r5) goto L_0x0166
            if (r0 <= 0) goto L_0x00fa
            boolean r6 = r1.zzp()
            r12.zza = r6
        L_0x00fa:
            boolean r6 = r12.zza
            if (r6 == 0) goto L_0x0135
            if (r0 == r5) goto L_0x010a
            r5 = 2
            if (r0 != r5) goto L_0x0105
            r5 = 2
            goto L_0x010b
        L_0x0105:
            r6 = r5
            r13 = 24
            r5 = r0
            goto L_0x0130
        L_0x010a:
            r5 = 1
        L_0x010b:
            int r6 = r1.zzd(r13)
            if (r6 < 0) goto L_0x0117
            r13 = 15
            if (r6 > r13) goto L_0x0117
            r12.zzb = r6
        L_0x0117:
            r13 = 11
            if (r6 < r13) goto L_0x012d
            r13 = 14
            if (r6 > r13) goto L_0x012d
            boolean r6 = r1.zzp()
            r12.zzd = r6
            r6 = 2
            int r13 = r1.zzd(r6)
            r12.zze = r13
            goto L_0x012e
        L_0x012d:
            r6 = 2
        L_0x012e:
            r13 = 24
        L_0x0130:
            r1.zzn(r13)
            r13 = 1
            goto L_0x0138
        L_0x0135:
            r6 = 2
            r13 = r5
            r5 = r0
        L_0x0138:
            if (r0 == r13) goto L_0x013c
            if (r0 != r6) goto L_0x0165
        L_0x013c:
            boolean r0 = r1.zzp()
            if (r0 == 0) goto L_0x014b
            boolean r0 = r1.zzp()
            if (r0 == 0) goto L_0x014b
            r1.zzn(r6)
        L_0x014b:
            boolean r0 = r1.zzp()
            if (r0 == 0) goto L_0x0165
            r1.zzm()
            r0 = 8
            int r6 = r1.zzd(r0)
            r13 = 0
        L_0x015b:
            if (r13 >= r6) goto L_0x0165
            r1.zzn(r0)
            r0 = 1
            int r13 = r13 + r0
            r0 = 8
            goto L_0x015b
        L_0x0165:
            r0 = r5
        L_0x0166:
            if (r10 != 0) goto L_0x016a
            if (r11 == 0) goto L_0x016d
        L_0x016a:
            r6 = 2
            goto L_0x01d4
        L_0x016d:
            r1.zzm()
            r5 = 1
            if (r15 == 0) goto L_0x01be
            if (r15 == r5) goto L_0x01be
            r6 = 2
            if (r15 == r6) goto L_0x01be
            r6 = 3
            if (r15 == r6) goto L_0x01a9
            r6 = 4
            if (r15 == r6) goto L_0x01a9
            r6 = 5
            if (r15 == r6) goto L_0x0190
            r6 = 7
            int r10 = r1.zzd(r6)
            r6 = 0
        L_0x0187:
            if (r6 >= r10) goto L_0x0196
            r11 = 8
            r1.zzn(r11)
            int r6 = r6 + r5
            goto L_0x0187
        L_0x0190:
            if (r0 != 0) goto L_0x0198
            zzd(r1, r12)
        L_0x0195:
            r0 = 0
        L_0x0196:
            r6 = 2
            goto L_0x01dd
        L_0x0198:
            r6 = 3
            int r10 = r1.zzd(r6)
            r6 = 2
            r11 = 0
        L_0x019f:
            int r13 = r10 + 2
            if (r11 >= r13) goto L_0x0196
            zze(r1, r12)
            int r11 = r11 + r5
            r6 = 2
            goto L_0x019f
        L_0x01a9:
            if (r0 != 0) goto L_0x01b4
            r0 = 0
            r6 = 3
        L_0x01ad:
            if (r0 >= r6) goto L_0x0195
            zzd(r1, r12)
            int r0 = r0 + r5
            goto L_0x01ad
        L_0x01b4:
            r6 = 3
            r10 = 0
        L_0x01b6:
            if (r10 >= r6) goto L_0x0196
            zze(r1, r12)
            int r10 = r10 + r5
            r6 = 3
            goto L_0x01b6
        L_0x01be:
            if (r0 != 0) goto L_0x01cb
            r0 = 0
            r6 = 2
        L_0x01c2:
            if (r0 >= r6) goto L_0x01c9
            zzd(r1, r12)
            int r0 = r0 + r5
            goto L_0x01c2
        L_0x01c9:
            r0 = 0
            goto L_0x01dd
        L_0x01cb:
            r6 = 2
            r10 = 0
        L_0x01cd:
            if (r10 >= r6) goto L_0x01dd
            zze(r1, r12)
            int r10 = r10 + r5
            goto L_0x01cd
        L_0x01d4:
            if (r0 != 0) goto L_0x01da
            zzd(r1, r12)
            goto L_0x01c9
        L_0x01da:
            zze(r1, r12)
        L_0x01dd:
            r1.zzm()
            boolean r5 = r1.zzp()
            if (r5 == 0) goto L_0x01f7
            goto L_0x00c6
        L_0x01e8:
            int r10 = r1.zzd(r5)
            r11 = 0
        L_0x01ed:
            if (r11 >= r10) goto L_0x01f8
            r13 = 15
            r1.zzn(r13)
            r15 = 1
            int r11 = r11 + r15
            goto L_0x01ed
        L_0x01f7:
            r5 = 7
        L_0x01f8:
            if (r0 <= 0) goto L_0x0235
            boolean r0 = r1.zzp()
            if (r0 == 0) goto L_0x020e
            boolean r0 = zzg(r1)
            if (r0 == 0) goto L_0x0207
            goto L_0x020e
        L_0x0207:
            java.lang.String r0 = "Can't parse bitrate DSI."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x020e:
            boolean r0 = r1.zzp()
            if (r0 == 0) goto L_0x0235
            r1.zzf()
            r0 = 16
            int r0 = r1.zzd(r0)
            r1.zzo(r0)
            r0 = 5
            int r10 = r1.zzd(r0)
            r13 = 0
        L_0x0226:
            if (r13 >= r10) goto L_0x0235
            r11 = 3
            r1.zzn(r11)
            r15 = 8
            r1.zzn(r15)
            r0 = 1
            int r13 = r13 + r0
            r0 = 5
            goto L_0x0226
        L_0x0235:
            r0 = 1
            r11 = 3
            r15 = 8
            r1.zzf()
            if (r4 != r0) goto L_0x0253
            int r0 = r1.zza()
            int r2 = r2 - r0
            int r2 = r2 / r15
            int r2 = r2 - r9
            if (r3 < r2) goto L_0x024c
            int r3 = r3 - r2
            r1.zzo(r3)
            goto L_0x0253
        L_0x024c:
            java.lang.String r0 = "pres_bytes is smaller than presentation bytes read."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0253:
            boolean r0 = r12.zza
            if (r0 == 0) goto L_0x0270
            int r0 = r12.zzb
            r1 = -1
            if (r0 == r1) goto L_0x025d
            goto L_0x0276
        L_0x025d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't determine channel mode of presentation "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0270:
            r1 = -1
            goto L_0x0276
        L_0x0272:
            r15 = r0
            r11 = r3
            r1 = -1
            r5 = 7
        L_0x0276:
            boolean r0 = r12.zza
            if (r0 == 0) goto L_0x02d9
            int r0 = r12.zzb
            boolean r2 = r12.zzd
            int r3 = r12.zze
            r4 = 12
            r9 = 13
            switch(r0) {
                case 0: goto L_0x02b7;
                case 1: goto L_0x02b4;
                case 2: goto L_0x02b1;
                case 3: goto L_0x02ac;
                case 4: goto L_0x02a7;
                case 5: goto L_0x02a4;
                case 6: goto L_0x02a1;
                case 7: goto L_0x02a4;
                case 8: goto L_0x02a1;
                case 9: goto L_0x02a4;
                case 10: goto L_0x02a1;
                case 11: goto L_0x029c;
                case 12: goto L_0x0299;
                case 13: goto L_0x0296;
                case 14: goto L_0x0291;
                case 15: goto L_0x028c;
                default: goto L_0x0287;
            }
        L_0x0287:
            r18 = r1
        L_0x0289:
            r1 = 11
            goto L_0x02bb
        L_0x028c:
            r1 = 11
            r18 = 24
            goto L_0x02bb
        L_0x0291:
            r1 = 11
            r18 = 14
            goto L_0x02bb
        L_0x0296:
            r18 = r9
            goto L_0x0289
        L_0x0299:
            r18 = r4
            goto L_0x0289
        L_0x029c:
            r1 = 11
            r18 = 11
            goto L_0x02bb
        L_0x02a1:
            r18 = r15
            goto L_0x0289
        L_0x02a4:
            r18 = r5
            goto L_0x0289
        L_0x02a7:
            r1 = 11
            r18 = 6
            goto L_0x02bb
        L_0x02ac:
            r1 = 11
            r18 = 5
            goto L_0x02bb
        L_0x02b1:
            r18 = r11
            goto L_0x0289
        L_0x02b4:
            r18 = r6
            goto L_0x0289
        L_0x02b7:
            r1 = 11
            r18 = 1
        L_0x02bb:
            if (r0 == r1) goto L_0x02c9
            if (r0 == r4) goto L_0x02c9
            if (r0 == r9) goto L_0x02c9
            r1 = 14
            if (r0 != r1) goto L_0x02c6
            goto L_0x02c9
        L_0x02c6:
            r0 = r18
            goto L_0x02e9
        L_0x02c9:
            if (r2 != 0) goto L_0x02cd
            int r18 = r18 + -2
        L_0x02cd:
            if (r3 == 0) goto L_0x02d6
            r0 = 1
            if (r3 == r0) goto L_0x02d3
            goto L_0x02c6
        L_0x02d3:
            int r18 = r18 + -2
            goto L_0x02c6
        L_0x02d6:
            int r18 = r18 + -4
            goto L_0x02c6
        L_0x02d9:
            r0 = 1
            int r1 = r12.zzc
            int r0 = r0 + r1
            int r1 = r12.zzg
            r2 = 4
            if (r1 != r2) goto L_0x02e9
            r1 = 17
            if (r0 != r1) goto L_0x02e9
            r18 = 21
            goto L_0x02c6
        L_0x02e9:
            if (r0 <= 0) goto L_0x0330
            int r1 = r12.zzf
            int r2 = r12.zzg
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r2}
            java.lang.String r2 = com.google.android.gms.internal.ads.zzex.zza
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r3 = "ac-4.%02d.%02d.%02d"
            java.lang.String r1 = java.lang.String.format(r2, r3, r1)
            com.google.android.gms.internal.ads.zzx r2 = new com.google.android.gms.internal.ads.zzx
            r2.<init>()
            r3 = r20
            r2.zzS(r3)
            java.lang.String r3 = "audio/ac4"
            r2.zzah(r3)
            r2.zzD(r0)
            r2.zzai(r8)
            r0 = r22
            r2.zzL(r0)
            r0 = r21
            r2.zzW(r0)
            r2.zzE(r1)
            com.google.android.gms.internal.ads.zzz r0 = r2.zzan()
            return r0
        L_0x0330:
            java.lang.String r0 = "Can't determine channel count of presentation."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0337:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported AC-4 DSI version: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacy.zza(com.google.android.gms.internal.ads.zzen, java.lang.String, java.lang.String, com.google.android.gms.internal.ads.zzs):com.google.android.gms.internal.ads.zzz");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0091, code lost:
        if (r12 != 11) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0099, code lost:
        if (r12 != 11) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009e, code lost:
        if (r12 != 8) goto L_0x0095;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzacw zzb(com.google.android.gms.internal.ads.zzem r12) {
        /*
            r0 = 16
            int r1 = r12.zzd(r0)
            int r0 = r12.zzd(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L_0x0018
            r0 = 24
            int r0 = r12.zzd(r0)
            r2 = 7
            goto L_0x0019
        L_0x0018:
            r2 = r3
        L_0x0019:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L_0x0021
            int r0 = r0 + 2
        L_0x0021:
            r8 = r0
            r0 = 2
            int r1 = r12.zzd(r0)
            r2 = 0
            r4 = 3
            if (r1 != r4) goto L_0x003e
            r1 = r2
        L_0x002c:
            int r5 = r12.zzd(r0)
            int r5 = r5 + r1
            boolean r1 = r12.zzp()
            if (r1 != 0) goto L_0x0039
            int r5 = r5 + r4
            goto L_0x003f
        L_0x0039:
            int r5 = r5 + 1
            int r1 = r5 << 2
            goto L_0x002c
        L_0x003e:
            r5 = r1
        L_0x003f:
            r1 = 10
            int r1 = r12.zzd(r1)
            boolean r6 = r12.zzp()
            if (r6 == 0) goto L_0x0054
            int r6 = r12.zzd(r4)
            if (r6 <= 0) goto L_0x0054
            r12.zzn(r0)
        L_0x0054:
            boolean r6 = r12.zzp()
            r7 = 48000(0xbb80, float:6.7262E-41)
            r9 = 44100(0xac44, float:6.1797E-41)
            r10 = 1
            if (r10 == r6) goto L_0x0063
            r11 = r9
            goto L_0x0064
        L_0x0063:
            r11 = r7
        L_0x0064:
            int r12 = r12.zzd(r3)
            if (r11 != r9) goto L_0x0074
            r6 = 13
            if (r12 != r6) goto L_0x0074
            int[] r12 = zzb
            r12 = r12[r6]
            r9 = r12
            goto L_0x00a1
        L_0x0074:
            if (r11 != r7) goto L_0x0095
            r6 = 14
            if (r12 >= r6) goto L_0x0095
            int[] r2 = zzb
            r2 = r2[r12]
            int r1 = r1 % 5
            r6 = 8
            if (r1 == r10) goto L_0x009c
            r7 = 11
            if (r1 == r0) goto L_0x0097
            if (r1 == r4) goto L_0x009c
            if (r1 == r3) goto L_0x008d
            goto L_0x0095
        L_0x008d:
            if (r12 == r4) goto L_0x0093
            if (r12 == r6) goto L_0x0093
            if (r12 != r7) goto L_0x0095
        L_0x0093:
            int r2 = r2 + 1
        L_0x0095:
            r9 = r2
            goto L_0x00a1
        L_0x0097:
            if (r12 == r6) goto L_0x0093
            if (r12 != r7) goto L_0x0095
            goto L_0x0093
        L_0x009c:
            if (r12 == r4) goto L_0x0093
            if (r12 != r6) goto L_0x0095
            goto L_0x0093
        L_0x00a1:
            com.google.android.gms.internal.ads.zzacw r12 = new com.google.android.gms.internal.ads.zzacw
            r6 = 2
            r10 = 0
            r4 = r12
            r7 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacy.zzb(com.google.android.gms.internal.ads.zzem):com.google.android.gms.internal.ads.zzacw");
    }

    public static void zzc(int i, zzen zzen) {
        zzen.zzI(7);
        byte[] zzN = zzen.zzN();
        zzN[0] = -84;
        zzN[1] = 64;
        zzN[2] = -1;
        zzN[3] = -1;
        zzN[4] = (byte) ((i >> 16) & 255);
        zzN[5] = (byte) ((i >> 8) & 255);
        zzN[6] = (byte) (i & 255);
    }

    private static void zzd(zzem zzem, zzacv zzacv) throws zzaz {
        int zzd = zzem.zzd(5);
        zzem.zzn(2);
        if (zzem.zzp()) {
            zzem.zzn(5);
        }
        if (zzd >= 7 && zzd <= 10) {
            zzem.zzm();
        }
        if (zzem.zzp()) {
            int zzd2 = zzem.zzd(3);
            if (zzacv.zzb == -1 && zzd >= 0 && zzd <= 15 && (zzd2 == 0 || zzd2 == 1)) {
                zzacv.zzb = zzd;
            }
            if (zzem.zzp()) {
                zzf(zzem);
            }
        }
    }

    private static void zze(zzem zzem, zzacv zzacv) throws zzaz {
        zzem.zzn(2);
        boolean zzp = zzem.zzp();
        int zzd = zzem.zzd(8);
        for (int i = 0; i < zzd; i++) {
            zzem.zzn(2);
            if (zzem.zzp()) {
                zzem.zzn(5);
            }
            if (zzp) {
                zzem.zzn(24);
            } else {
                if (zzem.zzp()) {
                    if (!zzem.zzp()) {
                        zzem.zzn(4);
                    }
                    zzacv.zzc = zzem.zzd(6) + 1;
                }
                zzem.zzn(4);
            }
        }
        if (zzem.zzp()) {
            zzem.zzn(3);
            if (zzem.zzp()) {
                zzf(zzem);
            }
        }
    }

    private static void zzf(zzem zzem) throws zzaz {
        int zzd = zzem.zzd(6);
        if (zzd < 2 || zzd > 42) {
            throw zzaz.zzc(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", new Object[]{Integer.valueOf(zzd)}));
        }
        zzem.zzn(zzd * 8);
    }

    private static boolean zzg(zzem zzem) {
        if (zzem.zza() < 66) {
            return false;
        }
        zzem.zzn(66);
        return true;
    }
}
