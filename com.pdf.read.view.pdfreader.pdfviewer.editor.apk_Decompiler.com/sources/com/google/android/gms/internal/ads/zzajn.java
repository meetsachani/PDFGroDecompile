package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

final class zzajn {
    private static final zzfwe zza = zzfwe.zzb(zzfva.zzc(':'));
    private static final zzfwe zzb = zzfwe.zzb(zzfva.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(com.google.android.gms.internal.ads.zzadw r31, com.google.android.gms.internal.ads.zzaer r32, java.util.List r33) throws java.io.IOException {
        /*
            r30 = this;
            r1 = r30
            r0 = r31
            r2 = r32
            int r3 = r1.zzd
            r6 = 1
            if (r3 == 0) goto L_0x01fb
            r7 = 8
            r8 = 2
            r9 = 0
            if (r3 == r6) goto L_0x01c9
            r12 = 2817(0xb01, float:3.947E-42)
            r13 = 2816(0xb00, float:3.946E-42)
            r14 = 2192(0x890, float:3.072E-42)
            r15 = 3
            if (r3 == r8) goto L_0x0150
            long r16 = r31.zzf()
            long r18 = r31.zzd()
            long r20 = r31.zzf()
            long r18 = r18 - r20
            int r3 = r1.zze
            long r4 = (long) r3
            com.google.android.gms.internal.ads.zzen r3 = new com.google.android.gms.internal.ads.zzen
            long r4 = r18 - r4
            int r4 = (int) r4
            r3.<init>((int) r4)
            byte[] r5 = r3.zzN()
            r0.zzi(r5, r9, r4)
            r0 = r9
        L_0x003b:
            java.util.List r4 = r1.zzc
            int r5 = r4.size()
            if (r0 >= r5) goto L_0x0149
            java.lang.Object r4 = r4.get(r0)
            com.google.android.gms.internal.ads.zzajm r4 = (com.google.android.gms.internal.ads.zzajm) r4
            long r9 = r4.zza
            long r9 = r9 - r16
            int r7 = (int) r9
            r3.zzL(r7)
            r7 = 4
            r3.zzM(r7)
            int r9 = r3.zzi()
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r5 = r3.zzB(r9, r10)
            int r19 = r5.hashCode()
            r22 = -1
            switch(r19) {
                case -1711564334: goto L_0x0091;
                case -1332107749: goto L_0x0087;
                case -1251387154: goto L_0x007d;
                case -830665521: goto L_0x0073;
                case 1760745220: goto L_0x0069;
                default: goto L_0x0068;
            }
        L_0x0068:
            goto L_0x009b
        L_0x0069:
            java.lang.String r11 = "Super_SlowMotion_BGM"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x009b
            r5 = r8
            goto L_0x009d
        L_0x0073:
            java.lang.String r11 = "Super_SlowMotion_Deflickering_On"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x009b
            r5 = r7
            goto L_0x009d
        L_0x007d:
            java.lang.String r11 = "Super_SlowMotion_Data"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x009b
            r5 = r6
            goto L_0x009d
        L_0x0087:
            java.lang.String r11 = "Super_SlowMotion_Edit_Data"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x009b
            r5 = r15
            goto L_0x009d
        L_0x0091:
            java.lang.String r11 = "SlowMotion_Data"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x009b
            r5 = 0
            goto L_0x009d
        L_0x009b:
            r5 = r22
        L_0x009d:
            r11 = 0
            if (r5 == 0) goto L_0x00b9
            if (r5 == r6) goto L_0x00b7
            if (r5 == r8) goto L_0x00b5
            if (r5 == r15) goto L_0x00b2
            if (r5 != r7) goto L_0x00ab
            r5 = 2820(0xb04, float:3.952E-42)
            goto L_0x00ba
        L_0x00ab:
            java.lang.String r0 = "Invalid SEF name"
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r11)
            throw r0
        L_0x00b2:
            r5 = 2819(0xb03, float:3.95E-42)
            goto L_0x00ba
        L_0x00b5:
            r5 = r12
            goto L_0x00ba
        L_0x00b7:
            r5 = r13
            goto L_0x00ba
        L_0x00b9:
            r5 = r14
        L_0x00ba:
            int r4 = r4.zzb
            int r9 = r9 + 8
            int r4 = r4 - r9
            if (r5 == r14) goto L_0x00d7
            if (r5 == r13) goto L_0x00d4
            if (r5 == r12) goto L_0x00d4
            r4 = 2819(0xb03, float:3.95E-42)
            if (r5 == r4) goto L_0x00d4
            r4 = 2820(0xb04, float:3.952E-42)
            if (r5 != r4) goto L_0x00ce
            goto L_0x00d4
        L_0x00ce:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x00d4:
            r7 = r33
            goto L_0x0144
        L_0x00d7:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r4 = r3.zzB(r4, r10)
            com.google.android.gms.internal.ads.zzfwe r5 = zzb
            java.util.List r4 = r5.zzf(r4)
            r9 = 0
        L_0x00e7:
            int r5 = r4.size()
            if (r9 >= r5) goto L_0x013a
            com.google.android.gms.internal.ads.zzfwe r5 = zza
            java.lang.Object r10 = r4.get(r9)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            java.util.List r10 = r5.zzf(r10)
            int r5 = r10.size()
            if (r5 != r15) goto L_0x0135
            r5 = 0
            java.lang.Object r23 = r10.get(r5)     // Catch:{ NumberFormatException -> 0x012f }
            java.lang.String r23 = (java.lang.String) r23     // Catch:{ NumberFormatException -> 0x012f }
            long r25 = java.lang.Long.parseLong(r23)     // Catch:{ NumberFormatException -> 0x012f }
            java.lang.Object r23 = r10.get(r6)     // Catch:{ NumberFormatException -> 0x012f }
            java.lang.String r23 = (java.lang.String) r23     // Catch:{ NumberFormatException -> 0x012f }
            long r27 = java.lang.Long.parseLong(r23)     // Catch:{ NumberFormatException -> 0x012f }
            java.lang.Object r10 = r10.get(r8)     // Catch:{ NumberFormatException -> 0x012f }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ NumberFormatException -> 0x012f }
            int r10 = java.lang.Integer.parseInt(r10)     // Catch:{ NumberFormatException -> 0x012f }
            int r10 = r10 + -1
            int r29 = r6 << r10
            com.google.android.gms.internal.ads.zzahn r10 = new com.google.android.gms.internal.ads.zzahn     // Catch:{ NumberFormatException -> 0x012f }
            r24 = r10
            r24.<init>(r25, r27, r29)     // Catch:{ NumberFormatException -> 0x012f }
            r7.add(r10)     // Catch:{ NumberFormatException -> 0x012f }
            int r9 = r9 + 1
            goto L_0x00e7
        L_0x012f:
            r0 = move-exception
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r11, r0)
            throw r0
        L_0x0135:
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r11, r11)
            throw r0
        L_0x013a:
            com.google.android.gms.internal.ads.zzaho r4 = new com.google.android.gms.internal.ads.zzaho
            r4.<init>(r7)
            r7 = r33
            r7.add(r4)
        L_0x0144:
            int r0 = r0 + 1
            r9 = 0
            goto L_0x003b
        L_0x0149:
            r9 = 0
            r2.zza = r9
            r0 = r6
            goto L_0x0218
        L_0x0150:
            long r3 = r31.zzd()
            int r9 = r1.zze
            int r9 = r9 + -20
            com.google.android.gms.internal.ads.zzen r10 = new com.google.android.gms.internal.ads.zzen
            r10.<init>((int) r9)
            byte[] r11 = r10.zzN()
            r5 = 0
            r0.zzi(r11, r5, r9)
            r0 = 0
        L_0x0166:
            int r11 = r9 / 12
            if (r0 >= r11) goto L_0x01ad
            r10.zzM(r8)
            short r11 = r10.zzD()
            if (r11 == r14) goto L_0x0185
            if (r11 == r13) goto L_0x0185
            if (r11 == r12) goto L_0x0185
            r5 = 2819(0xb03, float:3.95E-42)
            if (r11 == r5) goto L_0x0185
            r5 = 2820(0xb04, float:3.952E-42)
            if (r11 == r5) goto L_0x0185
            r10.zzM(r7)
            r33 = r9
            goto L_0x01a0
        L_0x0185:
            int r5 = r1.zze
            long r12 = (long) r5
            long r12 = r3 - r12
            int r5 = r10.zzi()
            r33 = r9
            long r8 = (long) r5
            int r5 = r10.zzi()
            java.util.List r14 = r1.zzc
            com.google.android.gms.internal.ads.zzajm r6 = new com.google.android.gms.internal.ads.zzajm
            long r12 = r12 - r8
            r6.<init>(r11, r12, r5)
            r14.add(r6)
        L_0x01a0:
            int r0 = r0 + 1
            r9 = r33
            r6 = 1
            r8 = 2
            r12 = 2817(0xb01, float:3.947E-42)
            r13 = 2816(0xb00, float:3.946E-42)
            r14 = 2192(0x890, float:3.072E-42)
            goto L_0x0166
        L_0x01ad:
            java.util.List r0 = r1.zzc
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x01bb
            r3 = 0
            r2.zza = r3
        L_0x01b9:
            r0 = 1
            goto L_0x0218
        L_0x01bb:
            r1.zzd = r15
            r3 = 0
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.ads.zzajm r0 = (com.google.android.gms.internal.ads.zzajm) r0
            long r3 = r0.zza
            r2.zza = r3
            goto L_0x01b9
        L_0x01c9:
            r3 = r9
            com.google.android.gms.internal.ads.zzen r4 = new com.google.android.gms.internal.ads.zzen
            r4.<init>((int) r7)
            byte[] r5 = r4.zzN()
            r0.zzi(r5, r3, r7)
            int r3 = r4.zzi()
            int r3 = r3 + r7
            r1.zze = r3
            int r3 = r4.zzg()
            r4 = 1397048916(0x53454654, float:8.4728847E11)
            if (r3 == r4) goto L_0x01eb
            r3 = 0
            r2.zza = r3
            goto L_0x01b9
        L_0x01eb:
            long r3 = r31.zzf()
            int r0 = r1.zze
            int r0 = r0 + -12
            long r5 = (long) r0
            long r3 = r3 - r5
            r2.zza = r3
            r0 = 2
            r1.zzd = r0
            goto L_0x01b9
        L_0x01fb:
            r3 = 0
            long r5 = r31.zzd()
            r7 = -1
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 == 0) goto L_0x020d
            r7 = 8
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x020f
        L_0x020d:
            r4 = r3
            goto L_0x0213
        L_0x020f:
            r3 = -8
            long r4 = r5 + r3
        L_0x0213:
            r2.zza = r4
            r0 = 1
            r1.zzd = r0
        L_0x0218:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajn.zza(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer, java.util.List):int");
    }

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }
}
