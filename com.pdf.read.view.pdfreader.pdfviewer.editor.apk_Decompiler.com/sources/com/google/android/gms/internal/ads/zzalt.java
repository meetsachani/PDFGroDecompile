package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class zzalt implements zzakt {
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzalr zzh = new zzalr(30.0f, 1, 1);
    private final XmlPullParserFactory zzi;

    public zzalt() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.zzi = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c7, code lost:
        if (r13.equals("s") != false) goto L_0x00f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static long zzc(java.lang.String r13, com.google.android.gms.internal.ads.zzalr r14) throws com.google.android.gms.internal.ads.zzakp {
        /*
            java.util.regex.Pattern r0 = zzc
            java.util.regex.Matcher r0 = r0.matcher(r13)
            boolean r1 = r0.matches()
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L_0x007c
            java.lang.String r13 = r0.group(r8)
            r13.getClass()
            long r8 = java.lang.Long.parseLong(r13)
            r10 = 3600(0xe10, double:1.7786E-320)
            long r8 = r8 * r10
            java.lang.String r13 = r0.group(r7)
            r13.getClass()
            double r7 = (double) r8
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            java.lang.String r13 = r0.group(r6)
            r13.getClass()
            double r9 = (double) r9
            double r7 = r7 + r9
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            java.lang.String r13 = r0.group(r5)
            r5 = 0
            if (r13 == 0) goto L_0x004e
            double r11 = java.lang.Double.parseDouble(r13)
            goto L_0x004f
        L_0x004e:
            r11 = r5
        L_0x004f:
            double r7 = r7 + r9
            java.lang.String r13 = r0.group(r4)
            if (r13 == 0) goto L_0x0060
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r1 = r14.zza
            float r13 = r13 / r1
            double r9 = (double) r13
            goto L_0x0061
        L_0x0060:
            r9 = r5
        L_0x0061:
            double r7 = r7 + r11
            r13 = 6
            java.lang.String r13 = r0.group(r13)
            if (r13 == 0) goto L_0x0077
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.zzb
            double r4 = (double) r13
            float r13 = r14.zza
            double r13 = (double) r13
            double r0 = r0 / r4
            double r5 = r0 / r13
        L_0x0077:
            double r7 = r7 + r9
            double r7 = r7 + r5
            double r7 = r7 * r2
            long r13 = (long) r7
            return r13
        L_0x007c:
            java.util.regex.Pattern r0 = zzd
            java.util.regex.Matcher r0 = r0.matcher(r13)
            boolean r1 = r0.matches()
            if (r1 == 0) goto L_0x011a
            java.lang.String r13 = r0.group(r8)
            r13.getClass()
            double r9 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r0.group(r7)
            r13.getClass()
            int r0 = r13.hashCode()
            r1 = 102(0x66, float:1.43E-43)
            if (r0 == r1) goto L_0x00e8
            r1 = 104(0x68, float:1.46E-43)
            if (r0 == r1) goto L_0x00de
            r1 = 109(0x6d, float:1.53E-43)
            if (r0 == r1) goto L_0x00d4
            r1 = 3494(0xda6, float:4.896E-42)
            if (r0 == r1) goto L_0x00ca
            r1 = 115(0x73, float:1.61E-43)
            if (r0 == r1) goto L_0x00c1
            r1 = 116(0x74, float:1.63E-43)
            if (r0 == r1) goto L_0x00b7
            goto L_0x00f2
        L_0x00b7:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r4
            goto L_0x00f3
        L_0x00c1:
            java.lang.String r0 = "s"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            goto L_0x00f3
        L_0x00ca:
            java.lang.String r0 = "ms"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r6
            goto L_0x00f3
        L_0x00d4:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r8
            goto L_0x00f3
        L_0x00de:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = 0
            goto L_0x00f3
        L_0x00e8:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r5
            goto L_0x00f3
        L_0x00f2:
            r7 = -1
        L_0x00f3:
            if (r7 == 0) goto L_0x0111
            if (r7 == r8) goto L_0x010d
            if (r7 == r6) goto L_0x0107
            if (r7 == r5) goto L_0x0103
            if (r7 == r4) goto L_0x00fe
            goto L_0x0117
        L_0x00fe:
            int r13 = r14.zzc
            double r13 = (double) r13
        L_0x0101:
            double r9 = r9 / r13
            goto L_0x0117
        L_0x0103:
            float r13 = r14.zza
            double r13 = (double) r13
            goto L_0x0101
        L_0x0107:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
            goto L_0x0101
        L_0x010d:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        L_0x010f:
            double r9 = r9 * r13
            goto L_0x0117
        L_0x0111:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto L_0x010f
        L_0x0117:
            double r9 = r9 * r2
            long r13 = (long) r9
            return r13
        L_0x011a:
            java.lang.String r13 = java.lang.String.valueOf(r13)
            com.google.android.gms.internal.ads.zzakp r14 = new com.google.android.gms.internal.ads.zzakp
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = r0.concat(r13)
            r14.<init>(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzc(java.lang.String, com.google.android.gms.internal.ads.zzalr):long");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.text.Layout.Alignment zzd(java.lang.String r5) {
        /*
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfuv.zza(r5)
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L_0x0038;
                case 100571: goto L_0x002e;
                case 3317767: goto L_0x0024;
                case 108511772: goto L_0x001a;
                case 109757538: goto L_0x0010;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x0042
        L_0x0010:
            java.lang.String r0 = "start"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r4
            goto L_0x0043
        L_0x001a:
            java.lang.String r0 = "right"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r3
            goto L_0x0043
        L_0x0024:
            java.lang.String r0 = "left"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = 0
            goto L_0x0043
        L_0x002e:
            java.lang.String r0 = "end"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r2
            goto L_0x0043
        L_0x0038:
            java.lang.String r0 = "center"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r1
            goto L_0x0043
        L_0x0042:
            r5 = -1
        L_0x0043:
            if (r5 == 0) goto L_0x0055
            if (r5 == r4) goto L_0x0055
            if (r5 == r3) goto L_0x0052
            if (r5 == r2) goto L_0x0052
            if (r5 == r1) goto L_0x004f
            r5 = 0
            return r5
        L_0x004f:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_CENTER
            return r5
        L_0x0052:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r5
        L_0x0055:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzd(java.lang.String):android.text.Layout$Alignment");
    }

    private static zzalw zze(@Nullable zzalw zzalw) {
        return zzalw == null ? new zzalw() : zzalw;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.internal.ads.zzalw zzf(org.xmlpull.v1.XmlPullParser r14, com.google.android.gms.internal.ads.zzalw r15) {
        /*
            r0 = 1
            int r1 = r14.getAttributeCount()
            r2 = 0
            r3 = r2
        L_0x0007:
            if (r3 >= r1) goto L_0x03ee
            java.lang.String r4 = r14.getAttributeValue(r3)
            java.lang.String r5 = r14.getAttributeName(r3)
            int r6 = r5.hashCode()
            r7 = 5
            r8 = 4
            r9 = -1
            r10 = 3
            r11 = 2
            switch(r6) {
                case -1550943582: goto L_0x00d0;
                case -1289044182: goto L_0x00c5;
                case -1224696685: goto L_0x00bb;
                case -1065511464: goto L_0x00b1;
                case -1008619738: goto L_0x00a6;
                case -879295043: goto L_0x009b;
                case -734428249: goto L_0x0091;
                case 3355: goto L_0x0087;
                case 3511770: goto L_0x007c;
                case 94842723: goto L_0x0071;
                case 109403361: goto L_0x0065;
                case 110138194: goto L_0x0059;
                case 365601008: goto L_0x004e;
                case 921125321: goto L_0x0042;
                case 1115953443: goto L_0x0036;
                case 1287124693: goto L_0x002b;
                case 1754920356: goto L_0x001f;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x00da
        L_0x001f:
            java.lang.String r6 = "multiRowAlign"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 8
            goto L_0x00db
        L_0x002b:
            java.lang.String r6 = "backgroundColor"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r0
            goto L_0x00db
        L_0x0036:
            java.lang.String r6 = "rubyPosition"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 11
            goto L_0x00db
        L_0x0042:
            java.lang.String r6 = "textEmphasis"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 13
            goto L_0x00db
        L_0x004e:
            java.lang.String r6 = "fontSize"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r8
            goto L_0x00db
        L_0x0059:
            java.lang.String r6 = "textCombine"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 9
            goto L_0x00db
        L_0x0065:
            java.lang.String r6 = "shear"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 14
            goto L_0x00db
        L_0x0071:
            java.lang.String r6 = "color"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r11
            goto L_0x00db
        L_0x007c:
            java.lang.String r6 = "ruby"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 10
            goto L_0x00db
        L_0x0087:
            java.lang.String r6 = "id"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r2
            goto L_0x00db
        L_0x0091:
            java.lang.String r6 = "fontWeight"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r7
            goto L_0x00db
        L_0x009b:
            java.lang.String r6 = "textDecoration"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 12
            goto L_0x00db
        L_0x00a6:
            java.lang.String r6 = "origin"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 15
            goto L_0x00db
        L_0x00b1:
            java.lang.String r6 = "textAlign"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 7
            goto L_0x00db
        L_0x00bb:
            java.lang.String r6 = "fontFamily"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = r10
            goto L_0x00db
        L_0x00c5:
            java.lang.String r6 = "extent"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 16
            goto L_0x00db
        L_0x00d0:
            java.lang.String r6 = "fontStyle"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00da
            r5 = 6
            goto L_0x00db
        L_0x00da:
            r5 = r9
        L_0x00db:
            java.lang.String r6 = "TtmlParser"
            switch(r5) {
                case 0: goto L_0x03d8;
                case 1: goto L_0x03c6;
                case 2: goto L_0x03b4;
                case 3: goto L_0x03ac;
                case 4: goto L_0x02d3;
                case 5: goto L_0x02c4;
                case 6: goto L_0x02b5;
                case 7: goto L_0x02a8;
                case 8: goto L_0x029b;
                case 9: goto L_0x025d;
                case 10: goto L_0x01e4;
                case 11: goto L_0x01a6;
                case 12: goto L_0x0145;
                case 13: goto L_0x0138;
                case 14: goto L_0x00f4;
                case 15: goto L_0x00eb;
                case 16: goto L_0x00e2;
                default: goto L_0x00e0;
            }
        L_0x00e0:
            goto L_0x03eb
        L_0x00e2:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzo(r4)
            goto L_0x03eb
        L_0x00eb:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzx(r4)
            goto L_0x03eb
        L_0x00f4:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            java.util.regex.Pattern r5 = zza
            java.util.regex.Matcher r5 = r5.matcher(r4)
            boolean r7 = r5.matches()
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            if (r7 != 0) goto L_0x010d
            java.lang.String r5 = "Invalid value for shear: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r4, r5, r6)
            goto L_0x0133
        L_0x010d:
            java.lang.String r5 = r5.group(r0)     // Catch:{ NumberFormatException -> 0x0125 }
            r5.getClass()
            float r5 = java.lang.Float.parseFloat(r5)     // Catch:{ NumberFormatException -> 0x0125 }
            r7 = -1027080192(0xffffffffc2c80000, float:-100.0)
            float r5 = java.lang.Math.max(r7, r5)     // Catch:{ NumberFormatException -> 0x0125 }
            r7 = 1120403456(0x42c80000, float:100.0)
            float r8 = java.lang.Math.min(r7, r5)     // Catch:{ NumberFormatException -> 0x0125 }
            goto L_0x0133
        L_0x0125:
            r5 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r7 = "Failed to parse shear: "
            java.lang.String r4 = r7.concat(r4)
            com.google.android.gms.internal.ads.zzea.zzg(r6, r4, r5)
        L_0x0133:
            r15.zzA(r8)
            goto L_0x03eb
        L_0x0138:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            com.google.android.gms.internal.ads.zzalp r4 = com.google.android.gms.internal.ads.zzalp.zza(r4)
            r15.zzD(r4)
            goto L_0x03eb
        L_0x0145:
            java.lang.String r4 = com.google.android.gms.internal.ads.zzfuv.zza(r4)
            int r5 = r4.hashCode()
            switch(r5) {
                case -1461280213: goto L_0x016f;
                case -1026963764: goto L_0x0165;
                case 913457136: goto L_0x015b;
                case 1679736913: goto L_0x0151;
                default: goto L_0x0150;
            }
        L_0x0150:
            goto L_0x0178
        L_0x0151:
            java.lang.String r5 = "linethrough"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0178
            r9 = r2
            goto L_0x0178
        L_0x015b:
            java.lang.String r5 = "nolinethrough"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0178
            r9 = r0
            goto L_0x0178
        L_0x0165:
            java.lang.String r5 = "underline"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0178
            r9 = r11
            goto L_0x0178
        L_0x016f:
            java.lang.String r5 = "nounderline"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0178
            r9 = r10
        L_0x0178:
            if (r9 == 0) goto L_0x019d
            if (r9 == r0) goto L_0x0194
            if (r9 == r11) goto L_0x018b
            if (r9 == r10) goto L_0x0182
            goto L_0x03eb
        L_0x0182:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzE(r2)
            goto L_0x03eb
        L_0x018b:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzE(r0)
            goto L_0x03eb
        L_0x0194:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzv(r2)
            goto L_0x03eb
        L_0x019d:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzv(r0)
            goto L_0x03eb
        L_0x01a6:
            java.lang.String r4 = com.google.android.gms.internal.ads.zzfuv.zza(r4)
            int r5 = r4.hashCode()
            r6 = -1392885889(0xffffffffacfa3f7f, float:-7.112477E-12)
            if (r5 == r6) goto L_0x01c3
            r6 = 92734940(0x58705dc, float:1.2697491E-35)
            if (r5 == r6) goto L_0x01b9
            goto L_0x01cc
        L_0x01b9:
            java.lang.String r5 = "after"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x01cc
            r9 = r0
            goto L_0x01cc
        L_0x01c3:
            java.lang.String r5 = "before"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x01cc
            r9 = r2
        L_0x01cc:
            if (r9 == 0) goto L_0x01db
            if (r9 == r0) goto L_0x01d2
            goto L_0x03eb
        L_0x01d2:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzy(r11)
            goto L_0x03eb
        L_0x01db:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzy(r0)
            goto L_0x03eb
        L_0x01e4:
            java.lang.String r4 = com.google.android.gms.internal.ads.zzfuv.zza(r4)
            int r5 = r4.hashCode()
            switch(r5) {
                case -618561360: goto L_0x0222;
                case -410956671: goto L_0x0218;
                case -250518009: goto L_0x020e;
                case -136074796: goto L_0x0204;
                case 3016401: goto L_0x01fa;
                case 3556653: goto L_0x01f0;
                default: goto L_0x01ef;
            }
        L_0x01ef:
            goto L_0x022b
        L_0x01f0:
            java.lang.String r5 = "text"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r10
            goto L_0x022b
        L_0x01fa:
            java.lang.String r5 = "base"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r0
            goto L_0x022b
        L_0x0204:
            java.lang.String r5 = "textContainer"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r8
            goto L_0x022b
        L_0x020e:
            java.lang.String r5 = "delimiter"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r7
            goto L_0x022b
        L_0x0218:
            java.lang.String r5 = "container"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r2
            goto L_0x022b
        L_0x0222:
            java.lang.String r5 = "baseContainer"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x022b
            r9 = r11
        L_0x022b:
            if (r9 == 0) goto L_0x0254
            if (r9 == r0) goto L_0x024b
            if (r9 == r11) goto L_0x024b
            if (r9 == r10) goto L_0x0242
            if (r9 == r8) goto L_0x0242
            if (r9 == r7) goto L_0x0239
            goto L_0x03eb
        L_0x0239:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzz(r8)
            goto L_0x03eb
        L_0x0242:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzz(r10)
            goto L_0x03eb
        L_0x024b:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzz(r11)
            goto L_0x03eb
        L_0x0254:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzz(r0)
            goto L_0x03eb
        L_0x025d:
            java.lang.String r4 = com.google.android.gms.internal.ads.zzfuv.zza(r4)
            int r5 = r4.hashCode()
            r6 = 96673(0x179a1, float:1.35468E-40)
            if (r5 == r6) goto L_0x027a
            r6 = 3387192(0x33af38, float:4.746467E-39)
            if (r5 == r6) goto L_0x0270
            goto L_0x0283
        L_0x0270:
            java.lang.String r5 = "none"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0283
            r9 = r2
            goto L_0x0283
        L_0x027a:
            java.lang.String r5 = "all"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0283
            r9 = r0
        L_0x0283:
            if (r9 == 0) goto L_0x0292
            if (r9 == r0) goto L_0x0289
            goto L_0x03eb
        L_0x0289:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzC(r0)
            goto L_0x03eb
        L_0x0292:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzC(r2)
            goto L_0x03eb
        L_0x029b:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            android.text.Layout$Alignment r4 = zzd(r4)
            r15.zzw(r4)
            goto L_0x03eb
        L_0x02a8:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            android.text.Layout$Alignment r4 = zzd(r4)
            r15.zzB(r4)
            goto L_0x03eb
        L_0x02b5:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            java.lang.String r5 = "italic"
            boolean r4 = r5.equalsIgnoreCase(r4)
            r15.zzu(r4)
            goto L_0x03eb
        L_0x02c4:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            java.lang.String r5 = "bold"
            boolean r4 = r5.equalsIgnoreCase(r4)
            r15.zzn(r4)
            goto L_0x03eb
        L_0x02d3:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r5 = "\\s+"
            java.lang.String r7 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String[] r5 = r4.split(r5, r9)     // Catch:{ zzakp -> 0x03a6 }
            int r7 = r5.length     // Catch:{ zzakp -> 0x03a6 }
            if (r7 != r0) goto L_0x02e9
            java.util.regex.Pattern r5 = zze     // Catch:{ zzakp -> 0x03a6 }
            java.util.regex.Matcher r5 = r5.matcher(r4)     // Catch:{ zzakp -> 0x03a6 }
            goto L_0x02f8
        L_0x02e9:
            if (r7 != r11) goto L_0x038a
            java.util.regex.Pattern r7 = zze     // Catch:{ zzakp -> 0x03a6 }
            r5 = r5[r0]     // Catch:{ zzakp -> 0x03a6 }
            java.util.regex.Matcher r5 = r7.matcher(r5)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r7 = "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first."
            com.google.android.gms.internal.ads.zzea.zzf(r6, r7)     // Catch:{ zzakp -> 0x03a6 }
        L_0x02f8:
            boolean r7 = r5.matches()     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r8 = "'."
            if (r7 == 0) goto L_0x0370
            java.lang.String r7 = r5.group(r10)     // Catch:{ zzakp -> 0x03a6 }
            r7.getClass()
            int r12 = r7.hashCode()     // Catch:{ zzakp -> 0x03a6 }
            r13 = 37
            if (r12 == r13) goto L_0x032c
            r13 = 3240(0xca8, float:4.54E-42)
            if (r12 == r13) goto L_0x0322
            r13 = 3592(0xe08, float:5.033E-42)
            if (r12 == r13) goto L_0x0318
            goto L_0x0335
        L_0x0318:
            java.lang.String r12 = "px"
            boolean r12 = r7.equals(r12)
            if (r12 == 0) goto L_0x0335
            r9 = r2
            goto L_0x0335
        L_0x0322:
            java.lang.String r12 = "em"
            boolean r12 = r7.equals(r12)
            if (r12 == 0) goto L_0x0335
            r9 = r0
            goto L_0x0335
        L_0x032c:
            java.lang.String r12 = "%"
            boolean r12 = r7.equals(r12)
            if (r12 == 0) goto L_0x0335
            r9 = r11
        L_0x0335:
            if (r9 == 0) goto L_0x035d
            if (r9 == r0) goto L_0x0359
            if (r9 != r11) goto L_0x033f
            r15.zzs(r10)     // Catch:{ zzakp -> 0x03a6 }
            goto L_0x0360
        L_0x033f:
            com.google.android.gms.internal.ads.zzakp r5 = new com.google.android.gms.internal.ads.zzakp     // Catch:{ zzakp -> 0x03a6 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ zzakp -> 0x03a6 }
            r9.<init>()     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r10 = "Invalid unit for fontSize: '"
            r9.append(r10)     // Catch:{ zzakp -> 0x03a6 }
            r9.append(r7)     // Catch:{ zzakp -> 0x03a6 }
            r9.append(r8)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r7 = r9.toString()     // Catch:{ zzakp -> 0x03a6 }
            r5.<init>(r7)     // Catch:{ zzakp -> 0x03a6 }
            throw r5     // Catch:{ zzakp -> 0x03a6 }
        L_0x0359:
            r15.zzs(r11)     // Catch:{ zzakp -> 0x03a6 }
            goto L_0x0360
        L_0x035d:
            r15.zzs(r0)     // Catch:{ zzakp -> 0x03a6 }
        L_0x0360:
            java.lang.String r5 = r5.group(r0)     // Catch:{ zzakp -> 0x03a6 }
            r5.getClass()
            float r5 = java.lang.Float.parseFloat(r5)     // Catch:{ zzakp -> 0x03a6 }
            r15.zzr(r5)     // Catch:{ zzakp -> 0x03a6 }
            goto L_0x03eb
        L_0x0370:
            com.google.android.gms.internal.ads.zzakp r5 = new com.google.android.gms.internal.ads.zzakp     // Catch:{ zzakp -> 0x03a6 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ zzakp -> 0x03a6 }
            r7.<init>()     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r9 = "Invalid expression for fontSize: '"
            r7.append(r9)     // Catch:{ zzakp -> 0x03a6 }
            r7.append(r4)     // Catch:{ zzakp -> 0x03a6 }
            r7.append(r8)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r7 = r7.toString()     // Catch:{ zzakp -> 0x03a6 }
            r5.<init>(r7)     // Catch:{ zzakp -> 0x03a6 }
            throw r5     // Catch:{ zzakp -> 0x03a6 }
        L_0x038a:
            com.google.android.gms.internal.ads.zzakp r5 = new com.google.android.gms.internal.ads.zzakp     // Catch:{ zzakp -> 0x03a6 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ zzakp -> 0x03a6 }
            r8.<init>()     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r9 = "Invalid number of entries for fontSize: "
            r8.append(r9)     // Catch:{ zzakp -> 0x03a6 }
            r8.append(r7)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r7 = "."
            r8.append(r7)     // Catch:{ zzakp -> 0x03a6 }
            java.lang.String r7 = r8.toString()     // Catch:{ zzakp -> 0x03a6 }
            r5.<init>(r7)     // Catch:{ zzakp -> 0x03a6 }
            throw r5     // Catch:{ zzakp -> 0x03a6 }
        L_0x03a6:
            java.lang.String r5 = "Failed parsing fontSize value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r4, r5, r6)
            goto L_0x03eb
        L_0x03ac:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzq(r4)
            goto L_0x03eb
        L_0x03b4:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            int r5 = com.google.android.gms.internal.ads.zzdl.zzb(r4)     // Catch:{ IllegalArgumentException -> 0x03c0 }
            r15.zzp(r5)     // Catch:{ IllegalArgumentException -> 0x03c0 }
            goto L_0x03eb
        L_0x03c0:
            java.lang.String r5 = "Failed parsing color value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r4, r5, r6)
            goto L_0x03eb
        L_0x03c6:
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            int r5 = com.google.android.gms.internal.ads.zzdl.zzb(r4)     // Catch:{ IllegalArgumentException -> 0x03d2 }
            r15.zzm(r5)     // Catch:{ IllegalArgumentException -> 0x03d2 }
            goto L_0x03eb
        L_0x03d2:
            java.lang.String r5 = "Failed parsing background value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOoo(r4, r5, r6)
            goto L_0x03eb
        L_0x03d8:
            java.lang.String r5 = r14.getName()
            java.lang.String r6 = "style"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x03eb
            com.google.android.gms.internal.ads.zzalw r15 = zze(r15)
            r15.zzt(r4)
        L_0x03eb:
            int r3 = r3 + r0
            goto L_0x0007
        L_0x03ee:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzf(org.xmlpull.v1.XmlPullParser, com.google.android.gms.internal.ads.zzalw):com.google.android.gms.internal.ads.zzalw");
    }

    private static String[] zzg(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzex.zza;
        return trim.split("\\s+", -1);
    }

    public final void zza(byte[] bArr, int i, int i2, zzaks zzaks, zzdn zzdn) {
        zzakn.zza(zzb(bArr, i, i2), zzaks, zzdn);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v132, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v133, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v134, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v135, resolved type: java.lang.String} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:243|244) */
    /* JADX WARNING: Code restructure failed: missing block: B:219:?, code lost:
        com.google.android.gms.internal.ads.zzea.zzf("TtmlParser", r6.concat(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:?, code lost:
        r8 = r31;
        com.google.android.gms.internal.ads.zzea.zzf("TtmlParser", r8.concat(java.lang.String.valueOf(r1)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        com.google.android.gms.internal.ads.zzea.zzf("TtmlParser", r8.concat(java.lang.String.valueOf(r1)));
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:218:0x0424 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:243:0x04a3 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:266:0x04f6 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:80:0x0195 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x020a A[SYNTHETIC, Splitter:B:107:0x020a] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02ac A[Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }, LOOP:1: B:140:0x02ac->B:327:0x05db, LOOP_START, PHI: r3 r6 r8 r10 r30 r31 r32 r33 r34 r37 
      PHI: (r3v48 com.google.android.gms.internal.ads.zzalr) = (r3v9 com.google.android.gms.internal.ads.zzalr), (r3v50 com.google.android.gms.internal.ads.zzalr) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v10 java.lang.String) = (r6v7 java.lang.String), (r6v12 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v9 java.lang.String) = (r8v1 java.lang.String), (r8v11 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v26 java.lang.String) = (r10v4 java.lang.String), (r10v27 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r30v1 java.util.HashMap) = (r30v0 java.util.HashMap), (r30v2 java.util.HashMap) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r31v2 java.lang.String) = (r31v1 java.lang.String), (r31v4 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r32v8 java.lang.String) = (r32v5 java.lang.String), (r32v10 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r33v5 java.lang.String) = (r33v2 java.lang.String), (r33v7 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r34v8 java.util.HashMap) = (r34v5 java.util.HashMap), (r34v10 java.util.HashMap) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r37v8 java.lang.String) = (r37v1 java.lang.String), (r37v9 java.lang.String) binds: [B:139:0x02aa, B:327:0x05db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x054f  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x055e  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0572 A[Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x05ae  */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x05b7  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x05c6 A[Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x05ce A[Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x05db A[LOOP:1: B:140:0x02ac->B:327:0x05db, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x05f1  */
    /* JADX WARNING: Removed duplicated region for block: B:411:0x0716  */
    /* JADX WARNING: Removed duplicated region for block: B:425:0x073b  */
    /* JADX WARNING: Removed duplicated region for block: B:432:0x0753 A[Catch:{ zzakp -> 0x0757 }] */
    /* JADX WARNING: Removed duplicated region for block: B:477:0x05d6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a6 A[Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzako zzb(byte[] r50, int r51, int r52) {
        /*
            r49 = this;
            java.lang.String r3 = "Ignoring region with malformed extent: "
            java.lang.String r5 = "Ignoring region with missing tts:extent: "
            java.lang.String r6 = "Ignoring region with malformed origin: "
            java.lang.String r7 = "id"
            java.lang.String r8 = "image"
            java.lang.String r11 = ""
            java.lang.String r12 = "http://www.w3.org/ns/ttml#parameter"
            r13 = r49
            org.xmlpull.v1.XmlPullParserFactory r14 = r13.zzi     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            org.xmlpull.v1.XmlPullParser r14 = r14.newPullParser()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.HashMap r15 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r15.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalu r1 = new com.google.android.gms.internal.ads.zzalu     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r17 = ""
            r25 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r26 = -2147483648(0xffffffff80000000, float:-0.0)
            r16 = r1
            r18 = r25
            r19 = r25
            r20 = r26
            r21 = r26
            r22 = r25
            r23 = r25
            r24 = r26
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r2.put(r11, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r9 = r50
            r10 = r51
            r18 = r11
            r11 = r52
            r1.<init>(r9, r10, r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r9 = 0
            r14.setInput(r1, r9)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.ArrayDeque r1 = new java.util.ArrayDeque     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r10 = r14.getEventType()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalr r11 = zzh     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r19 = 15
            r20 = 0
            r21 = r9
            r25 = r21
            r23 = r11
            r24 = r19
            r22 = r20
            r9 = 1
        L_0x006f:
            if (r10 == r9) goto L_0x0807
            java.lang.Object r9 = r1.peek()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalq r9 = (com.google.android.gms.internal.ads.zzalq) r9     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r22 != 0) goto L_0x07ce
            java.lang.String r13 = r14.getName()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r26 = r1
            java.lang.String r1 = "tt"
            r28 = r9
            r9 = 2
            if (r10 != r9) goto L_0x077e
            boolean r9 = r1.equals(r13)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r10 = "extent"
            r29 = 1065353216(0x3f800000, float:1.0)
            r30 = r2
            java.lang.String r2 = "TtmlParser"
            if (r9 == 0) goto L_0x01ed
            java.lang.String r9 = "frameRate"
            java.lang.String r9 = r14.getAttributeValue(r12, r9)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r9 == 0) goto L_0x00ab
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x00a0:
            r31 = r3
            goto L_0x00ae
        L_0x00a3:
            r0 = move-exception
            r1 = r0
            goto L_0x080b
        L_0x00a7:
            r0 = move-exception
            r1 = r0
            goto L_0x0813
        L_0x00ab:
            r9 = 30
            goto L_0x00a0
        L_0x00ae:
            java.lang.String r3 = "frameRateMultiplier"
            java.lang.String r3 = r14.getAttributeValue(r12, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r32 = r5
            java.lang.String r5 = " "
            if (r3 == 0) goto L_0x00e3
            java.lang.String r23 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r33 = r6
            r6 = -1
            java.lang.String[] r3 = r3.split(r5, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r6 = r3.length     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r34 = r4
            r4 = 2
            if (r6 != r4) goto L_0x00cb
            r4 = 1
            goto L_0x00cd
        L_0x00cb:
            r4 = r20
        L_0x00cd:
            java.lang.String r6 = "frameRateMultiplier doesn't have 2 parts"
            com.google.android.gms.internal.ads.zzdd.zze(r4, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r4 = r3[r20]     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            float r4 = (float) r4     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r6 = 1
            r3 = r3[r6]     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            float r3 = (float) r3     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            float r4 = r4 / r3
            goto L_0x00e9
        L_0x00e3:
            r34 = r4
            r33 = r6
            r4 = r29
        L_0x00e9:
            int r3 = r11.zzb     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r6 = "subFrameRate"
            java.lang.String r6 = r14.getAttributeValue(r12, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r6 == 0) goto L_0x00f7
            int r3 = java.lang.Integer.parseInt(r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x00f7:
            int r6 = r11.zzc     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r23 = r6
            java.lang.String r6 = "tickRate"
            java.lang.String r6 = r14.getAttributeValue(r12, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r6 == 0) goto L_0x010a
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r35 = r11
            goto L_0x010e
        L_0x010a:
            r35 = r11
            r6 = r23
        L_0x010e:
            com.google.android.gms.internal.ads.zzalr r11 = new com.google.android.gms.internal.ads.zzalr     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            float r9 = (float) r9     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            float r9 = r9 * r4
            r11.<init>(r9, r3, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r3 = "cellResolution"
            java.lang.String r3 = r14.getAttributeValue(r12, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r3 != 0) goto L_0x0127
        L_0x011d:
            r37 = r7
            r23 = r11
            r36 = r12
        L_0x0123:
            r24 = r19
            goto L_0x019d
        L_0x0127:
            java.util.regex.Pattern r4 = zzg     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r4 = r4.matcher(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r6 = r4.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r9 = "Ignoring malformed cell resolution: "
            if (r6 != 0) goto L_0x013d
            java.lang.String r3 = r9.concat(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x011d
        L_0x013d:
            r6 = 1
            java.lang.String r23 = r4.group(r6)     // Catch:{ NumberFormatException -> 0x0190 }
            r23.getClass()
            int r6 = java.lang.Integer.parseInt(r23)     // Catch:{ NumberFormatException -> 0x0190 }
            r23 = r11
            r11 = 2
            java.lang.String r4 = r4.group(r11)     // Catch:{ NumberFormatException -> 0x018b }
            r4.getClass()
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x018b }
            if (r6 == 0) goto L_0x0165
            if (r4 == 0) goto L_0x015f
            r36 = r12
            r11 = 1
            goto L_0x0169
        L_0x015f:
            r36 = r12
            r4 = r20
            r11 = r4
            goto L_0x0169
        L_0x0165:
            r36 = r12
            r11 = r20
        L_0x0169:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0188 }
            r12.<init>()     // Catch:{ NumberFormatException -> 0x0188 }
            r37 = r7
            java.lang.String r7 = "Invalid cell resolution "
            r12.append(r7)     // Catch:{ NumberFormatException -> 0x0195 }
            r12.append(r6)     // Catch:{ NumberFormatException -> 0x0195 }
            r12.append(r5)     // Catch:{ NumberFormatException -> 0x0195 }
            r12.append(r4)     // Catch:{ NumberFormatException -> 0x0195 }
            java.lang.String r5 = r12.toString()     // Catch:{ NumberFormatException -> 0x0195 }
            com.google.android.gms.internal.ads.zzdd.zze(r11, r5)     // Catch:{ NumberFormatException -> 0x0195 }
            r24 = r4
            goto L_0x019d
        L_0x0188:
            r37 = r7
            goto L_0x0195
        L_0x018b:
            r37 = r7
        L_0x018d:
            r36 = r12
            goto L_0x0195
        L_0x0190:
            r37 = r7
            r23 = r11
            goto L_0x018d
        L_0x0195:
            java.lang.String r3 = r9.concat(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x0123
        L_0x019d:
            java.lang.String r3 = com.google.android.gms.internal.ads.zzey.zza(r14, r10)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r3 != 0) goto L_0x01a6
        L_0x01a3:
            r25 = 0
            goto L_0x01e6
        L_0x01a6:
            java.util.regex.Pattern r4 = zzf     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r4 = r4.matcher(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r5 = r4.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r5 != 0) goto L_0x01bc
            java.lang.String r4 = "Ignoring non-pixel tts extent: "
            java.lang.String r3 = r4.concat(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x01a3
        L_0x01bc:
            r5 = 1
            java.lang.String r6 = r4.group(r5)     // Catch:{ NumberFormatException -> 0x01dc }
            r6.getClass()
            int r5 = java.lang.Integer.parseInt(r6)     // Catch:{ NumberFormatException -> 0x01dc }
            r6 = 2
            java.lang.String r4 = r4.group(r6)     // Catch:{ NumberFormatException -> 0x01dc }
            r4.getClass()
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x01dc }
            com.google.android.gms.internal.ads.zzals r6 = new com.google.android.gms.internal.ads.zzals     // Catch:{ NumberFormatException -> 0x01dc }
            r6.<init>(r5, r4)     // Catch:{ NumberFormatException -> 0x01dc }
            r25 = r6
            goto L_0x01e6
        L_0x01dc:
            java.lang.String r4 = "Ignoring malformed tts extent: "
            java.lang.String r3 = r4.concat(r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x01a3
        L_0x01e6:
            r3 = r23
            r4 = r24
            r5 = r25
            goto L_0x01fc
        L_0x01ed:
            r31 = r3
            r34 = r4
            r32 = r5
            r33 = r6
            r37 = r7
            r35 = r11
            r36 = r12
            goto L_0x01e6
        L_0x01fc:
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r6 = "metadata"
            java.lang.String r7 = "region"
            java.lang.String r9 = "head"
            java.lang.String r11 = "style"
            if (r1 != 0) goto L_0x02a6
            boolean r1 = r13.equals(r9)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "body"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "div"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "p"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "span"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "br"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            boolean r1 = r13.equals(r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "styling"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "layout"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            boolean r1 = r13.equals(r7)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            boolean r1 = r13.equals(r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            boolean r1 = r13.equals(r8)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "data"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x02a6
            java.lang.String r1 = "information"
            boolean r1 = r13.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x0271
            goto L_0x02a6
        L_0x0271:
            java.lang.String r1 = r14.getName()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r6.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r7 = "Ignoring unsupported tag: "
            r6.append(r7)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r6.append(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r1 = r6.toString()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zze(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r23 = r3
            r24 = r4
            r25 = r5
            r3 = r26
            r6 = r30
            r12 = r32
            r48 = r33
            r5 = r34
            r34 = r37
            r1 = 1
            r2 = -1
            r4 = 5
            r22 = 1
            r32 = r8
            r8 = r31
            goto L_0x07ec
        L_0x02a6:
            boolean r1 = r9.equals(r13)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x05f1
        L_0x02ac:
            r14.next()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzc(r14, r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x0300
            java.lang.String r1 = com.google.android.gms.internal.ads.zzey.zza(r14, r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalw r12 = new com.google.android.gms.internal.ads.zzalw     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r12.<init>()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalw r12 = zzf(r14, r12)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x02e1
            java.lang.String[] r1 = zzg(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r13 = r1.length     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r23 = r3
            r3 = r20
        L_0x02cd:
            if (r3 >= r13) goto L_0x02e3
            r24 = r13
            r13 = r1[r3]     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.Object r13 = r15.get(r13)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalw r13 = (com.google.android.gms.internal.ads.zzalw) r13     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r12.zzl(r13)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r13 = 1
            int r3 = r3 + r13
            r13 = r24
            goto L_0x02cd
        L_0x02e1:
            r23 = r3
        L_0x02e3:
            java.lang.String r1 = r12.zzH()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x02ec
            r15.put(r1, r12)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x02ec:
            r24 = r6
            r6 = r30
            r12 = r32
            r48 = r33
            r33 = r34
            r34 = r37
            r32 = r8
        L_0x02fa:
            r8 = r31
            r31 = r10
            goto L_0x05d0
        L_0x0300:
            r23 = r3
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzc(r14, r7)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x034a
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzc(r14, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x02ec
        L_0x030e:
            r14.next()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzc(r14, r8)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x032c
            r3 = r37
            java.lang.String r1 = com.google.android.gms.internal.ads.zzey.zza(r14, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x0329
            java.lang.String r12 = r14.nextText()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r13 = r34
            r13.put(r1, r12)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x0330
        L_0x0329:
            r13 = r34
            goto L_0x0330
        L_0x032c:
            r13 = r34
            r3 = r37
        L_0x0330:
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzb(r14, r6)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x0345
            r34 = r3
            r24 = r6
            r6 = r30
            r12 = r32
            r48 = r33
            r32 = r8
            r33 = r13
            goto L_0x02fa
        L_0x0345:
            r37 = r3
            r34 = r13
            goto L_0x030e
        L_0x034a:
            r13 = r34
            r3 = r37
            java.lang.String r38 = com.google.android.gms.internal.ads.zzey.zza(r14, r3)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r38 != 0) goto L_0x0367
            r34 = r3
            r24 = r6
            r12 = r32
            r48 = r33
            r1 = 0
            r32 = r8
            r33 = r13
        L_0x0361:
            r8 = r31
        L_0x0363:
            r31 = r10
            goto L_0x05c4
        L_0x0367:
            java.lang.String r1 = "origin"
            java.lang.String r1 = com.google.android.gms.internal.ads.zzey.zza(r14, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 != 0) goto L_0x0381
            java.lang.String r12 = com.google.android.gms.internal.ads.zzey.zza(r14, r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r12 == 0) goto L_0x0381
            java.lang.Object r12 = r15.get(r12)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalw r12 = (com.google.android.gms.internal.ads.zzalw) r12     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r12 == 0) goto L_0x0381
            java.lang.String r1 = r12.zzI()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x0381:
            if (r1 == 0) goto L_0x043e
            java.util.regex.Pattern r12 = zzb     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r12 = r12.matcher(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r34 = r3
            java.util.regex.Pattern r3 = zzf     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r3 = r3.matcher(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r24 = r12.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r24 == 0) goto L_0x03d7
            r24 = r6
            r6 = 1
            java.lang.String r3 = r12.group(r6)     // Catch:{ NumberFormatException -> 0x03c4 }
            r3.getClass()
            float r3 = java.lang.Float.parseFloat(r3)     // Catch:{ NumberFormatException -> 0x03c4 }
            r6 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r6
            r6 = 2
            java.lang.String r12 = r12.group(r6)     // Catch:{ NumberFormatException -> 0x03c4 }
            r12.getClass()
            float r6 = java.lang.Float.parseFloat(r12)     // Catch:{ NumberFormatException -> 0x03c4 }
            r12 = 1120403456(0x42c80000, float:100.0)
            float r6 = r6 / r12
            r39 = r3
            r3 = r6
            r12 = r32
            r6 = r33
            r32 = r8
            r33 = r13
            goto L_0x044d
        L_0x03c4:
            r6 = r33
            java.lang.String r1 = r6.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r48 = r6
            r33 = r13
            r12 = r32
            r1 = 0
            r32 = r8
            goto L_0x0361
        L_0x03d7:
            r24 = r6
            r6 = r33
            boolean r12 = r3.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r12 == 0) goto L_0x042e
            if (r5 != 0) goto L_0x03f7
            r12 = r32
            java.lang.String r1 = r12.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r48 = r6
            r32 = r8
            r33 = r13
        L_0x03f2:
            r8 = r31
            r1 = 0
            goto L_0x0363
        L_0x03f7:
            r12 = r32
            r32 = r8
            r8 = 1
            java.lang.String r25 = r3.group(r8)     // Catch:{ NumberFormatException -> 0x0422 }
            r25.getClass()
            int r8 = java.lang.Integer.parseInt(r25)     // Catch:{ NumberFormatException -> 0x0422 }
            r33 = r13
            r13 = 2
            java.lang.String r3 = r3.group(r13)     // Catch:{ NumberFormatException -> 0x0424 }
            r3.getClass()
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0424 }
            float r8 = (float) r8     // Catch:{ NumberFormatException -> 0x0424 }
            int r13 = r5.zza     // Catch:{ NumberFormatException -> 0x0424 }
            float r13 = (float) r13     // Catch:{ NumberFormatException -> 0x0424 }
            float r8 = r8 / r13
            float r3 = (float) r3     // Catch:{ NumberFormatException -> 0x0424 }
            int r13 = r5.zzb     // Catch:{ NumberFormatException -> 0x0424 }
            float r13 = (float) r13
            float r3 = r3 / r13
            r39 = r8
            goto L_0x044d
        L_0x0422:
            r33 = r13
        L_0x0424:
            java.lang.String r1 = r6.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x042b:
            r48 = r6
            goto L_0x03f2
        L_0x042e:
            r33 = r13
            r12 = r32
            r32 = r8
            java.lang.String r3 = "Ignoring region with unsupported origin: "
            java.lang.String r1 = r3.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x042b
        L_0x043e:
            r34 = r3
            r24 = r6
            r12 = r32
            r6 = r33
            r32 = r8
            r33 = r13
            r3 = 0
            r39 = 0
        L_0x044d:
            java.lang.String r8 = com.google.android.gms.internal.ads.zzey.zza(r14, r10)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r8 != 0) goto L_0x0465
            java.lang.String r13 = com.google.android.gms.internal.ads.zzey.zza(r14, r11)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r13 == 0) goto L_0x0465
            java.lang.Object r13 = r15.get(r13)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalw r13 = (com.google.android.gms.internal.ads.zzalw) r13     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r13 == 0) goto L_0x0465
            java.lang.String r8 = r13.zzF()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x0465:
            if (r8 == 0) goto L_0x0512
            java.util.regex.Pattern r13 = zzb     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r13 = r13.matcher(r8)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r48 = r6
            java.util.regex.Pattern r6 = zzf     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.util.regex.Matcher r6 = r6.matcher(r8)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r8 = r13.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r8 == 0) goto L_0x04b5
            r8 = 1
            java.lang.String r6 = r13.group(r8)     // Catch:{ NumberFormatException -> 0x04a3 }
            r6.getClass()
            float r6 = java.lang.Float.parseFloat(r6)     // Catch:{ NumberFormatException -> 0x04a3 }
            r8 = 1120403456(0x42c80000, float:100.0)
            float r6 = r6 / r8
            r8 = 2
            java.lang.String r13 = r13.group(r8)     // Catch:{ NumberFormatException -> 0x04a3 }
            r13.getClass()
            float r1 = java.lang.Float.parseFloat(r13)     // Catch:{ NumberFormatException -> 0x04a3 }
            r8 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r8
            r44 = r1
            r43 = r6
            r8 = r31
            r31 = r10
            goto L_0x051c
        L_0x04a3:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r8 = r31
            java.lang.String r1 = r8.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x04b0:
            r31 = r10
        L_0x04b2:
            r1 = 0
            goto L_0x05c4
        L_0x04b5:
            r8 = r31
            boolean r13 = r6.matches()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r13 == 0) goto L_0x0502
            if (r5 != 0) goto L_0x04cb
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r1 = r12.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x04b0
        L_0x04cb:
            r13 = 1
            java.lang.String r25 = r6.group(r13)     // Catch:{ NumberFormatException -> 0x04f4 }
            r25.getClass()
            int r13 = java.lang.Integer.parseInt(r25)     // Catch:{ NumberFormatException -> 0x04f4 }
            r31 = r10
            r10 = 2
            java.lang.String r6 = r6.group(r10)     // Catch:{ NumberFormatException -> 0x04f6 }
            r6.getClass()
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ NumberFormatException -> 0x04f6 }
            float r10 = (float) r13     // Catch:{ NumberFormatException -> 0x04f6 }
            int r13 = r5.zza     // Catch:{ NumberFormatException -> 0x04f6 }
            float r13 = (float) r13     // Catch:{ NumberFormatException -> 0x04f6 }
            float r10 = r10 / r13
            float r6 = (float) r6     // Catch:{ NumberFormatException -> 0x04f6 }
            int r1 = r5.zzb     // Catch:{ NumberFormatException -> 0x04f6 }
            float r1 = (float) r1
            float r6 = r6 / r1
            r44 = r6
            r43 = r10
            goto L_0x051c
        L_0x04f4:
            r31 = r10
        L_0x04f6:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r1 = r8.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x04b2
        L_0x0502:
            r31 = r10
            java.lang.String r3 = "Ignoring region with unsupported extent: "
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.String r1 = r3.concat(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzea.zzf(r2, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x04b2
        L_0x0512:
            r48 = r6
            r8 = r31
            r31 = r10
            r43 = r29
            r44 = r43
        L_0x051c:
            java.lang.String r1 = "displayAlign"
            java.lang.String r1 = com.google.android.gms.internal.ads.zzey.zza(r14, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x0552
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfuv.zza(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r6 = r1.hashCode()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r10 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r6 == r10) goto L_0x0541
            r10 = 92734940(0x58705dc, float:1.2697491E-35)
            if (r6 == r10) goto L_0x0537
            goto L_0x054c
        L_0x0537:
            java.lang.String r6 = "after"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x054c
            r1 = 1
            goto L_0x054d
        L_0x0541:
            java.lang.String r6 = "center"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x054c
            r1 = r20
            goto L_0x054d
        L_0x054c:
            r1 = -1
        L_0x054d:
            if (r1 == 0) goto L_0x055e
            r6 = 1
            if (r1 == r6) goto L_0x0557
        L_0x0552:
            r40 = r3
            r42 = r20
            goto L_0x0567
        L_0x0557:
            float r3 = r3 + r44
            r40 = r3
            r42 = 2
            goto L_0x0567
        L_0x055e:
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = r44 / r1
            float r1 = r1 + r3
            r40 = r1
            r42 = 1
        L_0x0567:
            float r1 = (float) r4
            float r46 = r29 / r1
            java.lang.String r1 = "writingMode"
            java.lang.String r1 = com.google.android.gms.internal.ads.zzey.zza(r14, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x05b1
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfuv.zza(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r3 = r1.hashCode()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r6 = 3694(0xe6e, float:5.176E-42)
            if (r3 == r6) goto L_0x059d
            r6 = 3553396(0x363874, float:4.979368E-39)
            if (r3 == r6) goto L_0x0593
            r6 = 3553576(0x363928, float:4.97962E-39)
            if (r3 == r6) goto L_0x0589
            goto L_0x05a8
        L_0x0589:
            java.lang.String r3 = "tbrl"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x05a8
            r1 = 2
            goto L_0x05a9
        L_0x0593:
            java.lang.String r3 = "tblr"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x05a8
            r1 = 1
            goto L_0x05a9
        L_0x059d:
            java.lang.String r3 = "tb"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x05a8
            r1 = r20
            goto L_0x05a9
        L_0x05a8:
            r1 = -1
        L_0x05a9:
            if (r1 == 0) goto L_0x05b7
            r3 = 1
            if (r1 == r3) goto L_0x05b7
            r3 = 2
            if (r1 == r3) goto L_0x05b4
        L_0x05b1:
            r47 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x05b9
        L_0x05b4:
            r47 = 1
            goto L_0x05b9
        L_0x05b7:
            r47 = 2
        L_0x05b9:
            com.google.android.gms.internal.ads.zzalu r1 = new com.google.android.gms.internal.ads.zzalu     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r41 = 0
            r45 = 1
            r37 = r1
            r37.<init>(r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x05c4:
            if (r1 == 0) goto L_0x05ce
            java.lang.String r3 = r1.zza     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r6 = r30
            r6.put(r3, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            goto L_0x05d0
        L_0x05ce:
            r6 = r30
        L_0x05d0:
            boolean r1 = com.google.android.gms.internal.ads.zzey.zzb(r14, r9)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x05db
            r7 = r4
            r3 = r26
            goto L_0x075a
        L_0x05db:
            r30 = r6
            r3 = r23
            r6 = r24
            r10 = r31
            r37 = r34
            r31 = r8
            r8 = r32
            r34 = r33
            r33 = r48
            r32 = r12
            goto L_0x02ac
        L_0x05f1:
            r23 = r3
            r6 = r30
            r12 = r32
            r48 = r33
            r33 = r34
            r34 = r37
            r32 = r8
            r8 = r31
            int r1 = r14.getAttributeCount()     // Catch:{ zzakp -> 0x0769 }
            r3 = 0
            com.google.android.gms.internal.ads.zzalw r42 = zzf(r14, r3)     // Catch:{ zzakp -> 0x0769 }
            r43 = r3
            r45 = r43
            r44 = r18
            r13 = r20
            r24 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r29 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r37 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0621:
            if (r13 >= r1) goto L_0x06d4
            java.lang.String r3 = r14.getAttributeName(r13)     // Catch:{ zzakp -> 0x06cf }
            java.lang.String r9 = r14.getAttributeValue(r13)     // Catch:{ zzakp -> 0x06cf }
            int r10 = r3.hashCode()     // Catch:{ zzakp -> 0x06cf }
            switch(r10) {
                case -934795532: goto L_0x0664;
                case 99841: goto L_0x065a;
                case 100571: goto L_0x0650;
                case 93616297: goto L_0x0645;
                case 109780401: goto L_0x063d;
                case 1292595405: goto L_0x0633;
                default: goto L_0x0632;
            }
        L_0x0632:
            goto L_0x066c
        L_0x0633:
            java.lang.String r10 = "backgroundImage"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L_0x066c
            r3 = 5
            goto L_0x066d
        L_0x063d:
            boolean r3 = r3.equals(r11)
            if (r3 == 0) goto L_0x066c
            r3 = 3
            goto L_0x066d
        L_0x0645:
            java.lang.String r10 = "begin"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L_0x066c
            r3 = r20
            goto L_0x066d
        L_0x0650:
            java.lang.String r10 = "end"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L_0x066c
            r3 = 1
            goto L_0x066d
        L_0x065a:
            java.lang.String r10 = "dur"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L_0x066c
            r3 = 2
            goto L_0x066d
        L_0x0664:
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L_0x066c
            r3 = 4
            goto L_0x066d
        L_0x066c:
            r3 = -1
        L_0x066d:
            if (r3 == 0) goto L_0x06c1
            r10 = 1
            if (r3 == r10) goto L_0x06b9
            r10 = 2
            if (r3 == r10) goto L_0x06ac
            r10 = 3
            if (r3 == r10) goto L_0x06a1
            r10 = 4
            if (r3 == r10) goto L_0x0697
            r10 = 5
            if (r3 == r10) goto L_0x067f
            goto L_0x068c
        L_0x067f:
            java.lang.String r3 = "#"
            boolean r3 = r9.startsWith(r3)     // Catch:{ zzakp -> 0x0690 }
            if (r3 == 0) goto L_0x068c
            r3 = 1
            java.lang.String r45 = r9.substring(r3)     // Catch:{ zzakp -> 0x0690 }
        L_0x068c:
            r3 = r23
        L_0x068e:
            r9 = 1
            goto L_0x06c9
        L_0x0690:
            r0 = move-exception
        L_0x0691:
            r1 = r0
        L_0x0692:
            r7 = r4
        L_0x0693:
            r3 = r26
            goto L_0x076c
        L_0x0697:
            r10 = 5
            boolean r3 = r6.containsKey(r9)     // Catch:{ zzakp -> 0x0690 }
            if (r3 == 0) goto L_0x068c
            r44 = r9
            goto L_0x068c
        L_0x06a1:
            r10 = 5
            java.lang.String[] r3 = zzg(r9)     // Catch:{ zzakp -> 0x0690 }
            int r9 = r3.length     // Catch:{ zzakp -> 0x0690 }
            if (r9 <= 0) goto L_0x068c
            r43 = r3
            goto L_0x068c
        L_0x06ac:
            r3 = r23
            r10 = 5
            long r37 = zzc(r9, r3)     // Catch:{ zzakp -> 0x06b4 }
            goto L_0x068e
        L_0x06b4:
            r0 = move-exception
            r1 = r0
            r23 = r3
            goto L_0x0692
        L_0x06b9:
            r3 = r23
            r10 = 5
            long r24 = zzc(r9, r3)     // Catch:{ zzakp -> 0x06b4 }
            goto L_0x068e
        L_0x06c1:
            r3 = r23
            r10 = 5
            long r29 = zzc(r9, r3)     // Catch:{ zzakp -> 0x06b4 }
            goto L_0x068e
        L_0x06c9:
            int r13 = r13 + r9
            r23 = r3
            r3 = 0
            goto L_0x0621
        L_0x06cf:
            r0 = move-exception
            r3 = r23
            r10 = 5
            goto L_0x0691
        L_0x06d4:
            r3 = r23
            r10 = 5
            if (r28 == 0) goto L_0x070c
            r9 = r28
            long r10 = r9.zzd     // Catch:{ zzakp -> 0x06b4 }
            r39 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r10 > r39 ? 1 : (r10 == r39 ? 0 : -1))
            if (r1 == 0) goto L_0x0708
            int r1 = (r29 > r39 ? 1 : (r29 == r39 ? 0 : -1))
            if (r1 == 0) goto L_0x06ed
            long r27 = r29 + r10
            goto L_0x06ef
        L_0x06ed:
            r27 = r39
        L_0x06ef:
            int r1 = (r24 > r39 ? 1 : (r24 == r39 ? 0 : -1))
            if (r1 == 0) goto L_0x06fc
            long r24 = r24 + r10
            r1 = r9
        L_0x06f6:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0712
        L_0x06fc:
            r1 = r9
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r24 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0712
        L_0x0708:
            r1 = r9
            r27 = r29
            goto L_0x06f6
        L_0x070c:
            r9 = r28
            r27 = r29
            r1 = 0
            goto L_0x06f6
        L_0x0712:
            int r7 = (r24 > r10 ? 1 : (r24 == r10 ? 0 : -1))
            if (r7 != 0) goto L_0x073b
            int r7 = (r37 > r10 ? 1 : (r37 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x0722
            long r37 = r27 + r37
            r23 = r3
            r7 = r4
            r40 = r37
            goto L_0x0740
        L_0x0722:
            if (r1 == 0) goto L_0x0737
            r23 = r3
            r7 = r4
            long r3 = r1.zze     // Catch:{ zzakp -> 0x0733 }
            int r13 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r13 == 0) goto L_0x0730
            r40 = r3
            goto L_0x0740
        L_0x0730:
            r40 = r10
            goto L_0x0740
        L_0x0733:
            r0 = move-exception
            r1 = r0
            goto L_0x0693
        L_0x0737:
            r23 = r3
            r7 = r4
            goto L_0x0730
        L_0x073b:
            r23 = r3
            r7 = r4
            r40 = r24
        L_0x0740:
            java.lang.String r37 = r14.getName()     // Catch:{ zzakp -> 0x0765 }
            r38 = r27
            r46 = r1
            com.google.android.gms.internal.ads.zzalq r1 = com.google.android.gms.internal.ads.zzalq.zzb(r37, r38, r40, r42, r43, r44, r45, r46)     // Catch:{ zzakp -> 0x0765 }
            r3 = r26
            r3.push(r1)     // Catch:{ zzakp -> 0x0757 }
            if (r9 == 0) goto L_0x075a
            r9.zzf(r1)     // Catch:{ zzakp -> 0x0757 }
            goto L_0x075a
        L_0x0757:
            r0 = move-exception
        L_0x0758:
            r1 = r0
            goto L_0x076c
        L_0x075a:
            r25 = r5
            r24 = r7
            r5 = r33
            r1 = 1
            r2 = -1
            r4 = 5
            goto L_0x07ec
        L_0x0765:
            r0 = move-exception
        L_0x0766:
            r3 = r26
            goto L_0x0758
        L_0x0769:
            r0 = move-exception
            r7 = r4
            goto L_0x0766
        L_0x076c:
            java.lang.String r4 = "Suppressing parser error"
            com.google.android.gms.internal.ads.zzea.zzg(r2, r4, r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r25 = r5
            r24 = r7
            r5 = r33
            r1 = 1
            r2 = -1
            r4 = 5
            r22 = 1
            goto L_0x07ec
        L_0x077e:
            r33 = r4
            r48 = r6
            r34 = r7
            r32 = r8
            r35 = r11
            r36 = r12
            r9 = r28
            r4 = 5
            r6 = r2
            r8 = r3
            r12 = r5
            r3 = r26
            r2 = 4
            if (r10 != r2) goto L_0x07a6
            r9.getClass()
            java.lang.String r1 = r14.getText()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalq r1 = com.google.android.gms.internal.ads.zzalq.zzc(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r9.zzf(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x07a3:
            r5 = r33
            goto L_0x07cb
        L_0x07a6:
            r2 = 3
            if (r10 != r2) goto L_0x07a3
            java.lang.String r2 = r14.getName()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            boolean r1 = r2.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            if (r1 == 0) goto L_0x07c6
            com.google.android.gms.internal.ads.zzalx r1 = new com.google.android.gms.internal.ads.zzalx     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            java.lang.Object r2 = r3.peek()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            com.google.android.gms.internal.ads.zzalq r2 = (com.google.android.gms.internal.ads.zzalq) r2     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r2.getClass()
            r5 = r33
            r1.<init>(r2, r15, r6, r5)     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r21 = r1
            goto L_0x07c8
        L_0x07c6:
            r5 = r33
        L_0x07c8:
            r3.pop()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
        L_0x07cb:
            r1 = 1
        L_0x07cc:
            r2 = -1
            goto L_0x07ec
        L_0x07ce:
            r48 = r6
            r34 = r7
            r32 = r8
            r35 = r11
            r36 = r12
            r6 = r2
            r8 = r3
            r12 = r5
            r3 = r1
            r5 = r4
            r1 = 2
            r4 = 5
            if (r10 != r1) goto L_0x07e5
            r1 = 1
            int r22 = r22 + 1
            goto L_0x07cc
        L_0x07e5:
            r1 = 1
            r2 = 3
            if (r10 != r2) goto L_0x07cc
            r2 = -1
            int r22 = r22 + -1
        L_0x07ec:
            r14.next()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            int r10 = r14.getEventType()     // Catch:{ XmlPullParserException -> 0x00a7, IOException -> 0x00a3 }
            r13 = r49
            r9 = r1
            r1 = r3
            r4 = r5
            r2 = r6
            r3 = r8
            r5 = r12
            r8 = r32
            r7 = r34
            r11 = r35
            r12 = r36
            r6 = r48
            goto L_0x006f
        L_0x0807:
            r21.getClass()
            return r21
        L_0x080b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unexpected error when reading input."
            r2.<init>(r3, r1)
            throw r2
        L_0x0813:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unable to decode source"
            r2.<init>(r3, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzb(byte[], int, int):com.google.android.gms.internal.ads.zzako");
    }
}
