package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.regex.Pattern;

public final class zzdk {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {"", "A", "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0104  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair zza(com.google.android.gms.internal.ads.zzz r19) {
        /*
            r0 = r19
            java.lang.String r1 = r0.zzk
            if (r1 != 0) goto L_0x0009
        L_0x0006:
            r2 = 0
            goto L_0x05b1
        L_0x0009:
            java.lang.String r3 = "\\."
            java.lang.String[] r3 = r1.split(r3)
            java.lang.String r4 = r0.zzo
            java.lang.String r5 = "video/dolby-vision"
            boolean r4 = r5.equals(r4)
            r7 = 128(0x80, float:1.794E-43)
            r8 = 256(0x100, float:3.59E-43)
            r9 = 512(0x200, float:7.175E-43)
            r10 = 32
            r11 = 64
            r13 = 8
            r14 = 16
            r15 = 3
            r2 = 4
            r5 = 2
            java.lang.String r12 = "CodecSpecificDataUtil"
            r6 = 1
            if (r4 == 0) goto L_0x01da
            int r0 = r3.length
            if (r0 >= r15) goto L_0x003a
            java.lang.String r0 = "Ignoring malformed Dolby Vision codec string: "
            java.lang.String r0 = r0.concat(r1)
            com.google.android.gms.internal.ads.zzea.zzf(r12, r0)
            goto L_0x0006
        L_0x003a:
            java.util.regex.Pattern r0 = zzd
            r4 = r3[r6]
            java.util.regex.Matcher r0 = r0.matcher(r4)
            boolean r4 = r0.matches()
            if (r4 != 0) goto L_0x0052
            java.lang.String r0 = "Ignoring malformed Dolby Vision codec string: "
            java.lang.String r0 = r0.concat(r1)
            com.google.android.gms.internal.ads.zzea.zzf(r12, r0)
            goto L_0x0006
        L_0x0052:
            java.lang.String r0 = r0.group(r6)
            if (r0 != 0) goto L_0x005b
        L_0x0058:
            r1 = 0
            goto L_0x00fb
        L_0x005b:
            int r1 = r0.hashCode()
            r4 = 1567(0x61f, float:2.196E-42)
            if (r1 == r4) goto L_0x00ec
            switch(r1) {
                case 1536: goto L_0x00df;
                case 1537: goto L_0x00d2;
                case 1538: goto L_0x00c5;
                case 1539: goto L_0x00b8;
                case 1540: goto L_0x00ab;
                case 1541: goto L_0x009e;
                case 1542: goto L_0x0091;
                case 1543: goto L_0x0083;
                case 1544: goto L_0x0075;
                case 1545: goto L_0x0067;
                default: goto L_0x0066;
            }
        L_0x0066:
            goto L_0x0058
        L_0x0067:
            java.lang.String r1 = "09"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            goto L_0x00fb
        L_0x0075:
            java.lang.String r1 = "08"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            goto L_0x00fb
        L_0x0083:
            java.lang.String r1 = "07"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            goto L_0x00fb
        L_0x0091:
            java.lang.String r1 = "06"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            goto L_0x00fb
        L_0x009e:
            java.lang.String r1 = "05"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            goto L_0x00fb
        L_0x00ab:
            java.lang.String r1 = "04"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            goto L_0x00fb
        L_0x00b8:
            java.lang.String r1 = "03"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            goto L_0x00fb
        L_0x00c5:
            java.lang.String r1 = "02"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x00fb
        L_0x00d2:
            java.lang.String r1 = "01"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            goto L_0x00fb
        L_0x00df:
            java.lang.String r1 = "00"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            goto L_0x00fb
        L_0x00ec:
            java.lang.String r1 = "10"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0058
            r1 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r1 = r4
        L_0x00fb:
            if (r1 != 0) goto L_0x0104
            java.lang.String r1 = "Unknown Dolby Vision profile string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x0104:
            r0 = r3[r5]
            if (r0 != 0) goto L_0x010b
        L_0x0108:
            r2 = 0
            goto L_0x01c9
        L_0x010b:
            int r3 = r0.hashCode()
            switch(r3) {
                case 1537: goto L_0x01bd;
                case 1538: goto L_0x01b0;
                case 1539: goto L_0x01a3;
                case 1540: goto L_0x0196;
                case 1541: goto L_0x0189;
                case 1542: goto L_0x017c;
                case 1543: goto L_0x016f;
                case 1544: goto L_0x0162;
                case 1545: goto L_0x0154;
                default: goto L_0x0112;
            }
        L_0x0112:
            switch(r3) {
                case 1567: goto L_0x0146;
                case 1568: goto L_0x0136;
                case 1569: goto L_0x0126;
                case 1570: goto L_0x0116;
                default: goto L_0x0115;
            }
        L_0x0115:
            goto L_0x0108
        L_0x0116:
            java.lang.String r2 = "13"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            r4 = 4096(0x1000, float:5.74E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            goto L_0x01c9
        L_0x0126:
            java.lang.String r2 = "12"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            r16 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)
            goto L_0x01c9
        L_0x0136:
            java.lang.String r2 = "11"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            r17 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            goto L_0x01c9
        L_0x0146:
            java.lang.String r2 = "10"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            goto L_0x01c9
        L_0x0154:
            java.lang.String r2 = "09"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            goto L_0x01c9
        L_0x0162:
            java.lang.String r2 = "08"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            goto L_0x01c9
        L_0x016f:
            java.lang.String r2 = "07"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            goto L_0x01c9
        L_0x017c:
            java.lang.String r2 = "06"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            goto L_0x01c9
        L_0x0189:
            java.lang.String r2 = "05"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            goto L_0x01c9
        L_0x0196:
            java.lang.String r2 = "04"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            goto L_0x01c9
        L_0x01a3:
            java.lang.String r3 = "03"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x01c9
        L_0x01b0:
            java.lang.String r2 = "02"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            goto L_0x01c9
        L_0x01bd:
            java.lang.String r2 = "01"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0108
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
        L_0x01c9:
            if (r2 != 0) goto L_0x01d2
            java.lang.String r1 = "Unknown Dolby Vision level string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x01d2:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r1, r2)
            r2 = r0
            goto L_0x05b1
        L_0x01da:
            r16 = 2048(0x800, float:2.87E-42)
            r17 = 1024(0x400, float:1.435E-42)
            r4 = 0
            r7 = r3[r4]
            int r18 = r7.hashCode()
            r8 = 6
            r9 = -1
            switch(r18) {
                case 2986313: goto L_0x023c;
                case 3004662: goto L_0x0232;
                case 3006243: goto L_0x0228;
                case 3006244: goto L_0x021e;
                case 3199032: goto L_0x0214;
                case 3214780: goto L_0x020a;
                case 3356560: goto L_0x0200;
                case 3475740: goto L_0x01f6;
                case 3624515: goto L_0x01ec;
                default: goto L_0x01ea;
            }
        L_0x01ea:
            goto L_0x0246
        L_0x01ec:
            java.lang.String r10 = "vp09"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r15
            goto L_0x0247
        L_0x01f6:
            java.lang.String r10 = "s263"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r4
            goto L_0x0247
        L_0x0200:
            java.lang.String r10 = "mp4a"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = 7
            goto L_0x0247
        L_0x020a:
            java.lang.String r10 = "hvc1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = 5
            goto L_0x0247
        L_0x0214:
            java.lang.String r10 = "hev1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r2
            goto L_0x0247
        L_0x021e:
            java.lang.String r10 = "avc2"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r5
            goto L_0x0247
        L_0x0228:
            java.lang.String r10 = "avc1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r6
            goto L_0x0247
        L_0x0232:
            java.lang.String r10 = "av01"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r8
            goto L_0x0247
        L_0x023c:
            java.lang.String r10 = "ac-4"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x0246
            r7 = r13
            goto L_0x0247
        L_0x0246:
            r7 = r9
        L_0x0247:
            r10 = 20
            switch(r7) {
                case 0: goto L_0x057d;
                case 1: goto L_0x04aa;
                case 2: goto L_0x04aa;
                case 3: goto L_0x0410;
                case 4: goto L_0x0407;
                case 5: goto L_0x0407;
                case 6: goto L_0x0356;
                case 7: goto L_0x02e4;
                case 8: goto L_0x024e;
                default: goto L_0x024c;
            }
        L_0x024c:
            goto L_0x0006
        L_0x024e:
            int r0 = r3.length
            if (r0 == r2) goto L_0x025c
            java.lang.String r0 = "Ignoring malformed AC-4 codec string: "
            java.lang.String r0 = r0.concat(r1)
            com.google.android.gms.internal.ads.zzea.zzf(r12, r0)
            goto L_0x0006
        L_0x025c:
            r0 = r3[r6]     // Catch:{ NumberFormatException -> 0x02d9 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x02d9 }
            r7 = r3[r5]     // Catch:{ NumberFormatException -> 0x02d9 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x02d9 }
            r3 = r3[r15]     // Catch:{ NumberFormatException -> 0x02d9 }
            int r1 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x02d9 }
            if (r0 == 0) goto L_0x028d
            if (r0 == r6) goto L_0x0283
            if (r0 == r5) goto L_0x0277
        L_0x0274:
            r4 = r7
            r3 = r9
            goto L_0x0291
        L_0x0277:
            if (r7 != r6) goto L_0x027d
            r3 = 1026(0x402, float:1.438E-42)
        L_0x027b:
            r4 = r6
            goto L_0x0291
        L_0x027d:
            if (r7 != r5) goto L_0x0274
            r3 = 1028(0x404, float:1.44E-42)
            r4 = r5
            goto L_0x0291
        L_0x0283:
            if (r7 != 0) goto L_0x0288
            r3 = 513(0x201, float:7.19E-43)
            goto L_0x0291
        L_0x0288:
            if (r7 != r6) goto L_0x0274
            r3 = 514(0x202, float:7.2E-43)
            goto L_0x027b
        L_0x028d:
            if (r7 != 0) goto L_0x0274
            r3 = 257(0x101, float:3.6E-43)
        L_0x0291:
            if (r3 != r9) goto L_0x02ae
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown AC-4 profile: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "."
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r12, r0)
            goto L_0x0006
        L_0x02ae:
            if (r1 == 0) goto L_0x02c0
            if (r1 == r6) goto L_0x02be
            if (r1 == r5) goto L_0x02bc
            if (r1 == r15) goto L_0x02c1
            if (r1 == r2) goto L_0x02ba
            r13 = r9
            goto L_0x02c1
        L_0x02ba:
            r13 = r14
            goto L_0x02c1
        L_0x02bc:
            r13 = r2
            goto L_0x02c1
        L_0x02be:
            r13 = r5
            goto L_0x02c1
        L_0x02c0:
            r13 = r6
        L_0x02c1:
            if (r13 != r9) goto L_0x02ca
            java.lang.String r0 = "Unknown AC-4 level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r1, r0, r12)
            goto L_0x0006
        L_0x02ca:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            r2.<init>(r0, r1)
            goto L_0x05b1
        L_0x02d9:
            java.lang.String r0 = "Ignoring malformed AC-4 codec string: "
            java.lang.String r0 = r0.concat(r1)
            com.google.android.gms.internal.ads.zzea.zzf(r12, r0)
            goto L_0x0006
        L_0x02e4:
            java.lang.String r0 = r0.zzk
            int r1 = r3.length
            if (r1 == r15) goto L_0x02f0
            java.lang.String r1 = "Ignoring malformed MP4A codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x02f0:
            r1 = r3[r6]     // Catch:{ NumberFormatException -> 0x034f }
            int r1 = java.lang.Integer.parseInt(r1, r14)     // Catch:{ NumberFormatException -> 0x034f }
            java.lang.String r1 = com.google.android.gms.internal.ads.zzay.zzd(r1)     // Catch:{ NumberFormatException -> 0x034f }
            java.lang.String r7 = "audio/mp4a-latm"
            boolean r1 = r7.equals(r1)     // Catch:{ NumberFormatException -> 0x034f }
            if (r1 == 0) goto L_0x0006
            r1 = r3[r5]     // Catch:{ NumberFormatException -> 0x034f }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x034f }
            r3 = 17
            if (r1 == r3) goto L_0x033b
            if (r1 == r10) goto L_0x0339
            r3 = 23
            if (r1 == r3) goto L_0x0336
            r3 = 29
            if (r1 == r3) goto L_0x0333
            r3 = 39
            if (r1 == r3) goto L_0x0330
            r3 = 42
            if (r1 == r3) goto L_0x032d
            switch(r1) {
                case 1: goto L_0x032b;
                case 2: goto L_0x0329;
                case 3: goto L_0x033d;
                case 4: goto L_0x0327;
                case 5: goto L_0x0325;
                case 6: goto L_0x0323;
                default: goto L_0x0321;
            }     // Catch:{ NumberFormatException -> 0x034f }
        L_0x0321:
            r15 = r9
            goto L_0x033d
        L_0x0323:
            r15 = r8
            goto L_0x033d
        L_0x0325:
            r15 = 5
            goto L_0x033d
        L_0x0327:
            r15 = r2
            goto L_0x033d
        L_0x0329:
            r15 = r5
            goto L_0x033d
        L_0x032b:
            r15 = r6
            goto L_0x033d
        L_0x032d:
            r15 = 42
            goto L_0x033d
        L_0x0330:
            r15 = 39
            goto L_0x033d
        L_0x0333:
            r15 = 29
            goto L_0x033d
        L_0x0336:
            r15 = 23
            goto L_0x033d
        L_0x0339:
            r15 = r10
            goto L_0x033d
        L_0x033b:
            r15 = 17
        L_0x033d:
            if (r15 == r9) goto L_0x0006
            android.util.Pair r1 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x034f }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)     // Catch:{ NumberFormatException -> 0x034f }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x034f }
            r1.<init>(r2, r3)     // Catch:{ NumberFormatException -> 0x034f }
            r2 = r1
            goto L_0x05b1
        L_0x034f:
            java.lang.String r1 = "Ignoring malformed MP4A codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x0356:
            java.lang.String r1 = r0.zzk
            com.google.android.gms.internal.ads.zzk r0 = r0.zzE
            int r7 = r3.length
            if (r7 >= r2) goto L_0x0364
            java.lang.String r0 = "Ignoring malformed AV1 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r1, r0, r12)
            goto L_0x0006
        L_0x0364:
            r7 = r3[r6]     // Catch:{ NumberFormatException -> 0x0400 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x0400 }
            r10 = r3[r5]     // Catch:{ NumberFormatException -> 0x0400 }
            java.lang.String r4 = r10.substring(r4, r5)     // Catch:{ NumberFormatException -> 0x0400 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x0400 }
            r3 = r3[r15]     // Catch:{ NumberFormatException -> 0x0400 }
            int r1 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0400 }
            if (r7 == 0) goto L_0x0383
            java.lang.String r0 = "Unknown AV1 profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r7, r0, r12)
            goto L_0x0006
        L_0x0383:
            if (r1 == r13) goto L_0x03a2
            r3 = 10
            if (r1 == r3) goto L_0x0390
            java.lang.String r0 = "Unknown AV1 bit depth: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r1, r0, r12)
            goto L_0x0006
        L_0x0390:
            if (r0 == 0) goto L_0x03a0
            byte[] r1 = r0.zze
            if (r1 != 0) goto L_0x039d
            int r0 = r0.zzd
            r1 = 7
            if (r0 == r1) goto L_0x039d
            if (r0 != r8) goto L_0x03a0
        L_0x039d:
            r0 = 4096(0x1000, float:5.74E-42)
            goto L_0x03a3
        L_0x03a0:
            r0 = r5
            goto L_0x03a3
        L_0x03a2:
            r0 = r6
        L_0x03a3:
            switch(r4) {
                case 0: goto L_0x03e7;
                case 1: goto L_0x03e8;
                case 2: goto L_0x03e5;
                case 3: goto L_0x03e3;
                case 4: goto L_0x03e1;
                case 5: goto L_0x03de;
                case 6: goto L_0x03dc;
                case 7: goto L_0x03d9;
                case 8: goto L_0x03d6;
                case 9: goto L_0x03d3;
                case 10: goto L_0x03d0;
                case 11: goto L_0x03cd;
                case 12: goto L_0x03ca;
                case 13: goto L_0x03c7;
                case 14: goto L_0x03c4;
                case 15: goto L_0x03c0;
                case 16: goto L_0x03bd;
                case 17: goto L_0x03ba;
                case 18: goto L_0x03b7;
                case 19: goto L_0x03b4;
                case 20: goto L_0x03b1;
                case 21: goto L_0x03ae;
                case 22: goto L_0x03ab;
                case 23: goto L_0x03a8;
                default: goto L_0x03a6;
            }
        L_0x03a6:
            r5 = r9
            goto L_0x03e8
        L_0x03a8:
            r5 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x03e8
        L_0x03ab:
            r5 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x03e8
        L_0x03ae:
            r5 = 2097152(0x200000, float:2.938736E-39)
            goto L_0x03e8
        L_0x03b1:
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x03e8
        L_0x03b4:
            r5 = 524288(0x80000, float:7.34684E-40)
            goto L_0x03e8
        L_0x03b7:
            r5 = 262144(0x40000, float:3.67342E-40)
            goto L_0x03e8
        L_0x03ba:
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L_0x03e8
        L_0x03bd:
            r5 = 65536(0x10000, float:9.18355E-41)
            goto L_0x03e8
        L_0x03c0:
            r5 = 32768(0x8000, float:4.5918E-41)
            goto L_0x03e8
        L_0x03c4:
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L_0x03e8
        L_0x03c7:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x03e8
        L_0x03ca:
            r5 = 4096(0x1000, float:5.74E-42)
            goto L_0x03e8
        L_0x03cd:
            r5 = r16
            goto L_0x03e8
        L_0x03d0:
            r5 = r17
            goto L_0x03e8
        L_0x03d3:
            r5 = 512(0x200, float:7.175E-43)
            goto L_0x03e8
        L_0x03d6:
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x03e8
        L_0x03d9:
            r5 = 128(0x80, float:1.794E-43)
            goto L_0x03e8
        L_0x03dc:
            r5 = r11
            goto L_0x03e8
        L_0x03de:
            r5 = 32
            goto L_0x03e8
        L_0x03e1:
            r5 = r14
            goto L_0x03e8
        L_0x03e3:
            r5 = r13
            goto L_0x03e8
        L_0x03e5:
            r5 = r2
            goto L_0x03e8
        L_0x03e7:
            r5 = r6
        L_0x03e8:
            if (r5 != r9) goto L_0x03f1
            java.lang.String r0 = "Unknown AV1 level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r4, r0, r12)
            goto L_0x0006
        L_0x03f1:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r2.<init>(r0, r1)
            goto L_0x05b1
        L_0x0400:
            java.lang.String r0 = "Ignoring malformed AV1 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r1, r0, r12)
            goto L_0x0006
        L_0x0407:
            java.lang.String r1 = r0.zzk
            com.google.android.gms.internal.ads.zzk r0 = r0.zzE
            android.util.Pair r0 = zzb(r1, r3, r0)
            return r0
        L_0x0410:
            java.lang.String r0 = r0.zzk
            int r1 = r3.length
            if (r1 >= r15) goto L_0x041c
            java.lang.String r1 = "Ignoring malformed VP9 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x041c:
            r1 = r3[r6]     // Catch:{ NumberFormatException -> 0x04a3 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x04a3 }
            r3 = r3[r5]     // Catch:{ NumberFormatException -> 0x04a3 }
            int r0 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x04a3 }
            if (r1 == 0) goto L_0x0438
            if (r1 == r6) goto L_0x0436
            if (r1 == r5) goto L_0x0434
            if (r1 == r15) goto L_0x0432
            r3 = r9
            goto L_0x0439
        L_0x0432:
            r3 = r13
            goto L_0x0439
        L_0x0434:
            r3 = r2
            goto L_0x0439
        L_0x0436:
            r3 = r5
            goto L_0x0439
        L_0x0438:
            r3 = r6
        L_0x0439:
            if (r3 != r9) goto L_0x0442
            java.lang.String r0 = "Unknown VP9 profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r1, r0, r12)
            goto L_0x0006
        L_0x0442:
            r1 = 10
            if (r0 == r1) goto L_0x048a
            r1 = 11
            if (r0 == r1) goto L_0x048b
            if (r0 == r10) goto L_0x0488
            r1 = 21
            if (r0 == r1) goto L_0x0486
            r1 = 30
            if (r0 == r1) goto L_0x0484
            r1 = 31
            if (r0 == r1) goto L_0x0481
            r1 = 40
            if (r0 == r1) goto L_0x047f
            r1 = 41
            if (r0 == r1) goto L_0x047c
            r1 = 50
            if (r0 == r1) goto L_0x0479
            r1 = 51
            if (r0 == r1) goto L_0x0476
            switch(r0) {
                case 60: goto L_0x0473;
                case 61: goto L_0x0470;
                case 62: goto L_0x046d;
                default: goto L_0x046b;
            }
        L_0x046b:
            r5 = r9
            goto L_0x048b
        L_0x046d:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x048b
        L_0x0470:
            r5 = 4096(0x1000, float:5.74E-42)
            goto L_0x048b
        L_0x0473:
            r5 = r16
            goto L_0x048b
        L_0x0476:
            r5 = 512(0x200, float:7.175E-43)
            goto L_0x048b
        L_0x0479:
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x048b
        L_0x047c:
            r5 = 128(0x80, float:1.794E-43)
            goto L_0x048b
        L_0x047f:
            r5 = r11
            goto L_0x048b
        L_0x0481:
            r5 = 32
            goto L_0x048b
        L_0x0484:
            r5 = r14
            goto L_0x048b
        L_0x0486:
            r5 = r13
            goto L_0x048b
        L_0x0488:
            r5 = r2
            goto L_0x048b
        L_0x048a:
            r5 = r6
        L_0x048b:
            if (r5 != r9) goto L_0x0494
            java.lang.String r1 = "Unknown VP9 level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r0, r1, r12)
            goto L_0x0006
        L_0x0494:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r2.<init>(r0, r1)
            goto L_0x05b1
        L_0x04a3:
            java.lang.String r1 = "Ignoring malformed VP9 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x0006
        L_0x04aa:
            java.lang.String r0 = r0.zzk
            int r1 = r3.length
            java.lang.String r7 = "Ignoring malformed AVC codec string: "
            if (r1 >= r5) goto L_0x04b6
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r7, r12)
            goto L_0x0006
        L_0x04b6:
            r10 = r3[r6]     // Catch:{ NumberFormatException -> 0x0578 }
            int r10 = r10.length()     // Catch:{ NumberFormatException -> 0x0578 }
            if (r10 != r8) goto L_0x04d3
            r1 = r3[r6]     // Catch:{ NumberFormatException -> 0x0578 }
            java.lang.String r1 = r1.substring(r4, r5)     // Catch:{ NumberFormatException -> 0x0578 }
            int r1 = java.lang.Integer.parseInt(r1, r14)     // Catch:{ NumberFormatException -> 0x0578 }
            r3 = r3[r6]     // Catch:{ NumberFormatException -> 0x0578 }
            java.lang.String r3 = r3.substring(r2)     // Catch:{ NumberFormatException -> 0x0578 }
            int r0 = java.lang.Integer.parseInt(r3, r14)     // Catch:{ NumberFormatException -> 0x0578 }
            goto L_0x04e1
        L_0x04d3:
            if (r1 < r15) goto L_0x0567
            r1 = r3[r6]     // Catch:{ NumberFormatException -> 0x0578 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0578 }
            r3 = r3[r5]     // Catch:{ NumberFormatException -> 0x0578 }
            int r0 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0578 }
        L_0x04e1:
            r3 = 66
            if (r1 == r3) goto L_0x050a
            r3 = 77
            if (r1 == r3) goto L_0x050b
            r3 = 88
            if (r1 == r3) goto L_0x0508
            r3 = 100
            if (r1 == r3) goto L_0x0506
            r3 = 110(0x6e, float:1.54E-43)
            if (r1 == r3) goto L_0x0504
            r3 = 122(0x7a, float:1.71E-43)
            if (r1 == r3) goto L_0x0501
            r3 = 244(0xf4, float:3.42E-43)
            if (r1 == r3) goto L_0x04ff
            r5 = r9
            goto L_0x050b
        L_0x04ff:
            r5 = r11
            goto L_0x050b
        L_0x0501:
            r5 = 32
            goto L_0x050b
        L_0x0504:
            r5 = r14
            goto L_0x050b
        L_0x0506:
            r5 = r13
            goto L_0x050b
        L_0x0508:
            r5 = r2
            goto L_0x050b
        L_0x050a:
            r5 = r6
        L_0x050b:
            if (r5 != r9) goto L_0x0514
            java.lang.String r0 = "Unknown AVC profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r1, r0, r12)
            goto L_0x0006
        L_0x0514:
            switch(r0) {
                case 10: goto L_0x054f;
                case 11: goto L_0x054d;
                case 12: goto L_0x054b;
                case 13: goto L_0x0549;
                default: goto L_0x0517;
            }
        L_0x0517:
            switch(r0) {
                case 20: goto L_0x0546;
                case 21: goto L_0x0544;
                case 22: goto L_0x0541;
                default: goto L_0x051a;
            }
        L_0x051a:
            switch(r0) {
                case 30: goto L_0x053e;
                case 31: goto L_0x053b;
                case 32: goto L_0x0538;
                default: goto L_0x051d;
            }
        L_0x051d:
            switch(r0) {
                case 40: goto L_0x0535;
                case 41: goto L_0x0532;
                case 42: goto L_0x052f;
                default: goto L_0x0520;
            }
        L_0x0520:
            switch(r0) {
                case 50: goto L_0x052c;
                case 51: goto L_0x0528;
                case 52: goto L_0x0525;
                default: goto L_0x0523;
            }
        L_0x0523:
            r1 = r9
            goto L_0x0550
        L_0x0525:
            r1 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0550
        L_0x0528:
            r1 = 32768(0x8000, float:4.5918E-41)
            goto L_0x0550
        L_0x052c:
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0550
        L_0x052f:
            r1 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0550
        L_0x0532:
            r1 = 4096(0x1000, float:5.74E-42)
            goto L_0x0550
        L_0x0535:
            r1 = r16
            goto L_0x0550
        L_0x0538:
            r1 = r17
            goto L_0x0550
        L_0x053b:
            r1 = 512(0x200, float:7.175E-43)
            goto L_0x0550
        L_0x053e:
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0550
        L_0x0541:
            r1 = 128(0x80, float:1.794E-43)
            goto L_0x0550
        L_0x0544:
            r1 = r11
            goto L_0x0550
        L_0x0546:
            r1 = 32
            goto L_0x0550
        L_0x0549:
            r1 = r14
            goto L_0x0550
        L_0x054b:
            r1 = r13
            goto L_0x0550
        L_0x054d:
            r1 = r2
            goto L_0x0550
        L_0x054f:
            r1 = r6
        L_0x0550:
            if (r1 != r9) goto L_0x0559
            java.lang.String r1 = "Unknown AVC level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r0, r1, r12)
            goto L_0x0006
        L_0x0559:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.<init>(r0, r1)
            goto L_0x05b1
        L_0x0567:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0578 }
            r1.<init>(r7)     // Catch:{ NumberFormatException -> 0x0578 }
            r1.append(r0)     // Catch:{ NumberFormatException -> 0x0578 }
            java.lang.String r1 = r1.toString()     // Catch:{ NumberFormatException -> 0x0578 }
            com.google.android.gms.internal.ads.zzea.zzf(r12, r1)     // Catch:{ NumberFormatException -> 0x0578 }
            goto L_0x0006
        L_0x0578:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r7, r12)
            goto L_0x0006
        L_0x057d:
            java.lang.String r0 = r0.zzk
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            r2.<init>(r1, r1)
            int r1 = r3.length
            if (r1 >= r15) goto L_0x0591
            java.lang.String r1 = "Ignoring malformed H263 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
            goto L_0x05b1
        L_0x0591:
            r1 = r3[r6]     // Catch:{ NumberFormatException -> 0x05ac }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x05ac }
            r3 = r3[r5]     // Catch:{ NumberFormatException -> 0x05ac }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x05ac }
            android.util.Pair r4 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x05ac }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x05ac }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x05ac }
            r4.<init>(r1, r3)     // Catch:{ NumberFormatException -> 0x05ac }
            r2 = r4
            goto L_0x05b1
        L_0x05ac:
            java.lang.String r1 = "Ignoring malformed H263 codec string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r0, r1, r12)
        L_0x05b1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdk.zza(com.google.android.gms.internal.ads.zzz):android.util.Pair");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ae, code lost:
        if (r11.equals("L123") != false) goto L_0x0187;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair zzb(java.lang.String r10, java.lang.String[] r11, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzk r12) {
        /*
            int r0 = r11.length
            java.lang.String r1 = "Ignoring malformed HEVC codec string: "
            java.lang.String r2 = "CodecSpecificDataUtil"
            r3 = 0
            r4 = 4
            if (r0 >= r4) goto L_0x000d
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r10, r1, r2)
            return r3
        L_0x000d:
            java.util.regex.Pattern r0 = zzd
            r5 = 1
            r6 = r11[r5]
            java.util.regex.Matcher r0 = r0.matcher(r6)
            boolean r6 = r0.matches()
            if (r6 != 0) goto L_0x0020
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r10, r1, r2)
            return r3
        L_0x0020:
            java.lang.String r10 = r0.group(r5)
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r10)
            r1 = 4096(0x1000, float:5.74E-42)
            r6 = 6
            r7 = 2
            if (r0 == 0) goto L_0x0032
            r10 = r5
            goto L_0x004d
        L_0x0032:
            java.lang.String r0 = "2"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0044
            if (r12 == 0) goto L_0x0042
            int r10 = r12.zzd
            if (r10 != r6) goto L_0x0042
            r10 = r1
            goto L_0x004d
        L_0x0042:
            r10 = r7
            goto L_0x004d
        L_0x0044:
            java.lang.String r12 = "6"
            boolean r12 = r12.equals(r10)
            if (r12 == 0) goto L_0x0252
            r10 = r6
        L_0x004d:
            r12 = 3
            r11 = r11[r12]
            if (r11 != 0) goto L_0x0055
        L_0x0052:
            r12 = r3
            goto L_0x0240
        L_0x0055:
            int r0 = r11.hashCode()
            r8 = 16
            r9 = 8
            switch(r0) {
                case 70821: goto L_0x017b;
                case 70914: goto L_0x0170;
                case 70917: goto L_0x0165;
                case 71007: goto L_0x015b;
                case 71010: goto L_0x0150;
                case 74665: goto L_0x0146;
                case 74758: goto L_0x013c;
                case 74761: goto L_0x0132;
                case 74851: goto L_0x0128;
                case 74854: goto L_0x011d;
                case 2193639: goto L_0x0111;
                case 2193642: goto L_0x0105;
                case 2193732: goto L_0x00f9;
                case 2193735: goto L_0x00ed;
                case 2193738: goto L_0x00e1;
                case 2193825: goto L_0x00d5;
                case 2193828: goto L_0x00c9;
                case 2193831: goto L_0x00bd;
                case 2312803: goto L_0x00b2;
                case 2312806: goto L_0x00a8;
                case 2312896: goto L_0x009d;
                case 2312899: goto L_0x0092;
                case 2312902: goto L_0x0086;
                case 2312989: goto L_0x007a;
                case 2312992: goto L_0x006e;
                case 2312995: goto L_0x0062;
                default: goto L_0x0060;
            }
        L_0x0060:
            goto L_0x0186
        L_0x0062:
            java.lang.String r12 = "L186"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 12
            goto L_0x0187
        L_0x006e:
            java.lang.String r12 = "L183"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 11
            goto L_0x0187
        L_0x007a:
            java.lang.String r12 = "L180"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 10
            goto L_0x0187
        L_0x0086:
            java.lang.String r12 = "L156"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 9
            goto L_0x0187
        L_0x0092:
            java.lang.String r12 = "L153"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r9
            goto L_0x0187
        L_0x009d:
            java.lang.String r12 = "L150"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 7
            goto L_0x0187
        L_0x00a8:
            java.lang.String r12 = "L123"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            goto L_0x0187
        L_0x00b2:
            java.lang.String r12 = "L120"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 5
            goto L_0x0187
        L_0x00bd:
            java.lang.String r12 = "H186"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 25
            goto L_0x0187
        L_0x00c9:
            java.lang.String r12 = "H183"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 24
            goto L_0x0187
        L_0x00d5:
            java.lang.String r12 = "H180"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 23
            goto L_0x0187
        L_0x00e1:
            java.lang.String r12 = "H156"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 22
            goto L_0x0187
        L_0x00ed:
            java.lang.String r12 = "H153"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 21
            goto L_0x0187
        L_0x00f9:
            java.lang.String r12 = "H150"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 20
            goto L_0x0187
        L_0x0105:
            java.lang.String r12 = "H123"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 19
            goto L_0x0187
        L_0x0111:
            java.lang.String r12 = "H120"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 18
            goto L_0x0187
        L_0x011d:
            java.lang.String r12 = "L93"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r4
            goto L_0x0187
        L_0x0128:
            java.lang.String r0 = "L90"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L_0x0186
            r6 = r12
            goto L_0x0187
        L_0x0132:
            java.lang.String r12 = "L63"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r7
            goto L_0x0187
        L_0x013c:
            java.lang.String r12 = "L60"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r5
            goto L_0x0187
        L_0x0146:
            java.lang.String r12 = "L30"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 0
            goto L_0x0187
        L_0x0150:
            java.lang.String r12 = "H93"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 17
            goto L_0x0187
        L_0x015b:
            java.lang.String r12 = "H90"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r8
            goto L_0x0187
        L_0x0165:
            java.lang.String r12 = "H63"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 15
            goto L_0x0187
        L_0x0170:
            java.lang.String r12 = "H60"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 14
            goto L_0x0187
        L_0x017b:
            java.lang.String r12 = "H30"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 13
            goto L_0x0187
        L_0x0186:
            r6 = -1
        L_0x0187:
            switch(r6) {
                case 0: goto L_0x023c;
                case 1: goto L_0x0237;
                case 2: goto L_0x0232;
                case 3: goto L_0x022b;
                case 4: goto L_0x0224;
                case 5: goto L_0x021d;
                case 6: goto L_0x0218;
                case 7: goto L_0x0211;
                case 8: goto L_0x020a;
                case 9: goto L_0x0203;
                case 10: goto L_0x01fc;
                case 11: goto L_0x01f5;
                case 12: goto L_0x01ee;
                case 13: goto L_0x01e9;
                case 14: goto L_0x01e4;
                case 15: goto L_0x01dd;
                case 16: goto L_0x01d5;
                case 17: goto L_0x01cd;
                case 18: goto L_0x01c5;
                case 19: goto L_0x01bd;
                case 20: goto L_0x01b4;
                case 21: goto L_0x01ac;
                case 22: goto L_0x01a4;
                case 23: goto L_0x019c;
                case 24: goto L_0x0194;
                case 25: goto L_0x018c;
                default: goto L_0x018a;
            }
        L_0x018a:
            goto L_0x0052
        L_0x018c:
            r12 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0194:
            r12 = 8388608(0x800000, float:1.17549435E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x019c:
            r12 = 2097152(0x200000, float:2.938736E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01a4:
            r12 = 524288(0x80000, float:7.34684E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01ac:
            r12 = 131072(0x20000, float:1.83671E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01b4:
            r12 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01bd:
            r12 = 8192(0x2000, float:1.14794E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01c5:
            r12 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01cd:
            r12 = 512(0x200, float:7.175E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01d5:
            r12 = 128(0x80, float:1.794E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01dd:
            r12 = 32
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01e4:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            goto L_0x0240
        L_0x01e9:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            goto L_0x0240
        L_0x01ee:
            r12 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01f5:
            r12 = 4194304(0x400000, float:5.877472E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01fc:
            r12 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0203:
            r12 = 262144(0x40000, float:3.67342E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x020a:
            r12 = 65536(0x10000, float:9.18355E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0211:
            r12 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0218:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            goto L_0x0240
        L_0x021d:
            r12 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0224:
            r12 = 256(0x100, float:3.59E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x022b:
            r12 = 64
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0232:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            goto L_0x0240
        L_0x0237:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            goto L_0x0240
        L_0x023c:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
        L_0x0240:
            if (r12 != 0) goto L_0x0248
            java.lang.String r10 = "Unknown HEVC level string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r11, r10, r2)
            return r3
        L_0x0248:
            android.util.Pair r11 = new android.util.Pair
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.<init>(r10, r12)
            return r11
        L_0x0252:
            java.lang.String r11 = "Unknown HEVC profile string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r10, r11, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdk.zzb(java.lang.String, java.lang.String[], com.google.android.gms.internal.ads.zzk):android.util.Pair");
    }

    public static String zzc(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
    }

    public static String zzd(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        int i5;
        Object[] objArr = {zzc[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)};
        String str = zzex.zza;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i6 = 6;
        while (true) {
            if (i6 <= 0) {
                break;
            }
            int i7 = i6 - 1;
            if (iArr[i7] != 0) {
                break;
            }
            i6 = i7;
        }
        for (i5 = 0; i5 < i6; i5++) {
            sb.append(String.format(".%02X", new Object[]{Integer.valueOf(iArr[i5])}));
        }
        return sb.toString();
    }

    public static byte[] zze(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[(i2 + 4)];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }
}
