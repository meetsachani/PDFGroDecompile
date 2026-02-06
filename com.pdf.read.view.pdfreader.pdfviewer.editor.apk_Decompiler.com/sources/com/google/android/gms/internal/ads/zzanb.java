package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

public final class zzanb implements zzamz {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzafb zzc;
    @Nullable
    private final zzaor zzd;
    private final String zze;
    @Nullable
    private final zzen zzf;
    @Nullable
    private final zzanr zzg;
    private final boolean[] zzh = new boolean[4];
    private final zzana zzi = new zzana(128);
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;

    public zzanb(@Nullable zzaor zzaor, String str) {
        zzen zzen;
        this.zzd = zzaor;
        this.zze = str;
        if (zzaor != null) {
            this.zzg = new zzanr(178, 128);
            zzen = new zzen();
        } else {
            zzen = null;
            this.zzg = null;
        }
        this.zzf = zzen;
        this.zzn = C.TIME_UNSET;
        this.zzp = C.TIME_UNSET;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0189  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(com.google.android.gms.internal.ads.zzen r29) {
        /*
            r28 = this;
            r0 = r28
            r2 = 4
            r4 = 3
            com.google.android.gms.internal.ads.zzafb r5 = r0.zzc
            com.google.android.gms.internal.ads.zzdd.zzb(r5)
            int r5 = r29.zzc()
            int r6 = r29.zzd()
            byte[] r7 = r29.zzN()
            long r8 = r0.zzj
            int r10 = r29.zza()
            long r10 = (long) r10
            long r8 = r8 + r10
            r0.zzj = r8
            com.google.android.gms.internal.ads.zzafb r8 = r0.zzc
            int r9 = r29.zza()
            r10 = r29
            r8.zzr(r10, r9)
        L_0x002a:
            boolean[] r8 = r0.zzh
            int r8 = com.google.android.gms.internal.ads.zzfv.zza(r7, r5, r6, r8)
            if (r8 != r6) goto L_0x0043
            boolean r1 = r0.zzl
            if (r1 != 0) goto L_0x003b
            com.google.android.gms.internal.ads.zzana r1 = r0.zzi
            r1.zza(r7, r5, r6)
        L_0x003b:
            com.google.android.gms.internal.ads.zzanr r1 = r0.zzg
            if (r1 == 0) goto L_0x0042
            r1.zza(r7, r5, r6)
        L_0x0042:
            return
        L_0x0043:
            byte[] r9 = r29.zzN()
            int r11 = r8 + 3
            byte r9 = r9[r11]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r12 = r8 - r5
            boolean r13 = r0.zzl
            if (r13 != 0) goto L_0x0131
            if (r12 <= 0) goto L_0x005a
            com.google.android.gms.internal.ads.zzana r13 = r0.zzi
            r13.zza(r7, r5, r8)
        L_0x005a:
            if (r12 >= 0) goto L_0x005e
            int r13 = -r12
            goto L_0x005f
        L_0x005e:
            r13 = 0
        L_0x005f:
            com.google.android.gms.internal.ads.zzana r15 = r0.zzi
            boolean r13 = r15.zzc(r9, r13)
            if (r13 == 0) goto L_0x0131
            java.lang.String r13 = r0.zzb
            r13.getClass()
            java.lang.String r14 = r0.zze
            byte[] r3 = r15.zzc
            int r4 = r15.zza
            byte[] r3 = java.util.Arrays.copyOf(r3, r4)
            byte r4 = r3[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r17 = 5
            byte r1 = r3[r17]
            r2 = r1 & 255(0xff, float:3.57E-43)
            r18 = 6
            byte r10 = r3[r18]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r18 = 7
            r19 = r11
            byte r11 = r3[r18]
            r11 = r11 & 240(0xf0, float:3.36E-43)
            r1 = r1 & 15
            r20 = r6
            r6 = 4
            int r4 = r4 << r6
            int r2 = r2 >> r6
            r2 = r2 | r4
            int r4 = r11 >> 4
            r11 = 8
            int r1 = r1 << r11
            r1 = r1 | r10
            r10 = 2
            if (r4 == r10) goto L_0x00b5
            r10 = 3
            if (r4 == r10) goto L_0x00b0
            if (r4 == r6) goto L_0x00a8
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x00a6:
            r10 = 3
            goto L_0x00bf
        L_0x00a8:
            int r4 = r1 * 121
            int r6 = r2 * 100
        L_0x00ac:
            float r4 = (float) r4
            float r6 = (float) r6
            float r4 = r4 / r6
            goto L_0x00a6
        L_0x00b0:
            int r4 = r1 * 16
            int r6 = r2 * 9
            goto L_0x00ac
        L_0x00b5:
            r4 = r6
            int r6 = r1 * 4
            r10 = 3
            int r4 = r2 * 3
            float r6 = (float) r6
            float r4 = (float) r4
            float r4 = r6 / r4
        L_0x00bf:
            com.google.android.gms.internal.ads.zzx r6 = new com.google.android.gms.internal.ads.zzx
            r6.<init>()
            r6.zzS(r13)
            r6.zzG(r14)
            java.lang.String r13 = "video/mpeg2"
            r6.zzah(r13)
            r6.zzam(r2)
            r6.zzQ(r1)
            r6.zzad(r4)
            java.util.List r1 = java.util.Collections.singletonList(r3)
            r6.zzT(r1)
            com.google.android.gms.internal.ads.zzz r1 = r6.zzan()
            byte r2 = r3[r18]
            r2 = r2 & 15
            int r2 = r2 + -1
            r13 = 0
            if (r2 < 0) goto L_0x0112
            if (r2 >= r11) goto L_0x0112
            double[] r4 = zza
            r13 = r4[r2]
            int r2 = r15.zzb
            int r2 = r2 + 9
            byte r2 = r3[r2]
            r3 = r2 & 96
            int r3 = r3 >> 5
            r2 = r2 & 31
            if (r3 == r2) goto L_0x010b
            double r3 = (double) r3
            r6 = 1
            int r2 = r2 + r6
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r16
            double r10 = (double) r2
            double r3 = r3 / r10
            double r13 = r13 * r3
        L_0x010b:
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r2 = r2 / r13
            long r13 = (long) r2
        L_0x0112:
            java.lang.Long r2 = java.lang.Long.valueOf(r13)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            com.google.android.gms.internal.ads.zzafb r2 = r0.zzc
            java.lang.Object r3 = r1.first
            com.google.android.gms.internal.ads.zzz r3 = (com.google.android.gms.internal.ads.zzz) r3
            r2.zzm(r3)
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.zzm = r1
            r1 = 1
            r0.zzl = r1
            goto L_0x0135
        L_0x0131:
            r20 = r6
            r19 = r11
        L_0x0135:
            com.google.android.gms.internal.ads.zzanr r1 = r0.zzg
            if (r1 == 0) goto L_0x0174
            if (r12 <= 0) goto L_0x0140
            r1.zza(r7, r5, r8)
            r2 = 0
            goto L_0x0141
        L_0x0140:
            int r2 = -r12
        L_0x0141:
            boolean r2 = r1.zzd(r2)
            if (r2 == 0) goto L_0x015f
            byte[] r2 = r1.zza
            int r3 = r1.zzb
            int r2 = com.google.android.gms.internal.ads.zzfv.zzc(r2, r3)
            com.google.android.gms.internal.ads.zzen r3 = r0.zzf
            java.lang.String r4 = com.google.android.gms.internal.ads.zzex.zza
            byte[] r4 = r1.zza
            r3.zzJ(r4, r2)
            com.google.android.gms.internal.ads.zzaor r2 = r0.zzd
            long r4 = r0.zzp
            r2.zzb(r4, r3)
        L_0x015f:
            r2 = 178(0xb2, float:2.5E-43)
            if (r9 != r2) goto L_0x0174
            byte[] r3 = r29.zzN()
            r4 = 2
            int r5 = r8 + 2
            byte r3 = r3[r5]
            r5 = 1
            if (r3 != r5) goto L_0x0172
            r1.zzc(r2)
        L_0x0172:
            r9 = r2
            goto L_0x0175
        L_0x0174:
            r4 = 2
        L_0x0175:
            if (r9 == 0) goto L_0x0189
            r1 = 179(0xb3, float:2.51E-43)
            if (r9 != r1) goto L_0x017c
            goto L_0x0189
        L_0x017c:
            r1 = 184(0xb8, float:2.58E-43)
            if (r9 != r1) goto L_0x0186
            r1 = 1
            r0.zzq = r1
            r2 = r1
            goto L_0x01ec
        L_0x0186:
            r2 = 1
            goto L_0x01ec
        L_0x0189:
            int r6 = r20 - r8
            boolean r1 = r0.zzr
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L_0x01b7
            boolean r1 = r0.zzl
            if (r1 == 0) goto L_0x01b7
            long r10 = r0.zzp
            int r1 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x01b7
            boolean r1 = r0.zzq
            long r12 = r0.zzj
            long r14 = r0.zzo
            long r12 = r12 - r14
            int r5 = (int) r12
            int r25 = r5 - r6
            com.google.android.gms.internal.ads.zzafb r5 = r0.zzc
            r27 = 0
            r21 = r5
            r22 = r10
            r24 = r1
            r26 = r6
            r21.zzt(r22, r24, r25, r26, r27)
        L_0x01b7:
            boolean r1 = r0.zzk
            if (r1 == 0) goto L_0x01c3
            boolean r1 = r0.zzr
            if (r1 == 0) goto L_0x01c0
            goto L_0x01c3
        L_0x01c0:
            r1 = 0
            r2 = 1
            goto L_0x01e5
        L_0x01c3:
            long r10 = r0.zzj
            long r5 = (long) r6
            long r10 = r10 - r5
            r0.zzo = r10
            long r5 = r0.zzn
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x01d0
            goto L_0x01db
        L_0x01d0:
            long r5 = r0.zzp
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x01da
            long r10 = r0.zzm
            long r5 = r5 + r10
            goto L_0x01db
        L_0x01da:
            r5 = r2
        L_0x01db:
            r0.zzp = r5
            r1 = 0
            r0.zzq = r1
            r0.zzn = r2
            r2 = 1
            r0.zzk = r2
        L_0x01e5:
            if (r9 != 0) goto L_0x01e9
            r14 = r2
            goto L_0x01ea
        L_0x01e9:
            r14 = r1
        L_0x01ea:
            r0.zzr = r14
        L_0x01ec:
            r10 = r29
            r5 = r19
            r6 = r20
            r2 = 4
            r4 = 3
            goto L_0x002a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzanb.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    public final void zzb(zzady zzady, zzaon zzaon) {
        zzaon.zzc();
        this.zzb = zzaon.zzb();
        this.zzc = zzady.zzw(zzaon.zza(), 2);
        zzaor zzaor = this.zzd;
        if (zzaor != null) {
            zzaor.zzc(zzady, zzaon);
        }
    }

    public final void zzc(boolean z) {
        zzdd.zzb(this.zzc);
        if (z) {
            boolean z2 = this.zzq;
            long j = this.zzj - this.zzo;
            this.zzc.zzt(this.zzp, z2 ? 1 : 0, (int) j, 0, (zzafa) null);
        }
    }

    public final void zzd(long j, int i) {
        this.zzn = j;
    }

    public final void zze() {
        zzfv.zzi(this.zzh);
        this.zzi.zzb();
        zzanr zzanr = this.zzg;
        if (zzanr != null) {
            zzanr.zzb();
        }
        this.zzj = 0;
        this.zzk = false;
        this.zzn = C.TIME_UNSET;
        this.zzp = C.TIME_UNSET;
    }
}
