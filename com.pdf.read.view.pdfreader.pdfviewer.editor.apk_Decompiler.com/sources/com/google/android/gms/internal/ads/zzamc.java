package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.regex.Pattern;

final class zzamc {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzen zzc = new zzen();
    private final StringBuilder zzd = new StringBuilder();

    @Nullable
    public static String zza(zzen zzen, StringBuilder sb) {
        zzc(zzen);
        if (zzen.zza() == 0) {
            return null;
        }
        String zzd2 = zzd(zzen, sb);
        if (!"".equals(zzd2)) {
            return zzd2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) zzen.zzm());
        return sb2.toString();
    }

    public static void zzc(zzen zzen) {
        while (true) {
            boolean z = true;
            while (zzen.zza() > 0 && z) {
                char c = (char) zzen.zzN()[zzen.zzc()];
                if (c == 9 || c == 10 || c == 12 || c == 13 || c == ' ') {
                    zzen.zzM(1);
                } else {
                    int zzc2 = zzen.zzc();
                    int zzd2 = zzen.zzd();
                    byte[] zzN = zzen.zzN();
                    if (zzc2 + 2 <= zzd2) {
                        int i = zzc2 + 1;
                        if (zzN[zzc2] == 47) {
                            int i2 = zzc2 + 2;
                            if (zzN[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= zzd2) {
                                        break;
                                    } else if (((char) zzN[i2]) == '*' && ((char) zzN[i3]) == '/') {
                                        zzd2 = i2 + 2;
                                        i2 = zzd2;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                zzen.zzM(zzd2 - zzen.zzc());
                            }
                        } else {
                            continue;
                        }
                    }
                    z = false;
                }
            }
            return;
        }
    }

    private static String zzd(zzen zzen, StringBuilder sb) {
        sb.setLength(0);
        int zzc2 = zzen.zzc();
        int zzd2 = zzen.zzd();
        loop0:
        while (true) {
            boolean z = false;
            while (zzc2 < zzd2 && !z) {
                char c = (char) zzen.zzN()[zzc2];
                if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                    z = true;
                } else {
                    sb.append(c);
                    zzc2++;
                }
            }
        }
        zzen.zzM(zzc2 - zzen.zzc());
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00aa, code lost:
        if (")".equals(zza(r6, r3)) == false) goto L_0x003f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02de  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0301 A[EDGE_INSN: B:160:0x0301->B:158:0x0301 ?: BREAK  
    EDGE_INSN: B:161:0x0301->B:158:0x0301 ?: BREAK  , RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List zzb(com.google.android.gms.internal.ads.zzen r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = -1
            r2 = 1
            java.lang.StringBuilder r3 = r0.zzd
            r4 = 0
            r3.setLength(r4)
            int r5 = r18.zzc()
        L_0x000e:
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            r7 = r18
            java.lang.String r6 = r7.zzz(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x000e
            com.google.android.gms.internal.ads.zzen r6 = r0.zzc
            byte[] r8 = r18.zzN()
            int r7 = r18.zzc()
            r6.zzJ(r8, r7)
            r6.zzL(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0031:
            zzc(r6)
            int r7 = r6.zza()
            java.lang.String r8 = "{"
            r9 = 5
            java.lang.String r10 = ""
            if (r7 >= r9) goto L_0x0042
        L_0x003f:
            r7 = 0
            goto L_0x00ad
        L_0x0042:
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r7 = r6.zzB(r9, r7)
            java.lang.String r9 = "::cue"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L_0x0051
            goto L_0x003f
        L_0x0051:
            int r7 = r6.zzc()
            java.lang.String r9 = zza(r6, r3)
            if (r9 != 0) goto L_0x005c
            goto L_0x003f
        L_0x005c:
            boolean r12 = r8.equals(r9)
            if (r12 == 0) goto L_0x0067
            r6.zzL(r7)
            r7 = r10
            goto L_0x00ad
        L_0x0067:
            java.lang.String r7 = "("
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L_0x009f
            int r7 = r6.zzc()
            int r9 = r6.zzd()
            r12 = r4
        L_0x0078:
            if (r7 >= r9) goto L_0x008e
            if (r12 != 0) goto L_0x008e
            byte[] r12 = r6.zzN()
            int r13 = r7 + 1
            byte r7 = r12[r7]
            char r7 = (char) r7
            r12 = 41
            if (r7 != r12) goto L_0x008b
            r12 = r2
            goto L_0x008c
        L_0x008b:
            r12 = r4
        L_0x008c:
            r7 = r13
            goto L_0x0078
        L_0x008e:
            int r7 = r7 + r1
            int r9 = r6.zzc()
            int r7 = r7 - r9
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r7 = r6.zzB(r7, r9)
            java.lang.String r7 = r7.trim()
            goto L_0x00a0
        L_0x009f:
            r7 = 0
        L_0x00a0:
            java.lang.String r9 = zza(r6, r3)
            java.lang.String r12 = ")"
            boolean r9 = r12.equals(r9)
            if (r9 != 0) goto L_0x00ad
            goto L_0x003f
        L_0x00ad:
            if (r7 == 0) goto L_0x0301
            java.lang.String r9 = zza(r6, r3)
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x00bb
            goto L_0x0301
        L_0x00bb:
            com.google.android.gms.internal.ads.zzamd r8 = new com.google.android.gms.internal.ads.zzamd
            r8.<init>()
            boolean r9 = r10.equals(r7)
            if (r9 == 0) goto L_0x00c9
        L_0x00c6:
            r7 = r4
            r9 = 0
            goto L_0x0121
        L_0x00c9:
            r9 = 91
            int r9 = r7.indexOf(r9)
            if (r9 == r1) goto L_0x00ef
            java.util.regex.Pattern r12 = zza
            java.lang.String r13 = r7.substring(r9)
            java.util.regex.Matcher r12 = r12.matcher(r13)
            boolean r13 = r12.matches()
            if (r13 == 0) goto L_0x00eb
            java.lang.String r12 = r12.group(r2)
            r12.getClass()
            r8.zzv(r12)
        L_0x00eb:
            java.lang.String r7 = r7.substring(r4, r9)
        L_0x00ef:
            java.lang.String r9 = com.google.android.gms.internal.ads.zzex.zza
            java.lang.String r9 = "\\."
            java.lang.String[] r7 = r7.split(r9, r1)
            r9 = r7[r4]
            r12 = 35
            int r12 = r9.indexOf(r12)
            if (r12 == r1) goto L_0x0111
            java.lang.String r13 = r9.substring(r4, r12)
            r8.zzu(r13)
            int r12 = r12 + r2
            java.lang.String r9 = r9.substring(r12)
            r8.zzt(r9)
            goto L_0x0114
        L_0x0111:
            r8.zzu(r9)
        L_0x0114:
            int r9 = r7.length
            if (r9 <= r2) goto L_0x00c6
            java.lang.Object[] r7 = java.util.Arrays.copyOfRange(r7, r2, r9)
            java.lang.String[] r7 = (java.lang.String[]) r7
            r8.zzs(r7)
            goto L_0x00c6
        L_0x0121:
            java.lang.String r12 = "}"
            if (r7 != 0) goto L_0x02f4
            int r7 = r6.zzc()
            java.lang.String r9 = zza(r6, r3)
            if (r9 == 0) goto L_0x0135
            boolean r13 = r12.equals(r9)
            if (r13 == 0) goto L_0x0137
        L_0x0135:
            r13 = r2
            goto L_0x0138
        L_0x0137:
            r13 = r4
        L_0x0138:
            if (r13 != 0) goto L_0x02ef
            r6.zzL(r7)
            zzc(r6)
            java.lang.String r7 = zzd(r6, r3)
            boolean r14 = r10.equals(r7)
            if (r14 == 0) goto L_0x014c
            goto L_0x02ef
        L_0x014c:
            java.lang.String r14 = zza(r6, r3)
            java.lang.String r15 = ":"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x015a
            goto L_0x02ef
        L_0x015a:
            zzc(r6)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r15 = r4
        L_0x0163:
            java.lang.String r1 = ";"
            if (r15 != 0) goto L_0x018a
            int r4 = r6.zzc()
            java.lang.String r11 = zza(r6, r3)
            if (r11 != 0) goto L_0x0173
            r4 = 0
            goto L_0x018e
        L_0x0173:
            boolean r16 = r12.equals(r11)
            if (r16 != 0) goto L_0x0185
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x0180
            goto L_0x0185
        L_0x0180:
            r14.append(r11)
        L_0x0183:
            r4 = 0
            goto L_0x0163
        L_0x0185:
            r6.zzL(r4)
            r15 = r2
            goto L_0x0183
        L_0x018a:
            java.lang.String r4 = r14.toString()
        L_0x018e:
            if (r4 == 0) goto L_0x02ef
            boolean r11 = r10.equals(r4)
            if (r11 == 0) goto L_0x0198
            goto L_0x02ef
        L_0x0198:
            int r11 = r6.zzc()
            java.lang.String r14 = zza(r6, r3)
            boolean r1 = r1.equals(r14)
            if (r1 == 0) goto L_0x01a7
            goto L_0x01b0
        L_0x01a7:
            boolean r1 = r12.equals(r14)
            if (r1 == 0) goto L_0x02ef
            r6.zzL(r11)
        L_0x01b0:
            java.lang.String r1 = "color"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x01c1
            int r1 = com.google.android.gms.internal.ads.zzdl.zza(r4)
            r8.zzk(r1)
            goto L_0x02ef
        L_0x01c1:
            java.lang.String r1 = "background-color"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x01d2
            int r1 = com.google.android.gms.internal.ads.zzdl.zza(r4)
            r8.zzh(r1)
            goto L_0x02ef
        L_0x01d2:
            java.lang.String r1 = "ruby-position"
            boolean r1 = r1.equals(r7)
            r11 = 2
            if (r1 == 0) goto L_0x01f5
            java.lang.String r1 = "over"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x01e8
            r8.zzp(r2)
            goto L_0x02ef
        L_0x01e8:
            java.lang.String r1 = "under"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x02ef
            r8.zzp(r11)
            goto L_0x02ef
        L_0x01f5:
            java.lang.String r1 = "text-combine-upright"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0215
            java.lang.String r1 = "all"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x020d
            java.lang.String r1 = "digits"
            boolean r1 = r4.startsWith(r1)
            if (r1 == 0) goto L_0x020f
        L_0x020d:
            r1 = r2
            goto L_0x0210
        L_0x020f:
            r1 = 0
        L_0x0210:
            r8.zzj(r1)
            goto L_0x02ef
        L_0x0215:
            java.lang.String r1 = "text-decoration"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x022a
            java.lang.String r1 = "underline"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x02ef
            r8.zzq(r2)
            goto L_0x02ef
        L_0x022a:
            java.lang.String r1 = "font-family"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0237
            r8.zzl(r4)
            goto L_0x02ef
        L_0x0237:
            java.lang.String r1 = "font-weight"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x024c
            java.lang.String r1 = "bold"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x02ef
            r8.zzi(r2)
            goto L_0x02ef
        L_0x024c:
            java.lang.String r1 = "font-style"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0261
            java.lang.String r1 = "italic"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x02ef
            r8.zzo(r2)
            goto L_0x02ef
        L_0x0261:
            java.lang.String r1 = "font-size"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x02ef
            java.util.regex.Pattern r1 = zzb
            java.lang.String r7 = com.google.android.gms.internal.ads.zzfuv.zza(r4)
            java.util.regex.Matcher r1 = r1.matcher(r7)
            boolean r7 = r1.matches()
            if (r7 != 0) goto L_0x0292
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid font-size: '"
            r1.<init>(r7)
            r1.append(r4)
            java.lang.String r4 = "'."
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "WebvttCssParser"
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
            goto L_0x02ef
        L_0x0292:
            java.lang.String r4 = r1.group(r11)
            r4.getClass()
            int r7 = r4.hashCode()
            r12 = 37
            if (r7 == r12) goto L_0x02be
            r12 = 3240(0xca8, float:4.54E-42)
            if (r7 == r12) goto L_0x02b4
            r12 = 3592(0xe08, float:5.033E-42)
            if (r7 == r12) goto L_0x02aa
            goto L_0x02c8
        L_0x02aa:
            java.lang.String r7 = "px"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L_0x02c8
            r4 = 0
            goto L_0x02c9
        L_0x02b4:
            java.lang.String r7 = "em"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L_0x02c8
            r4 = r2
            goto L_0x02c9
        L_0x02be:
            java.lang.String r7 = "%"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L_0x02c8
            r4 = r11
            goto L_0x02c9
        L_0x02c8:
            r4 = -1
        L_0x02c9:
            if (r4 == 0) goto L_0x02de
            if (r4 == r2) goto L_0x02da
            if (r4 != r11) goto L_0x02d4
            r4 = 3
            r8.zzn(r4)
            goto L_0x02e1
        L_0x02d4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x02da:
            r8.zzn(r11)
            goto L_0x02e1
        L_0x02de:
            r8.zzn(r2)
        L_0x02e1:
            java.lang.String r1 = r1.group(r2)
            r1.getClass()
            float r1 = java.lang.Float.parseFloat(r1)
            r8.zzm(r1)
        L_0x02ef:
            r7 = r13
            r1 = -1
            r4 = 0
            goto L_0x0121
        L_0x02f4:
            boolean r1 = r12.equals(r9)
            if (r1 == 0) goto L_0x02fd
            r5.add(r8)
        L_0x02fd:
            r1 = -1
            r4 = 0
            goto L_0x0031
        L_0x0301:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamc.zzb(com.google.android.gms.internal.ads.zzen):java.util.List");
    }
}
