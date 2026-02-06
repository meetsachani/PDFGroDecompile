package oOOO0O0O.o0OOoOOO;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o00OO0O.eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOoOOO.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C4401OyIbF7L6XB {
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
        int i = C4650Oooo0o0.HISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00de, code lost:
        r11 = -9223372036854775807L;
     */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x05b6  */
    /* JADX WARNING: Removed duplicated region for block: B:370:0x0784  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x0787  */
    /* JADX WARNING: Removed duplicated region for block: B:389:0x07bb  */
    /* JADX WARNING: Removed duplicated region for block: B:399:0x0811 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:601:0x0ccd  */
    /* JADX WARNING: Removed duplicated region for block: B:624:0x0d3f  */
    /* JADX WARNING: Removed duplicated region for block: B:627:0x0d46  */
    /* JADX WARNING: Removed duplicated region for block: B:628:0x0d48  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0213  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList BsUTWEAMAI(oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7 r71, oOOO0O0O.o0OOo0oO.C4326OooOOOo r72, long r73, com.google.android.exoplayer2.drm.DrmInitData r75, boolean r76, boolean r77, oOOO0O0O.o0Ooo0oO.C5368OooO0o r78) {
        /*
            r0 = r71
            r1 = r75
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4 = 0
        L_0x000a:
            java.util.ArrayList r5 = r0.BsUTWEAMAI
            int r6 = r5.size()
            if (r4 >= r6) goto L_0x0dad
            java.lang.Object r5 = r5.get(r4)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r5 = (oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7) r5
            int r6 = r5.Wja3o2vx62
            r7 = 1953653099(0x7472616b, float:7.681346E31)
            if (r6 == r7) goto L_0x0027
            r3 = r72
            r0 = r78
            r34 = r4
            goto L_0x0da5
        L_0x0027:
            r6 = 1836476516(0x6d766864, float:4.7662196E27)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r6 = r0.R7N8DF4OVS(r6)
            r6.getClass()
            r7 = 1835297121(0x6d646961, float:4.4181236E27)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r8 = r5.BsUTWEAMAI(r7)
            r8.getClass()
            r9 = 1751411826(0x68646c72, float:4.3148E24)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r9 = r8.R7N8DF4OVS(r9)
            r9.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = r9.eyd3OXAZgV
            r10 = 16
            r9.OooOoOO(r10)
            int r9 = r9.OooO00o()
            r11 = -1
            r15 = 1936684398(0x736f756e, float:1.8971874E31)
            if (r9 != r15) goto L_0x0058
            r9 = 1
            goto L_0x007e
        L_0x0058:
            r15 = 1986618469(0x76696465, float:1.1834389E33)
            if (r9 != r15) goto L_0x005f
            r9 = 2
            goto L_0x007e
        L_0x005f:
            r15 = 1952807028(0x74657874, float:7.272211E31)
            if (r9 == r15) goto L_0x007d
            r15 = 1935832172(0x7362746c, float:1.7941596E31)
            if (r9 == r15) goto L_0x007d
            r15 = 1937072756(0x73756274, float:1.944137E31)
            if (r9 == r15) goto L_0x007d
            r15 = 1668047728(0x636c6370, float:4.3605968E21)
            if (r9 != r15) goto L_0x0074
            goto L_0x007d
        L_0x0074:
            r15 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r9 != r15) goto L_0x007b
            r9 = 5
            goto L_0x007e
        L_0x007b:
            r9 = r11
            goto L_0x007e
        L_0x007d:
            r9 = 3
        L_0x007e:
            if (r9 != r11) goto L_0x0089
            r0 = r78
            r35 = r2
            r34 = r4
            r13 = 0
            goto L_0x0d6f
        L_0x0089:
            r13 = 1953196132(0x746b6864, float:7.46037E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r13 = r5.R7N8DF4OVS(r13)
            r13.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r13 = r13.eyd3OXAZgV
            r7 = 8
            r13.OooOoOO(r7)
            int r20 = r13.OooO00o()
            int r20 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r20)
            if (r20 != 0) goto L_0x00a6
            r14 = r7
            goto L_0x00a7
        L_0x00a6:
            r14 = r10
        L_0x00a7:
            r13.OooOoo0(r14)
            int r14 = r13.OooO00o()
            r3 = 4
            r13.OooOoo0(r3)
            int r22 = r13.BsUTWEAMAI()
            if (r20 != 0) goto L_0x00ba
            r15 = r3
            goto L_0x00bb
        L_0x00ba:
            r15 = r7
        L_0x00bb:
            r12 = 0
        L_0x00bc:
            r23 = 0
            r25 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r12 >= r15) goto L_0x00e9
            byte[] r27 = r13.DxDJysLV5r()
            int r28 = r22 + r12
            byte r7 = r27[r28]
            if (r7 == r11) goto L_0x00e4
            if (r20 != 0) goto L_0x00d6
            long r27 = r13.OooOOo()
            goto L_0x00da
        L_0x00d6:
            long r27 = r13.OooOo0()
        L_0x00da:
            int r7 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            if (r7 != 0) goto L_0x00e1
        L_0x00de:
            r11 = r25
            goto L_0x00ed
        L_0x00e1:
            r11 = r27
            goto L_0x00ed
        L_0x00e4:
            int r12 = r12 + 1
            r7 = 8
            goto L_0x00bc
        L_0x00e9:
            r13.OooOoo0(r15)
            goto L_0x00de
        L_0x00ed:
            r13.OooOoo0(r10)
            int r15 = r13.OooO00o()
            int r7 = r13.OooO00o()
            r13.OooOoo0(r3)
            int r3 = r13.OooO00o()
            int r13 = r13.OooO00o()
            r10 = 65536(0x10000, float:9.18355E-41)
            if (r15 != 0) goto L_0x0112
            if (r7 != r10) goto L_0x0112
            r10 = -65536(0xffffffffffff0000, float:NaN)
            if (r3 != r10) goto L_0x0114
            if (r13 != 0) goto L_0x0114
            r3 = 90
            goto L_0x012f
        L_0x0112:
            r10 = -65536(0xffffffffffff0000, float:NaN)
        L_0x0114:
            if (r15 != 0) goto L_0x0123
            if (r7 != r10) goto L_0x0123
            r10 = 65536(0x10000, float:9.18355E-41)
            if (r3 != r10) goto L_0x0121
            if (r13 != 0) goto L_0x0121
            r3 = 270(0x10e, float:3.78E-43)
            goto L_0x012f
        L_0x0121:
            r10 = -65536(0xffffffffffff0000, float:NaN)
        L_0x0123:
            if (r15 != r10) goto L_0x012e
            if (r7 != 0) goto L_0x012e
            if (r3 != 0) goto L_0x012e
            if (r13 != r10) goto L_0x012e
            r3 = 180(0xb4, float:2.52E-43)
            goto L_0x012f
        L_0x012e:
            r3 = 0
        L_0x012f:
            oOOO0O0O.o0OOoOOO.SJowARcXwM r10 = new oOOO0O0O.o0OOoOOO.SJowARcXwM
            r10.<init>(r14, r11, r3)
            int r3 = (r73 > r25 ? 1 : (r73 == r25 ? 0 : -1))
            if (r3 != 0) goto L_0x013f
            long r11 = r10.duration
            r32 = r11
            goto L_0x0141
        L_0x013f:
            r32 = r73
        L_0x0141:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r6.eyd3OXAZgV
            r6 = 8
            r3.OooOoOO(r6)
            int r6 = r3.OooO00o()
            int r6 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r6)
            if (r6 != 0) goto L_0x0155
            r6 = 8
            goto L_0x0157
        L_0x0155:
            r6 = 16
        L_0x0157:
            r3.OooOoo0(r6)
            long r11 = r3.OooOOo()
            int r3 = (r32 > r25 ? 1 : (r32 == r25 ? 0 : -1))
            if (r3 != 0) goto L_0x0166
        L_0x0162:
            r3 = 1835626086(0x6d696e66, float:4.515217E27)
            goto L_0x0172
        L_0x0166:
            r34 = 1000000(0xf4240, double:4.940656E-318)
            r36 = r11
            long r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r32, r34, r36)
            r25 = r6
            goto L_0x0162
        L_0x0172:
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r6 = r8.BsUTWEAMAI(r3)
            r6.getClass()
            r3 = 1937007212(0x7374626c, float:1.9362132E31)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r6 = r6.BsUTWEAMAI(r3)
            r6.getClass()
            r3 = 1835296868(0x6d646864, float:4.418049E27)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r3 = r8.R7N8DF4OVS(r3)
            r3.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r3.eyd3OXAZgV
            r7 = 8
            r3.OooOoOO(r7)
            int r7 = r3.OooO00o()
            int r7 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r7)
            if (r7 != 0) goto L_0x01a1
            r8 = 8
            goto L_0x01a3
        L_0x01a1:
            r8 = 16
        L_0x01a3:
            r3.OooOoo0(r8)
            long r13 = r3.OooOOo()
            if (r7 != 0) goto L_0x01ae
            r7 = 4
            goto L_0x01b0
        L_0x01ae:
            r7 = 8
        L_0x01b0:
            r3.OooOoo0(r7)
            int r3 = r3.OooOo0O()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = ""
            r7.<init>(r8)
            int r8 = r3 >> 10
            r8 = r8 & 31
            int r8 = r8 + 96
            char r8 = (char) r8
            r7.append(r8)
            int r8 = r3 >> 5
            r8 = r8 & 31
            int r8 = r8 + 96
            char r8 = (char) r8
            r7.append(r8)
            r3 = r3 & 31
            int r3 = r3 + 96
            char r3 = (char) r3
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            java.lang.Long r7 = java.lang.Long.valueOf(r13)
            android.util.Pair r3 = android.util.Pair.create(r7, r3)
            r7 = 1937011556(0x73747364, float:1.9367383E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r6 = r6.R7N8DF4OVS(r7)
            r6.getClass()
            int r8 = r10.id
            int r13 = r10.rotationDegrees
            java.lang.Object r7 = r3.second
            r14 = r7
            java.lang.String r14 = (java.lang.String) r14
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r6.eyd3OXAZgV
            r7 = 12
            r6.OooOoOO(r7)
            int r15 = r6.OooO00o()
            oOOO0O0O.o0OOoOOO.OooOOO[] r7 = new oOOO0O0O.o0OOoOOO.C4398OooOOO[r15]
            r0 = 0
            r28 = 0
            r30 = 0
            r32 = 0
        L_0x0211:
            if (r0 >= r15) goto L_0x0cba
            r33 = r15
            int r15 = r6.BsUTWEAMAI()
            r34 = r4
            int r4 = r6.OooO00o()
            r35 = r2
            r36 = r11
            if (r4 <= 0) goto L_0x0227
            r2 = 1
            goto L_0x0228
        L_0x0227:
            r2 = 0
        L_0x0228:
            java.lang.String r11 = "childAtomSize must be positive"
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r11, r2)
            int r2 = r6.OooO00o()
            r12 = 1635148593(0x61766331, float:2.840654E20)
            if (r2 == r12) goto L_0x0281
            r12 = 1635148595(0x61766333, float:2.8406544E20)
            if (r2 == r12) goto L_0x0281
            r12 = 1701733238(0x656e6376, float:7.035987E22)
            if (r2 == r12) goto L_0x0281
            r12 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r2 == r12) goto L_0x0281
            r12 = 1836070006(0x6d703476, float:4.646239E27)
            if (r2 == r12) goto L_0x0281
            r12 = 1752589105(0x68766331, float:4.6541277E24)
            if (r2 == r12) goto L_0x0281
            r12 = 1751479857(0x68657631, float:4.3344087E24)
            if (r2 == r12) goto L_0x0281
            r12 = 1932670515(0x73323633, float:1.4119387E31)
            if (r2 == r12) goto L_0x0281
            r12 = 1211250227(0x48323633, float:182488.8)
            if (r2 == r12) goto L_0x0281
            r12 = 1987063864(0x76703038, float:1.21789965E33)
            if (r2 == r12) goto L_0x0281
            r12 = 1987063865(0x76703039, float:1.2178997E33)
            if (r2 == r12) goto L_0x0281
            r12 = 1635135537(0x61763031, float:2.8383572E20)
            if (r2 == r12) goto L_0x0281
            r12 = 1685479798(0x64766176, float:1.8179687E22)
            if (r2 == r12) goto L_0x0281
            r12 = 1685479729(0x64766131, float:1.817961E22)
            if (r2 == r12) goto L_0x0281
            r12 = 1685481573(0x64766865, float:1.8181686E22)
            if (r2 == r12) goto L_0x0281
            r12 = 1685481521(0x64766831, float:1.8181627E22)
            if (r2 != r12) goto L_0x0298
        L_0x0281:
            r46 = r0
            r39 = r3
            r47 = r4
            r44 = r5
            r63 = r9
            r52 = r10
            r45 = r13
            r48 = r15
            r13 = 0
            r17 = 5
            r9 = r7
            r15 = r11
            goto L_0x086a
        L_0x0298:
            r12 = 1701733217(0x656e6361, float:7.0359778E22)
            r63 = r9
            r9 = 1836069985(0x6d703461, float:4.6462328E27)
            if (r2 == r9) goto L_0x0317
            if (r2 == r12) goto L_0x0317
            r9 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r2 == r9) goto L_0x0317
            r9 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r2 == r9) goto L_0x0317
            r9 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r2 == r9) goto L_0x0317
            r9 = 1685353315(0x64747363, float:1.803728E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1685353317(0x64747365, float:1.8037282E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1685353320(0x64747368, float:1.8037286E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1685353324(0x6474736c, float:1.803729E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1685353336(0x64747378, float:1.8037304E22)
            if (r2 == r9) goto L_0x0317
            r9 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r2 == r9) goto L_0x0317
            r9 = 1935767394(0x73617762, float:1.7863284E31)
            if (r2 == r9) goto L_0x0317
            r9 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r2 == r9) goto L_0x0317
            r9 = 1936684916(0x736f7774, float:1.89725E31)
            if (r2 == r9) goto L_0x0317
            r9 = 1953984371(0x74776f73, float:7.841539E31)
            if (r2 == r9) goto L_0x0317
            r9 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r2 == r9) goto L_0x0317
            r9 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r2 == r9) goto L_0x0317
            r9 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r2 == r9) goto L_0x0317
            r9 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r2 == r9) goto L_0x0317
            r9 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r2 == r9) goto L_0x0317
            r9 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r2 == r9) goto L_0x0317
            r9 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r2 == r9) goto L_0x0317
            r9 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r2 == r9) goto L_0x0317
            r9 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r2 != r9) goto L_0x031b
        L_0x0317:
            r52 = r10
            goto L_0x0411
        L_0x031b:
            r12 = 2004251764(0x77767474, float:4.998699E33)
            r9 = 1954034535(0x74783367, float:7.865797E31)
            r11 = 1414810956(0x54544d4c, float:3.64731957E12)
            if (r2 == r11) goto L_0x039b
            if (r2 == r9) goto L_0x039b
            if (r2 == r12) goto L_0x039b
            r12 = 1937010800(0x73747070, float:1.9366469E31)
            if (r2 == r12) goto L_0x039b
            r12 = 1664495672(0x63363038, float:3.360782E21)
            if (r2 != r12) goto L_0x0336
            goto L_0x039b
        L_0x0336:
            r9 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r2 != r9) goto L_0x0377
            int r11 = r15 + 16
            r6.OooOoOO(r11)
            if (r2 != r9) goto L_0x035d
            r6.OooOO0O()
            java.lang.String r2 = r6.OooOO0O()
            if (r2 == 0) goto L_0x035d
            oOOO0O0O.o0OOo0O.OooOooo r9 = new oOOO0O0O.o0OOo0O.OooOooo
            r9.<init>()
            r9.Oooo00o(r8)
            r9.OoooOO0(r2)
            oOOO0O0O.o0OOo0O.Oooo000 r2 = new oOOO0O0O.o0OOo0O.Oooo000
            r2.<init>(r9)
            r28 = r2
        L_0x035d:
            r46 = r0
            r39 = r3
            r57 = r4
            r44 = r5
            r64 = r7
        L_0x0367:
            r52 = r10
        L_0x0369:
            r2 = r13
            r47 = r14
            r56 = r15
            r1 = 0
            r3 = -1
            r5 = 3
            r9 = 16
            r17 = 5
            goto L_0x0c9a
        L_0x0377:
            r9 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r2 != r9) goto L_0x035d
            oOOO0O0O.o0OOo0O.OooOooo r2 = new oOOO0O0O.o0OOo0O.OooOooo
            r2.<init>()
            r2.Oooo00o(r8)
            java.lang.String r9 = "application/x-camera-motion"
            r2.OoooOO0(r9)
            oOOO0O0O.o0OOo0O.Oooo000 r9 = new oOOO0O0O.o0OOo0O.Oooo000
            r9.<init>(r2)
            r46 = r0
            r39 = r3
            r57 = r4
            r44 = r5
            r64 = r7
            r28 = r9
            goto L_0x0367
        L_0x039b:
            int r12 = r15 + 16
            r6.OooOoOO(r12)
            java.lang.String r12 = "application/ttml+xml"
            r40 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 != r11) goto L_0x03af
        L_0x03a9:
            r52 = r10
            r9 = r40
        L_0x03ad:
            r2 = 0
            goto L_0x03e4
        L_0x03af:
            if (r2 != r9) goto L_0x03c4
            int r2 = r4 + -16
            byte[] r9 = new byte[r2]
            r11 = 0
            r6.OyIbF7L6XB(r9, r11, r2)
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of(r9)
            java.lang.String r12 = "application/x-quicktime-tx3g"
            r52 = r10
            r9 = r40
            goto L_0x03e4
        L_0x03c4:
            r9 = 2004251764(0x77767474, float:4.998699E33)
            if (r2 != r9) goto L_0x03cc
            java.lang.String r12 = "application/x-mp4-vtt"
            goto L_0x03a9
        L_0x03cc:
            r9 = 1937010800(0x73747070, float:1.9366469E31)
            if (r2 != r9) goto L_0x03d6
            r52 = r10
            r9 = r23
            goto L_0x03ad
        L_0x03d6:
            r9 = 1664495672(0x63363038, float:3.360782E21)
            if (r2 != r9) goto L_0x040b
            java.lang.String r12 = "application/x-mp4-cea-608"
            r52 = r10
            r9 = r40
            r2 = 0
            r30 = 1
        L_0x03e4:
            oOOO0O0O.o0OOo0O.OooOooo r11 = new oOOO0O0O.o0OOo0O.OooOooo
            r11.<init>()
            r11.Oooo00o(r8)
            r11.OoooOO0(r12)
            r11.Oooo0o0(r14)
            r11.OoooOo0(r9)
            r11.Oooo0O0(r2)
            oOOO0O0O.o0OOo0O.Oooo000 r2 = new oOOO0O0O.o0OOo0O.Oooo000
            r2.<init>(r11)
            r46 = r0
            r28 = r2
            r39 = r3
            r57 = r4
            r44 = r5
            r64 = r7
            goto L_0x0369
        L_0x040b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x0411:
            int r9 = r15 + 16
            r6.OooOoOO(r9)
            if (r77 == 0) goto L_0x0421
            int r9 = r6.OooOo0O()
            r10 = 6
            r6.OooOoo0(r10)
            goto L_0x0427
        L_0x0421:
            r9 = 8
            r6.OooOoo0(r9)
            r9 = 0
        L_0x0427:
            if (r9 == 0) goto L_0x042c
            r12 = 1
            if (r9 != r12) goto L_0x042e
        L_0x042c:
            r12 = r11
            goto L_0x0463
        L_0x042e:
            r12 = 2
            if (r9 != r12) goto L_0x0451
            r9 = 16
            r6.OooOoo0(r9)
            long r65 = r6.OooOO0()
            double r65 = java.lang.Double.longBitsToDouble(r65)
            r12 = r11
            long r10 = java.lang.Math.round(r65)
            int r9 = (int) r10
            int r10 = r6.OooOo00()
            r11 = 20
            r6.OooOoo0(r11)
            r38 = r9
            r11 = 0
            goto L_0x0492
        L_0x0451:
            r46 = r0
            r39 = r3
            r47 = r4
            r44 = r5
            r9 = r7
            r45 = r13
            r48 = r15
            r13 = 0
            r17 = 5
            goto L_0x0859
        L_0x0463:
            int r10 = r6.OooOo0O()
            r11 = 6
            r6.OooOoo0(r11)
            int r11 = r6.OooOOo0()
            int r38 = r6.BsUTWEAMAI()
            r65 = r10
            r22 = 4
            int r10 = r38 + -4
            r6.OooOoOO(r10)
            int r10 = r6.OooO00o()
            r38 = r10
            r10 = 1
            if (r9 != r10) goto L_0x048a
            r9 = 16
            r6.OooOoo0(r9)
        L_0x048a:
            r10 = r65
            r70 = r38
            r38 = r11
            r11 = r70
        L_0x0492:
            int r9 = r6.BsUTWEAMAI()
            r65 = r10
            r10 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r2 != r10) goto L_0x04ce
            android.util.Pair r10 = eyd3OXAZgV(r6, r15, r4)
            if (r10 == 0) goto L_0x04c7
            java.lang.Object r2 = r10.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r1 != 0) goto L_0x04b1
            r64 = r2
            r2 = 0
            goto L_0x04bd
        L_0x04b1:
            r64 = r2
            java.lang.Object r2 = r10.second
            oOOO0O0O.o0OOoOOO.OooOOO r2 = (oOOO0O0O.o0OOoOOO.C4398OooOOO) r2
            java.lang.String r2 = r2.Wja3o2vx62
            com.google.android.exoplayer2.drm.DrmInitData r2 = r1.HISPj7KHQ7(r2)
        L_0x04bd:
            java.lang.Object r10 = r10.second
            oOOO0O0O.o0OOoOOO.OooOOO r10 = (oOOO0O0O.o0OOoOOO.C4398OooOOO) r10
            r7[r0] = r10
            r10 = r2
            r2 = r64
            goto L_0x04c8
        L_0x04c7:
            r10 = r1
        L_0x04c8:
            r6.OooOoOO(r9)
        L_0x04cb:
            r64 = r7
            goto L_0x04d0
        L_0x04ce:
            r10 = r1
            goto L_0x04cb
        L_0x04d0:
            java.lang.String r7 = "audio/ac4"
            r66 = r9
            r9 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r2 != r9) goto L_0x04de
            java.lang.String r2 = "audio/ac3"
        L_0x04db:
            r9 = -1
            goto L_0x059c
        L_0x04de:
            r9 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r2 != r9) goto L_0x04e6
            java.lang.String r2 = "audio/eac3"
            goto L_0x04db
        L_0x04e6:
            r9 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r2 != r9) goto L_0x04ed
            r2 = r7
            goto L_0x04db
        L_0x04ed:
            r9 = 1685353315(0x64747363, float:1.803728E22)
            if (r2 != r9) goto L_0x04f5
            java.lang.String r2 = "audio/vnd.dts"
            goto L_0x04db
        L_0x04f5:
            r9 = 1685353320(0x64747368, float:1.8037286E22)
            if (r2 == r9) goto L_0x0598
            r9 = 1685353324(0x6474736c, float:1.803729E22)
            if (r2 != r9) goto L_0x0501
            goto L_0x0598
        L_0x0501:
            r9 = 1685353317(0x64747365, float:1.8037282E22)
            if (r2 != r9) goto L_0x0509
            java.lang.String r2 = "audio/vnd.dts.hd;profile=lbr"
            goto L_0x04db
        L_0x0509:
            r9 = 1685353336(0x64747378, float:1.8037304E22)
            if (r2 != r9) goto L_0x0511
            java.lang.String r2 = "audio/vnd.dts.uhd;profile=p2"
            goto L_0x04db
        L_0x0511:
            r9 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r2 != r9) goto L_0x0519
            java.lang.String r2 = "audio/3gpp"
            goto L_0x04db
        L_0x0519:
            r9 = 1935767394(0x73617762, float:1.7863284E31)
            if (r2 != r9) goto L_0x0521
            java.lang.String r2 = "audio/amr-wb"
            goto L_0x04db
        L_0x0521:
            java.lang.String r9 = "audio/raw"
            r51 = r9
            r9 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r2 == r9) goto L_0x0594
            r9 = 1936684916(0x736f7774, float:1.89725E31)
            if (r2 != r9) goto L_0x0531
            goto L_0x0594
        L_0x0531:
            r9 = 1953984371(0x74776f73, float:7.841539E31)
            if (r2 != r9) goto L_0x053c
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r9 = r2
            r2 = r51
            goto L_0x059c
        L_0x053c:
            r9 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r2 == r9) goto L_0x0590
            r9 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r2 != r9) goto L_0x0547
            goto L_0x0590
        L_0x0547:
            r9 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r2 != r9) goto L_0x054f
            java.lang.String r2 = "audio/mha1"
            goto L_0x04db
        L_0x054f:
            r9 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r2 != r9) goto L_0x0557
            java.lang.String r2 = "audio/mhm1"
            goto L_0x04db
        L_0x0557:
            r9 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r2 != r9) goto L_0x0560
            java.lang.String r2 = "audio/alac"
            goto L_0x04db
        L_0x0560:
            r9 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r2 != r9) goto L_0x0569
            java.lang.String r2 = "audio/g711-alaw"
            goto L_0x04db
        L_0x0569:
            r9 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r2 != r9) goto L_0x0572
            java.lang.String r2 = "audio/g711-mlaw"
            goto L_0x04db
        L_0x0572:
            r9 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r2 != r9) goto L_0x057b
            java.lang.String r2 = "audio/opus"
            goto L_0x04db
        L_0x057b:
            r9 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r2 != r9) goto L_0x0584
            java.lang.String r2 = "audio/flac"
            goto L_0x04db
        L_0x0584:
            r9 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r2 != r9) goto L_0x058d
            java.lang.String r2 = "audio/true-hd"
            goto L_0x04db
        L_0x058d:
            r2 = 0
            goto L_0x04db
        L_0x0590:
            java.lang.String r2 = "audio/mpeg"
            goto L_0x04db
        L_0x0594:
            r2 = r51
            r9 = 2
            goto L_0x059c
        L_0x0598:
            java.lang.String r2 = "audio/vnd.dts.hd"
            goto L_0x04db
        L_0x059c:
            r46 = r0
            r39 = r3
            r44 = r5
            r45 = r13
            r40 = r28
            r3 = r38
            r0 = r65
            r5 = 0
            r13 = 0
            r28 = 0
            r38 = r12
            r12 = r66
        L_0x05b2:
            int r1 = r12 - r15
            if (r1 >= r4) goto L_0x0802
            r6.OooOoOO(r12)
            int r1 = r6.OooO00o()
            r47 = r4
            r48 = r15
            r15 = r38
            if (r1 <= 0) goto L_0x05c7
            r4 = 1
            goto L_0x05c8
        L_0x05c7:
            r4 = 0
        L_0x05c8:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r15, r4)
            int r4 = r6.OooO00o()
            r38 = r13
            r13 = 1835557187(0x6d686143, float:4.4948815E27)
            if (r4 != r13) goto L_0x05f4
            int r4 = r1 + -13
            byte[] r13 = new byte[r4]
            r41 = r9
            int r9 = r12 + 13
            r6.OooOoOO(r9)
            r9 = 0
            r6.OyIbF7L6XB(r13, r9, r4)
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r13)
            r38 = r4
            r42 = r7
            r9 = r64
            r13 = 0
            r17 = 5
            goto L_0x07f1
        L_0x05f4:
            r41 = r9
            r9 = 1702061171(0x65736473, float:7.183675E22)
            if (r4 == r9) goto L_0x0778
            if (r77 == 0) goto L_0x060e
            r9 = 2002876005(0x77617665, float:4.5729223E33)
            if (r4 != r9) goto L_0x060e
            r42 = r7
            r7 = 1702061171(0x65736473, float:7.183675E22)
            r9 = 4
            r13 = 20
            r17 = 5
            goto L_0x0782
        L_0x060e:
            r9 = 1684103987(0x64616333, float:1.6630662E22)
            if (r4 != r9) goto L_0x062c
            int r4 = r12 + 8
            r6.OooOoOO(r4)
            java.lang.String r4 = java.lang.Integer.toString(r8)
            oOOO0O0O.o0OOo0O.Oooo000 r40 = oOOO0O0O.o0OOo0Oo.C4268eyd3OXAZgV.Wja3o2vx62(r6, r4, r14, r10)
        L_0x0620:
            r42 = r7
            r7 = 1634492771(0x616c6163, float:2.7252807E20)
            r9 = 4
            r13 = 20
            r17 = 5
            goto L_0x06f8
        L_0x062c:
            r9 = 1684366131(0x64656333, float:1.692581E22)
            if (r4 != r9) goto L_0x063f
            int r4 = r12 + 8
            r6.OooOoOO(r4)
            java.lang.String r4 = java.lang.Integer.toString(r8)
            oOOO0O0O.o0OOo0O.Oooo000 r40 = oOOO0O0O.o0OOo0Oo.C4268eyd3OXAZgV.BsUTWEAMAI(r6, r4, r14, r10)
            goto L_0x0620
        L_0x063f:
            r9 = 1684103988(0x64616334, float:1.6630663E22)
            if (r4 != r9) goto L_0x068c
            int r4 = r12 + 8
            r6.OooOoOO(r4)
            java.lang.String r4 = java.lang.Integer.toString(r8)
            r9 = 1
            r6.OooOoo0(r9)
            int r13 = r6.OooOOOo()
            r13 = r13 & 32
            r17 = 5
            int r13 = r13 >> 5
            if (r13 != r9) goto L_0x0661
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L_0x0664
        L_0x0661:
            r9 = 44100(0xac44, float:6.1797E-41)
        L_0x0664:
            oOOO0O0O.o0OOo0O.OooOooo r13 = new oOOO0O0O.o0OOo0O.OooOooo
            r13.<init>()
            r13.Oooo0(r4)
            r13.OoooOO0(r7)
            r4 = 2
            r13.OooOo(r4)
            r13.o000oOoO(r9)
            r13.OooOoo(r10)
            r13.Oooo0o0(r14)
            oOOO0O0O.o0OOo0O.Oooo000 r4 = new oOOO0O0O.o0OOo0O.Oooo000
            r4.<init>(r13)
            r40 = r4
            r42 = r7
        L_0x0685:
            r7 = 1634492771(0x616c6163, float:2.7252807E20)
            r9 = 4
        L_0x0689:
            r13 = 20
            goto L_0x06f8
        L_0x068c:
            r17 = 5
            r9 = 1684892784(0x646d6c70, float:1.7518768E22)
            if (r4 != r9) goto L_0x06b2
            if (r11 <= 0) goto L_0x069e
            r42 = r7
            r3 = r11
            r9 = r64
            r0 = 2
        L_0x069b:
            r13 = 0
            goto L_0x07f1
        L_0x069e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid sample rate for Dolby TrueHD MLP stream: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        L_0x06b2:
            r9 = 1684305011(0x64647473, float:1.6856995E22)
            if (r4 != r9) goto L_0x06d8
            oOOO0O0O.o0OOo0O.OooOooo r4 = new oOOO0O0O.o0OOo0O.OooOooo
            r4.<init>()
            r4.Oooo00o(r8)
            r4.OoooOO0(r2)
            r4.OooOo(r0)
            r4.o000oOoO(r3)
            r4.OooOoo(r10)
            r4.Oooo0o0(r14)
            oOOO0O0O.o0OOo0O.Oooo000 r9 = new oOOO0O0O.o0OOo0O.Oooo000
            r9.<init>(r4)
            r42 = r7
            r40 = r9
            goto L_0x0685
        L_0x06d8:
            r9 = 1682927731(0x644f7073, float:1.5306315E22)
            if (r4 != r9) goto L_0x06fb
            int r4 = r1 + -8
            byte[] r9 = opusMagic
            int r13 = r9.length
            int r13 = r13 + r4
            byte[] r13 = java.util.Arrays.copyOf(r9, r13)
            r42 = r7
            int r7 = r12 + 8
            r6.OooOoOO(r7)
            int r7 = r9.length
            r6.OyIbF7L6XB(r13, r7, r4)
            java.util.ArrayList r4 = oOOO0O0O.o0OOo0Oo.C4257Oooo0o.HISPj7KHQ7(r13)
        L_0x06f6:
            r38 = r4
        L_0x06f8:
            r9 = r64
            goto L_0x069b
        L_0x06fb:
            r42 = r7
            r7 = 1684425825(0x64664c61, float:1.6993019E22)
            if (r4 != r7) goto L_0x072a
            int r4 = r1 + -12
            int r7 = r1 + -8
            byte[] r7 = new byte[r7]
            r9 = 102(0x66, float:1.43E-43)
            r13 = 0
            r7[r13] = r9
            r9 = 76
            r13 = 1
            r7[r13] = r9
            r9 = 97
            r13 = 2
            r7[r13] = r9
            r9 = 67
            r13 = 3
            r7[r13] = r9
            int r9 = r12 + 12
            r6.OooOoOO(r9)
            r9 = 4
            r6.OyIbF7L6XB(r7, r9, r4)
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of(r7)
            goto L_0x06f6
        L_0x072a:
            r7 = 1634492771(0x616c6163, float:2.7252807E20)
            r9 = 4
            if (r4 != r7) goto L_0x0689
            int r0 = r1 + -12
            byte[] r3 = new byte[r0]
            int r4 = r12 + 12
            r6.OooOoOO(r4)
            r4 = 0
            r6.OyIbF7L6XB(r3, r4, r0)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r0.<init>((byte[]) r3)
            r4 = 9
            r0.OooOoOO(r4)
            int r4 = r0.OooOOOo()
            r13 = 20
            r0.OooOoOO(r13)
            int r0 = r0.OooOo00()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            android.util.Pair r0 = android.util.Pair.create(r0, r4)
            java.lang.Object r4 = r0.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.of(r3)
            r38 = r3
            r3 = r4
            goto L_0x06f8
        L_0x0778:
            r42 = r7
            r9 = 4
            r13 = 20
            r17 = 5
            r7 = 1702061171(0x65736473, float:7.183675E22)
        L_0x0782:
            if (r4 != r7) goto L_0x0787
            r7 = r12
        L_0x0785:
            r4 = -1
            goto L_0x07b9
        L_0x0787:
            int r4 = r6.BsUTWEAMAI()
            if (r4 < r12) goto L_0x0790
            r7 = 1
        L_0x078e:
            r9 = 0
            goto L_0x0792
        L_0x0790:
            r7 = 0
            goto L_0x078e
        L_0x0792:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r9, r7)
            r7 = r4
        L_0x0796:
            int r4 = r7 - r12
            if (r4 >= r1) goto L_0x07b7
            r6.OooOoOO(r7)
            int r4 = r6.OooO00o()
            if (r4 <= 0) goto L_0x07a5
            r9 = 1
            goto L_0x07a6
        L_0x07a5:
            r9 = 0
        L_0x07a6:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r15, r9)
            int r9 = r6.OooO00o()
            r13 = 1702061171(0x65736473, float:7.183675E22)
            if (r9 != r13) goto L_0x07b3
            goto L_0x0785
        L_0x07b3:
            int r7 = r7 + r4
            r13 = 20
            goto L_0x0796
        L_0x07b7:
            r7 = -1
            goto L_0x0785
        L_0x07b9:
            if (r7 == r4) goto L_0x06f8
            r9 = r64
            oOOO0O0O.o0OOoOOO.DxDJysLV5r r28 = HISPj7KHQ7(r7, r6)
            java.lang.String r2 = r28.mimeType
            byte[] r7 = r28.initializationData
            if (r7 == 0) goto L_0x069b
            java.lang.String r13 = "audio/mp4a-latm"
            boolean r13 = r13.equals(r2)
            if (r13 == 0) goto L_0x07ea
            oOOO0O0O.o0Oo0Oo.OooOoOO r0 = new oOOO0O0O.o0Oo0Oo.OooOoOO
            int r3 = r7.length
            r0.<init>(r7, r3)
            r13 = 0
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r0 = oOOO0O0O.o0OOo0Oo.C4228HISPj7KHQ7.Wja3o2vx62(r0, r13)
            int r3 = r0.HISPj7KHQ7
            int r5 = r0.Wja3o2vx62
            java.lang.String r0 = r0.eyd3OXAZgV
            r70 = r5
            r5 = r0
            r0 = r70
            goto L_0x07eb
        L_0x07ea:
            r13 = 0
        L_0x07eb:
            com.google.common.collect.ImmutableList r7 = com.google.common.collect.ImmutableList.of(r7)
            r38 = r7
        L_0x07f1:
            int r12 = r12 + r1
            r64 = r9
            r13 = r38
            r9 = r41
            r7 = r42
            r4 = r47
            r38 = r15
            r15 = r48
            goto L_0x05b2
        L_0x0802:
            r47 = r4
            r41 = r9
            r38 = r13
            r48 = r15
            r9 = r64
            r13 = 0
            r17 = 5
            if (r40 != 0) goto L_0x0857
            if (r2 == 0) goto L_0x0857
            oOOO0O0O.o0OOo0O.OooOooo r1 = new oOOO0O0O.o0OOo0O.OooOooo
            r1.<init>()
            r1.Oooo00o(r8)
            r1.OoooOO0(r2)
            r1.OooOoO0(r5)
            r1.OooOo(r0)
            r1.o000oOoO(r3)
            r2 = r41
            r1.Oooo0oo(r2)
            r0 = r38
            r1.Oooo0O0(r0)
            r1.OooOoo(r10)
            r1.Oooo0o0(r14)
            if (r28 == 0) goto L_0x084f
            long r2 = r28.bitrate
            int r0 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r2)
            r1.OooOo0o(r0)
            long r2 = r28.peakBitrate
            int r0 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r2)
            r1.Oooo(r0)
        L_0x084f:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = new oOOO0O0O.o0OOo0O.Oooo000
            r0.<init>(r1)
            r28 = r0
            goto L_0x0859
        L_0x0857:
            r28 = r40
        L_0x0859:
            r64 = r9
            r2 = r45
            r57 = r47
            r56 = r48
            r1 = 0
            r3 = -1
            r5 = 3
            r9 = 16
            r47 = r14
            goto L_0x0c9a
        L_0x086a:
            int r0 = r48 + 16
            r6.OooOoOO(r0)
            r0 = 16
            r6.OooOoo0(r0)
            int r0 = r6.OooOo0O()
            int r1 = r6.OooOo0O()
            r3 = 50
            r6.OooOoo0(r3)
            int r3 = r6.BsUTWEAMAI()
            r5 = 1701733238(0x656e6376, float:7.035987E22)
            if (r2 != r5) goto L_0x08ba
            r7 = r47
            r5 = r48
            android.util.Pair r10 = eyd3OXAZgV(r6, r5, r7)
            if (r10 == 0) goto L_0x08b3
            java.lang.Object r2 = r10.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r11 = r75
            if (r11 != 0) goto L_0x08a2
            r12 = 0
            goto L_0x08ac
        L_0x08a2:
            java.lang.Object r12 = r10.second
            oOOO0O0O.o0OOoOOO.OooOOO r12 = (oOOO0O0O.o0OOoOOO.C4398OooOOO) r12
            java.lang.String r12 = r12.Wja3o2vx62
            com.google.android.exoplayer2.drm.DrmInitData r12 = r11.HISPj7KHQ7(r12)
        L_0x08ac:
            java.lang.Object r10 = r10.second
            oOOO0O0O.o0OOoOOO.OooOOO r10 = (oOOO0O0O.o0OOoOOO.C4398OooOOO) r10
            r9[r46] = r10
            goto L_0x08b6
        L_0x08b3:
            r11 = r75
            r12 = r11
        L_0x08b6:
            r6.OooOoOO(r3)
            goto L_0x08c1
        L_0x08ba:
            r11 = r75
            r7 = r47
            r5 = r48
            r12 = r11
        L_0x08c1:
            java.lang.String r10 = "video/3gpp"
            r4 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r2 != r4) goto L_0x08cb
            java.lang.String r4 = "video/mpeg"
            goto L_0x08d3
        L_0x08cb:
            r4 = 1211250227(0x48323633, float:182488.8)
            if (r2 != r4) goto L_0x08d2
            r4 = r10
            goto L_0x08d3
        L_0x08d2:
            r4 = 0
        L_0x08d3:
            r31 = 1065353216(0x3f800000, float:1.0)
            r11 = r4
            r64 = r9
            r42 = r10
            r50 = r12
            r43 = r13
            r47 = r14
            r9 = r31
            r49 = r32
            r4 = 0
            r13 = 0
            r14 = -1
            r32 = 0
            r41 = 0
            r48 = -1
            r68 = -1
            r69 = -1
            r10 = r3
            r3 = 0
        L_0x08f3:
            int r12 = r10 - r5
            if (r12 >= r7) goto L_0x0c0b
            r6.OooOoOO(r10)
            int r12 = r6.BsUTWEAMAI()
            r51 = r3
            int r3 = r6.OooO00o()
            if (r3 != 0) goto L_0x0922
            int r53 = r6.BsUTWEAMAI()
            r54 = r14
            int r14 = r53 - r5
            if (r14 != r7) goto L_0x0924
            r67 = r0
            r60 = r1
            r56 = r5
            r57 = r7
            r59 = r9
            r58 = r13
        L_0x091c:
            r1 = 0
            r5 = 3
            r9 = 16
            goto L_0x0c1d
        L_0x0922:
            r54 = r14
        L_0x0924:
            if (r3 <= 0) goto L_0x0928
            r14 = 1
            goto L_0x0929
        L_0x0928:
            r14 = 0
        L_0x0929:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r15, r14)
            int r14 = r6.OooO00o()
            r53 = r15
            r15 = 1635148611(0x61766343, float:2.8406573E20)
            if (r14 != r15) goto L_0x0975
            if (r11 != 0) goto L_0x093c
            r4 = 1
        L_0x093a:
            r11 = 0
            goto L_0x093e
        L_0x093c:
            r4 = 0
            goto L_0x093a
        L_0x093e:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r11, r4)
            int r12 = r12 + 8
            r6.OooOoOO(r12)
            oOOO0O0O.o0Oo0OoO.HISPj7KHQ7 r4 = oOOO0O0O.o0Oo0OoO.C4682HISPj7KHQ7.HISPj7KHQ7(r6)
            if (r43 != 0) goto L_0x094e
            float r9 = r4.BsUTWEAMAI
        L_0x094e:
            int r11 = r4.Wja3o2vx62
            java.lang.String r12 = "video/avc"
            java.util.List r14 = r4.HISPj7KHQ7
            java.lang.String r4 = r4.R7N8DF4OVS
        L_0x0956:
            r67 = r0
            r60 = r1
            r55 = r2
            r56 = r5
            r57 = r7
            r59 = r9
            r49 = r11
            r11 = r12
            r58 = r13
            r51 = r14
        L_0x0969:
            r14 = r54
            r0 = 1702061171(0x65736473, float:7.183675E22)
            r1 = 0
        L_0x096f:
            r5 = 3
        L_0x0970:
            r9 = 16
            r13 = 6
            goto L_0x0bf6
        L_0x0975:
            r15 = 1752589123(0x68766343, float:4.6541328E24)
            if (r14 != r15) goto L_0x099a
            if (r11 != 0) goto L_0x097f
            r4 = 1
        L_0x097d:
            r11 = 0
            goto L_0x0981
        L_0x097f:
            r4 = 0
            goto L_0x097d
        L_0x0981:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r11, r4)
            int r12 = r12 + 8
            r6.OooOoOO(r12)
            oOOO0O0O.o0Oo0OoO.BsUTWEAMAI r4 = oOOO0O0O.o0Oo0OoO.C4680BsUTWEAMAI.HISPj7KHQ7(r6)
            if (r43 != 0) goto L_0x0991
            float r9 = r4.eyd3OXAZgV
        L_0x0991:
            int r11 = r4.Wja3o2vx62
            java.lang.String r12 = "video/hevc"
            java.util.List r14 = r4.HISPj7KHQ7
            java.lang.String r4 = r4.DxDJysLV5r
            goto L_0x0956
        L_0x099a:
            r15 = 1685480259(0x64766343, float:1.8180206E22)
            if (r14 == r15) goto L_0x09a4
            r15 = 1685485123(0x64767643, float:1.8185683E22)
            if (r14 != r15) goto L_0x09bc
        L_0x09a4:
            r67 = r0
            r60 = r1
            r55 = r2
            r56 = r5
            r57 = r7
            r59 = r9
            r58 = r13
            r0 = 1702061171(0x65736473, float:7.183675E22)
            r1 = 0
            r5 = 3
            r9 = 16
            r13 = 6
            goto L_0x0beb
        L_0x09bc:
            r15 = 1987076931(0x76706343, float:1.21891066E33)
            if (r14 != r15) goto L_0x09e4
            if (r11 != 0) goto L_0x09c6
            r11 = 1
        L_0x09c4:
            r12 = 0
            goto L_0x09c8
        L_0x09c6:
            r11 = 0
            goto L_0x09c4
        L_0x09c8:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r12, r11)
            r15 = 1987063864(0x76703038, float:1.21789965E33)
            if (r2 != r15) goto L_0x09d3
            java.lang.String r11 = "video/x-vnd.on2.vp8"
            goto L_0x09d5
        L_0x09d3:
            java.lang.String r11 = "video/x-vnd.on2.vp9"
        L_0x09d5:
            r67 = r0
            r60 = r1
            r55 = r2
            r56 = r5
            r57 = r7
            r59 = r9
        L_0x09e1:
            r58 = r13
            goto L_0x0969
        L_0x09e4:
            r15 = 1635135811(0x61763143, float:2.8384055E20)
            if (r14 != r15) goto L_0x09f6
            if (r11 != 0) goto L_0x09ee
            r11 = 1
        L_0x09ec:
            r12 = 0
            goto L_0x09f0
        L_0x09ee:
            r11 = 0
            goto L_0x09ec
        L_0x09f0:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r12, r11)
            java.lang.String r11 = "video/av01"
            goto L_0x09d5
        L_0x09f6:
            r15 = 1668050025(0x636c6c69, float:4.3612434E21)
            r55 = 25
            if (r14 != r15) goto L_0x0a2d
            if (r32 != 0) goto L_0x0a09
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.allocate(r55)
            java.nio.ByteOrder r14 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r32 = r12.order(r14)
        L_0x0a09:
            r12 = r32
            r14 = 21
            r12.position(r14)
            short r14 = r6.OooOOO0()
            r12.putShort(r14)
            short r14 = r6.OooOOO0()
            r12.putShort(r14)
            r67 = r0
            r60 = r1
            r55 = r2
            r56 = r5
            r57 = r7
            r59 = r9
            r32 = r12
            goto L_0x09e1
        L_0x0a2d:
            r15 = 1835295606(0x6d646376, float:4.4176764E27)
            if (r14 != r15) goto L_0x0aa6
            if (r32 != 0) goto L_0x0a3e
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.allocate(r55)
            java.nio.ByteOrder r14 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r32 = r12.order(r14)
        L_0x0a3e:
            r12 = r32
            short r14 = r6.OooOOO0()
            short r15 = r6.OooOOO0()
            r55 = r2
            short r2 = r6.OooOOO0()
            r56 = r5
            short r5 = r6.OooOOO0()
            r57 = r7
            short r7 = r6.OooOOO0()
            r58 = r13
            short r13 = r6.OooOOO0()
            r59 = r9
            short r9 = r6.OooOOO0()
            r60 = r1
            short r1 = r6.OooOOO0()
            long r61 = r6.OooOOo()
            long r65 = r6.OooOOo()
            r67 = r0
            r0 = 1
            r12.position(r0)
            r12.putShort(r7)
            r12.putShort(r13)
            r12.putShort(r14)
            r12.putShort(r15)
            r12.putShort(r2)
            r12.putShort(r5)
            r12.putShort(r9)
            r12.putShort(r1)
            r0 = 10000(0x2710, double:4.9407E-320)
            long r13 = r61 / r0
            int r2 = (int) r13
            short r2 = (short) r2
            r12.putShort(r2)
            long r0 = r65 / r0
            int r0 = (int) r0
            short r0 = (short) r0
            r12.putShort(r0)
            r32 = r12
            goto L_0x0969
        L_0x0aa6:
            r67 = r0
            r60 = r1
            r55 = r2
            r56 = r5
            r57 = r7
            r59 = r9
            r58 = r13
            r0 = 1681012275(0x64323633, float:1.3149704E22)
            if (r14 != r0) goto L_0x0acc
            if (r11 != 0) goto L_0x0abe
            r0 = 1
        L_0x0abc:
            r1 = 0
            goto L_0x0ac0
        L_0x0abe:
            r0 = 0
            goto L_0x0abc
        L_0x0ac0:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r1, r0)
            r11 = r42
            r14 = r54
            r0 = 1702061171(0x65736473, float:7.183675E22)
            goto L_0x096f
        L_0x0acc:
            r0 = 1702061171(0x65736473, float:7.183675E22)
            r1 = 0
            if (r14 != r0) goto L_0x0af8
            if (r11 != 0) goto L_0x0ad6
            r2 = 1
            goto L_0x0ad7
        L_0x0ad6:
            r2 = 0
        L_0x0ad7:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0o(r1, r2)
            oOOO0O0O.o0OOoOOO.DxDJysLV5r r2 = HISPj7KHQ7(r12, r6)
            java.lang.String r5 = r2.mimeType
            byte[] r7 = r2.initializationData
            if (r7 == 0) goto L_0x0aed
            com.google.common.collect.ImmutableList r7 = com.google.common.collect.ImmutableList.of(r7)
            goto L_0x0aef
        L_0x0aed:
            r7 = r51
        L_0x0aef:
            r41 = r2
            r11 = r5
            r51 = r7
        L_0x0af4:
            r14 = r54
            goto L_0x096f
        L_0x0af8:
            r2 = 1885434736(0x70617370, float:2.7909473E29)
            if (r14 != r2) goto L_0x0b19
            int r12 = r12 + 8
            r6.OooOoOO(r12)
            int r2 = r6.OooOo00()
            int r5 = r6.OooOo00()
            float r2 = (float) r2
            float r5 = (float) r5
            float r2 = r2 / r5
            r59 = r2
            r14 = r54
            r5 = 3
            r9 = 16
            r13 = 6
            r43 = 1
            goto L_0x0bf6
        L_0x0b19:
            r2 = 1937126244(0x73763364, float:1.9506033E31)
            if (r14 != r2) goto L_0x0b44
            int r2 = r12 + 8
        L_0x0b20:
            int r5 = r2 - r12
            if (r5 >= r3) goto L_0x0b40
            r6.OooOoOO(r2)
            int r5 = r6.OooO00o()
            int r7 = r6.OooO00o()
            r9 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r7 != r9) goto L_0x0b3e
            byte[] r7 = r6.DxDJysLV5r()
            int r5 = r5 + r2
            byte[] r2 = java.util.Arrays.copyOfRange(r7, r2, r5)
            goto L_0x0b41
        L_0x0b3e:
            int r2 = r2 + r5
            goto L_0x0b20
        L_0x0b40:
            r2 = r1
        L_0x0b41:
            r58 = r2
            goto L_0x0af4
        L_0x0b44:
            r2 = 1936995172(0x73743364, float:1.9347576E31)
            if (r14 != r2) goto L_0x0b71
            int r2 = r6.OooOOOo()
            r5 = 3
            r6.OooOoo0(r5)
            if (r2 != 0) goto L_0x0b6d
            int r2 = r6.OooOOOo()
            if (r2 == 0) goto L_0x0b6b
            r7 = 1
            if (r2 == r7) goto L_0x0b68
            r7 = 2
            if (r2 == r7) goto L_0x0b65
            if (r2 == r5) goto L_0x0b62
            goto L_0x0b6d
        L_0x0b62:
            r54 = r5
            goto L_0x0b6d
        L_0x0b65:
            r54 = 2
            goto L_0x0b6d
        L_0x0b68:
            r54 = 1
            goto L_0x0b6d
        L_0x0b6b:
            r54 = 0
        L_0x0b6d:
            r14 = r54
            goto L_0x0970
        L_0x0b71:
            r5 = 3
            r2 = 1668246642(0x636f6c72, float:4.4165861E21)
            if (r14 != r2) goto L_0x0b9d
            int r2 = r6.OooO00o()
            r7 = 1852009592(0x6e636c78, float:1.7596057E28)
            if (r2 == r7) goto L_0x0ba1
            r7 = 1852009571(0x6e636c63, float:1.7596032E28)
            if (r2 != r7) goto L_0x0b86
            goto L_0x0ba1
        L_0x0b86:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Unsupported color type: "
            r7.<init>(r9)
            java.lang.String r2 = oOOO0O0O.o00OO0O.eyd3OXAZgV.Wja3o2vx62(r2)
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            java.lang.String r7 = "AtomParsers"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r7, r2)
        L_0x0b9d:
            r9 = 16
            r13 = 6
            goto L_0x0be8
        L_0x0ba1:
            int r2 = r6.OooOo0O()
            int r7 = r6.OooOo0O()
            r9 = 2
            r6.OooOoo0(r9)
            r9 = 19
            if (r3 != r9) goto L_0x0bbb
            int r9 = r6.OooOOOo()
            r9 = r9 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0bbb
            r9 = 1
            goto L_0x0bbc
        L_0x0bbb:
            r9 = 0
        L_0x0bbc:
            int r2 = oOOO0O0O.o0Oo0OoO.C4701Wja3o2vx62.HISPj7KHQ7(r2)
            if (r9 == 0) goto L_0x0bc5
            r9 = 1
            r12 = 1
            goto L_0x0bc7
        L_0x0bc5:
            r9 = 1
            r12 = 2
        L_0x0bc7:
            if (r7 == r9) goto L_0x0bde
            r9 = 16
            if (r7 == r9) goto L_0x0bdb
            r13 = 18
            r14 = 7
            if (r7 == r13) goto L_0x0bd9
            r13 = 6
            if (r7 == r13) goto L_0x0be1
            if (r7 == r14) goto L_0x0be1
            r14 = -1
            goto L_0x0be2
        L_0x0bd9:
            r13 = 6
            goto L_0x0be2
        L_0x0bdb:
            r13 = 6
            r14 = r13
            goto L_0x0be2
        L_0x0bde:
            r9 = 16
            r13 = 6
        L_0x0be1:
            r14 = r5
        L_0x0be2:
            r48 = r2
            r68 = r12
            r69 = r14
        L_0x0be8:
            r14 = r54
            goto L_0x0bf6
        L_0x0beb:
            oOOO0O0O.o00O0OoO.OooOOO0 r2 = oOOO0O0O.o00O0OoO.C2183OooOOO0.eyd3OXAZgV(r6)
            if (r2 == 0) goto L_0x0be8
            java.lang.String r4 = r2.o0000OO0
            java.lang.String r11 = "video/dolby-vision"
            goto L_0x0be8
        L_0x0bf6:
            int r10 = r10 + r3
            r3 = r51
            r15 = r53
            r2 = r55
            r5 = r56
            r7 = r57
            r13 = r58
            r9 = r59
            r1 = r60
            r0 = r67
            goto L_0x08f3
        L_0x0c0b:
            r67 = r0
            r60 = r1
            r51 = r3
            r56 = r5
            r57 = r7
            r59 = r9
            r58 = r13
            r54 = r14
            goto L_0x091c
        L_0x0c1d:
            if (r11 != 0) goto L_0x0c24
            r2 = r45
            r3 = -1
            goto L_0x0c98
        L_0x0c24:
            oOOO0O0O.o0OOo0O.OooOooo r0 = new oOOO0O0O.o0OOo0O.OooOooo
            r0.<init>()
            r0.Oooo00o(r8)
            r0.OoooOO0(r11)
            r0.OooOoO0(r4)
            r2 = r67
            r0.OoooOoO(r2)
            r2 = r60
            r0.Oooo00O(r2)
            r2 = r59
            r0.OoooO00(r2)
            r2 = r45
            r0.OoooO(r2)
            r3 = r58
            r0.OoooO0(r3)
            r14 = r54
            r0.OoooOOo(r14)
            r3 = r51
            r0.Oooo0O0(r3)
            r11 = r50
            r0.OooOoo(r11)
            r4 = r48
            r3 = -1
            r7 = r68
            r10 = r69
            if (r4 != r3) goto L_0x0c69
            if (r7 != r3) goto L_0x0c69
            if (r10 != r3) goto L_0x0c69
            if (r32 == 0) goto L_0x0c79
        L_0x0c69:
            oOOO0O0O.o0Oo0OoO.Wja3o2vx62 r11 = new oOOO0O0O.o0Oo0OoO.Wja3o2vx62
            if (r32 == 0) goto L_0x0c72
            byte[] r12 = r32.array()
            goto L_0x0c73
        L_0x0c72:
            r12 = r1
        L_0x0c73:
            r11.<init>(r4, r7, r10, r12)
            r0.OooOoO(r11)
        L_0x0c79:
            if (r41 == 0) goto L_0x0c91
            long r10 = r41.bitrate
            int r4 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r10)
            r0.OooOo0o(r4)
            long r10 = r41.peakBitrate
            int r4 = com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(r10)
            r0.Oooo(r4)
        L_0x0c91:
            oOOO0O0O.o0OOo0O.Oooo000 r4 = new oOOO0O0O.o0OOo0O.Oooo000
            r4.<init>(r0)
            r28 = r4
        L_0x0c98:
            r32 = r49
        L_0x0c9a:
            int r15 = r56 + r57
            r6.OooOoOO(r15)
            int r0 = r46 + 1
            r1 = r75
            r13 = r2
            r15 = r33
            r4 = r34
            r2 = r35
            r11 = r36
            r3 = r39
            r5 = r44
            r14 = r47
            r10 = r52
            r9 = r63
            r7 = r64
            goto L_0x0211
        L_0x0cba:
            r35 = r2
            r39 = r3
            r34 = r4
            r44 = r5
            r64 = r7
            r63 = r9
            r52 = r10
            r36 = r11
            r1 = 0
            if (r76 != 0) goto L_0x0d3f
            r0 = 1701082227(0x65647473, float:6.742798E22)
            r5 = r44
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r0 = r5.BsUTWEAMAI(r0)
            if (r0 == 0) goto L_0x0d41
            r2 = 1701606260(0x656c7374, float:6.9788014E22)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r0 = r0.R7N8DF4OVS(r2)
            if (r0 != 0) goto L_0x0ce3
            r0 = r1
            goto L_0x0d32
        L_0x0ce3:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r0.eyd3OXAZgV
            r2 = 8
            r0.OooOoOO(r2)
            int r2 = r0.OooO00o()
            int r2 = oOOO0O0O.o00OO0O.eyd3OXAZgV.DxDJysLV5r(r2)
            int r3 = r0.OooOo00()
            long[] r4 = new long[r3]
            long[] r6 = new long[r3]
            r11 = 0
        L_0x0cfb:
            if (r11 >= r3) goto L_0x0d2e
            r7 = 1
            if (r2 != r7) goto L_0x0d05
            long r8 = r0.OooOo0()
            goto L_0x0d09
        L_0x0d05:
            long r8 = r0.OooOOo()
        L_0x0d09:
            r4[r11] = r8
            if (r2 != r7) goto L_0x0d12
            long r8 = r0.OooOO0()
            goto L_0x0d17
        L_0x0d12:
            int r8 = r0.OooO00o()
            long r8 = (long) r8
        L_0x0d17:
            r6[r11] = r8
            short r8 = r0.OooOOO0()
            if (r8 != r7) goto L_0x0d26
            r8 = 2
            r0.OooOoo0(r8)
            int r11 = r11 + 1
            goto L_0x0cfb
        L_0x0d26:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported media rate."
            r0.<init>(r1)
            throw r0
        L_0x0d2e:
            android.util.Pair r0 = android.util.Pair.create(r4, r6)
        L_0x0d32:
            if (r0 == 0) goto L_0x0d41
            java.lang.Object r2 = r0.first
            long[] r2 = (long[]) r2
            java.lang.Object r0 = r0.second
            long[] r0 = (long[]) r0
            r29 = r2
            goto L_0x0d44
        L_0x0d3f:
            r5 = r44
        L_0x0d41:
            r0 = r1
            r29 = r0
        L_0x0d44:
            if (r28 != 0) goto L_0x0d48
            r13 = r1
            goto L_0x0d6d
        L_0x0d48:
            oOOO0O0O.o0OOoOOO.OooOOO0 r13 = new oOOO0O0O.o0OOoOOO.OooOOO0
            int r17 = r52.id
            r1 = r39
            java.lang.Object r1 = r1.first
            java.lang.Long r1 = (java.lang.Long) r1
            long r19 = r1.longValue()
            r16 = r13
            r18 = r63
            r21 = r36
            r23 = r25
            r25 = r28
            r26 = r30
            r27 = r64
            r28 = r32
            r30 = r0
            r16.<init>(r17, r18, r19, r21, r23, r25, r26, r27, r28, r29, r30)
        L_0x0d6d:
            r0 = r78
        L_0x0d6f:
            java.lang.Object r1 = r0.apply(r13)
            oOOO0O0O.o0OOoOOO.OooOOO0 r1 = (oOOO0O0O.o0OOoOOO.C4399OooOOO0) r1
            if (r1 != 0) goto L_0x0d7c
            r3 = r72
            r2 = r35
            goto L_0x0da5
        L_0x0d7c:
            r2 = 1835297121(0x6d646961, float:4.4181236E27)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r2 = r5.BsUTWEAMAI(r2)
            r2.getClass()
            r3 = 1835626086(0x6d696e66, float:4.515217E27)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r2 = r2.BsUTWEAMAI(r3)
            r2.getClass()
            r3 = 1937007212(0x7374626c, float:1.9362132E31)
            oOOO0O0O.o0OOoOOO.HISPj7KHQ7 r2 = r2.BsUTWEAMAI(r3)
            r2.getClass()
            r3 = r72
            oOOO0O0O.o0OOoOOO.OooOOOO r1 = DxDJysLV5r(r1, r2, r3)
            r2 = r35
            r2.add(r1)
        L_0x0da5:
            int r4 = r34 + 1
            r0 = r71
            r1 = r75
            goto L_0x000a
        L_0x0dad:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.BsUTWEAMAI(oOOO0O0O.o0OOoOOO.HISPj7KHQ7, oOOO0O0O.o0OOo0oO.OooOOOo, long, com.google.android.exoplayer2.drm.DrmInitData, boolean, boolean, oOOO0O0O.o0Ooo0oO.OooO0o):java.util.ArrayList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02cd  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x03be  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03fe  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0402  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0478  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x047a  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x047f  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0482  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0485  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0488  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x048c  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0490  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0493  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x049e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OOoOOO.C4400OooOOOO DxDJysLV5r(oOOO0O0O.o0OOoOOO.C4399OooOOO0 r41, oOOO0O0O.o0OOoOOO.C4385HISPj7KHQ7 r42, oOOO0O0O.o0OOo0oO.C4326OooOOOo r43) {
        /*
            r1 = r41
            r0 = r42
            r2 = r43
            r3 = 1937011578(0x7374737a, float:1.936741E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r3 = r0.R7N8DF4OVS(r3)
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r1.R7N8DF4OVS
            if (r3 == 0) goto L_0x0017
            oOOO0O0O.o0OOoOOO.R7N8DF4OVS r6 = new oOOO0O0O.o0OOoOOO.R7N8DF4OVS
            r6.<init>(r3, r4)
            goto L_0x0025
        L_0x0017:
            r3 = 1937013298(0x73747a32, float:1.9369489E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r3 = r0.R7N8DF4OVS(r3)
            if (r3 == 0) goto L_0x0558
            oOOO0O0O.o0OOoOOO.cWbN6pumKk r6 = new oOOO0O0O.o0OOoOOO.cWbN6pumKk
            r6.<init>(r3)
        L_0x0025:
            int r3 = r6.getSampleCount()
            r7 = 0
            if (r3 != 0) goto L_0x0040
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = new oOOO0O0O.o0OOoOOO.OooOOOO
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
        L_0x0040:
            r8 = 1937007471(0x7374636f, float:1.9362445E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r8 = r0.R7N8DF4OVS(r8)
            r9 = 1
            if (r8 != 0) goto L_0x0056
            r8 = 1668232756(0x636f3634, float:4.4126776E21)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r8 = r0.R7N8DF4OVS(r8)
            r8.getClass()
            r10 = r9
            goto L_0x0057
        L_0x0056:
            r10 = r7
        L_0x0057:
            r11 = 1937011555(0x73747363, float:1.9367382E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r11 = r0.R7N8DF4OVS(r11)
            r11.getClass()
            r12 = 1937011827(0x73747473, float:1.9367711E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r12 = r0.R7N8DF4OVS(r12)
            r12.getClass()
            r13 = 1937011571(0x73747373, float:1.9367401E31)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r13 = r0.R7N8DF4OVS(r13)
            if (r13 == 0) goto L_0x0077
            oOOO0O0O.o0Oo0Oo.OooOoo0 r13 = r13.eyd3OXAZgV
            goto L_0x0078
        L_0x0077:
            r13 = 0
        L_0x0078:
            r14 = 1668576371(0x63747473, float:4.5093966E21)
            oOOO0O0O.o0OOoOOO.Wja3o2vx62 r0 = r0.R7N8DF4OVS(r14)
            if (r0 == 0) goto L_0x0084
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r0.eyd3OXAZgV
            goto L_0x0085
        L_0x0084:
            r0 = 0
        L_0x0085:
            oOOO0O0O.o0OOoOOO.eyd3OXAZgV r14 = new oOOO0O0O.o0OOoOOO.eyd3OXAZgV
            oOOO0O0O.o0Oo0Oo.OooOoo0 r11 = r11.eyd3OXAZgV
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r8.eyd3OXAZgV
            r14.<init>(r11, r8, r10)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r12.eyd3OXAZgV
            r10 = 12
            r8.OooOoOO(r10)
            int r11 = r8.OooOo00()
            int r11 = r11 - r9
            int r12 = r8.OooOo00()
            int r15 = r8.OooOo00()
            if (r0 == 0) goto L_0x00ac
            r0.OooOoOO(r10)
            int r16 = r0.OooOo00()
            goto L_0x00ae
        L_0x00ac:
            r16 = r7
        L_0x00ae:
            r5 = -1
            if (r13 == 0) goto L_0x00c5
            r13.OooOoOO(r10)
            int r10 = r13.OooOo00()
            if (r10 <= 0) goto L_0x00c1
            int r17 = r13.OooOo00()
            int r17 = r17 + -1
            goto L_0x00c8
        L_0x00c1:
            r17 = r5
            r13 = 0
            goto L_0x00c8
        L_0x00c5:
            r17 = r5
            r10 = r7
        L_0x00c8:
            int r7 = r6.HISPj7KHQ7()
            java.lang.String r9 = r4.o0000oO0
            if (r7 == r5) goto L_0x00f2
            java.lang.String r5 = "audio/raw"
            boolean r5 = r5.equals(r9)
            if (r5 != 0) goto L_0x00e8
            java.lang.String r5 = "audio/g711-mlaw"
            boolean r5 = r5.equals(r9)
            if (r5 != 0) goto L_0x00e8
            java.lang.String r5 = "audio/g711-alaw"
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L_0x00f2
        L_0x00e8:
            if (r11 != 0) goto L_0x00f2
            if (r16 != 0) goto L_0x00f2
            if (r10 != 0) goto L_0x00f2
            r42 = r10
            r5 = 1
            goto L_0x00f5
        L_0x00f2:
            r42 = r10
            r5 = 0
        L_0x00f5:
            if (r5 == 0) goto L_0x018d
            int r0 = r14.HISPj7KHQ7
            long[] r5 = new long[r0]
            int[] r6 = new int[r0]
        L_0x00fd:
            boolean r8 = r14.HISPj7KHQ7()
            if (r8 == 0) goto L_0x010e
            int r8 = r14.Wja3o2vx62
            long r11 = r14.DxDJysLV5r
            r5[r8] = r11
            int r11 = r14.eyd3OXAZgV
            r6[r8] = r11
            goto L_0x00fd
        L_0x010e:
            long r11 = (long) r15
            r8 = 8192(0x2000, float:1.14794E-41)
            int r8 = r8 / r7
            r13 = 0
            r14 = 0
        L_0x0114:
            if (r13 >= r0) goto L_0x0120
            r15 = r6[r13]
            int r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r15, r8)
            int r14 = r14 + r15
            int r13 = r13 + 1
            goto L_0x0114
        L_0x0120:
            long[] r13 = new long[r14]
            int[] r15 = new int[r14]
            long[] r9 = new long[r14]
            int[] r10 = new int[r14]
            r2 = 0
            r14 = 0
            r16 = 0
            r17 = 0
        L_0x012e:
            if (r14 >= r0) goto L_0x017e
            r22 = r6[r14]
            r23 = r5[r14]
            r39 = r17
            r17 = r0
            r0 = r16
            r16 = r39
            r40 = r22
            r22 = r5
            r5 = r40
        L_0x0142:
            if (r5 <= 0) goto L_0x016d
            int r25 = java.lang.Math.min(r8, r5)
            r13[r16] = r23
            r42 = r6
            int r6 = r7 * r25
            r15[r16] = r6
            int r0 = java.lang.Math.max(r0, r6)
            r26 = r7
            long r6 = (long) r2
            long r6 = r6 * r11
            r9[r16] = r6
            r6 = 1
            r10[r16] = r6
            r6 = r15[r16]
            long r6 = (long) r6
            long r23 = r23 + r6
            int r2 = r2 + r25
            int r5 = r5 - r25
            int r16 = r16 + 1
            r6 = r42
            r7 = r26
            goto L_0x0142
        L_0x016d:
            r42 = r6
            r26 = r7
            int r14 = r14 + 1
            r5 = r22
            r39 = r16
            r16 = r0
            r0 = r17
            r17 = r39
            goto L_0x012e
        L_0x017e:
            long r5 = (long) r2
            long r11 = r11 * r5
            r0 = r3
            r22 = r4
            r5 = r9
            r6 = r10
            r2 = r13
            r3 = r15
            r4 = r16
            r15 = r1
            r13 = r11
            goto L_0x02e2
        L_0x018d:
            long[] r2 = new long[r3]
            int[] r5 = new int[r3]
            long[] r7 = new long[r3]
            int[] r9 = new int[r3]
            r10 = r42
            r22 = r4
            r23 = r8
            r42 = r11
            r4 = r17
            r1 = 0
            r8 = 0
            r17 = 0
            r24 = 0
            r27 = 0
            r28 = 0
            r29 = 0
        L_0x01ab:
            java.lang.String r11 = "AtomParsers"
            if (r1 >= r3) goto L_0x0261
            r26 = 1
        L_0x01b1:
            if (r17 != 0) goto L_0x01ca
            boolean r26 = r14.HISPj7KHQ7()
            if (r26 == 0) goto L_0x01ca
            r31 = r3
            r32 = r4
            long r3 = r14.DxDJysLV5r
            r29 = r3
            int r3 = r14.eyd3OXAZgV
            r17 = r3
            r3 = r31
            r4 = r32
            goto L_0x01b1
        L_0x01ca:
            r31 = r3
            r32 = r4
            if (r26 != 0) goto L_0x01ec
            java.lang.String r3 = "Unexpected end of chunk data"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r11, r3)
            long[] r2 = java.util.Arrays.copyOf(r2, r1)
            int[] r5 = java.util.Arrays.copyOf(r5, r1)
            long[] r7 = java.util.Arrays.copyOf(r7, r1)
            int[] r9 = java.util.Arrays.copyOf(r9, r1)
            r3 = r1
            r1 = r17
        L_0x01e8:
            r4 = r27
            goto L_0x026c
        L_0x01ec:
            if (r0 == 0) goto L_0x01ff
        L_0x01ee:
            if (r28 != 0) goto L_0x01fd
            if (r16 <= 0) goto L_0x01fd
            int r28 = r0.OooOo00()
            int r27 = r0.OooO00o()
            int r16 = r16 + -1
            goto L_0x01ee
        L_0x01fd:
            int r28 = r28 + -1
        L_0x01ff:
            r3 = r27
            r2[r1] = r29
            int r4 = r6.readNextSampleSize()
            r5[r1] = r4
            if (r4 <= r8) goto L_0x020c
            r8 = r4
        L_0x020c:
            r26 = r5
            long r4 = (long) r3
            long r4 = r24 + r4
            r7[r1] = r4
            if (r13 != 0) goto L_0x0217
            r4 = 1
            goto L_0x0218
        L_0x0217:
            r4 = 0
        L_0x0218:
            r9[r1] = r4
            r4 = r32
            if (r1 != r4) goto L_0x022d
            r5 = 1
            r9[r1] = r5
            int r10 = r10 + -1
            if (r10 <= 0) goto L_0x022d
            r13.getClass()
            int r4 = r13.OooOo00()
            int r4 = r4 - r5
        L_0x022d:
            r5 = r2
            r11 = r3
            long r2 = (long) r15
            long r24 = r24 + r2
            int r12 = r12 + -1
            if (r12 != 0) goto L_0x0244
            if (r42 <= 0) goto L_0x0244
            int r2 = r23.OooOo00()
            int r3 = r23.OooO00o()
            int r12 = r42 + -1
            r15 = r3
            goto L_0x0247
        L_0x0244:
            r2 = r12
            r12 = r42
        L_0x0247:
            r3 = r26[r1]
            r42 = r2
            long r2 = (long) r3
            long r29 = r29 + r2
            int r17 = r17 + -1
            int r1 = r1 + 1
            r2 = r5
            r27 = r11
            r5 = r26
            r3 = r31
            r39 = r12
            r12 = r42
            r42 = r39
            goto L_0x01ab
        L_0x0261:
            r31 = r3
            r26 = r5
            r5 = r2
            r1 = r17
            r5 = r26
            goto L_0x01e8
        L_0x026c:
            long r13 = (long) r4
            long r13 = r24 + r13
            if (r0 == 0) goto L_0x0281
        L_0x0271:
            if (r16 <= 0) goto L_0x0281
            int r4 = r0.OooOo00()
            if (r4 == 0) goto L_0x027b
            r0 = 0
            goto L_0x0282
        L_0x027b:
            r0.OooO00o()
            int r16 = r16 + -1
            goto L_0x0271
        L_0x0281:
            r0 = 1
        L_0x0282:
            if (r10 != 0) goto L_0x029a
            if (r12 != 0) goto L_0x029a
            if (r1 != 0) goto L_0x029a
            if (r42 != 0) goto L_0x029a
            r4 = r28
            if (r4 != 0) goto L_0x029c
            if (r0 != 0) goto L_0x0291
            goto L_0x029c
        L_0x0291:
            r15 = r41
            r16 = r2
            r17 = r3
            r23 = r5
            goto L_0x02d9
        L_0x029a:
            r4 = r28
        L_0x029c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r15 = "Inconsistent stbl box for track "
            r6.<init>(r15)
            r15 = r41
            r16 = r2
            int r2 = r15.HISPj7KHQ7
            r17 = r3
            java.lang.String r3 = ": remainingSynchronizationSamples "
            r23 = r5
            java.lang.String r5 = ", remainingSamplesAtTimestampDelta "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r6, r2, r3, r10, r5)
            java.lang.String r2 = ", remainingSamplesInChunk "
            java.lang.String r3 = ", remainingTimestampDeltaChanges "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r6, r12, r2, r1, r3)
            r12 = r42
            r6.append(r12)
            java.lang.String r1 = ", remainingSamplesAtTimestampOffset "
            r6.append(r1)
            r6.append(r4)
            if (r0 != 0) goto L_0x02cd
            java.lang.String r0 = ", ctts invalid"
            goto L_0x02cf
        L_0x02cd:
            java.lang.String r0 = ""
        L_0x02cf:
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r11, r0)
        L_0x02d9:
            r5 = r7
            r4 = r8
            r6 = r9
            r2 = r16
            r0 = r17
            r3 = r23
        L_0x02e2:
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = r15.eyd3OXAZgV
            r7 = r13
            long r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r7, r9, r11)
            long r9 = r15.eyd3OXAZgV
            long[] r1 = r15.SJowARcXwM
            if (r1 != 0) goto L_0x02fe
            oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO(r5, r9)
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = new oOOO0O0O.o0OOoOOO.OooOOOO
            r0 = r9
            r1 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x02fe:
            int r7 = r1.length
            int r8 = r15.Wja3o2vx62
            long[] r11 = r15.OyIbF7L6XB
            r12 = 1
            if (r7 != r12) goto L_0x03b1
            if (r8 != r12) goto L_0x03b1
            int r7 = r5.length
            r12 = 2
            if (r7 < r12) goto L_0x03b1
            r11.getClass()
            r7 = 0
            r16 = r11[r7]
            r23 = r1[r7]
            r12 = r8
            long r7 = r15.eyd3OXAZgV
            r29 = r11
            r30 = r12
            long r11 = r15.DxDJysLV5r
            r25 = r7
            r27 = r11
            long r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r23, r25, r27)
            long r7 = r16 + r7
            int r11 = r5.length
            r12 = 1
            int r11 = r11 - r12
            r12 = 4
            r23 = r0
            r0 = 0
            int r24 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r12, r0, r11)
            r42 = r6
            int r6 = r5.length
            int r6 = r6 - r12
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r6, r0, r11)
            r11 = r5[r0]
            int r0 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r0 > 0) goto L_0x0352
            r24 = r5[r24]
            int r0 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r0 >= 0) goto L_0x0352
            r24 = r5[r6]
            int r0 = (r24 > r7 ? 1 : (r24 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x0352
            int r0 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r0 > 0) goto L_0x0352
            r0 = 1
            goto L_0x0353
        L_0x0352:
            r0 = 0
        L_0x0353:
            if (r0 == 0) goto L_0x03ae
            long r31 = r13 - r7
            long r33 = r16 - r11
            r0 = r22
            int r6 = r0.o000O0
            long r6 = (long) r6
            long r11 = r15.eyd3OXAZgV
            r35 = r6
            r37 = r11
            long r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r33, r35, r37)
            int r0 = r0.o000O0
            long r11 = (long) r0
            r16 = r13
            long r13 = r15.eyd3OXAZgV
            r33 = r11
            r35 = r13
            long r11 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r31, r33, r35)
            r13 = 0
            int r0 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x0381
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x03ba
        L_0x0381:
            r13 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r0 > 0) goto L_0x03ba
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 > 0) goto L_0x03ba
            int r0 = (int) r6
            r6 = r43
            r6.HISPj7KHQ7 = r0
            int r0 = (int) r11
            r6.Wja3o2vx62 = r0
            oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO(r5, r9)
            r0 = 0
            r6 = r1[r0]
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r15.DxDJysLV5r
            long r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r6, r8, r10)
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = new oOOO0O0O.o0OOoOOO.OooOOOO
            r0 = r9
            r1 = r41
            r6 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x03ae:
            r16 = r13
            goto L_0x03ba
        L_0x03b1:
            r23 = r0
            r42 = r6
            r30 = r8
            r29 = r11
            goto L_0x03ae
        L_0x03ba:
            int r0 = r1.length
            r6 = 1
            if (r0 != r6) goto L_0x03fe
            r6 = 0
            r7 = r1[r6]
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x03fa
            r29.getClass()
            r0 = r29[r6]
            r7 = r6
        L_0x03cd:
            int r6 = r5.length
            if (r7 >= r6) goto L_0x03e4
            r8 = r5[r7]
            long r18 = r8 - r0
            r20 = 1000000(0xf4240, double:4.940656E-318)
            long r8 = r15.eyd3OXAZgV
            r22 = r8
            long r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r18, r20, r22)
            r5[r7] = r8
            int r7 = r7 + 1
            goto L_0x03cd
        L_0x03e4:
            long r8 = r16 - r0
            r10 = 1000000(0xf4240, double:4.940656E-318)
            long r12 = r15.eyd3OXAZgV
            long r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r8, r10, r12)
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = new oOOO0O0O.o0OOoOOO.OooOOOO
            r0 = r9
            r1 = r41
            r6 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x03fa:
            r7 = r30
            r0 = 1
            goto L_0x0400
        L_0x03fe:
            r6 = 0
            goto L_0x03fa
        L_0x0400:
            if (r7 != r0) goto L_0x0404
            r0 = 1
            goto L_0x0405
        L_0x0404:
            r0 = r6
        L_0x0405:
            int r7 = r1.length
            int[] r7 = new int[r7]
            int r8 = r1.length
            int[] r8 = new int[r8]
            r29.getClass()
            r9 = r6
            r10 = r9
            r11 = r10
            r12 = r11
        L_0x0412:
            int r13 = r1.length
            if (r9 >= r13) goto L_0x046d
            r13 = r29[r9]
            r16 = -1
            int r16 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r16 == 0) goto L_0x045c
            r30 = r1[r9]
            r16 = r7
            long r6 = r15.eyd3OXAZgV
            r17 = r3
            r22 = r4
            long r3 = r15.DxDJysLV5r
            r32 = r6
            r34 = r3
            long r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r30, r32, r34)
            r6 = 1
            int r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.R7N8DF4OVS(r5, r13, r6)
            r16[r9] = r7
            long r13 = r13 + r3
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62(r5, r13, r0)
            r8[r9] = r3
        L_0x043f:
            r3 = r16[r9]
            r4 = r8[r9]
            if (r3 >= r4) goto L_0x044f
            r7 = r42[r3]
            r7 = r7 & r6
            if (r7 != 0) goto L_0x044f
            int r3 = r3 + 1
            r16[r9] = r3
            goto L_0x043f
        L_0x044f:
            int r7 = r4 - r3
            int r7 = r7 + r11
            if (r12 == r3) goto L_0x0456
            r3 = r6
            goto L_0x0457
        L_0x0456:
            r3 = 0
        L_0x0457:
            r3 = r3 | r10
            r10 = r3
            r12 = r4
            r11 = r7
            goto L_0x0463
        L_0x045c:
            r17 = r3
            r22 = r4
            r16 = r7
            r6 = 1
        L_0x0463:
            int r9 = r9 + 1
            r7 = r16
            r3 = r17
            r4 = r22
            r6 = 0
            goto L_0x0412
        L_0x046d:
            r17 = r3
            r22 = r4
            r16 = r7
            r3 = r23
            r6 = 1
            if (r11 == r3) goto L_0x047a
            r9 = r6
            goto L_0x047b
        L_0x047a:
            r9 = 0
        L_0x047b:
            r0 = r10 | r9
            if (r0 == 0) goto L_0x0482
            long[] r3 = new long[r11]
            goto L_0x0483
        L_0x0482:
            r3 = r2
        L_0x0483:
            if (r0 == 0) goto L_0x0488
            int[] r4 = new int[r11]
            goto L_0x048a
        L_0x0488:
            r4 = r17
        L_0x048a:
            if (r0 == 0) goto L_0x048e
            r22 = 0
        L_0x048e:
            if (r0 == 0) goto L_0x0493
            int[] r6 = new int[r11]
            goto L_0x0495
        L_0x0493:
            r6 = r42
        L_0x0495:
            long[] r7 = new long[r11]
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x049b:
            int r13 = r1.length
            if (r9 >= r13) goto L_0x0531
            r13 = r29[r9]
            r18 = r1
            r1 = r16[r9]
            r19 = r7
            r7 = r8[r9]
            if (r0 == 0) goto L_0x04c0
            r30 = r8
            int r8 = r7 - r1
            java.lang.System.arraycopy(r2, r1, r3, r10, r8)
            r31 = r2
            r2 = r17
            java.lang.System.arraycopy(r2, r1, r4, r10, r8)
            r17 = r3
            r3 = r42
            java.lang.System.arraycopy(r3, r1, r6, r10, r8)
            goto L_0x04ca
        L_0x04c0:
            r31 = r2
            r30 = r8
            r2 = r17
            r17 = r3
            r3 = r42
        L_0x04ca:
            r8 = r22
        L_0x04cc:
            if (r1 >= r7) goto L_0x0511
            r25 = 1000000(0xf4240, double:4.940656E-318)
            r32 = r6
            r42 = r7
            long r6 = r15.DxDJysLV5r
            r23 = r11
            r27 = r6
            long r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r23, r25, r27)
            r22 = r5[r1]
            r24 = r11
            long r11 = r22 - r13
            r26 = r13
            r13 = 0
            long r33 = java.lang.Math.max(r13, r11)
            r35 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = r15.eyd3OXAZgV
            r37 = r11
            long r11 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r33, r35, r37)
            long r6 = r6 + r11
            r19[r10] = r6
            if (r0 == 0) goto L_0x0504
            r6 = r4[r10]
            if (r6 <= r8) goto L_0x0504
            r6 = r2[r1]
            r8 = r6
        L_0x0504:
            int r10 = r10 + 1
            int r1 = r1 + 1
            r7 = r42
            r11 = r24
            r13 = r26
            r6 = r32
            goto L_0x04cc
        L_0x0511:
            r32 = r6
            r24 = r11
            r13 = 0
            r6 = r18[r9]
            long r11 = r24 + r6
            int r9 = r9 + 1
            r42 = r3
            r22 = r8
            r3 = r17
            r1 = r18
            r7 = r19
            r8 = r30
            r6 = r32
            r17 = r2
            r2 = r31
            goto L_0x049b
        L_0x0531:
            r17 = r3
            r32 = r6
            r19 = r7
            r24 = r11
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r15.DxDJysLV5r
            r23 = r24
            r25 = r0
            r27 = r2
            long r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoO0(r23, r25, r27)
            oOOO0O0O.o0OOoOOO.OooOOOO r9 = new oOOO0O0O.o0OOoOOO.OooOOOO
            r0 = r9
            r1 = r41
            r2 = r17
            r3 = r4
            r4 = r22
            r5 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x0558:
            java.lang.String r0 = "Track has no sample table size information"
            r1 = 0
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4401OyIbF7L6XB.DxDJysLV5r(oOOO0O0O.o0OOoOOO.OooOOO0, oOOO0O0O.o0OOoOOO.HISPj7KHQ7, oOOO0O0O.o0OOo0oO.OooOOOo):oOOO0O0O.o0OOoOOO.OooOOOO");
    }

    public static C4384DxDJysLV5r HISPj7KHQ7(int i, C4643OooOoo0 oooOoo0) {
        oooOoo0.OooOoOO(i + 12);
        oooOoo0.OooOoo0(1);
        Wja3o2vx62(oooOoo0);
        oooOoo0.OooOoo0(2);
        int OooOOOo = oooOoo0.OooOOOo();
        if ((OooOOOo & 128) != 0) {
            oooOoo0.OooOoo0(2);
        }
        if ((OooOOOo & 64) != 0) {
            oooOoo0.OooOoo0(oooOoo0.OooOOOo());
        }
        if ((OooOOOo & 32) != 0) {
            oooOoo0.OooOoo0(2);
        }
        oooOoo0.OooOoo0(1);
        Wja3o2vx62(oooOoo0);
        String eyd3OXAZgV = OooOo00.eyd3OXAZgV(oooOoo0.OooOOOo());
        if (MimeTypes.AUDIO_MPEG.equals(eyd3OXAZgV) || MimeTypes.AUDIO_DTS.equals(eyd3OXAZgV) || MimeTypes.AUDIO_DTS_HD.equals(eyd3OXAZgV)) {
            return new C4384DxDJysLV5r(eyd3OXAZgV, (byte[]) null, -1, -1);
        }
        oooOoo0.OooOoo0(4);
        long OooOOo = oooOoo0.OooOOo();
        long OooOOo2 = oooOoo0.OooOOo();
        oooOoo0.OooOoo0(1);
        int Wja3o2vx62 = Wja3o2vx62(oooOoo0);
        byte[] bArr = new byte[Wja3o2vx62];
        oooOoo0.OyIbF7L6XB(bArr, 0, Wja3o2vx62);
        return new C4384DxDJysLV5r(eyd3OXAZgV, bArr, OooOOo2 > 0 ? OooOOo2 : -1, OooOOo > 0 ? OooOOo : -1);
    }

    public static int Wja3o2vx62(C4643OooOoo0 oooOoo0) {
        int OooOOOo = oooOoo0.OooOOOo();
        int i = OooOOOo & 127;
        while ((OooOOOo & 128) == 128) {
            OooOOOo = oooOoo0.OooOOOo();
            i = (i << 7) | (OooOOOo & 127);
        }
        return i;
    }

    public static Pair eyd3OXAZgV(C4643OooOoo0 oooOoo0, int i, int i2) {
        Pair pair;
        Integer num;
        C4398OooOOO oooOOO;
        int i3;
        int i4;
        byte[] bArr;
        C4643OooOoo0 oooOoo02 = oooOoo0;
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        while (BsUTWEAMAI - i < i2) {
            oooOoo02.OooOoOO(BsUTWEAMAI);
            int OooO00o = oooOoo0.OooO00o();
            boolean z = false;
            C6887OooO0oo.OooOO0o("childAtomSize must be positive", OooO00o > 0);
            if (oooOoo0.OooO00o() == 1936289382) {
                int i5 = BsUTWEAMAI + 8;
                int i6 = 0;
                int i7 = -1;
                String str = null;
                Integer num2 = null;
                while (i5 - BsUTWEAMAI < OooO00o) {
                    oooOoo02.OooOoOO(i5);
                    int OooO00o2 = oooOoo0.OooO00o();
                    int OooO00o3 = oooOoo0.OooO00o();
                    if (OooO00o3 == 1718775137) {
                        num2 = Integer.valueOf(oooOoo0.OooO00o());
                    } else if (OooO00o3 == 1935894637) {
                        oooOoo02.OooOoo0(4);
                        str = oooOoo02.OooOOO(4, C5391OyIbF7L6XB.eyd3OXAZgV);
                    } else if (OooO00o3 == 1935894633) {
                        i7 = i5;
                        i6 = OooO00o2;
                    }
                    i5 += OooO00o2;
                }
                if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
                    C6887OooO0oo.OooOO0o("frma atom is mandatory", num2 != null);
                    C6887OooO0oo.OooOO0o("schi atom is mandatory", i7 != -1);
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = num2;
                            oooOOO = null;
                            break;
                        }
                        oooOoo02.OooOoOO(i8);
                        int OooO00o4 = oooOoo0.OooO00o();
                        if (oooOoo0.OooO00o() == 1952804451) {
                            int DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(oooOoo0.OooO00o());
                            oooOoo02.OooOoo0(1);
                            if (DxDJysLV5r == 0) {
                                oooOoo02.OooOoo0(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int OooOOOo = oooOoo0.OooOOOo();
                                i4 = OooOOOo & 15;
                                i3 = (OooOOOo & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z2 = oooOoo0.OooOOOo() == 1;
                            int OooOOOo2 = oooOoo0.OooOOOo();
                            byte[] bArr2 = new byte[16];
                            oooOoo02.OyIbF7L6XB(bArr2, 0, 16);
                            if (!z2 || OooOOOo2 != 0) {
                                bArr = null;
                            } else {
                                int OooOOOo3 = oooOoo0.OooOOOo();
                                byte[] bArr3 = new byte[OooOOOo3];
                                oooOoo02.OyIbF7L6XB(bArr3, 0, OooOOOo3);
                                bArr = bArr3;
                            }
                            num = num2;
                            oooOOO = new C4398OooOOO(z2, str, OooOOOo2, bArr2, i3, i4, bArr);
                        } else {
                            Integer num3 = num2;
                            i8 += OooO00o4;
                        }
                    }
                    if (oooOOO != null) {
                        z = true;
                    }
                    C6887OooO0oo.OooOO0o("tenc atom is mandatory", z);
                    int i9 = C4650Oooo0o0.HISPj7KHQ7;
                    pair = Pair.create(num, oooOOO);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            BsUTWEAMAI += OooO00o;
        }
        return null;
    }
}
