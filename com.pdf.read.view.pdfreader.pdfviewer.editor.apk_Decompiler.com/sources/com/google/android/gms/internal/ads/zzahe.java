package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;

public final class zzahe {
    public static final zzahc zza = new zzahc();

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009c  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.google.android.gms.internal.ads.zzav zza(byte[] r11, int r12, com.google.android.gms.internal.ads.zzahc r13, com.google.android.gms.internal.ads.zzagq r14) {
        /*
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            com.google.android.gms.internal.ads.zzen r0 = new com.google.android.gms.internal.ads.zzen
            r0.<init>(r11, r12)
            int r11 = r0.zza()
            r12 = 2
            r1 = 0
            r2 = 1
            r3 = 4
            java.lang.String r4 = "Id3Decoder"
            r5 = 0
            r6 = 10
            if (r11 >= r6) goto L_0x0021
            java.lang.String r11 = "Data too short to be an ID3 tag"
            com.google.android.gms.internal.ads.zzea.zzf(r4, r11)
        L_0x001e:
            r9 = r5
            goto L_0x0099
        L_0x0021:
            int r11 = r0.zzo()
            r7 = 4801587(0x494433, float:6.728456E-39)
            if (r11 == r7) goto L_0x0042
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r7 = "%06X"
            java.lang.String r11 = java.lang.String.format(r7, r11)
            java.lang.String r7 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r11 = r7.concat(r11)
            com.google.android.gms.internal.ads.zzea.zzf(r4, r11)
            goto L_0x001e
        L_0x0042:
            int r11 = r0.zzm()
            r0.zzM(r2)
            int r7 = r0.zzm()
            int r8 = r0.zzl()
            if (r11 != r12) goto L_0x005d
            r9 = r7 & 64
            if (r9 == 0) goto L_0x0084
            java.lang.String r11 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            com.google.android.gms.internal.ads.zzea.zzf(r4, r11)
            goto L_0x001e
        L_0x005d:
            r9 = 3
            if (r11 != r9) goto L_0x006e
            r9 = r7 & 64
            if (r9 == 0) goto L_0x0084
            int r9 = r0.zzg()
            r0.zzM(r9)
            int r9 = r9 + r3
            int r8 = r8 - r9
            goto L_0x0084
        L_0x006e:
            if (r11 != r3) goto L_0x0093
            r9 = r7 & 64
            if (r9 == 0) goto L_0x007e
            int r9 = r0.zzl()
            int r10 = r9 + -4
            r0.zzM(r10)
            int r8 = r8 - r9
        L_0x007e:
            r9 = r7 & 16
            if (r9 == 0) goto L_0x0084
            int r8 = r8 + -10
        L_0x0084:
            if (r11 >= r3) goto L_0x008c
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x008c
            r7 = r2
            goto L_0x008d
        L_0x008c:
            r7 = r1
        L_0x008d:
            com.google.android.gms.internal.ads.zzahd r9 = new com.google.android.gms.internal.ads.zzahd
            r9.<init>(r11, r7, r8)
            goto L_0x0099
        L_0x0093:
            java.lang.String r7 = "Skipped ID3 tag with unsupported majorVersion="
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r11, r7, r4)
            goto L_0x001e
        L_0x0099:
            if (r9 != 0) goto L_0x009c
            return r5
        L_0x009c:
            int r11 = r0.zzc()
            int r7 = r9.zza
            if (r7 != r12) goto L_0x00a7
            r6 = 6
        L_0x00a7:
            int r12 = r9.zzc
            boolean r7 = r9.zzb
            if (r7 == 0) goto L_0x00b9
            int r12 = r9.zzc
            int r12 = zze(r0, r12)
        L_0x00b9:
            int r11 = r11 + r12
            r0.zzK(r11)
            int r11 = r9.zza
            boolean r11 = zzj(r0, r11, r6, r1)
            if (r11 != 0) goto L_0x00df
            int r11 = r9.zza
            if (r11 != r3) goto L_0x00d5
            boolean r11 = zzj(r0, r3, r6, r2)
            if (r11 == 0) goto L_0x00d5
            r1 = r2
            goto L_0x00df
        L_0x00d5:
            int r11 = r9.zza
            java.lang.String r12 = "Failed to validate ID3 tag with majorVersion="
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOo(r11, r12, r4)
            return r5
        L_0x00df:
            int r11 = r0.zza()
            if (r11 < r6) goto L_0x00f3
            int r11 = r9.zza
            com.google.android.gms.internal.ads.zzahf r11 = zzl(r11, r0, r1, r6, r13)
            if (r11 == 0) goto L_0x00df
            r14.add(r11)
            goto L_0x00df
        L_0x00f3:
            com.google.android.gms.internal.ads.zzav r11 = new com.google.android.gms.internal.ads.zzav
            r11.<init>(r14)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahe.zza(byte[], int, com.google.android.gms.internal.ads.zzahc, com.google.android.gms.internal.ads.zzagq):com.google.android.gms.internal.ads.zzav");
    }

    private static int zzb(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static int zzc(byte[] bArr, int i, int i2) {
        int zzd = zzd(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return zzd;
        }
        while (true) {
            int length = bArr.length;
            if (zzd >= length - 1) {
                return length;
            }
            int i3 = zzd + 1;
            if ((zzd - i) % 2 == 0 && bArr[i3] == 0) {
                return zzd;
            }
            zzd = zzd(bArr, i3);
        }
    }

    private static int zzd(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    private static int zze(zzen zzen, int i) {
        byte[] zzN = zzen.zzN();
        int zzc = zzen.zzc();
        int i2 = zzc;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= zzc + i) {
                return i;
            }
            if ((zzN[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255 && zzN[i3] == 0) {
                System.arraycopy(zzN, i2 + 2, zzN, i3, (i - (i2 - zzc)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static zzfyq zzf(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return zzfyq.zzo("");
        }
        int i3 = zzfyq.zzd;
        zzfyn zzfyn = new zzfyn();
        int zzc = zzc(bArr, i2, i);
        while (i2 < zzc) {
            zzfyn.zzf(new String(bArr, i2, zzc - i2, zzi(i)));
            i2 = zzb(i) + zzc;
            zzc = zzc(bArr, i2, i);
        }
        zzfyq zzi = zzfyn.zzi();
        return zzi.isEmpty() ? zzfyq.zzo("") : zzi;
    }

    private static String zzg(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    private static String zzh(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}) : String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
    }

    private static Charset zzi(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0048, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean zzj(com.google.android.gms.internal.ads.zzen r21, int r22, int r23, boolean r24) {
        /*
            r1 = r21
            r0 = r22
            int r2 = r21.zzc()
        L_0x0008:
            int r3 = r21.zza()     // Catch:{ all -> 0x0022 }
            r4 = 1
            r5 = r23
            if (r3 < r5) goto L_0x00a7
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L_0x0025
            int r7 = r21.zzg()     // Catch:{ all -> 0x0022 }
            long r8 = r21.zzu()     // Catch:{ all -> 0x0022 }
            int r10 = r21.zzq()     // Catch:{ all -> 0x0022 }
            goto L_0x002f
        L_0x0022:
            r0 = move-exception
            goto L_0x00ab
        L_0x0025:
            int r7 = r21.zzo()     // Catch:{ all -> 0x0022 }
            int r8 = r21.zzo()     // Catch:{ all -> 0x0022 }
            long r8 = (long) r8     // Catch:{ all -> 0x0022 }
            r10 = r6
        L_0x002f:
            r11 = 0
            if (r7 != 0) goto L_0x003b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x003b
            if (r10 != 0) goto L_0x003b
            goto L_0x00a7
        L_0x003b:
            r7 = 4
            if (r0 != r7) goto L_0x006b
            if (r24 != 0) goto L_0x006b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x004b
        L_0x0048:
            r4 = r6
            goto L_0x00a7
        L_0x004b:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            r17 = 16
            long r17 = r8 >> r17
            r19 = 24
            long r8 = r8 >> r19
            long r15 = r15 & r11
            long r11 = r17 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 14
            long r11 = r11 << r15
            long r11 = r11 | r13
            r13 = 21
            long r8 = r8 << r13
            long r8 = r8 | r11
        L_0x006b:
            if (r0 != r7) goto L_0x007b
            r3 = r10 & 64
            if (r3 == 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r4 = r6
        L_0x0073:
            r3 = r10 & 1
            r20 = r4
            r4 = r3
            r3 = r20
            goto L_0x008d
        L_0x007b:
            if (r0 != r3) goto L_0x008b
            r3 = r10 & 32
            if (r3 == 0) goto L_0x0083
            r3 = r4
            goto L_0x0084
        L_0x0083:
            r3 = r6
        L_0x0084:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0089
            goto L_0x008d
        L_0x0089:
            r4 = r6
            goto L_0x008d
        L_0x008b:
            r3 = r6
            r4 = r3
        L_0x008d:
            if (r4 == 0) goto L_0x0091
            int r3 = r3 + 4
        L_0x0091:
            long r3 = (long) r3     // Catch:{ all -> 0x0022 }
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0097
            goto L_0x0048
        L_0x0097:
            int r3 = r21.zza()     // Catch:{ all -> 0x0022 }
            long r3 = (long) r3     // Catch:{ all -> 0x0022 }
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto L_0x00a1
            goto L_0x0048
        L_0x00a1:
            int r3 = (int) r8     // Catch:{ all -> 0x0022 }
            r1.zzM(r3)     // Catch:{ all -> 0x0022 }
            goto L_0x0008
        L_0x00a7:
            r1.zzL(r2)
            return r4
        L_0x00ab:
            r1.zzL(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahe.zzj(com.google.android.gms.internal.ads.zzen, int, int, boolean):boolean");
    }

    private static byte[] zzk(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzex.zzb : Arrays.copyOfRange(bArr, i, i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: com.google.android.gms.internal.ads.zzagy} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: com.google.android.gms.internal.ads.zzagy} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.google.android.gms.internal.ads.zzagx} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: com.google.android.gms.internal.ads.zzahi} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v1, resolved type: com.google.android.gms.internal.ads.zzagz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v31, resolved type: com.google.android.gms.internal.ads.zzahi} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v48, resolved type: com.google.android.gms.internal.ads.zzahi} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v3, resolved type: com.google.android.gms.internal.ads.zzahi} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v4, resolved type: com.google.android.gms.internal.ads.zzagy} */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: type inference failed for: r3v11 */
    /* JADX WARNING: type inference failed for: r3v14, types: [com.google.android.gms.internal.ads.zzagw] */
    /* JADX WARNING: type inference failed for: r3v22, types: [com.google.android.gms.internal.ads.zzaha] */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0281, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0282, code lost:
        r8 = r2;
        r3 = r6;
        r4 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0289, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x028a, code lost:
        r23 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x028f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0290, code lost:
        r23 = r5;
        r22 = "Id3Decoder";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x03c0, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x04bf, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x04c0, code lost:
        r2 = r0;
        r10 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x04c3, code lost:
        r4 = r20;
        r3 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x04c9, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x04cb, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x04cc, code lost:
        r21 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x04cf, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x04d1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x04d2, code lost:
        r21 = r6;
        r20 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x04d7, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x04d9, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x04da, code lost:
        r21 = r6;
        r20 = r7;
        r18 = r10;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x04e2, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x057d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x057e, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0581, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0141, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0142, code lost:
        r1 = r0;
        r8 = r2;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:215:0x0394, B:248:0x0453] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:215:0x0394, B:257:0x0498] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:215:0x0394, B:260:0x049c] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:215:0x0394, B:263:0x04a6] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:215:0x0394, B:302:0x0544] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x010e, B:130:0x0234] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x010e, B:133:0x024c] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x010e, B:136:0x0251] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x03c0 A[Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }, ExcHandler: all (th java.lang.Throwable), PHI: r8 
      PHI: (r8v30 com.google.android.gms.internal.ads.zzen) = (r8v31 com.google.android.gms.internal.ads.zzen), (r8v31 com.google.android.gms.internal.ads.zzen), (r8v31 com.google.android.gms.internal.ads.zzen), (r8v31 com.google.android.gms.internal.ads.zzen), (r8v31 com.google.android.gms.internal.ads.zzen), (r8v31 com.google.android.gms.internal.ads.zzen), (r8v33 com.google.android.gms.internal.ads.zzen) binds: [B:302:0x0544, B:248:0x0453, B:257:0x0498, B:258:?, B:260:0x049c, B:263:0x04a6, B:215:0x0394] A[DONT_GENERATE, DONT_INLINE], Splitter:B:215:0x0394] */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x0532  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0595  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x05c9  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0141 A[Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }, ExcHandler: all (r0v36 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }]), Splitter:B:80:0x010e] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzahf zzl(int r35, com.google.android.gms.internal.ads.zzen r36, boolean r37, int r38, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzahc r39) {
        /*
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            int r5 = r36.zzm()
            int r6 = r36.zzm()
            int r7 = r36.zzm()
            r9 = 3
            if (r1 < r9) goto L_0x001c
            int r10 = r36.zzm()
            goto L_0x001d
        L_0x001c:
            r10 = 0
        L_0x001d:
            r11 = 4
            if (r1 != r11) goto L_0x003c
            int r12 = r36.zzp()
            if (r3 != 0) goto L_0x0047
            r13 = r12 & 255(0xff, float:3.57E-43)
            int r14 = r12 >> 8
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r15 = r12 >> 16
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r12 = r12 >> 24
            int r14 = r14 << 7
            r13 = r13 | r14
            int r14 = r15 << 14
            r13 = r13 | r14
            int r12 = r12 << 21
            r12 = r12 | r13
            goto L_0x0047
        L_0x003c:
            if (r1 != r9) goto L_0x0043
            int r12 = r36.zzp()
            goto L_0x0047
        L_0x0043:
            int r12 = r36.zzo()
        L_0x0047:
            if (r1 < r9) goto L_0x004e
            int r13 = r36.zzq()
            goto L_0x004f
        L_0x004e:
            r13 = 0
        L_0x004f:
            r14 = 0
            if (r5 != 0) goto L_0x0065
            if (r6 != 0) goto L_0x0065
            if (r7 != 0) goto L_0x0065
            if (r10 != 0) goto L_0x0065
            if (r12 != 0) goto L_0x0065
            if (r13 == 0) goto L_0x005d
            goto L_0x0065
        L_0x005d:
            int r1 = r36.zzd()
            r2.zzL(r1)
            return r14
        L_0x0065:
            int r15 = r36.zzc()
            int r15 = r15 + r12
            int r8 = r36.zzd()
            java.lang.String r11 = "Id3Decoder"
            if (r15 <= r8) goto L_0x007f
            java.lang.String r1 = "Frame size exceeds remaining tag data"
            com.google.android.gms.internal.ads.zzea.zzf(r11, r1)
            int r1 = r36.zzd()
            r2.zzL(r1)
            return r14
        L_0x007f:
            if (r39 != 0) goto L_0x05f5
            r8 = 1
            if (r1 != r9) goto L_0x00a2
            r17 = r13 & 64
            r9 = r13 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x008c
            r9 = r8
            goto L_0x008d
        L_0x008c:
            r9 = 0
        L_0x008d:
            if (r17 == 0) goto L_0x0092
            r17 = r8
            goto L_0x0094
        L_0x0092:
            r17 = 0
        L_0x0094:
            r13 = r13 & 32
            if (r13 == 0) goto L_0x009a
            r13 = r8
            goto L_0x009b
        L_0x009a:
            r13 = 0
        L_0x009b:
            r19 = r17
            r20 = 0
            r17 = r9
            goto L_0x00d6
        L_0x00a2:
            r9 = 4
            if (r1 != r9) goto L_0x00ce
            r9 = r13 & 64
            if (r9 == 0) goto L_0x00ab
            r9 = r8
            goto L_0x00ac
        L_0x00ab:
            r9 = 0
        L_0x00ac:
            r17 = r13 & 8
            if (r17 == 0) goto L_0x00b3
            r17 = r8
            goto L_0x00b5
        L_0x00b3:
            r17 = 0
        L_0x00b5:
            r19 = r13 & 4
            if (r19 == 0) goto L_0x00bc
            r19 = r8
            goto L_0x00be
        L_0x00bc:
            r19 = 0
        L_0x00be:
            r20 = r13 & 2
            if (r20 == 0) goto L_0x00c5
            r20 = r8
            goto L_0x00c7
        L_0x00c5:
            r20 = 0
        L_0x00c7:
            r13 = r13 & r8
            r34 = r13
            r13 = r9
            r9 = r34
            goto L_0x00d6
        L_0x00ce:
            r9 = 0
            r13 = 0
            r17 = 0
            r19 = 0
            r20 = 0
        L_0x00d6:
            if (r17 != 0) goto L_0x00da
            if (r19 == 0) goto L_0x00de
        L_0x00da:
            r8 = r2
            r3 = r11
            goto L_0x05eb
        L_0x00de:
            if (r13 == 0) goto L_0x00e5
            r2.zzM(r8)
            int r12 = r12 + -1
        L_0x00e5:
            if (r9 == 0) goto L_0x00ed
            r9 = 4
            r2.zzM(r9)
            int r12 = r12 + -4
        L_0x00ed:
            if (r20 == 0) goto L_0x00f3
            int r12 = zze(r2, r12)
        L_0x00f3:
            r9 = 84
            r13 = 88
            r8 = 2
            if (r5 != r9) goto L_0x0153
            if (r6 != r13) goto L_0x0153
            if (r7 != r13) goto L_0x0153
            if (r1 == r8) goto L_0x0102
            if (r10 != r13) goto L_0x0153
        L_0x0102:
            if (r12 > 0) goto L_0x010e
            r8 = r2
            r23 = r5
            r3 = r6
            r4 = r7
            r22 = r11
            r2 = r14
            goto L_0x05ad
        L_0x010e:
            int r3 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = r12 + -1
            byte[] r8 = new byte[r4]     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r9 = 0
            r2.zzH(r8, r9, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = zzc(r8, r9, r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.nio.charset.Charset r14 = zzi(r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r13.<init>(r8, r9, r4, r14)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r9 = zzb(r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = r4 + r9
            com.google.android.gms.internal.ads.zzfyq r3 = zzf(r8, r3, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahk r4 = new com.google.android.gms.internal.ads.zzahk     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r8 = "TXXX"
            r4.<init>(r8, r13, r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
        L_0x0137:
            r8 = r2
            r2 = r4
            r23 = r5
            r3 = r6
            r4 = r7
            r22 = r11
            goto L_0x05ad
        L_0x0141:
            r0 = move-exception
            r1 = r0
            r8 = r2
            goto L_0x05bf
        L_0x0146:
            r0 = move-exception
        L_0x0147:
            r8 = r2
            r23 = r5
            r3 = r6
            r4 = r7
            r22 = r11
        L_0x014e:
            r2 = r0
            goto L_0x05c3
        L_0x0151:
            r0 = move-exception
            goto L_0x0147
        L_0x0153:
            if (r5 != r9) goto L_0x0188
            java.lang.String r3 = zzh(r1, r9, r6, r7, r10)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            if (r12 > 0) goto L_0x0165
        L_0x015b:
            r8 = r2
            r23 = r5
            r3 = r6
            r4 = r7
            r22 = r11
        L_0x0162:
            r2 = 0
            goto L_0x05ad
        L_0x0165:
            int r4 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r8 = r12 + -1
            byte[] r9 = new byte[r8]     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r13 = 0
            r2.zzH(r9, r13, r8)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzfyq r4 = zzf(r9, r4, r13)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahk r8 = new com.google.android.gms.internal.ads.zzahk     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r9 = 0
            r8.<init>(r3, r9, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r23 = r5
            r3 = r6
            r4 = r7
            r22 = r11
        L_0x0181:
            r34 = r8
            r8 = r2
            r2 = r34
            goto L_0x05ad
        L_0x0188:
            r14 = 87
            if (r5 != r14) goto L_0x01cb
            if (r6 != r13) goto L_0x0195
            if (r7 != r13) goto L_0x0195
            if (r1 == r8) goto L_0x0197
            if (r10 != r13) goto L_0x0195
            goto L_0x0197
        L_0x0195:
            r13 = r14
            goto L_0x01cc
        L_0x0197:
            if (r12 > 0) goto L_0x019a
            goto L_0x015b
        L_0x019a:
            int r3 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = r12 + -1
            byte[] r8 = new byte[r4]     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r9 = 0
            r2.zzH(r8, r9, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = zzc(r8, r9, r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.nio.charset.Charset r14 = zzi(r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r13.<init>(r8, r9, r4, r14)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r3 = zzb(r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r4 = r4 + r3
            int r3 = zzd(r8, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r3 = zzg(r8, r4, r3, r9)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahl r4 = new com.google.android.gms.internal.ads.zzahl     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r8 = "WXXX"
            r4.<init>(r8, r13, r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            goto L_0x0137
        L_0x01cb:
            r13 = r5
        L_0x01cc:
            if (r13 != r14) goto L_0x01eb
            java.lang.String r3 = zzh(r1, r14, r6, r7, r10)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            byte[] r4 = new byte[r12]     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r8 = 0
            r2.zzH(r4, r8, r12)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r9 = zzd(r4, r8)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r13.<init>(r4, r8, r9, r14)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahl r4 = new com.google.android.gms.internal.ads.zzahl     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r8 = 0
            r4.<init>(r3, r8, r13)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            goto L_0x0137
        L_0x01eb:
            r14 = 73
            r9 = 80
            if (r13 != r9) goto L_0x021a
            r13 = 82
            if (r6 != r13) goto L_0x0219
            if (r7 != r14) goto L_0x0219
            r13 = 86
            if (r10 != r13) goto L_0x0219
            byte[] r3 = new byte[r12]     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r4 = 0
            r2.zzH(r3, r4, r12)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            int r8 = zzd(r3, r4)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r9.<init>(r3, r4, r8, r13)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r4 = 1
            int r8 = r8 + r4
            byte[] r3 = zzk(r3, r8, r12)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahj r4 = new com.google.android.gms.internal.ads.zzahj     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            r4.<init>(r9, r3)     // Catch:{ OutOfMemoryError -> 0x0151, Exception -> 0x0146, all -> 0x0141 }
            goto L_0x0137
        L_0x0219:
            r13 = r9
        L_0x021a:
            r14 = 79
            r9 = 71
            if (r13 != r9) goto L_0x029d
            r13 = 69
            if (r6 != r13) goto L_0x0297
            if (r7 != r14) goto L_0x0297
            r13 = 66
            if (r10 == r13) goto L_0x0234
            if (r1 != r8) goto L_0x022d
            goto L_0x0234
        L_0x022d:
            r23 = r5
            r13 = r9
        L_0x0230:
            r22 = r11
            goto L_0x02a0
        L_0x0234:
            int r3 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            java.nio.charset.Charset r4 = zzi(r3)     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            int r8 = r12 + -1
            byte[] r9 = new byte[r8]     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            r13 = 0
            r2.zzH(r9, r13, r8)     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            int r14 = zzd(r9, r13)     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0295, Exception -> 0x028f, all -> 0x0141 }
            r22 = r11
            java.nio.charset.Charset r11 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x028d, Exception -> 0x0289, all -> 0x0141 }
            r23 = r5
            r5 = 0
            r13.<init>(r9, r5, r14, r11)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r5 = com.google.android.gms.internal.ads.zzay.zze(r13)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            r11 = 1
            int r14 = r14 + r11
            int r11 = zzc(r9, r14, r3)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r13 = zzg(r9, r14, r11, r4)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            int r14 = zzb(r3)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            int r11 = r11 + r14
            int r14 = zzc(r9, r11, r3)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r4 = zzg(r9, r11, r14, r4)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            int r3 = zzb(r3)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            int r14 = r14 + r3
            byte[] r3 = zzk(r9, r14, r8)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            com.google.android.gms.internal.ads.zzahb r8 = new com.google.android.gms.internal.ads.zzahb     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            r8.<init>(r5, r13, r4, r3)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            r3 = r6
            r4 = r7
            goto L_0x0181
        L_0x0281:
            r0 = move-exception
        L_0x0282:
            r8 = r2
            r3 = r6
            r4 = r7
            goto L_0x014e
        L_0x0287:
            r0 = move-exception
            goto L_0x0282
        L_0x0289:
            r0 = move-exception
        L_0x028a:
            r23 = r5
            goto L_0x0282
        L_0x028d:
            r0 = move-exception
            goto L_0x028a
        L_0x028f:
            r0 = move-exception
        L_0x0290:
            r23 = r5
            r22 = r11
            goto L_0x0282
        L_0x0295:
            r0 = move-exception
            goto L_0x0290
        L_0x0297:
            r23 = r5
            r22 = r11
            r13 = r9
            goto L_0x02a0
        L_0x029d:
            r23 = r5
            goto L_0x0230
        L_0x02a0:
            r5 = 65
            r9 = 67
            if (r1 != r8) goto L_0x02b5
            r11 = 80
            if (r13 != r11) goto L_0x02b1
            r14 = 73
            if (r6 != r14) goto L_0x02b1
            if (r7 != r9) goto L_0x02b1
            goto L_0x02c1
        L_0x02b1:
            r24 = r15
            goto L_0x0368
        L_0x02b5:
            r11 = 80
            r14 = 73
            if (r13 != r5) goto L_0x02b1
            if (r6 != r11) goto L_0x02b1
            if (r7 != r14) goto L_0x02b1
            if (r10 != r9) goto L_0x02b1
        L_0x02c1:
            int r3 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            java.nio.charset.Charset r4 = zzi(r3)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            int r5 = r12 + -1
            byte[] r9 = new byte[r5]     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r11 = 0
            r2.zzH(r9, r11, r5)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            if (r1 != r8) goto L_0x02f5
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            r8 = 3
            r13.<init>(r9, r11, r8, r14)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r8 = com.google.android.gms.internal.ads.zzfuv.zza(r13)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r11 = "image/"
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r8 = r11.concat(r8)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            java.lang.String r11 = "image/jpg"
            boolean r11 = r11.equals(r8)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
            if (r11 == 0) goto L_0x02f3
            java.lang.String r8 = "image/jpeg"
        L_0x02f3:
            r11 = 2
            goto L_0x0314
        L_0x02f5:
            r8 = r11
            int r11 = zzd(r9, r8)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r13.<init>(r9, r8, r11, r14)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            java.lang.String r8 = com.google.android.gms.internal.ads.zzfuv.zza(r13)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r13 = 47
            int r13 = r8.indexOf(r13)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r14 = -1
            if (r13 != r14) goto L_0x0314
            java.lang.String r13 = "image/"
            java.lang.String r8 = r13.concat(r8)     // Catch:{ OutOfMemoryError -> 0x0287, Exception -> 0x0281, all -> 0x0141 }
        L_0x0314:
            int r13 = r11 + 1
            byte r13 = r9[r13]     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 2
            int r11 = r11 + r14
            int r14 = zzc(r9, r11, r3)     // Catch:{ OutOfMemoryError -> 0x0366, Exception -> 0x035c, all -> 0x0354 }
            r24 = r15
            java.lang.String r15 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            int r2 = r14 - r11
            r15.<init>(r9, r11, r2, r4)     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            int r2 = zzb(r3)     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            int r14 = r14 + r2
            byte[] r2 = zzk(r9, r14, r5)     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            com.google.android.gms.internal.ads.zzagw r3 = new com.google.android.gms.internal.ads.zzagw     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            r3.<init>(r8, r15, r13, r2)     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            r8 = r36
        L_0x0339:
            r2 = r3
        L_0x033a:
            r3 = r6
            r4 = r7
        L_0x033c:
            r15 = r24
            goto L_0x05ad
        L_0x0340:
            r0 = move-exception
            r8 = r36
        L_0x0343:
            r1 = r0
            r15 = r24
            goto L_0x05bf
        L_0x0348:
            r0 = move-exception
        L_0x0349:
            r8 = r36
        L_0x034b:
            r2 = r0
            r3 = r6
            r4 = r7
        L_0x034e:
            r15 = r24
            goto L_0x05c3
        L_0x0352:
            r0 = move-exception
            goto L_0x0349
        L_0x0354:
            r0 = move-exception
            r24 = r15
            r8 = r36
        L_0x0359:
            r1 = r0
            goto L_0x05bf
        L_0x035c:
            r0 = move-exception
        L_0x035d:
            r24 = r15
            r8 = r36
            r2 = r0
            r3 = r6
            r4 = r7
            goto L_0x05c3
        L_0x0366:
            r0 = move-exception
            goto L_0x035d
        L_0x0368:
            r2 = 77
            if (r13 != r9) goto L_0x0379
            r8 = 79
            if (r6 != r8) goto L_0x0379
            if (r7 != r2) goto L_0x0379
            if (r10 == r2) goto L_0x0377
            r8 = 2
            if (r1 != r8) goto L_0x0379
        L_0x0377:
            r2 = 4
            goto L_0x037c
        L_0x0379:
            r8 = r36
            goto L_0x03c6
        L_0x037c:
            if (r12 >= r2) goto L_0x0386
            r8 = r36
            r3 = r6
            r4 = r7
            r15 = r24
            goto L_0x0162
        L_0x0386:
            int r2 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            java.nio.charset.Charset r3 = zzi(r2)     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            r4 = 3
            byte[] r5 = new byte[r4]     // Catch:{ OutOfMemoryError -> 0x0352, Exception -> 0x0348, all -> 0x0340 }
            r8 = r36
            r9 = 0
            r8.zzH(r5, r9, r4)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            java.lang.String r11 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r11.<init>(r5, r9, r4)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r4 = r12 + -4
            byte[] r5 = new byte[r4]     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r8.zzH(r5, r9, r4)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r4 = zzc(r5, r9, r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            java.lang.String r13 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r13.<init>(r5, r9, r4, r3)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r9 = zzb(r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r4 = r4 + r9
            int r2 = zzc(r5, r4, r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            java.lang.String r2 = zzg(r5, r4, r2, r3)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            com.google.android.gms.internal.ads.zzaha r3 = new com.google.android.gms.internal.ads.zzaha     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r3.<init>(r11, r13, r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            goto L_0x0339
        L_0x03c0:
            r0 = move-exception
            goto L_0x0343
        L_0x03c2:
            r0 = move-exception
            goto L_0x034b
        L_0x03c4:
            r0 = move-exception
            goto L_0x034b
        L_0x03c6:
            if (r13 != r9) goto L_0x0447
            r11 = 72
            if (r6 != r11) goto L_0x0447
            if (r7 != r5) goto L_0x0447
            r5 = 80
            if (r10 != r5) goto L_0x0447
            int r2 = r36.zzc()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            byte[] r5 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r5 = zzd(r5, r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            byte[] r11 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r13 = r5 - r2
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r9.<init>(r11, r2, r13, r14)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r11 = 1
            int r5 = r5 + r11
            r8.zzL(r5)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r27 = r36.zzg()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r28 = r36.zzg()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            long r13 = r36.zzu()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r18 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r5 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r5 != 0) goto L_0x0407
            r13 = -1
        L_0x0407:
            r29 = r13
            long r13 = r36.zzu()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r18 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r5 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r5 != 0) goto L_0x0418
            r13 = -1
        L_0x0418:
            r31 = r13
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r5.<init>()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            int r2 = r2 + r12
        L_0x0420:
            int r11 = r36.zzc()     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            if (r11 >= r2) goto L_0x0431
            r11 = 0
            com.google.android.gms.internal.ads.zzahf r13 = zzl(r1, r8, r3, r4, r11)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            if (r13 == 0) goto L_0x0420
            r5.add(r13)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            goto L_0x0420
        L_0x0431:
            r2 = 0
            com.google.android.gms.internal.ads.zzahf[] r2 = new com.google.android.gms.internal.ads.zzahf[r2]     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            java.lang.Object[] r2 = r5.toArray(r2)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r33 = r2
            com.google.android.gms.internal.ads.zzahf[] r33 = (com.google.android.gms.internal.ads.zzahf[]) r33     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            com.google.android.gms.internal.ads.zzagy r2 = new com.google.android.gms.internal.ads.zzagy     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            r25 = r2
            r26 = r9
            r25.<init>(r26, r27, r28, r29, r31, r33)     // Catch:{ OutOfMemoryError -> 0x03c4, Exception -> 0x03c2, all -> 0x03c0 }
            goto L_0x033a
        L_0x0447:
            if (r13 != r9) goto L_0x052a
            r5 = 84
            if (r6 != r5) goto L_0x052a
            r5 = 79
            if (r7 != r5) goto L_0x052a
            if (r10 != r9) goto L_0x052a
            int r2 = r36.zzc()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            byte[] r5 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            int r5 = zzd(r5, r2)     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            byte[] r11 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            int r13 = r5 - r2
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r9.<init>(r11, r2, r13, r14)     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r11 = 1
            int r5 = r5 + r11
            r8.zzL(r5)     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            int r5 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r13 = r5 & 2
            if (r13 == 0) goto L_0x047c
            r27 = r11
            goto L_0x047e
        L_0x047c:
            r27 = 0
        L_0x047e:
            r5 = r5 & r11
            int r11 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            java.lang.String[] r13 = new java.lang.String[r11]     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r14 = 0
        L_0x0486:
            if (r14 >= r11) goto L_0x04e4
            int r15 = r36.zzc()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r16 = r11
            byte[] r11 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            int r11 = zzd(r11, r15)     // Catch:{ OutOfMemoryError -> 0x04e2, Exception -> 0x04d9, all -> 0x03c0 }
            r18 = r10
            java.lang.String r10 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x04d7, Exception -> 0x04d1, all -> 0x03c0 }
            r20 = r7
            byte[] r7 = r36.zzN()     // Catch:{ OutOfMemoryError -> 0x04cf, Exception -> 0x04cb, all -> 0x03c0 }
            r21 = r6
            int r6 = r11 - r15
            r19 = r9
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r10.<init>(r7, r15, r6, r9)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r13[r14] = r10     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            int r11 = r11 + 1
            r8.zzL(r11)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            int r14 = r14 + 1
            r11 = r16
            r10 = r18
            r9 = r19
            r7 = r20
            r6 = r21
            goto L_0x0486
        L_0x04bf:
            r0 = move-exception
        L_0x04c0:
            r2 = r0
            r10 = r18
        L_0x04c3:
            r4 = r20
            r3 = r21
            goto L_0x034e
        L_0x04c9:
            r0 = move-exception
            goto L_0x04c0
        L_0x04cb:
            r0 = move-exception
        L_0x04cc:
            r21 = r6
            goto L_0x04c0
        L_0x04cf:
            r0 = move-exception
            goto L_0x04cc
        L_0x04d1:
            r0 = move-exception
        L_0x04d2:
            r21 = r6
            r20 = r7
            goto L_0x04c0
        L_0x04d7:
            r0 = move-exception
            goto L_0x04d2
        L_0x04d9:
            r0 = move-exception
        L_0x04da:
            r21 = r6
            r20 = r7
            r18 = r10
            r2 = r0
            goto L_0x04c3
        L_0x04e2:
            r0 = move-exception
            goto L_0x04da
        L_0x04e4:
            r21 = r6
            r20 = r7
            r19 = r9
            r18 = r10
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r6.<init>()     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            int r2 = r2 + r12
        L_0x04f2:
            int r7 = r36.zzc()     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            if (r7 >= r2) goto L_0x0503
            r7 = 0
            com.google.android.gms.internal.ads.zzahf r9 = zzl(r1, r8, r3, r4, r7)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            if (r9 == 0) goto L_0x04f2
            r6.add(r9)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            goto L_0x04f2
        L_0x0503:
            r2 = 0
            com.google.android.gms.internal.ads.zzahf[] r3 = new com.google.android.gms.internal.ads.zzahf[r2]     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            java.lang.Object[] r2 = r6.toArray(r3)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r30 = r2
            com.google.android.gms.internal.ads.zzahf[] r30 = (com.google.android.gms.internal.ads.zzahf[]) r30     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            com.google.android.gms.internal.ads.zzagz r4 = new com.google.android.gms.internal.ads.zzagz     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r2 = 1
            if (r2 == r5) goto L_0x0516
            r28 = 0
            goto L_0x0518
        L_0x0516:
            r28 = r2
        L_0x0518:
            r25 = r4
            r26 = r19
            r29 = r13
            r25.<init>(r26, r27, r28, r29, r30)     // Catch:{ OutOfMemoryError -> 0x04c9, Exception -> 0x04bf, all -> 0x03c0 }
            r2 = r4
            r10 = r18
            r4 = r20
            r3 = r21
            goto L_0x033c
        L_0x052a:
            r21 = r6
            r20 = r7
            r18 = r10
            if (r13 != r2) goto L_0x0595
            r2 = 76
            r3 = r21
            if (r3 != r2) goto L_0x0590
            r2 = 76
            r4 = r20
            r10 = r18
            if (r4 != r2) goto L_0x059b
            r2 = 84
            if (r10 != r2) goto L_0x059b
            int r26 = r36.zzq()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r27 = r36.zzo()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r28 = r36.zzo()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r2 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r5 = r36.zzm()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            com.google.android.gms.internal.ads.zzem r6 = new com.google.android.gms.internal.ads.zzem     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r6.<init>()     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r6.zzj(r8)     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r7 = r12 + -10
            int r7 = r7 * 8
            int r9 = r2 + r5
            int r7 = r7 / r9
            int[] r9 = new int[r7]     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int[] r11 = new int[r7]     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r13 = 0
        L_0x056c:
            if (r13 >= r7) goto L_0x0583
            int r14 = r6.zzd(r2)     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r15 = r6.zzd(r5)     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r9[r13] = r14     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r11[r13] = r15     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            int r13 = r13 + 1
            goto L_0x056c
        L_0x057d:
            r0 = move-exception
        L_0x057e:
            r2 = r0
            goto L_0x034e
        L_0x0581:
            r0 = move-exception
            goto L_0x057e
        L_0x0583:
            com.google.android.gms.internal.ads.zzahi r2 = new com.google.android.gms.internal.ads.zzahi     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            r25 = r2
            r29 = r9
            r30 = r11
            r25.<init>(r26, r27, r28, r29, r30)     // Catch:{ OutOfMemoryError -> 0x0581, Exception -> 0x057d, all -> 0x03c0 }
            goto L_0x033c
        L_0x0590:
            r10 = r18
            r4 = r20
            goto L_0x059b
        L_0x0595:
            r10 = r18
            r4 = r20
            r3 = r21
        L_0x059b:
            java.lang.String r2 = zzh(r1, r13, r3, r4, r10)     // Catch:{ OutOfMemoryError -> 0x05bd, Exception -> 0x05b8, all -> 0x05b3 }
            byte[] r5 = new byte[r12]     // Catch:{ OutOfMemoryError -> 0x05bd, Exception -> 0x05b8, all -> 0x05b3 }
            r6 = 0
            r8.zzH(r5, r6, r12)     // Catch:{ OutOfMemoryError -> 0x05bd, Exception -> 0x05b8, all -> 0x05b3 }
            com.google.android.gms.internal.ads.zzagx r6 = new com.google.android.gms.internal.ads.zzagx     // Catch:{ OutOfMemoryError -> 0x05bd, Exception -> 0x05b8, all -> 0x05b3 }
            r6.<init>(r2, r5)     // Catch:{ OutOfMemoryError -> 0x05bd, Exception -> 0x05b8, all -> 0x05b3 }
            r2 = r6
            goto L_0x033c
        L_0x05ad:
            r8.zzL(r15)
            r14 = r2
            r2 = 0
            goto L_0x05c7
        L_0x05b3:
            r0 = move-exception
            r15 = r24
            goto L_0x0359
        L_0x05b8:
            r0 = move-exception
        L_0x05b9:
            r15 = r24
            goto L_0x014e
        L_0x05bd:
            r0 = move-exception
            goto L_0x05b9
        L_0x05bf:
            r8.zzL(r15)
            throw r1
        L_0x05c3:
            r8.zzL(r15)
            r14 = 0
        L_0x05c7:
            if (r14 != 0) goto L_0x05ea
            r5 = r23
            java.lang.String r1 = zzh(r1, r5, r3, r4, r10)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to decode frame: id="
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = ", frameSize="
            r3.append(r1)
            r3.append(r12)
            java.lang.String r1 = r3.toString()
            r3 = r22
            com.google.android.gms.internal.ads.zzea.zzg(r3, r1, r2)
        L_0x05ea:
            return r14
        L_0x05eb:
            java.lang.String r1 = "Skipping unsupported compressed or encrypted frame"
            com.google.android.gms.internal.ads.zzea.zzf(r3, r1)
            r8.zzL(r15)
            r1 = 0
            return r1
        L_0x05f5:
            r8 = r2
            r1 = r14
            r8.zzL(r15)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahe.zzl(int, com.google.android.gms.internal.ads.zzen, boolean, int, com.google.android.gms.internal.ads.zzahc):com.google.android.gms.internal.ads.zzahf");
    }
}
