package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public final class zzajj implements zzadv, zzaeu {
    private long zzA;
    private int zzB;
    @Nullable
    private zzahm zzC;
    private final zzakr zza;
    private final int zzb;
    private final zzen zzc;
    private final zzen zzd;
    private final zzen zze;
    private final zzen zzf;
    private final ArrayDeque zzg;
    private final zzajn zzh;
    private final List zzi;
    private zzfyq zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private int zzn;
    @Nullable
    private zzen zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private long zzv;
    private zzady zzw;
    private zzaji[] zzx;
    private long[][] zzy;
    private int zzz;

    @Deprecated
    public zzajj() {
        this(zzakr.zza, 16);
    }

    private static int zzj(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static int zzk(zzajs zzajs, long j) {
        int zza2 = zzajs.zza(j);
        return zza2 == -1 ? zzajs.zzb(j) : zza2;
    }

    private static long zzl(zzajs zzajs, long j, long j2) {
        int zzk2 = zzk(zzajs, j);
        return zzk2 == -1 ? j2 : Math.min(zzajs.zzc[zzk2], j2);
    }

    private final void zzm() {
        this.zzk = 0;
        this.zzn = 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v20, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzn(long r32) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r31 = this;
            r0 = r31
            r1 = 0
            r2 = 1
        L_0x0004:
            java.util.ArrayDeque r3 = r0.zzg
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L_0x02b4
            java.lang.Object r4 = r3.peek()
            com.google.android.gms.internal.ads.zzfc r4 = (com.google.android.gms.internal.ads.zzfc) r4
            long r6 = r4.zza
            int r4 = (r6 > r32 ? 1 : (r6 == r32 ? 0 : -1))
            if (r4 != 0) goto L_0x02b4
            java.lang.Object r4 = r3.pop()
            r6 = r4
            com.google.android.gms.internal.ads.zzfc r6 = (com.google.android.gms.internal.ads.zzfc) r6
            int r4 = r6.zzd
            r7 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r4 != r7) goto L_0x02a3
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            com.google.android.gms.internal.ads.zzfc r4 = r6.zza(r4)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            if (r4 == 0) goto L_0x0039
            com.google.android.gms.internal.ads.zzav r4 = com.google.android.gms.internal.ads.zzaix.zzb(r4)
            goto L_0x003a
        L_0x0039:
            r4 = 0
        L_0x003a:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r7 = r0.zzB
            if (r7 != r2) goto L_0x0045
            r12 = r2
            goto L_0x0046
        L_0x0045:
            r12 = r1
        L_0x0046:
            com.google.android.gms.internal.ads.zzaej r13 = new com.google.android.gms.internal.ads.zzaej
            r13.<init>()
            r7 = 1969517665(0x75647461, float:2.8960062E32)
            com.google.android.gms.internal.ads.zzfd r7 = r6.zzb(r7)
            if (r7 == 0) goto L_0x005d
            com.google.android.gms.internal.ads.zzav r7 = com.google.android.gms.internal.ads.zzaix.zzc(r7)
            r13.zzb(r7)
            r11 = r7
            goto L_0x005e
        L_0x005d:
            r11 = 0
        L_0x005e:
            com.google.android.gms.internal.ads.zzav r10 = new com.google.android.gms.internal.ads.zzav
            r7 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.gms.internal.ads.zzfd r7 = r6.zzb(r7)
            r7.getClass()
            com.google.android.gms.internal.ads.zzen r7 = r7.zza
            com.google.android.gms.internal.ads.zzfh r7 = com.google.android.gms.internal.ads.zzaix.zzd(r7)
            com.google.android.gms.internal.ads.zzau[] r8 = new com.google.android.gms.internal.ads.zzau[r2]
            r8[r1] = r7
            r17 = r15
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.<init>(r14, r8)
            int r8 = r0.zzb
            r7 = r8 & 1
            if (r2 == r7) goto L_0x0087
            r18 = r1
            goto L_0x0089
        L_0x0087:
            r18 = r2
        L_0x0089:
            com.google.android.gms.internal.ads.zzajh r19 = new com.google.android.gms.internal.ads.zzajh
            r19.<init>()
            r20 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r22 = 0
            r7 = r13
            r23 = r8
            r8 = r20
            r1 = r10
            r10 = r22
            r24 = r11
            r11 = r18
            r18 = r13
            r13 = r19
            java.util.List r6 = com.google.android.gms.internal.ads.zzaix.zzf(r6, r7, r8, r10, r11, r12, r13)
            java.lang.String r7 = com.google.android.gms.internal.ads.zzajg.zza(r6)
            r12 = r14
            r9 = 0
            r10 = 0
            r11 = -1
        L_0x00b1:
            int r8 = r6.size()
            if (r9 >= r8) goto L_0x0208
            java.lang.Object r8 = r6.get(r9)
            com.google.android.gms.internal.ads.zzajs r8 = (com.google.android.gms.internal.ads.zzajs) r8
            int r5 = r8.zzb
            if (r5 != 0) goto L_0x00cd
            r27 = r6
            r15 = r9
            r28 = r24
            r8 = -1
            r24 = r1
            r1 = r17
            goto L_0x01f7
        L_0x00cd:
            com.google.android.gms.internal.ads.zzajp r5 = r8.zza
            com.google.android.gms.internal.ads.zzaji r14 = new com.google.android.gms.internal.ads.zzaji
            com.google.android.gms.internal.ads.zzady r15 = r0.zzw
            int r22 = r10 + 1
            int r2 = r5.zzb
            com.google.android.gms.internal.ads.zzafb r10 = r15.zzw(r10, r2)
            r14.<init>(r5, r8, r10)
            r15 = r9
            long r9 = r5.zze
            r25 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r27 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r27 == 0) goto L_0x00ed
        L_0x00ea:
            r27 = r6
            goto L_0x00f0
        L_0x00ed:
            long r9 = r8.zzh
            goto L_0x00ea
        L_0x00f0:
            com.google.android.gms.internal.ads.zzafb r6 = r14.zzc
            r6.zzl(r9)
            long r12 = java.lang.Math.max(r12, r9)
            com.google.android.gms.internal.ads.zzz r5 = r5.zzg
            java.lang.String r9 = r5.zzo
            java.lang.String r10 = "audio/true-hd"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L_0x010a
            int r8 = r8.zze
            int r8 = r8 * 16
            goto L_0x010e
        L_0x010a:
            int r8 = r8.zze
            int r8 = r8 + 30
        L_0x010e:
            com.google.android.gms.internal.ads.zzx r9 = r5.zzb()
            r9.zzX(r8)
            r8 = 2
            if (r2 != r8) goto L_0x0129
            int r2 = r5.zzf
            r8 = r23 & 8
            if (r8 == 0) goto L_0x0125
            r8 = -1
            if (r11 != r8) goto L_0x0123
            r8 = 1
            goto L_0x0124
        L_0x0123:
            r8 = 2
        L_0x0124:
            r2 = r2 | r8
        L_0x0125:
            r9.zzaf(r2)
            r2 = 2
        L_0x0129:
            r8 = 1
            if (r2 != r8) goto L_0x013f
            boolean r8 = r18.zza()
            if (r8 == 0) goto L_0x013f
            r8 = r18
            int r10 = r8.zza
            r9.zzM(r10)
            int r10 = r8.zzb
            r9.zzN(r10)
            goto L_0x0141
        L_0x013f:
            r8 = r18
        L_0x0141:
            com.google.android.gms.internal.ads.zzav r5 = r5.zzl
            java.util.List r10 = r0.zzi
            boolean r18 = r10.isEmpty()
            if (r18 == 0) goto L_0x0151
            r18 = r8
            r10 = r24
            r8 = 0
            goto L_0x015a
        L_0x0151:
            r18 = r8
            com.google.android.gms.internal.ads.zzav r8 = new com.google.android.gms.internal.ads.zzav
            r8.<init>(r10)
            r10 = r24
        L_0x015a:
            com.google.android.gms.internal.ads.zzav[] r8 = new com.google.android.gms.internal.ads.zzav[]{r8, r10, r1}
            if (r5 == 0) goto L_0x016c
            r24 = r1
            r28 = r10
            r29 = r12
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x017f
        L_0x016c:
            com.google.android.gms.internal.ads.zzav r5 = new com.google.android.gms.internal.ads.zzav
            r24 = r1
            r28 = r10
            r1 = 0
            com.google.android.gms.internal.ads.zzau[] r10 = new com.google.android.gms.internal.ads.zzau[r1]
            r29 = r12
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.<init>(r12, r10)
        L_0x017f:
            if (r4 == 0) goto L_0x01c3
            r1 = 0
        L_0x0182:
            int r10 = r4.zza()
            if (r1 >= r10) goto L_0x01c3
            com.google.android.gms.internal.ads.zzau r10 = r4.zzb(r1)
            boolean r12 = r10 instanceof com.google.android.gms.internal.ads.zzfa
            if (r12 == 0) goto L_0x01bb
            com.google.android.gms.internal.ads.zzfa r10 = (com.google.android.gms.internal.ads.zzfa) r10
            java.lang.String r12 = r10.zza
            java.lang.String r13 = "com.android.capture.fps"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x01af
            r12 = 2
            if (r2 != r12) goto L_0x01ab
            r12 = 1
            com.google.android.gms.internal.ads.zzau[] r13 = new com.google.android.gms.internal.ads.zzau[r12]
            r20 = 0
            r13[r20] = r10
            com.google.android.gms.internal.ads.zzav r5 = r5.zzc(r13)
            goto L_0x01bc
        L_0x01ab:
            r12 = 1
            r20 = 0
            goto L_0x01bc
        L_0x01af:
            r12 = 1
            r20 = 0
            com.google.android.gms.internal.ads.zzau[] r13 = new com.google.android.gms.internal.ads.zzau[r12]
            r13[r20] = r10
            com.google.android.gms.internal.ads.zzav r5 = r5.zzc(r13)
            goto L_0x01bc
        L_0x01bb:
            r12 = 1
        L_0x01bc:
            int r1 = r1 + r12
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0182
        L_0x01c3:
            r12 = 1
            r1 = 0
        L_0x01c5:
            r10 = 3
            if (r1 >= r10) goto L_0x01d0
            r10 = r8[r1]
            com.google.android.gms.internal.ads.zzav r5 = r5.zzd(r10)
            int r1 = r1 + r12
            goto L_0x01c5
        L_0x01d0:
            int r1 = r5.zza()
            if (r1 <= 0) goto L_0x01d9
            r9.zzaa(r5)
        L_0x01d9:
            r9.zzG(r7)
            com.google.android.gms.internal.ads.zzz r1 = r9.zzan()
            r6.zzm(r1)
            r1 = 2
            r8 = -1
            if (r2 != r1) goto L_0x01ed
            if (r11 != r8) goto L_0x01ed
            int r11 = r17.size()
        L_0x01ed:
            r1 = r17
            r1.add(r14)
            r10 = r22
            r12 = r29
            r2 = 1
        L_0x01f7:
            int r9 = r15 + 1
            r17 = r1
            r1 = r24
            r6 = r27
            r24 = r28
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x00b1
        L_0x0208:
            r14 = r12
            r1 = r17
            r8 = -1
            r0.zzz = r11
            r0.zzA = r14
            r2 = 0
            com.google.android.gms.internal.ads.zzaji[] r4 = new com.google.android.gms.internal.ads.zzaji[r2]
            java.lang.Object[] r1 = r1.toArray(r4)
            com.google.android.gms.internal.ads.zzaji[] r1 = (com.google.android.gms.internal.ads.zzaji[]) r1
            r0.zzx = r1
            int r2 = r1.length
            long[][] r4 = new long[r2][]
            int[] r5 = new int[r2]
            long[] r6 = new long[r2]
            boolean[] r2 = new boolean[r2]
            r7 = 0
        L_0x0225:
            int r9 = r1.length
            if (r7 >= r9) goto L_0x0240
            r9 = r1[r7]
            com.google.android.gms.internal.ads.zzajs r9 = r9.zzb
            int r9 = r9.zzb
            long[] r9 = new long[r9]
            r4[r7] = r9
            r9 = r1[r7]
            com.google.android.gms.internal.ads.zzajs r9 = r9.zzb
            long[] r9 = r9.zzf
            r10 = 0
            r11 = r9[r10]
            r6[r7] = r11
            r9 = 1
            int r7 = r7 + r9
            goto L_0x0225
        L_0x0240:
            r10 = 0
            r11 = 0
            r7 = r10
        L_0x0244:
            int r9 = r1.length
            if (r7 >= r9) goto L_0x028c
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = r10
            r14 = r13
            r13 = r8
        L_0x024f:
            int r8 = r1.length
            if (r9 >= r8) goto L_0x0262
            boolean r8 = r2[r9]
            if (r8 != 0) goto L_0x025f
            r16 = r6[r9]
            int r8 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r8 > 0) goto L_0x025f
            r13 = r9
            r14 = r16
        L_0x025f:
            r8 = 1
            int r9 = r9 + r8
            goto L_0x024f
        L_0x0262:
            r8 = 1
            r9 = r5[r13]
            r14 = r4[r13]
            r14[r9] = r11
            r15 = r1[r13]
            com.google.android.gms.internal.ads.zzajs r15 = r15.zzb
            int[] r10 = r15.zzd
            r10 = r10[r9]
            r16 = r1
            long r0 = (long) r10
            long r11 = r11 + r0
            int r9 = r9 + r8
            r5[r13] = r9
            int r0 = r14.length
            if (r9 >= r0) goto L_0x0288
            long[] r0 = r15.zzf
            r0 = r0[r9]
            r6[r13] = r0
        L_0x0281:
            r8 = -1
            r10 = 0
            r0 = r31
            r1 = r16
            goto L_0x0244
        L_0x0288:
            r2[r13] = r8
            int r7 = r7 + r8
            goto L_0x0281
        L_0x028c:
            r8 = 1
            r0.zzy = r4
            com.google.android.gms.internal.ads.zzady r1 = r0.zzw
            r1.zzG()
            com.google.android.gms.internal.ads.zzady r1 = r0.zzw
            r1.zzP(r0)
            r3.clear()
            r1 = 2
            r0.zzk = r1
        L_0x029f:
            r2 = r8
            r1 = 0
            goto L_0x0004
        L_0x02a3:
            r8 = r2
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L_0x029f
            java.lang.Object r1 = r3.peek()
            com.google.android.gms.internal.ads.zzfc r1 = (com.google.android.gms.internal.ads.zzfc) r1
            r1.zzc(r6)
            goto L_0x029f
        L_0x02b4:
            int r1 = r0.zzk
            r2 = 2
            if (r1 == r2) goto L_0x02bc
            r31.zzm()
        L_0x02bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajj.zzn(long):void");
    }

    public final long zza() {
        return this.zzA;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01ff, code lost:
        if ((r9 + 1) != r14.zzb) goto L_0x0215;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0201, code lost:
        r6.zza(r5, (com.google.android.gms.internal.ads.zzafa) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0206, code lost:
        r5.zzt(r1, r4, r10, 0, (com.google.android.gms.internal.ads.zzafa) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0215, code lost:
        r3.zze++;
        r0.zzp = -1;
        r0.zzq = 0;
        r0.zzr = 0;
        r0.zzs = 0;
        r0.zzt = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0229, code lost:
        r2.zza = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x022d, code lost:
        r5 = r0.zzm - ((long) r0.zzn);
        r9 = r34.zzf() + r5;
        r3 = r0.zzo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x023b, code lost:
        if (r3 == null) goto L_0x028f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x023d, code lost:
        r1.zzi(r3.zzN(), r0.zzn, (int) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0249, code lost:
        if (r0.zzl != 1718909296) goto L_0x0276;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x024b, code lost:
        r0.zzu = true;
        r3.zzL(8);
        r5 = zzj(r3.zzg());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002b, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0259, code lost:
        if (r5 == 0) goto L_0x025c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x025c, code lost:
        r3.zzM(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0264, code lost:
        if (r3.zza() <= 0) goto L_0x0271;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0266, code lost:
        r5 = zzj(r3.zzg());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x026e, code lost:
        if (r5 == 0) goto L_0x0260;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0271, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0272, code lost:
        r0.zzB = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0274, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0276, code lost:
        r5 = r0.zzg;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        r7 = r34.zzf();
        r14 = r0.zzp;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x027c, code lost:
        if (r5.isEmpty() != false) goto L_0x0274;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x027e, code lost:
        ((com.google.android.gms.internal.ads.zzfc) r5.peek()).zzd(new com.google.android.gms.internal.ads.zzfd(r0.zzl, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0291, code lost:
        if (r0.zzu != false) goto L_0x029d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0298, code lost:
        if (r0.zzl != 1835295092) goto L_0x029d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x029a, code lost:
        r0.zzB = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02a2, code lost:
        if (r5 >= 262144) goto L_0x02a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x02a4, code lost:
        r1.zzk((int) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        if (r14 != -1) goto L_0x00b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02a9, code lost:
        r2.zza = r34.zzf() + r5;
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02b1, code lost:
        zzn(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x02b4, code lost:
        if (r3 == false) goto L_0x0006;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02b9, code lost:
        if (r0.zzk == 2) goto L_0x0006;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x02bb, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        r21 = r6;
        r28 = r21;
        r26 = -1;
        r27 = -1;
        r19 = Long.MAX_VALUE;
        r22 = Long.MAX_VALUE;
        r24 = Long.MAX_VALUE;
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0048, code lost:
        r3 = r0.zzx;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        if (r14 >= r3.length) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
        r3 = r3[r14];
        r9 = r3.zze;
        r3 = r3.zzb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        if (r9 != r3.zzb) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        r29 = r3.zzc[r9];
        r3 = r0.zzy;
        r5 = com.google.android.gms.internal.ads.zzex.zza;
        r31 = r3[r14][r9];
        r29 = r29 - r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0068, code lost:
        if (r29 < 0) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006c, code lost:
        if (r29 < 262144) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006e, code lost:
        r3 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0070, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0071, code lost:
        if (r3 != false) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0073, code lost:
        if (r28 != false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0075, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0077, code lost:
        r5 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0079, code lost:
        if (r3 != r5) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007d, code lost:
        if (r29 >= r24) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007f, code lost:
        r28 = r3;
        r27 = r14;
        r24 = r29;
        r22 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0088, code lost:
        r28 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008c, code lost:
        if (r31 >= r19) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008e, code lost:
        r21 = r3;
        r26 = r14;
        r19 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0094, code lost:
        r14 = r14 + (r6 ? 1 : 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0098, code lost:
        if (r19 == Long.MAX_VALUE) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009a, code lost:
        if (r21 == false) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a3, code lost:
        if (r22 < (r19 + 10485760)) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a5, code lost:
        r14 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a8, code lost:
        r14 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00aa, code lost:
        r0.zzp = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ac, code lost:
        if (r14 != -1) goto L_0x00b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b1, code lost:
        r3 = r0.zzx[r14];
        r5 = r3.zzc;
        r9 = r3.zze;
        r14 = r3.zzb;
        r12 = r14.zzc[r9] + r0.zzv;
        r4 = r14.zzd;
        r17 = r4[r9];
        r6 = r3.zzd;
        r22 = r12;
        r7 = (r12 - r7) + ((long) r0.zzq);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d3, code lost:
        if (r7 < 0) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00da, code lost:
        if (r7 < 262144) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e0, code lost:
        r2 = r3.zza;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e5, code lost:
        if (r2.zzh != 1) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e7, code lost:
        r7 = r7 + 8;
        r17 = r17 - 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ec, code lost:
        r10 = r17;
        r1.zzk((int) r7);
        r7 = r2.zzg;
        r8 = r7.zzo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fc, code lost:
        if (java.util.Objects.equals(r8, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H264) != false) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00fe, code lost:
        java.util.Objects.equals(r8, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0103, code lost:
        r0.zzt = true;
        r2 = r2.zzk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0108, code lost:
        if (r2 == 0) goto L_0x019b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r7 == r6) goto L_0x022d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x010a, code lost:
        r8 = r0.zzd;
        r12 = r8.zzN();
        r12[0] = 0;
        r12[1] = 0;
        r12[2] = 0;
        r13 = 4 - r2;
        r10 = r10 + r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x011e, code lost:
        if (r0.zzr >= r10) goto L_0x01d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0120, code lost:
        r11 = r0.zzs;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0122, code lost:
        if (r11 != 0) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0126, code lost:
        if (r0.zzt != false) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0128, code lost:
        r16 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0134, code lost:
        if ((com.google.android.gms.internal.ads.zzfv.zzb(r7) + r2) > (r4[r9] - r0.zzq)) goto L_0x013d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0136, code lost:
        r4 = com.google.android.gms.internal.ads.zzfv.zzb(r7);
        r11 = r2 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        if (r7 == 2) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x013d, code lost:
        r11 = r2;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0140, code lost:
        r16 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0143, code lost:
        r1.zzi(r12, r13, r11);
        r0.zzq += r11;
        r8.zzL(0);
        r15 = r8.zzg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0153, code lost:
        if (r15 < 0) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0155, code lost:
        r0.zzs = r15 - r4;
        r15 = r0.zzc;
        r15.zzL(0);
        r5.zzr(r15, 4);
        r0.zzr += 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0166, code lost:
        if (r4 <= 0) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0168, code lost:
        r5.zzr(r8, r4);
        r0.zzr += r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0174, code lost:
        if (com.google.android.gms.internal.ads.zzfv.zzj(r12, 4, r4, r7) == false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0176, code lost:
        r0.zzt = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0179, code lost:
        r4 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        r0.zzh.zza(r1, r2, r0.zzi);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0183, code lost:
        throw com.google.android.gms.internal.ads.zzaz.zza("Invalid NAL length", (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0184, code lost:
        r16 = r4;
        r11 = r5.zzf(r1, r11, false);
        r0.zzq += r11;
        r0.zzr += r11;
        r0.zzs -= r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01a1, code lost:
        if ("audio/ac4".equals(r8) == false) goto L_0x01b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01a5, code lost:
        if (r0.zzr != 0) goto L_0x01b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a7, code lost:
        r2 = r0.zze;
        com.google.android.gms.internal.ads.zzacy.zzc(r10, r2);
        r4 = 7;
        r5.zzr(r2, 7);
        r0.zzr += 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01b6, code lost:
        r4 = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01b7, code lost:
        r10 = r10 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0026, code lost:
        if (r2.zza != 0) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01b9, code lost:
        if (r6 == null) goto L_0x01be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01bb, code lost:
        r6.zzd(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01be, code lost:
        r2 = r0.zzr;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01c0, code lost:
        if (r2 >= r10) goto L_0x01d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01c2, code lost:
        r2 = r5.zzf(r1, r10 - r2, false);
        r0.zzq += r2;
        r0.zzr += r2;
        r0.zzs -= r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01d9, code lost:
        r1 = r14.zzf[r9];
        r4 = r14.zzg[r9];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01e3, code lost:
        if (r0.zzt != false) goto L_0x01e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01e5, code lost:
        r4 = r4 | 67108864;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01e8, code lost:
        if (r6 == null) goto L_0x0206;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01ea, code lost:
        r6.zzc(r5, r1, r4, r10, 0, (com.google.android.gms.internal.ads.zzafa) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        zzm();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r34, com.google.android.gms.internal.ads.zzaer r35) throws java.io.IOException {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
        L_0x0006:
            r6 = 1
        L_0x0007:
            int r7 = r0.zzk
            r8 = 1718909296(0x66747970, float:2.8862439E23)
            r10 = 0
            r12 = 2
            r13 = -1
            r14 = 8
            if (r7 == 0) goto L_0x02bd
            r15 = 262144(0x40000, double:1.295163E-318)
            if (r7 == r6) goto L_0x022d
            if (r7 == r12) goto L_0x002c
            com.google.android.gms.internal.ads.zzajn r3 = r0.zzh
            java.util.List r4 = r0.zzi
            r3.zza(r1, r2, r4)
            long r1 = r2.zza
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 != 0) goto L_0x002b
            r33.zzm()
        L_0x002b:
            return r6
        L_0x002c:
            long r7 = r34.zzf()
            int r14 = r0.zzp
            if (r14 != r13) goto L_0x00b1
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r21 = r6
            r28 = r21
            r26 = r13
            r27 = r26
            r19 = r17
            r22 = r19
            r24 = r22
            r14 = 0
        L_0x0048:
            com.google.android.gms.internal.ads.zzaji[] r3 = r0.zzx
            int r9 = r3.length
            if (r14 >= r9) goto L_0x0096
            r3 = r3[r14]
            int r9 = r3.zze
            com.google.android.gms.internal.ads.zzajs r3 = r3.zzb
            int r5 = r3.zzb
            if (r9 != r5) goto L_0x0058
            goto L_0x0094
        L_0x0058:
            long[] r3 = r3.zzc
            r29 = r3[r9]
            long[][] r3 = r0.zzy
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza
            r3 = r3[r14]
            r31 = r3[r9]
            long r29 = r29 - r7
            int r3 = (r29 > r10 ? 1 : (r29 == r10 ? 0 : -1))
            if (r3 < 0) goto L_0x006e
            int r3 = (r29 > r15 ? 1 : (r29 == r15 ? 0 : -1))
            if (r3 < 0) goto L_0x0070
        L_0x006e:
            r3 = r6
            goto L_0x0071
        L_0x0070:
            r3 = 0
        L_0x0071:
            if (r3 != 0) goto L_0x0077
            if (r28 != 0) goto L_0x007f
            r5 = 0
            goto L_0x0079
        L_0x0077:
            r5 = r28
        L_0x0079:
            if (r3 != r5) goto L_0x0088
            int r9 = (r29 > r24 ? 1 : (r29 == r24 ? 0 : -1))
            if (r9 >= 0) goto L_0x0088
        L_0x007f:
            r28 = r3
            r27 = r14
            r24 = r29
            r22 = r31
            goto L_0x008a
        L_0x0088:
            r28 = r5
        L_0x008a:
            int r5 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r5 >= 0) goto L_0x0094
            r21 = r3
            r26 = r14
            r19 = r31
        L_0x0094:
            int r14 = r14 + r6
            goto L_0x0048
        L_0x0096:
            int r3 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r3 == 0) goto L_0x00a8
            if (r21 == 0) goto L_0x00a8
            r17 = 10485760(0xa00000, double:5.180654E-317)
            long r19 = r19 + r17
            int r3 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            if (r3 < 0) goto L_0x00a8
            r14 = r26
            goto L_0x00aa
        L_0x00a8:
            r14 = r27
        L_0x00aa:
            r0.zzp = r14
            if (r14 != r13) goto L_0x00b1
            r4 = r13
            goto L_0x022c
        L_0x00b1:
            com.google.android.gms.internal.ads.zzaji[] r3 = r0.zzx
            r3 = r3[r14]
            com.google.android.gms.internal.ads.zzafb r5 = r3.zzc
            int r9 = r3.zze
            com.google.android.gms.internal.ads.zzajs r14 = r3.zzb
            long[] r13 = r14.zzc
            r17 = r13[r9]
            long r12 = r0.zzv
            long r12 = r17 + r12
            int[] r4 = r14.zzd
            r17 = r4[r9]
            com.google.android.gms.internal.ads.zzafc r6 = r3.zzd
            long r7 = r12 - r7
            int r15 = r0.zzq
            r22 = r12
            long r12 = (long) r15
            long r7 = r7 + r12
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 < 0) goto L_0x00dc
            r10 = 262144(0x40000, double:1.295163E-318)
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 < 0) goto L_0x00e0
        L_0x00dc:
            r3 = r22
            goto L_0x0229
        L_0x00e0:
            com.google.android.gms.internal.ads.zzajp r2 = r3.zza
            int r10 = r2.zzh
            r11 = 1
            if (r10 != r11) goto L_0x00ec
            r10 = 8
            long r7 = r7 + r10
            int r17 = r17 + -8
        L_0x00ec:
            r10 = r17
            int r7 = (int) r7
            r1.zzk(r7)
            com.google.android.gms.internal.ads.zzz r7 = r2.zzg
            java.lang.String r8 = r7.zzo
            java.lang.String r11 = "video/avc"
            boolean r11 = java.util.Objects.equals(r8, r11)
            if (r11 != 0) goto L_0x0103
            java.lang.String r11 = "video/hevc"
            java.util.Objects.equals(r8, r11)
        L_0x0103:
            r11 = 1
            r0.zzt = r11
            int r2 = r2.zzk
            if (r2 == 0) goto L_0x019b
            com.google.android.gms.internal.ads.zzen r8 = r0.zzd
            byte[] r12 = r8.zzN()
            r13 = 0
            r12[r13] = r13
            r12[r11] = r13
            r11 = 2
            r12[r11] = r13
            r11 = 4
            int r13 = 4 - r2
            int r10 = r10 + r13
        L_0x011c:
            int r11 = r0.zzr
            if (r11 >= r10) goto L_0x01d9
            int r11 = r0.zzs
            if (r11 != 0) goto L_0x0184
            boolean r11 = r0.zzt
            if (r11 != 0) goto L_0x0140
            int r11 = com.google.android.gms.internal.ads.zzfv.zzb(r7)
            int r11 = r11 + r2
            r15 = r4[r9]
            r16 = r4
            int r4 = r0.zzq
            int r15 = r15 - r4
            if (r11 > r15) goto L_0x013d
            int r4 = com.google.android.gms.internal.ads.zzfv.zzb(r7)
            int r11 = r2 + r4
            goto L_0x0143
        L_0x013d:
            r11 = r2
            r4 = 0
            goto L_0x0143
        L_0x0140:
            r16 = r4
            goto L_0x013d
        L_0x0143:
            r1.zzi(r12, r13, r11)
            int r15 = r0.zzq
            int r15 = r15 + r11
            r0.zzq = r15
            r11 = 0
            r8.zzL(r11)
            int r15 = r8.zzg()
            if (r15 < 0) goto L_0x017c
            int r15 = r15 - r4
            r0.zzs = r15
            com.google.android.gms.internal.ads.zzen r15 = r0.zzc
            r15.zzL(r11)
            r11 = 4
            r5.zzr(r15, r11)
            int r15 = r0.zzr
            int r15 = r15 + r11
            r0.zzr = r15
            if (r4 <= 0) goto L_0x0179
            r5.zzr(r8, r4)
            int r15 = r0.zzr
            int r15 = r15 + r4
            r0.zzr = r15
            boolean r4 = com.google.android.gms.internal.ads.zzfv.zzj(r12, r11, r4, r7)
            if (r4 == 0) goto L_0x0179
            r4 = 1
            r0.zzt = r4
        L_0x0179:
            r4 = r16
            goto L_0x011c
        L_0x017c:
            java.lang.String r1 = "Invalid NAL length"
            r2 = 0
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r2)
            throw r1
        L_0x0184:
            r16 = r4
            r4 = 0
            int r11 = r5.zzf(r1, r11, r4)
            int r4 = r0.zzq
            int r4 = r4 + r11
            r0.zzq = r4
            int r4 = r0.zzr
            int r4 = r4 + r11
            r0.zzr = r4
            int r4 = r0.zzs
            int r4 = r4 - r11
            r0.zzs = r4
            goto L_0x0179
        L_0x019b:
            java.lang.String r2 = "audio/ac4"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x01b9
            int r2 = r0.zzr
            if (r2 != 0) goto L_0x01b6
            com.google.android.gms.internal.ads.zzen r2 = r0.zze
            com.google.android.gms.internal.ads.zzacy.zzc(r10, r2)
            r4 = 7
            r5.zzr(r2, r4)
            int r2 = r0.zzr
            int r2 = r2 + r4
            r0.zzr = r2
            goto L_0x01b7
        L_0x01b6:
            r4 = 7
        L_0x01b7:
            int r10 = r10 + r4
            goto L_0x01be
        L_0x01b9:
            if (r6 == 0) goto L_0x01be
            r6.zzd(r1)
        L_0x01be:
            int r2 = r0.zzr
            if (r2 >= r10) goto L_0x01d9
            int r2 = r10 - r2
            r4 = 0
            int r2 = r5.zzf(r1, r2, r4)
            int r4 = r0.zzq
            int r4 = r4 + r2
            r0.zzq = r4
            int r4 = r0.zzr
            int r4 = r4 + r2
            r0.zzr = r4
            int r4 = r0.zzs
            int r4 = r4 - r2
            r0.zzs = r4
            goto L_0x01be
        L_0x01d9:
            long[] r1 = r14.zzf
            r1 = r1[r9]
            int[] r4 = r14.zzg
            r4 = r4[r9]
            boolean r7 = r0.zzt
            if (r7 != 0) goto L_0x01e8
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            r4 = r4 | r7
        L_0x01e8:
            if (r6 == 0) goto L_0x0206
            r23 = 0
            r24 = 0
            r17 = r6
            r18 = r5
            r19 = r1
            r21 = r4
            r22 = r10
            r17.zzc(r18, r19, r21, r22, r23, r24)
            r1 = 1
            int r9 = r9 + r1
            int r1 = r14.zzb
            if (r9 != r1) goto L_0x0215
            r1 = 0
            r6.zza(r5, r1)
            goto L_0x0215
        L_0x0206:
            r22 = 0
            r23 = 0
            r17 = r5
            r18 = r1
            r20 = r4
            r21 = r10
            r17.zzt(r18, r20, r21, r22, r23)
        L_0x0215:
            int r1 = r3.zze
            r2 = 1
            int r1 = r1 + r2
            r3.zze = r1
            r1 = -1
            r0.zzp = r1
            r1 = 0
            r0.zzq = r1
            r0.zzr = r1
            r0.zzs = r1
            r0.zzt = r1
            r4 = 0
            goto L_0x022c
        L_0x0229:
            r2.zza = r3
            r4 = 1
        L_0x022c:
            return r4
        L_0x022d:
            r4 = 7
            long r5 = r0.zzm
            int r3 = r0.zzn
            long r9 = (long) r3
            long r5 = r5 - r9
            long r9 = r34.zzf()
            long r9 = r9 + r5
            com.google.android.gms.internal.ads.zzen r3 = r0.zzo
            if (r3 == 0) goto L_0x028f
            byte[] r7 = r3.zzN()
            int r11 = r0.zzn
            int r5 = (int) r5
            r1.zzi(r7, r11, r5)
            int r5 = r0.zzl
            if (r5 != r8) goto L_0x0276
            r5 = 1
            r0.zzu = r5
            r3.zzL(r14)
            int r5 = r3.zzg()
            int r5 = zzj(r5)
            if (r5 == 0) goto L_0x025c
            goto L_0x0272
        L_0x025c:
            r5 = 4
            r3.zzM(r5)
        L_0x0260:
            int r5 = r3.zza()
            if (r5 <= 0) goto L_0x0271
            int r5 = r3.zzg()
            int r5 = zzj(r5)
            if (r5 == 0) goto L_0x0260
            goto L_0x0272
        L_0x0271:
            r5 = 0
        L_0x0272:
            r0.zzB = r5
        L_0x0274:
            r3 = 0
            goto L_0x02b1
        L_0x0276:
            java.util.ArrayDeque r5 = r0.zzg
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x0274
            java.lang.Object r5 = r5.peek()
            com.google.android.gms.internal.ads.zzfc r5 = (com.google.android.gms.internal.ads.zzfc) r5
            com.google.android.gms.internal.ads.zzfd r6 = new com.google.android.gms.internal.ads.zzfd
            int r7 = r0.zzl
            r6.<init>(r7, r3)
            r5.zzd(r6)
            goto L_0x0274
        L_0x028f:
            boolean r3 = r0.zzu
            if (r3 != 0) goto L_0x029d
            int r3 = r0.zzl
            r7 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r3 != r7) goto L_0x029d
            r3 = 1
            r0.zzB = r3
        L_0x029d:
            r7 = 262144(0x40000, double:1.295163E-318)
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x02a9
            int r3 = (int) r5
            r1.zzk(r3)
            goto L_0x0274
        L_0x02a9:
            long r7 = r34.zzf()
            long r7 = r7 + r5
            r2.zza = r7
            r3 = 1
        L_0x02b1:
            r0.zzn(r9)
            if (r3 == 0) goto L_0x0006
            int r3 = r0.zzk
            r5 = 2
            if (r3 == r5) goto L_0x0006
            r3 = 1
            return r3
        L_0x02bd:
            r3 = r6
            r5 = r12
            r4 = 7
            int r6 = r0.zzn
            if (r6 != 0) goto L_0x032b
            com.google.android.gms.internal.ads.zzen r6 = r0.zzf
            byte[] r7 = r6.zzN()
            r9 = 0
            boolean r7 = r1.zzn(r7, r9, r14, r3)
            if (r7 != 0) goto L_0x0317
            int r1 = r0.zzB
            if (r1 != r5) goto L_0x0315
            int r1 = r0.zzb
            r1 = r1 & r5
            if (r1 == 0) goto L_0x0315
            com.google.android.gms.internal.ads.zzady r1 = r0.zzw
            r3 = 4
            com.google.android.gms.internal.ads.zzafb r1 = r1.zzw(r9, r3)
            com.google.android.gms.internal.ads.zzahm r2 = r0.zzC
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 != 0) goto L_0x02ec
            r9 = 0
            goto L_0x02f7
        L_0x02ec:
            com.google.android.gms.internal.ads.zzav r5 = new com.google.android.gms.internal.ads.zzav
            r6 = 1
            com.google.android.gms.internal.ads.zzau[] r6 = new com.google.android.gms.internal.ads.zzau[r6]
            r6[r9] = r2
            r5.<init>(r3, r6)
            r9 = r5
        L_0x02f7:
            com.google.android.gms.internal.ads.zzx r2 = new com.google.android.gms.internal.ads.zzx
            r2.<init>()
            r2.zzaa(r9)
            com.google.android.gms.internal.ads.zzz r2 = r2.zzan()
            r1.zzm(r2)
            com.google.android.gms.internal.ads.zzady r1 = r0.zzw
            r1.zzG()
            com.google.android.gms.internal.ads.zzady r1 = r0.zzw
            com.google.android.gms.internal.ads.zzaet r2 = new com.google.android.gms.internal.ads.zzaet
            r2.<init>(r3, r10)
            r1.zzP(r2)
        L_0x0315:
            r1 = -1
            return r1
        L_0x0317:
            r3 = 4
            r0.zzn = r14
            r5 = 0
            r6.zzL(r5)
            long r12 = r6.zzu()
            r0.zzm = r12
            int r5 = r6.zzg()
            r0.zzl = r5
            goto L_0x032c
        L_0x032b:
            r3 = 4
        L_0x032c:
            long r5 = r0.zzm
            r12 = 1
            int r7 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r7 != 0) goto L_0x0349
            com.google.android.gms.internal.ads.zzen r5 = r0.zzf
            byte[] r6 = r5.zzN()
            r1.zzi(r6, r14, r14)
            int r6 = r0.zzn
            int r6 = r6 + r14
            r0.zzn = r6
            long r5 = r5.zzw()
            r0.zzm = r5
            goto L_0x0374
        L_0x0349:
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 != 0) goto L_0x0374
            long r5 = r34.zzd()
            r9 = -1
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x0365
            java.util.ArrayDeque r5 = r0.zzg
            java.lang.Object r5 = r5.peek()
            com.google.android.gms.internal.ads.zzfc r5 = (com.google.android.gms.internal.ads.zzfc) r5
            if (r5 == 0) goto L_0x0364
            long r5 = r5.zza
            goto L_0x0365
        L_0x0364:
            r5 = r9
        L_0x0365:
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x0374
            long r9 = r34.zzf()
            long r5 = r5 - r9
            int r7 = r0.zzn
            long r9 = (long) r7
            long r5 = r5 + r9
            r0.zzm = r5
        L_0x0374:
            long r5 = r0.zzm
            int r7 = r0.zzn
            long r9 = (long) r7
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 < 0) goto L_0x04b0
            int r5 = r0.zzl
            r6 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r9 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r5 == r6) goto L_0x03a7
            r6 = 1953653099(0x7472616b, float:7.681346E31)
            if (r5 == r6) goto L_0x03a7
            r6 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r5 == r6) goto L_0x03a7
            r6 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r5 == r6) goto L_0x03a7
            r6 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r5 == r6) goto L_0x03a7
            r6 = 1701082227(0x65647473, float:6.742798E22)
            if (r5 == r6) goto L_0x03a7
            if (r5 == r9) goto L_0x03a7
            r6 = 1635284069(0x61787465, float:2.8644873E20)
            if (r5 != r6) goto L_0x03aa
        L_0x03a7:
            r5 = 1
            goto L_0x0463
        L_0x03aa:
            r6 = 1835296868(0x6d646864, float:4.418049E27)
            if (r5 == r6) goto L_0x0430
            r6 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r5 == r6) goto L_0x0430
            r6 = 1751411826(0x68646c72, float:4.3148E24)
            if (r5 == r6) goto L_0x0430
            r6 = 1937011556(0x73747364, float:1.9367383E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1937011827(0x73747473, float:1.9367711E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1937011571(0x73747373, float:1.9367401E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1668576371(0x63747473, float:4.5093966E21)
            if (r5 == r6) goto L_0x0430
            r6 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r5 == r6) goto L_0x0430
            r6 = 1937011555(0x73747363, float:1.9367382E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1937011578(0x7374737a, float:1.936741E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r5 == r6) goto L_0x0430
            r6 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r5 == r6) goto L_0x0430
            r6 = 1953196132(0x746b6864, float:7.46037E31)
            if (r5 == r6) goto L_0x0430
            if (r5 == r8) goto L_0x0430
            r6 = 1969517665(0x75647461, float:2.8960062E32)
            if (r5 == r6) goto L_0x0430
            r6 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r5 == r6) goto L_0x0430
            r6 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r5 != r6) goto L_0x0402
            goto L_0x0430
        L_0x0402:
            long r5 = r34.zzf()
            int r7 = r0.zzn
            long r7 = (long) r7
            long r12 = r5 - r7
            int r5 = r0.zzl
            r6 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r5 != r6) goto L_0x0427
            long r16 = r12 + r7
            com.google.android.gms.internal.ads.zzahm r5 = new com.google.android.gms.internal.ads.zzahm
            long r9 = r0.zzm
            long r18 = r9 - r7
            r10 = 0
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = r5
            r9.<init>(r10, r12, r14, r16, r18)
            r0.zzC = r5
        L_0x0427:
            r5 = 0
            r0.zzo = r5
            r5 = 1
            r0.zzk = r5
        L_0x042d:
            r6 = r5
            goto L_0x0007
        L_0x0430:
            if (r7 != r14) goto L_0x0434
            r5 = 1
            goto L_0x0435
        L_0x0434:
            r5 = 0
        L_0x0435:
            com.google.android.gms.internal.ads.zzdd.zzf(r5)
            long r5 = r0.zzm
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 > 0) goto L_0x0443
            r5 = 1
            goto L_0x0444
        L_0x0443:
            r5 = 0
        L_0x0444:
            com.google.android.gms.internal.ads.zzdd.zzf(r5)
            com.google.android.gms.internal.ads.zzen r5 = new com.google.android.gms.internal.ads.zzen
            long r6 = r0.zzm
            int r6 = (int) r6
            r5.<init>((int) r6)
            com.google.android.gms.internal.ads.zzen r6 = r0.zzf
            byte[] r6 = r6.zzN()
            byte[] r7 = r5.zzN()
            r8 = 0
            java.lang.System.arraycopy(r6, r8, r7, r8, r14)
            r0.zzo = r5
            r5 = 1
            r0.zzk = r5
            goto L_0x042d
        L_0x0463:
            long r6 = r34.zzf()
            long r10 = r0.zzm
            long r6 = r6 + r10
            int r8 = r0.zzn
            long r12 = (long) r8
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 == 0) goto L_0x0490
            int r8 = r0.zzl
            if (r8 != r9) goto L_0x0490
            com.google.android.gms.internal.ads.zzen r8 = r0.zze
            r8.zzI(r14)
            byte[] r9 = r8.zzN()
            r10 = 0
            r1.zzh(r9, r10, r14)
            com.google.android.gms.internal.ads.zzaix.zzg(r8)
            int r8 = r8.zzc()
            r1.zzk(r8)
            r34.zzj()
            goto L_0x0491
        L_0x0490:
            r10 = 0
        L_0x0491:
            long r6 = r6 - r12
            java.util.ArrayDeque r8 = r0.zzg
            com.google.android.gms.internal.ads.zzfc r9 = new com.google.android.gms.internal.ads.zzfc
            int r11 = r0.zzl
            r9.<init>(r11, r6)
            r8.push(r9)
            long r8 = r0.zzm
            int r11 = r0.zzn
            long r11 = (long) r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 != 0) goto L_0x04ab
            r0.zzn(r6)
            goto L_0x042d
        L_0x04ab:
            r33.zzm()
            goto L_0x042d
        L_0x04b0:
            java.lang.String r1 = "Atom size less than header length (unsupported)."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zzc(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajj.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
    }

    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return this.zzj;
    }

    public final void zze(zzady zzady) {
        if ((this.zzb & 16) == 0) {
            zzady = new zzaku(zzady, this.zza);
        }
        this.zzw = zzady;
    }

    public final void zzf(long j, long j2) {
        this.zzg.clear();
        this.zzn = 0;
        this.zzp = -1;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = false;
        if (j != 0) {
            for (zzaji zzaji : this.zzx) {
                zzajs zzajs = zzaji.zzb;
                int zza2 = zzajs.zza(j2);
                if (zza2 == -1) {
                    zza2 = zzajs.zzb(j2);
                }
                zzaji.zze = zza2;
                zzafc zzafc = zzaji.zzd;
                if (zzafc != null) {
                    zzafc.zzb();
                }
            }
        } else if (this.zzk != 3) {
            zzm();
        } else {
            this.zzh.zzb();
            this.zzi.clear();
        }
    }

    public final zzaes zzg(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int zzb2;
        long j6 = j;
        zzaji[] zzajiArr = this.zzx;
        if (zzajiArr.length == 0) {
            zzaev zzaev = zzaev.zza;
            return new zzaes(zzaev, zzaev);
        }
        int i = this.zzz;
        if (i != -1) {
            zzajs zzajs = zzajiArr[i].zzb;
            int zzk2 = zzk(zzajs, j6);
            if (zzk2 == -1) {
                zzaev zzaev2 = zzaev.zza;
                return new zzaes(zzaev2, zzaev2);
            }
            long[] jArr = zzajs.zzf;
            long j7 = jArr[zzk2];
            long[] jArr2 = zzajs.zzc;
            j2 = jArr2[zzk2];
            if (j7 >= j6 || zzk2 >= zzajs.zzb - 1 || (zzb2 = zzajs.zzb(j6)) == -1 || zzb2 == zzk2) {
                j5 = -9223372036854775807L;
                j3 = -1;
            } else {
                j5 = jArr[zzb2];
                j3 = jArr2[zzb2];
            }
            j4 = j5;
            j6 = j7;
        } else {
            j2 = Long.MAX_VALUE;
            j4 = -9223372036854775807L;
            j3 = -1;
        }
        int i2 = 0;
        while (true) {
            zzaji[] zzajiArr2 = this.zzx;
            if (i2 >= zzajiArr2.length) {
                break;
            }
            if (i2 != this.zzz) {
                zzajs zzajs2 = zzajiArr2[i2].zzb;
                long zzl2 = zzl(zzajs2, j6, j2);
                if (j4 != C.TIME_UNSET) {
                    j3 = zzl(zzajs2, j4, j3);
                }
                j2 = zzl2;
            }
            i2++;
        }
        zzaev zzaev3 = new zzaev(j6, j2);
        return j4 == C.TIME_UNSET ? new zzaes(zzaev3, zzaev3) : new zzaes(zzaev3, new zzaev(j4, j3));
    }

    public final boolean zzh() {
        return true;
    }

    public final boolean zzi(zzadw zzadw) throws IOException {
        zzaey zzb2 = zzajo.zzb(zzadw, (this.zzb & 2) != 0);
        this.zzj = zzb2 != null ? zzfyq.zzo(zzb2) : zzfyq.zzn();
        return zzb2 == null;
    }

    public zzajj(zzakr zzakr, int i) {
        this.zza = zzakr;
        this.zzb = i;
        this.zzj = zzfyq.zzn();
        this.zzk = (i & 4) != 0 ? 3 : 0;
        this.zzh = new zzajn();
        this.zzi = new ArrayList();
        this.zzf = new zzen(16);
        this.zzg = new ArrayDeque();
        this.zzc = new zzen(zzfv.zza);
        this.zzd = new zzen(6);
        this.zze = new zzen();
        this.zzp = -1;
        this.zzw = zzady.zza;
        this.zzx = new zzaji[0];
    }
}
