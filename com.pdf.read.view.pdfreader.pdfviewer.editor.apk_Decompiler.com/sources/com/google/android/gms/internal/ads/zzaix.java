package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzaix {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);

    static {
        String str = zzex.zza;
    }

    public static int zza(int i) {
        return (i >> 24) & 255;
    }

    @Nullable
    public static zzav zzb(zzfc zzfc) {
        zzfa zzfa;
        zzfd zzb2 = zzfc.zzb(1751411826);
        zzfd zzb3 = zzfc.zzb(1801812339);
        zzfd zzb4 = zzfc.zzb(1768715124);
        if (!(zzb2 == null || zzb3 == null || zzb4 == null || zzi(zzb2.zza) != 1835299937)) {
            zzen zzen = zzb3.zza;
            zzen.zzL(12);
            int zzg = zzen.zzg();
            String[] strArr = new String[zzg];
            for (int i = 0; i < zzg; i++) {
                int zzg2 = zzen.zzg();
                zzen.zzM(4);
                strArr[i] = zzen.zzB(zzg2 - 8, StandardCharsets.UTF_8);
            }
            zzen zzen2 = zzb4.zza;
            zzen2.zzL(8);
            ArrayList arrayList = new ArrayList();
            while (zzen2.zza() > 8) {
                int zzg3 = zzen2.zzg() + zzen2.zzc();
                int zzg4 = zzen2.zzg() - 1;
                if (zzg4 < 0 || zzg4 >= zzg) {
                    C3038OoooO.OooOOo(zzg4, "Skipped metadata with unknown key index: ", "BoxParsers");
                } else {
                    String str = strArr[zzg4];
                    while (true) {
                        int zzc = zzen2.zzc();
                        if (zzc >= zzg3) {
                            zzfa = null;
                            break;
                        }
                        int zzg5 = zzen2.zzg();
                        if (zzen2.zzg() == 1684108385) {
                            int zzg6 = zzen2.zzg();
                            int zzg7 = zzen2.zzg();
                            int i2 = zzg5 - 16;
                            byte[] bArr = new byte[i2];
                            zzen2.zzH(bArr, 0, i2);
                            zzfa = new zzfa(str, bArr, zzg7, zzg6);
                            break;
                        }
                        zzen2.zzL(zzc + zzg5);
                    }
                    if (zzfa != null) {
                        arrayList.add(zzfa);
                    }
                }
                zzen2.zzL(zzg3);
            }
            if (!arrayList.isEmpty()) {
                return new zzav(arrayList);
            }
        }
        return null;
    }

    public static zzav zzc(zzfd zzfd) {
        int i;
        zzen zzen = zzfd.zza;
        zzen.zzL(8);
        zzav zzav = new zzav(C.TIME_UNSET, new zzau[0]);
        while (zzen.zza() >= 8) {
            int zzc = zzen.zzc();
            int zzg = zzen.zzg() + zzc;
            int zzg2 = zzen.zzg();
            zzav zzav2 = null;
            if (zzg2 == 1835365473) {
                zzen.zzL(zzc);
                zzen.zzM(8);
                zzg(zzen);
                while (true) {
                    if (zzen.zzc() >= zzg) {
                        break;
                    }
                    int zzc2 = zzen.zzc();
                    int zzg3 = zzen.zzg() + zzc2;
                    if (zzen.zzg() == 1768715124) {
                        zzen.zzL(zzc2);
                        zzen.zzM(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzen.zzc() < zzg3) {
                            zzau zza2 = zzajf.zza(zzen);
                            if (zza2 != null) {
                                arrayList.add(zza2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzav2 = new zzav(arrayList);
                        }
                    } else {
                        zzen.zzL(zzg3);
                    }
                }
                zzav = zzav.zzd(zzav2);
            } else if (zzg2 == 1936553057) {
                zzen.zzL(zzc);
                zzen.zzM(12);
                while (true) {
                    if (zzen.zzc() >= zzg) {
                        break;
                    }
                    int zzc3 = zzen.zzc();
                    int zzg4 = zzen.zzg();
                    if (zzen.zzg() != 1935766900) {
                        zzen.zzL(zzc3 + zzg4);
                    } else if (zzg4 >= 16) {
                        zzen.zzM(4);
                        int i2 = -1;
                        int i3 = 0;
                        for (int i4 = 0; i4 < 2; i4++) {
                            int zzm = zzen.zzm();
                            int zzm2 = zzen.zzm();
                            if (zzm == 0) {
                                i2 = zzm2;
                            } else if (zzm == 1) {
                                i3 = zzm2;
                            }
                        }
                        if (i2 == 12) {
                            i = PsExtractor.VIDEO_STREAM_MASK;
                        } else if (i2 == 13) {
                            i = R.styleable.AppCompatTheme_windowNoTitle;
                        } else {
                            if (i2 == 21 && zzen.zza() >= 8 && zzen.zzc() + 8 <= zzg) {
                                int zzg5 = zzen.zzg();
                                int zzg6 = zzen.zzg();
                                if (zzg5 >= 12 && zzg6 == 1936877170) {
                                    i = zzen.zzn();
                                }
                            }
                            i = -2147483647;
                        }
                        if (i != -2147483647) {
                            zzav2 = new zzav(C.TIME_UNSET, new zzahp((float) i, i3));
                        }
                    }
                }
                zzav = zzav.zzd(zzav2);
            } else if (zzg2 == -1451722374) {
                zzav = zzav.zzd(zzm(zzen));
            }
            zzen.zzL(zzg);
        }
        return zzav;
    }

    public static zzfh zzd(zzen zzen) {
        long zzt;
        long zzt2;
        zzen.zzL(8);
        if (zza(zzen.zzg()) == 0) {
            zzt = zzen.zzu();
            zzt2 = zzen.zzu();
        } else {
            zzt = zzen.zzt();
            zzt2 = zzen.zzt();
        }
        return new zzfh(zzt, zzt2, zzen.zzu());
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x02c3 A[LOOP:7: B:107:0x02c3->B:111:0x02cd, LOOP_START, PHI: r24 
      PHI: (r24v10 int) = (r24v9 int), (r24v11 int) binds: [B:106:0x02c1, B:111:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x02d7  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x032d  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0361  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0364  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0385  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x03c2  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03d5  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x0547  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x02b6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzajs zze(com.google.android.gms.internal.ads.zzajp r41, com.google.android.gms.internal.ads.zzfc r42, com.google.android.gms.internal.ads.zzaej r43) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r1 = r41
            r0 = r42
            r2 = r43
            r3 = -1
            r5 = 1937011578(0x7374737a, float:1.936741E31)
            com.google.android.gms.internal.ads.zzfd r5 = r0.zzb(r5)
            if (r5 == 0) goto L_0x0018
            com.google.android.gms.internal.ads.zzz r7 = r1.zzg
            com.google.android.gms.internal.ads.zzait r8 = new com.google.android.gms.internal.ads.zzait
            r8.<init>(r5, r7)
            goto L_0x0026
        L_0x0018:
            r5 = 1937013298(0x73747a32, float:1.9369489E31)
            com.google.android.gms.internal.ads.zzfd r5 = r0.zzb(r5)
            if (r5 == 0) goto L_0x06eb
            com.google.android.gms.internal.ads.zzaiu r8 = new com.google.android.gms.internal.ads.zzaiu
            r8.<init>(r5)
        L_0x0026:
            int r5 = r8.zzb()
            r7 = 0
            if (r5 != 0) goto L_0x0041
            com.google.android.gms.internal.ads.zzajs r9 = new com.google.android.gms.internal.ads.zzajs
            long[] r2 = new long[r7]
            int[] r3 = new int[r7]
            long[] r5 = new long[r7]
            int[] r6 = new int[r7]
            r7 = 0
            r4 = 0
            r0 = r9
            r1 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x0041:
            int r9 = r1.zzb
            r10 = 2
            r11 = 0
            if (r9 != r10) goto L_0x0066
            long r13 = r1.zzf
            int r9 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r9 <= 0) goto L_0x0066
            float r9 = (float) r5
            float r13 = (float) r13
            com.google.android.gms.internal.ads.zzz r14 = r1.zzg
            com.google.android.gms.internal.ads.zzx r14 = r14.zzb()
            r15 = 1232348160(0x49742400, float:1000000.0)
            float r13 = r13 / r15
            float r9 = r9 / r13
            r14.zzO(r9)
            com.google.android.gms.internal.ads.zzz r9 = r14.zzan()
            com.google.android.gms.internal.ads.zzajp r1 = r1.zza(r9)
        L_0x0066:
            r9 = 1937007471(0x7374636f, float:1.9362445E31)
            com.google.android.gms.internal.ads.zzfd r9 = r0.zzb(r9)
            if (r9 != 0) goto L_0x007b
            r9 = 1668232756(0x636f3634, float:4.4126776E21)
            com.google.android.gms.internal.ads.zzfd r9 = r0.zzb(r9)
            r9.getClass()
            r13 = 1
            goto L_0x007c
        L_0x007b:
            r13 = r7
        L_0x007c:
            r14 = 1937011555(0x73747363, float:1.9367382E31)
            com.google.android.gms.internal.ads.zzfd r14 = r0.zzb(r14)
            r14.getClass()
            com.google.android.gms.internal.ads.zzen r14 = r14.zza
            r15 = 1937011827(0x73747473, float:1.9367711E31)
            com.google.android.gms.internal.ads.zzfd r15 = r0.zzb(r15)
            r15.getClass()
            com.google.android.gms.internal.ads.zzen r15 = r15.zza
            r6 = 1937011571(0x73747373, float:1.9367401E31)
            com.google.android.gms.internal.ads.zzfd r6 = r0.zzb(r6)
            if (r6 == 0) goto L_0x00a0
            com.google.android.gms.internal.ads.zzen r6 = r6.zza
            goto L_0x00a1
        L_0x00a0:
            r6 = 0
        L_0x00a1:
            r7 = 1668576371(0x63747473, float:4.5093966E21)
            com.google.android.gms.internal.ads.zzfd r0 = r0.zzb(r7)
            if (r0 == 0) goto L_0x00ad
            com.google.android.gms.internal.ads.zzen r0 = r0.zza
            goto L_0x00ae
        L_0x00ad:
            r0 = 0
        L_0x00ae:
            com.google.android.gms.internal.ads.zzen r7 = r9.zza
            com.google.android.gms.internal.ads.zzaim r9 = new com.google.android.gms.internal.ads.zzaim
            r9.<init>(r14, r7, r13)
            r7 = 12
            r15.zzL(r7)
            int r13 = r15.zzp()
            int r13 = r13 + r3
            int r14 = r15.zzp()
            int r10 = r15.zzp()
            if (r0 == 0) goto L_0x00d1
            r0.zzL(r7)
            int r19 = r0.zzp()
            goto L_0x00d3
        L_0x00d1:
            r19 = 0
        L_0x00d3:
            if (r6 == 0) goto L_0x00e9
            r6.zzL(r7)
            int r7 = r6.zzp()
            if (r7 <= 0) goto L_0x00e5
            int r16 = r6.zzp()
            int r16 = r16 + -1
            goto L_0x00ec
        L_0x00e5:
            r16 = r3
            r6 = 0
            goto L_0x00ec
        L_0x00e9:
            r16 = r3
            r7 = 0
        L_0x00ec:
            int r11 = r8.zza()
            com.google.android.gms.internal.ads.zzz r12 = r1.zzg
            if (r11 == r3) goto L_0x010f
            java.lang.String r4 = r12.zzo
            java.lang.String r3 = "audio/raw"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0113
            java.lang.String r3 = "audio/g711-mlaw"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0113
            java.lang.String r3 = "audio/g711-alaw"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x010f
            goto L_0x0113
        L_0x010f:
            r41 = r12
            goto L_0x01bd
        L_0x0113:
            if (r13 != 0) goto L_0x010f
            if (r19 != 0) goto L_0x01ba
            if (r7 != 0) goto L_0x01ba
            int r0 = r9.zza
            long[] r3 = new long[r0]
            int[] r4 = new int[r0]
        L_0x011f:
            boolean r6 = r9.zza()
            if (r6 == 0) goto L_0x0130
            int r6 = r9.zzb
            long r7 = r9.zzd
            r3[r6] = r7
            int r7 = r9.zzc
            r4[r6] = r7
            goto L_0x011f
        L_0x0130:
            long r6 = (long) r10
            r8 = 8192(0x2000, float:1.14794E-41)
            int r8 = r8 / r11
            r9 = 0
            r10 = 0
        L_0x0136:
            if (r9 >= r0) goto L_0x0144
            r13 = r4[r9]
            java.lang.String r14 = com.google.android.gms.internal.ads.zzex.zza
            int r13 = r13 + r8
            r14 = -1
            int r13 = r13 + r14
            int r13 = r13 / r8
            int r10 = r10 + r13
            r13 = 1
            int r9 = r9 + r13
            goto L_0x0136
        L_0x0144:
            long[] r9 = new long[r10]
            int[] r13 = new int[r10]
            long[] r14 = new long[r10]
            int[] r10 = new int[r10]
            r41 = r12
            r2 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r19 = 0
        L_0x0155:
            if (r15 >= r0) goto L_0x01ad
            r22 = r4[r15]
            r23 = r3[r15]
            r39 = r19
            r19 = r0
            r0 = r16
            r16 = r39
            r40 = r22
            r22 = r3
            r3 = r40
        L_0x0169:
            if (r3 <= 0) goto L_0x0198
            int r25 = java.lang.Math.min(r8, r3)
            r9[r16] = r23
            r42 = r4
            int r4 = r11 * r25
            r13[r16] = r4
            int r12 = r12 + r4
            int r0 = java.lang.Math.max(r0, r4)
            r4 = r8
            r26 = r9
            long r8 = (long) r2
            long r8 = r8 * r6
            r14[r16] = r8
            r8 = 1
            r10[r16] = r8
            r9 = r13[r16]
            long r8 = (long) r9
            long r23 = r23 + r8
            int r2 = r2 + r25
            int r3 = r3 - r25
            r8 = 1
            int r16 = r16 + 1
            r8 = r4
            r9 = r26
            r4 = r42
            goto L_0x0169
        L_0x0198:
            r42 = r4
            r4 = r8
            r26 = r9
            r8 = 1
            int r15 = r15 + r8
            r8 = r4
            r3 = r22
            r4 = r42
            r39 = r16
            r16 = r0
            r0 = r19
            r19 = r39
            goto L_0x0155
        L_0x01ad:
            r26 = r9
            long r2 = (long) r2
            long r6 = r6 * r2
            long r2 = (long) r12
            r15 = r1
            r22 = r6
            r1 = r10
            r0 = r26
            goto L_0x037a
        L_0x01ba:
            r41 = r12
            r13 = 0
        L_0x01bd:
            long[] r2 = new long[r5]
            int[] r3 = new int[r5]
            long[] r4 = new long[r5]
            int[] r11 = new int[r5]
            r31 = r1
            r22 = r13
            r24 = r19
            r42 = 0
            r12 = 0
            r13 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r19 = r14
            r14 = 0
            r39 = r16
            r16 = r7
            r7 = r39
        L_0x01e0:
            java.lang.String r1 = "BoxParsers"
            if (r12 >= r5) goto L_0x02b6
            r32 = r25
            r26 = 1
            r25 = r42
        L_0x01ea:
            if (r25 != 0) goto L_0x020f
            boolean r26 = r9.zza()
            if (r26 == 0) goto L_0x0207
            r35 = r14
            r34 = r15
            long r14 = r9.zzd
            r36 = r5
            int r5 = r9.zzc
            r25 = r5
            r32 = r14
            r15 = r34
            r14 = r35
            r5 = r36
            goto L_0x01ea
        L_0x0207:
            r36 = r5
            r35 = r14
            r34 = r15
            r5 = 0
            goto L_0x0217
        L_0x020f:
            r36 = r5
            r35 = r14
            r34 = r15
            r5 = r25
        L_0x0217:
            if (r26 != 0) goto L_0x0236
            java.lang.String r5 = "Unexpected end of chunk data"
            com.google.android.gms.internal.ads.zzea.zzf(r1, r5)
            long[] r2 = java.util.Arrays.copyOf(r2, r12)
            int[] r3 = java.util.Arrays.copyOf(r3, r12)
            long[] r4 = java.util.Arrays.copyOf(r4, r12)
            int[] r5 = java.util.Arrays.copyOf(r11, r12)
            r9 = r2
            r14 = r4
            r10 = r5
            r5 = r12
            r2 = r35
            goto L_0x02be
        L_0x0236:
            r14 = r35
            if (r0 != 0) goto L_0x023b
            goto L_0x0252
        L_0x023b:
            if (r23 != 0) goto L_0x024f
            if (r24 <= 0) goto L_0x024b
            r1 = -1
            int r24 = r24 + -1
            int r23 = r0.zzp()
            int r14 = r0.zzg()
            goto L_0x023b
        L_0x024b:
            r1 = -1
            r23 = 0
            goto L_0x0250
        L_0x024f:
            r1 = -1
        L_0x0250:
            int r23 = r23 + -1
        L_0x0252:
            r2[r12] = r32
            int r1 = r8.zzc()
            r3[r12] = r1
            r15 = r8
            r25 = r9
            long r8 = (long) r1
            long r29 = r29 + r8
            if (r1 <= r13) goto L_0x0263
            r13 = r1
        L_0x0263:
            long r8 = (long) r14
            long r8 = r27 + r8
            r4[r12] = r8
            if (r6 != 0) goto L_0x026c
            r1 = 1
            goto L_0x026d
        L_0x026c:
            r1 = 0
        L_0x026d:
            r11[r12] = r1
            if (r12 != r7) goto L_0x0282
            r1 = 1
            r11[r12] = r1
            r1 = -1
            int r16 = r16 + -1
            if (r16 <= 0) goto L_0x0283
            r6.getClass()
            int r7 = r6.zzp()
            int r7 = r7 + r1
            goto L_0x0283
        L_0x0282:
            r1 = -1
        L_0x0283:
            long r8 = (long) r10
            long r27 = r27 + r8
            int r8 = r19 + -1
            if (r8 != 0) goto L_0x029d
            if (r22 <= 0) goto L_0x029a
            int r8 = r34.zzp()
            int r9 = r34.zzg()
            int r22 = r22 + -1
            r19 = r8
            r10 = r9
            goto L_0x029f
        L_0x029a:
            r19 = 0
            goto L_0x029f
        L_0x029d:
            r19 = r8
        L_0x029f:
            r8 = r3[r12]
            long r8 = (long) r8
            long r8 = r32 + r8
            int r5 = r5 + r1
            r1 = 1
            int r12 = r12 + r1
            r42 = r5
            r5 = r36
            r39 = r8
            r8 = r15
            r9 = r25
            r15 = r34
            r25 = r39
            goto L_0x01e0
        L_0x02b6:
            r36 = r5
            r25 = r42
            r9 = r2
            r10 = r11
            r2 = r14
            r14 = r4
        L_0x02be:
            long r6 = (long) r2
            long r6 = r27 + r6
            if (r0 == 0) goto L_0x02d4
        L_0x02c3:
            if (r24 <= 0) goto L_0x02d4
            int r2 = r0.zzp()
            if (r2 == 0) goto L_0x02cd
            r0 = 0
            goto L_0x02d5
        L_0x02cd:
            r0.zzg()
            r2 = -1
            int r24 = r24 + -1
            goto L_0x02c3
        L_0x02d4:
            r0 = 1
        L_0x02d5:
            if (r16 != 0) goto L_0x032d
            if (r19 != 0) goto L_0x031e
            if (r25 != 0) goto L_0x0310
            if (r22 != 0) goto L_0x0303
            if (r23 != 0) goto L_0x02f7
            if (r0 != 0) goto L_0x02ed
            r42 = r3
            r15 = r31
            r0 = 0
            r2 = 0
            r4 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            goto L_0x033c
        L_0x02ed:
            r42 = r3
            r16 = r5
            r22 = r6
            r15 = r31
            goto L_0x0370
        L_0x02f7:
            r12 = r0
            r42 = r3
            r11 = r23
            r15 = r31
            r0 = 0
            r2 = 0
            r4 = 0
            r8 = 0
            goto L_0x033c
        L_0x0303:
            r12 = r0
            r42 = r3
            r8 = r22
            r11 = r23
            r15 = r31
            r0 = 0
            r2 = 0
            r4 = 0
            goto L_0x033c
        L_0x0310:
            r12 = r0
            r42 = r3
            r8 = r22
            r11 = r23
            r4 = r25
            r15 = r31
            r0 = 0
            r2 = 0
            goto L_0x033c
        L_0x031e:
            r12 = r0
            r42 = r3
            r2 = r19
            r8 = r22
            r11 = r23
            r4 = r25
            r15 = r31
            r0 = 0
            goto L_0x033c
        L_0x032d:
            r12 = r0
            r42 = r3
            r0 = r16
            r2 = r19
            r8 = r22
            r11 = r23
            r4 = r25
            r15 = r31
        L_0x033c:
            int r3 = r15.zza
            r16 = r5
            java.lang.String r5 = "Inconsistent stbl box for track "
            r22 = r6
            java.lang.String r6 = ": remainingSynchronizationSamples "
            java.lang.String r7 = ", remainingSamplesAtTimestampDelta "
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r3, r0, r5, r6, r7)
            java.lang.String r3 = ", remainingSamplesInChunk "
            java.lang.String r5 = ", remainingTimestampDeltaChanges "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r0, r2, r3, r4, r5)
            r0.append(r8)
            java.lang.String r2 = ", remainingSamplesAtTimestampOffset "
            r0.append(r2)
            r0.append(r11)
            r2 = 1
            if (r2 == r12) goto L_0x0364
            java.lang.String r2 = ", ctts invalid"
            goto L_0x0366
        L_0x0364:
            java.lang.String r2 = ""
        L_0x0366:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r1, r0)
        L_0x0370:
            r0 = r9
            r1 = r10
            r5 = r16
            r2 = r29
            r16 = r13
            r13 = r42
        L_0x037a:
            long r10 = r15.zzf
            r6 = 0
            int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            r24 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r4 <= 0) goto L_0x03ac
            r6 = 8
            long r6 = r6 * r2
            r8 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r12 = java.math.RoundingMode.HALF_DOWN
            long r2 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r6 = 0
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x03ac
            int r4 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r4 >= 0) goto L_0x03ac
            com.google.android.gms.internal.ads.zzx r4 = r41.zzb()
            int r2 = (int) r2
            r4.zzC(r2)
            com.google.android.gms.internal.ads.zzz r2 = r4.zzan()
            com.google.android.gms.internal.ads.zzajp r2 = r15.zza(r2)
            r15 = r2
        L_0x03ac:
            long r2 = r15.zzc
            java.math.RoundingMode r4 = java.math.RoundingMode.DOWN
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r6 = r22
            r10 = r2
            r12 = r4
            long r26 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            long[] r12 = r15.zzi
            r10 = 1000000(0xf4240, double:4.940656E-318)
            if (r12 != 0) goto L_0x03d5
            com.google.android.gms.internal.ads.zzex.zzG(r14, r10, r2)
            com.google.android.gms.internal.ads.zzajs r2 = new com.google.android.gms.internal.ads.zzajs
            r6 = r2
            r7 = r15
            r8 = r0
            r9 = r13
            r10 = r16
            r11 = r14
            r12 = r1
            r13 = r26
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x03d5:
            int r6 = r12.length
            r7 = 1
            if (r6 != r7) goto L_0x0497
            int r6 = r15.zzb
            if (r6 != r7) goto L_0x048f
            int r8 = r14.length
            r6 = 2
            if (r8 < r6) goto L_0x048f
            long[] r6 = r15.zzj
            r6.getClass()
            r9 = 0
            r26 = r6[r9]
            r6 = r12[r9]
            r41 = r0
            r42 = r1
            long r0 = r15.zzd
            r19 = r5
            r17 = r8
            r5 = r9
            r8 = r2
            r10 = r0
            r38 = r12
            r12 = r4
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            long r28 = r26 + r6
            r6 = -1
            int r8 = r17 + -1
            r6 = 4
            int r6 = java.lang.Math.min(r6, r8)
            int r6 = java.lang.Math.max(r5, r6)
            int r7 = r17 + -4
            int r7 = java.lang.Math.min(r7, r8)
            int r7 = java.lang.Math.max(r5, r7)
            r8 = r14[r5]
            int r5 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
            if (r5 > 0) goto L_0x0452
            r5 = r14[r6]
            int r5 = (r26 > r5 ? 1 : (r26 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0452
            r5 = r14[r7]
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 >= 0) goto L_0x0452
            int r5 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r5 > 0) goto L_0x0452
            long r6 = r26 - r8
            com.google.android.gms.internal.ads.zzz r5 = r15.zzg
            int r5 = r5.zzH
            long r10 = (long) r5
            r8 = r10
            r26 = r10
            r10 = r2
            r12 = r4
            long r30 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            long r6 = r22 - r28
            r8 = r26
            long r5 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r7 = 0
            int r9 = (r30 > r7 ? 1 : (r30 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0457
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x0452
            r7 = 0
            goto L_0x0459
        L_0x0452:
            r5 = r38
        L_0x0454:
            r0 = 1
            r6 = 1
            goto L_0x049f
        L_0x0457:
            r7 = r30
        L_0x0459:
            int r9 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            if (r9 > 0) goto L_0x0452
            int r9 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r9 <= 0) goto L_0x0462
            goto L_0x0452
        L_0x0462:
            int r7 = (int) r7
            r8 = r43
            r8.zza = r7
            int r5 = (int) r5
            r8.zzb = r5
            r5 = 1000000(0xf4240, double:4.940656E-318)
            com.google.android.gms.internal.ads.zzex.zzG(r14, r5, r2)
            r5 = r38
            r2 = 0
            r6 = r5[r2]
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r10 = r0
            r12 = r4
            long r0 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            com.google.android.gms.internal.ads.zzajs r2 = new com.google.android.gms.internal.ads.zzajs
            r6 = r2
            r7 = r15
            r8 = r41
            r9 = r13
            r10 = r16
            r11 = r14
            r12 = r42
            r13 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x048f:
            r41 = r0
            r42 = r1
            r19 = r5
            r5 = r12
            goto L_0x0454
        L_0x0497:
            r41 = r0
            r42 = r1
            r19 = r5
            r5 = r12
            r0 = r7
        L_0x049f:
            if (r6 != r0) goto L_0x04e4
            r0 = 0
            r7 = r5[r0]
            r9 = 0
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 != 0) goto L_0x04e4
            long[] r1 = r15.zzj
            r1.getClass()
            r4 = r1[r0]
            r0 = 0
        L_0x04b2:
            int r1 = r14.length
            if (r0 >= r1) goto L_0x04c7
            r6 = r14[r0]
            long r6 = r6 - r4
            r8 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r12 = java.math.RoundingMode.DOWN
            r10 = r2
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r14[r0] = r6
            r1 = 1
            int r0 = r0 + r1
            goto L_0x04b2
        L_0x04c7:
            long r6 = r22 - r4
            r8 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r12 = java.math.RoundingMode.DOWN
            r10 = r2
            long r0 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            com.google.android.gms.internal.ads.zzajs r2 = new com.google.android.gms.internal.ads.zzajs
            r6 = r2
            r7 = r15
            r8 = r41
            r9 = r13
            r10 = r16
            r11 = r14
            r12 = r42
            r13 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x04e4:
            int r0 = r15.zzb
            r1 = 1
            if (r0 != r1) goto L_0x04eb
            r1 = 1
            goto L_0x04ec
        L_0x04eb:
            r1 = 0
        L_0x04ec:
            long[] r4 = r15.zzj
            int[] r12 = new int[r6]
            int[] r10 = new int[r6]
            r4.getClass()
            r8 = 0
            r9 = 0
            r11 = 0
            r22 = 0
        L_0x04fa:
            int r6 = r5.length
            if (r11 >= r6) goto L_0x05aa
            r6 = r4[r11]
            r23 = -1
            int r23 = (r6 > r23 ? 1 : (r6 == r23 ? 0 : -1))
            if (r23 == 0) goto L_0x0586
            r23 = r5[r11]
            r25 = r10
            r26 = r11
            long r10 = r15.zzd
            java.math.RoundingMode r27 = java.math.RoundingMode.DOWN
            r28 = r4
            r38 = r5
            r4 = r6
            r6 = r23
            r24 = r13
            r23 = r15
            r15 = r8
            r13 = r9
            r8 = r2
            r29 = r12
            r12 = r27
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r8 = 1
            int r9 = com.google.android.gms.internal.ads.zzex.zzd(r14, r4, r8, r8)
            r29[r26] = r9
            long r6 = r6 + r4
            r4 = 0
            int r5 = com.google.android.gms.internal.ads.zzex.zza(r14, r6, r1, r4)
            r25[r26] = r5
            r5 = r29[r26]
        L_0x0536:
            r9 = r29[r26]
            if (r9 < 0) goto L_0x0545
            r10 = r42[r9]
            r10 = r10 & r8
            if (r10 != 0) goto L_0x0545
            r8 = -1
            int r9 = r9 + r8
            r29[r26] = r9
            r8 = 1
            goto L_0x0536
        L_0x0545:
            if (r9 >= 0) goto L_0x0559
            r29[r26] = r5
        L_0x0549:
            r9 = r29[r26]
            r5 = r25[r26]
            if (r9 >= r5) goto L_0x0559
            r5 = r42[r9]
            r8 = 1
            r5 = r5 & r8
            if (r5 != 0) goto L_0x0559
            int r9 = r9 + r8
            r29[r26] = r9
            goto L_0x0549
        L_0x0559:
            r5 = 2
            if (r0 != r5) goto L_0x0572
            r8 = r25[r26]
            if (r9 == r8) goto L_0x0572
        L_0x0560:
            r8 = r25[r26]
            int r9 = r14.length
            r10 = -1
            int r9 = r9 + r10
            if (r8 >= r9) goto L_0x0573
            r9 = 1
            int r8 = r8 + r9
            r11 = r14[r8]
            int r9 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r9 > 0) goto L_0x0573
            r25[r26] = r8
            goto L_0x0560
        L_0x0572:
            r10 = -1
        L_0x0573:
            r6 = r25[r26]
            r7 = r29[r26]
            int r8 = r6 - r7
            int r8 = r8 + r15
            if (r13 == r7) goto L_0x057e
            r7 = 1
            goto L_0x057f
        L_0x057e:
            r7 = r4
        L_0x057f:
            r7 = r22 | r7
            r9 = r6
            r22 = r7
        L_0x0584:
            r6 = 1
            goto L_0x059a
        L_0x0586:
            r28 = r4
            r38 = r5
            r25 = r10
            r26 = r11
            r29 = r12
            r24 = r13
            r23 = r15
            r4 = 0
            r5 = 2
            r10 = -1
            r15 = r8
            r13 = r9
            goto L_0x0584
        L_0x059a:
            int r11 = r26 + 1
            r15 = r23
            r13 = r24
            r10 = r25
            r4 = r28
            r12 = r29
            r5 = r38
            goto L_0x04fa
        L_0x05aa:
            r28 = r4
            r38 = r5
            r25 = r10
            r29 = r12
            r24 = r13
            r23 = r15
            r6 = r19
            r4 = 0
            r15 = r8
            if (r15 == r6) goto L_0x05be
            r0 = 1
            goto L_0x05bf
        L_0x05be:
            r0 = r4
        L_0x05bf:
            r0 = r22 | r0
            if (r0 == 0) goto L_0x05c6
            long[] r1 = new long[r15]
            goto L_0x05c8
        L_0x05c6:
            r1 = r41
        L_0x05c8:
            if (r0 == 0) goto L_0x05cf
            int[] r5 = new int[r15]
            r13 = r5
        L_0x05cd:
            r5 = 1
            goto L_0x05d2
        L_0x05cf:
            r13 = r24
            goto L_0x05cd
        L_0x05d2:
            if (r5 != r0) goto L_0x05d6
            r16 = r4
        L_0x05d6:
            if (r0 == 0) goto L_0x05db
            int[] r5 = new int[r15]
            goto L_0x05dd
        L_0x05db:
            r5 = r42
        L_0x05dd:
            long[] r15 = new long[r15]
            r9 = r4
            r12 = r9
            r18 = r12
            r19 = r16
            r10 = r38
            r16 = 0
        L_0x05e9:
            int r6 = r10.length
            if (r12 >= r6) goto L_0x06b0
            r21 = r28[r12]
            r6 = r29[r12]
            r11 = r25[r12]
            if (r0 == 0) goto L_0x0606
            int r7 = r11 - r6
            r8 = r41
            java.lang.System.arraycopy(r8, r6, r1, r9, r7)
            r4 = r24
            java.lang.System.arraycopy(r4, r6, r13, r9, r7)
            r8 = r42
            java.lang.System.arraycopy(r8, r6, r5, r9, r7)
            goto L_0x060a
        L_0x0606:
            r8 = r42
            r4 = r24
        L_0x060a:
            r39 = r9
            r9 = r6
            r6 = r19
            r19 = r18
            r18 = r39
        L_0x0613:
            if (r9 >= r11) goto L_0x0683
            r42 = r8
            r7 = r23
            r23 = r9
            long r8 = r7.zzd
            java.math.RoundingMode r24 = java.math.RoundingMode.DOWN
            r30 = 1000000(0xf4240, double:4.940656E-318)
            r32 = r1
            r27 = r5
            r1 = r6
            r5 = r7
            r6 = r16
            r33 = r42
            r35 = r8
            r34 = r23
            r23 = r41
            r8 = r30
            r30 = r10
            r31 = r11
            r10 = r35
            r35 = r12
            r12 = r24
            long r36 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r6 = r14[r34]
            long r6 = r6 - r21
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r10 = r2
            long r6 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L_0x0658
            r10 = 1
            r20 = 0
            goto L_0x065b
        L_0x0658:
            r10 = 1
            r20 = 1
        L_0x065b:
            r11 = r20 ^ 1
            r19 = r11 | r19
            long r36 = r36 + r6
            r15[r18] = r36
            if (r0 == 0) goto L_0x066b
            r6 = r13[r18]
            if (r6 <= r1) goto L_0x066b
            r1 = r4[r34]
        L_0x066b:
            r6 = r1
            r7 = 1
            int r18 = r18 + 1
            int r1 = r34 + 1
            r9 = r1
            r41 = r23
            r10 = r30
            r11 = r31
            r1 = r32
            r8 = r33
            r12 = r35
            r23 = r5
            r5 = r27
            goto L_0x0613
        L_0x0683:
            r32 = r1
            r27 = r5
            r1 = r6
            r33 = r8
            r30 = r10
            r35 = r12
            r5 = r23
            r7 = 1
            r8 = 0
            r23 = r41
            r10 = r30[r35]
            long r16 = r16 + r10
            int r12 = r35 + 1
            r24 = r4
            r9 = r18
            r18 = r19
            r10 = r30
            r42 = r33
            r4 = 0
            r19 = r1
            r23 = r5
            r5 = r27
            r1 = r32
            goto L_0x05e9
        L_0x06b0:
            r32 = r1
            r27 = r5
            r5 = r23
            long r10 = r5.zzd
            java.math.RoundingMode r12 = java.math.RoundingMode.DOWN
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r6 = r16
            long r0 = com.google.android.gms.internal.ads.zzex.zzu(r6, r8, r10, r12)
            if (r18 == 0) goto L_0x06d9
            com.google.android.gms.internal.ads.zzz r2 = r5.zzg
            com.google.android.gms.internal.ads.zzx r2 = r2.zzb()
            r3 = 1
            r2.zzP(r3)
            com.google.android.gms.internal.ads.zzz r2 = r2.zzan()
            com.google.android.gms.internal.ads.zzajp r2 = r5.zza(r2)
            r6 = r2
            goto L_0x06da
        L_0x06d9:
            r6 = r5
        L_0x06da:
            com.google.android.gms.internal.ads.zzajs r2 = new com.google.android.gms.internal.ads.zzajs
            r3 = r27
            r5 = r2
            r7 = r32
            r8 = r13
            r9 = r19
            r10 = r15
            r11 = r3
            r12 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r2
        L_0x06eb:
            java.lang.String r0 = "Track has no sample table size information"
            r1 = 0
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zze(com.google.android.gms.internal.ads.zzajp, com.google.android.gms.internal.ads.zzfc, com.google.android.gms.internal.ads.zzaej):com.google.android.gms.internal.ads.zzajs");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x011e, code lost:
        r7 = 10;
        r37 = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0299  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:539:0x0c70  */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x0c72  */
    /* JADX WARNING: Removed duplicated region for block: B:594:0x0e51  */
    /* JADX WARNING: Removed duplicated region for block: B:595:0x0e56  */
    /* JADX WARNING: Removed duplicated region for block: B:617:0x0f0c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:623:0x026a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:625:0x02aa A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x021b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List zzf(com.google.android.gms.internal.ads.zzfc r77, com.google.android.gms.internal.ads.zzaej r78, long r79, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r81, boolean r82, boolean r83, com.google.android.gms.internal.ads.zzfve r84) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r0 = r77
            r11 = r81
            java.lang.String r12 = "video/hevc"
            java.lang.String r13 = "video/3gpp"
            java.lang.String r14 = "application/ttml+xml"
            r3 = 1835297121(0x6d646961, float:4.4181236E27)
            r16 = 5
            r15 = 4
            r8 = 8
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r9 = 0
        L_0x0018:
            java.util.List r1 = r0.zzc
            int r10 = r1.size()
            if (r9 >= r10) goto L_0x0f14
            java.lang.Object r1 = r1.get(r9)
            r10 = r1
            com.google.android.gms.internal.ads.zzfc r10 = (com.google.android.gms.internal.ads.zzfc) r10
            int r1 = r10.zzd
            r5 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r5) goto L_0x0058
            r4 = r84
            r1 = r6
            r21 = r9
            r18 = r12
            r50 = r13
            r51 = r14
            r49 = r15
            r0 = 1
            r2 = 12
            r5 = 3
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            r10 = 0
            r12 = 2
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r23 = 1954034535(0x74783367, float:7.865797E31)
            r31 = 10
            r9 = r78
            r6 = r3
            r3 = r8
            r8 = 1937007212(0x7374626c, float:1.9362132E31)
            goto L_0x0ef8
        L_0x0058:
            r1 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.gms.internal.ads.zzfd r1 = r0.zzb(r1)
            r1.getClass()
            com.google.android.gms.internal.ads.zzfc r5 = r10.zza(r3)
            r5.getClass()
            r3 = 1751411826(0x68646c72, float:4.3148E24)
            com.google.android.gms.internal.ads.zzfd r3 = r5.zzb(r3)
            r3.getClass()
            com.google.android.gms.internal.ads.zzen r3 = r3.zza
            int r3 = zzi(r3)
            r4 = 1936684398(0x736f756e, float:1.8971874E31)
            r2 = -1
            if (r3 != r4) goto L_0x0081
            r4 = 1
            goto L_0x00a7
        L_0x0081:
            r4 = 1986618469(0x76696465, float:1.1834389E33)
            if (r3 != r4) goto L_0x0088
            r4 = 2
            goto L_0x00a7
        L_0x0088:
            r4 = 1952807028(0x74657874, float:7.272211E31)
            if (r3 == r4) goto L_0x009c
            r4 = 1935832172(0x7362746c, float:1.7941596E31)
            if (r3 == r4) goto L_0x009c
            r4 = 1937072756(0x73756274, float:1.944137E31)
            if (r3 == r4) goto L_0x009c
            r4 = 1668047728(0x636c6370, float:4.3605968E21)
            if (r3 != r4) goto L_0x009e
        L_0x009c:
            r4 = 3
            goto L_0x00a7
        L_0x009e:
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r3 != r4) goto L_0x00a6
            r4 = r16
            goto L_0x00a7
        L_0x00a6:
            r4 = r2
        L_0x00a7:
            if (r4 != r2) goto L_0x00cc
            r4 = r84
            r61 = r6
            r3 = r8
            r21 = r9
            r1 = r10
            r18 = r12
            r50 = r13
            r51 = r14
            r49 = r15
            r0 = 0
            r2 = 12
            r5 = 3
            r10 = 0
            r12 = 2
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r23 = 1954034535(0x74783367, float:7.865797E31)
            r31 = 10
            goto L_0x0eb7
        L_0x00cc:
            r3 = 1953196132(0x746b6864, float:7.46037E31)
            com.google.android.gms.internal.ads.zzfd r3 = r10.zzb(r3)
            r3.getClass()
            com.google.android.gms.internal.ads.zzen r3 = r3.zza
            r3.zzL(r8)
            int r33 = r3.zzg()
            int r33 = zza(r33)
            if (r33 != 0) goto L_0x00e6
            goto L_0x00e8
        L_0x00e6:
            r8 = 16
        L_0x00e8:
            r3.zzM(r8)
            int r36 = r3.zzg()
            r3.zzM(r15)
            int r8 = r3.zzc()
            r15 = 0
        L_0x00f7:
            if (r33 != 0) goto L_0x00fb
            r7 = 4
            goto L_0x00fd
        L_0x00fb:
            r7 = 8
        L_0x00fd:
            r42 = 0
            r50 = r13
            r51 = r14
            if (r15 >= r7) goto L_0x0132
            byte[] r7 = r3.zzN()
            int r35 = r8 + r15
            byte r7 = r7[r35]
            if (r7 == r2) goto L_0x012b
            if (r33 != 0) goto L_0x0116
            long r7 = r3.zzu()
            goto L_0x011a
        L_0x0116:
            long r7 = r3.zzw()
        L_0x011a:
            int r15 = (r7 > r42 ? 1 : (r7 == r42 ? 0 : -1))
            if (r15 != 0) goto L_0x0126
        L_0x011e:
            r7 = 10
            r37 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0136
        L_0x0126:
            r37 = r7
            r7 = 10
            goto L_0x0136
        L_0x012b:
            r7 = 1
            int r15 = r15 + r7
            r13 = r50
            r14 = r51
            goto L_0x00f7
        L_0x0132:
            r3.zzM(r7)
            goto L_0x011e
        L_0x0136:
            r3.zzM(r7)
            int r39 = r3.zzq()
            r7 = 4
            r3.zzM(r7)
            int r8 = r3.zzg()
            int r15 = r3.zzg()
            r3.zzM(r7)
            int r7 = r3.zzg()
            int r3 = r3.zzg()
            r2 = 65536(0x10000, float:9.18355E-41)
            r13 = -65536(0xffffffffffff0000, float:NaN)
            if (r8 != 0) goto L_0x0180
            if (r15 != r2) goto L_0x0169
            if (r7 == r13) goto L_0x016b
            if (r7 != r2) goto L_0x0168
            if (r3 != 0) goto L_0x0164
            r7 = 0
            goto L_0x0165
        L_0x0164:
            r7 = 1
        L_0x0165:
            r8 = r2
            r14 = 1
            goto L_0x0176
        L_0x0168:
            r15 = r2
        L_0x0169:
            r8 = 0
            goto L_0x0180
        L_0x016b:
            if (r3 != 0) goto L_0x016f
            r8 = 0
            goto L_0x0170
        L_0x016f:
            r8 = 1
        L_0x0170:
            r14 = 1
            r76 = r8
            r8 = r7
            r7 = r76
        L_0x0176:
            if (r14 == r7) goto L_0x017d
            r2 = 90
        L_0x017a:
            r40 = r2
            goto L_0x01b0
        L_0x017d:
            r15 = r2
            r7 = r8
            goto L_0x0169
        L_0x0180:
            if (r8 != 0) goto L_0x019f
            if (r15 != r13) goto L_0x0192
            if (r7 == r2) goto L_0x0194
            if (r7 != r13) goto L_0x0191
            if (r3 != 0) goto L_0x018c
            r7 = 0
            goto L_0x018d
        L_0x018c:
            r7 = 1
        L_0x018d:
            r8 = r7
            r7 = r13
        L_0x018f:
            r14 = 1
            goto L_0x019a
        L_0x0191:
            r15 = r13
        L_0x0192:
            r8 = 0
            goto L_0x019f
        L_0x0194:
            if (r3 != 0) goto L_0x0198
            r8 = 0
            goto L_0x018f
        L_0x0198:
            r8 = 1
            goto L_0x018f
        L_0x019a:
            if (r14 == r8) goto L_0x0191
            r2 = 270(0x10e, float:3.78E-43)
            goto L_0x017a
        L_0x019f:
            if (r8 == r13) goto L_0x01a7
            if (r8 != r2) goto L_0x01a4
            goto L_0x01a7
        L_0x01a4:
            r40 = 0
            goto L_0x01b0
        L_0x01a7:
            if (r15 != 0) goto L_0x01a4
            if (r7 != 0) goto L_0x01a4
            if (r3 != r13) goto L_0x01a4
            r2 = 180(0xb4, float:2.52E-43)
            goto L_0x017a
        L_0x01b0:
            com.google.android.gms.internal.ads.zzaiv r13 = new com.google.android.gms.internal.ads.zzaiv
            r35 = r13
            r35.<init>(r36, r37, r39, r40)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r79 > r2 ? 1 : (r79 == r2 ? 0 : -1))
            if (r7 != 0) goto L_0x01c7
            long r7 = r13.zzb
            r52 = r7
            goto L_0x01c9
        L_0x01c7:
            r52 = r79
        L_0x01c9:
            com.google.android.gms.internal.ads.zzen r1 = r1.zza
            com.google.android.gms.internal.ads.zzfh r1 = zzd(r1)
            long r14 = r1.zzc
            int r1 = (r52 > r2 ? 1 : (r52 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x01de
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            r39 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x01ee
        L_0x01de:
            r54 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r58 = java.math.RoundingMode.DOWN
            r56 = r14
            long r1 = com.google.android.gms.internal.ads.zzex.zzu(r52, r54, r56, r58)
            r39 = r1
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
        L_0x01ee:
            com.google.android.gms.internal.ads.zzfc r1 = r5.zza(r7)
            r1.getClass()
            r8 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.gms.internal.ads.zzfc r1 = r1.zza(r8)
            r1.getClass()
            r2 = 1835296868(0x6d646864, float:4.418049E27)
            com.google.android.gms.internal.ads.zzfd r2 = r5.zzb(r2)
            r2.getClass()
            com.google.android.gms.internal.ads.zzen r2 = r2.zza
            r5 = 8
            r2.zzL(r5)
            int r3 = r2.zzg()
            int r3 = zza(r3)
            if (r3 != 0) goto L_0x021b
            goto L_0x021d
        L_0x021b:
            r5 = 16
        L_0x021d:
            r2.zzM(r5)
            long r35 = r2.zzu()
            int r5 = r2.zzc()
            r7 = 0
        L_0x0229:
            if (r3 != 0) goto L_0x022d
            r8 = 4
            goto L_0x022f
        L_0x022d:
            r8 = 8
        L_0x022f:
            if (r7 >= r8) goto L_0x026a
            byte[] r8 = r2.zzN()
            int r37 = r5 + r7
            byte r8 = r8[r37]
            r0 = -1
            if (r8 == r0) goto L_0x0262
            if (r3 != 0) goto L_0x0245
            long r7 = r2.zzu()
        L_0x0242:
            r52 = r7
            goto L_0x024a
        L_0x0245:
            long r7 = r2.zzw()
            goto L_0x0242
        L_0x024a:
            int r3 = (r52 > r42 ? 1 : (r52 == r42 ? 0 : -1))
            if (r3 != 0) goto L_0x0254
        L_0x024e:
            r55 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x026f
        L_0x0254:
            r54 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r58 = java.math.RoundingMode.DOWN
            r56 = r35
            long r7 = com.google.android.gms.internal.ads.zzex.zzu(r52, r54, r56, r58)
            r55 = r7
            goto L_0x026f
        L_0x0262:
            r8 = 1
            int r7 = r7 + r8
            r0 = r77
            r8 = 1937007212(0x7374626c, float:1.9362132E31)
            goto L_0x0229
        L_0x026a:
            r0 = -1
            r2.zzM(r8)
            goto L_0x024e
        L_0x026f:
            int r2 = r2.zzq()
            r3 = 10
            int r5 = r2 >> 10
            r5 = r5 & 31
            int r5 = r5 + 96
            char r5 = (char) r5
            int r7 = r2 >> 5
            r7 = r7 & 31
            int r7 = r7 + 96
            char r7 = (char) r7
            r2 = r2 & 31
            int r2 = r2 + 96
            char r2 = (char) r2
            r8 = 3
            char[] r0 = new char[r8]
            r26 = 0
            r0[r26] = r5
            r5 = 1
            r0[r5] = r7
            r25 = 2
            r0[r25] = r2
            r2 = 0
        L_0x0297:
            if (r2 >= r8) goto L_0x02aa
            char r7 = r0[r2]
            r3 = 97
            if (r7 < r3) goto L_0x02a3
            r3 = 122(0x7a, float:1.71E-43)
            if (r7 <= r3) goto L_0x02a6
        L_0x02a3:
            r57 = 0
            goto L_0x02b1
        L_0x02a6:
            int r2 = r2 + r5
            r3 = 10
            goto L_0x0297
        L_0x02aa:
            java.lang.String r2 = new java.lang.String
            r2.<init>(r0)
            r57 = r2
        L_0x02b1:
            com.google.android.gms.internal.ads.zzaip r0 = new com.google.android.gms.internal.ads.zzaip
            r52 = r0
            r53 = r35
            r52.<init>(r53, r55, r57)
            r2 = 1937011556(0x73747364, float:1.9367383E31)
            com.google.android.gms.internal.ads.zzfd r1 = r1.zzb(r2)
            if (r1 == 0) goto L_0x0f0c
            int r7 = r13.zza
            int r5 = r13.zzd
            java.lang.String r3 = r0.zzc
            com.google.android.gms.internal.ads.zzen r2 = r1.zza
            r1 = 12
            r2.zzL(r1)
            r37 = r14
            int r14 = r2.zzg()
            com.google.android.gms.internal.ads.zzais r15 = new com.google.android.gms.internal.ads.zzais
            r15.<init>(r14)
            r24 = r0
            r0 = 0
        L_0x02e4:
            if (r0 >= r14) goto L_0x0dac
            r27 = r14
            int r14 = r2.zzc()
            r35 = r13
            int r13 = r2.zzg()
            if (r13 <= 0) goto L_0x02f6
            r1 = 1
            goto L_0x02f7
        L_0x02f6:
            r1 = 0
        L_0x02f7:
            java.lang.String r8 = "childAtomSize must be positive"
            com.google.android.gms.internal.ads.zzadz.zzc(r1, r8)
            int r1 = r2.zzg()
            r47 = r4
            r4 = 1635148593(0x61766331, float:2.840654E20)
            r48 = r5
            r5 = 1701733238(0x656e6376, float:7.035987E22)
            if (r1 == r4) goto L_0x035e
            r4 = 1635148595(0x61766333, float:2.8406544E20)
            if (r1 == r4) goto L_0x035e
            if (r1 == r5) goto L_0x035e
            r4 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r1 == r4) goto L_0x035e
            r4 = 1836070006(0x6d703476, float:4.646239E27)
            if (r1 == r4) goto L_0x035e
            r4 = 1752589105(0x68766331, float:4.6541277E24)
            if (r1 == r4) goto L_0x035e
            r4 = 1751479857(0x68657631, float:4.3344087E24)
            if (r1 == r4) goto L_0x035e
            r4 = 1932670515(0x73323633, float:1.4119387E31)
            if (r1 == r4) goto L_0x035e
            r4 = 1211250227(0x48323633, float:182488.8)
            if (r1 == r4) goto L_0x035e
            r4 = 1748121139(0x68323633, float:3.366324E24)
            if (r1 == r4) goto L_0x035e
            r4 = 1987063864(0x76703038, float:1.21789965E33)
            if (r1 == r4) goto L_0x035e
            r4 = 1987063865(0x76703039, float:1.2178997E33)
            if (r1 == r4) goto L_0x035e
            r4 = 1635135537(0x61763031, float:2.8383572E20)
            if (r1 == r4) goto L_0x035e
            r4 = 1685479798(0x64766176, float:1.8179687E22)
            if (r1 == r4) goto L_0x035e
            r4 = 1685479729(0x64766131, float:1.817961E22)
            if (r1 == r4) goto L_0x035e
            r4 = 1685481573(0x64766865, float:1.8181686E22)
            if (r1 == r4) goto L_0x035e
            r4 = 1685481521(0x64766831, float:1.8181627E22)
            if (r1 == r4) goto L_0x035e
            r4 = 1634760241(0x61707631, float:2.7723345E20)
            if (r1 != r4) goto L_0x0381
        L_0x035e:
            r4 = r1
            r29 = r3
            r61 = r6
            r62 = r7
            r21 = r9
            r63 = r10
            r18 = r12
            r19 = r15
            r17 = r47
            r60 = r48
            r15 = 16
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r23 = 1954034535(0x74783367, float:7.865797E31)
            r31 = 10
            r12 = r2
            goto L_0x05af
        L_0x0381:
            r4 = 1836069985(0x6d703461, float:4.6462328E27)
            if (r1 == r4) goto L_0x054f
            r4 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r1 == r4) goto L_0x054f
            r4 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r1 == r4) goto L_0x054f
            r4 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r1 == r4) goto L_0x054f
            r4 = 1685353315(0x64747363, float:1.803728E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1685353317(0x64747365, float:1.8037282E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1685353320(0x64747368, float:1.8037286E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1685353324(0x6474736c, float:1.803729E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1685353336(0x64747378, float:1.8037304E22)
            if (r1 == r4) goto L_0x054f
            r4 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r1 == r4) goto L_0x054f
            r4 = 1935767394(0x73617762, float:1.7863284E31)
            if (r1 == r4) goto L_0x054f
            r4 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r1 == r4) goto L_0x054f
            r4 = 1936684916(0x736f7774, float:1.89725E31)
            if (r1 == r4) goto L_0x054f
            r4 = 1953984371(0x74776f73, float:7.841539E31)
            if (r1 == r4) goto L_0x054f
            r4 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r1 == r4) goto L_0x054f
            r4 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r1 == r4) goto L_0x054f
            r4 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r1 == r4) goto L_0x054f
            r4 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r1 == r4) goto L_0x054f
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r1 == r4) goto L_0x054f
            r4 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r1 == r4) goto L_0x054f
            r4 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r1 == r4) goto L_0x054f
            r4 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r1 == r4) goto L_0x054f
            r4 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r1 == r4) goto L_0x054f
            r4 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r1 == r4) goto L_0x054f
            r4 = 1768973165(0x6970636d, float:1.8163233E25)
            if (r1 == r4) goto L_0x054f
            r4 = 1718641517(0x6670636d, float:2.8380051E23)
            if (r1 != r4) goto L_0x0422
            r4 = r1
            r20 = r6
            r21 = r9
            r18 = r12
            r5 = 12
            r6 = 0
            r8 = 1
            r9 = 1954034535(0x74783367, float:7.865797E31)
            r12 = 1937010800(0x73747070, float:1.9366469E31)
            r19 = 16
            goto L_0x0562
        L_0x0422:
            r4 = 1414810956(0x54544d4c, float:3.64731957E12)
            if (r1 == r4) goto L_0x043b
            r4 = 1954034535(0x74783367, float:7.865797E31)
            if (r1 == r4) goto L_0x043b
            r4 = 2004251764(0x77767474, float:4.998699E33)
            if (r1 == r4) goto L_0x043b
            r4 = 1937010800(0x73747070, float:1.9366469E31)
            if (r1 == r4) goto L_0x043b
            r4 = 1664495672(0x63363038, float:3.360782E21)
            if (r1 != r4) goto L_0x043f
        L_0x043b:
            r19 = 16
            goto L_0x04a7
        L_0x043f:
            r4 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r1 != r4) goto L_0x048e
            r4 = 16
            int r1 = r14 + 16
            r2.zzL(r1)
            r1 = 0
            r2.zzy(r1)
            java.lang.String r4 = r2.zzy(r1)
            if (r4 == 0) goto L_0x0466
            com.google.android.gms.internal.ads.zzx r1 = new com.google.android.gms.internal.ads.zzx
            r1.<init>()
            r1.zzR(r7)
            r1.zzah(r4)
            com.google.android.gms.internal.ads.zzz r1 = r1.zzan()
            r15.zzb = r1
        L_0x0466:
            r25 = r0
            r61 = r6
            r6 = r7
            r21 = r9
            r63 = r10
            r18 = r12
            r57 = r13
            r65 = r14
            r4 = r15
            r17 = r47
            r1 = r48
            r5 = 3
            r7 = -1
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r23 = 1954034535(0x74783367, float:7.865797E31)
            r31 = 10
            r49 = 4
            r12 = r2
            r2 = 12
            goto L_0x0d89
        L_0x048e:
            r4 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r1 != r4) goto L_0x0466
            com.google.android.gms.internal.ads.zzx r1 = new com.google.android.gms.internal.ads.zzx
            r1.<init>()
            r1.zzR(r7)
            java.lang.String r4 = "application/x-camera-motion"
            r1.zzah(r4)
            com.google.android.gms.internal.ads.zzz r1 = r1.zzan()
            r15.zzb = r1
            goto L_0x0466
        L_0x04a7:
            int r4 = r14 + 16
            r2.zzL(r4)
            r8 = 1414810956(0x54544d4c, float:3.64731957E12)
            if (r1 != r8) goto L_0x04c6
            r20 = r6
            r21 = r9
            r18 = r12
            r4 = r51
            r1 = 0
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = 1954034535(0x74783367, float:7.865797E31)
        L_0x04c2:
            r12 = 1937010800(0x73747070, float:1.9366469E31)
            goto L_0x0512
        L_0x04c6:
            r21 = r9
            r9 = 1954034535(0x74783367, float:7.865797E31)
            if (r1 != r9) goto L_0x04e5
            int r1 = r13 + -16
            byte[] r4 = new byte[r1]
            r5 = 0
            r2.zzH(r4, r5, r1)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r4)
            java.lang.String r4 = "application/x-quicktime-tx3g"
            r20 = r6
            r18 = r12
        L_0x04df:
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x04c2
        L_0x04e5:
            r4 = 2004251764(0x77767474, float:4.998699E33)
            r5 = 0
            if (r1 != r4) goto L_0x04f4
            java.lang.String r1 = "application/x-mp4-vtt"
            r4 = r1
            r20 = r6
            r18 = r12
            r1 = 0
            goto L_0x04df
        L_0x04f4:
            r18 = r12
            r12 = 1937010800(0x73747070, float:1.9366469E31)
            if (r1 != r12) goto L_0x0503
            r20 = r6
            r5 = r42
            r4 = r51
            r1 = 0
            goto L_0x0512
        L_0x0503:
            r1 = 1
            r15.zzd = r1
            java.lang.String r17 = "application/x-mp4-cea-608"
            r20 = r6
            r4 = r17
            r1 = 0
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x0512:
            com.google.android.gms.internal.ads.zzx r8 = new com.google.android.gms.internal.ads.zzx
            r8.<init>()
            r8.zzR(r7)
            r8.zzah(r4)
            r8.zzW(r3)
            r8.zzal(r5)
            r8.zzT(r1)
            com.google.android.gms.internal.ads.zzz r1 = r8.zzan()
            r15.zzb = r1
            r25 = r0
            r12 = r2
            r6 = r7
            r23 = r9
            r63 = r10
            r57 = r13
            r65 = r14
            r4 = r15
            r61 = r20
            r17 = r47
            r1 = r48
            r2 = 12
            r5 = 3
            r7 = -1
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r31 = 10
        L_0x054b:
            r49 = 4
            goto L_0x0d89
        L_0x054f:
            r20 = r6
            r21 = r9
            r18 = r12
            r8 = 1
            r9 = 1954034535(0x74783367, float:7.865797E31)
            r12 = 1937010800(0x73747070, float:1.9366469E31)
            r19 = 16
            r4 = r1
            r5 = 12
            r6 = 0
        L_0x0562:
            r1 = r2
            r12 = r2
            r31 = 10
            r2 = r4
            r29 = r3
            r4 = 0
            r3 = r14
            r17 = r47
            r22 = 1831958048(0x6d317620, float:3.4326032E27)
            r23 = 1987063864(0x76703038, float:1.21789965E33)
            r30 = 2004251764(0x77767474, float:4.998699E33)
            r4 = r13
            r60 = r48
            r28 = 8
            r5 = r7
            r61 = r20
            r6 = r29
            r62 = r7
            r7 = r83
            r20 = 3
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r8 = r81
            r23 = r9
            r9 = r15
            r63 = r10
            r20 = r30
            r76 = r19
            r19 = r15
            r15 = r76
            r10 = r0
            zzq(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r25 = r0
            r57 = r13
            r65 = r14
            r4 = r19
            r3 = r29
            r1 = r60
            r6 = r62
            r2 = 12
            r5 = 3
            r7 = -1
            goto L_0x054b
        L_0x05af:
            int r10 = r14 + 16
            r12.zzL(r10)
            r12.zzM(r15)
            int r1 = r12.zzq()
            int r2 = r12.zzq()
            r3 = 50
            r12.zzM(r3)
            int r3 = r12.zzc()
            if (r4 != r5) goto L_0x05fe
            android.util.Pair r4 = zzj(r12, r14, r13)
            if (r4 == 0) goto L_0x05f3
            java.lang.Object r5 = r4.first
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r11 != 0) goto L_0x05de
            r7 = r19
            r6 = 0
            goto L_0x05ea
        L_0x05de:
            java.lang.Object r6 = r4.second
            com.google.android.gms.internal.ads.zzajq r6 = (com.google.android.gms.internal.ads.zzajq) r6
            java.lang.String r6 = r6.zzb
            com.google.android.gms.internal.ads.zzs r6 = r11.zzb(r6)
            r7 = r19
        L_0x05ea:
            com.google.android.gms.internal.ads.zzajq[] r9 = r7.zza
            java.lang.Object r4 = r4.second
            com.google.android.gms.internal.ads.zzajq r4 = (com.google.android.gms.internal.ads.zzajq) r4
            r9[r0] = r4
            goto L_0x05f6
        L_0x05f3:
            r7 = r19
            r6 = r11
        L_0x05f6:
            r12.zzL(r3)
            r4 = r5
        L_0x05fa:
            r5 = 1831958048(0x6d317620, float:3.4326032E27)
            goto L_0x0602
        L_0x05fe:
            r7 = r19
            r6 = r11
            goto L_0x05fa
        L_0x0602:
            if (r4 != r5) goto L_0x0607
            java.lang.String r9 = "video/mpeg"
            goto L_0x0611
        L_0x0607:
            r9 = 1211250227(0x48323633, float:182488.8)
            if (r4 != r9) goto L_0x0610
            r4 = r9
            r9 = r50
            goto L_0x0611
        L_0x0610:
            r9 = 0
        L_0x0611:
            r10 = 1065353216(0x3f800000, float:1.0)
            r25 = r0
            r54 = r1
            r53 = r2
            r56 = r4
            r28 = r6
            r1 = r9
            r64 = r10
            r0 = -1
            r2 = 8
            r5 = 0
            r9 = -1
            r10 = 8
            r11 = -1
            r15 = -1
            r30 = -1
            r32 = -1
            r34 = 0
            r36 = 0
            r41 = 0
            r46 = 0
            r47 = -1
            r48 = 0
            r52 = -1
            r55 = 0
            r6 = r3
            r3 = 0
        L_0x063f:
            int r4 = r6 - r14
            if (r4 >= r13) goto L_0x065a
            r12.zzL(r6)
            int r4 = r12.zzc()
            int r57 = r12.zzg()
            if (r57 != 0) goto L_0x0672
            int r57 = r12.zzc()
            r58 = r6
            int r6 = r57 - r14
            if (r6 != r13) goto L_0x0670
        L_0x065a:
            r67 = r2
            r66 = r7
            r75 = r9
            r69 = r10
            r70 = r11
            r57 = r13
            r65 = r14
            r2 = 12
            r5 = 3
            r7 = -1
            r49 = 4
            goto L_0x0cc7
        L_0x0670:
            r6 = 0
            goto L_0x0676
        L_0x0672:
            r58 = r6
            r6 = r57
        L_0x0676:
            if (r6 <= 0) goto L_0x067c
            r57 = r13
            r13 = 1
            goto L_0x067f
        L_0x067c:
            r57 = r13
            r13 = 0
        L_0x067f:
            com.google.android.gms.internal.ads.zzadz.zzc(r13, r8)
            int r13 = r12.zzg()
            r65 = r14
            r14 = 1635148611(0x61766343, float:2.8406573E20)
            if (r13 != r14) goto L_0x06df
            r14 = 8
            int r4 = r4 + r14
            if (r1 != 0) goto L_0x0695
            r0 = 1
        L_0x0693:
            r1 = 0
            goto L_0x0697
        L_0x0695:
            r0 = 0
            goto L_0x0693
        L_0x0697:
            com.google.android.gms.internal.ads.zzadz.zzc(r0, r1)
            r12.zzL(r4)
            com.google.android.gms.internal.ads.zzacz r0 = com.google.android.gms.internal.ads.zzacz.zza(r12)
            java.util.List r2 = r0.zza
            int r3 = r0.zzb
            r7.zzc = r3
            if (r48 != 0) goto L_0x06af
            float r3 = r0.zzk
            r64 = r3
            r3 = 0
            goto L_0x06b0
        L_0x06af:
            r3 = 1
        L_0x06b0:
            java.lang.String r4 = r0.zzl
            int r10 = r0.zzj
            int r11 = r0.zzg
            int r13 = r0.zzh
            int r15 = r0.zzi
            int r1 = r0.zze
            int r0 = r0.zzf
            java.lang.String r48 = "video/avc"
            r67 = r0
            r55 = r4
            r66 = r7
            r68 = r8
            r32 = r10
            r0 = r15
            r59 = r56
            r7 = -1
            r49 = 4
            r10 = r1
            r56 = r5
            r15 = r11
            r11 = r13
            r1 = r48
            r5 = 3
            r48 = r3
            r3 = r2
            r2 = 12
            goto L_0x0cb5
        L_0x06df:
            r59 = r9
            r14 = 8
            r9 = 1752589123(0x68766343, float:4.6541328E24)
            if (r13 != r9) goto L_0x0752
            int r4 = r4 + r14
            if (r1 != 0) goto L_0x06ee
            r0 = 1
        L_0x06ec:
            r9 = 0
            goto L_0x06f0
        L_0x06ee:
            r0 = 0
            goto L_0x06ec
        L_0x06f0:
            com.google.android.gms.internal.ads.zzadz.zzc(r0, r9)
            r12.zzL(r4)
            com.google.android.gms.internal.ads.zzaek r0 = com.google.android.gms.internal.ads.zzaek.zza(r12)
            java.util.List r1 = r0.zza
            int r2 = r0.zzb
            r7.zzc = r2
            if (r48 != 0) goto L_0x0708
            float r2 = r0.zzl
            r64 = r2
            r2 = 0
            goto L_0x0709
        L_0x0708:
            r2 = 1
        L_0x0709:
            int r3 = r0.zzm
            int r4 = r0.zzc
            java.lang.String r5 = r0.zzn
            int r10 = r0.zzk
            r11 = -1
            if (r10 == r11) goto L_0x0715
            goto L_0x0717
        L_0x0715:
            r10 = r59
        L_0x0717:
            int r11 = r0.zzd
            int r13 = r0.zze
            int r15 = r0.zzh
            int r9 = r0.zzi
            int r14 = r0.zzj
            r30 = r1
            int r1 = r0.zzf
            r32 = r1
            int r1 = r0.zzg
            com.google.android.gms.internal.ads.zzfs r0 = r0.zzo
            r67 = r1
            r48 = r2
            r55 = r5
            r66 = r7
            r68 = r8
            r52 = r11
            r47 = r13
            r1 = r18
            r59 = r56
            r2 = 12
            r5 = 3
            r7 = -1
            r49 = 4
            r56 = r0
            r11 = r9
            r9 = r10
            r0 = r14
            r10 = r32
            r32 = r3
            r3 = r30
            r30 = r4
            goto L_0x0cb5
        L_0x0752:
            r9 = 1818785347(0x6c687643, float:1.12411706E27)
            if (r13 != r9) goto L_0x0812
            r9 = 8
            int r4 = r4 + r9
            r9 = r18
            boolean r1 = r9.equals(r1)
            java.lang.String r13 = "lhvC must follow hvcC atom"
            com.google.android.gms.internal.ads.zzadz.zzc(r1, r13)
            if (r5 == 0) goto L_0x0774
            com.google.android.gms.internal.ads.zzfyq r1 = r5.zza
            int r1 = r1.size()
            r14 = 2
            if (r1 < r14) goto L_0x0772
            r1 = 1
            goto L_0x0777
        L_0x0772:
            r1 = 0
            goto L_0x0777
        L_0x0774:
            r14 = 2
            r1 = 0
            r5 = 0
        L_0x0777:
            java.lang.String r13 = "must have at least two layers"
            com.google.android.gms.internal.ads.zzadz.zzc(r1, r13)
            r12.zzL(r4)
            r5.getClass()
            com.google.android.gms.internal.ads.zzaek r1 = com.google.android.gms.internal.ads.zzaek.zzb(r12, r5)
            int r4 = r7.zzc
            int r13 = r1.zzb
            if (r4 != r13) goto L_0x078e
            r4 = 1
            goto L_0x078f
        L_0x078e:
            r4 = 0
        L_0x078f:
            java.lang.String r13 = "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r13)
            int r4 = r1.zzh
            r13 = -1
            if (r4 == r13) goto L_0x07a3
            if (r15 != r4) goto L_0x079d
            r4 = 1
            goto L_0x079e
        L_0x079d:
            r4 = 0
        L_0x079e:
            java.lang.String r14 = "colorSpace must be the same for both views"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r14)
        L_0x07a3:
            int r4 = r1.zzi
            if (r4 == r13) goto L_0x07b1
            if (r11 != r4) goto L_0x07ab
            r4 = 1
            goto L_0x07ac
        L_0x07ab:
            r4 = 0
        L_0x07ac:
            java.lang.String r14 = "colorRange must be the same for both views"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r14)
        L_0x07b1:
            int r4 = r1.zzj
            if (r4 == r13) goto L_0x07bf
            if (r0 != r4) goto L_0x07b9
            r4 = 1
            goto L_0x07ba
        L_0x07b9:
            r4 = 0
        L_0x07ba:
            java.lang.String r13 = "colorTransfer must be the same for both views"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r13)
        L_0x07bf:
            int r4 = r1.zzf
            if (r10 != r4) goto L_0x07c5
            r4 = 1
            goto L_0x07c6
        L_0x07c5:
            r4 = 0
        L_0x07c6:
            java.lang.String r13 = "bitdepthLuma must be the same for both views"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r13)
            int r4 = r1.zzg
            if (r2 != r4) goto L_0x07d1
            r4 = 1
            goto L_0x07d2
        L_0x07d1:
            r4 = 0
        L_0x07d2:
            java.lang.String r13 = "bitdepthChroma must be the same for both views"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r13)
            if (r3 == 0) goto L_0x07ee
            int r4 = com.google.android.gms.internal.ads.zzfyq.zzd
            com.google.android.gms.internal.ads.zzfyn r4 = new com.google.android.gms.internal.ads.zzfyn
            r4.<init>()
            r4.zzh(r3)
            java.util.List r3 = r1.zza
            r4.zzh(r3)
            com.google.android.gms.internal.ads.zzfyq r3 = r4.zzi()
            r14 = 0
            goto L_0x07f5
        L_0x07ee:
            java.lang.String r3 = "initializationData must be already set from hvcC atom"
            r14 = 0
            com.google.android.gms.internal.ads.zzadz.zzc(r14, r3)
            r3 = 0
        L_0x07f5:
            java.lang.String r1 = r1.zzn
            java.lang.String r4 = "video/mv-hevc"
            r55 = r1
            r67 = r2
            r1 = r4
            r66 = r7
            r68 = r8
            r18 = r9
            r9 = r59
            r2 = 12
            r7 = -1
            r49 = 4
            r59 = r56
        L_0x080d:
            r56 = r5
            r5 = 3
            goto L_0x0cb5
        L_0x0812:
            r9 = r18
            r14 = 1986361461(0x76657875, float:1.16355385E33)
            if (r13 != r14) goto L_0x0940
            r14 = 8
            int r13 = r4 + 8
            r12.zzL(r13)
            int r13 = r12.zzc()
            r18 = r9
            r14 = r13
            r13 = 0
        L_0x0828:
            int r9 = r14 - r4
            if (r9 >= r6) goto L_0x08be
            r12.zzL(r14)
            int r9 = r12.zzg()
            if (r9 <= 0) goto L_0x0839
            r66 = r7
            r7 = 1
            goto L_0x083c
        L_0x0839:
            r66 = r7
            r7 = 0
        L_0x083c:
            com.google.android.gms.internal.ads.zzadz.zzc(r7, r8)
            int r7 = r12.zzg()
            r67 = r2
            r2 = 1702454643(0x65796573, float:7.360879E22)
            if (r7 != r2) goto L_0x08af
            r2 = 8
            int r7 = r14 + 8
            r12.zzL(r7)
            int r2 = r12.zzc()
        L_0x0855:
            int r7 = r2 - r14
            if (r7 >= r9) goto L_0x08a9
            r12.zzL(r2)
            int r7 = r12.zzg()
            if (r7 <= 0) goto L_0x0864
            r13 = 1
            goto L_0x0865
        L_0x0864:
            r13 = 0
        L_0x0865:
            com.google.android.gms.internal.ads.zzadz.zzc(r13, r8)
            int r13 = r12.zzg()
            r68 = r8
            r8 = 1937011305(0x73747269, float:1.936708E31)
            if (r13 != r8) goto L_0x08a3
            r8 = 4
            r12.zzM(r8)
            int r2 = r12.zzm()
            r8 = 1
            r7 = r2 & 1
            r13 = 2
            r8 = r2 & 2
            if (r8 != r13) goto L_0x0887
            r8 = 1
        L_0x0884:
            r13 = 8
            goto L_0x0889
        L_0x0887:
            r8 = 0
            goto L_0x0884
        L_0x0889:
            r2 = r2 & r13
            if (r2 != r13) goto L_0x088f
            r2 = 1
        L_0x088d:
            r13 = 1
            goto L_0x0891
        L_0x088f:
            r2 = 0
            goto L_0x088d
        L_0x0891:
            if (r13 == r7) goto L_0x0895
            r7 = 0
            goto L_0x0896
        L_0x0895:
            r7 = 1
        L_0x0896:
            com.google.android.gms.internal.ads.zzaio r13 = new com.google.android.gms.internal.ads.zzaio
            r69 = r10
            com.google.android.gms.internal.ads.zzair r10 = new com.google.android.gms.internal.ads.zzair
            r10.<init>(r7, r8, r2)
            r13.<init>(r10)
            goto L_0x08b3
        L_0x08a3:
            r69 = r10
            int r2 = r2 + r7
            r8 = r68
            goto L_0x0855
        L_0x08a9:
            r68 = r8
            r69 = r10
            r13 = 0
            goto L_0x08b3
        L_0x08af:
            r68 = r8
            r69 = r10
        L_0x08b3:
            int r14 = r14 + r9
            r7 = r66
            r2 = r67
            r8 = r68
            r10 = r69
            goto L_0x0828
        L_0x08be:
            r67 = r2
            r66 = r7
            r68 = r8
            r69 = r10
            if (r13 != 0) goto L_0x08ca
            r2 = 0
            goto L_0x08cf
        L_0x08ca:
            com.google.android.gms.internal.ads.zzaiw r2 = new com.google.android.gms.internal.ads.zzaiw
            r2.<init>(r13)
        L_0x08cf:
            if (r2 == 0) goto L_0x08f8
            if (r5 == 0) goto L_0x090d
            com.google.android.gms.internal.ads.zzfyq r4 = r5.zza
            int r4 = r4.size()
            r7 = 2
            if (r4 < r7) goto L_0x0908
            boolean r4 = r2.zzb()
            java.lang.String r7 = "both eye views must be marked as available"
            com.google.android.gms.internal.ads.zzadz.zzc(r4, r7)
            com.google.android.gms.internal.ads.zzaio r2 = r2.zza
            com.google.android.gms.internal.ads.zzair r2 = r2.zza
            boolean r2 = r2.zzc
            r4 = 1
            r2 = r2 ^ r4
            java.lang.String r7 = "for MV-HEVC, eye_views_reversed must be set to false"
            com.google.android.gms.internal.ads.zzadz.zzc(r2, r7)
        L_0x08f8:
            r70 = r11
            r75 = r59
            r2 = 12
            r7 = -1
            r49 = 4
            r59 = r56
            r56 = r5
            r5 = 3
            goto L_0x0c47
        L_0x0908:
            r4 = 1
            r8 = r59
        L_0x090b:
            r7 = -1
            goto L_0x0912
        L_0x090d:
            r4 = 1
            r8 = r59
            r5 = 0
            goto L_0x090b
        L_0x0912:
            if (r8 != r7) goto L_0x0938
            com.google.android.gms.internal.ads.zzaio r2 = r2.zza
            com.google.android.gms.internal.ads.zzair r2 = r2.zza
            boolean r2 = r2.zzc
            if (r4 == r2) goto L_0x092e
            r59 = r56
            r10 = r69
            r2 = 12
            r7 = -1
            r9 = 4
        L_0x092a:
            r49 = 4
            goto L_0x080d
        L_0x092e:
            r9 = r16
            r59 = r56
            r10 = r69
            r2 = 12
            r7 = -1
            goto L_0x092a
        L_0x0938:
            r9 = r8
            r59 = r56
            r10 = r69
            r2 = 12
            goto L_0x092a
        L_0x0940:
            r67 = r2
            r66 = r7
            r68 = r8
            r18 = r9
            r69 = r10
            r8 = r59
            r2 = 1685480259(0x64766343, float:1.8180206E22)
            if (r13 == r2) goto L_0x095b
            r2 = 1685485123(0x64767643, float:1.8185683E22)
            if (r13 == r2) goto L_0x095b
            r2 = 1685485379(0x64767743, float:1.8185971E22)
            if (r13 != r2) goto L_0x096b
        L_0x095b:
            r75 = r8
            r70 = r11
            r59 = r56
            r2 = 12
            r7 = -1
            r49 = 4
            r56 = r5
            r5 = 3
            goto L_0x0c7f
        L_0x096b:
            r2 = 1987076931(0x76706343, float:1.21891066E33)
            if (r13 != r2) goto L_0x0a0a
            r2 = 12
            int r4 = r4 + r2
            if (r1 != 0) goto L_0x0978
            r0 = 0
            r7 = 1
            goto L_0x097a
        L_0x0978:
            r0 = 0
            r7 = 0
        L_0x097a:
            com.google.android.gms.internal.ads.zzadz.zzc(r7, r0)
            r12.zzL(r4)
            int r0 = r12.zzm()
            byte r0 = (byte) r0
            int r1 = r12.zzm()
            byte r1 = (byte) r1
            int r4 = r12.zzm()
            r7 = 4
            int r9 = r4 >> 4
            r7 = 1
            int r10 = r4 >> 1
            r7 = r56
            r14 = 1987063864(0x76703038, float:1.21789965E33)
            if (r7 != r14) goto L_0x099e
            java.lang.String r11 = "video/x-vnd.on2.vp8"
            goto L_0x09a0
        L_0x099e:
            java.lang.String r11 = "video/x-vnd.on2.vp9"
        L_0x09a0:
            java.lang.String r13 = "video/x-vnd.on2.vp9"
            boolean r13 = r11.equals(r13)
            if (r13 == 0) goto L_0x09db
            r3 = r10 & 7
            byte r10 = (byte) r9
            int r13 = com.google.android.gms.internal.ads.zzdk.zza
            byte r3 = (byte) r3
            byte[] r13 = new byte[r2]
            r14 = 1
            r15 = 0
            r13[r15] = r14
            r13[r14] = r14
            r15 = 2
            r13[r15] = r0
            r0 = 3
            r13[r0] = r15
            r49 = 4
            r13[r49] = r14
            r13[r16] = r1
            r1 = 6
            r13[r1] = r0
            r1 = 7
            r13[r1] = r14
            r1 = 8
            r13[r1] = r10
            r1 = 9
            r13[r1] = r49
            r13[r31] = r14
            r1 = 11
            r13[r1] = r3
            com.google.android.gms.internal.ads.zzfyq r3 = com.google.android.gms.internal.ads.zzfyq.zzo(r13)
            goto L_0x09df
        L_0x09db:
            r0 = 3
            r14 = 1
            r49 = 4
        L_0x09df:
            r1 = r4 & 1
            int r4 = r12.zzm()
            int r10 = r12.zzm()
            int r4 = com.google.android.gms.internal.ads.zzk.zza(r4)
            if (r14 == r1) goto L_0x09f1
            r1 = 2
            goto L_0x09f2
        L_0x09f1:
            r1 = 1
        L_0x09f2:
            int r10 = com.google.android.gms.internal.ads.zzk.zzb(r10)
            r15 = r4
            r56 = r5
            r59 = r7
            r67 = r9
            r7 = -1
            r5 = r0
            r0 = r10
            r10 = r67
            r9 = r8
            r76 = r11
            r11 = r1
            r1 = r76
            goto L_0x0cb5
        L_0x0a0a:
            r7 = r56
            r2 = 12
            r9 = 3
            r49 = 4
            r10 = 1635135811(0x61763143, float:2.8384055E20)
            if (r13 != r10) goto L_0x0a48
            int r0 = r6 + -8
            r1 = 8
            int r4 = r4 + r1
            byte[] r1 = new byte[r0]
            r3 = 0
            r12.zzH(r1, r3, r0)
            com.google.android.gms.internal.ads.zzfyq r0 = com.google.android.gms.internal.ads.zzfyq.zzo(r1)
            r12.zzL(r4)
            com.google.android.gms.internal.ads.zzk r1 = zzl(r12)
            int r3 = r1.zzf
            int r4 = r1.zzg
            int r10 = r1.zzb
            int r11 = r1.zzc
            int r1 = r1.zzd
            java.lang.String r13 = "video/av01"
            r67 = r4
            r56 = r5
            r59 = r7
            r5 = r9
            r15 = r10
            r7 = -1
            r10 = r3
            r9 = r8
            r3 = r0
            r0 = r1
            r1 = r13
            goto L_0x0cb5
        L_0x0a48:
            r10 = 1668050025(0x636c6c69, float:4.3612434E21)
            if (r13 != r10) goto L_0x0a75
            if (r34 != 0) goto L_0x0a53
            java.nio.ByteBuffer r34 = zzp()
        L_0x0a53:
            r4 = r34
            r10 = 21
            r4.position(r10)
            short r10 = r12.zzE()
            r4.putShort(r10)
            short r10 = r12.zzE()
            r4.putShort(r10)
            r34 = r4
            r56 = r5
            r59 = r7
            r5 = r9
            r10 = r69
            r7 = -1
            r9 = r8
            goto L_0x0cb5
        L_0x0a75:
            r10 = 1835295606(0x6d646376, float:4.4176764E27)
            if (r13 != r10) goto L_0x0aee
            if (r34 != 0) goto L_0x0a80
            java.nio.ByteBuffer r34 = zzp()
        L_0x0a80:
            r4 = r34
            short r10 = r12.zzE()
            short r13 = r12.zzE()
            short r14 = r12.zzE()
            short r2 = r12.zzE()
            short r9 = r12.zzE()
            r56 = r5
            short r5 = r12.zzE()
            r59 = r7
            short r7 = r12.zzE()
            r70 = r11
            short r11 = r12.zzE()
            long r71 = r12.zzu()
            long r73 = r12.zzu()
            r75 = r8
            r8 = 1
            r4.position(r8)
            r4.putShort(r9)
            r4.putShort(r5)
            r4.putShort(r10)
            r4.putShort(r13)
            r4.putShort(r14)
            r4.putShort(r2)
            r4.putShort(r7)
            r4.putShort(r11)
            r7 = 10000(0x2710, double:4.9407E-320)
            long r7 = r71 / r7
            int r2 = (int) r7
            short r2 = (short) r2
            r4.putShort(r2)
            r7 = 10000(0x2710, double:4.9407E-320)
            long r7 = r73 / r7
            int r2 = (int) r7
            short r2 = (short) r2
            r4.putShort(r2)
            r34 = r4
        L_0x0ae2:
            r10 = r69
            r11 = r70
            r9 = r75
            r2 = 12
            r5 = 3
        L_0x0aeb:
            r7 = -1
            goto L_0x0cb5
        L_0x0aee:
            r56 = r5
            r59 = r7
            r75 = r8
            r70 = r11
            r2 = 1681012275(0x64323633, float:1.3149704E22)
            if (r13 != r2) goto L_0x0b08
            if (r1 != 0) goto L_0x0b00
            r2 = 0
            r7 = 1
            goto L_0x0b02
        L_0x0b00:
            r2 = 0
            r7 = 0
        L_0x0b02:
            com.google.android.gms.internal.ads.zzadz.zzc(r7, r2)
            r1 = r50
            goto L_0x0ae2
        L_0x0b08:
            r2 = 0
            r5 = 1702061171(0x65736473, float:7.183675E22)
            if (r13 != r5) goto L_0x0b2c
            if (r1 != 0) goto L_0x0b12
            r7 = 1
            goto L_0x0b13
        L_0x0b12:
            r7 = 0
        L_0x0b13:
            com.google.android.gms.internal.ads.zzadz.zzc(r7, r2)
            com.google.android.gms.internal.ads.zzain r1 = zzo(r12, r4)
            java.lang.String r2 = r1.zza
            byte[] r4 = r1.zzb
            if (r4 == 0) goto L_0x0b28
            com.google.android.gms.internal.ads.zzfyq r3 = com.google.android.gms.internal.ads.zzfyq.zzo(r4)
        L_0x0b28:
            r46 = r1
            r1 = r2
            goto L_0x0ae2
        L_0x0b2c:
            r2 = 1651798644(0x62747274, float:1.1273132E21)
            if (r13 != r2) goto L_0x0b38
            com.google.android.gms.internal.ads.zzail r2 = zzn(r12, r4)
            r41 = r2
            goto L_0x0ae2
        L_0x0b38:
            r2 = 1885434736(0x70617370, float:2.7909473E29)
            if (r13 != r2) goto L_0x0b5e
            r2 = 8
            int r4 = r4 + r2
            r12.zzL(r4)
            int r4 = r12.zzp()
            int r5 = r12.zzp()
            float r4 = (float) r4
            float r5 = (float) r5
            float r4 = r4 / r5
            r64 = r4
            r10 = r69
            r11 = r70
            r9 = r75
            r2 = 12
            r5 = 3
            r7 = -1
            r48 = 1
            goto L_0x0cb5
        L_0x0b5e:
            r2 = 8
            r5 = 1937126244(0x73763364, float:1.9506033E31)
            if (r13 != r5) goto L_0x0b98
            int r8 = r4 + 8
        L_0x0b67:
            int r2 = r8 - r4
            if (r2 >= r6) goto L_0x0b8a
            r12.zzL(r8)
            int r2 = r12.zzg()
            int r2 = r2 + r8
            int r5 = r12.zzg()
            r7 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r5 != r7) goto L_0x0b88
            byte[] r4 = r12.zzN()
            byte[] r2 = java.util.Arrays.copyOfRange(r4, r8, r2)
            r36 = r2
            goto L_0x0ae2
        L_0x0b88:
            r8 = r2
            goto L_0x0b67
        L_0x0b8a:
            r10 = r69
            r11 = r70
            r9 = r75
            r2 = 12
            r5 = 3
            r7 = -1
            r36 = 0
            goto L_0x0cb5
        L_0x0b98:
            r2 = 1936995172(0x73743364, float:1.9347576E31)
            if (r13 != r2) goto L_0x0be1
            int r2 = r12.zzm()
            r5 = 3
            r12.zzM(r5)
            if (r2 != 0) goto L_0x0bb5
            int r2 = r12.zzm()
            if (r2 == 0) goto L_0x0bd7
            r4 = 1
            if (r2 == r4) goto L_0x0bcd
            r4 = 2
            if (r2 == r4) goto L_0x0bc3
            if (r2 == r5) goto L_0x0bba
        L_0x0bb5:
            r2 = 12
            r7 = -1
            goto L_0x0c47
        L_0x0bba:
            r9 = r5
            r10 = r69
            r11 = r70
            r2 = 12
            goto L_0x0aeb
        L_0x0bc3:
            r10 = r69
            r11 = r70
            r2 = 12
            r7 = -1
            r9 = 2
            goto L_0x0cb5
        L_0x0bcd:
            r10 = r69
            r11 = r70
            r2 = 12
            r7 = -1
            r9 = 1
            goto L_0x0cb5
        L_0x0bd7:
            r10 = r69
            r11 = r70
            r2 = 12
            r7 = -1
            r9 = 0
            goto L_0x0cb5
        L_0x0be1:
            r5 = 3
            r2 = 1634760259(0x61707643, float:2.7723376E20)
            if (r13 != r2) goto L_0x0c1b
            r2 = 12
            int r4 = r4 + r2
            int r0 = r6 + -12
            byte[] r1 = new byte[r0]
            r12.zzL(r4)
            r3 = 0
            r12.zzH(r1, r3, r0)
            com.google.android.gms.internal.ads.zzfyq r0 = com.google.android.gms.internal.ads.zzfyq.zzo(r1)
            com.google.android.gms.internal.ads.zzen r3 = new com.google.android.gms.internal.ads.zzen
            r3.<init>((byte[]) r1)
            com.google.android.gms.internal.ads.zzk r1 = zzk(r3)
            int r3 = r1.zzf
            int r4 = r1.zzg
            int r7 = r1.zzb
            int r8 = r1.zzc
            int r1 = r1.zzd
            java.lang.String r9 = "video/apv"
            r10 = r3
            r67 = r4
            r15 = r7
            r11 = r8
            r7 = -1
            r3 = r0
            r0 = r1
            r1 = r9
        L_0x0c17:
            r9 = r75
            goto L_0x0cb5
        L_0x0c1b:
            r2 = 12
            r4 = 1668246642(0x636f6c72, float:4.4165861E21)
            r7 = -1
            if (r13 != r4) goto L_0x0c47
            if (r15 != r7) goto L_0x0c47
            if (r0 != r7) goto L_0x0c7d
            int r0 = r12.zzg()
            r4 = 1852009592(0x6e636c78, float:1.7596057E28)
            if (r0 == r4) goto L_0x0c4c
            r4 = 1852009571(0x6e636c63, float:1.7596032E28)
            if (r0 != r4) goto L_0x0c36
            goto L_0x0c4c
        L_0x0c36:
            java.lang.String r4 = "Unsupported color type: "
            java.lang.String r0 = com.google.android.gms.internal.ads.zzff.zze(r0)
            java.lang.String r0 = r4.concat(r0)
            java.lang.String r4 = "BoxParsers"
            com.google.android.gms.internal.ads.zzea.zzf(r4, r0)
            r0 = r7
            r15 = r0
        L_0x0c47:
            r10 = r69
            r11 = r70
            goto L_0x0c17
        L_0x0c4c:
            int r0 = r12.zzq()
            int r4 = r12.zzq()
            r8 = 2
            r12.zzM(r8)
            r8 = 19
            if (r6 != r8) goto L_0x0c68
            int r6 = r12.zzm()
            r6 = r6 & 128(0x80, float:1.794E-43)
            if (r6 == 0) goto L_0x0c67
            r6 = r8
            r8 = 1
            goto L_0x0c69
        L_0x0c67:
            r6 = r8
        L_0x0c68:
            r8 = 0
        L_0x0c69:
            int r0 = com.google.android.gms.internal.ads.zzk.zza(r0)
            r9 = 1
            if (r9 == r8) goto L_0x0c72
            r9 = 2
            goto L_0x0c73
        L_0x0c72:
            r9 = 1
        L_0x0c73:
            int r4 = com.google.android.gms.internal.ads.zzk.zzb(r4)
            r15 = r0
            r0 = r4
            r11 = r9
            r10 = r69
            goto L_0x0c17
        L_0x0c7d:
            r15 = r7
            goto L_0x0c47
        L_0x0c7f:
            int r8 = r6 + -8
            r9 = 8
            int r4 = r4 + r9
            byte[] r9 = new byte[r8]
            r10 = 0
            r12.zzH(r9, r10, r8)
            if (r3 == 0) goto L_0x0c9e
            int r8 = com.google.android.gms.internal.ads.zzfyq.zzd
            com.google.android.gms.internal.ads.zzfyn r8 = new com.google.android.gms.internal.ads.zzfyn
            r8.<init>()
            r8.zzh(r3)
            r8.zzf(r9)
            com.google.android.gms.internal.ads.zzfyq r3 = r8.zzi()
            goto L_0x0ca4
        L_0x0c9e:
            java.lang.String r3 = "initializationData must already be set from hvcC or avcC atom"
            com.google.android.gms.internal.ads.zzadz.zzc(r10, r3)
            r3 = 0
        L_0x0ca4:
            r12.zzL(r4)
            com.google.android.gms.internal.ads.zzez r4 = com.google.android.gms.internal.ads.zzez.zza(r12)
            if (r4 == 0) goto L_0x0c47
            java.lang.String r1 = r4.zza
            java.lang.String r4 = "video/dolby-vision"
            r55 = r1
            r1 = r4
            goto L_0x0c47
        L_0x0cb5:
            int r6 = r58 + r6
            r5 = r56
            r13 = r57
            r56 = r59
            r14 = r65
            r7 = r66
            r2 = r67
            r8 = r68
            goto L_0x063f
        L_0x0cc7:
            if (r1 != 0) goto L_0x0cd3
            r3 = r29
            r1 = r60
            r6 = r62
            r4 = r66
            goto L_0x0d89
        L_0x0cd3:
            com.google.android.gms.internal.ads.zzx r4 = new com.google.android.gms.internal.ads.zzx
            r4.<init>()
            r6 = r62
            r4.zzR(r6)
            r4.zzah(r1)
            r1 = r55
            r4.zzE(r1)
            r1 = r54
            r4.zzam(r1)
            r1 = r53
            r4.zzQ(r1)
            r1 = r52
            r4.zzK(r1)
            r1 = r47
            r4.zzJ(r1)
            r10 = r64
            r4.zzad(r10)
            r1 = r60
            r4.zzag(r1)
            r8 = r36
            r4.zzae(r8)
            r9 = r75
            r4.zzak(r9)
            r4.zzT(r3)
            r3 = r32
            r4.zzY(r3)
            r3 = r30
            r4.zzZ(r3)
            r11 = r28
            r4.zzL(r11)
            r3 = r29
            r4.zzW(r3)
            com.google.android.gms.internal.ads.zzi r8 = new com.google.android.gms.internal.ads.zzi
            r8.<init>()
            r8.zzc(r15)
            r11 = r70
            r8.zzb(r11)
            r8.zzd(r0)
            if (r34 == 0) goto L_0x0d3b
            byte[] r0 = r34.array()
            goto L_0x0d3c
        L_0x0d3b:
            r0 = 0
        L_0x0d3c:
            r8.zze(r0)
            r10 = r69
            r8.zzf(r10)
            r0 = r67
            r8.zza(r0)
            com.google.android.gms.internal.ads.zzk r0 = r8.zzg()
            r4.zzF(r0)
            if (r41 == 0) goto L_0x0d69
            long r8 = r41.zza
            int r0 = com.google.android.gms.internal.ads.zzgbt.zzf(r8)
            r4.zzC(r0)
            long r8 = r41.zzb
            int r0 = com.google.android.gms.internal.ads.zzgbt.zzf(r8)
            r4.zzac(r0)
            goto L_0x0d81
        L_0x0d69:
            if (r46 == 0) goto L_0x0d81
            long r8 = r46.zzc
            int r0 = com.google.android.gms.internal.ads.zzgbt.zzf(r8)
            r4.zzC(r0)
            long r8 = r46.zzd
            int r0 = com.google.android.gms.internal.ads.zzgbt.zzf(r8)
            r4.zzac(r0)
        L_0x0d81:
            com.google.android.gms.internal.ads.zzz r0 = r4.zzan()
            r4 = r66
            r4.zzb = r0
        L_0x0d89:
            int r14 = r65 + r57
            r12.zzL(r14)
            r0 = 1
            int r8 = r25 + 1
            r11 = r81
            r15 = r4
            r7 = r6
            r0 = r8
            r4 = r17
            r9 = r21
            r14 = r27
            r13 = r35
            r6 = r61
            r10 = r63
            r25 = 2
            r8 = r5
            r5 = r1
            r1 = r2
            r2 = r12
            r12 = r18
            goto L_0x02e4
        L_0x0dac:
            r2 = r1
            r17 = r4
            r61 = r6
            r5 = r8
            r21 = r9
            r63 = r10
            r18 = r12
            r35 = r13
            r4 = r15
            r20 = 2004251764(0x77767474, float:4.998699E33)
            r22 = 1414810956(0x54544d4c, float:3.64731957E12)
            r23 = 1954034535(0x74783367, float:7.865797E31)
            r31 = 10
            r49 = 4
            if (r82 != 0) goto L_0x0e4a
            r0 = 1701082227(0x65647473, float:6.742798E22)
            r1 = r63
            com.google.android.gms.internal.ads.zzfc r0 = r1.zza(r0)
            if (r0 == 0) goto L_0x0e46
            r3 = 1701606260(0x656c7374, float:6.9788014E22)
            com.google.android.gms.internal.ads.zzfd r0 = r0.zzb(r3)
            if (r0 != 0) goto L_0x0de3
            r0 = 0
            r3 = 8
            r12 = 2
            goto L_0x0e32
        L_0x0de3:
            com.google.android.gms.internal.ads.zzen r0 = r0.zza
            r3 = 8
            r0.zzL(r3)
            int r6 = r0.zzg()
            int r6 = zza(r6)
            int r7 = r0.zzp()
            long[] r8 = new long[r7]
            long[] r9 = new long[r7]
            r10 = 0
        L_0x0dfb:
            if (r10 >= r7) goto L_0x0e2d
            r11 = 1
            if (r6 != r11) goto L_0x0e05
            long r12 = r0.zzw()
            goto L_0x0e09
        L_0x0e05:
            long r12 = r0.zzu()
        L_0x0e09:
            r8[r10] = r12
            if (r6 != r11) goto L_0x0e12
            long r12 = r0.zzt()
            goto L_0x0e17
        L_0x0e12:
            int r12 = r0.zzg()
            long r12 = (long) r12
        L_0x0e17:
            r9[r10] = r12
            short r12 = r0.zzE()
            if (r12 != r11) goto L_0x0e25
            r12 = 2
            r0.zzM(r12)
            int r10 = r10 + r11
            goto L_0x0dfb
        L_0x0e25:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported media rate."
            r0.<init>(r1)
            throw r0
        L_0x0e2d:
            r12 = 2
            android.util.Pair r0 = android.util.Pair.create(r8, r9)
        L_0x0e32:
            if (r0 == 0) goto L_0x0e41
            java.lang.Object r6 = r0.first
            long[] r6 = (long[]) r6
            java.lang.Object r0 = r0.second
            long[] r0 = (long[]) r0
            r48 = r0
            r47 = r6
            goto L_0x0e4d
        L_0x0e41:
            r47 = 0
            r48 = 0
            goto L_0x0e4d
        L_0x0e46:
            r3 = 8
            r12 = 2
            goto L_0x0e41
        L_0x0e4a:
            r1 = r63
            goto L_0x0e46
        L_0x0e4d:
            com.google.android.gms.internal.ads.zzz r0 = r4.zzb
            if (r0 != 0) goto L_0x0e56
            r4 = r84
            r0 = 0
            r10 = 0
            goto L_0x0eb7
        L_0x0e56:
            int r6 = r35.zzc
            if (r6 == 0) goto L_0x0e92
            com.google.android.gms.internal.ads.zzfb r6 = new com.google.android.gms.internal.ads.zzfb
            int r7 = r35.zzc
            r6.<init>(r7)
            com.google.android.gms.internal.ads.zzx r7 = r0.zzb()
            com.google.android.gms.internal.ads.zzav r0 = r0.zzl
            if (r0 == 0) goto L_0x0e78
            r8 = 1
            com.google.android.gms.internal.ads.zzau[] r9 = new com.google.android.gms.internal.ads.zzau[r8]
            r10 = 0
            r9[r10] = r6
            com.google.android.gms.internal.ads.zzav r0 = r0.zzc(r9)
            goto L_0x0e88
        L_0x0e78:
            r8 = 1
            r10 = 0
            com.google.android.gms.internal.ads.zzav r0 = new com.google.android.gms.internal.ads.zzav
            com.google.android.gms.internal.ads.zzau[] r9 = new com.google.android.gms.internal.ads.zzau[r8]
            r9[r10] = r6
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r13, r9)
        L_0x0e88:
            r7.zzaa(r0)
            com.google.android.gms.internal.ads.zzz r0 = r7.zzan()
        L_0x0e8f:
            r43 = r0
            goto L_0x0e94
        L_0x0e92:
            r10 = 0
            goto L_0x0e8f
        L_0x0e94:
            com.google.android.gms.internal.ads.zzajp r0 = new com.google.android.gms.internal.ads.zzajp
            r32 = r0
            int r33 = r35.zza
            long r35 = r24.zza
            long r41 = r24.zzb
            int r6 = r4.zzd
            r44 = r6
            com.google.android.gms.internal.ads.zzajq[] r6 = r4.zza
            r45 = r6
            int r4 = r4.zzc
            r46 = r4
            r34 = r17
            r32.<init>(r33, r34, r35, r37, r39, r41, r43, r44, r45, r46, r47, r48)
            r4 = r84
        L_0x0eb7:
            java.lang.Object r0 = r4.apply(r0)
            com.google.android.gms.internal.ads.zzajp r0 = (com.google.android.gms.internal.ads.zzajp) r0
            if (r0 == 0) goto L_0x0eea
            r6 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.gms.internal.ads.zzfc r1 = r1.zza(r6)
            r1.getClass()
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.gms.internal.ads.zzfc r1 = r1.zza(r7)
            r1.getClass()
            r8 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.gms.internal.ads.zzfc r1 = r1.zza(r8)
            r1.getClass()
            r9 = r78
            com.google.android.gms.internal.ads.zzajs r0 = zze(r0, r1, r9)
            r1 = r61
            r1.add(r0)
        L_0x0ee8:
            r0 = 1
            goto L_0x0ef8
        L_0x0eea:
            r9 = r78
            r1 = r61
            r6 = 1835297121(0x6d646961, float:4.4181236E27)
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            r8 = 1937007212(0x7374626c, float:1.9362132E31)
            goto L_0x0ee8
        L_0x0ef8:
            int r11 = r21 + 1
            r0 = r77
            r8 = r3
            r3 = r6
            r9 = r11
            r12 = r18
            r15 = r49
            r13 = r50
            r14 = r51
            r11 = r81
            r6 = r1
            goto L_0x0018
        L_0x0f0c:
            java.lang.String r0 = "Malformed sample table (stbl) missing sample description (stsd)"
            r1 = 0
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r1)
            throw r0
        L_0x0f14:
            r1 = r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzf(com.google.android.gms.internal.ads.zzfc, com.google.android.gms.internal.ads.zzaej, long, com.google.android.gms.internal.ads.zzs, boolean, boolean, com.google.android.gms.internal.ads.zzfve):java.util.List");
    }

    public static void zzg(zzen zzen) {
        int zzc = zzen.zzc();
        zzen.zzM(4);
        if (zzen.zzg() != 1751411826) {
            zzc += 4;
        }
        zzen.zzL(zzc);
    }

    private static int zzh(zzen zzen) {
        int zzm = zzen.zzm();
        int i = zzm & 127;
        while ((zzm & 128) == 128) {
            zzm = zzen.zzm();
            i = (i << 7) | (zzm & 127);
        }
        return i;
    }

    private static int zzi(zzen zzen) {
        zzen.zzL(16);
        return zzen.zzg();
    }

    @Nullable
    private static Pair zzj(zzen zzen, int i, int i2) throws zzaz {
        Pair pair;
        Integer num;
        zzajq zzajq;
        int i3;
        int i4;
        byte[] bArr;
        zzen zzen2 = zzen;
        int zzc = zzen.zzc();
        while (zzc - i < i2) {
            zzen2.zzL(zzc);
            int zzg = zzen.zzg();
            boolean z = true;
            zzadz.zzc(zzg > 0, "childAtomSize must be positive");
            if (zzen.zzg() == 1936289382) {
                int i5 = zzc + 8;
                int i6 = 0;
                int i7 = -1;
                String str = null;
                Integer num2 = null;
                while (i5 - zzc < zzg) {
                    zzen2.zzL(i5);
                    int zzg2 = zzen.zzg();
                    int zzg3 = zzen.zzg();
                    if (zzg3 == 1718775137) {
                        num2 = Integer.valueOf(zzen.zzg());
                    } else if (zzg3 == 1935894637) {
                        zzen2.zzM(4);
                        str = zzen2.zzB(4, StandardCharsets.UTF_8);
                    } else if (zzg3 == 1935894633) {
                        i7 = i5;
                        i6 = zzg2;
                    }
                    i5 += zzg2;
                }
                if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
                    zzadz.zzc(num2 != null, "frma atom is mandatory");
                    zzadz.zzc(i7 != -1, "schi atom is mandatory");
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = num2;
                            zzajq = null;
                            break;
                        }
                        zzen2.zzL(i8);
                        int zzg4 = zzen.zzg();
                        if (zzen.zzg() == 1952804451) {
                            int zza2 = zza(zzen.zzg());
                            zzen2.zzM(1);
                            if (zza2 == 0) {
                                zzen2.zzM(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int zzm = zzen.zzm();
                                i4 = zzm & 15;
                                i3 = (zzm & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z2 = zzen.zzm() == 1;
                            int zzm2 = zzen.zzm();
                            byte[] bArr2 = new byte[16];
                            zzen2.zzH(bArr2, 0, 16);
                            if (!z2 || zzm2 != 0) {
                                bArr = null;
                            } else {
                                int zzm3 = zzen.zzm();
                                byte[] bArr3 = new byte[zzm3];
                                zzen2.zzH(bArr3, 0, zzm3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zzajq = new zzajq(z2, str, zzm2, bArr2, i3, i4, bArr);
                        } else {
                            Integer num3 = num2;
                            i8 += zzg4;
                        }
                    }
                    if (zzajq == null) {
                        z = false;
                    }
                    zzadz.zzc(z, "tenc atom is mandatory");
                    String str2 = zzex.zza;
                    pair = Pair.create(num, zzajq);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            zzc += zzg;
        }
        return null;
    }

    private static zzk zzk(zzen zzen) {
        zzi zzi = new zzi();
        byte[] zzN = zzen.zzN();
        zzem zzem = new zzem(zzN, zzN.length);
        zzem.zzl(zzen.zzc() * 8);
        zzem.zzo(1);
        int zzd = zzem.zzd(8);
        for (int i = 0; i < zzd; i++) {
            zzem.zzo(1);
            int zzd2 = zzem.zzd(8);
            for (int i2 = 0; i2 < zzd2; i2++) {
                zzem.zzn(6);
                boolean zzp = zzem.zzp();
                zzem.zzm();
                zzem.zzo(11);
                zzem.zzn(4);
                int zzd3 = zzem.zzd(4) + 8;
                zzi.zzf(zzd3);
                zzi.zza(zzd3);
                zzem.zzo(1);
                if (zzp) {
                    int zzd4 = zzem.zzd(8);
                    int zzd5 = zzem.zzd(8);
                    zzem.zzo(1);
                    boolean zzp2 = zzem.zzp();
                    zzi.zzc(zzk.zza(zzd4));
                    zzi.zzb(true != zzp2 ? 2 : 1);
                    zzi.zzd(zzk.zzb(zzd5));
                }
            }
        }
        return zzi.zzg();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0141, code lost:
        if (r6 == 1) goto L_0x014b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzk zzl(com.google.android.gms.internal.ads.zzen r15) {
        /*
            com.google.android.gms.internal.ads.zzi r0 = new com.google.android.gms.internal.ads.zzi
            r0.<init>()
            com.google.android.gms.internal.ads.zzem r1 = new com.google.android.gms.internal.ads.zzem
            byte[] r2 = r15.zzN()
            int r3 = r2.length
            r1.<init>(r2, r3)
            int r15 = r15.zzc()
            r2 = 8
            int r15 = r15 * r2
            r1.zzl(r15)
            r15 = 1
            r1.zzo(r15)
            r3 = 3
            int r4 = r1.zzd(r3)
            r5 = 6
            r1.zzn(r5)
            boolean r5 = r1.zzp()
            boolean r6 = r1.zzp()
            r7 = 12
            r8 = 10
            r9 = 0
            r10 = 2
            if (r4 != r10) goto L_0x0045
            if (r5 == 0) goto L_0x0043
            if (r15 == r6) goto L_0x003b
            goto L_0x003c
        L_0x003b:
            r8 = r7
        L_0x003c:
            r0.zzf(r8)
            r0.zza(r8)
            goto L_0x0050
        L_0x0043:
            r5 = r9
            r4 = r10
        L_0x0045:
            if (r4 > r10) goto L_0x0050
            if (r15 == r5) goto L_0x004a
            r8 = r2
        L_0x004a:
            r0.zzf(r8)
            r0.zza(r8)
        L_0x0050:
            r4 = 13
            r1.zzn(r4)
            r1.zzm()
            r5 = 4
            int r6 = r1.zzd(r5)
            java.lang.String r8 = "BoxParsers"
            if (r6 == r15) goto L_0x0077
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported obu_type: "
            r15.<init>(r1)
            r15.append(r6)
            java.lang.String r15 = r15.toString()
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x0077:
            boolean r6 = r1.zzp()
            if (r6 == 0) goto L_0x0087
            java.lang.String r15 = "Unsupported obu_extension_flag"
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x0087:
            boolean r6 = r1.zzp()
            r1.zzm()
            if (r6 == 0) goto L_0x00a3
            int r6 = r1.zzd(r2)
            r11 = 127(0x7f, float:1.78E-43)
            if (r6 > r11) goto L_0x0099
            goto L_0x00a3
        L_0x0099:
            java.lang.String r15 = "Excessive obu_size"
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x00a3:
            int r6 = r1.zzd(r3)
            r1.zzm()
            boolean r11 = r1.zzp()
            if (r11 == 0) goto L_0x00ba
            java.lang.String r15 = "Unsupported reduced_still_picture_header"
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x00ba:
            boolean r11 = r1.zzp()
            if (r11 == 0) goto L_0x00ca
            java.lang.String r15 = "Unsupported timing_info_present_flag"
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x00ca:
            boolean r11 = r1.zzp()
            if (r11 == 0) goto L_0x00da
            java.lang.String r15 = "Unsupported initial_display_delay_present_flag"
            com.google.android.gms.internal.ads.zzea.zze(r8, r15)
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        L_0x00da:
            r8 = 5
            int r11 = r1.zzd(r8)
            r12 = r9
        L_0x00e0:
            r13 = 7
            if (r12 > r11) goto L_0x00f2
            r1.zzn(r7)
            int r14 = r1.zzd(r8)
            if (r14 <= r13) goto L_0x00ef
            r1.zzm()
        L_0x00ef:
            int r12 = r12 + 1
            goto L_0x00e0
        L_0x00f2:
            int r7 = r1.zzd(r5)
            int r5 = r1.zzd(r5)
            int r7 = r7 + r15
            r1.zzn(r7)
            int r5 = r5 + r15
            r1.zzn(r5)
            boolean r5 = r1.zzp()
            if (r5 == 0) goto L_0x010b
            r1.zzn(r13)
        L_0x010b:
            r1.zzn(r13)
            boolean r5 = r1.zzp()
            if (r5 == 0) goto L_0x0117
            r1.zzn(r10)
        L_0x0117:
            boolean r7 = r1.zzp()
            if (r7 == 0) goto L_0x011e
            goto L_0x0124
        L_0x011e:
            int r7 = r1.zzd(r15)
            if (r7 <= 0) goto L_0x012d
        L_0x0124:
            boolean r7 = r1.zzp()
            if (r7 != 0) goto L_0x012d
            r1.zzn(r15)
        L_0x012d:
            if (r5 == 0) goto L_0x0132
            r1.zzn(r3)
        L_0x0132:
            r1.zzn(r3)
            boolean r3 = r1.zzp()
            if (r6 != r10) goto L_0x0141
            if (r3 == 0) goto L_0x0144
            r1.zzm()
            goto L_0x0144
        L_0x0141:
            if (r6 != r15) goto L_0x0144
            goto L_0x014b
        L_0x0144:
            boolean r3 = r1.zzp()
            if (r3 == 0) goto L_0x014b
            r9 = r15
        L_0x014b:
            boolean r3 = r1.zzp()
            if (r3 == 0) goto L_0x0185
            int r3 = r1.zzd(r2)
            int r5 = r1.zzd(r2)
            int r2 = r1.zzd(r2)
            if (r9 != 0) goto L_0x016b
            if (r3 != r15) goto L_0x016b
            if (r5 != r4) goto L_0x016a
            if (r2 != 0) goto L_0x0168
            r1 = r15
            r3 = r1
            goto L_0x0170
        L_0x0168:
            r3 = r15
            goto L_0x016c
        L_0x016a:
            r3 = r15
        L_0x016b:
            r4 = r5
        L_0x016c:
            int r1 = r1.zzd(r15)
        L_0x0170:
            int r2 = com.google.android.gms.internal.ads.zzk.zza(r3)
            r0.zzc(r2)
            if (r1 != r15) goto L_0x017a
            goto L_0x017b
        L_0x017a:
            r15 = r10
        L_0x017b:
            r0.zzb(r15)
            int r15 = com.google.android.gms.internal.ads.zzk.zzb(r4)
            r0.zzd(r15)
        L_0x0185:
            com.google.android.gms.internal.ads.zzk r15 = r0.zzg()
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzl(com.google.android.gms.internal.ads.zzen):com.google.android.gms.internal.ads.zzk");
    }

    @Nullable
    private static zzav zzm(zzen zzen) {
        short zzE = zzen.zzE();
        zzen.zzM(2);
        String zzB = zzen.zzB(zzE, StandardCharsets.UTF_8);
        int max = Math.max(zzB.lastIndexOf(43), zzB.lastIndexOf(45));
        try {
            return new zzav(C.TIME_UNSET, new zzfg(Float.parseFloat(zzB.substring(0, max)), Float.parseFloat(zzB.substring(max, zzB.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzail zzn(zzen zzen, int i) {
        zzen.zzL(i + 8);
        zzen.zzM(4);
        return new zzail(zzen.zzu(), zzen.zzu());
    }

    private static zzain zzo(zzen zzen, int i) {
        zzen.zzL(i + 12);
        zzen.zzM(1);
        zzh(zzen);
        zzen.zzM(2);
        int zzm = zzen.zzm();
        if ((zzm & 128) != 0) {
            zzen.zzM(2);
        }
        if ((zzm & 64) != 0) {
            zzen.zzM(zzen.zzm());
        }
        if ((zzm & 32) != 0) {
            zzen.zzM(2);
        }
        zzen.zzM(1);
        zzh(zzen);
        String zzd = zzay.zzd(zzen.zzm());
        if (MimeTypes.AUDIO_MPEG.equals(zzd) || MimeTypes.AUDIO_DTS.equals(zzd) || MimeTypes.AUDIO_DTS_HD.equals(zzd)) {
            return new zzain(zzd, (byte[]) null, -1, -1);
        }
        zzen.zzM(4);
        long zzu = zzen.zzu();
        long zzu2 = zzen.zzu();
        zzen.zzM(1);
        int zzh = zzh(zzen);
        byte[] bArr = new byte[zzh];
        zzen.zzH(bArr, 0, zzh);
        return new zzain(zzd, bArr, zzu2 <= 0 ? -1 : zzu2, zzu > 0 ? zzu : -1);
    }

    private static ByteBuffer zzp() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARNING: Removed duplicated region for block: B:129:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x04a5  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0559 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:294:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void zzq(com.google.android.gms.internal.ads.zzen r28, int r29, int r30, int r31, int r32, @androidx.annotation.Nullable java.lang.String r33, boolean r34, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r35, com.google.android.gms.internal.ads.zzais r36, int r37) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r35
            r7 = r36
            r10 = 1
            r12 = 16
            int r13 = r2 + 16
            r0.zzL(r13)
            r13 = 6
            r14 = 8
            if (r34 == 0) goto L_0x0027
            int r16 = r28.zzq()
            r0.zzM(r13)
            r11 = r16
            goto L_0x002b
        L_0x0027:
            r0.zzM(r14)
            r11 = 0
        L_0x002b:
            r17 = 268435456(0x10000000, float:2.5243549E-29)
            r18 = 3
            r8 = 32
            r9 = 4
            r15 = 2
            if (r11 == 0) goto L_0x008f
            if (r11 != r10) goto L_0x0038
            goto L_0x008f
        L_0x0038:
            if (r11 != r15) goto L_0x05b6
            r0.zzM(r12)
            long r19 = r28.zzt()
            double r19 = java.lang.Double.longBitsToDouble(r19)
            long r12 = java.lang.Math.round(r19)
            int r11 = (int) r12
            int r12 = r28.zzp()
            r0.zzM(r9)
            int r13 = r28.zzp()
            int r19 = r28.zzp()
            r20 = r19 & 1
            r19 = r19 & 2
            if (r20 != 0) goto L_0x0087
            if (r13 != r14) goto L_0x0064
            r9 = r18
            goto L_0x008a
        L_0x0064:
            r9 = 16
            if (r13 != r9) goto L_0x006f
            if (r19 == 0) goto L_0x006d
            r9 = r17
            goto L_0x008a
        L_0x006d:
            r9 = r15
            goto L_0x008a
        L_0x006f:
            r9 = 24
            if (r13 != r9) goto L_0x007b
            if (r19 == 0) goto L_0x0078
            r9 = 1342177280(0x50000000, float:8.5899346E9)
            goto L_0x008a
        L_0x0078:
            r9 = 21
            goto L_0x008a
        L_0x007b:
            if (r13 != r8) goto L_0x0085
            if (r19 == 0) goto L_0x0082
            r9 = 1610612736(0x60000000, float:3.6893488E19)
            goto L_0x008a
        L_0x0082:
            r9 = 22
            goto L_0x008a
        L_0x0085:
            r9 = -1
            goto L_0x008a
        L_0x0087:
            if (r13 != r8) goto L_0x0085
            r9 = 4
        L_0x008a:
            r0.zzM(r14)
            r13 = 0
            goto L_0x00b2
        L_0x008f:
            int r9 = r28.zzq()
            r12 = 6
            r0.zzM(r12)
            int r12 = r28.zzn()
            int r13 = r28.zzc()
            int r13 = r13 + -4
            r0.zzL(r13)
            int r13 = r28.zzg()
            if (r11 != r10) goto L_0x00af
            r11 = 16
            r0.zzM(r11)
        L_0x00af:
            r11 = r12
            r12 = r9
            r9 = -1
        L_0x00b2:
            r8 = 1935764850(0x73616d72, float:1.7860208E31)
            r15 = 1935767394(0x73617762, float:1.7863284E31)
            r10 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r1 != r10) goto L_0x00c0
            r11 = -1
            r12 = -1
            goto L_0x00cd
        L_0x00c0:
            if (r1 != r8) goto L_0x00c6
            r11 = 8000(0x1f40, float:1.121E-41)
        L_0x00c4:
            r12 = 1
            goto L_0x00cd
        L_0x00c6:
            if (r1 != r15) goto L_0x00cd
            r1 = 16000(0x3e80, float:2.2421E-41)
            r11 = r1
            r1 = r15
            goto L_0x00c4
        L_0x00cd:
            int r14 = r28.zzc()
            r10 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r1 != r10) goto L_0x00fe
            android.util.Pair r1 = zzj(r0, r2, r3)
            if (r1 == 0) goto L_0x00fa
            java.lang.Object r10 = r1.first
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            if (r6 != 0) goto L_0x00e8
            r6 = 0
            goto L_0x00f2
        L_0x00e8:
            java.lang.Object r15 = r1.second
            com.google.android.gms.internal.ads.zzajq r15 = (com.google.android.gms.internal.ads.zzajq) r15
            java.lang.String r15 = r15.zzb
            com.google.android.gms.internal.ads.zzs r6 = r6.zzb(r15)
        L_0x00f2:
            com.google.android.gms.internal.ads.zzajq[] r15 = r7.zza
            java.lang.Object r1 = r1.second
            com.google.android.gms.internal.ads.zzajq r1 = (com.google.android.gms.internal.ads.zzajq) r1
            r15[r37] = r1
        L_0x00fa:
            r1 = r10
            r0.zzL(r14)
        L_0x00fe:
            r10 = 1633889587(0x61632d33, float:2.6191674E20)
            java.lang.String r15 = "audio/mhm1"
            java.lang.String r24 = "audio/raw"
            if (r1 != r10) goto L_0x010e
            java.lang.String r8 = "audio/ac3"
        L_0x0109:
            r10 = r1
            r17 = r9
            goto L_0x01df
        L_0x010e:
            r10 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r1 != r10) goto L_0x0116
            java.lang.String r8 = "audio/eac3"
            goto L_0x0109
        L_0x0116:
            r10 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r1 != r10) goto L_0x011e
            java.lang.String r8 = "audio/ac4"
            goto L_0x0109
        L_0x011e:
            r10 = 1685353315(0x64747363, float:1.803728E22)
            if (r1 != r10) goto L_0x0126
            java.lang.String r8 = "audio/vnd.dts"
            goto L_0x0109
        L_0x0126:
            r10 = 1685353320(0x64747368, float:1.8037286E22)
            if (r1 == r10) goto L_0x01db
            r10 = 1685353324(0x6474736c, float:1.803729E22)
            if (r1 != r10) goto L_0x0132
            goto L_0x01db
        L_0x0132:
            r10 = 1685353317(0x64747365, float:1.8037282E22)
            if (r1 != r10) goto L_0x013a
            java.lang.String r8 = "audio/vnd.dts.hd;profile=lbr"
            goto L_0x0109
        L_0x013a:
            r10 = 1685353336(0x64747378, float:1.8037304E22)
            if (r1 != r10) goto L_0x0142
            java.lang.String r8 = "audio/vnd.dts.uhd;profile=p2"
            goto L_0x0109
        L_0x0142:
            if (r1 != r8) goto L_0x0147
            java.lang.String r8 = "audio/3gpp"
            goto L_0x0109
        L_0x0147:
            r8 = 1935767394(0x73617762, float:1.7863284E31)
            if (r1 != r8) goto L_0x014f
            java.lang.String r8 = "audio/amr-wb"
            goto L_0x0109
        L_0x014f:
            r8 = 1936684916(0x736f7774, float:1.89725E31)
            if (r1 != r8) goto L_0x015b
        L_0x0154:
            r10 = r1
            r8 = r24
            r17 = 2
            goto L_0x01df
        L_0x015b:
            r8 = 1953984371(0x74776f73, float:7.841539E31)
            if (r1 != r8) goto L_0x0165
            r10 = r1
        L_0x0161:
            r8 = r24
            goto L_0x01df
        L_0x0165:
            r8 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r1 != r8) goto L_0x0172
            r8 = -1
            if (r9 != r8) goto L_0x016e
            goto L_0x0154
        L_0x016e:
            r10 = r1
            r17 = r9
            goto L_0x0161
        L_0x0172:
            r8 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r1 == r8) goto L_0x01d7
            r8 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r1 != r8) goto L_0x017e
            goto L_0x01d7
        L_0x017e:
            r8 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r1 != r8) goto L_0x0186
            java.lang.String r8 = "audio/mha1"
            goto L_0x0109
        L_0x0186:
            r8 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r1 != r8) goto L_0x0190
            r10 = r1
            r17 = r9
            r8 = r15
            goto L_0x01df
        L_0x0190:
            r8 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r1 != r8) goto L_0x0199
            java.lang.String r8 = "audio/alac"
            goto L_0x0109
        L_0x0199:
            r8 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r1 != r8) goto L_0x01a2
            java.lang.String r8 = "audio/g711-alaw"
            goto L_0x0109
        L_0x01a2:
            r8 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r1 != r8) goto L_0x01ab
            java.lang.String r8 = "audio/g711-mlaw"
            goto L_0x0109
        L_0x01ab:
            r8 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r1 != r8) goto L_0x01b4
            java.lang.String r8 = "audio/opus"
            goto L_0x0109
        L_0x01b4:
            r8 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r1 != r8) goto L_0x01bd
            java.lang.String r8 = "audio/flac"
            goto L_0x0109
        L_0x01bd:
            r8 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r1 != r8) goto L_0x01c6
            java.lang.String r8 = "audio/true-hd"
            goto L_0x0109
        L_0x01c6:
            r8 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r1 != r8) goto L_0x01d2
            java.lang.String r1 = "audio/iamf"
            r10 = r8
            r17 = r9
            r8 = r1
            goto L_0x01df
        L_0x01d2:
            r10 = r1
            r17 = r9
            r8 = 0
            goto L_0x01df
        L_0x01d7:
            java.lang.String r8 = "audio/mpeg"
            goto L_0x0109
        L_0x01db:
            java.lang.String r8 = "audio/vnd.dts.hd"
            goto L_0x0109
        L_0x01df:
            r37 = 0
            r1 = 0
            r22 = 0
            r23 = 0
        L_0x01e6:
            int r9 = r14 - r2
            if (r9 >= r3) goto L_0x0554
            r0.zzL(r14)
            int r9 = r28.zzg()
            if (r9 <= 0) goto L_0x01f5
            r2 = 1
            goto L_0x01f6
        L_0x01f5:
            r2 = 0
        L_0x01f6:
            java.lang.String r3 = "childAtomSize must be positive"
            com.google.android.gms.internal.ads.zzadz.zzc(r2, r3)
            int r2 = r28.zzg()
            r25 = r11
            r11 = 1835557187(0x6d686143, float:4.4948815E27)
            if (r2 != r11) goto L_0x025f
            r11 = 8
            int r2 = r14 + 8
            r0.zzL(r2)
            r2 = 1
            r0.zzM(r2)
            int r3 = r28.zzm()
            r0.zzM(r2)
            boolean r2 = java.util.Objects.equals(r8, r15)
            if (r2 == 0) goto L_0x022d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "mhm1.%02X"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            goto L_0x023b
        L_0x022d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "mha1.%02X"
            java.lang.String r2 = java.lang.String.format(r3, r2)
        L_0x023b:
            int r3 = r28.zzq()
            byte[] r11 = new byte[r3]
            r26 = r15
            r15 = 0
            r0.zzH(r11, r15, r3)
            if (r1 != 0) goto L_0x0254
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r11)
        L_0x024d:
            r11 = r25
            r25 = r10
            r10 = r15
            goto L_0x0545
        L_0x0254:
            java.lang.Object r1 = r1.get(r15)
            byte[] r1 = (byte[]) r1
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzp(r11, r1)
            goto L_0x024d
        L_0x025f:
            r26 = r15
            r15 = 0
            r11 = 1835557200(0x6d686150, float:4.4948854E27)
            if (r2 != r11) goto L_0x029c
            r11 = 8
            int r2 = r14 + 8
            r0.zzL(r2)
            int r2 = r28.zzm()
            if (r2 <= 0) goto L_0x0295
            byte[] r3 = new byte[r2]
            r0.zzH(r3, r15, r2)
            if (r1 != 0) goto L_0x0282
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r3)
            r2 = r37
            goto L_0x024d
        L_0x0282:
            java.lang.Object r1 = r1.get(r15)
            byte[] r1 = (byte[]) r1
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzp(r1, r3)
        L_0x028c:
            r2 = r37
            r11 = r25
        L_0x0290:
            r25 = r10
            r10 = 0
            goto L_0x0545
        L_0x0295:
            r3 = r25
            r25 = r10
            r10 = r15
            goto L_0x0542
        L_0x029c:
            r11 = 1702061171(0x65736473, float:7.183675E22)
            if (r2 == r11) goto L_0x049e
            if (r34 == 0) goto L_0x02e2
            r11 = 2002876005(0x77617665, float:4.5729223E33)
            if (r2 != r11) goto L_0x02e2
            int r2 = r28.zzc()
            if (r2 < r14) goto L_0x02b1
            r11 = 1
        L_0x02af:
            r15 = 0
            goto L_0x02b3
        L_0x02b1:
            r11 = 0
            goto L_0x02af
        L_0x02b3:
            com.google.android.gms.internal.ads.zzadz.zzc(r11, r15)
        L_0x02b6:
            int r11 = r2 - r14
            if (r11 >= r9) goto L_0x02de
            r0.zzL(r2)
            int r11 = r28.zzg()
            if (r11 <= 0) goto L_0x02c5
            r15 = 1
            goto L_0x02c6
        L_0x02c5:
            r15 = 0
        L_0x02c6:
            com.google.android.gms.internal.ads.zzadz.zzc(r15, r3)
            int r15 = r28.zzg()
            r27 = r3
            r3 = 1702061171(0x65736473, float:7.183675E22)
            if (r15 == r3) goto L_0x02d8
            int r2 = r2 + r11
            r3 = r27
            goto L_0x02b6
        L_0x02d8:
            r3 = r25
        L_0x02da:
            r11 = -1
            r15 = 2
            goto L_0x04a3
        L_0x02de:
            r3 = r25
            r2 = -1
            goto L_0x02da
        L_0x02e2:
            r3 = 1702061171(0x65736473, float:7.183675E22)
            r11 = 1651798644(0x62747274, float:1.1273132E21)
            if (r2 != r11) goto L_0x02ef
            com.google.android.gms.internal.ads.zzail r23 = zzn(r0, r14)
            goto L_0x028c
        L_0x02ef:
            r11 = 1684103987(0x64616333, float:1.6630662E22)
            if (r2 != r11) goto L_0x030c
            r11 = 8
            int r2 = r14 + 8
            r0.zzL(r2)
            java.lang.String r2 = java.lang.Integer.toString(r32)
            com.google.android.gms.internal.ads.zzz r2 = com.google.android.gms.internal.ads.zzacu.zzc(r0, r2, r5, r6)
            r7.zzb = r2
        L_0x0305:
            r3 = r25
        L_0x0307:
            r25 = r10
            r10 = 0
            goto L_0x0542
        L_0x030c:
            r11 = 8
            r15 = 1684366131(0x64656333, float:1.692581E22)
            if (r2 != r15) goto L_0x0323
            int r2 = r14 + 8
            r0.zzL(r2)
            java.lang.String r2 = java.lang.Integer.toString(r32)
            com.google.android.gms.internal.ads.zzz r2 = com.google.android.gms.internal.ads.zzacu.zzd(r0, r2, r5, r6)
            r7.zzb = r2
            goto L_0x0305
        L_0x0323:
            r15 = 1684103988(0x64616334, float:1.6630663E22)
            if (r2 != r15) goto L_0x0338
            int r2 = r14 + 8
            r0.zzL(r2)
            java.lang.String r2 = java.lang.Integer.toString(r32)
            com.google.android.gms.internal.ads.zzz r2 = com.google.android.gms.internal.ads.zzacy.zza(r0, r2, r5, r6)
            r7.zzb = r2
            goto L_0x0305
        L_0x0338:
            r11 = 1684892784(0x646d6c70, float:1.7518768E22)
            if (r2 != r11) goto L_0x035c
            if (r13 <= 0) goto L_0x0348
            r2 = r37
            r25 = r10
            r11 = r13
            r10 = 0
            r12 = 2
            goto L_0x0545
        L_0x0348:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid sample rate for Dolby TrueHD MLP stream: "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r11 = 0
            com.google.android.gms.internal.ads.zzaz r0 = com.google.android.gms.internal.ads.zzaz.zza(r0, r11)
            throw r0
        L_0x035c:
            r11 = 0
            r15 = 1684305011(0x64647473, float:1.6856995E22)
            if (r2 == r15) goto L_0x0367
            r15 = 1969517683(0x75647473, float:2.8960097E32)
            if (r2 != r15) goto L_0x036c
        L_0x0367:
            r11 = 32
            r15 = 2
            goto L_0x047d
        L_0x036c:
            r15 = 1682927731(0x644f7073, float:1.5306315E22)
            if (r2 != r15) goto L_0x038c
            r15 = 8
            int r1 = r14 + 8
            int r2 = r9 + -8
            byte[] r3 = zzb
            int r11 = r3.length
            int r15 = r11 + r2
            byte[] r3 = java.util.Arrays.copyOf(r3, r15)
            r0.zzL(r1)
            r0.zzH(r3, r11, r2)
            java.util.List r1 = com.google.android.gms.internal.ads.zzaeq.zze(r3)
            goto L_0x028c
        L_0x038c:
            r3 = 1684425825(0x64664c61, float:1.6993019E22)
            if (r2 != r3) goto L_0x03b9
            int r1 = r14 + 12
            int r2 = r9 + -12
            int r3 = r9 + -8
            byte[] r3 = new byte[r3]
            r11 = 102(0x66, float:1.43E-43)
            r15 = 0
            r3[r15] = r11
            r11 = 76
            r15 = 1
            r3[r15] = r11
            r11 = 97
            r15 = 2
            r3[r15] = r11
            r11 = 67
            r3[r18] = r11
            r0.zzL(r1)
            r11 = 4
            r0.zzH(r3, r11, r2)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r3)
            goto L_0x028c
        L_0x03b9:
            r3 = 1634492771(0x616c6163, float:2.7252807E20)
            r11 = 4
            r15 = 2
            if (r2 != r3) goto L_0x0410
            int r1 = r14 + 12
            int r2 = r9 + -12
            byte[] r12 = new byte[r2]
            r0.zzL(r1)
            r1 = 0
            r0.zzH(r12, r1, r2)
            int r1 = com.google.android.gms.internal.ads.zzdk.zza
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            r1.<init>((byte[]) r12)
            r2 = 9
            r1.zzL(r2)
            int r2 = r1.zzm()
            r3 = 20
            r1.zzL(r3)
            int r1 = r1.zzp()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.google.android.gms.internal.ads.zzfyq r3 = com.google.android.gms.internal.ads.zzfyq.zzo(r12)
            r12 = r1
            r11 = r2
            r1 = r3
            r25 = r10
            r10 = 0
        L_0x040c:
            r2 = r37
            goto L_0x0545
        L_0x0410:
            r3 = 1767990114(0x69616362, float:1.7029852E25)
            if (r2 != r3) goto L_0x0430
            r3 = 9
            int r1 = r14 + 9
            r0.zzL(r1)
            long r1 = r28.zzv()
            int r1 = com.google.android.gms.internal.ads.zzgbt.zzb(r1)
            byte[] r2 = new byte[r1]
            r3 = 0
            r0.zzH(r2, r3, r1)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r2)
            goto L_0x028c
        L_0x0430:
            r3 = 1885564227(0x70636d43, float:2.8154075E29)
            if (r2 != r3) goto L_0x0305
            int r2 = r14 + 12
            r0.zzL(r2)
            int r2 = r28.zzm()
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L_0x0445
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            goto L_0x0447
        L_0x0445:
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
        L_0x0447:
            int r3 = r28.zzm()
            r11 = 1768973165(0x6970636d, float:1.8163233E25)
            if (r10 != r11) goto L_0x0458
            int r2 = com.google.android.gms.internal.ads.zzex.zzn(r3, r2)
            r3 = -1
            r11 = 32
            goto L_0x0471
        L_0x0458:
            r11 = 1718641517(0x6670636d, float:2.8380051E23)
            if (r10 != r11) goto L_0x046c
            r11 = 32
            if (r3 != r11) goto L_0x046e
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x046e
            r2 = 4
        L_0x046a:
            r3 = -1
            goto L_0x0471
        L_0x046c:
            r11 = 32
        L_0x046e:
            r2 = r17
            goto L_0x046a
        L_0x0471:
            r17 = r2
            if (r2 == r3) goto L_0x0477
            r8 = r24
        L_0x0477:
            r11 = r25
            r2 = r37
            goto L_0x0290
        L_0x047d:
            com.google.android.gms.internal.ads.zzx r2 = new com.google.android.gms.internal.ads.zzx
            r2.<init>()
            r2.zzR(r4)
            r2.zzah(r8)
            r2.zzD(r12)
            r3 = r25
            r2.zzai(r3)
            r2.zzL(r6)
            r2.zzW(r5)
            com.google.android.gms.internal.ads.zzz r2 = r2.zzan()
            r7.zzb = r2
            goto L_0x0307
        L_0x049e:
            r3 = r25
            r15 = 2
            r2 = r14
            r11 = -1
        L_0x04a3:
            if (r2 == r11) goto L_0x0307
            com.google.android.gms.internal.ads.zzain r22 = zzo(r0, r2)
            java.lang.String r2 = r22.zza
            byte[] r8 = r22.zzb
            if (r8 == 0) goto L_0x053e
            java.lang.String r1 = "audio/vorbis"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x051e
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            r1.<init>((byte[]) r8)
            r11 = 1
            r1.zzM(r11)
            r15 = 0
        L_0x04c5:
            int r21 = r1.zza()
            if (r21 <= 0) goto L_0x04df
            int r0 = r1.zzf()
            r25 = r10
            r10 = 255(0xff, float:3.57E-43)
            if (r0 != r10) goto L_0x04e3
            r1.zzM(r11)
            int r15 = r15 + r10
            r0 = r28
            r10 = r25
            r11 = 1
            goto L_0x04c5
        L_0x04df:
            r25 = r10
            r10 = 255(0xff, float:3.57E-43)
        L_0x04e3:
            int r0 = r1.zzm()
            int r0 = r0 + r15
            r15 = 0
        L_0x04e9:
            int r11 = r1.zza()
            if (r11 <= 0) goto L_0x04fb
            int r11 = r1.zzf()
            if (r11 != r10) goto L_0x04fb
            r11 = 1
            r1.zzM(r11)
            int r15 = r15 + r10
            goto L_0x04e9
        L_0x04fb:
            r11 = 1
            int r16 = r1.zzm()
            int r16 = r16 + r15
            byte[] r15 = new byte[r0]
            int r1 = r1.zzc()
            r10 = 0
            java.lang.System.arraycopy(r8, r1, r15, r10, r0)
            int r1 = r1 + r0
            int r0 = r8.length
            int r1 = r1 + r16
            int r0 = r0 - r1
            byte[] r11 = new byte[r0]
            java.lang.System.arraycopy(r8, r1, r11, r10, r0)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzp(r15, r11)
        L_0x051a:
            r8 = r2
            r11 = r3
            goto L_0x040c
        L_0x051e:
            r25 = r10
            r10 = 0
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0534
            com.google.android.gms.internal.ads.zzacp r0 = com.google.android.gms.internal.ads.zzacr.zza(r8)
            int r11 = r0.zza
            int r12 = r0.zzb
            java.lang.String r0 = r0.zzc
            goto L_0x0537
        L_0x0534:
            r0 = r37
            r11 = r3
        L_0x0537:
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r8)
            r8 = r2
            r2 = r0
            goto L_0x0545
        L_0x053e:
            r25 = r10
            r10 = 0
            goto L_0x051a
        L_0x0542:
            r2 = r37
            r11 = r3
        L_0x0545:
            int r14 = r14 + r9
            r0 = r28
            r3 = r31
            r37 = r2
            r10 = r25
            r15 = r26
            r2 = r30
            goto L_0x01e6
        L_0x0554:
            r3 = r11
            com.google.android.gms.internal.ads.zzz r0 = r7.zzb
            if (r0 != 0) goto L_0x05b6
            if (r8 == 0) goto L_0x05b6
            com.google.android.gms.internal.ads.zzx r0 = new com.google.android.gms.internal.ads.zzx
            r0.<init>()
            r0.zzR(r4)
            r0.zzah(r8)
            r2 = r37
            r0.zzE(r2)
            r0.zzD(r12)
            r0.zzai(r3)
            r2 = r17
            r0.zzab(r2)
            r0.zzT(r1)
            r0.zzL(r6)
            r0.zzW(r5)
            if (r22 == 0) goto L_0x0598
            long r1 = r22.zzc
            int r1 = com.google.android.gms.internal.ads.zzgbt.zzf(r1)
            r0.zzC(r1)
            long r1 = r22.zzd
            int r1 = com.google.android.gms.internal.ads.zzgbt.zzf(r1)
            r0.zzac(r1)
            goto L_0x05b0
        L_0x0598:
            if (r23 == 0) goto L_0x05b0
            long r1 = r23.zza
            int r1 = com.google.android.gms.internal.ads.zzgbt.zzf(r1)
            r0.zzC(r1)
            long r1 = r23.zzb
            int r1 = com.google.android.gms.internal.ads.zzgbt.zzf(r1)
            r0.zzac(r1)
        L_0x05b0:
            com.google.android.gms.internal.ads.zzz r0 = r0.zzan()
            r7.zzb = r0
        L_0x05b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzq(com.google.android.gms.internal.ads.zzen, int, int, int, int, java.lang.String, boolean, com.google.android.gms.internal.ads.zzs, com.google.android.gms.internal.ads.zzais, int):void");
    }
}
