package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ironsource.d9;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class zzaml {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

    static {
        HashMap hashMap = new HashMap();
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 255, hashMap, "white");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 0, hashMap, "lime");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 255, hashMap, "cyan");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 0, hashMap, "red");
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 0, hashMap, "yellow");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 255, hashMap, "magenta");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 255, hashMap, "blue");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 0, hashMap, "black");
        zzc = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 255, hashMap2, "bg_white");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 0, hashMap2, "bg_lime");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 255, hashMap2, "bg_cyan");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 0, hashMap2, "bg_red");
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 0, hashMap2, "bg_yellow");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 255, hashMap2, "bg_magenta");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 255, hashMap2, "bg_blue");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 0, hashMap2, "bg_black");
        zzd = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x010e, code lost:
        if (r4.equals("i") != false) goto L_0x0126;
     */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x012a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.text.SpannedString zza(@androidx.annotation.Nullable java.lang.String r17, java.lang.String r18, java.util.List r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = -1
            r4 = 1
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            r5.<init>()
            java.util.ArrayDeque r6 = new java.util.ArrayDeque
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = 0
            r9 = r8
        L_0x0019:
            int r10 = r18.length()
            if (r9 < r10) goto L_0x003f
        L_0x001f:
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L_0x002f
            java.lang.Object r1 = r6.pop()
            com.google.android.gms.internal.ads.zzamh r1 = (com.google.android.gms.internal.ads.zzamh) r1
            zzg(r0, r1, r7, r5, r2)
            goto L_0x001f
        L_0x002f:
            com.google.android.gms.internal.ads.zzamh r1 = com.google.android.gms.internal.ads.zzamh.zzb()
            java.util.List r3 = java.util.Collections.emptyList()
            zzg(r0, r1, r3, r5, r2)
            android.text.SpannedString r0 = android.text.SpannedString.valueOf(r5)
            return r0
        L_0x003f:
            int r10 = r9 + 1
            char r11 = r1.charAt(r9)
            r12 = 62
            r13 = 60
            r14 = 38
            r15 = 2
            if (r11 == r14) goto L_0x016e
            if (r11 == r13) goto L_0x0056
            r5.append(r11)
        L_0x0053:
            r3 = r4
            goto L_0x020e
        L_0x0056:
            int r11 = r18.length()
            if (r10 < r11) goto L_0x005d
            goto L_0x0053
        L_0x005d:
            char r11 = r1.charAt(r10)
            int r10 = r1.indexOf(r12, r10)
            if (r10 != r3) goto L_0x006c
            int r10 = r18.length()
            goto L_0x006d
        L_0x006c:
            int r10 = r10 + r4
        L_0x006d:
            int r12 = r10 + -2
            char r13 = r1.charAt(r12)
            r14 = 47
            if (r13 != r14) goto L_0x0079
            r13 = r4
            goto L_0x007a
        L_0x0079:
            r13 = r8
        L_0x007a:
            if (r11 != r14) goto L_0x007f
            r16 = r15
            goto L_0x0081
        L_0x007f:
            r16 = r4
        L_0x0081:
            int r9 = r9 + r16
            if (r13 == 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            int r12 = r10 + -1
        L_0x0088:
            java.lang.String r9 = r1.substring(r9, r12)
            java.lang.String r12 = r9.trim()
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x0098
            goto L_0x0169
        L_0x0098:
            java.lang.String r12 = r9.trim()
            boolean r16 = r12.isEmpty()
            r16 = r16 ^ 1
            com.google.android.gms.internal.ads.zzdd.zzd(r16)
            java.lang.String r16 = com.google.android.gms.internal.ads.zzex.zza
            java.lang.String r4 = "[ \\.]"
            java.lang.String[] r4 = r12.split(r4, r15)
            r4 = r4[r8]
            int r12 = r4.hashCode()
            r8 = 98
            if (r12 == r8) goto L_0x011b
            r8 = 99
            if (r12 == r8) goto L_0x0111
            r8 = 105(0x69, float:1.47E-43)
            if (r12 == r8) goto L_0x0108
            r8 = 3650(0xe42, float:5.115E-42)
            if (r12 == r8) goto L_0x00fe
            r8 = 3314158(0x3291ee, float:4.644125E-39)
            if (r12 == r8) goto L_0x00f4
            r8 = 3511770(0x3595da, float:4.921038E-39)
            if (r12 == r8) goto L_0x00ea
            r8 = 117(0x75, float:1.64E-43)
            if (r12 == r8) goto L_0x00e0
            r8 = 118(0x76, float:1.65E-43)
            if (r12 == r8) goto L_0x00d6
            goto L_0x0125
        L_0x00d6:
            java.lang.String r8 = "v"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 7
            goto L_0x0126
        L_0x00e0:
            java.lang.String r8 = "u"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 6
            goto L_0x0126
        L_0x00ea:
            java.lang.String r8 = "ruby"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 4
            goto L_0x0126
        L_0x00f4:
            java.lang.String r8 = "lang"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 3
            goto L_0x0126
        L_0x00fe:
            java.lang.String r8 = "rt"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 5
            goto L_0x0126
        L_0x0108:
            java.lang.String r8 = "i"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            goto L_0x0126
        L_0x0111:
            java.lang.String r8 = "c"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 1
            goto L_0x0126
        L_0x011b:
            java.lang.String r8 = "b"
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L_0x0125
            r15 = 0
            goto L_0x0126
        L_0x0125:
            r15 = r3
        L_0x0126:
            switch(r15) {
                case 0: goto L_0x012a;
                case 1: goto L_0x012a;
                case 2: goto L_0x012a;
                case 3: goto L_0x012a;
                case 4: goto L_0x012a;
                case 5: goto L_0x012a;
                case 6: goto L_0x012a;
                case 7: goto L_0x012a;
                default: goto L_0x0129;
            }
        L_0x0129:
            goto L_0x0169
        L_0x012a:
            if (r11 != r14) goto L_0x015c
        L_0x012c:
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L_0x0133
            goto L_0x0169
        L_0x0133:
            java.lang.Object r8 = r6.pop()
            com.google.android.gms.internal.ads.zzamh r8 = (com.google.android.gms.internal.ads.zzamh) r8
            zzg(r0, r8, r7, r5, r2)
            boolean r9 = r6.isEmpty()
            if (r9 != 0) goto L_0x0150
            com.google.android.gms.internal.ads.zzamg r9 = new com.google.android.gms.internal.ads.zzamg
            int r11 = r5.length()
            r12 = 0
            r9.<init>(r8, r11, r12)
            r7.add(r9)
            goto L_0x0153
        L_0x0150:
            r7.clear()
        L_0x0153:
            java.lang.String r8 = r8.zza
            boolean r8 = r8.equals(r4)
            if (r8 == 0) goto L_0x012c
            goto L_0x0169
        L_0x015c:
            if (r13 != 0) goto L_0x0169
            int r4 = r5.length()
            com.google.android.gms.internal.ads.zzamh r4 = com.google.android.gms.internal.ads.zzamh.zza(r9, r4)
            r6.push(r4)
        L_0x0169:
            r9 = r10
            r4 = 1
        L_0x016b:
            r8 = 0
            goto L_0x0019
        L_0x016e:
            r4 = 59
            int r4 = r1.indexOf(r4, r10)
            r8 = 32
            int r9 = r1.indexOf(r8, r10)
            if (r4 != r3) goto L_0x017e
            r4 = r9
            goto L_0x0184
        L_0x017e:
            if (r9 == r3) goto L_0x0184
            int r4 = java.lang.Math.min(r4, r9)
        L_0x0184:
            if (r4 == r3) goto L_0x020a
            java.lang.String r10 = r1.substring(r10, r4)
            int r11 = r10.hashCode()
            r3 = 3309(0xced, float:4.637E-42)
            if (r11 == r3) goto L_0x01bf
            r3 = 3464(0xd88, float:4.854E-42)
            if (r11 == r3) goto L_0x01b5
            r3 = 96708(0x179c4, float:1.35517E-40)
            if (r11 == r3) goto L_0x01ab
            r3 = 3374865(0x337f11, float:4.729193E-39)
            if (r11 == r3) goto L_0x01a1
            goto L_0x01c9
        L_0x01a1:
            java.lang.String r3 = "nbsp"
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x01c9
            r3 = r15
            goto L_0x01ca
        L_0x01ab:
            java.lang.String r3 = "amp"
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x01c9
            r3 = 3
            goto L_0x01ca
        L_0x01b5:
            java.lang.String r3 = "lt"
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x01c9
            r3 = 0
            goto L_0x01ca
        L_0x01bf:
            java.lang.String r3 = "gt"
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x01c9
            r3 = 1
            goto L_0x01ca
        L_0x01c9:
            r3 = -1
        L_0x01ca:
            if (r3 == 0) goto L_0x01f9
            r11 = 1
            if (r3 == r11) goto L_0x01f5
            if (r3 == r15) goto L_0x01f1
            r11 = 3
            if (r3 == r11) goto L_0x01ed
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "ignoring unsupported entity: '&"
            r3.<init>(r8)
            r3.append(r10)
            java.lang.String r8 = ";'"
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            java.lang.String r8 = "WebvttCueParser"
            com.google.android.gms.internal.ads.zzea.zzf(r8, r3)
            goto L_0x01fc
        L_0x01ed:
            r5.append(r14)
            goto L_0x01fc
        L_0x01f1:
            r5.append(r8)
            goto L_0x01fc
        L_0x01f5:
            r5.append(r12)
            goto L_0x01fc
        L_0x01f9:
            r5.append(r13)
        L_0x01fc:
            if (r4 != r9) goto L_0x0203
            java.lang.String r3 = " "
            r5.append(r3)
        L_0x0203:
            r3 = 1
            int r9 = r4 + 1
            r4 = r3
        L_0x0207:
            r3 = -1
            goto L_0x016b
        L_0x020a:
            r3 = 1
            r5.append(r11)
        L_0x020e:
            r4 = r3
            r9 = r10
            goto L_0x0207
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zza(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    public static zzcs zzb(String str) {
        zzamj zzamj = new zzamj();
        zzh(str, zzamj);
        return zzamj.zza();
    }

    @Nullable
    public static zzame zzc(zzen zzen, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String zzz = zzen.zzz(charset);
        if (zzz != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(zzz);
            if (matcher.matches()) {
                return zze((String) null, matcher, zzen, list);
            }
            String zzz2 = zzen.zzz(charset);
            if (zzz2 != null) {
                Matcher matcher2 = pattern.matcher(zzz2);
                if (matcher2.matches()) {
                    return zze(zzz.trim(), matcher2, zzen, list);
                }
            }
        }
        return null;
    }

    private static int zzd(List list, @Nullable String str, zzamh zzamh) {
        List zzf = zzf(list, str, zzamh);
        for (int i = 0; i < zzf.size(); i++) {
            zzamd zzamd = ((zzami) zzf.get(i)).zzb;
            if (zzamd.zze() != -1) {
                return zzamd.zze();
            }
        }
        return -1;
    }

    @Nullable
    private static zzame zze(@Nullable String str, Matcher matcher, zzen zzen, List list) {
        zzamj zzamj = new zzamj();
        try {
            String group = matcher.group(1);
            group.getClass();
            zzamj.zza = zzamn.zzb(group);
            String group2 = matcher.group(2);
            group2.getClass();
            zzamj.zzb = zzamn.zzb(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            zzh(group3, zzamj);
            StringBuilder sb = new StringBuilder();
            String zzz = zzen.zzz(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(zzz)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(zzz.trim());
                zzz = zzen.zzz(StandardCharsets.UTF_8);
            }
            zzamj.zzc = zza(str, sb.toString(), list);
            return new zzame(zzamj.zza().zzq(), zzamj.zza, zzamj.zzb);
        } catch (IllegalArgumentException unused) {
            zzea.zzf("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    private static List zzf(List list, @Nullable String str, zzamh zzamh) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzamd zzamd = (zzamd) list.get(i);
            int zzf = zzamd.zzf(str, zzamh.zza, zzamh.zzd, zzamh.zzc);
            if (zzf > 0) {
                arrayList.add(new zzami(zzf, zzamd));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:115:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0170  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void zzg(@androidx.annotation.Nullable java.lang.String r17, com.google.android.gms.internal.ads.zzamh r18, java.util.List r19, android.text.SpannableStringBuilder r20, java.util.List r21) {
        /*
            r0 = r17
            r1 = r18
            r2 = r20
            r3 = r21
            int r4 = r1.zzb
            int r5 = r20.length()
            java.lang.String r6 = r1.zza
            int r7 = r6.hashCode()
            r10 = -1
            if (r7 == 0) goto L_0x007c
            r13 = 105(0x69, float:1.47E-43)
            if (r7 == r13) goto L_0x0072
            r13 = 3314158(0x3291ee, float:4.644125E-39)
            if (r7 == r13) goto L_0x0068
            r13 = 3511770(0x3595da, float:4.921038E-39)
            if (r7 == r13) goto L_0x005e
            r13 = 98
            if (r7 == r13) goto L_0x0054
            r13 = 99
            if (r7 == r13) goto L_0x004a
            r13 = 117(0x75, float:1.64E-43)
            if (r7 == r13) goto L_0x0040
            r13 = 118(0x76, float:1.65E-43)
            if (r7 == r13) goto L_0x0036
            goto L_0x0086
        L_0x0036:
            java.lang.String r7 = "v"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 5
            goto L_0x0087
        L_0x0040:
            java.lang.String r7 = "u"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 3
            goto L_0x0087
        L_0x004a:
            java.lang.String r7 = "c"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 4
            goto L_0x0087
        L_0x0054:
            java.lang.String r7 = "b"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 0
            goto L_0x0087
        L_0x005e:
            java.lang.String r7 = "ruby"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 2
            goto L_0x0087
        L_0x0068:
            java.lang.String r7 = "lang"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 6
            goto L_0x0087
        L_0x0072:
            java.lang.String r7 = "i"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 1
            goto L_0x0087
        L_0x007c:
            java.lang.String r7 = ""
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0086
            r6 = 7
            goto L_0x0087
        L_0x0086:
            r6 = r10
        L_0x0087:
            r7 = 33
            switch(r6) {
                case 0: goto L_0x0161;
                case 1: goto L_0x015c;
                case 2: goto L_0x00e7;
                case 3: goto L_0x00e2;
                case 4: goto L_0x009a;
                case 5: goto L_0x008e;
                case 6: goto L_0x0165;
                case 7: goto L_0x0165;
                default: goto L_0x008c;
            }
        L_0x008c:
            goto L_0x0221
        L_0x008e:
            java.lang.String r6 = r1.zzc
            com.google.android.gms.internal.ads.zzdc r13 = new com.google.android.gms.internal.ads.zzdc
            r13.<init>(r6)
            r2.setSpan(r13, r4, r5, r7)
            goto L_0x0165
        L_0x009a:
            java.util.Set r6 = r1.zzd
            java.util.Iterator r6 = r6.iterator()
        L_0x00a0:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L_0x0165
            java.lang.Object r13 = r6.next()
            java.lang.String r13 = (java.lang.String) r13
            java.util.Map r14 = zzc
            boolean r15 = r14.containsKey(r13)
            if (r15 == 0) goto L_0x00c7
            java.lang.Object r13 = r14.get(r13)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            android.text.style.ForegroundColorSpan r14 = new android.text.style.ForegroundColorSpan
            r14.<init>(r13)
            r2.setSpan(r14, r4, r5, r7)
            goto L_0x00a0
        L_0x00c7:
            java.util.Map r14 = zzd
            boolean r15 = r14.containsKey(r13)
            if (r15 == 0) goto L_0x00a0
            java.lang.Object r13 = r14.get(r13)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            android.text.style.BackgroundColorSpan r14 = new android.text.style.BackgroundColorSpan
            r14.<init>(r13)
            r2.setSpan(r14, r4, r5, r7)
            goto L_0x00a0
        L_0x00e2:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO0(r2, r4, r5, r7)
            goto L_0x0165
        L_0x00e7:
            int r6 = zzd(r3, r0, r1)
            java.util.ArrayList r13 = new java.util.ArrayList
            int r14 = r19.size()
            r13.<init>(r14)
            r14 = r19
            r13.addAll(r14)
            java.util.Comparator r14 = com.google.android.gms.internal.ads.zzamg.zza
            java.util.Collections.sort(r13, r14)
            r11 = r4
            r14 = 0
            r15 = 0
        L_0x0103:
            int r8 = r13.size()
            if (r14 >= r8) goto L_0x0165
            java.lang.Object r8 = r13.get(r14)
            com.google.android.gms.internal.ads.zzamg r8 = (com.google.android.gms.internal.ads.zzamg) r8
            com.google.android.gms.internal.ads.zzamh r8 = r8.zzb
            java.lang.String r8 = r8.zza
            java.lang.String r12 = "rt"
            boolean r8 = r12.equals(r8)
            if (r8 == 0) goto L_0x0158
            java.lang.Object r8 = r13.get(r14)
            com.google.android.gms.internal.ads.zzamg r8 = (com.google.android.gms.internal.ads.zzamg) r8
            com.google.android.gms.internal.ads.zzamh r12 = r8.zzb
            int r12 = zzd(r3, r0, r12)
            if (r12 == r10) goto L_0x012e
            goto L_0x0133
        L_0x012e:
            if (r6 == r10) goto L_0x0132
            r12 = r6
            goto L_0x0133
        L_0x0132:
            r12 = 1
        L_0x0133:
            com.google.android.gms.internal.ads.zzamh r10 = r8.zzb
            int r10 = r10.zzb
            int r10 = r10 - r15
            int r8 = r8.zzc
            int r8 = r8 - r15
            java.lang.CharSequence r16 = r2.subSequence(r10, r8)
            r2.delete(r10, r8)
            com.google.android.gms.internal.ads.zzcz r8 = new com.google.android.gms.internal.ads.zzcz
            java.lang.String r9 = r16.toString()
            r8.<init>(r9, r12)
            r2.setSpan(r8, r11, r10, r7)
            int r8 = r16.length()
            int r15 = r15 + r8
            r11 = r10
        L_0x0158:
            int r14 = r14 + 1
            r10 = -1
            goto L_0x0103
        L_0x015c:
            r6 = 2
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r6, r2, r4, r5, r7)
            goto L_0x0165
        L_0x0161:
            r6 = 1
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r6, r2, r4, r5, r7)
        L_0x0165:
            java.util.List r0 = zzf(r3, r0, r1)
            r11 = 0
        L_0x016a:
            int r1 = r0.size()
            if (r11 >= r1) goto L_0x0221
            java.lang.Object r1 = r0.get(r11)
            com.google.android.gms.internal.ads.zzami r1 = (com.google.android.gms.internal.ads.zzami) r1
            com.google.android.gms.internal.ads.zzamd r1 = r1.zzb
            if (r1 != 0) goto L_0x0180
            r6 = -1
            r8 = 2
            r9 = 3
            r12 = 1
            goto L_0x021d
        L_0x0180:
            int r3 = r1.zzg()
            r6 = -1
            if (r3 == r6) goto L_0x0193
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            int r8 = r1.zzg()
            r3.<init>(r8)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
        L_0x0193:
            boolean r3 = r1.zzz()
            if (r3 == 0) goto L_0x019c
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO0(r2, r4, r5, r7)
        L_0x019c:
            boolean r3 = r1.zzy()
            if (r3 == 0) goto L_0x01ae
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            int r8 = r1.zzc()
            r3.<init>(r8)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
        L_0x01ae:
            boolean r3 = r1.zzx()
            if (r3 == 0) goto L_0x01c0
            android.text.style.BackgroundColorSpan r3 = new android.text.style.BackgroundColorSpan
            int r8 = r1.zzb()
            r3.<init>(r8)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
        L_0x01c0:
            java.lang.String r3 = r1.zzr()
            if (r3 == 0) goto L_0x01d2
            android.text.style.TypefaceSpan r3 = new android.text.style.TypefaceSpan
            java.lang.String r8 = r1.zzr()
            r3.<init>(r8)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
        L_0x01d2:
            int r3 = r1.zzd()
            r8 = 1
            if (r3 == r8) goto L_0x01ff
            r8 = 2
            if (r3 == r8) goto L_0x01f1
            r9 = 3
            if (r3 == r9) goto L_0x01e1
        L_0x01df:
            r12 = 1
            goto L_0x020f
        L_0x01e1:
            android.text.style.RelativeSizeSpan r3 = new android.text.style.RelativeSizeSpan
            float r10 = r1.zza()
            r12 = 1120403456(0x42c80000, float:100.0)
            float r10 = r10 / r12
            r3.<init>(r10)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
            goto L_0x01df
        L_0x01f1:
            r9 = 3
            android.text.style.RelativeSizeSpan r3 = new android.text.style.RelativeSizeSpan
            float r10 = r1.zza()
            r3.<init>(r10)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
            goto L_0x01df
        L_0x01ff:
            r8 = 2
            r9 = 3
            android.text.style.AbsoluteSizeSpan r3 = new android.text.style.AbsoluteSizeSpan
            float r10 = r1.zza()
            int r10 = (int) r10
            r12 = 1
            r3.<init>(r10, r12)
            com.google.android.gms.internal.ads.zzda.zzb(r2, r3, r4, r5, r7)
        L_0x020f:
            boolean r1 = r1.zzw()
            if (r1 == 0) goto L_0x021d
            com.google.android.gms.internal.ads.zzcy r1 = new com.google.android.gms.internal.ads.zzcy
            r1.<init>()
            r2.setSpan(r1, r4, r5, r7)
        L_0x021d:
            int r11 = r11 + 1
            goto L_0x016a
        L_0x0221:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zzg(java.lang.String, com.google.android.gms.internal.ads.zzamh, java.util.List, android.text.SpannableStringBuilder, java.util.List):void");
    }

    private static void zzh(String str, zzamj zzamj) {
        zzamj zzamj2 = zzamj;
        Matcher matcher = zzb.matcher(str);
        while (matcher.find()) {
            int i = 1;
            String group = matcher.group(1);
            group.getClass();
            int i2 = 2;
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                char c = 65535;
                if ("line".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        switch (substring.hashCode()) {
                            case -1364013995:
                                if (substring.equals(TtmlNode.CENTER)) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (substring.equals("middle")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 100571:
                                if (substring.equals(TtmlNode.END)) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    c = 0;
                                    break;
                                }
                                break;
                        }
                        if (c == 0) {
                            i2 = 0;
                        } else if (c == 1 || c == 2) {
                            i2 = 1;
                        } else if (c != 3) {
                            zzea.zzf("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                            i2 = Integer.MIN_VALUE;
                        }
                        zzamj2.zzg = i2;
                        group2 = group2.substring(0, indexOf);
                    }
                    if (group2.endsWith("%")) {
                        zzamj2.zze = zzamn.zza(group2);
                        zzamj2.zzf = 0;
                    } else {
                        zzamj2.zze = (float) Integer.parseInt(group2);
                        zzamj2.zzf = 1;
                    }
                } else if ("align".equals(group)) {
                    switch (group2.hashCode()) {
                        case -1364013995:
                            if (group2.equals(TtmlNode.CENTER)) {
                                c = 2;
                                break;
                            }
                            break;
                        case -1074341483:
                            if (group2.equals("middle")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 100571:
                            if (group2.equals(TtmlNode.END)) {
                                c = 4;
                                break;
                            }
                            break;
                        case 3317767:
                            if (group2.equals("left")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 108511772:
                            if (group2.equals(TtmlNode.RIGHT)) {
                                c = 5;
                                break;
                            }
                            break;
                        case 109757538:
                            if (group2.equals("start")) {
                                c = 0;
                                break;
                            }
                            break;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            if (!(c == 2 || c == 3)) {
                                if (c == 4) {
                                    i = 3;
                                } else if (c != 5) {
                                    zzea.zzf("WebvttCueParser", "Invalid alignment value: ".concat(group2));
                                } else {
                                    i = 5;
                                }
                            }
                            i = 2;
                        } else {
                            i = 4;
                        }
                    }
                    zzamj2.zzd = i;
                } else if (d9.h.L.equals(group)) {
                    int indexOf2 = group2.indexOf(44);
                    if (indexOf2 != -1) {
                        String substring2 = group2.substring(indexOf2 + 1);
                        switch (substring2.hashCode()) {
                            case -1842484672:
                                if (substring2.equals("line-left")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1364013995:
                                if (substring2.equals(TtmlNode.CENTER)) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case -1276788989:
                                if (substring2.equals("line-right")) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (substring2.equals("middle")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 100571:
                                if (substring2.equals(TtmlNode.END)) {
                                    c = 5;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (substring2.equals("start")) {
                                    c = 1;
                                    break;
                                }
                                break;
                        }
                        if (c == 0 || c == 1) {
                            i = 0;
                        } else if (!(c == 2 || c == 3)) {
                            if (c == 4 || c == 5) {
                                i = 2;
                            } else {
                                zzea.zzf("WebvttCueParser", "Invalid anchor value: ".concat(substring2));
                                i = Integer.MIN_VALUE;
                            }
                        }
                        zzamj2.zzi = i;
                        group2 = group2.substring(0, indexOf2);
                    }
                    zzamj2.zzh = zzamn.zza(group2);
                } else if ("size".equals(group)) {
                    zzamj2.zzj = zzamn.zza(group2);
                } else if (!"vertical".equals(group)) {
                    zzea.zzf("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                } else {
                    int hashCode = group2.hashCode();
                    if (hashCode != 3462) {
                        if (hashCode == 3642 && group2.equals("rl")) {
                            c = 0;
                        }
                    } else if (group2.equals("lr")) {
                        c = 1;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            zzea.zzf("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                            i = Integer.MIN_VALUE;
                        } else {
                            i = 2;
                        }
                    }
                    zzamj2.zzk = i;
                }
            } catch (NumberFormatException unused) {
                zzea.zzf("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }
}
