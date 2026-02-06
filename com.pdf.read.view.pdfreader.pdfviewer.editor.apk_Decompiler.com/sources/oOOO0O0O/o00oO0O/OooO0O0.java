package oOOO0O0O.o00OO0O;

import android.util.Pair;
import androidx.media3.container.Mp4TimestampData;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class OooO0O0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = "OpusHead".getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v4, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v7, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.o00OO0O.cWbN6pumKk, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v0, types: [java.lang.Cloneable, oOOO0O0O.o00OO0O.OooOOo0[]] */
    /* JADX WARNING: Code restructure failed: missing block: B:605:0x0c6d, code lost:
        if (r2 != 3) goto L_0x0c78;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:480:0x09b7  */
    /* JADX WARNING: Removed duplicated region for block: B:482:0x09d0  */
    /* JADX WARNING: Removed duplicated region for block: B:547:0x0ae7  */
    /* JADX WARNING: Removed duplicated region for block: B:548:0x0ae9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00OO0O.cWbN6pumKk BsUTWEAMAI(oOOO0O0O.o00O00O.C1913OooOOOo r49, int r50, int r51, java.lang.String r52, androidx.media3.common.DrmInitData r53, boolean r54) {
        /*
            r0 = r49
            r1 = r50
            r2 = r52
            r3 = r53
            r4 = 12
            r0.OooOooO(r4)
            int r5 = r49.OooO0OO()
            oOOO0O0O.o00OO0O.cWbN6pumKk r6 = new oOOO0O0O.o00OO0O.cWbN6pumKk
            r6.<init>()
            oOOO0O0O.o00OO0O.OooOOo0[] r7 = new oOOO0O0O.o00OO0O.C2252OooOOo0[r5]
            r6.eyd3OXAZgV = r7
            r7 = 0
            r6.Wja3o2vx62 = r7
            r8 = 0
        L_0x001e:
            if (r8 >= r5) goto L_0x0dbb
            int r9 = r49.BsUTWEAMAI()
            int r10 = r49.OooO0OO()
            if (r10 <= 0) goto L_0x002c
            r12 = 1
            goto L_0x002d
        L_0x002c:
            r12 = 0
        L_0x002d:
            java.lang.String r13 = "childAtomSize must be positive"
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r13, r12)
            int r12 = r49.OooO0OO()
            r4 = 1635148593(0x61766331, float:2.840654E20)
            r14 = 1211250227(0x48323633, float:182488.8)
            r11 = 1831958048(0x6d317620, float:3.4326032E27)
            r7 = 1701733238(0x656e6376, float:7.035987E22)
            if (r12 == r4) goto L_0x0086
            r4 = 1635148595(0x61766333, float:2.8406544E20)
            if (r12 == r4) goto L_0x0086
            if (r12 == r7) goto L_0x0086
            if (r12 == r11) goto L_0x0086
            r4 = 1836070006(0x6d703476, float:4.646239E27)
            if (r12 == r4) goto L_0x0086
            r4 = 1752589105(0x68766331, float:4.6541277E24)
            if (r12 == r4) goto L_0x0086
            r4 = 1751479857(0x68657631, float:4.3344087E24)
            if (r12 == r4) goto L_0x0086
            r4 = 1932670515(0x73323633, float:1.4119387E31)
            if (r12 == r4) goto L_0x0086
            if (r12 == r14) goto L_0x0086
            r4 = 1987063864(0x76703038, float:1.21789965E33)
            if (r12 == r4) goto L_0x0086
            r4 = 1987063865(0x76703039, float:1.2178997E33)
            if (r12 == r4) goto L_0x0086
            r4 = 1635135537(0x61763031, float:2.8383572E20)
            if (r12 == r4) goto L_0x0086
            r4 = 1685479798(0x64766176, float:1.8179687E22)
            if (r12 == r4) goto L_0x0086
            r4 = 1685479729(0x64766131, float:1.817961E22)
            if (r12 == r4) goto L_0x0086
            r4 = 1685481573(0x64766865, float:1.8181686E22)
            if (r12 == r4) goto L_0x0086
            r4 = 1685481521(0x64766831, float:1.8181627E22)
            if (r12 != r4) goto L_0x0092
        L_0x0086:
            r44 = r5
            r22 = r8
            r26 = r9
            r25 = r10
            r24 = r13
            goto L_0x0750
        L_0x0092:
            r15 = 1836069985(0x6d703461, float:4.6462328E27)
            r7 = 1633889588(0x61632d34, float:2.6191676E20)
            r11 = 1700998451(0x65632d33, float:6.7050686E22)
            r14 = 1633889587(0x61632d33, float:2.6191674E20)
            r4 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r12 == r15) goto L_0x01e2
            if (r12 == r4) goto L_0x01e2
            if (r12 == r14) goto L_0x01e2
            if (r12 == r11) goto L_0x01e2
            if (r12 == r7) goto L_0x01e2
            r15 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r12 == r15) goto L_0x01e2
            r15 = 1685353315(0x64747363, float:1.803728E22)
            if (r12 == r15) goto L_0x01e2
            r15 = 1685353317(0x64747365, float:1.8037282E22)
            if (r12 == r15) goto L_0x01e2
            r15 = 1685353320(0x64747368, float:1.8037286E22)
            if (r12 == r15) goto L_0x01e2
            r15 = 1685353324(0x6474736c, float:1.803729E22)
            if (r12 == r15) goto L_0x01e2
            r15 = 1685353336(0x64747378, float:1.8037304E22)
            if (r12 == r15) goto L_0x01e2
            r15 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r12 == r15) goto L_0x01e2
            r15 = 1935767394(0x73617762, float:1.7863284E31)
            if (r12 == r15) goto L_0x01e2
            r15 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r12 == r15) goto L_0x01e2
            r15 = 1936684916(0x736f7774, float:1.89725E31)
            if (r12 == r15) goto L_0x01e2
            r15 = 1953984371(0x74776f73, float:7.841539E31)
            if (r12 == r15) goto L_0x01e2
            r15 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r12 == r15) goto L_0x01e2
            r15 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r12 == r15) goto L_0x01e2
            r15 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r12 == r15) goto L_0x01e2
            r15 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r12 == r15) goto L_0x01e2
            r15 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r12 == r15) goto L_0x01e2
            r15 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r12 == r15) goto L_0x01e2
            r15 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r12 == r15) goto L_0x01e2
            r15 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r12 == r15) goto L_0x01e2
            r15 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r12 != r15) goto L_0x0111
            goto L_0x01e2
        L_0x0111:
            r4 = 1414810956(0x54544d4c, float:3.64731957E12)
            if (r12 == r4) goto L_0x017d
            r4 = 1954034535(0x74783367, float:7.865797E31)
            if (r12 == r4) goto L_0x017d
            r4 = 2004251764(0x77767474, float:4.998699E33)
            if (r12 == r4) goto L_0x017d
            r4 = 1937010800(0x73747070, float:1.9366469E31)
            if (r12 == r4) goto L_0x017d
            r4 = 1664495672(0x63363038, float:3.360782E21)
            if (r12 != r4) goto L_0x012b
            goto L_0x017d
        L_0x012b:
            r4 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r12 != r4) goto L_0x0163
            int r4 = r9 + 16
            r0.OooOooO(r4)
            r4 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r12 != r4) goto L_0x0155
            r49.OooOOO0()
            java.lang.String r4 = r49.OooOOO0()
            if (r4 == 0) goto L_0x0155
            oOOO0O0O.o00O000.OooOO0O r7 = new oOOO0O0O.o00O000.OooOO0O
            r7.<init>()
            r7.OoooO00(r1)
            r7.OooooOo(r4)
            androidx.media3.common.Wja3o2vx62 r4 = new androidx.media3.common.Wja3o2vx62
            r4.<init>(r7)
            r6.DxDJysLV5r = r4
        L_0x0155:
            r4 = r51
            r3 = r1
            r44 = r5
            r2 = r6
            r22 = r8
            r24 = r9
            r37 = r10
            goto L_0x0da8
        L_0x0163:
            r4 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r12 != r4) goto L_0x0155
            oOOO0O0O.o00O000.OooOO0O r4 = new oOOO0O0O.o00O000.OooOO0O
            r4.<init>()
            r4.OoooO00(r1)
            java.lang.String r7 = "application/x-camera-motion"
            r4.OooooOo(r7)
            androidx.media3.common.Wja3o2vx62 r7 = new androidx.media3.common.Wja3o2vx62
            r7.<init>(r4)
            r6.DxDJysLV5r = r7
            goto L_0x0155
        L_0x017d:
            int r4 = r9 + 16
            r0.OooOooO(r4)
            r4 = 1414810956(0x54544d4c, float:3.64731957E12)
            java.lang.String r7 = "application/ttml+xml"
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r12 != r4) goto L_0x0190
        L_0x018e:
            r15 = 0
            goto L_0x01bf
        L_0x0190:
            r4 = 1954034535(0x74783367, float:7.865797E31)
            if (r12 != r4) goto L_0x01a4
            int r4 = r10 + -16
            byte[] r7 = new byte[r4]
            r11 = 0
            r0.OooO00o(r7, r11, r4)
            com.google.common.collect.ImmutableList r15 = com.google.common.collect.ImmutableList.of(r7)
            java.lang.String r7 = "application/x-quicktime-tx3g"
            goto L_0x01bf
        L_0x01a4:
            r4 = 2004251764(0x77767474, float:4.998699E33)
            if (r12 != r4) goto L_0x01ac
            java.lang.String r7 = "application/x-mp4-vtt"
            goto L_0x018e
        L_0x01ac:
            r4 = 1937010800(0x73747070, float:1.9366469E31)
            if (r12 != r4) goto L_0x01b4
            r13 = 0
            goto L_0x018e
        L_0x01b4:
            r4 = 1664495672(0x63363038, float:3.360782E21)
            if (r12 != r4) goto L_0x01dc
            r4 = 1
            r6.Wja3o2vx62 = r4
            java.lang.String r7 = "application/x-mp4-cea-608"
            goto L_0x018e
        L_0x01bf:
            oOOO0O0O.o00O000.OooOO0O r4 = new oOOO0O0O.o00O000.OooOO0O
            r4.<init>()
            r4.OoooO00(r1)
            r4.OooooOo(r7)
            r4.o000oOoO(r2)
            r4.Ooooooo(r13)
            r4.OoooO0O(r15)
            androidx.media3.common.Wja3o2vx62 r7 = new androidx.media3.common.Wja3o2vx62
            r7.<init>(r4)
            r6.DxDJysLV5r = r7
            goto L_0x0155
        L_0x01dc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x01e2:
            int r15 = r9 + 16
            r0.OooOooO(r15)
            r15 = 6
            if (r54 == 0) goto L_0x01f4
            int r38 = r49.OooOo()
            r0.OooOooo(r15)
            r7 = r38
            goto L_0x01fa
        L_0x01f4:
            r7 = 8
            r0.OooOooo(r7)
            r7 = 0
        L_0x01fa:
            r38 = 268435456(0x10000000, float:2.5243549E-29)
            r40 = 3
            r11 = 32
            if (r7 == 0) goto L_0x0280
            r14 = 1
            if (r7 != r14) goto L_0x0207
            goto L_0x0280
        L_0x0207:
            r14 = 2
            if (r7 != r14) goto L_0x0276
            r7 = 16
            r0.OooOooo(r7)
            long r14 = r49.OooOO0o()
            double r14 = java.lang.Double.longBitsToDouble(r14)
            long r14 = java.lang.Math.round(r14)
            int r7 = (int) r14
            int r14 = r49.OooOo0O()
            r15 = 4
            r0.OooOooo(r15)
            int r15 = r49.OooOo0O()
            int r44 = r49.OooOo0O()
            r45 = r44 & 1
            if (r45 == 0) goto L_0x0233
            r45 = 1
            goto L_0x0235
        L_0x0233:
            r45 = 0
        L_0x0235:
            r44 = r44 & 2
            if (r44 == 0) goto L_0x023c
            r44 = 1
            goto L_0x023e
        L_0x023c:
            r44 = 0
        L_0x023e:
            if (r45 != 0) goto L_0x026b
            r4 = 8
            if (r15 != r4) goto L_0x0248
            r15 = r4
            r4 = r40
            goto L_0x0271
        L_0x0248:
            r4 = 16
            if (r15 != r4) goto L_0x0255
            if (r44 == 0) goto L_0x0251
            r4 = r38
            goto L_0x0252
        L_0x0251:
            r4 = 2
        L_0x0252:
            r15 = 8
            goto L_0x0271
        L_0x0255:
            r4 = 24
            if (r15 != r4) goto L_0x0261
            if (r44 == 0) goto L_0x025e
            r4 = 1342177280(0x50000000, float:8.5899346E9)
            goto L_0x0252
        L_0x025e:
            r4 = 21
            goto L_0x0252
        L_0x0261:
            if (r15 != r11) goto L_0x026f
            if (r44 == 0) goto L_0x0268
            r4 = 1610612736(0x60000000, float:3.6893488E19)
            goto L_0x0252
        L_0x0268:
            r4 = 22
            goto L_0x0252
        L_0x026b:
            if (r15 != r11) goto L_0x026f
            r4 = 4
            goto L_0x0252
        L_0x026f:
            r4 = -1
            goto L_0x0252
        L_0x0271:
            r0.OooOooo(r15)
            r11 = 0
            goto L_0x02a5
        L_0x0276:
            r44 = r5
            r22 = r8
            r26 = r9
            r25 = r10
            goto L_0x0746
        L_0x0280:
            int r14 = r49.OooOo()
            r0.OooOooo(r15)
            int r4 = r49.OooOOoo()
            int r15 = r49.BsUTWEAMAI()
            r16 = 4
            int r15 = r15 + -4
            r0.OooOooO(r15)
            int r15 = r49.OooO0OO()
            r11 = 1
            if (r7 != r11) goto L_0x02a2
            r7 = 16
            r0.OooOooo(r7)
        L_0x02a2:
            r7 = r4
            r11 = r15
            r4 = -1
        L_0x02a5:
            int r15 = r49.BsUTWEAMAI()
            r44 = r5
            r5 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r12 != r5) goto L_0x02e6
            android.util.Pair r5 = DxDJysLV5r(r0, r9, r10)
            if (r5 == 0) goto L_0x02df
            java.lang.Object r12 = r5.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            if (r3 != 0) goto L_0x02c4
            r17 = r7
            r7 = 0
            goto L_0x02d0
        L_0x02c4:
            r17 = r7
            java.lang.Object r7 = r5.second
            oOOO0O0O.o00OO0O.OooOOo0 r7 = (oOOO0O0O.o00OO0O.C2252OooOOo0) r7
            java.lang.String r7 = r7.Wja3o2vx62
            androidx.media3.common.DrmInitData r7 = r3.HISPj7KHQ7(r7)
        L_0x02d0:
            java.lang.Object r5 = r5.second
            oOOO0O0O.o00OO0O.OooOOo0 r5 = (oOOO0O0O.o00OO0O.C2252OooOOo0) r5
            r45 = r7
            java.lang.Cloneable r7 = r6.eyd3OXAZgV
            oOOO0O0O.o00OO0O.OooOOo0[] r7 = (oOOO0O0O.o00OO0O.C2252OooOOo0[]) r7
            r7[r8] = r5
            r7 = r45
            goto L_0x02e2
        L_0x02df:
            r17 = r7
            r7 = r3
        L_0x02e2:
            r0.OooOooO(r15)
            goto L_0x02e9
        L_0x02e6:
            r17 = r7
            r7 = r3
        L_0x02e9:
            java.lang.String r5 = "audio/mhm1"
            r45 = r14
            java.lang.String r14 = "audio/ac4"
            r46 = r15
            r15 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r12 != r15) goto L_0x02fa
            java.lang.String r12 = "audio/ac3"
            goto L_0x03ba
        L_0x02fa:
            r15 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r12 != r15) goto L_0x0303
            java.lang.String r12 = "audio/eac3"
            goto L_0x03ba
        L_0x0303:
            r15 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r12 != r15) goto L_0x030b
            r12 = r14
            goto L_0x03ba
        L_0x030b:
            r15 = 1685353315(0x64747363, float:1.803728E22)
            if (r12 != r15) goto L_0x0314
            java.lang.String r12 = "audio/vnd.dts"
            goto L_0x03ba
        L_0x0314:
            r15 = 1685353320(0x64747368, float:1.8037286E22)
            if (r12 == r15) goto L_0x03b8
            r15 = 1685353324(0x6474736c, float:1.803729E22)
            if (r12 != r15) goto L_0x0320
            goto L_0x03b8
        L_0x0320:
            r15 = 1685353317(0x64747365, float:1.8037282E22)
            if (r12 != r15) goto L_0x0329
            java.lang.String r12 = "audio/vnd.dts.hd;profile=lbr"
            goto L_0x03ba
        L_0x0329:
            r15 = 1685353336(0x64747378, float:1.8037304E22)
            if (r12 != r15) goto L_0x0332
            java.lang.String r12 = "audio/vnd.dts.uhd;profile=p2"
            goto L_0x03ba
        L_0x0332:
            r15 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r12 != r15) goto L_0x033b
            java.lang.String r12 = "audio/3gpp"
            goto L_0x03ba
        L_0x033b:
            r15 = 1935767394(0x73617762, float:1.7863284E31)
            if (r12 != r15) goto L_0x0344
            java.lang.String r12 = "audio/amr-wb"
            goto L_0x03ba
        L_0x0344:
            java.lang.String r15 = "audio/raw"
            r31 = r15
            r15 = 1936684916(0x736f7774, float:1.89725E31)
            if (r12 != r15) goto L_0x0352
        L_0x034d:
            r12 = r31
            r4 = 2
            goto L_0x03ba
        L_0x0352:
            r15 = 1953984371(0x74776f73, float:7.841539E31)
            if (r12 != r15) goto L_0x035d
            r12 = r31
            r4 = r38
            goto L_0x03ba
        L_0x035d:
            r15 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r12 != r15) goto L_0x0369
            r15 = -1
            if (r4 != r15) goto L_0x0366
            goto L_0x034d
        L_0x0366:
            r12 = r31
            goto L_0x03ba
        L_0x0369:
            r15 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r12 == r15) goto L_0x03b5
            r15 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r12 != r15) goto L_0x0374
            goto L_0x03b5
        L_0x0374:
            r15 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r12 != r15) goto L_0x037c
            java.lang.String r12 = "audio/mha1"
            goto L_0x03ba
        L_0x037c:
            r15 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r12 != r15) goto L_0x0383
            r12 = r5
            goto L_0x03ba
        L_0x0383:
            r15 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r12 != r15) goto L_0x038b
            java.lang.String r12 = "audio/alac"
            goto L_0x03ba
        L_0x038b:
            r15 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r12 != r15) goto L_0x0393
            java.lang.String r12 = "audio/g711-alaw"
            goto L_0x03ba
        L_0x0393:
            r15 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r12 != r15) goto L_0x039b
            java.lang.String r12 = "audio/g711-mlaw"
            goto L_0x03ba
        L_0x039b:
            r15 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r12 != r15) goto L_0x03a3
            java.lang.String r12 = "audio/opus"
            goto L_0x03ba
        L_0x03a3:
            r15 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r12 != r15) goto L_0x03ab
            java.lang.String r12 = "audio/flac"
            goto L_0x03ba
        L_0x03ab:
            r15 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r12 != r15) goto L_0x03b3
            java.lang.String r12 = "audio/true-hd"
            goto L_0x03ba
        L_0x03b3:
            r12 = 0
            goto L_0x03ba
        L_0x03b5:
            java.lang.String r12 = "audio/mpeg"
            goto L_0x03ba
        L_0x03b8:
            java.lang.String r12 = "audio/vnd.dts.hd"
        L_0x03ba:
            r22 = r8
            r15 = r12
            r24 = r17
            r3 = r45
            r8 = r46
            r21 = 0
            r23 = 0
            r17 = r4
            r4 = 0
        L_0x03ca:
            int r12 = r8 - r9
            if (r12 >= r10) goto L_0x06f5
            r0.OooOooO(r8)
            int r12 = r49.OooO0OO()
            r25 = r10
            if (r12 <= 0) goto L_0x03db
            r10 = 1
            goto L_0x03dc
        L_0x03db:
            r10 = 0
        L_0x03dc:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r13, r10)
            int r10 = r49.OooO0OO()
            r26 = r9
            r9 = 1835557187(0x6d686143, float:4.4948815E27)
            if (r10 != r9) goto L_0x0448
            int r9 = r8 + 8
            r0.OooOooO(r9)
            r9 = 1
            r0.OooOooo(r9)
            int r10 = r49.OooOOo()
            r0.OooOooo(r9)
            boolean r9 = java.util.Objects.equals(r15, r5)
            if (r9 == 0) goto L_0x040f
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "mhm1.%02X"
            java.lang.String r9 = java.lang.String.format(r10, r9)
            goto L_0x041d
        L_0x040f:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "mha1.%02X"
            java.lang.String r9 = java.lang.String.format(r10, r9)
        L_0x041d:
            int r10 = r49.OooOo()
            r27 = r5
            byte[] r5 = new byte[r10]
            r21 = r9
            r9 = 0
            r0.OooO00o(r5, r9, r10)
            if (r4 != 0) goto L_0x0432
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r5)
            goto L_0x043c
        L_0x0432:
            java.lang.Object r4 = r4.get(r9)
            byte[] r4 = (byte[]) r4
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r5, r4)
        L_0x043c:
            r28 = r11
            r29 = r14
            r10 = r24
            r18 = 32
        L_0x0444:
            r24 = r13
            goto L_0x06e4
        L_0x0448:
            r27 = r5
            r5 = 1835557200(0x6d686150, float:4.4948854E27)
            if (r10 != r5) goto L_0x0472
            int r5 = r8 + 8
            r0.OooOooO(r5)
            int r5 = r49.OooOOo()
            if (r5 <= 0) goto L_0x043c
            byte[] r9 = new byte[r5]
            r10 = 0
            r0.OooO00o(r9, r10, r5)
            if (r4 != 0) goto L_0x0467
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r9)
            goto L_0x043c
        L_0x0467:
            java.lang.Object r4 = r4.get(r10)
            byte[] r4 = (byte[]) r4
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r4, r9)
            goto L_0x043c
        L_0x0472:
            r5 = 1702061171(0x65736473, float:7.183675E22)
            if (r10 == r5) goto L_0x047e
            if (r54 == 0) goto L_0x0484
            r9 = 2002876005(0x77617665, float:4.5729223E33)
            if (r10 != r9) goto L_0x0484
        L_0x047e:
            r9 = r24
            r18 = 32
            goto L_0x05f4
        L_0x0484:
            r5 = 1684103987(0x64616333, float:1.6630662E22)
            if (r10 != r5) goto L_0x049e
            int r5 = r8 + 8
            r0.OooOooO(r5)
            java.lang.String r5 = java.lang.Integer.toString(r50)
            androidx.media3.common.Wja3o2vx62 r5 = oOOO0O0O.o00O0OoO.C2168DxDJysLV5r.Wja3o2vx62(r0, r5, r2, r7)
            r6.DxDJysLV5r = r5
        L_0x0498:
            r10 = r24
            r18 = 32
            goto L_0x05cb
        L_0x049e:
            r5 = 1684366131(0x64656333, float:1.692581E22)
            if (r10 != r5) goto L_0x04b3
            int r5 = r8 + 8
            r0.OooOooO(r5)
            java.lang.String r5 = java.lang.Integer.toString(r50)
            androidx.media3.common.Wja3o2vx62 r5 = oOOO0O0O.o00O0OoO.C2168DxDJysLV5r.BsUTWEAMAI(r0, r5, r2, r7)
            r6.DxDJysLV5r = r5
            goto L_0x0498
        L_0x04b3:
            r5 = 1684103988(0x64616334, float:1.6630663E22)
            if (r10 != r5) goto L_0x04fb
            int r5 = r8 + 8
            r0.OooOooO(r5)
            java.lang.String r5 = java.lang.Integer.toString(r50)
            r9 = 1
            r0.OooOooo(r9)
            int r10 = r49.OooOOo()
            r18 = 32
            r10 = r10 & 32
            int r10 = r10 >> 5
            if (r10 != r9) goto L_0x04d5
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L_0x04d8
        L_0x04d5:
            r9 = 44100(0xac44, float:6.1797E-41)
        L_0x04d8:
            oOOO0O0O.o00O000.OooOO0O r10 = new oOOO0O0O.o00O000.OooOO0O
            r10.<init>()
            r10.OoooO0(r5)
            r10.OooooOo(r14)
            r5 = 2
            r10.OooOooo(r5)
            r10.Oooooo0(r9)
            r10.Oooo0o0(r7)
            r10.o000oOoO(r2)
            androidx.media3.common.Wja3o2vx62 r5 = new androidx.media3.common.Wja3o2vx62
            r5.<init>(r10)
            r6.DxDJysLV5r = r5
        L_0x04f7:
            r10 = r24
            goto L_0x05cb
        L_0x04fb:
            r18 = 32
            r5 = 1684892784(0x646d6c70, float:1.7518768E22)
            if (r10 != r5) goto L_0x0522
            if (r11 <= 0) goto L_0x050e
            r10 = r11
            r28 = r10
            r24 = r13
            r29 = r14
            r3 = 2
            goto L_0x06e4
        L_0x050e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid sample rate for Dolby TrueHD MLP stream: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r1 = 0
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x0522:
            r5 = 1684305011(0x64647473, float:1.6856995E22)
            if (r10 == r5) goto L_0x052c
            r5 = 1969517683(0x75647473, float:2.8960097E32)
            if (r10 != r5) goto L_0x0531
        L_0x052c:
            r9 = 1634492771(0x616c6163, float:2.7252807E20)
            goto L_0x05d3
        L_0x0531:
            r5 = 1682927731(0x644f7073, float:1.5306315E22)
            if (r10 != r5) goto L_0x0555
            int r4 = r12 + -8
            byte[] r5 = opusMagic
            int r9 = r5.length
            int r9 = r9 + r4
            byte[] r9 = java.util.Arrays.copyOf(r5, r9)
            int r10 = r8 + 8
            r0.OooOooO(r10)
            int r5 = r5.length
            r0.OooO00o(r9, r5, r4)
            java.util.ArrayList r4 = oOOO0O0O.o00O0OoO.C2200Oooo00O.HISPj7KHQ7(r9)
        L_0x054d:
            r28 = r11
            r29 = r14
            r10 = r24
            goto L_0x0444
        L_0x0555:
            r5 = 1684425825(0x64664c61, float:1.6993019E22)
            if (r10 != r5) goto L_0x0581
            int r4 = r12 + -12
            int r5 = r12 + -8
            byte[] r5 = new byte[r5]
            r9 = 102(0x66, float:1.43E-43)
            r10 = 0
            r5[r10] = r9
            r9 = 76
            r10 = 1
            r5[r10] = r9
            r9 = 97
            r10 = 2
            r5[r10] = r9
            r9 = 67
            r5[r40] = r9
            int r9 = r8 + 12
            r0.OooOooO(r9)
            r9 = 4
            r0.OooO00o(r5, r9, r4)
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r5)
            goto L_0x054d
        L_0x0581:
            r9 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r10 != r9) goto L_0x04f7
            int r3 = r12 + -12
            byte[] r4 = new byte[r3]
            int r5 = r8 + 12
            r0.OooOooO(r5)
            r5 = 0
            r0.OooO00o(r4, r5, r3)
            oOOO0O0O.o00O00O.OooOOOo r3 = new oOOO0O0O.o00O00O.OooOOOo
            r3.<init>((byte[]) r4)
            r5 = 9
            r3.OooOooO(r5)
            int r5 = r3.OooOOo()
            r10 = 20
            r3.OooOooO(r10)
            int r3 = r3.OooOo0O()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            android.util.Pair r3 = android.util.Pair.create(r3, r5)
            java.lang.Object r5 = r3.first
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.Object r3 = r3.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r4)
            r10 = r5
        L_0x05cb:
            r28 = r11
            r24 = r13
            r29 = r14
            goto L_0x06e4
        L_0x05d3:
            oOOO0O0O.o00O000.OooOO0O r5 = new oOOO0O0O.o00O000.OooOO0O
            r5.<init>()
            r5.OoooO00(r1)
            r5.OooooOo(r15)
            r5.OooOooo(r3)
            r10 = r24
            r5.Oooooo0(r10)
            r5.Oooo0o0(r7)
            r5.o000oOoO(r2)
            androidx.media3.common.Wja3o2vx62 r9 = new androidx.media3.common.Wja3o2vx62
            r9.<init>(r5)
            r6.DxDJysLV5r = r9
            goto L_0x05cb
        L_0x05f4:
            if (r10 != r5) goto L_0x05fd
            r5 = r8
            r28 = r11
            r29 = r14
        L_0x05fb:
            r10 = -1
            goto L_0x063c
        L_0x05fd:
            int r10 = r49.BsUTWEAMAI()
            r28 = r10
            if (r10 < r8) goto L_0x0608
            r5 = 1
        L_0x0606:
            r10 = 0
            goto L_0x060a
        L_0x0608:
            r5 = 0
            goto L_0x0606
        L_0x060a:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r10, r5)
            r5 = r28
        L_0x060f:
            int r10 = r5 - r8
            if (r10 >= r12) goto L_0x0636
            r0.OooOooO(r5)
            int r10 = r49.OooO0OO()
            r28 = r11
            if (r10 <= 0) goto L_0x0620
            r11 = 1
            goto L_0x0621
        L_0x0620:
            r11 = 0
        L_0x0621:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r13, r11)
            int r11 = r49.OooO0OO()
            r29 = r14
            r14 = 1702061171(0x65736473, float:7.183675E22)
            if (r11 != r14) goto L_0x0630
            goto L_0x05fb
        L_0x0630:
            int r5 = r5 + r10
            r11 = r28
            r14 = r29
            goto L_0x060f
        L_0x0636:
            r28 = r11
            r29 = r14
            r5 = -1
            goto L_0x05fb
        L_0x063c:
            if (r5 == r10) goto L_0x06dd
            oOOO0O0O.o00OO0O.BsUTWEAMAI r23 = HISPj7KHQ7(r5, r0)
            java.lang.String r15 = r23.mimeType
            byte[] r5 = r23.initializationData
            if (r5 == 0) goto L_0x06dd
            java.lang.String r4 = "audio/vorbis"
            boolean r4 = r4.equals(r15)
            if (r4 == 0) goto L_0x06b4
            oOOO0O0O.o00O00O.OooOOOo r4 = new oOOO0O0O.o00O00O.OooOOOo
            r4.<init>((byte[]) r5)
            r11 = 1
            r4.OooOooo(r11)
            r14 = 0
        L_0x065e:
            int r19 = r4.HISPj7KHQ7()
            r10 = 255(0xff, float:3.57E-43)
            if (r19 <= 0) goto L_0x0675
            int r11 = r4.OyIbF7L6XB()
            if (r11 != r10) goto L_0x0675
            int r14 = r14 + 255
            r10 = 1
            r4.OooOooo(r10)
            r11 = r10
            r10 = -1
            goto L_0x065e
        L_0x0675:
            int r11 = r4.OooOOo()
            int r11 = r11 + r14
            r14 = 0
        L_0x067b:
            int r24 = r4.HISPj7KHQ7()
            if (r24 <= 0) goto L_0x0692
            r24 = r13
            int r13 = r4.OyIbF7L6XB()
            if (r13 != r10) goto L_0x0694
            int r14 = r14 + 255
            r13 = 1
            r4.OooOooo(r13)
            r13 = r24
            goto L_0x067b
        L_0x0692:
            r24 = r13
        L_0x0694:
            int r10 = r4.OooOOo()
            int r10 = r10 + r14
            byte[] r13 = new byte[r11]
            int r4 = r4.BsUTWEAMAI()
            r14 = 0
            java.lang.System.arraycopy(r5, r4, r13, r14, r11)
            int r4 = r4 + r11
            int r4 = r4 + r10
            int r10 = r5.length
            int r10 = r10 - r4
            byte[] r11 = new byte[r10]
            java.lang.System.arraycopy(r5, r4, r11, r14, r10)
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r13, r11)
        L_0x06b0:
            r5 = r4
            r4 = r21
            goto L_0x06e0
        L_0x06b4:
            r24 = r13
            java.lang.String r4 = "audio/mp4a-latm"
            boolean r4 = r4.equals(r15)
            if (r4 == 0) goto L_0x06d6
            oOOO0O0O.o00O00O.OooOOOO r3 = new oOOO0O0O.o00O00O.OooOOOO
            int r4 = r5.length
            r3.<init>(r5, r4)
            r4 = 0
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r3 = oOOO0O0O.o00O0OoO.C2217Wja3o2vx62.Wja3o2vx62(r3, r4)
            int r4 = r3.HISPj7KHQ7
            int r9 = r3.Wja3o2vx62
            java.lang.String r3 = r3.eyd3OXAZgV
            r48 = r4
            r4 = r3
            r3 = r9
            r9 = r48
            goto L_0x06d8
        L_0x06d6:
            r4 = r21
        L_0x06d8:
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.of(r5)
            goto L_0x06e0
        L_0x06dd:
            r24 = r13
            goto L_0x06b0
        L_0x06e0:
            r21 = r4
            r4 = r5
            r10 = r9
        L_0x06e4:
            int r8 = r8 + r12
            r13 = r24
            r9 = r26
            r5 = r27
            r11 = r28
            r14 = r29
            r24 = r10
            r10 = r25
            goto L_0x03ca
        L_0x06f5:
            r26 = r9
            r25 = r10
            r9 = r24
            java.lang.Object r5 = r6.DxDJysLV5r
            androidx.media3.common.Wja3o2vx62 r5 = (androidx.media3.common.Wja3o2vx62) r5
            if (r5 != 0) goto L_0x0746
            if (r15 == 0) goto L_0x0746
            oOOO0O0O.o00O000.OooOO0O r5 = new oOOO0O0O.o00O000.OooOO0O
            r5.<init>()
            r5.OoooO00(r1)
            r5.OooooOo(r15)
            r8 = r21
            r5.Oooo000(r8)
            r5.OooOooo(r3)
            r5.Oooooo0(r9)
            r3 = r17
            r5.OoooOoO(r3)
            r5.OoooO0O(r4)
            r5.Oooo0o0(r7)
            r5.o000oOoO(r2)
            if (r23 == 0) goto L_0x073f
            long r3 = r23.bitrate
            int r3 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r3)
            r5.OooOooO(r3)
            long r3 = r23.peakBitrate
            int r3 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r3)
            r5.OoooOoo(r3)
        L_0x073f:
            androidx.media3.common.Wja3o2vx62 r3 = new androidx.media3.common.Wja3o2vx62
            r3.<init>(r5)
            r6.DxDJysLV5r = r3
        L_0x0746:
            r4 = r51
            r3 = r1
            r2 = r6
            r37 = r25
            r24 = r26
            goto L_0x0da8
        L_0x0750:
            int r9 = r26 + 16
            r0.OooOooO(r9)
            r3 = 16
            r0.OooOooo(r3)
            int r3 = r49.OooOo()
            int r4 = r49.OooOo()
            r5 = 50
            r0.OooOooo(r5)
            int r5 = r49.BsUTWEAMAI()
            if (r12 != r7) goto L_0x07a1
            r8 = r25
            r7 = r26
            android.util.Pair r9 = DxDJysLV5r(r0, r7, r8)
            if (r9 == 0) goto L_0x079a
            java.lang.Object r10 = r9.first
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r12 = r10.intValue()
            r10 = r53
            if (r10 != 0) goto L_0x0785
            r13 = 0
            goto L_0x078f
        L_0x0785:
            java.lang.Object r13 = r9.second
            oOOO0O0O.o00OO0O.OooOOo0 r13 = (oOOO0O0O.o00OO0O.C2252OooOOo0) r13
            java.lang.String r13 = r13.Wja3o2vx62
            androidx.media3.common.DrmInitData r13 = r10.HISPj7KHQ7(r13)
        L_0x078f:
            java.lang.Object r9 = r9.second
            oOOO0O0O.o00OO0O.OooOOo0 r9 = (oOOO0O0O.o00OO0O.C2252OooOOo0) r9
            java.lang.Cloneable r15 = r6.eyd3OXAZgV
            oOOO0O0O.o00OO0O.OooOOo0[] r15 = (oOOO0O0O.o00OO0O.C2252OooOOo0[]) r15
            r15[r22] = r9
            goto L_0x079d
        L_0x079a:
            r10 = r53
            r13 = r10
        L_0x079d:
            r0.OooOooO(r5)
            goto L_0x07a8
        L_0x07a1:
            r10 = r53
            r8 = r25
            r7 = r26
            r13 = r10
        L_0x07a8:
            java.lang.String r9 = "video/3gpp"
            if (r12 != r11) goto L_0x07af
            java.lang.String r11 = "video/mpeg"
            goto L_0x07b4
        L_0x07af:
            if (r12 != r14) goto L_0x07b3
            r11 = r9
            goto L_0x07b4
        L_0x07b3:
            r11 = 0
        L_0x07b4:
            r15 = 1065353216(0x3f800000, float:1.0)
            r14 = r5
            r25 = r9
            r10 = r11
            r29 = r13
            r2 = r15
            r5 = -1
            r11 = 0
            r13 = -1
            r15 = 0
            r17 = 0
            r23 = 0
            r26 = 8
            r27 = 0
            r28 = 8
            r30 = -1
            r31 = 0
            r32 = -1
            r47 = -1
        L_0x07d3:
            int r9 = r14 - r7
            if (r9 >= r8) goto L_0x0d00
            r0.OooOooO(r14)
            int r9 = r49.BsUTWEAMAI()
            r33 = r15
            int r15 = r49.OooO0OO()
            if (r15 != 0) goto L_0x07ff
            int r34 = r49.BsUTWEAMAI()
            r35 = r2
            int r2 = r34 - r7
            if (r2 != r8) goto L_0x0801
            r40 = r3
            r39 = r4
            r20 = r6
            r24 = r7
            r37 = r8
            r41 = r11
        L_0x07fc:
            r1 = 0
            goto L_0x0d12
        L_0x07ff:
            r35 = r2
        L_0x0801:
            if (r15 <= 0) goto L_0x080b
            r2 = 1
        L_0x0804:
            r48 = r24
            r24 = r7
            r7 = r48
            goto L_0x080d
        L_0x080b:
            r2 = 0
            goto L_0x0804
        L_0x080d:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r7, r2)
            int r2 = r49.OooO0OO()
            r34 = r7
            r7 = 1635148611(0x61766343, float:2.8406573E20)
            if (r2 != r7) goto L_0x0873
            if (r10 != 0) goto L_0x0820
            r2 = 1
        L_0x081e:
            r5 = 0
            goto L_0x0822
        L_0x0820:
            r2 = 0
            goto L_0x081e
        L_0x0822:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r5, r2)
            int r9 = r9 + 8
            r0.OooOooO(r9)
            oOOO0O0O.o00O0OoO.cWbN6pumKk r2 = oOOO0O0O.o00O0OoO.C2218cWbN6pumKk.HISPj7KHQ7(r49)
            int r5 = r2.Wja3o2vx62
            r6.HISPj7KHQ7 = r5
            if (r27 != 0) goto L_0x0837
            float r5 = r2.OooO0O0
            goto L_0x0839
        L_0x0837:
            r5 = r35
        L_0x0839:
            java.lang.String r7 = "video/avc"
            java.util.List r9 = r2.HISPj7KHQ7
            java.lang.String r10 = r2.OooO0OO
            int r13 = r2.OooO00o
            int r11 = r2.cWbN6pumKk
            r26 = r5
            int r5 = r2.SJowARcXwM
            r28 = r5
            int r5 = r2.OyIbF7L6XB
            r30 = r5
            int r5 = r2.BsUTWEAMAI
            int r2 = r2.R7N8DF4OVS
        L_0x0851:
            r40 = r3
            r39 = r4
            r20 = r6
            r37 = r8
            r31 = r9
            r41 = r10
            r36 = r12
            r35 = r26
            r47 = r28
            r1 = 0
            r6 = 2
            r26 = r2
            r28 = r5
            r10 = r7
            r5 = r30
            r2 = -1
            r30 = r13
            r13 = r11
        L_0x0870:
            r11 = 1
            goto L_0x0ce7
        L_0x0873:
            r7 = 1752589123(0x68766343, float:4.6541328E24)
            if (r2 != r7) goto L_0x08af
            if (r10 != 0) goto L_0x087d
            r2 = 1
        L_0x087b:
            r5 = 0
            goto L_0x087f
        L_0x087d:
            r2 = 0
            goto L_0x087b
        L_0x087f:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r5, r2)
            int r9 = r9 + 8
            r0.OooOooO(r9)
            oOOO0O0O.o00O0OoO.OooOoo0 r2 = oOOO0O0O.o00O0OoO.C2196OooOoo0.HISPj7KHQ7(r49)
            int r5 = r2.Wja3o2vx62
            r6.HISPj7KHQ7 = r5
            if (r27 != 0) goto L_0x0894
            float r5 = r2.SJowARcXwM
            goto L_0x0896
        L_0x0894:
            r5 = r35
        L_0x0896:
            java.lang.String r7 = "video/hevc"
            java.util.List r9 = r2.HISPj7KHQ7
            int r13 = r2.OyIbF7L6XB
            java.lang.String r10 = r2.OooO00o
            int r11 = r2.BsUTWEAMAI
            r26 = r5
            int r5 = r2.R7N8DF4OVS
            r28 = r5
            int r5 = r2.cWbN6pumKk
            r30 = r5
            int r5 = r2.eyd3OXAZgV
            int r2 = r2.DxDJysLV5r
            goto L_0x0851
        L_0x08af:
            r7 = 1685480259(0x64766343, float:1.8180206E22)
            if (r2 == r7) goto L_0x08b9
            r7 = 1685485123(0x64767643, float:1.8185683E22)
            if (r2 != r7) goto L_0x08cb
        L_0x08b9:
            r40 = r3
            r39 = r4
            r20 = r6
            r37 = r8
            r41 = r11
            r36 = r12
            r1 = 0
            r2 = -1
            r6 = 2
            r11 = 1
            goto L_0x0cdb
        L_0x08cb:
            r7 = 1987076931(0x76706343, float:1.21891066E33)
            if (r2 != r7) goto L_0x092a
            if (r10 != 0) goto L_0x08d5
            r2 = 1
        L_0x08d3:
            r5 = 0
            goto L_0x08d7
        L_0x08d5:
            r2 = 0
            goto L_0x08d3
        L_0x08d7:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r5, r2)
            r7 = 1987063864(0x76703038, float:1.21789965E33)
            if (r12 != r7) goto L_0x08e2
            java.lang.String r2 = "video/x-vnd.on2.vp8"
            goto L_0x08e4
        L_0x08e2:
            java.lang.String r2 = "video/x-vnd.on2.vp9"
        L_0x08e4:
            int r9 = r9 + 12
            r0.OooOooO(r9)
            r5 = 2
            r0.OooOooo(r5)
            int r5 = r49.OooOOo()
            int r9 = r5 >> 4
            r10 = 1
            r5 = r5 & r10
            if (r5 == 0) goto L_0x08f9
            r5 = 1
            goto L_0x08fa
        L_0x08f9:
            r5 = 0
        L_0x08fa:
            int r10 = r49.OooOOo()
            int r13 = r49.OooOOo()
            int r10 = oOOO0O0O.o00O000.OooO0OO.cWbN6pumKk(r10)
            if (r5 == 0) goto L_0x090a
            r5 = 1
            goto L_0x090b
        L_0x090a:
            r5 = 2
        L_0x090b:
            int r13 = oOOO0O0O.o00O000.OooO0OO.SJowARcXwM(r13)
            r40 = r3
            r39 = r4
            r47 = r5
            r20 = r6
            r37 = r8
            r26 = r9
            r28 = r26
            r41 = r11
            r36 = r12
            r5 = r13
            r1 = 0
            r6 = 2
            r11 = 1
            r13 = r10
            r10 = r2
            r2 = -1
            goto L_0x0ce7
        L_0x092a:
            r7 = 1635135811(0x61763143, float:2.8384055E20)
            r36 = r12
            java.lang.String r12 = "AtomParsers"
            r37 = r8
            r8 = 3
            if (r2 != r7) goto L_0x0b1d
            int r2 = r15 + -8
            byte[] r5 = new byte[r2]
            r7 = 0
            r0.OooO00o(r5, r7, r2)
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of(r5)
            int r9 = r9 + 8
            r0.OooOooO(r9)
            oOOO0O0O.o00O000.OooO0O0 r5 = new oOOO0O0O.o00O000.OooO0O0
            r5.<init>()
            oOOO0O0O.o00O00O.OooOOOO r9 = new oOOO0O0O.o00O00O.OooOOOO
            byte[] r10 = r49.DxDJysLV5r()
            int r13 = r10.length
            r9.<init>(r10, r13)
            int r10 = r49.BsUTWEAMAI()
            r13 = 8
            int r10 = r10 * r13
            r9.OooO0o0(r10)
            r10 = 1
            r9.OooO0oo(r10)
            int r10 = r9.SJowARcXwM(r8)
            r13 = 6
            r9.OooO0oO(r13)
            boolean r13 = r9.cWbN6pumKk()
            boolean r20 = r9.cWbN6pumKk()
            r26 = 10
            r7 = 2
            if (r10 != r7) goto L_0x0991
            if (r13 == 0) goto L_0x0990
            if (r20 == 0) goto L_0x0980
            r7 = 12
            goto L_0x0982
        L_0x0980:
            r7 = r26
        L_0x0982:
            r5.cWbN6pumKk(r7)
            if (r20 == 0) goto L_0x098a
            r7 = 12
            goto L_0x098c
        L_0x098a:
            r7 = r26
        L_0x098c:
            r5.Wja3o2vx62(r7)
            goto L_0x09a7
        L_0x0990:
            r7 = 2
        L_0x0991:
            if (r10 > r7) goto L_0x09a7
            if (r13 == 0) goto L_0x0998
            r7 = r26
            goto L_0x099a
        L_0x0998:
            r7 = 8
        L_0x099a:
            r5.cWbN6pumKk(r7)
            if (r13 == 0) goto L_0x09a2
            r7 = r26
            goto L_0x09a4
        L_0x09a2:
            r7 = 8
        L_0x09a4:
            r5.Wja3o2vx62(r7)
        L_0x09a7:
            r7 = 13
            r9.OooO0oO(r7)
            r9.OooO0o()
            r10 = 4
            int r13 = r9.SJowARcXwM(r10)
            r10 = 1
            if (r13 == r10) goto L_0x09d0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Unsupported obu_type: "
            r7.<init>(r8)
            r7.append(r13)
            java.lang.String r7 = r7.toString()
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
        L_0x09cc:
            r10 = 8
            goto L_0x0afb
        L_0x09d0:
            boolean r10 = r9.cWbN6pumKk()
            if (r10 == 0) goto L_0x09e0
            java.lang.String r7 = "Unsupported obu_extension_flag"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
            goto L_0x09cc
        L_0x09e0:
            boolean r10 = r9.cWbN6pumKk()
            r9.OooO0o()
            if (r10 == 0) goto L_0x09fd
            r10 = 8
            int r13 = r9.SJowARcXwM(r10)
            r10 = 127(0x7f, float:1.78E-43)
            if (r13 <= r10) goto L_0x09fd
            java.lang.String r7 = "Excessive obu_size"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
            goto L_0x09cc
        L_0x09fd:
            int r10 = r9.SJowARcXwM(r8)
            r9.OooO0o()
            boolean r13 = r9.cWbN6pumKk()
            if (r13 == 0) goto L_0x0a14
            java.lang.String r7 = "Unsupported reduced_still_picture_header"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
            goto L_0x09cc
        L_0x0a14:
            boolean r13 = r9.cWbN6pumKk()
            if (r13 == 0) goto L_0x0a24
            java.lang.String r7 = "Unsupported timing_info_present_flag"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
            goto L_0x09cc
        L_0x0a24:
            boolean r13 = r9.cWbN6pumKk()
            if (r13 == 0) goto L_0x0a34
            java.lang.String r7 = "Unsupported initial_display_delay_present_flag"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r12, r7)
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
            goto L_0x09cc
        L_0x0a34:
            r12 = 5
            int r13 = r9.SJowARcXwM(r12)
            r7 = 0
        L_0x0a3a:
            if (r7 > r13) goto L_0x0a4f
            r8 = 12
            r9.OooO0oO(r8)
            int r8 = r9.SJowARcXwM(r12)
            r12 = 7
            if (r8 <= r12) goto L_0x0a4b
            r9.OooO0o()
        L_0x0a4b:
            int r7 = r7 + 1
            r12 = 5
            goto L_0x0a3a
        L_0x0a4f:
            r7 = 4
            int r8 = r9.SJowARcXwM(r7)
            int r12 = r9.SJowARcXwM(r7)
            r13 = 1
            int r8 = r8 + r13
            r9.OooO0oO(r8)
            int r12 = r12 + r13
            r9.OooO0oO(r12)
            boolean r8 = r9.cWbN6pumKk()
            if (r8 == 0) goto L_0x0a6c
            r8 = 7
            r9.OooO0oO(r8)
            goto L_0x0a6d
        L_0x0a6c:
            r8 = 7
        L_0x0a6d:
            r9.OooO0oO(r8)
            boolean r8 = r9.cWbN6pumKk()
            if (r8 == 0) goto L_0x0a7a
            r12 = 2
            r9.OooO0oO(r12)
        L_0x0a7a:
            boolean r12 = r9.cWbN6pumKk()
            if (r12 == 0) goto L_0x0a83
            r12 = 1
            r13 = 2
            goto L_0x0a88
        L_0x0a83:
            r12 = 1
            int r13 = r9.SJowARcXwM(r12)
        L_0x0a88:
            if (r13 <= 0) goto L_0x0a93
            boolean r13 = r9.cWbN6pumKk()
            if (r13 != 0) goto L_0x0a93
            r9.OooO0oO(r12)
        L_0x0a93:
            if (r8 == 0) goto L_0x0a9a
            r8 = 3
            r9.OooO0oO(r8)
            goto L_0x0a9b
        L_0x0a9a:
            r8 = 3
        L_0x0a9b:
            r9.OooO0oO(r8)
            boolean r8 = r9.cWbN6pumKk()
            r12 = 2
            if (r10 != r12) goto L_0x0aaa
            if (r8 == 0) goto L_0x0aaa
            r9.OooO0o()
        L_0x0aaa:
            r8 = 1
            if (r10 == r8) goto L_0x0ab5
            boolean r8 = r9.cWbN6pumKk()
            if (r8 == 0) goto L_0x0ab5
            r8 = 1
            goto L_0x0ab6
        L_0x0ab5:
            r8 = 0
        L_0x0ab6:
            boolean r10 = r9.cWbN6pumKk()
            if (r10 == 0) goto L_0x0af5
            r10 = 8
            int r12 = r9.SJowARcXwM(r10)
            int r13 = r9.SJowARcXwM(r10)
            int r16 = r9.SJowARcXwM(r10)
            if (r8 != 0) goto L_0x0ad7
            r8 = 1
            if (r12 != r8) goto L_0x0ad8
            r7 = 13
            if (r13 != r7) goto L_0x0ad8
            if (r16 != 0) goto L_0x0ad8
            r7 = r8
            goto L_0x0ade
        L_0x0ad7:
            r8 = 1
        L_0x0ad8:
            int r19 = r9.SJowARcXwM(r8)
            r7 = r19
        L_0x0ade:
            int r9 = oOOO0O0O.o00O000.OooO0OO.cWbN6pumKk(r12)
            r5.DxDJysLV5r(r9)
            if (r7 != r8) goto L_0x0ae9
            r7 = 1
            goto L_0x0aea
        L_0x0ae9:
            r7 = 2
        L_0x0aea:
            r5.eyd3OXAZgV(r7)
            int r7 = oOOO0O0O.o00O000.OooO0OO.SJowARcXwM(r13)
            r5.BsUTWEAMAI(r7)
            goto L_0x0af7
        L_0x0af5:
            r10 = 8
        L_0x0af7:
            oOOO0O0O.o00O000.OooO0OO r5 = r5.HISPj7KHQ7()
        L_0x0afb:
            java.lang.String r7 = "video/av01"
            int r8 = r5.BsUTWEAMAI
            int r9 = r5.R7N8DF4OVS
            int r13 = r5.HISPj7KHQ7
            int r12 = r5.Wja3o2vx62
            int r5 = r5.eyd3OXAZgV
            r31 = r2
            r40 = r3
            r39 = r4
            r20 = r6
            r10 = r7
            r28 = r8
            r26 = r9
            r41 = r11
            r47 = r12
        L_0x0b18:
            r1 = 0
        L_0x0b19:
            r2 = -1
            r6 = 2
            goto L_0x0870
        L_0x0b1d:
            r7 = 8
            r8 = 1668050025(0x636c6c69, float:4.3612434E21)
            if (r2 != r8) goto L_0x0b52
            if (r17 != 0) goto L_0x0b32
            r2 = 25
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r17 = r2.order(r8)
        L_0x0b32:
            r2 = r17
            r8 = 21
            r2.position(r8)
            short r8 = r49.OooOOOO()
            r2.putShort(r8)
            short r8 = r49.OooOOOO()
            r2.putShort(r8)
            r17 = r2
            r40 = r3
            r39 = r4
            r20 = r6
            r41 = r11
            goto L_0x0b18
        L_0x0b52:
            r8 = 1835295606(0x6d646376, float:4.4176764E27)
            if (r2 != r8) goto L_0x0bc7
            if (r17 != 0) goto L_0x0b65
            r2 = 25
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r17 = r2.order(r8)
        L_0x0b65:
            r2 = r17
            short r8 = r49.OooOOOO()
            short r9 = r49.OooOOOO()
            short r12 = r49.OooOOOO()
            short r7 = r49.OooOOOO()
            r20 = r6
            short r6 = r49.OooOOOO()
            r39 = r4
            short r4 = r49.OooOOOO()
            r40 = r3
            short r3 = r49.OooOOOO()
            r41 = r11
            short r11 = r49.OooOOOO()
            long r42 = r49.OooOo00()
            long r45 = r49.OooOo00()
            r1 = 1
            r2.position(r1)
            r2.putShort(r6)
            r2.putShort(r4)
            r2.putShort(r8)
            r2.putShort(r9)
            r2.putShort(r12)
            r2.putShort(r7)
            r2.putShort(r3)
            r2.putShort(r11)
            r3 = 10000(0x2710, double:4.9407E-320)
            long r6 = r42 / r3
            int r1 = (int) r6
            short r1 = (short) r1
            r2.putShort(r1)
            long r3 = r45 / r3
            int r1 = (int) r3
            short r1 = (short) r1
            r2.putShort(r1)
            r17 = r2
            goto L_0x0b18
        L_0x0bc7:
            r40 = r3
            r39 = r4
            r20 = r6
            r41 = r11
            r1 = 1681012275(0x64323633, float:1.3149704E22)
            if (r2 != r1) goto L_0x0be1
            r1 = 0
            if (r10 != 0) goto L_0x0bd9
            r11 = 1
            goto L_0x0bda
        L_0x0bd9:
            r11 = 0
        L_0x0bda:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r1, r11)
            r10 = r25
            goto L_0x0b19
        L_0x0be1:
            r1 = 0
            r3 = 1702061171(0x65736473, float:7.183675E22)
            if (r2 != r3) goto L_0x0c08
            if (r10 != 0) goto L_0x0beb
            r11 = 1
            goto L_0x0bec
        L_0x0beb:
            r11 = 0
        L_0x0bec:
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0oO(r1, r11)
            oOOO0O0O.o00OO0O.BsUTWEAMAI r2 = HISPj7KHQ7(r9, r0)
            java.lang.String r3 = r2.mimeType
            byte[] r4 = r2.initializationData
            if (r4 == 0) goto L_0x0c03
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r4)
            r31 = r4
        L_0x0c03:
            r23 = r2
            r10 = r3
            goto L_0x0b19
        L_0x0c08:
            r3 = 1885434736(0x70617370, float:2.7909473E29)
            if (r2 != r3) goto L_0x0c26
            int r9 = r9 + 8
            r0.OooOooO(r9)
            int r2 = r49.OooOo0O()
            int r3 = r49.OooOo0O()
            float r2 = (float) r2
            float r3 = (float) r3
            float r2 = r2 / r3
            r35 = r2
            r2 = -1
            r6 = 2
            r11 = 1
            r27 = 1
            goto L_0x0ce7
        L_0x0c26:
            r3 = 1937126244(0x73763364, float:1.9506033E31)
            if (r2 != r3) goto L_0x0c52
            int r2 = r9 + 8
        L_0x0c2d:
            int r3 = r2 - r9
            if (r3 >= r15) goto L_0x0c4d
            r0.OooOooO(r2)
            int r3 = r49.OooO0OO()
            int r4 = r49.OooO0OO()
            r6 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r4 != r6) goto L_0x0c4b
            byte[] r4 = r49.DxDJysLV5r()
            int r3 = r3 + r2
            byte[] r2 = java.util.Arrays.copyOfRange(r4, r2, r3)
            goto L_0x0c4e
        L_0x0c4b:
            int r2 = r2 + r3
            goto L_0x0c2d
        L_0x0c4d:
            r2 = r1
        L_0x0c4e:
            r33 = r2
            goto L_0x0b19
        L_0x0c52:
            r3 = 1936995172(0x73743364, float:1.9347576E31)
            if (r2 != r3) goto L_0x0c80
            int r2 = r49.OooOOo()
            r3 = 3
            r0.OooOooo(r3)
            if (r2 != 0) goto L_0x0c77
            int r2 = r49.OooOOo()
            if (r2 == 0) goto L_0x0c74
            r11 = 1
            if (r2 == r11) goto L_0x0c72
            r4 = 2
            if (r2 == r4) goto L_0x0c70
            if (r2 == r3) goto L_0x0c7a
            goto L_0x0c78
        L_0x0c70:
            r3 = 2
            goto L_0x0c7a
        L_0x0c72:
            r3 = r11
            goto L_0x0c7a
        L_0x0c74:
            r11 = 1
            r3 = 0
            goto L_0x0c7a
        L_0x0c77:
            r11 = 1
        L_0x0c78:
            r3 = r32
        L_0x0c7a:
            r32 = r3
        L_0x0c7c:
            r2 = -1
        L_0x0c7d:
            r6 = 2
            goto L_0x0ce7
        L_0x0c80:
            r11 = 1
            r3 = 1668246642(0x636f6c72, float:4.4165861E21)
            if (r2 != r3) goto L_0x0c7c
            r2 = -1
            if (r13 != r2) goto L_0x0c7d
            if (r5 != r2) goto L_0x0c7d
            int r3 = r49.OooO0OO()
            r4 = 1852009592(0x6e636c78, float:1.7596057E28)
            if (r3 == r4) goto L_0x0cb0
            r4 = 1852009571(0x6e636c63, float:1.7596032E28)
            if (r3 != r4) goto L_0x0c9a
            goto L_0x0cb0
        L_0x0c9a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Unsupported color type: "
            r4.<init>(r6)
            java.lang.String r3 = oOOO0O0O.o00OO0O.eyd3OXAZgV.HISPj7KHQ7(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r12, r3)
            goto L_0x0c7d
        L_0x0cb0:
            int r3 = r49.OooOo()
            int r4 = r49.OooOo()
            r6 = 2
            r0.OooOooo(r6)
            r5 = 19
            if (r15 != r5) goto L_0x0cca
            int r5 = r49.OooOOo()
            r5 = r5 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x0cca
            r5 = r11
            goto L_0x0ccb
        L_0x0cca:
            r5 = 0
        L_0x0ccb:
            int r13 = oOOO0O0O.o00O000.OooO0OO.cWbN6pumKk(r3)
            if (r5 == 0) goto L_0x0cd3
            r3 = r11
            goto L_0x0cd4
        L_0x0cd3:
            r3 = r6
        L_0x0cd4:
            int r5 = oOOO0O0O.o00O000.OooO0OO.SJowARcXwM(r4)
            r47 = r3
            goto L_0x0ce7
        L_0x0cdb:
            oOOO0O0O.o00O0OoO.OooOOO0 r3 = oOOO0O0O.o00O0OoO.C2183OooOOO0.Wja3o2vx62(r49)
            if (r3 == 0) goto L_0x0ce7
            java.lang.String r3 = r3.o0000OO0
            java.lang.String r10 = "video/dolby-vision"
            r41 = r3
        L_0x0ce7:
            int r14 = r14 + r15
            r1 = r50
            r6 = r20
            r7 = r24
            r15 = r33
            r24 = r34
            r2 = r35
            r12 = r36
            r8 = r37
            r4 = r39
            r3 = r40
            r11 = r41
            goto L_0x07d3
        L_0x0d00:
            r35 = r2
            r40 = r3
            r39 = r4
            r20 = r6
            r24 = r7
            r37 = r8
            r41 = r11
            r33 = r15
            goto L_0x07fc
        L_0x0d12:
            if (r10 != 0) goto L_0x0d1c
            r3 = r50
            r4 = r51
            r2 = r20
            goto L_0x0da8
        L_0x0d1c:
            oOOO0O0O.o00O000.OooOO0O r2 = new oOOO0O0O.o00O000.OooOO0O
            r2.<init>()
            r3 = r50
            r2.OoooO00(r3)
            r2.OooooOo(r10)
            r4 = r41
            r2.Oooo000(r4)
            r4 = r40
            r2.o00O0O(r4)
            r4 = r39
            r2.Oooo(r4)
            r15 = r35
            r2.Ooooo00(r15)
            r4 = r51
            r2.OooooOO(r4)
            r6 = r33
            r2.Ooooo0o(r6)
            r14 = r32
            r2.OoooooO(r14)
            r6 = r31
            r2.OoooO0O(r6)
            r14 = r30
            r2.OoooOOo(r14)
            r10 = r29
            r2.Oooo0o0(r10)
            oOOO0O0O.o00O000.OooO0O0 r6 = new oOOO0O0O.o00O000.OooO0O0
            r6.<init>()
            r6.DxDJysLV5r(r13)
            r14 = r47
            r6.eyd3OXAZgV(r14)
            r6.BsUTWEAMAI(r5)
            if (r17 == 0) goto L_0x0d72
            byte[] r15 = r17.array()
            goto L_0x0d73
        L_0x0d72:
            r15 = r1
        L_0x0d73:
            r6.R7N8DF4OVS(r15)
            r1 = r28
            r6.cWbN6pumKk(r1)
            r1 = r26
            r6.Wja3o2vx62(r1)
            oOOO0O0O.o00O000.OooO0OO r1 = r6.HISPj7KHQ7()
            r2.Oooo00O(r1)
            if (r23 == 0) goto L_0x0d9f
            long r5 = r23.bitrate
            int r1 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r5)
            r2.OooOooO(r1)
            long r5 = r23.peakBitrate
            int r1 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r5)
            r2.OoooOoo(r1)
        L_0x0d9f:
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r2)
            r2 = r20
            r2.DxDJysLV5r = r1
        L_0x0da8:
            int r9 = r24 + r37
            r0.OooOooO(r9)
            int r8 = r22 + 1
            r6 = r2
            r1 = r3
            r5 = r44
            r4 = 12
            r2 = r52
            r3 = r53
            goto L_0x001e
        L_0x0dbb:
            r2 = r6
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.OooO0O0.BsUTWEAMAI(oOOO0O0O.o00O00O.OooOOOo, int, int, java.lang.String, androidx.media3.common.DrmInitData, boolean):oOOO0O0O.o00OO0O.cWbN6pumKk");
    }

    public static Pair DxDJysLV5r(C1913OooOOOo oooOOOo, int i, int i2) {
        Pair pair;
        Integer num;
        C2252OooOOo0 oooOOo0;
        int i3;
        int i4;
        byte[] bArr;
        C1913OooOOOo oooOOOo2 = oooOOOo;
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        while (BsUTWEAMAI - i < i2) {
            oooOOOo2.OooOooO(BsUTWEAMAI);
            int OooO0OO = oooOOOo.OooO0OO();
            boolean z = false;
            C8275HISPj7KHQ7.OooO0oO("childAtomSize must be positive", OooO0OO > 0);
            if (oooOOOo.OooO0OO() == 1936289382) {
                int i5 = BsUTWEAMAI + 8;
                int i6 = 0;
                int i7 = -1;
                String str = null;
                Integer num2 = null;
                while (i5 - BsUTWEAMAI < OooO0OO) {
                    oooOOOo2.OooOooO(i5);
                    int OooO0OO2 = oooOOOo.OooO0OO();
                    int OooO0OO3 = oooOOOo.OooO0OO();
                    if (OooO0OO3 == 1718775137) {
                        num2 = Integer.valueOf(oooOOOo.OooO0OO());
                    } else if (OooO0OO3 == 1935894637) {
                        oooOOOo2.OooOooo(4);
                        str = oooOOOo2.OooOOOo(4, C5391OyIbF7L6XB.eyd3OXAZgV);
                    } else if (OooO0OO3 == 1935894633) {
                        i7 = i5;
                        i6 = OooO0OO2;
                    }
                    i5 += OooO0OO2;
                }
                if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
                    C8275HISPj7KHQ7.OooO0oO("frma atom is mandatory", num2 != null);
                    C8275HISPj7KHQ7.OooO0oO("schi atom is mandatory", i7 != -1);
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = num2;
                            oooOOo0 = null;
                            break;
                        }
                        oooOOOo2.OooOooO(i8);
                        int OooO0OO4 = oooOOOo.OooO0OO();
                        if (oooOOOo.OooO0OO() == 1952804451) {
                            int eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(oooOOOo.OooO0OO());
                            oooOOOo2.OooOooo(1);
                            if (eyd3OXAZgV == 0) {
                                oooOOOo2.OooOooo(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int OooOOo = oooOOOo.OooOOo();
                                i4 = OooOOo & 15;
                                i3 = (OooOOo & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z2 = oooOOOo.OooOOo() == 1;
                            int OooOOo2 = oooOOOo.OooOOo();
                            byte[] bArr2 = new byte[16];
                            oooOOOo2.OooO00o(bArr2, 0, 16);
                            if (!z2 || OooOOo2 != 0) {
                                bArr = null;
                            } else {
                                int OooOOo3 = oooOOOo.OooOOo();
                                byte[] bArr3 = new byte[OooOOo3];
                                oooOOOo2.OooO00o(bArr3, 0, OooOOo3);
                                bArr = bArr3;
                            }
                            num = num2;
                            oooOOo0 = new C2252OooOOo0(z2, str, OooOOo2, bArr2, i3, i4, bArr);
                        } else {
                            Integer num3 = num2;
                            i8 += OooO0OO4;
                        }
                    }
                    if (oooOOo0 != null) {
                        z = true;
                    }
                    C8275HISPj7KHQ7.OooO0oO("tenc atom is mandatory", z);
                    int i9 = C1919OooOo0o.HISPj7KHQ7;
                    pair = Pair.create(num, oooOOo0);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            BsUTWEAMAI += OooO0OO;
        }
        return null;
    }

    public static BsUTWEAMAI HISPj7KHQ7(int i, C1913OooOOOo oooOOOo) {
        oooOOOo.OooOooO(i + 12);
        oooOOOo.OooOooo(1);
        Wja3o2vx62(oooOOOo);
        oooOOOo.OooOooo(2);
        int OooOOo = oooOOOo.OooOOo();
        if ((OooOOo & 128) != 0) {
            oooOOOo.OooOooo(2);
        }
        if ((OooOOo & 64) != 0) {
            oooOOOo.OooOooo(oooOOOo.OooOOo());
        }
        if ((OooOOo & 32) != 0) {
            oooOOOo.OooOooo(2);
        }
        oooOOOo.OooOooo(1);
        Wja3o2vx62(oooOOOo);
        String Wja3o2vx62 = C1886Oooo00O.Wja3o2vx62(oooOOOo.OooOOo());
        if (MimeTypes.AUDIO_MPEG.equals(Wja3o2vx62) || MimeTypes.AUDIO_DTS.equals(Wja3o2vx62) || MimeTypes.AUDIO_DTS_HD.equals(Wja3o2vx62)) {
            return new BsUTWEAMAI(Wja3o2vx62, (byte[]) null, -1, -1);
        }
        oooOOOo.OooOooo(4);
        long OooOo00 = oooOOOo.OooOo00();
        long OooOo002 = oooOOOo.OooOo00();
        oooOOOo.OooOooo(1);
        int Wja3o2vx622 = Wja3o2vx62(oooOOOo);
        byte[] bArr = new byte[Wja3o2vx622];
        oooOOOo.OooO00o(bArr, 0, Wja3o2vx622);
        return new BsUTWEAMAI(Wja3o2vx62, bArr, OooOo002 > 0 ? OooOo002 : -1, OooOo00 > 0 ? OooOo00 : -1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00db, code lost:
        r6 = -9223372036854775807L;
     */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0284  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0496  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x055f A[LOOP:10: B:221:0x055f->B:225:0x056a, LOOP_START, PHI: r16 
      PHI: (r16v13 int) = (r16v9 int), (r16v14 int) binds: [B:220:0x055d, B:225:0x056a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x05b9  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x05bc  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x05e6  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x05fe  */
    /* JADX WARNING: Removed duplicated region for block: B:362:0x08b2 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:370:0x054e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01dc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList R7N8DF4OVS(oOOO0O0O.o00OO0O.HISPj7KHQ7 r43, oOOO0O0O.o00O0OoO.C2194OooOoOO r44, long r45, androidx.media3.common.DrmInitData r47, boolean r48, boolean r49, oOOO0O0O.o0Ooo0oO.C5368OooO0o r50) {
        /*
            r0 = r43
            r1 = r44
            r3 = -1
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r7 = 0
        L_0x000b:
            java.util.ArrayList r8 = r0.BsUTWEAMAI
            int r9 = r8.size()
            if (r7 >= r9) goto L_0x08ba
            java.lang.Object r8 = r8.get(r7)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r8 = (oOOO0O0O.o00OO0O.HISPj7KHQ7) r8
            int r9 = r8.Wja3o2vx62
            r10 = 1953653099(0x7472616b, float:7.681346E31)
            if (r9 == r10) goto L_0x0026
            r0 = r5
            r33 = r7
        L_0x0023:
            r1 = 1
            goto L_0x08a0
        L_0x0026:
            r9 = 1836476516(0x6d766864, float:4.7662196E27)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r9 = r0.R7N8DF4OVS(r9)
            r9.getClass()
            r10 = 1835297121(0x6d646961, float:4.4181236E27)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r11 = r8.BsUTWEAMAI(r10)
            r11.getClass()
            r12 = 1751411826(0x68646c72, float:4.3148E24)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r12 = r11.R7N8DF4OVS(r12)
            r12.getClass()
            oOOO0O0O.o00O00O.OooOOOo r12 = r12.eyd3OXAZgV
            r13 = 16
            r12.OooOooO(r13)
            int r12 = r12.OooO0OO()
            r14 = 1936684398(0x736f756e, float:1.8971874E31)
            if (r12 != r14) goto L_0x0056
            r12 = 1
            goto L_0x007c
        L_0x0056:
            r14 = 1986618469(0x76696465, float:1.1834389E33)
            if (r12 != r14) goto L_0x005d
            r12 = 2
            goto L_0x007c
        L_0x005d:
            r14 = 1952807028(0x74657874, float:7.272211E31)
            if (r12 == r14) goto L_0x007b
            r14 = 1935832172(0x7362746c, float:1.7941596E31)
            if (r12 == r14) goto L_0x007b
            r14 = 1937072756(0x73756274, float:1.944137E31)
            if (r12 == r14) goto L_0x007b
            r14 = 1668047728(0x636c6370, float:4.3605968E21)
            if (r12 != r14) goto L_0x0072
            goto L_0x007b
        L_0x0072:
            r14 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r12 != r14) goto L_0x0079
            r12 = 5
            goto L_0x007c
        L_0x0079:
            r12 = r3
            goto L_0x007c
        L_0x007b:
            r12 = 3
        L_0x007c:
            java.lang.String r14 = ""
            r33 = r7
            r6 = 0
            r15 = 4
            if (r12 != r3) goto L_0x008a
            r2 = r50
            r0 = 0
            goto L_0x02b1
        L_0x008a:
            r2 = 1953196132(0x746b6864, float:7.46037E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = r8.R7N8DF4OVS(r2)
            r2.getClass()
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r10 = 8
            r2.OooOooO(r10)
            int r16 = r2.OooO0OO()
            int r16 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r16)
            if (r16 != 0) goto L_0x00a6
            goto L_0x00a7
        L_0x00a6:
            r10 = r13
        L_0x00a7:
            r2.OooOooo(r10)
            int r10 = r2.OooO0OO()
            r2.OooOooo(r15)
            int r18 = r2.BsUTWEAMAI()
            if (r16 != 0) goto L_0x00b8
            goto L_0x00ba
        L_0x00b8:
            r15 = 8
        L_0x00ba:
            r13 = 0
        L_0x00bb:
            r20 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r13 >= r15) goto L_0x00e5
            byte[] r22 = r2.DxDJysLV5r()
            int r23 = r18 + r13
            byte r4 = r22[r23]
            if (r4 == r3) goto L_0x00e2
            if (r16 != 0) goto L_0x00d3
            long r15 = r2.OooOo00()
            goto L_0x00d7
        L_0x00d3:
            long r15 = r2.OooOo0o()
        L_0x00d7:
            int r4 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x00e0
        L_0x00db:
            r6 = r20
        L_0x00dd:
            r4 = 16
            goto L_0x00e9
        L_0x00e0:
            r6 = r15
            goto L_0x00dd
        L_0x00e2:
            r4 = 1
            int r13 = r13 + r4
            goto L_0x00bb
        L_0x00e5:
            r2.OooOooo(r15)
            goto L_0x00db
        L_0x00e9:
            r2.OooOooo(r4)
            int r13 = r2.OooO0OO()
            int r15 = r2.OooO0OO()
            r4 = 4
            r2.OooOooo(r4)
            int r4 = r2.OooO0OO()
            int r2 = r2.OooO0OO()
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r13 != 0) goto L_0x010f
            if (r15 != r3) goto L_0x010f
            r3 = -65536(0xffffffffffff0000, float:NaN)
            if (r4 != r3) goto L_0x0111
            if (r2 != 0) goto L_0x0111
            r2 = 90
            goto L_0x012c
        L_0x010f:
            r3 = -65536(0xffffffffffff0000, float:NaN)
        L_0x0111:
            if (r13 != 0) goto L_0x0120
            if (r15 != r3) goto L_0x0120
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r4 != r3) goto L_0x011e
            if (r2 != 0) goto L_0x011e
            r2 = 270(0x10e, float:3.78E-43)
            goto L_0x012c
        L_0x011e:
            r3 = -65536(0xffffffffffff0000, float:NaN)
        L_0x0120:
            if (r13 != r3) goto L_0x012b
            if (r15 != 0) goto L_0x012b
            if (r4 != 0) goto L_0x012b
            if (r2 != r3) goto L_0x012b
            r2 = 180(0xb4, float:2.52E-43)
            goto L_0x012c
        L_0x012b:
            r2 = 0
        L_0x012c:
            oOOO0O0O.o00OO0O.OooO00o r3 = new oOOO0O0O.o00OO0O.OooO00o
            r3.<init>(r10, r6, r2)
            int r2 = (r45 > r20 ? 1 : (r45 == r20 ? 0 : -1))
            if (r2 != 0) goto L_0x013c
            long r6 = r3.duration
            r22 = r6
            goto L_0x013e
        L_0x013c:
            r22 = r45
        L_0x013e:
            oOOO0O0O.o00O00O.OooOOOo r2 = r9.eyd3OXAZgV
            androidx.media3.container.Mp4TimestampData r2 = eyd3OXAZgV(r2)
            int r4 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            long r6 = r2.o0000OOO
            if (r4 != 0) goto L_0x0150
            r23 = r20
        L_0x014c:
            r2 = 1835626086(0x6d696e66, float:4.515217E27)
            goto L_0x0160
        L_0x0150:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.math.RoundingMode r28 = java.math.RoundingMode.FLOOR
            r24 = 1000000(0xf4240, double:4.940656E-318)
            r26 = r6
            long r9 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r22, r24, r26, r28)
            r23 = r9
            goto L_0x014c
        L_0x0160:
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r4 = r11.BsUTWEAMAI(r2)
            r4.getClass()
            r2 = 1937007212(0x7374626c, float:1.9362132E31)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r4 = r4.BsUTWEAMAI(r2)
            r4.getClass()
            r2 = 1835296868(0x6d646864, float:4.418049E27)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r2 = r11.R7N8DF4OVS(r2)
            r2.getClass()
            oOOO0O0O.o00O00O.OooOOOo r2 = r2.eyd3OXAZgV
            r9 = 8
            r2.OooOooO(r9)
            int r9 = r2.OooO0OO()
            int r9 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r9)
            if (r9 != 0) goto L_0x018f
            r13 = 8
            goto L_0x0191
        L_0x018f:
            r13 = 16
        L_0x0191:
            r2.OooOooo(r13)
            long r10 = r2.OooOo00()
            if (r9 != 0) goto L_0x019c
            r9 = 4
            goto L_0x019e
        L_0x019c:
            r9 = 8
        L_0x019e:
            r2.OooOooo(r9)
            int r2 = r2.OooOo()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r14)
            int r13 = r2 >> 10
            r13 = r13 & 31
            int r13 = r13 + 96
            char r13 = (char) r13
            r9.append(r13)
            r13 = 5
            int r15 = r2 >> 5
            r15 = r15 & 31
            int r15 = r15 + 96
            char r15 = (char) r15
            r9.append(r15)
            r2 = r2 & 31
            int r2 = r2 + 96
            char r2 = (char) r2
            r9.append(r2)
            java.lang.String r2 = r9.toString()
            java.lang.Long r9 = java.lang.Long.valueOf(r10)
            android.util.Pair r2 = android.util.Pair.create(r9, r2)
            r9 = 1937011556(0x73747364, float:1.9367383E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = r4.R7N8DF4OVS(r9)
            if (r4 == 0) goto L_0x08b2
            int r26 = r3.id
            int r27 = r3.rotationDegrees
            java.lang.Object r9 = r2.second
            r28 = r9
            java.lang.String r28 = (java.lang.String) r28
            oOOO0O0O.o00O00O.OooOOOo r4 = r4.eyd3OXAZgV
            r25 = r4
            r29 = r47
            r30 = r49
            oOOO0O0O.o00OO0O.cWbN6pumKk r4 = BsUTWEAMAI(r25, r26, r27, r28, r29, r30)
            if (r48 != 0) goto L_0x0278
            r9 = 1701082227(0x65647473, float:6.742798E22)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r9 = r8.BsUTWEAMAI(r9)
            if (r9 == 0) goto L_0x0278
            r10 = 1701606260(0x656c7374, float:6.9788014E22)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r9 = r9.R7N8DF4OVS(r10)
            if (r9 != 0) goto L_0x020c
            r0 = 0
            goto L_0x0269
        L_0x020c:
            oOOO0O0O.o00O00O.OooOOOo r9 = r9.eyd3OXAZgV
            r10 = 8
            r9.OooOooO(r10)
            int r10 = r9.OooO0OO()
            int r10 = oOOO0O0O.o00OO0O.eyd3OXAZgV.eyd3OXAZgV(r10)
            int r11 = r9.OooOo0O()
            long[] r15 = new long[r11]
            long[] r13 = new long[r11]
            r0 = 0
        L_0x0224:
            if (r0 >= r11) goto L_0x0265
            r16 = r11
            r11 = 1
            if (r10 != r11) goto L_0x0230
            long r17 = r9.OooOo0o()
            goto L_0x0234
        L_0x0230:
            long r17 = r9.OooOo00()
        L_0x0234:
            r15[r0] = r17
            if (r10 != r11) goto L_0x0243
            long r17 = r9.OooOO0o()
            r41 = r17
            r17 = r10
            r10 = r41
            goto L_0x024a
        L_0x0243:
            int r11 = r9.OooO0OO()
            r17 = r10
            long r10 = (long) r11
        L_0x024a:
            r13[r0] = r10
            short r10 = r9.OooOOOO()
            r11 = 1
            if (r10 != r11) goto L_0x025d
            r10 = 2
            r9.OooOooo(r10)
            int r0 = r0 + r11
            r11 = r16
            r10 = r17
            goto L_0x0224
        L_0x025d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported media rate."
            r0.<init>(r1)
            throw r0
        L_0x0265:
            android.util.Pair r0 = android.util.Pair.create(r15, r13)
        L_0x0269:
            if (r0 == 0) goto L_0x0278
            java.lang.Object r9 = r0.first
            long[] r9 = (long[]) r9
            java.lang.Object r0 = r0.second
            long[] r0 = (long[]) r0
            r30 = r0
            r29 = r9
            goto L_0x027c
        L_0x0278:
            r29 = 0
            r30 = 0
        L_0x027c:
            java.lang.Object r0 = r4.DxDJysLV5r
            androidx.media3.common.Wja3o2vx62 r0 = (androidx.media3.common.Wja3o2vx62) r0
            if (r0 != 0) goto L_0x0284
            r0 = 0
            goto L_0x02af
        L_0x0284:
            oOOO0O0O.o00OO0O.OooOOOo r0 = new oOOO0O0O.o00OO0O.OooOOOo
            int r17 = r3.id
            java.lang.Object r2 = r2.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r19 = r2.longValue()
            java.lang.Object r2 = r4.DxDJysLV5r
            r25 = r2
            androidx.media3.common.Wja3o2vx62 r25 = (androidx.media3.common.Wja3o2vx62) r25
            int r2 = r4.Wja3o2vx62
            java.lang.Cloneable r3 = r4.eyd3OXAZgV
            r27 = r3
            oOOO0O0O.o00OO0O.OooOOo0[] r27 = (oOOO0O0O.o00OO0O.C2252OooOOo0[]) r27
            int r3 = r4.HISPj7KHQ7
            r16 = r0
            r18 = r12
            r21 = r6
            r26 = r2
            r28 = r3
            r16.<init>(r17, r18, r19, r21, r23, r25, r26, r27, r28, r29, r30)
        L_0x02af:
            r2 = r50
        L_0x02b1:
            java.lang.Object r0 = r2.apply(r0)
            oOOO0O0O.o00OO0O.OooOOOo r0 = (oOOO0O0O.o00OO0O.C2250OooOOOo) r0
            if (r0 != 0) goto L_0x02bc
            r0 = r5
            goto L_0x0023
        L_0x02bc:
            r3 = 1835297121(0x6d646961, float:4.4181236E27)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r3 = r8.BsUTWEAMAI(r3)
            r3.getClass()
            r4 = 1835626086(0x6d696e66, float:4.515217E27)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r3 = r3.BsUTWEAMAI(r4)
            r3.getClass()
            r4 = 1937007212(0x7374626c, float:1.9362132E31)
            oOOO0O0O.o00OO0O.HISPj7KHQ7 r3 = r3.BsUTWEAMAI(r4)
            r3.getClass()
            r4 = 1937011578(0x7374737a, float:1.936741E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = r3.R7N8DF4OVS(r4)
            androidx.media3.common.Wja3o2vx62 r6 = r0.R7N8DF4OVS
            if (r4 == 0) goto L_0x02eb
            oOOO0O0O.o00OO0O.SJowARcXwM r7 = new oOOO0O0O.o00OO0O.SJowARcXwM
            r7.<init>(r4, r6)
            goto L_0x02f9
        L_0x02eb:
            r4 = 1937013298(0x73747a32, float:1.9369489E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r4 = r3.R7N8DF4OVS(r4)
            if (r4 == 0) goto L_0x08aa
            oOOO0O0O.o00OO0O.OyIbF7L6XB r7 = new oOOO0O0O.o00OO0O.OyIbF7L6XB
            r7.<init>(r4)
        L_0x02f9:
            int r4 = r7.getSampleCount()
            if (r4 != 0) goto L_0x031f
            oOOO0O0O.o00OO0O.OooOOoo r3 = new oOOO0O0O.o00OO0O.OooOOoo
            r4 = 0
            long[] r6 = new long[r4]
            int[] r7 = new int[r4]
            long[] r8 = new long[r4]
            int[] r9 = new int[r4]
            r22 = 0
            r19 = 0
            r15 = r3
            r16 = r0
            r17 = r6
            r18 = r7
            r20 = r8
            r21 = r9
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r0 = r5
            goto L_0x089b
        L_0x031f:
            r8 = 1937007471(0x7374636f, float:1.9362445E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r8 = r3.R7N8DF4OVS(r8)
            if (r8 != 0) goto L_0x0334
            r8 = 1668232756(0x636f3634, float:4.4126776E21)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r8 = r3.R7N8DF4OVS(r8)
            r8.getClass()
            r9 = 1
            goto L_0x0335
        L_0x0334:
            r9 = 0
        L_0x0335:
            r10 = 1937011555(0x73747363, float:1.9367382E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r10 = r3.R7N8DF4OVS(r10)
            r10.getClass()
            r11 = 1937011827(0x73747473, float:1.9367711E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r11 = r3.R7N8DF4OVS(r11)
            r11.getClass()
            r12 = 1937011571(0x73747373, float:1.9367401E31)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r12 = r3.R7N8DF4OVS(r12)
            if (r12 == 0) goto L_0x0355
            oOOO0O0O.o00O00O.OooOOOo r12 = r12.eyd3OXAZgV
            goto L_0x0356
        L_0x0355:
            r12 = 0
        L_0x0356:
            r13 = 1668576371(0x63747473, float:4.5093966E21)
            oOOO0O0O.o00OO0O.Wja3o2vx62 r3 = r3.R7N8DF4OVS(r13)
            if (r3 == 0) goto L_0x0362
            oOOO0O0O.o00O00O.OooOOOo r3 = r3.eyd3OXAZgV
            goto L_0x0363
        L_0x0362:
            r3 = 0
        L_0x0363:
            oOOO0O0O.o00OO0O.DxDJysLV5r r13 = new oOOO0O0O.o00OO0O.DxDJysLV5r
            oOOO0O0O.o00O00O.OooOOOo r10 = r10.eyd3OXAZgV
            oOOO0O0O.o00O00O.OooOOOo r8 = r8.eyd3OXAZgV
            r13.<init>(r10, r8, r9)
            oOOO0O0O.o00O00O.OooOOOo r8 = r11.eyd3OXAZgV
            r9 = 12
            r8.OooOooO(r9)
            int r10 = r8.OooOo0O()
            r11 = 1
            int r10 = r10 - r11
            int r11 = r8.OooOo0O()
            int r15 = r8.OooOo0O()
            if (r3 == 0) goto L_0x038b
            r3.OooOooO(r9)
            int r16 = r3.OooOo0O()
            goto L_0x038d
        L_0x038b:
            r16 = 0
        L_0x038d:
            if (r12 == 0) goto L_0x03a5
            r12.OooOooO(r9)
            int r9 = r12.OooOo0O()
            if (r9 <= 0) goto L_0x03a1
            int r17 = r12.OooOo0O()
            r18 = 1
            int r17 = r17 + -1
            goto L_0x03a7
        L_0x03a1:
            r12 = 0
        L_0x03a2:
            r17 = -1
            goto L_0x03a7
        L_0x03a5:
            r9 = 0
            goto L_0x03a2
        L_0x03a7:
            int r2 = r7.HISPj7KHQ7()
            r18 = r11
            java.lang.String r11 = r6.OooO0o0
            r19 = r14
            r14 = -1
            if (r2 == r14) goto L_0x03cd
            java.lang.String r14 = "audio/raw"
            boolean r14 = r14.equals(r11)
            if (r14 != 0) goto L_0x03d1
            java.lang.String r14 = "audio/g711-mlaw"
            boolean r14 = r14.equals(r11)
            if (r14 != 0) goto L_0x03d1
            java.lang.String r14 = "audio/g711-alaw"
            boolean r11 = r14.equals(r11)
            if (r11 == 0) goto L_0x03cd
            goto L_0x03d1
        L_0x03cd:
            r24 = r5
            goto L_0x0470
        L_0x03d1:
            if (r10 != 0) goto L_0x03cd
            if (r16 != 0) goto L_0x03cd
            if (r9 != 0) goto L_0x03cd
            int r3 = r13.HISPj7KHQ7
            long[] r7 = new long[r3]
            int[] r8 = new int[r3]
        L_0x03dd:
            boolean r9 = r13.HISPj7KHQ7()
            if (r9 == 0) goto L_0x03ee
            int r9 = r13.Wja3o2vx62
            long r10 = r13.DxDJysLV5r
            r7[r9] = r10
            int r10 = r13.eyd3OXAZgV
            r8[r9] = r10
            goto L_0x03dd
        L_0x03ee:
            long r9 = (long) r15
            r11 = 8192(0x2000, float:1.14794E-41)
            int r11 = r11 / r2
            r12 = 0
            r13 = 0
        L_0x03f4:
            if (r12 >= r3) goto L_0x0400
            r14 = r8[r12]
            int r14 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r14, r11)
            int r13 = r13 + r14
            r14 = 1
            int r12 = r12 + r14
            goto L_0x03f4
        L_0x0400:
            long[] r12 = new long[r13]
            int[] r14 = new int[r13]
            long[] r15 = new long[r13]
            int[] r13 = new int[r13]
            r24 = r5
            r1 = 0
            r5 = 0
            r16 = 0
            r17 = 0
        L_0x0410:
            if (r5 >= r3) goto L_0x0465
            r18 = r8[r5]
            r19 = r7[r5]
            r41 = r17
            r17 = r3
            r3 = r16
            r16 = r41
            r42 = r18
            r18 = r7
            r7 = r42
        L_0x0424:
            if (r7 <= 0) goto L_0x0452
            int r21 = java.lang.Math.min(r11, r7)
            r12[r16] = r19
            r22 = r8
            int r8 = r2 * r21
            r14[r16] = r8
            int r3 = java.lang.Math.max(r3, r8)
            r23 = r2
            r8 = r3
            long r2 = (long) r1
            long r2 = r2 * r9
            r15[r16] = r2
            r2 = 1
            r13[r16] = r2
            r3 = r14[r16]
            long r2 = (long) r3
            long r19 = r19 + r2
            int r1 = r1 + r21
            int r7 = r7 - r21
            r2 = 1
            int r16 = r16 + 1
            r3 = r8
            r8 = r22
            r2 = r23
            goto L_0x0424
        L_0x0452:
            r23 = r2
            r22 = r8
            r2 = 1
            int r5 = r5 + r2
            r7 = r18
            r2 = r23
            r41 = r16
            r16 = r3
            r3 = r17
            r17 = r41
            goto L_0x0410
        L_0x0465:
            long r1 = (long) r1
            long r9 = r9 * r1
            r17 = r6
            r2 = r15
            r19 = r16
            r15 = r0
            r0 = r9
            goto L_0x05d1
        L_0x0470:
            long[] r1 = new long[r4]
            int[] r2 = new int[r4]
            long[] r5 = new long[r4]
            int[] r11 = new int[r4]
            r21 = r8
            r27 = r10
            r14 = r18
            r8 = 0
            r20 = 0
            r22 = 0
            r25 = 0
            r39 = 0
            r40 = 0
            r18 = r0
            r0 = 0
            r41 = r17
            r17 = r6
            r6 = r41
        L_0x0492:
            java.lang.String r10 = "AtomParsers"
            if (r0 >= r4) goto L_0x054e
            r28 = 1
        L_0x0498:
            if (r20 != 0) goto L_0x04b5
            boolean r28 = r13.HISPj7KHQ7()
            if (r28 == 0) goto L_0x04b5
            r29 = r14
            r30 = r15
            long r14 = r13.DxDJysLV5r
            r32 = r4
            int r4 = r13.eyd3OXAZgV
            r20 = r4
            r25 = r14
            r14 = r29
            r15 = r30
            r4 = r32
            goto L_0x0498
        L_0x04b5:
            r32 = r4
            r29 = r14
            r30 = r15
            if (r28 != 0) goto L_0x04d9
            java.lang.String r4 = "Unexpected end of chunk data"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r10, r4)
            long[] r1 = java.util.Arrays.copyOf(r1, r0)
            int[] r2 = java.util.Arrays.copyOf(r2, r0)
            long[] r5 = java.util.Arrays.copyOf(r5, r0)
            int[] r11 = java.util.Arrays.copyOf(r11, r0)
            r4 = r0
        L_0x04d3:
            r0 = r20
            r6 = r39
            goto L_0x055a
        L_0x04d9:
            if (r3 == 0) goto L_0x04ee
        L_0x04db:
            if (r40 != 0) goto L_0x04eb
            if (r16 <= 0) goto L_0x04eb
            int r40 = r3.OooOo0O()
            int r39 = r3.OooO0OO()
            r4 = -1
            int r16 = r16 + -1
            goto L_0x04db
        L_0x04eb:
            r4 = -1
            int r40 = r40 + -1
        L_0x04ee:
            r4 = r39
            r1[r0] = r25
            int r10 = r7.readNextSampleSize()
            r2[r0] = r10
            if (r10 <= r8) goto L_0x04fb
            r8 = r10
        L_0x04fb:
            long r14 = (long) r4
            long r14 = r22 + r14
            r5[r0] = r14
            if (r12 != 0) goto L_0x0504
            r10 = 1
            goto L_0x0505
        L_0x0504:
            r10 = 0
        L_0x0505:
            r11[r0] = r10
            if (r0 != r6) goto L_0x051e
            r10 = 1
            r11[r0] = r10
            r14 = -1
            int r9 = r9 + r14
            if (r9 <= 0) goto L_0x0518
            r12.getClass()
            int r6 = r12.OooOo0O()
            int r6 = r6 - r10
        L_0x0518:
            r10 = r4
            r28 = r5
            r15 = r30
            goto L_0x0520
        L_0x051e:
            r14 = -1
            goto L_0x0518
        L_0x0520:
            long r4 = (long) r15
            long r22 = r22 + r4
            int r4 = r29 + -1
            if (r4 != 0) goto L_0x0534
            if (r27 <= 0) goto L_0x0534
            int r4 = r21.OooOo0O()
            int r5 = r21.OooO0OO()
            int r27 = r27 + -1
            r15 = r5
        L_0x0534:
            r5 = r2[r0]
            r30 = r1
            r34 = r2
            long r1 = (long) r5
            long r25 = r25 + r1
            int r20 = r20 + -1
            r1 = 1
            int r0 = r0 + r1
            r14 = r4
            r39 = r10
            r5 = r28
            r1 = r30
            r4 = r32
            r2 = r34
            goto L_0x0492
        L_0x054e:
            r30 = r1
            r34 = r2
            r32 = r4
            r28 = r5
            r29 = r14
            goto L_0x04d3
        L_0x055a:
            long r6 = (long) r6
            long r6 = r22 + r6
            if (r3 == 0) goto L_0x0571
        L_0x055f:
            if (r16 <= 0) goto L_0x0571
            int r12 = r3.OooOo0O()
            if (r12 == 0) goto L_0x056a
            r3 = 0
            r12 = -1
            goto L_0x0573
        L_0x056a:
            r3.OooO0OO()
            r12 = -1
            int r16 = r16 + -1
            goto L_0x055f
        L_0x0571:
            r12 = -1
            r3 = 1
        L_0x0573:
            if (r9 != 0) goto L_0x0589
            if (r29 != 0) goto L_0x0589
            if (r0 != 0) goto L_0x0589
            if (r27 != 0) goto L_0x0589
            r13 = r40
            if (r13 != 0) goto L_0x058b
            if (r3 != 0) goto L_0x0582
            goto L_0x058b
        L_0x0582:
            r16 = r1
            r15 = r18
            r18 = r2
            goto L_0x05c8
        L_0x0589:
            r13 = r40
        L_0x058b:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Inconsistent stbl box for track "
            r14.<init>(r15)
            r15 = r18
            int r12 = r15.HISPj7KHQ7
            r16 = r1
            java.lang.String r1 = ": remainingSynchronizationSamples "
            r18 = r2
            java.lang.String r2 = ", remainingSamplesAtTimestampDelta "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r14, r12, r1, r9, r2)
            java.lang.String r1 = ", remainingSamplesInChunk "
            java.lang.String r2 = ", remainingTimestampDeltaChanges "
            r9 = r29
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r14, r9, r1, r0, r2)
            r0 = r27
            r14.append(r0)
            java.lang.String r0 = ", remainingSamplesAtTimestampOffset "
            r14.append(r0)
            r14.append(r13)
            if (r3 != 0) goto L_0x05bc
            java.lang.String r0 = ", ctts invalid"
            goto L_0x05be
        L_0x05bc:
            r0 = r19
        L_0x05be:
            r14.append(r0)
            java.lang.String r0 = r14.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r10, r0)
        L_0x05c8:
            r2 = r5
            r0 = r6
            r19 = r8
            r13 = r11
            r12 = r16
            r14 = r18
        L_0x05d1:
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.math.RoundingMode r3 = java.math.RoundingMode.FLOOR
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r15.eyd3OXAZgV
            r5 = r0
            r11 = r3
            long r22 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r5, r7, r9, r11)
            long r9 = r15.eyd3OXAZgV
            long[] r11 = r15.SJowARcXwM
            if (r11 != 0) goto L_0x05fe
            oOOO0O0O.o00O00O.C1919OooOo0o.OooOoOO(r2, r9)
            oOOO0O0O.o00OO0O.OooOOoo r3 = new oOOO0O0O.o00OO0O.OooOOoo
            r7 = r15
            r15 = r3
            r16 = r7
            r17 = r12
            r18 = r14
            r20 = r2
            r21 = r13
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
        L_0x05fa:
            r0 = r24
            goto L_0x089b
        L_0x05fe:
            r7 = r15
            int r5 = r11.length
            int r15 = r7.Wja3o2vx62
            long[] r8 = r7.OyIbF7L6XB
            r6 = 1
            if (r5 != r6) goto L_0x06cd
            if (r15 != r6) goto L_0x06cd
            int r5 = r2.length
            r6 = 2
            if (r5 < r6) goto L_0x06cd
            r8.getClass()
            r5 = 0
            r20 = r8[r5]
            r22 = r11[r5]
            long r5 = r7.eyd3OXAZgV
            r25 = r9
            long r9 = r7.DxDJysLV5r
            r27 = r5
            r5 = r22
            r16 = r4
            r4 = r7
            r18 = r8
            r7 = r27
            r23 = r13
            r22 = r14
            r13 = r25
            r25 = r15
            r15 = r11
            r11 = r3
            long r5 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r5, r7, r9, r11)
            long r5 = r20 + r5
            int r7 = r2.length
            r8 = 1
            int r7 = r7 - r8
            r8 = 0
            r9 = 4
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.SJowARcXwM(r9, r8, r7)
            int r11 = r2.length
            int r11 = r11 - r9
            int r7 = oOOO0O0O.o00O00O.C1919OooOo0o.SJowARcXwM(r11, r8, r7)
            r26 = r2[r8]
            int r8 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r8 > 0) goto L_0x065d
            r8 = r2[r10]
            int r8 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x065d
            r7 = r2[r7]
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x065d
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 > 0) goto L_0x065d
            r7 = 1
            goto L_0x065e
        L_0x065d:
            r7 = 0
        L_0x065e:
            if (r7 == 0) goto L_0x06c8
            long r28 = r0 - r5
            long r5 = r20 - r26
            r7 = r17
            int r11 = r7.OooOo00
            long r7 = (long) r11
            long r9 = r4.eyd3OXAZgV
            r20 = r0
            r0 = r11
            r11 = r3
            long r9 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r5, r7, r9, r11)
            long r7 = (long) r0
            long r0 = r4.eyd3OXAZgV
            r5 = r28
            r17 = r12
            r26 = r13
            r12 = r9
            r9 = r0
            r11 = r3
            long r0 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r5, r7, r9, r11)
            r5 = 0
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0691
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x068e
            goto L_0x0691
        L_0x068e:
            r12 = r44
            goto L_0x06df
        L_0x0691:
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 > 0) goto L_0x068e
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L_0x068e
            int r5 = (int) r12
            r12 = r44
            r12.HISPj7KHQ7 = r5
            int r0 = (int) r0
            r12.Wja3o2vx62 = r0
            r0 = r26
            oOOO0O0O.o00O00O.C1919OooOo0o.OooOoOO(r2, r0)
            r0 = 0
            r5 = r15[r0]
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r4.DxDJysLV5r
            r11 = r3
            long r0 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r5, r7, r9, r11)
            oOOO0O0O.o00OO0O.OooOOoo r3 = new oOOO0O0O.o00OO0O.OooOOoo
            r15 = r3
            r16 = r4
            r18 = r22
            r20 = r2
            r21 = r23
            r22 = r0
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            goto L_0x05fa
        L_0x06c8:
            r20 = r0
            r17 = r12
            goto L_0x068e
        L_0x06cd:
            r20 = r0
            r16 = r4
            r4 = r7
            r18 = r8
            r17 = r12
            r23 = r13
            r22 = r14
            r25 = r15
            r12 = r44
            r15 = r11
        L_0x06df:
            int r0 = r15.length
            r1 = 1
            if (r0 != r1) goto L_0x0730
            r0 = 0
            r5 = r15[r0]
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x072c
            r18.getClass()
            r5 = r18[r0]
            r1 = r0
        L_0x06f2:
            int r3 = r2.length
            if (r1 >= r3) goto L_0x070b
            r7 = r2[r1]
            long r25 = r7 - r5
            java.math.RoundingMode r31 = java.math.RoundingMode.FLOOR
            r27 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r4.eyd3OXAZgV
            r29 = r7
            long r7 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            r2[r1] = r7
            r3 = 1
            int r1 = r1 + r3
            goto L_0x06f2
        L_0x070b:
            long r25 = r20 - r5
            java.math.RoundingMode r31 = java.math.RoundingMode.FLOOR
            r27 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r4.eyd3OXAZgV
            r29 = r5
            long r5 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            oOOO0O0O.o00OO0O.OooOOoo r3 = new oOOO0O0O.o00OO0O.OooOOoo
            r15 = r3
            r16 = r4
            r18 = r22
            r20 = r2
            r21 = r23
            r22 = r5
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            goto L_0x05fa
        L_0x072c:
            r1 = r25
            r3 = 1
            goto L_0x0734
        L_0x0730:
            r0 = 0
            r3 = r1
            r1 = r25
        L_0x0734:
            if (r1 != r3) goto L_0x0738
            r3 = 1
            goto L_0x0739
        L_0x0738:
            r3 = r0
        L_0x0739:
            int r5 = r15.length
            int[] r5 = new int[r5]
            int r6 = r15.length
            int[] r6 = new int[r6]
            r18.getClass()
            r7 = r0
            r8 = r7
            r9 = r8
            r10 = r9
        L_0x0746:
            int r11 = r15.length
            if (r7 >= r11) goto L_0x0799
            r13 = r18[r7]
            r20 = -1
            int r11 = (r13 > r20 ? 1 : (r13 == r20 ? 0 : -1))
            if (r11 == 0) goto L_0x078f
            r25 = r15[r7]
            java.math.RoundingMode r31 = java.math.RoundingMode.FLOOR
            r20 = r1
            long r0 = r4.eyd3OXAZgV
            long r11 = r4.DxDJysLV5r
            r27 = r0
            r29 = r11
            long r0 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            r11 = 1
            int r12 = oOOO0O0O.o00O00O.C1919OooOo0o.BsUTWEAMAI(r2, r13, r11)
            r5[r7] = r12
            long r13 = r13 + r0
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62(r2, r13, r3)
            r6[r7] = r0
        L_0x0771:
            r0 = r5[r7]
            r1 = r6[r7]
            if (r0 >= r1) goto L_0x0781
            r12 = r23[r0]
            r12 = r12 & r11
            if (r12 != 0) goto L_0x0781
            int r0 = r0 + r11
            r5[r7] = r0
            r11 = 1
            goto L_0x0771
        L_0x0781:
            int r11 = r1 - r0
            int r11 = r11 + r9
            if (r10 == r0) goto L_0x0788
            r0 = 1
            goto L_0x0789
        L_0x0788:
            r0 = 0
        L_0x0789:
            r0 = r0 | r8
            r8 = r0
            r10 = r1
            r9 = r11
        L_0x078d:
            r0 = 1
            goto L_0x0792
        L_0x078f:
            r20 = r1
            goto L_0x078d
        L_0x0792:
            int r7 = r7 + r0
            r12 = r44
            r1 = r20
            r0 = 0
            goto L_0x0746
        L_0x0799:
            r20 = r1
            r0 = r16
            if (r9 == r0) goto L_0x07a1
            r0 = 1
            goto L_0x07a2
        L_0x07a1:
            r0 = 0
        L_0x07a2:
            r0 = r0 | r8
            if (r0 == 0) goto L_0x07a8
            long[] r1 = new long[r9]
            goto L_0x07aa
        L_0x07a8:
            r1 = r17
        L_0x07aa:
            if (r0 == 0) goto L_0x07af
            int[] r3 = new int[r9]
            goto L_0x07b1
        L_0x07af:
            r3 = r22
        L_0x07b1:
            if (r0 == 0) goto L_0x07b5
            r19 = 0
        L_0x07b5:
            if (r0 == 0) goto L_0x07ba
            int[] r7 = new int[r9]
            goto L_0x07bc
        L_0x07ba:
            r7 = r23
        L_0x07bc:
            long[] r8 = new long[r9]
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x07c2:
            int r13 = r15.length
            if (r9 >= r13) goto L_0x0875
            r13 = r18[r9]
            r16 = r15
            r15 = r5[r9]
            r21 = r5
            r5 = r6[r9]
            r34 = r6
            if (r0 == 0) goto L_0x07e9
            int r6 = r5 - r15
            r35 = r9
            r9 = r17
            java.lang.System.arraycopy(r9, r15, r1, r10, r6)
            r9 = r22
            java.lang.System.arraycopy(r9, r15, r3, r10, r6)
            r22 = r1
            r1 = r23
            java.lang.System.arraycopy(r1, r15, r7, r10, r6)
            goto L_0x07f1
        L_0x07e9:
            r35 = r9
            r9 = r22
            r22 = r1
            r1 = r23
        L_0x07f1:
            r6 = r19
        L_0x07f3:
            if (r15 >= r5) goto L_0x0855
            java.math.RoundingMode r19 = java.math.RoundingMode.FLOOR
            r27 = 1000000(0xf4240, double:4.940656E-318)
            r23 = r5
            r36 = r6
            long r5 = r4.DxDJysLV5r
            r25 = r11
            r29 = r5
            r31 = r19
            long r5 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            r25 = r2[r15]
            long r25 = r25 - r13
            r27 = 1000000(0xf4240, double:4.940656E-318)
            r38 = r1
            r37 = r2
            long r1 = r4.eyd3OXAZgV
            r29 = r1
            r31 = r19
            long r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            r25 = r13
            r13 = r20
            r14 = 1
            if (r13 == r14) goto L_0x0828
            r14 = 1
            goto L_0x0829
        L_0x0828:
            r14 = 0
        L_0x0829:
            r20 = r13
            if (r14 == 0) goto L_0x0834
            r13 = 0
            long r1 = java.lang.Math.max(r13, r1)
            goto L_0x0836
        L_0x0834:
            r13 = 0
        L_0x0836:
            long r5 = r5 + r1
            r8[r10] = r5
            if (r0 == 0) goto L_0x0846
            r1 = r3[r10]
            r2 = r36
            if (r1 <= r2) goto L_0x0848
            r1 = r9[r15]
            r6 = r1
        L_0x0844:
            r1 = 1
            goto L_0x084a
        L_0x0846:
            r2 = r36
        L_0x0848:
            r6 = r2
            goto L_0x0844
        L_0x084a:
            int r10 = r10 + r1
            int r15 = r15 + r1
            r5 = r23
            r13 = r25
            r2 = r37
            r1 = r38
            goto L_0x07f3
        L_0x0855:
            r38 = r1
            r37 = r2
            r2 = r6
            r1 = 1
            r13 = 0
            r5 = r16[r35]
            long r11 = r11 + r5
            int r5 = r35 + 1
            r19 = r2
            r15 = r16
            r1 = r22
            r6 = r34
            r2 = r37
            r23 = r38
            r22 = r9
            r9 = r5
            r5 = r21
            goto L_0x07c2
        L_0x0875:
            r22 = r1
            java.math.RoundingMode r31 = java.math.RoundingMode.FLOOR
            r27 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r4.DxDJysLV5r
            r25 = r11
            r29 = r0
            long r0 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoo0(r25, r27, r29, r31)
            oOOO0O0O.o00OO0O.OooOOoo r2 = new oOOO0O0O.o00OO0O.OooOOoo
            r15 = r2
            r16 = r4
            r17 = r22
            r18 = r3
            r20 = r8
            r21 = r7
            r22 = r0
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r3 = r2
            goto L_0x05fa
        L_0x089b:
            r0.add(r3)
            goto L_0x0023
        L_0x08a0:
            int r7 = r33 + 1
            r1 = r44
            r5 = r0
            r3 = -1
            r0 = r43
            goto L_0x000b
        L_0x08aa:
            java.lang.String r0 = "Track has no sample table size information"
            r1 = 0
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x08b2:
            r1 = 0
            java.lang.String r0 = "Malformed sample table (stbl) missing sample description (stsd)"
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x08ba:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0O.OooO0O0.R7N8DF4OVS(oOOO0O0O.o00OO0O.HISPj7KHQ7, oOOO0O0O.o00O0OoO.OooOoOO, long, androidx.media3.common.DrmInitData, boolean, boolean, oOOO0O0O.o0Ooo0oO.OooO0o):java.util.ArrayList");
    }

    public static int Wja3o2vx62(C1913OooOOOo oooOOOo) {
        int OooOOo = oooOOOo.OooOOo();
        int i = OooOOo & 127;
        while ((OooOOo & 128) == 128) {
            OooOOo = oooOOOo.OooOOo();
            i = (i << 7) | (OooOOo & 127);
        }
        return i;
    }

    public static Mp4TimestampData eyd3OXAZgV(C1913OooOOOo oooOOOo) {
        long OooOO0o;
        long OooOO0o2;
        oooOOOo.OooOooO(8);
        if (eyd3OXAZgV.eyd3OXAZgV(oooOOOo.OooO0OO()) == 0) {
            OooOO0o = oooOOOo.OooOo00();
            OooOO0o2 = oooOOOo.OooOo00();
        } else {
            OooOO0o = oooOOOo.OooOO0o();
            OooOO0o2 = oooOOOo.OooOO0o();
        }
        return new Mp4TimestampData(OooOO0o, OooOO0o2, oooOOOo.OooOo00());
    }
}
