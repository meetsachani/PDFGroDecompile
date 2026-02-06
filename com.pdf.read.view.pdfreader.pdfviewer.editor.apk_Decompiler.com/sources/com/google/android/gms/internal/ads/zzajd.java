package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class zzajd implements zzadv {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzz zzb;
    private long zzA;
    private long zzB;
    @Nullable
    private zzajc zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzady zzI;
    private zzafb[] zzJ;
    private zzafb[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzakr zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzen zzg;
    private final zzen zzh;
    private final zzen zzi;
    private final byte[] zzj;
    private final zzen zzk;
    private final zzags zzl;
    private final zzen zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfz zzp;
    private final zzadj zzq;
    private zzfyq zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;
    @Nullable
    private zzen zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        zzx zzx2 = new zzx();
        zzx2.zzah(MimeTypes.APPLICATION_EMSG);
        zzb = zzx2.zzan();
    }

    @Deprecated
    public zzajd() {
        this(zzakr.zza, 32, (zzeu) null, (zzajp) null, zzfyq.zzn(), (zzafb) null);
    }

    private static int zzg(int i) throws zzaz {
        if (i >= 0) {
            return i;
        }
        throw zzaz.zza("Unexpected negative value: " + i, (Throwable) null);
    }

    private static Pair zzh(zzen zzen, long j) throws zzaz {
        long zzw2;
        long zzw3;
        zzen zzen2 = zzen;
        zzen2.zzL(8);
        int zza2 = zzaix.zza(zzen.zzg());
        zzen2.zzM(4);
        long zzu2 = zzen.zzu();
        if (zza2 == 0) {
            zzw2 = zzen.zzu();
            zzw3 = zzen.zzu();
        } else {
            zzw2 = zzen.zzw();
            zzw3 = zzen.zzw();
        }
        long j2 = zzw2;
        long j3 = zzw3 + j;
        long zzu3 = zzex.zzu(j2, 1000000, zzu2, RoundingMode.DOWN);
        zzen2.zzM(2);
        int zzq2 = zzen.zzq();
        int[] iArr = new int[zzq2];
        long[] jArr = new long[zzq2];
        long[] jArr2 = new long[zzq2];
        long[] jArr3 = new long[zzq2];
        long j4 = zzu3;
        long j5 = j2;
        int i = 0;
        long j6 = j5;
        while (i < zzq2) {
            int zzg2 = zzen.zzg();
            if ((Integer.MIN_VALUE & zzg2) == 0) {
                long zzu4 = zzen.zzu();
                iArr[i] = zzg2 & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                long j7 = j6 + zzu4;
                long[] jArr4 = jArr3;
                long[] jArr5 = jArr;
                int i2 = zzq2;
                int[] iArr2 = iArr;
                long zzu5 = zzex.zzu(j7, 1000000, zzu2, RoundingMode.DOWN);
                long[] jArr6 = jArr2;
                jArr6[i] = zzu5 - jArr4[i];
                zzen2.zzM(4);
                j3 += (long) iArr2[i];
                i++;
                iArr = iArr2;
                jArr2 = jArr6;
                jArr = jArr5;
                zzq2 = i2;
                jArr3 = jArr4;
                long j8 = zzu5;
                j6 = j7;
                j4 = j8;
            } else {
                throw zzaz.zza("Unhandled indirect reference", (Throwable) null);
            }
        }
        return Pair.create(Long.valueOf(zzu3), new zzadi(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00fe  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzs zzj(java.util.List r18) {
        /*
            int r0 = r18.size()
            r1 = 0
            r3 = r1
            r4 = 0
        L_0x0007:
            if (r3 >= r0) goto L_0x0113
            r5 = r18
            java.lang.Object r6 = r5.get(r3)
            com.google.android.gms.internal.ads.zzfd r6 = (com.google.android.gms.internal.ads.zzfd) r6
            int r7 = r6.zzd
            r8 = 1886614376(0x70737368, float:3.013775E29)
            if (r7 != r8) goto L_0x010c
            if (r4 != 0) goto L_0x001f
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x001f:
            com.google.android.gms.internal.ads.zzen r6 = r6.zza
            byte[] r6 = r6.zzN()
            com.google.android.gms.internal.ads.zzen r7 = new com.google.android.gms.internal.ads.zzen
            r7.<init>((byte[]) r6)
            int r9 = r7.zzd()
            r10 = 32
            if (r9 >= r10) goto L_0x0039
        L_0x0032:
            r16 = r3
            r17 = r4
        L_0x0036:
            r2 = 0
            goto L_0x00ec
        L_0x0039:
            r7.zzL(r1)
            int r9 = r7.zza()
            int r10 = r7.zzg()
            java.lang.String r11 = "PsshAtomUtil"
            if (r10 == r9) goto L_0x0062
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Advertised atom size ("
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r8 = ") does not match buffer size: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r11, r7)
            goto L_0x0032
        L_0x0062:
            int r9 = r7.zzg()
            if (r9 == r8) goto L_0x006e
            java.lang.String r7 = "Atom type is not pssh: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r9, r7, r11)
            goto L_0x0032
        L_0x006e:
            int r8 = r7.zzg()
            int r8 = com.google.android.gms.internal.ads.zzaix.zza(r8)
            r9 = 1
            if (r8 <= r9) goto L_0x007f
            java.lang.String r7 = "Unsupported pssh version: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r8, r7, r11)
            goto L_0x0032
        L_0x007f:
            java.util.UUID r10 = new java.util.UUID
            long r12 = r7.zzt()
            long r14 = r7.zzt()
            r10.<init>(r12, r14)
            if (r8 != r9) goto L_0x00b8
            int r9 = r7.zzp()
            java.util.UUID[] r12 = new java.util.UUID[r9]
            r13 = r1
        L_0x0095:
            if (r13 >= r9) goto L_0x00b3
            java.util.UUID r14 = new java.util.UUID
            r16 = r3
            long r2 = r7.zzt()
            r17 = r4
            long r4 = r7.zzt()
            r14.<init>(r2, r4)
            r12[r13] = r14
            int r13 = r13 + 1
            r5 = r18
            r3 = r16
            r4 = r17
            goto L_0x0095
        L_0x00b3:
            r16 = r3
            r17 = r4
            goto L_0x00bd
        L_0x00b8:
            r16 = r3
            r17 = r4
            r12 = 0
        L_0x00bd:
            int r2 = r7.zzp()
            int r3 = r7.zza()
            if (r2 == r3) goto L_0x00e2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Atom data size ("
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = ") does not match the bytes left: "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r11, r2)
            goto L_0x0036
        L_0x00e2:
            byte[] r3 = new byte[r2]
            r7.zzH(r3, r1, r2)
            com.google.android.gms.internal.ads.zzajl r2 = new com.google.android.gms.internal.ads.zzajl
            r2.<init>(r10, r8, r3, r12)
        L_0x00ec:
            if (r2 != 0) goto L_0x00f0
            r2 = 0
            goto L_0x00f2
        L_0x00f0:
            java.util.UUID r2 = r2.zza
        L_0x00f2:
            if (r2 != 0) goto L_0x00fe
            java.lang.String r2 = "FragmentedMp4Extractor"
            java.lang.String r3 = "Skipped pssh atom (failed to extract uuid)"
            com.google.android.gms.internal.ads.zzea.zzf(r2, r3)
            r4 = r17
            goto L_0x010e
        L_0x00fe:
            com.google.android.gms.internal.ads.zzr r3 = new com.google.android.gms.internal.ads.zzr
            java.lang.String r4 = "video/mp4"
            r5 = 0
            r3.<init>(r2, r5, r4, r6)
            r4 = r17
            r4.add(r3)
            goto L_0x010f
        L_0x010c:
            r16 = r3
        L_0x010e:
            r5 = 0
        L_0x010f:
            int r3 = r16 + 1
            goto L_0x0007
        L_0x0113:
            r5 = 0
            if (r4 != 0) goto L_0x0117
            return r5
        L_0x0117:
            com.google.android.gms.internal.ads.zzs r0 = new com.google.android.gms.internal.ads.zzs
            r0.<init>((java.util.List) r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzj(java.util.List):com.google.android.gms.internal.ads.zzs");
    }

    private final void zzk() {
        this.zzs = 0;
        this.zzv = 0;
    }

    private static void zzl(zzen zzen, int i, zzajr zzajr) throws zzaz {
        zzen.zzL(i + 8);
        int zzg2 = zzen.zzg();
        int i2 = zzaix.zza;
        boolean z = true;
        if ((zzg2 & 1) == 0) {
            if ((zzg2 & 2) == 0) {
                z = false;
            }
            int zzp2 = zzen.zzp();
            if (zzp2 == 0) {
                Arrays.fill(zzajr.zzl, 0, zzajr.zze, false);
                return;
            }
            int i3 = zzajr.zze;
            if (zzp2 == i3) {
                Arrays.fill(zzajr.zzl, 0, zzp2, z);
                zzajr.zza(zzen.zza());
                zzen zzen2 = zzajr.zzn;
                zzen.zzH(zzen2.zzN(), 0, zzen2.zzd());
                zzen2.zzL(0);
                zzajr.zzo = false;
                return;
            }
            throw zzaz.zza("Senc sample count " + zzp2 + " is different from fragment sample count" + i3, (Throwable) null);
        }
        throw zzaz.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:125:0x035d, code lost:
        if ((r13 + com.google.android.gms.internal.ads.zzex.zzu(r2[0], 1000000, r6.zzc, r46)) < r6.zze) goto L_0x0321;
     */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x037a  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x038d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzm(long r55) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r54 = this;
            r0 = r54
            r2 = 8
        L_0x0004:
            java.util.ArrayDeque r6 = r0.zzn
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L_0x073c
            java.lang.Object r7 = r6.peek()
            com.google.android.gms.internal.ads.zzfc r7 = (com.google.android.gms.internal.ads.zzfc) r7
            long r7 = r7.zza
            int r7 = (r7 > r55 ? 1 : (r7 == r55 ? 0 : -1))
            if (r7 != 0) goto L_0x073c
            java.lang.Object r7 = r6.pop()
            r8 = r7
            com.google.android.gms.internal.ads.zzfc r8 = (com.google.android.gms.internal.ads.zzfc) r8
            int r7 = r8.zzd
            r9 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r12 = 12
            if (r7 != r9) goto L_0x0144
            java.util.List r6 = r8.zzb
            com.google.android.gms.internal.ads.zzs r6 = zzj(r6)
            r7 = 1836475768(0x6d766578, float:4.7659988E27)
            com.google.android.gms.internal.ads.zzfc r7 = r8.zza(r7)
            r7.getClass()
            android.util.SparseArray r14 = new android.util.SparseArray
            r14.<init>()
            java.util.List r7 = r7.zzb
            int r9 = r7.size()
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r13 = 0
        L_0x0049:
            if (r13 >= r9) goto L_0x00b6
            java.lang.Object r16 = r7.get(r13)
            r15 = r16
            com.google.android.gms.internal.ads.zzfd r15 = (com.google.android.gms.internal.ads.zzfd) r15
            int r1 = r15.zzd
            r4 = 1953654136(0x74726578, float:7.6818474E31)
            if (r1 != r4) goto L_0x0092
            com.google.android.gms.internal.ads.zzen r1 = r15.zza
            r1.zzL(r12)
            int r4 = r1.zzg()
            int r15 = r1.zzg()
            int r15 = r15 + -1
            int r12 = r1.zzg()
            int r3 = r1.zzg()
            int r1 = r1.zzg()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.google.android.gms.internal.ads.zzaiy r5 = new com.google.android.gms.internal.ads.zzaiy
            r5.<init>(r15, r12, r3, r1)
            android.util.Pair r1 = android.util.Pair.create(r4, r5)
            java.lang.Object r3 = r1.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.second
            com.google.android.gms.internal.ads.zzaiy r1 = (com.google.android.gms.internal.ads.zzaiy) r1
            r14.put(r3, r1)
            goto L_0x00b1
        L_0x0092:
            r3 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r1 != r3) goto L_0x00b1
            com.google.android.gms.internal.ads.zzen r1 = r15.zza
            r1.zzL(r2)
            int r3 = r1.zzg()
            int r3 = com.google.android.gms.internal.ads.zzaix.zza(r3)
            if (r3 != 0) goto L_0x00ac
            long r3 = r1.zzu()
        L_0x00aa:
            r10 = r3
            goto L_0x00b1
        L_0x00ac:
            long r3 = r1.zzw()
            goto L_0x00aa
        L_0x00b1:
            r1 = 1
            int r13 = r13 + r1
            r12 = 12
            goto L_0x0049
        L_0x00b6:
            com.google.android.gms.internal.ads.zzaej r9 = new com.google.android.gms.internal.ads.zzaej
            r9.<init>()
            int r1 = r0.zzd
            r3 = 16
            r1 = r1 & r3
            if (r1 == 0) goto L_0x00c4
            r13 = 1
            goto L_0x00c5
        L_0x00c4:
            r13 = 0
        L_0x00c5:
            com.google.android.gms.internal.ads.zzaiz r15 = new com.google.android.gms.internal.ads.zzaiz
            r15.<init>(r0)
            r1 = 0
            r12 = r6
            r3 = r14
            r14 = r1
            r1 = 0
            java.util.List r4 = com.google.android.gms.internal.ads.zzaix.zzf(r8, r9, r10, r12, r13, r14, r15)
            int r5 = r4.size()
            android.util.SparseArray r6 = r0.zzf
            int r7 = r6.size()
            if (r7 != 0) goto L_0x011b
            java.lang.String r7 = com.google.android.gms.internal.ads.zzajg.zza(r4)
            r15 = r1
        L_0x00e4:
            if (r15 >= r5) goto L_0x0114
            java.lang.Object r1 = r4.get(r15)
            com.google.android.gms.internal.ads.zzajs r1 = (com.google.android.gms.internal.ads.zzajs) r1
            com.google.android.gms.internal.ads.zzajp r8 = r1.zza
            com.google.android.gms.internal.ads.zzady r9 = r0.zzI
            int r10 = r8.zzb
            com.google.android.gms.internal.ads.zzafb r9 = r9.zzw(r15, r10)
            long r10 = r8.zze
            r9.zzl(r10)
            int r8 = r8.zza
            com.google.android.gms.internal.ads.zzajc r12 = new com.google.android.gms.internal.ads.zzajc
            com.google.android.gms.internal.ads.zzaiy r13 = zzn(r3, r8)
            r12.<init>(r9, r1, r13, r7)
            r6.put(r8, r12)
            long r8 = r0.zzA
            long r8 = java.lang.Math.max(r8, r10)
            r0.zzA = r8
            r1 = 1
            int r15 = r15 + r1
            goto L_0x00e4
        L_0x0114:
            com.google.android.gms.internal.ads.zzady r1 = r0.zzI
            r1.zzG()
            goto L_0x0004
        L_0x011b:
            int r7 = r6.size()
            if (r7 != r5) goto L_0x0123
            r15 = 1
            goto L_0x0124
        L_0x0123:
            r15 = r1
        L_0x0124:
            com.google.android.gms.internal.ads.zzdd.zzf(r15)
            r15 = r1
        L_0x0128:
            if (r15 >= r5) goto L_0x0004
            java.lang.Object r1 = r4.get(r15)
            com.google.android.gms.internal.ads.zzajs r1 = (com.google.android.gms.internal.ads.zzajs) r1
            com.google.android.gms.internal.ads.zzajp r7 = r1.zza
            int r7 = r7.zza
            java.lang.Object r8 = r6.get(r7)
            com.google.android.gms.internal.ads.zzajc r8 = (com.google.android.gms.internal.ads.zzajc) r8
            com.google.android.gms.internal.ads.zzaiy r7 = zzn(r3, r7)
            r8.zzh(r1, r7)
            r1 = 1
            int r15 = r15 + r1
            goto L_0x0128
        L_0x0144:
            r1 = 0
            r3 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r7 != r3) goto L_0x0724
            android.util.SparseArray r3 = r0.zzf
            int r4 = r0.zzd
            byte[] r5 = r0.zzj
            java.util.List r6 = r8.zzc
            int r7 = r6.size()
            r15 = r1
        L_0x0157:
            if (r15 >= r7) goto L_0x06b6
            java.lang.Object r9 = r6.get(r15)
            com.google.android.gms.internal.ads.zzfc r9 = (com.google.android.gms.internal.ads.zzfc) r9
            int r12 = r9.zzd
            r13 = 1953653094(0x74726166, float:7.6813435E31)
            if (r12 != r13) goto L_0x068f
            r12 = 1952868452(0x74666864, float:7.301914E31)
            com.google.android.gms.internal.ads.zzfd r12 = r9.zzb(r12)
            r12.getClass()
            com.google.android.gms.internal.ads.zzen r12 = r12.zza
            r12.zzL(r2)
            int r13 = r12.zzg()
            int r14 = com.google.android.gms.internal.ads.zzaix.zza
            int r14 = r12.zzg()
            java.lang.Object r14 = r3.get(r14)
            com.google.android.gms.internal.ads.zzajc r14 = (com.google.android.gms.internal.ads.zzajc) r14
            if (r14 != 0) goto L_0x0189
            r14 = 0
            goto L_0x01d7
        L_0x0189:
            r11 = 1
            r17 = r13 & 1
            if (r17 == 0) goto L_0x0198
            long r10 = r12.zzw()
            com.google.android.gms.internal.ads.zzajr r1 = r14.zzb
            r1.zzb = r10
            r1.zzc = r10
        L_0x0198:
            com.google.android.gms.internal.ads.zzaiy r1 = r14.zze
            r10 = 2
            r11 = r13 & 2
            if (r11 == 0) goto L_0x01a6
            int r10 = r12.zzg()
            int r10 = r10 + -1
            goto L_0x01a8
        L_0x01a6:
            int r10 = r1.zza
        L_0x01a8:
            r11 = r13 & 8
            if (r11 == 0) goto L_0x01b3
            int r11 = r12.zzg()
        L_0x01b0:
            r19 = 16
            goto L_0x01b6
        L_0x01b3:
            int r11 = r1.zzb
            goto L_0x01b0
        L_0x01b6:
            r22 = r13 & 16
            if (r22 == 0) goto L_0x01c1
            int r22 = r12.zzg()
            r2 = r22
            goto L_0x01c3
        L_0x01c1:
            int r2 = r1.zzc
        L_0x01c3:
            r13 = r13 & 32
            if (r13 == 0) goto L_0x01cc
            int r1 = r12.zzg()
            goto L_0x01ce
        L_0x01cc:
            int r1 = r1.zzd
        L_0x01ce:
            com.google.android.gms.internal.ads.zzajr r12 = r14.zzb
            com.google.android.gms.internal.ads.zzaiy r13 = new com.google.android.gms.internal.ads.zzaiy
            r13.<init>(r10, r11, r2, r1)
            r12.zza = r13
        L_0x01d7:
            if (r14 != 0) goto L_0x01f1
            r29 = r3
            r49 = r4
            r23 = r6
            r25 = r7
            r30 = r8
            r32 = r15
            r2 = 1
            r3 = 8
            r4 = 0
            r7 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            goto L_0x06a4
        L_0x01f1:
            com.google.android.gms.internal.ads.zzajr r1 = r14.zzb
            long r10 = r1.zzp
            boolean r2 = r1.zzq
            r14.zzi()
            r12 = 1
            r14.zzm = true
            r13 = 1952867444(0x74666474, float:7.3014264E31)
            com.google.android.gms.internal.ads.zzfd r13 = r9.zzb(r13)
            if (r13 == 0) goto L_0x022c
            r18 = 2
            r20 = r4 & 2
            if (r20 != 0) goto L_0x022c
            com.google.android.gms.internal.ads.zzen r2 = r13.zza
            r10 = 8
            r2.zzL(r10)
            int r10 = r2.zzg()
            int r10 = com.google.android.gms.internal.ads.zzaix.zza(r10)
            if (r10 != r12) goto L_0x0223
            long r10 = r2.zzw()
            goto L_0x0227
        L_0x0223:
            long r10 = r2.zzu()
        L_0x0227:
            r1.zzp = r10
            r1.zzq = r12
            goto L_0x0230
        L_0x022c:
            r1.zzp = r10
            r1.zzq = r2
        L_0x0230:
            java.util.List r2 = r9.zzb
            int r10 = r2.size()
            r23 = r6
            r11 = 0
            r12 = 0
            r13 = 0
        L_0x023b:
            r6 = 1953658222(0x7472756e, float:7.683823E31)
            if (r11 >= r10) goto L_0x0266
            java.lang.Object r24 = r2.get(r11)
            r25 = r7
            r7 = r24
            com.google.android.gms.internal.ads.zzfd r7 = (com.google.android.gms.internal.ads.zzfd) r7
            int r0 = r7.zzd
            if (r0 != r6) goto L_0x025f
            com.google.android.gms.internal.ads.zzen r0 = r7.zza
            r6 = 12
            r0.zzL(r6)
            int r0 = r0.zzp()
            if (r0 <= 0) goto L_0x025f
            int r13 = r13 + r0
            r0 = 1
            int r12 = r12 + r0
            goto L_0x0260
        L_0x025f:
            r0 = 1
        L_0x0260:
            int r11 = r11 + r0
            r0 = r54
            r7 = r25
            goto L_0x023b
        L_0x0266:
            r25 = r7
            r0 = 0
            r14.zzh = r0
            r14.zzg = r0
            r14.zzf = r0
            r1.zzd = r12
            r1.zze = r13
            int[] r0 = r1.zzg
            int r0 = r0.length
            if (r0 >= r12) goto L_0x0280
            long[] r0 = new long[r12]
            r1.zzf = r0
            int[] r0 = new int[r12]
            r1.zzg = r0
        L_0x0280:
            int[] r0 = r1.zzh
            int r0 = r0.length
            if (r0 >= r13) goto L_0x0299
            int r13 = r13 * 125
            int r13 = r13 / 100
            int[] r0 = new int[r13]
            r1.zzh = r0
            long[] r0 = new long[r13]
            r1.zzi = r0
            boolean[] r0 = new boolean[r13]
            r1.zzj = r0
            boolean[] r0 = new boolean[r13]
            r1.zzl = r0
        L_0x0299:
            r0 = 0
            r7 = 0
            r11 = 0
        L_0x029c:
            if (r0 >= r10) goto L_0x0469
            java.lang.Object r24 = r2.get(r0)
            r12 = r24
            com.google.android.gms.internal.ads.zzfd r12 = (com.google.android.gms.internal.ads.zzfd) r12
            int r13 = r12.zzd
            if (r13 != r6) goto L_0x0442
            r13 = 1
            int r24 = r7 + 1
            com.google.android.gms.internal.ads.zzen r12 = r12.zza
            r13 = 8
            r12.zzL(r13)
            int r13 = r12.zzg()
            com.google.android.gms.internal.ads.zzajs r6 = r14.zzd
            com.google.android.gms.internal.ads.zzajp r6 = r6.zza
            r28 = r10
            com.google.android.gms.internal.ads.zzaiy r10 = r1.zza
            java.lang.String r29 = com.google.android.gms.internal.ads.zzex.zza
            r29 = r3
            int[] r3 = r1.zzg
            int r30 = r12.zzp()
            r3[r7] = r30
            long[] r3 = r1.zzf
            r30 = r8
            r31 = r9
            long r8 = r1.zzb
            r3[r7] = r8
            r20 = 1
            r32 = r13 & 1
            if (r32 == 0) goto L_0x02ea
            r32 = r15
            int r15 = r12.zzg()
            r33 = r14
            long r14 = (long) r15
            long r8 = r8 + r14
            r3[r7] = r8
        L_0x02e8:
            r3 = 4
            goto L_0x02ef
        L_0x02ea:
            r33 = r14
            r32 = r15
            goto L_0x02e8
        L_0x02ef:
            r8 = r13 & 4
            if (r8 == 0) goto L_0x02f5
            r15 = 1
            goto L_0x02f6
        L_0x02f5:
            r15 = 0
        L_0x02f6:
            int r3 = r10.zzd
            if (r15 == 0) goto L_0x02ff
            int r8 = r12.zzg()
            goto L_0x0300
        L_0x02ff:
            r8 = r3
        L_0x0300:
            r9 = r13 & 256(0x100, float:3.59E-43)
            r14 = r13 & 512(0x200, float:7.175E-43)
            r34 = r3
            r3 = r13 & 1024(0x400, float:1.435E-42)
            r13 = r13 & 2048(0x800, float:2.87E-42)
            r35 = r8
            long[] r8 = r6.zzi
            if (r8 == 0) goto L_0x0365
            r36 = r5
            int r5 = r8.length
            r37 = r2
            r2 = 1
            if (r5 != r2) goto L_0x031c
            long[] r2 = r6.zzj
            if (r2 != 0) goto L_0x0324
        L_0x031c:
            r38 = r9
            r39 = r13
            r5 = r14
        L_0x0321:
            r26 = 0
            goto L_0x036a
        L_0x0324:
            r5 = 0
            r38 = r8[r5]
            r26 = 0
            int r5 = (r38 > r26 ? 1 : (r38 == r26 ? 0 : -1))
            if (r5 != 0) goto L_0x0334
            r38 = r9
            r39 = r13
            r5 = r14
        L_0x0332:
            r8 = 0
            goto L_0x0360
        L_0x0334:
            r8 = r13
            r5 = r14
            long r13 = r6.zzd
            java.math.RoundingMode r46 = java.math.RoundingMode.DOWN
            r40 = 1000000(0xf4240, double:4.940656E-318)
            r42 = r13
            r44 = r46
            long r13 = com.google.android.gms.internal.ads.zzex.zzu(r38, r40, r42, r44)
            r21 = 0
            r40 = r2[r21]
            r42 = 1000000(0xf4240, double:4.940656E-318)
            r39 = r8
            r38 = r9
            long r8 = r6.zzc
            r44 = r8
            long r8 = com.google.android.gms.internal.ads.zzex.zzu(r40, r42, r44, r46)
            long r13 = r13 + r8
            long r8 = r6.zze
            int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0332
            goto L_0x0321
        L_0x0360:
            r13 = r2[r8]
            r26 = r13
            goto L_0x036a
        L_0x0365:
            r37 = r2
            r36 = r5
            goto L_0x031c
        L_0x036a:
            int[] r2 = r1.zzh
            long[] r8 = r1.zzi
            boolean[] r9 = r1.zzj
            int r13 = r6.zzb
            r14 = 2
            if (r13 != r14) goto L_0x037c
            r13 = 1
            r14 = r4 & 1
            if (r14 == 0) goto L_0x037c
            r13 = 1
            goto L_0x037d
        L_0x037c:
            r13 = 0
        L_0x037d:
            int[] r14 = r1.zzg
            r7 = r14[r7]
            int r7 = r7 + r11
            r47 = r13
            long r13 = r6.zzc
            r6 = r8
            r48 = r9
            long r8 = r1.zzp
        L_0x038b:
            if (r11 >= r7) goto L_0x0433
            if (r38 == 0) goto L_0x0398
            int r40 = r12.zzg()
            r49 = r4
            r4 = r40
            goto L_0x039c
        L_0x0398:
            r49 = r4
            int r4 = r10.zzb
        L_0x039c:
            zzg(r4)
            if (r5 == 0) goto L_0x03aa
            int r40 = r12.zzg()
            r50 = r5
            r5 = r40
            goto L_0x03ae
        L_0x03aa:
            r50 = r5
            int r5 = r10.zzc
        L_0x03ae:
            zzg(r5)
            if (r3 == 0) goto L_0x03ba
            int r40 = r12.zzg()
            r51 = r40
            goto L_0x03c5
        L_0x03ba:
            if (r11 != 0) goto L_0x03c3
            if (r15 == 0) goto L_0x03c2
            r51 = r35
            r11 = 0
            goto L_0x03c5
        L_0x03c2:
            r11 = 0
        L_0x03c3:
            r51 = r34
        L_0x03c5:
            if (r39 == 0) goto L_0x03d2
            int r40 = r12.zzg()
            r52 = r3
            r53 = r4
            r3 = r40
            goto L_0x03d7
        L_0x03d2:
            r52 = r3
            r53 = r4
            r3 = 0
        L_0x03d7:
            long r3 = (long) r3
            long r3 = r3 + r8
            long r40 = r3 - r26
            r42 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r46 = java.math.RoundingMode.DOWN
            r44 = r13
            long r3 = com.google.android.gms.internal.ads.zzex.zzu(r40, r42, r44, r46)
            r6[r11] = r3
            r40 = r7
            boolean r7 = r1.zzq
            if (r7 != 0) goto L_0x03fe
            r7 = r33
            r33 = r10
            com.google.android.gms.internal.ads.zzajs r10 = r7.zzd
            r41 = r12
            r42 = r13
            long r12 = r10.zzh
            long r3 = r3 + r12
            r6[r11] = r3
            goto L_0x0406
        L_0x03fe:
            r41 = r12
            r42 = r13
            r7 = r33
            r33 = r10
        L_0x0406:
            r2[r11] = r5
            r3 = 16
            int r4 = r51 >> 16
            r3 = 1
            r4 = r4 & r3
            if (r4 != 0) goto L_0x0417
            if (r47 == 0) goto L_0x0419
            if (r11 != 0) goto L_0x0417
            r4 = r3
            r11 = 0
            goto L_0x041a
        L_0x0417:
            r4 = 0
            goto L_0x041a
        L_0x0419:
            r4 = r3
        L_0x041a:
            r48[r11] = r4
            r4 = r53
            long r4 = (long) r4
            long r8 = r8 + r4
            int r11 = r11 + r3
            r10 = r33
            r12 = r41
            r13 = r42
            r4 = r49
            r5 = r50
            r3 = r52
            r33 = r7
            r7 = r40
            goto L_0x038b
        L_0x0433:
            r49 = r4
            r40 = r7
            r7 = r33
            r3 = 1
            r1.zzp = r8
            r14 = r7
            r7 = r24
            r11 = r40
            goto L_0x0453
        L_0x0442:
            r37 = r2
            r29 = r3
            r49 = r4
            r36 = r5
            r30 = r8
            r31 = r9
            r28 = r10
            r32 = r15
            r3 = 1
        L_0x0453:
            int r0 = r0 + r3
            r10 = r28
            r3 = r29
            r8 = r30
            r9 = r31
            r15 = r32
            r5 = r36
            r2 = r37
            r4 = r49
            r6 = 1953658222(0x7472756e, float:7.683823E31)
            goto L_0x029c
        L_0x0469:
            r37 = r2
            r29 = r3
            r49 = r4
            r36 = r5
            r30 = r8
            r31 = r9
            r32 = r15
            com.google.android.gms.internal.ads.zzajs r0 = r14.zzd
            com.google.android.gms.internal.ads.zzajp r0 = r0.zza
            com.google.android.gms.internal.ads.zzaiy r2 = r1.zza
            r2.getClass()
            int r2 = r2.zza
            com.google.android.gms.internal.ads.zzajq r0 = r0.zzb(r2)
            r2 = 1935763834(0x7361697a, float:1.785898E31)
            r9 = r31
            com.google.android.gms.internal.ads.zzfd r2 = r9.zzb(r2)
            if (r2 == 0) goto L_0x0503
            r0.getClass()
            int r3 = r0.zzd
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            r4 = 8
            r2.zzL(r4)
            int r5 = r2.zzg()
            r6 = 1
            r5 = r5 & r6
            if (r5 != r6) goto L_0x04a8
            r2.zzM(r4)
        L_0x04a8:
            int r4 = r2.zzm()
            int r5 = r2.zzp()
            int r6 = r1.zze
            if (r5 > r6) goto L_0x04e7
            if (r4 != 0) goto L_0x04cd
            boolean[] r4 = r1.zzl
            r6 = 0
            r15 = 0
        L_0x04ba:
            if (r15 >= r5) goto L_0x04cb
            int r7 = r2.zzm()
            int r6 = r6 + r7
            if (r7 <= r3) goto L_0x04c5
            r7 = 1
            goto L_0x04c6
        L_0x04c5:
            r7 = 0
        L_0x04c6:
            r4[r15] = r7
            r7 = 1
            int r15 = r15 + r7
            goto L_0x04ba
        L_0x04cb:
            r3 = 0
            goto L_0x04da
        L_0x04cd:
            if (r4 <= r3) goto L_0x04d1
            r15 = 1
            goto L_0x04d2
        L_0x04d1:
            r15 = 0
        L_0x04d2:
            int r6 = r4 * r5
            boolean[] r2 = r1.zzl
            r3 = 0
            java.util.Arrays.fill(r2, r3, r5, r15)
        L_0x04da:
            boolean[] r2 = r1.zzl
            int r4 = r1.zze
            java.util.Arrays.fill(r2, r5, r4, r3)
            if (r6 <= 0) goto L_0x0503
            r1.zza(r6)
            goto L_0x0503
        L_0x04e7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Saiz sample count "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = " is greater than fragment sample count"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r1)
            throw r0
        L_0x0503:
            r2 = 1935763823(0x7361696f, float:1.7858967E31)
            com.google.android.gms.internal.ads.zzfd r2 = r9.zzb(r2)
            if (r2 == 0) goto L_0x0539
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            r3 = 8
            r2.zzL(r3)
            int r4 = r2.zzg()
            r5 = 1
            r6 = r4 & 1
            if (r6 != r5) goto L_0x051f
            r2.zzM(r3)
        L_0x051f:
            int r3 = r2.zzp()
            if (r3 != r5) goto L_0x053b
            int r3 = com.google.android.gms.internal.ads.zzaix.zza(r4)
            long r4 = r1.zzc
            if (r3 != 0) goto L_0x0532
            long r2 = r2.zzu()
            goto L_0x0536
        L_0x0532:
            long r2 = r2.zzw()
        L_0x0536:
            long r4 = r4 + r2
            r1.zzc = r4
        L_0x0539:
            r2 = 0
            goto L_0x054f
        L_0x053b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected saio entry count: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2 = 0
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r2)
            throw r0
        L_0x054f:
            r3 = 1936027235(0x73656e63, float:1.8177412E31)
            com.google.android.gms.internal.ads.zzfd r3 = r9.zzb(r3)
            if (r3 == 0) goto L_0x055e
            com.google.android.gms.internal.ads.zzen r3 = r3.zza
            r4 = 0
            zzl(r3, r4, r1)
        L_0x055e:
            if (r0 == 0) goto L_0x0564
            java.lang.String r0 = r0.zzb
            r5 = r0
            goto L_0x0565
        L_0x0564:
            r5 = r2
        L_0x0565:
            r0 = r2
            r3 = r0
            r15 = 0
        L_0x0568:
            int r4 = r37.size()
            if (r15 >= r4) goto L_0x05a6
            r11 = r37
            java.lang.Object r4 = r11.get(r15)
            com.google.android.gms.internal.ads.zzfd r4 = (com.google.android.gms.internal.ads.zzfd) r4
            com.google.android.gms.internal.ads.zzen r6 = r4.zza
            int r4 = r4.zzd
            r7 = 1935828848(0x73626770, float:1.7937577E31)
            r8 = 1936025959(0x73656967, float:1.817587E31)
            if (r4 != r7) goto L_0x0590
            r12 = 12
            r6.zzL(r12)
            int r4 = r6.zzg()
            if (r4 != r8) goto L_0x058e
            r0 = r6
        L_0x058e:
            r4 = 1
            goto L_0x05a2
        L_0x0590:
            r12 = 12
            r7 = 1936158820(0x73677064, float:1.8336489E31)
            if (r4 != r7) goto L_0x058e
            r6.zzL(r12)
            int r4 = r6.zzg()
            if (r4 != r8) goto L_0x058e
            r3 = r6
            goto L_0x058e
        L_0x05a2:
            int r15 = r15 + r4
            r37 = r11
            goto L_0x0568
        L_0x05a6:
            r11 = r37
            r4 = 1
            r12 = 12
            if (r0 == 0) goto L_0x05af
            if (r3 != 0) goto L_0x05b3
        L_0x05af:
            r13 = 4
            r14 = 2
            goto L_0x064a
        L_0x05b3:
            r6 = 8
            r0.zzL(r6)
            int r7 = r0.zzg()
            int r7 = com.google.android.gms.internal.ads.zzaix.zza(r7)
            r13 = 4
            r0.zzM(r13)
            if (r7 != r4) goto L_0x05c9
            r0.zzM(r13)
        L_0x05c9:
            int r0 = r0.zzg()
            if (r0 != r4) goto L_0x0643
            r3.zzL(r6)
            int r0 = r3.zzg()
            int r0 = com.google.android.gms.internal.ads.zzaix.zza(r0)
            r3.zzM(r13)
            if (r0 != r4) goto L_0x05f2
            long r6 = r3.zzu()
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x05eb
            r14 = 2
            goto L_0x05f8
        L_0x05eb:
            java.lang.String r0 = "Variable length description in sgpd found (unsupported)"
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x05f2:
            r14 = 2
            if (r0 < r14) goto L_0x05f8
            r3.zzM(r13)
        L_0x05f8:
            long r6 = r3.zzu()
            r8 = 1
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x063c
            r0 = 1
            r3.zzM(r0)
            int r4 = r3.zzm()
            r6 = r4 & 240(0xf0, float:3.36E-43)
            int r8 = r6 >> 4
            r9 = r4 & 15
            int r4 = r3.zzm()
            if (r4 != r0) goto L_0x064a
            int r6 = r3.zzm()
            r4 = 16
            byte[] r7 = new byte[r4]
            r10 = 0
            r3.zzH(r7, r10, r4)
            if (r6 != 0) goto L_0x062f
            int r2 = r3.zzm()
            byte[] r4 = new byte[r2]
            r3.zzH(r4, r10, r2)
            r10 = r4
            goto L_0x0630
        L_0x062f:
            r10 = r2
        L_0x0630:
            r1.zzk = r0
            com.google.android.gms.internal.ads.zzajq r0 = new com.google.android.gms.internal.ads.zzajq
            r4 = 1
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r1.zzm = r0
            goto L_0x064a
        L_0x063c:
            java.lang.String r0 = "Entry count in sgpd != 1 (unsupported)."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x0643:
            java.lang.String r0 = "Entry count in sbgp != 1 (unsupported)."
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zzc(r0)
            throw r0
        L_0x064a:
            int r0 = r11.size()
            r15 = 0
        L_0x064f:
            if (r15 >= r0) goto L_0x0686
            java.lang.Object r2 = r11.get(r15)
            com.google.android.gms.internal.ads.zzfd r2 = (com.google.android.gms.internal.ads.zzfd) r2
            int r3 = r2.zzd
            r4 = 1970628964(0x75756964, float:3.1109627E32)
            if (r3 != r4) goto L_0x067a
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            r3 = 8
            r2.zzL(r3)
            r5 = r36
            r4 = 0
            r7 = 16
            r2.zzH(r5, r4, r7)
            byte[] r6 = zza
            boolean r6 = java.util.Arrays.equals(r5, r6)
            if (r6 == 0) goto L_0x0678
            zzl(r2, r7, r1)
        L_0x0678:
            r2 = 1
            goto L_0x0682
        L_0x067a:
            r5 = r36
            r3 = 8
            r4 = 0
            r7 = 16
            goto L_0x0678
        L_0x0682:
            int r15 = r15 + r2
            r36 = r5
            goto L_0x064f
        L_0x0686:
            r5 = r36
            r2 = 1
            r3 = 8
            r4 = 0
            r7 = 16
            goto L_0x06a4
        L_0x068f:
            r29 = r3
            r49 = r4
            r23 = r6
            r25 = r7
            r30 = r8
            r32 = r15
            r7 = 16
            r12 = 12
            r13 = 4
            r14 = 2
            r4 = r1
            r3 = r2
            r2 = 1
        L_0x06a4:
            int r15 = r32 + 1
            r0 = r54
            r2 = r3
            r1 = r4
            r6 = r23
            r7 = r25
            r3 = r29
            r8 = r30
            r4 = r49
            goto L_0x0157
        L_0x06b6:
            r4 = r1
            r29 = r3
            r0 = r8
            r7 = 16
            r13 = 4
            r14 = 2
            r3 = r2
            r2 = 1
            java.util.List r0 = r0.zzb
            com.google.android.gms.internal.ads.zzs r0 = zzj(r0)
            if (r0 == 0) goto L_0x06dc
            int r1 = r29.size()
            r15 = r4
        L_0x06cd:
            if (r15 >= r1) goto L_0x06dc
            r5 = r29
            java.lang.Object r6 = r5.valueAt(r15)
            com.google.android.gms.internal.ads.zzajc r6 = (com.google.android.gms.internal.ads.zzajc) r6
            r6.zzj(r0)
            int r15 = r15 + r2
            goto L_0x06cd
        L_0x06dc:
            r5 = r29
            r1 = r54
            long r8 = r1.zzz
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0720
            int r0 = r5.size()
            r15 = r4
        L_0x06f0:
            if (r15 >= r0) goto L_0x0718
            java.lang.Object r2 = r5.valueAt(r15)
            com.google.android.gms.internal.ads.zzajc r2 = (com.google.android.gms.internal.ads.zzajc) r2
            long r8 = r1.zzz
            int r4 = r2.zzf
        L_0x06fc:
            com.google.android.gms.internal.ads.zzajr r6 = r2.zzb
            int r10 = r6.zze
            if (r4 >= r10) goto L_0x0715
            long[] r10 = r6.zzi
            r10 = r10[r4]
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 > 0) goto L_0x0715
            boolean[] r6 = r6.zzj
            boolean r6 = r6[r4]
            if (r6 == 0) goto L_0x0712
            r2.zzi = r4
        L_0x0712:
            r10 = 1
            int r4 = r4 + r10
            goto L_0x06fc
        L_0x0715:
            r10 = 1
            int r15 = r15 + r10
            goto L_0x06f0
        L_0x0718:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 1
            r1.zzz = r8
        L_0x0720:
            r0 = r1
            r2 = r3
            goto L_0x0004
        L_0x0724:
            r1 = r0
            r3 = r2
            r0 = r8
            r7 = 16
            r10 = 1
            r13 = 4
            r14 = 2
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto L_0x0720
            java.lang.Object r2 = r6.peek()
            com.google.android.gms.internal.ads.zzfc r2 = (com.google.android.gms.internal.ads.zzfc) r2
            r2.zzc(r0)
            goto L_0x0720
        L_0x073c:
            r1 = r0
            r54.zzk()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzm(long):void");
    }

    private static final zzaiy zzn(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzaiy) sparseArray.valueAt(0);
        }
        zzaiy zzaiy = (zzaiy) sparseArray.get(i);
        zzaiy.getClass();
        return zzaiy;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v81, resolved type: com.google.android.gms.internal.ads.zzajc} */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01e7, code lost:
        if ((r19 & 31) != 6) goto L_0x01e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01f5, code lost:
        if (com.google.android.gms.internal.ads.zzay.zzg(r11.zzk, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265) == false) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0200, code lost:
        if (((r19 & 126) >> 1) != 39) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0202, code lost:
        r9 = true;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:368:0x022e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r28, com.google.android.gms.internal.ads.zzaer r29) throws java.io.IOException {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
        L_0x0004:
            int r2 = r0.zzs
            r4 = 1701671783(0x656d7367, float:7.0083103E22)
            r5 = 2
            r6 = 1936286840(0x73696478, float:1.8491255E31)
            r7 = 0
            r8 = 8
            r9 = 1
            if (r2 == 0) goto L_0x04fb
            java.lang.String r11 = "FragmentedMp4Extractor"
            if (r2 == r9) goto L_0x036f
            r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 3
            if (r2 == r5) goto L_0x0318
            com.google.android.gms.internal.ads.zzajc r2 = r0.zzC
            if (r2 != 0) goto L_0x0094
            android.util.SparseArray r2 = r0.zzf
            int r6 = r2.size()
            r13 = r12
            r15 = 0
            r12 = r7
        L_0x002c:
            if (r15 >= r6) goto L_0x0062
            java.lang.Object r16 = r2.valueAt(r15)
            r3 = r16
            com.google.android.gms.internal.ads.zzajc r3 = (com.google.android.gms.internal.ads.zzajc) r3
            boolean r16 = r3.zzm
            if (r16 != 0) goto L_0x0044
            int r5 = r3.zzf
            com.google.android.gms.internal.ads.zzajs r10 = r3.zzd
            int r10 = r10.zzb
            if (r5 == r10) goto L_0x005e
        L_0x0044:
            boolean r5 = r3.zzm
            if (r5 == 0) goto L_0x0053
            int r5 = r3.zzh
            com.google.android.gms.internal.ads.zzajr r10 = r3.zzb
            int r10 = r10.zzd
            if (r5 != r10) goto L_0x0053
            goto L_0x005e
        L_0x0053:
            long r18 = r3.zzd()
            int r5 = (r18 > r13 ? 1 : (r18 == r13 ? 0 : -1))
            if (r5 >= 0) goto L_0x005e
            r12 = r3
            r13 = r18
        L_0x005e:
            int r15 = r15 + 1
            r5 = 2
            goto L_0x002c
        L_0x0062:
            if (r12 != 0) goto L_0x007c
            long r2 = r0.zzx
            long r4 = r28.zzf()
            long r2 = r2 - r4
            int r2 = (int) r2
            if (r2 < 0) goto L_0x0075
            r1.zzk(r2)
            r27.zzk()
            goto L_0x0004
        L_0x0075:
            java.lang.String r1 = "Offset to end of mdat was negative."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r7)
            throw r1
        L_0x007c:
            long r2 = r12.zzd()
            long r5 = r28.zzf()
            long r2 = r2 - r5
            int r2 = (int) r2
            if (r2 >= 0) goto L_0x008e
            java.lang.String r2 = "Ignoring negative offset to sample data."
            com.google.android.gms.internal.ads.zzea.zzf(r11, r2)
            r2 = 0
        L_0x008e:
            r1.zzk(r2)
            r0.zzC = r12
            r2 = r12
        L_0x0094:
            int r3 = r0.zzs
            r5 = 6
            java.lang.String r6 = "video/hevc"
            java.lang.String r10 = "video/avc"
            r11 = 4
            if (r3 != r4) goto L_0x013e
            int r3 = r2.zzb()
            r0.zzD = r3
            com.google.android.gms.internal.ads.zzajs r3 = r2.zzd
            com.google.android.gms.internal.ads.zzajp r3 = r3.zza
            com.google.android.gms.internal.ads.zzz r3 = r3.zzg
            java.lang.String r3 = r3.zzo
            boolean r12 = java.util.Objects.equals(r3, r10)
            if (r12 != 0) goto L_0x00b5
            java.util.Objects.equals(r3, r6)
        L_0x00b5:
            r0.zzG = r9
            int r3 = r2.zzf
            int r12 = r2.zzi
            if (r3 >= r12) goto L_0x00ef
            int r3 = r0.zzD
            r1.zzk(r3)
            com.google.android.gms.internal.ads.zzajq r1 = r2.zzf()
            if (r1 != 0) goto L_0x00c9
            goto L_0x00e4
        L_0x00c9:
            com.google.android.gms.internal.ads.zzajr r3 = r2.zzb
            com.google.android.gms.internal.ads.zzen r6 = r3.zzn
            int r1 = r1.zzd
            if (r1 == 0) goto L_0x00d4
            r6.zzM(r1)
        L_0x00d4:
            int r1 = r2.zzf
            boolean r1 = r3.zzb(r1)
            if (r1 == 0) goto L_0x00e4
            int r1 = r6.zzq()
            int r1 = r1 * r5
            r6.zzM(r1)
        L_0x00e4:
            boolean r1 = r2.zzl()
            if (r1 != 0) goto L_0x00ec
            r0.zzC = r7
        L_0x00ec:
            r1 = r4
            goto L_0x0314
        L_0x00ef:
            com.google.android.gms.internal.ads.zzajs r3 = r2.zzd
            com.google.android.gms.internal.ads.zzajp r3 = r3.zza
            int r3 = r3.zzh
            if (r3 != r9) goto L_0x0100
            int r3 = r0.zzD
            int r3 = r3 + -8
            r0.zzD = r3
            r1.zzk(r8)
        L_0x0100:
            com.google.android.gms.internal.ads.zzajs r3 = r2.zzd
            com.google.android.gms.internal.ads.zzajp r3 = r3.zza
            com.google.android.gms.internal.ads.zzz r3 = r3.zzg
            java.lang.String r8 = "audio/ac4"
            java.lang.String r3 = r3.zzo
            boolean r3 = r8.equals(r3)
            if (r3 == 0) goto L_0x012c
            int r3 = r0.zzD
            r8 = 7
            int r3 = r2.zzc(r3, r8)
            r0.zzE = r3
            int r3 = r0.zzD
            com.google.android.gms.internal.ads.zzen r12 = r0.zzk
            com.google.android.gms.internal.ads.zzacy.zzc(r3, r12)
            com.google.android.gms.internal.ads.zzafb r3 = r2.zza
            r3.zzr(r12, r8)
            int r3 = r0.zzE
            int r3 = r3 + r8
            r0.zzE = r3
            r8 = 0
            goto L_0x0135
        L_0x012c:
            int r3 = r0.zzD
            r8 = 0
            int r3 = r2.zzc(r3, r8)
            r0.zzE = r3
        L_0x0135:
            int r12 = r0.zzD
            int r12 = r12 + r3
            r0.zzD = r12
            r0.zzs = r11
            r0.zzF = r8
        L_0x013e:
            com.google.android.gms.internal.ads.zzajs r3 = r2.zzd
            com.google.android.gms.internal.ads.zzajp r3 = r3.zza
            com.google.android.gms.internal.ads.zzafb r8 = r2.zza
            long r12 = r2.zze()
            int r14 = r3.zzk
            if (r14 != 0) goto L_0x015e
        L_0x014c:
            int r3 = r0.zzE
            int r5 = r0.zzD
            if (r3 >= r5) goto L_0x02ad
            int r5 = r5 - r3
            r15 = 0
            int r3 = r8.zzf(r1, r5, r15)
            int r5 = r0.zzE
            int r5 = r5 + r3
            r0.zzE = r5
            goto L_0x014c
        L_0x015e:
            r15 = 0
            com.google.android.gms.internal.ads.zzen r4 = r0.zzh
            byte[] r7 = r4.zzN()
            r7[r15] = r15
            r7[r9] = r15
            r16 = 2
            r7[r16] = r15
            int r15 = 4 - r14
        L_0x016f:
            int r9 = r0.zzE
            int r5 = r0.zzD
            if (r9 >= r5) goto L_0x02ad
            int r5 = r0.zzF
            if (r5 != 0) goto L_0x0236
            com.google.android.gms.internal.ads.zzafb[] r5 = r0.zzK
            int r5 = r5.length
            if (r5 > 0) goto L_0x0185
            boolean r5 = r0.zzG
            if (r5 != 0) goto L_0x0183
            goto L_0x0185
        L_0x0183:
            r5 = 0
            goto L_0x0199
        L_0x0185:
            com.google.android.gms.internal.ads.zzz r5 = r3.zzg
            int r5 = com.google.android.gms.internal.ads.zzfv.zzb(r5)
            int r9 = r14 + r5
            int r11 = r0.zzD
            r19 = r5
            int r5 = r0.zzE
            int r11 = r11 - r5
            if (r9 <= r11) goto L_0x0197
            goto L_0x0183
        L_0x0197:
            r5 = r19
        L_0x0199:
            int r9 = r14 + r5
            r1.zzi(r7, r15, r9)
            r9 = 0
            r4.zzL(r9)
            int r11 = r4.zzg()
            if (r11 < 0) goto L_0x022e
            int r11 = r11 - r5
            r0.zzF = r11
            com.google.android.gms.internal.ads.zzen r11 = r0.zzg
            r11.zzL(r9)
            r9 = 4
            r8.zzr(r11, r9)
            int r11 = r0.zzE
            int r11 = r11 + r9
            r0.zzE = r11
            int r11 = r0.zzD
            int r11 = r11 + r15
            r0.zzD = r11
            com.google.android.gms.internal.ads.zzafb[] r11 = r0.zzK
            int r11 = r11.length
            if (r11 <= 0) goto L_0x0204
            if (r5 <= 0) goto L_0x0204
            com.google.android.gms.internal.ads.zzz r11 = r3.zzg
            byte r19 = r7[r9]
            java.lang.String r9 = r11.zzo
            boolean r20 = java.util.Objects.equals(r9, r10)
            if (r20 != 0) goto L_0x01e0
            r20 = r14
            java.lang.String r14 = r11.zzk
            boolean r14 = com.google.android.gms.internal.ads.zzay.zzg(r14, r10)
            if (r14 == 0) goto L_0x01dc
            goto L_0x01e2
        L_0x01dc:
            r21 = r10
            r10 = 6
            goto L_0x01e9
        L_0x01e0:
            r20 = r14
        L_0x01e2:
            r14 = r19 & 31
            r21 = r10
            r10 = 6
            if (r14 == r10) goto L_0x0202
        L_0x01e9:
            boolean r9 = java.util.Objects.equals(r9, r6)
            if (r9 != 0) goto L_0x01fa
            java.lang.String r9 = r11.zzk
            boolean r9 = com.google.android.gms.internal.ads.zzay.zzg(r9, r6)
            if (r9 == 0) goto L_0x01f8
            goto L_0x01fa
        L_0x01f8:
            r9 = 0
            goto L_0x020a
        L_0x01fa:
            r9 = r19 & 126(0x7e, float:1.77E-43)
            r11 = 1
            int r9 = r9 >> r11
            r11 = 39
            if (r9 != r11) goto L_0x01f8
        L_0x0202:
            r9 = 1
            goto L_0x020a
        L_0x0204:
            r21 = r10
            r20 = r14
            r10 = 6
            goto L_0x01f8
        L_0x020a:
            r0.zzH = r9
            r8.zzr(r4, r5)
            int r9 = r0.zzE
            int r9 = r9 + r5
            r0.zzE = r9
            if (r5 <= 0) goto L_0x0226
            boolean r9 = r0.zzG
            if (r9 != 0) goto L_0x0226
            com.google.android.gms.internal.ads.zzz r9 = r3.zzg
            r11 = 4
            boolean r5 = com.google.android.gms.internal.ads.zzfv.zzj(r7, r11, r5, r9)
            if (r5 == 0) goto L_0x0226
            r5 = 1
            r0.zzG = r5
        L_0x0226:
            r5 = r10
            r14 = r20
            r10 = r21
            r11 = 4
            goto L_0x016f
        L_0x022e:
            java.lang.String r1 = "Invalid NAL length"
            r2 = 0
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r2)
            throw r1
        L_0x0236:
            r21 = r10
            r20 = r14
            r10 = 6
            boolean r9 = r0.zzH
            if (r9 == 0) goto L_0x0296
            com.google.android.gms.internal.ads.zzen r9 = r0.zzi
            r9.zzI(r5)
            byte[] r5 = r9.zzN()
            int r11 = r0.zzF
            r14 = 0
            r1.zzi(r5, r14, r11)
            int r5 = r0.zzF
            r8.zzr(r9, r5)
            int r5 = r0.zzF
            byte[] r11 = r9.zzN()
            int r10 = r9.zzd()
            int r10 = com.google.android.gms.internal.ads.zzfv.zzc(r11, r10)
            r9.zzL(r14)
            r9.zzK(r10)
            com.google.android.gms.internal.ads.zzz r10 = r3.zzg
            int r10 = r10.zzq
            r11 = -1
            if (r10 != r11) goto L_0x027a
            com.google.android.gms.internal.ads.zzfz r10 = r0.zzp
            int r11 = r10.zza()
            if (r11 == 0) goto L_0x0285
            r10.zze(r14)
            goto L_0x0285
        L_0x027a:
            com.google.android.gms.internal.ads.zzfz r11 = r0.zzp
            int r14 = r11.zza()
            if (r14 == r10) goto L_0x0285
            r11.zze(r10)
        L_0x0285:
            com.google.android.gms.internal.ads.zzfz r10 = r0.zzp
            r10.zzb(r12, r9)
            int r9 = r2.zza()
            r11 = 4
            r9 = r9 & r11
            if (r9 == 0) goto L_0x029c
            r10.zzd()
            goto L_0x029c
        L_0x0296:
            r9 = 0
            r11 = 4
            int r5 = r8.zzf(r1, r5, r9)
        L_0x029c:
            int r9 = r0.zzE
            int r9 = r9 + r5
            r0.zzE = r9
            int r9 = r0.zzF
            int r9 = r9 - r5
            r0.zzF = r9
            r14 = r20
            r10 = r21
            r5 = 6
            goto L_0x016f
        L_0x02ad:
            int r1 = r2.zza()
            boolean r3 = r0.zzG
            if (r3 != 0) goto L_0x02b8
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 | r3
        L_0x02b8:
            r21 = r1
            com.google.android.gms.internal.ads.zzajq r1 = r2.zzf()
            if (r1 == 0) goto L_0x02c5
            com.google.android.gms.internal.ads.zzafa r1 = r1.zzc
            r24 = r1
            goto L_0x02c7
        L_0x02c5:
            r24 = 0
        L_0x02c7:
            int r1 = r0.zzD
            r23 = 0
            r18 = r8
            r19 = r12
            r22 = r1
            r18.zzt(r19, r21, r22, r23, r24)
        L_0x02d4:
            java.util.ArrayDeque r1 = r0.zzo
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L_0x030a
            java.lang.Object r1 = r1.removeFirst()
            com.google.android.gms.internal.ads.zzajb r1 = (com.google.android.gms.internal.ads.zzajb) r1
            int r3 = r0.zzy
            int r11 = r1.zzc
            int r3 = r3 - r11
            r0.zzy = r3
            long r3 = r1.zza
            boolean r1 = r1.zzb
            if (r1 == 0) goto L_0x02f0
            long r3 = r3 + r12
        L_0x02f0:
            r14 = r3
            com.google.android.gms.internal.ads.zzafb[] r1 = r0.zzJ
            int r3 = r1.length
            r10 = 0
        L_0x02f5:
            if (r10 >= r3) goto L_0x02d4
            r4 = r1[r10]
            int r9 = r0.zzy
            r16 = 0
            r7 = 1
            r5 = r14
            r8 = r11
            r17 = r10
            r10 = r16
            r4.zzt(r5, r7, r8, r9, r10)
            int r10 = r17 + 1
            goto L_0x02f5
        L_0x030a:
            boolean r1 = r2.zzl()
            if (r1 != 0) goto L_0x0313
            r1 = 0
            r0.zzC = r1
        L_0x0313:
            r1 = 3
        L_0x0314:
            r0.zzs = r1
            r1 = 0
            return r1
        L_0x0318:
            android.util.SparseArray r2 = r0.zzf
            int r3 = r2.size()
            r4 = 0
            r5 = 0
        L_0x0320:
            if (r4 >= r3) goto L_0x033e
            java.lang.Object r6 = r2.valueAt(r4)
            com.google.android.gms.internal.ads.zzajc r6 = (com.google.android.gms.internal.ads.zzajc) r6
            com.google.android.gms.internal.ads.zzajr r6 = r6.zzb
            boolean r7 = r6.zzo
            if (r7 == 0) goto L_0x033b
            long r6 = r6.zzc
            int r8 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r8 >= 0) goto L_0x033b
            java.lang.Object r5 = r2.valueAt(r4)
            com.google.android.gms.internal.ads.zzajc r5 = (com.google.android.gms.internal.ads.zzajc) r5
            r12 = r6
        L_0x033b:
            int r4 = r4 + 1
            goto L_0x0320
        L_0x033e:
            if (r5 != 0) goto L_0x0345
            r2 = 3
            r0.zzs = r2
            goto L_0x0004
        L_0x0345:
            long r2 = r28.zzf()
            long r12 = r12 - r2
            int r2 = (int) r12
            if (r2 < 0) goto L_0x0367
            r1.zzk(r2)
            com.google.android.gms.internal.ads.zzajr r2 = r5.zzb
            com.google.android.gms.internal.ads.zzen r3 = r2.zzn
            byte[] r4 = r3.zzN()
            int r5 = r3.zzd()
            r6 = 0
            r1.zzi(r4, r6, r5)
            r3.zzL(r6)
            r2.zzo = r6
            goto L_0x0004
        L_0x0367:
            java.lang.String r1 = "Offset to encryption data was negative."
            r2 = 0
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r2)
            throw r1
        L_0x036f:
            long r2 = r0.zzu
            int r5 = r0.zzv
            long r9 = (long) r5
            long r2 = r2 - r9
            com.google.android.gms.internal.ads.zzen r5 = r0.zzw
            int r2 = (int) r2
            if (r5 == 0) goto L_0x04ef
            byte[] r3 = r5.zzN()
            r1.zzi(r3, r8, r2)
            com.google.android.gms.internal.ads.zzfd r2 = new com.google.android.gms.internal.ads.zzfd
            int r3 = r0.zzt
            r2.<init>(r3, r5)
            java.util.ArrayDeque r3 = r0.zzn
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x039b
            java.lang.Object r3 = r3.peek()
            com.google.android.gms.internal.ads.zzfc r3 = (com.google.android.gms.internal.ads.zzfc) r3
            r3.zzd(r2)
            goto L_0x04f2
        L_0x039b:
            int r3 = r2.zzd
            if (r3 != r6) goto L_0x03ce
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            long r3 = r28.zzf()
            android.util.Pair r2 = zzh(r2, r3)
            com.google.android.gms.internal.ads.zzadj r3 = r0.zzq
            java.lang.Object r4 = r2.second
            com.google.android.gms.internal.ads.zzadi r4 = (com.google.android.gms.internal.ads.zzadi) r4
            r3.zzb(r4)
            boolean r3 = r0.zzL
            if (r3 != 0) goto L_0x04f2
            java.lang.Object r3 = r2.first
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r0.zzB = r3
            com.google.android.gms.internal.ads.zzady r3 = r0.zzI
            java.lang.Object r2 = r2.second
            com.google.android.gms.internal.ads.zzaeu r2 = (com.google.android.gms.internal.ads.zzaeu) r2
            r3.zzP(r2)
            r2 = 1
            r0.zzL = r2
            goto L_0x04f2
        L_0x03ce:
            if (r3 != r4) goto L_0x04f2
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            com.google.android.gms.internal.ads.zzafb[] r3 = r0.zzJ
            int r3 = r3.length
            if (r3 == 0) goto L_0x04f2
            r2.zzL(r8)
            int r3 = r2.zzg()
            int r3 = com.google.android.gms.internal.ads.zzaix.zza(r3)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L_0x0430
            r6 = 1
            if (r3 == r6) goto L_0x03f3
            java.lang.String r2 = "Skipping unsupported emsg version: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r3, r2, r11)
            goto L_0x04f2
        L_0x03f3:
            long r6 = r2.zzu()
            long r19 = r2.zzw()
            java.math.RoundingMode r3 = java.math.RoundingMode.DOWN
            r21 = 1000000(0xf4240, double:4.940656E-318)
            r23 = r6
            r25 = r3
            long r8 = com.google.android.gms.internal.ads.zzex.zzu(r19, r21, r23, r25)
            long r19 = r2.zzu()
            r21 = 1000(0x3e8, double:4.94E-321)
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r19, r21, r23, r25)
            long r10 = r2.zzu()
            r3 = 0
            java.lang.String r12 = r2.zzy(r3)
            r12.getClass()
            java.lang.String r13 = r2.zzy(r3)
            r13.getClass()
            r22 = r6
            r24 = r10
            r20 = r12
            r21 = r13
            r13 = r8
            r8 = r4
            goto L_0x0478
        L_0x0430:
            r3 = 0
            java.lang.String r12 = r2.zzy(r3)
            r12.getClass()
            java.lang.String r13 = r2.zzy(r3)
            r13.getClass()
            long r6 = r2.zzu()
            long r19 = r2.zzu()
            java.math.RoundingMode r3 = java.math.RoundingMode.DOWN
            r21 = 1000000(0xf4240, double:4.940656E-318)
            r23 = r6
            r25 = r3
            long r8 = com.google.android.gms.internal.ads.zzex.zzu(r19, r21, r23, r25)
            long r10 = r0.zzB
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 == 0) goto L_0x045c
            long r10 = r10 + r8
            goto L_0x045d
        L_0x045c:
            r10 = r4
        L_0x045d:
            long r19 = r2.zzu()
            r21 = 1000(0x3e8, double:4.94E-321)
            r23 = r6
            r25 = r3
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r19, r21, r23, r25)
            long r14 = r2.zzu()
            r22 = r6
            r20 = r12
            r21 = r13
            r24 = r14
            r13 = r10
        L_0x0478:
            int r3 = r2.zza()
            byte[] r3 = new byte[r3]
            int r6 = r2.zza()
            r7 = 0
            r2.zzH(r3, r7, r6)
            com.google.android.gms.internal.ads.zzagr r2 = new com.google.android.gms.internal.ads.zzagr
            r19 = r2
            r26 = r3
            r19.<init>(r20, r21, r22, r24, r26)
            com.google.android.gms.internal.ads.zzags r3 = r0.zzl
            com.google.android.gms.internal.ads.zzen r6 = new com.google.android.gms.internal.ads.zzen
            byte[] r2 = r3.zza(r2)
            r6.<init>((byte[]) r2)
            int r2 = r6.zza()
            com.google.android.gms.internal.ads.zzafb[] r3 = r0.zzJ
            int r7 = r3.length
            r10 = 0
        L_0x04a2:
            if (r10 >= r7) goto L_0x04b0
            r11 = r3[r10]
            r12 = 0
            r6.zzL(r12)
            r11.zzr(r6, r2)
            int r10 = r10 + 1
            goto L_0x04a2
        L_0x04b0:
            int r3 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x04c5
            java.util.ArrayDeque r3 = r0.zzo
            com.google.android.gms.internal.ads.zzajb r4 = new com.google.android.gms.internal.ads.zzajb
            r5 = 1
            r4.<init>(r8, r5, r2)
            r3.addLast(r4)
            int r3 = r0.zzy
            int r3 = r3 + r2
            r0.zzy = r3
            goto L_0x04f2
        L_0x04c5:
            java.util.ArrayDeque r3 = r0.zzo
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L_0x04dc
            com.google.android.gms.internal.ads.zzajb r4 = new com.google.android.gms.internal.ads.zzajb
            r5 = 0
            r4.<init>(r13, r5, r2)
            r3.addLast(r4)
            int r3 = r0.zzy
            int r3 = r3 + r2
            r0.zzy = r3
            goto L_0x04f2
        L_0x04dc:
            com.google.android.gms.internal.ads.zzafb[] r3 = r0.zzJ
            int r4 = r3.length
            r5 = 0
        L_0x04e0:
            if (r5 >= r4) goto L_0x04f2
            r6 = r3[r5]
            r11 = 0
            r12 = 0
            r9 = 1
            r7 = r13
            r10 = r2
            r6.zzt(r7, r9, r10, r11, r12)
            int r5 = r5 + 1
            goto L_0x04e0
        L_0x04ef:
            r1.zzk(r2)
        L_0x04f2:
            long r2 = r28.zzf()
            r0.zzm(r2)
            goto L_0x0004
        L_0x04fb:
            int r2 = r0.zzv
            r9 = 0
            r11 = -1
            if (r2 != 0) goto L_0x0545
            com.google.android.gms.internal.ads.zzen r2 = r0.zzm
            byte[] r3 = r2.zzN()
            r5 = 1
            r7 = 0
            boolean r3 = r1.zzn(r3, r7, r8, r5)
            if (r3 != 0) goto L_0x0530
            long r1 = r0.zzM
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 == 0) goto L_0x0529
            r3 = r29
            r3.zza = r9
            r0.zzM = r11
            com.google.android.gms.internal.ads.zzady r1 = r0.zzI
            com.google.android.gms.internal.ads.zzadj r2 = r0.zzq
            com.google.android.gms.internal.ads.zzadi r2 = r2.zza()
            r1.zzP(r2)
            return r5
        L_0x0529:
            com.google.android.gms.internal.ads.zzfz r1 = r0.zzp
            r1.zzd()
            r1 = -1
            return r1
        L_0x0530:
            r3 = r29
            r0.zzv = r8
            r5 = 0
            r2.zzL(r5)
            long r13 = r2.zzu()
            r0.zzu = r13
            int r2 = r2.zzg()
            r0.zzt = r2
            goto L_0x0547
        L_0x0545:
            r3 = r29
        L_0x0547:
            long r13 = r0.zzu
            r19 = 1
            int r2 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r2 != 0) goto L_0x0564
            com.google.android.gms.internal.ads.zzen r2 = r0.zzm
            byte[] r5 = r2.zzN()
            r1.zzi(r5, r8, r8)
            int r5 = r0.zzv
            int r5 = r5 + r8
            r0.zzv = r5
            long r9 = r2.zzw()
            r0.zzu = r9
            goto L_0x0591
        L_0x0564:
            int r2 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x0591
            long r9 = r28.zzd()
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x0582
            java.util.ArrayDeque r2 = r0.zzn
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L_0x0581
            java.lang.Object r2 = r2.peek()
            com.google.android.gms.internal.ads.zzfc r2 = (com.google.android.gms.internal.ads.zzfc) r2
            long r9 = r2.zza
            goto L_0x0582
        L_0x0581:
            r9 = r11
        L_0x0582:
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 == 0) goto L_0x0591
            long r13 = r28.zzf()
            long r9 = r9 - r13
            int r2 = r0.zzv
            long r13 = (long) r2
            long r9 = r9 + r13
            r0.zzu = r9
        L_0x0591:
            long r9 = r0.zzu
            int r2 = r0.zzv
            long r13 = (long) r2
            int r2 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x0765
            long r4 = r0.zzM
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 == 0) goto L_0x05ea
            int r2 = r0.zzt
            if (r2 != r6) goto L_0x05df
            com.google.android.gms.internal.ads.zzen r2 = r0.zzk
            int r4 = (int) r9
            r2.zzI(r4)
            com.google.android.gms.internal.ads.zzen r4 = r0.zzm
            byte[] r4 = r4.zzN()
            byte[] r5 = r2.zzN()
            r7 = 0
            java.lang.System.arraycopy(r4, r7, r5, r7, r8)
            byte[] r4 = r2.zzN()
            long r9 = r0.zzu
            int r5 = r0.zzv
            long r11 = (long) r5
            long r9 = r9 - r11
            int r5 = (int) r9
            r1.zzi(r4, r8, r5)
            com.google.android.gms.internal.ads.zzfd r4 = new com.google.android.gms.internal.ads.zzfd
            r4.<init>(r6, r2)
            com.google.android.gms.internal.ads.zzen r2 = r4.zza
            long r4 = r28.zze()
            android.util.Pair r2 = zzh(r2, r4)
            com.google.android.gms.internal.ads.zzadj r4 = r0.zzq
            java.lang.Object r2 = r2.second
            com.google.android.gms.internal.ads.zzadi r2 = (com.google.android.gms.internal.ads.zzadi) r2
            r4.zzb(r2)
            goto L_0x05e5
        L_0x05df:
            long r9 = r9 - r13
            int r2 = (int) r9
            r4 = 1
            r1.zzo(r2, r4)
        L_0x05e5:
            r27.zzk()
            goto L_0x0004
        L_0x05ea:
            long r4 = r28.zzf()
            long r4 = r4 - r13
            int r7 = r0.zzt
            r9 = 1835295092(0x6d646174, float:4.4175247E27)
            r10 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r7 == r10) goto L_0x05fb
            if (r7 != r9) goto L_0x060e
        L_0x05fb:
            boolean r7 = r0.zzL
            if (r7 != 0) goto L_0x060e
            com.google.android.gms.internal.ads.zzady r7 = r0.zzI
            com.google.android.gms.internal.ads.zzaet r11 = new com.google.android.gms.internal.ads.zzaet
            long r12 = r0.zzA
            r11.<init>(r12, r4)
            r7.zzP(r11)
            r7 = 1
            r0.zzL = r7
        L_0x060e:
            int r7 = r0.zzt
            if (r7 != r10) goto L_0x062a
            android.util.SparseArray r7 = r0.zzf
            int r11 = r7.size()
            r12 = 0
        L_0x0619:
            if (r12 >= r11) goto L_0x062a
            java.lang.Object r13 = r7.valueAt(r12)
            com.google.android.gms.internal.ads.zzajc r13 = (com.google.android.gms.internal.ads.zzajc) r13
            com.google.android.gms.internal.ads.zzajr r13 = r13.zzb
            r13.zzc = r4
            r13.zzb = r4
            int r12 = r12 + 1
            goto L_0x0619
        L_0x062a:
            int r7 = r0.zzt
            if (r7 != r9) goto L_0x063b
            r9 = 0
            r0.zzC = r9
            long r6 = r0.zzu
            long r4 = r4 + r6
            r0.zzx = r4
            r2 = 2
            r0.zzs = r2
            goto L_0x0004
        L_0x063b:
            r4 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r7 == r4) goto L_0x073e
            r4 = 1953653099(0x7472616b, float:7.681346E31)
            if (r7 == r4) goto L_0x073e
            r4 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r7 == r4) goto L_0x073e
            r4 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r7 == r4) goto L_0x073e
            r4 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r7 == r4) goto L_0x073e
            if (r7 == r10) goto L_0x073e
            r4 = 1953653094(0x74726166, float:7.6813435E31)
            if (r7 == r4) goto L_0x073e
            r4 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r7 == r4) goto L_0x073e
            r4 = 1701082227(0x65647473, float:6.742798E22)
            if (r7 != r4) goto L_0x0667
            goto L_0x073e
        L_0x0667:
            r4 = 1751411826(0x68646c72, float:4.3148E24)
            r9 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r7 == r4) goto L_0x0709
            r4 = 1835296868(0x6d646864, float:4.418049E27)
            if (r7 == r4) goto L_0x0709
            r4 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r7 == r4) goto L_0x0709
            if (r7 == r6) goto L_0x0709
            r4 = 1937011556(0x73747364, float:1.9367383E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1937011827(0x73747473, float:1.9367711E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1668576371(0x63747473, float:4.5093966E21)
            if (r7 == r4) goto L_0x0709
            r4 = 1937011555(0x73747363, float:1.9367382E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1937011578(0x7374737a, float:1.936741E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r7 == r4) goto L_0x0709
            r4 = 1937011571(0x73747373, float:1.9367401E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1952867444(0x74666474, float:7.3014264E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1952868452(0x74666864, float:7.301914E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1953196132(0x746b6864, float:7.46037E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1953654136(0x74726578, float:7.6818474E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1953658222(0x7472756e, float:7.683823E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1886614376(0x70737368, float:3.013775E29)
            if (r7 == r4) goto L_0x0709
            r4 = 1935763834(0x7361697a, float:1.785898E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1935763823(0x7361696f, float:1.7858967E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1936027235(0x73656e63, float:1.8177412E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1970628964(0x75756964, float:3.1109627E32)
            if (r7 == r4) goto L_0x0709
            r4 = 1935828848(0x73626770, float:1.7937577E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1936158820(0x73677064, float:1.8336489E31)
            if (r7 == r4) goto L_0x0709
            r4 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r7 == r4) goto L_0x0709
            r4 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r7 == r4) goto L_0x0709
            r2 = 1701671783(0x656d7367, float:7.0083103E22)
            if (r7 != r2) goto L_0x06f4
            goto L_0x0709
        L_0x06f4:
            long r4 = r0.zzu
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x0702
            r2 = 0
            r0.zzw = r2
            r2 = 1
            r0.zzs = r2
            goto L_0x0004
        L_0x0702:
            java.lang.String r1 = "Skipping atom with length > 2147483647 (unsupported)."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zzc(r1)
            throw r1
        L_0x0709:
            int r2 = r0.zzv
            if (r2 != r8) goto L_0x0737
            long r4 = r0.zzu
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x0730
            com.google.android.gms.internal.ads.zzen r2 = new com.google.android.gms.internal.ads.zzen
            long r4 = r0.zzu
            int r4 = (int) r4
            r2.<init>((int) r4)
            com.google.android.gms.internal.ads.zzen r4 = r0.zzm
            byte[] r4 = r4.zzN()
            byte[] r5 = r2.zzN()
            r6 = 0
            java.lang.System.arraycopy(r4, r6, r5, r6, r8)
            r0.zzw = r2
            r2 = 1
            r0.zzs = r2
            goto L_0x0004
        L_0x0730:
            java.lang.String r1 = "Leaf atom with length > 2147483647 (unsupported)."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zzc(r1)
            throw r1
        L_0x0737:
            java.lang.String r1 = "Leaf atom defines extended atom size (unsupported)."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zzc(r1)
            throw r1
        L_0x073e:
            long r4 = r28.zzf()
            long r8 = r0.zzu
            long r4 = r4 + r8
            java.util.ArrayDeque r2 = r0.zzn
            com.google.android.gms.internal.ads.zzfc r6 = new com.google.android.gms.internal.ads.zzfc
            r8 = -8
            long r4 = r4 + r8
            r6.<init>(r7, r4)
            r2.push(r6)
            long r6 = r0.zzu
            int r2 = r0.zzv
            long r8 = (long) r2
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 != 0) goto L_0x0760
            r0.zzm(r4)
            goto L_0x0004
        L_0x0760:
            r27.zzk()
            goto L_0x0004
        L_0x0765:
            java.lang.String r1 = "Atom size less than header length (unsupported)."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zzc(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
    }

    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return this.zzr;
    }

    public final void zze(zzady zzady) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzady = new zzaku(zzady, this.zzc);
        }
        this.zzI = zzady;
        zzk();
        zzafb[] zzafbArr = new zzafb[2];
        this.zzJ = zzafbArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzafbArr[0] = this.zzI.zzw(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzafb[] zzafbArr2 = (zzafb[]) zzex.zzQ(this.zzJ, i);
        this.zzJ = zzafbArr2;
        for (zzafb zzm2 : zzafbArr2) {
            zzm2.zzm(zzb);
        }
        List list = this.zze;
        this.zzK = new zzafb[list.size()];
        while (i4 < this.zzK.length) {
            zzafb zzw2 = this.zzI.zzw(i3, 3);
            zzw2.zzm((zzz) list.get(i4));
            this.zzK[i4] = zzw2;
            i4++;
            i3++;
        }
    }

    public final void zzf(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzajc) sparseArray.valueAt(i)).zzi();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzc();
        this.zzz = j2;
        this.zzn.clear();
        zzk();
    }

    public final boolean zzi(zzadw zzadw) throws IOException {
        zzaey zza2 = zzajo.zza(zzadw);
        this.zzr = zza2 != null ? zzfyq.zzo(zza2) : zzfyq.zzn();
        return zza2 == null;
    }

    public zzajd(zzakr zzakr, int i, @Nullable zzeu zzeu, @Nullable zzajp zzajp, List list, @Nullable zzafb zzafb) {
        this.zzc = zzakr;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzags();
        this.zzm = new zzen(16);
        this.zzg = new zzen(zzfv.zza);
        this.zzh = new zzen(6);
        this.zzi = new zzen();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzen(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzfyq.zzn();
        this.zzA = C.TIME_UNSET;
        this.zzz = C.TIME_UNSET;
        this.zzB = C.TIME_UNSET;
        this.zzI = zzady.zza;
        this.zzJ = new zzafb[0];
        this.zzK = new zzafb[0];
        this.zzp = new zzfz(new zzaja(this));
        this.zzq = new zzadj();
        this.zzM = -1;
    }
}
