package androidx.compose.material;

import androidx.compose.foundation.eyd3OXAZgV;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00Ooo.C2559OooOOo0;
import oOOO0O0O.o00Ooo.C2562OooOo0;
import oOOO0O0O.o00Ooo.C2570OooOoo0;
import oOOO0O0O.o00Ooo.C2602Ooooooo;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOO.C3551cWbN6pumKk;

/* renamed from: androidx.compose.material.OoooO0  reason: case insensitive filesystem */
public abstract class C0332OoooO0 {
    private static final C0866Oooo00o AnimationSpec = new C0866Oooo00o(100, (C0842OooO0oo) null, 6);
    private static final float DefaultSwitchPadding = ((float) 2);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float SwitchHeight;
    private static final float SwitchWidth;
    private static final float ThumbDefaultElevation = ((float) 1);
    private static final float ThumbDiameter;
    private static final float ThumbPathLength;
    private static final float ThumbPressedElevation = ((float) 6);
    private static final float ThumbRippleRadius = ((float) 24);
    private static final float TrackStrokeWidth = ((float) 14);
    private static final float TrackWidth;

    static {
        float f = (float) 34;
        TrackWidth = f;
        float f2 = (float) 20;
        ThumbDiameter = f2;
        SwitchWidth = f;
        SwitchHeight = f2;
        ThumbPathLength = f - f2;
    }

    public static final float DxDJysLV5r() {
        return TrackWidth;
    }

    /* JADX WARNING: Removed duplicated region for block: B:131:0x03f4  */
    /* JADX WARNING: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(boolean r35, kotlin.jvm.functions.Function1 r36, oOOO0O0O.o000000o.OooO0O0 r37, boolean r38, oOOO0O0O.OooooOO.C0933OooO0OO r39, oOOO0O0O.o00Ooo.C2602Ooooooo r40, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r41, int r42, int r43) {
        /*
            r7 = r36
            r8 = r42
            r15 = r41
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            r0 = 25866825(0x18ab249, float:5.094902E-38)
            r15.o0ooOOo(r0)
            r0 = r43 & 1
            if (r0 == 0) goto L_0x0017
            r0 = r8 | 6
            r14 = r35
            goto L_0x0029
        L_0x0017:
            r0 = r8 & 14
            r14 = r35
            if (r0 != 0) goto L_0x0028
            boolean r0 = r15.OooO0oo(r14)
            if (r0 == 0) goto L_0x0025
            r0 = 4
            goto L_0x0026
        L_0x0025:
            r0 = 2
        L_0x0026:
            r0 = r0 | r8
            goto L_0x0029
        L_0x0028:
            r0 = r8
        L_0x0029:
            r1 = r43 & 2
            if (r1 == 0) goto L_0x0030
            r0 = r0 | 48
            goto L_0x0040
        L_0x0030:
            r1 = r8 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L_0x0040
            boolean r1 = r15.OooO0oO(r7)
            if (r1 == 0) goto L_0x003d
            r1 = 32
            goto L_0x003f
        L_0x003d:
            r1 = 16
        L_0x003f:
            r0 = r0 | r1
        L_0x0040:
            r1 = r43 & 4
            if (r1 == 0) goto L_0x0049
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0046:
            r2 = r37
            goto L_0x005b
        L_0x0049:
            r2 = r8 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x0046
            r2 = r37
            boolean r3 = r15.OooO0oO(r2)
            if (r3 == 0) goto L_0x0058
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x005a
        L_0x0058:
            r3 = 128(0x80, float:1.794E-43)
        L_0x005a:
            r0 = r0 | r3
        L_0x005b:
            r3 = r43 & 8
            if (r3 == 0) goto L_0x0064
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x0061:
            r4 = r38
            goto L_0x0076
        L_0x0064:
            r4 = r8 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x0061
            r4 = r38
            boolean r5 = r15.OooO0oo(r4)
            if (r5 == 0) goto L_0x0073
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0075
        L_0x0073:
            r5 = 1024(0x400, float:1.435E-42)
        L_0x0075:
            r0 = r0 | r5
        L_0x0076:
            r5 = r43 & 16
            if (r5 == 0) goto L_0x007f
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x007c:
            r6 = r39
            goto L_0x0093
        L_0x007f:
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r8
            if (r6 != 0) goto L_0x007c
            r6 = r39
            boolean r9 = r15.OooO0oO(r6)
            if (r9 == 0) goto L_0x0090
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0092
        L_0x0090:
            r9 = 8192(0x2000, float:1.14794E-41)
        L_0x0092:
            r0 = r0 | r9
        L_0x0093:
            r9 = 458752(0x70000, float:6.42848E-40)
            r10 = r8 & r9
            if (r10 != 0) goto L_0x00ae
            r10 = r43 & 32
            if (r10 != 0) goto L_0x00a8
            r10 = r40
            boolean r11 = r15.OooO0oO(r10)
            if (r11 == 0) goto L_0x00aa
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00ac
        L_0x00a8:
            r10 = r40
        L_0x00aa:
            r11 = 65536(0x10000, float:9.18355E-41)
        L_0x00ac:
            r0 = r0 | r11
            goto L_0x00b0
        L_0x00ae:
            r10 = r40
        L_0x00b0:
            r11 = 374491(0x5b6db, float:5.24774E-40)
            r11 = r11 & r0
            r12 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r12) goto L_0x00c9
            boolean r11 = r15.OoooO0()
            if (r11 != 0) goto L_0x00c0
            goto L_0x00c9
        L_0x00c0:
            r15.o0OoOo0()
            r3 = r2
            r5 = r6
            r6 = r10
            r2 = r15
            goto L_0x03ed
        L_0x00c9:
            r15.o00O0O()
            r11 = r8 & 1
            oOOO0O0O.o000000o.OyIbF7L6XB r12 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r13 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r16 = -458753(0xfffffffffff8ffff, float:NaN)
            r9 = 0
            if (r11 == 0) goto L_0x00f5
            boolean r11 = r15.Oooo0oO()
            if (r11 == 0) goto L_0x00e0
            goto L_0x00f5
        L_0x00e0:
            r15.o0OoOo0()
            r1 = r43 & 32
            if (r1 == 0) goto L_0x00e9
            r0 = r0 & r16
        L_0x00e9:
            r9 = r0
            r8 = r2
            r17 = r4
            r29 = r6
            r30 = r10
            r34 = r12
            goto L_0x0200
        L_0x00f5:
            if (r1 == 0) goto L_0x00f8
            r2 = r12
        L_0x00f8:
            if (r3 == 0) goto L_0x00fb
            r4 = 1
        L_0x00fb:
            if (r5 == 0) goto L_0x0114
            r15.o0ooOO0(r13)
            java.lang.Object r1 = r15.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x010e
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r15)
        L_0x010e:
            r15.OooOo(r9)
            oOOO0O0O.OooooOO.OooO0OO r1 = (oOOO0O0O.OooooOO.C0933OooO0OO) r1
            goto L_0x0115
        L_0x0114:
            r1 = r6
        L_0x0115:
            r3 = r43 & 32
            if (r3 == 0) goto L_0x01ef
            r3 = -1032127534(0xffffffffc27afbd2, float:-62.74592)
            r15.o0ooOO0(r3)
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r5 = r3.OooO0O0()
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r10 = r3.OooO0OO()
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r13 = r3.cWbN6pumKk()
            float r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r15)
            r37 = r10
            long r9 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r3)
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            r39 = r1
            r11 = r2
            long r1 = r3.OooO0OO()
            long r26 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r9, r1)
            float r1 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r15)
            long r1 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r1)
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r9 = r3.OooO0OO()
            long r1 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r1, r9)
            float r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r15)
            r9 = r37
            r37 = r4
            long r3 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r9, r3)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r15.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            r38 = r11
            r34 = r12
            long r11 = r8.OooO0OO()
            long r30 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r3, r11)
            float r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r15)
            long r3 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r13, r3)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r15.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            long r11 = r8.OooO0OO()
            long r3 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r3, r11)
            oOOO0O0O.o00Ooo.OooOo0 r8 = new oOOO0O0O.o00Ooo.OooOo0
            r17 = r8
            r11 = 1057635697(0x3f0a3d71, float:0.54)
            long r20 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r11)
            r12 = 1052938076(0x3ec28f5c, float:0.38)
            long r24 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r13, r12)
            long r28 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r1, r11)
            long r32 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r3, r12)
            r18 = r5
            r22 = r9
            r17.<init>(r18, r20, r22, r24, r26, r28, r30, r32)
            r1 = 0
            r15.OooOo(r1)
            r0 = r0 & r16
            r17 = r37
            r29 = r39
            r9 = r0
            r30 = r8
            r8 = r38
            goto L_0x0200
        L_0x01ef:
            r39 = r1
            r38 = r2
            r37 = r4
            r34 = r12
            r17 = r37
            r8 = r38
            r29 = r39
            r9 = r0
            r30 = r10
        L_0x0200:
            r15.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r0 = r15.OooOOOO(r0)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r0 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r0
            float r1 = ThumbPathLength
            float r10 = r0.Oooo(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r35)
            if (r7 != 0) goto L_0x021c
            androidx.compose.material.SwitchKt$Switch$swipeableState$1 r1 = androidx.compose.material.SwitchKt$Switch$swipeableState$1.INSTANCE
            goto L_0x021d
        L_0x021c:
            r1 = r7
        L_0x021d:
            oOOO0O0O.Ooooo00.Oooo00o r2 = AnimationSpec
            java.lang.String r3 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            r3 = 1156387078(0x44ed1106, float:1896.532)
            r15.o0ooOO0(r3)
            r3 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r15.o0ooOO0(r3)
            java.lang.Object r3 = r15.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x0244
            androidx.compose.material.OoooO00 r3 = new androidx.compose.material.OoooO00
            androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$swipeableState$1$1 r4 = androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$swipeableState$1$1.INSTANCE
            r3.<init>(r0, r2, r4)
            r15.o000000(r3)
        L_0x0244:
            r2 = 0
            r15.OooOo(r2)
            r11 = r3
            androidx.compose.material.OoooO00 r11 = (androidx.compose.material.C0333OoooO00) r11
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r15.o0ooOO0(r2)
            java.lang.Object r2 = r15.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r3) goto L_0x0266
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            oOOO0O0O.o00oO0o.Oooo00o r3 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r2, r3)
            r15.o000000(r2)
        L_0x0266:
            r3 = 0
            r15.OooOo(r3)
            oOOO0O0O.o00oO0o.Oooo0oO r2 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r2
            java.lang.Object r3 = r2.getValue()
            androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$1 r4 = new androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$1
            r12 = 0
            r4.<init>(r0, r11, r12)
            oOOO0O0O.o00oO0o.C3017OooOo.DxDJysLV5r(r0, r3, r4, r15)
            java.lang.Object r3 = r11.OooO0Oo()
            androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$2 r4 = new androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$2
            r4.<init>(r0, r11, r1, r2)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r3, r4, r15)
            r0 = 0
            r15.OooOo(r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r0 = r15.OooOOOO(r0)
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 != r1) goto L_0x0298
            r23 = 1
            goto L_0x029a
        L_0x0298:
            r23 = 0
        L_0x029a:
            if (r7 == 0) goto L_0x02b5
            int r0 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Switch
            oOOO0O0O.o0000o0.BsUTWEAMAI r5 = new oOOO0O0O.o0000o0.BsUTWEAMAI
            r5.<init>(r0)
            r3 = 0
            r0 = r34
            r1 = r35
            r2 = r29
            r4 = r17
            r6 = r36
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.selection.HISPj7KHQ7.eyd3OXAZgV(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x02b7
        L_0x02b5:
            r0 = r34
        L_0x02b7:
            if (r7 == 0) goto L_0x02be
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r34)
            goto L_0x02c0
        L_0x02be:
            r1 = r34
        L_0x02c0:
            oOOO0O0O.o000000o.OooO0O0 r1 = r8.OoooO0O(r1)
            oOOO0O0O.o000000o.OooO0O0 r18 = r1.OoooO0O(r0)
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r10)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3}
            java.util.Map r20 = kotlin.collections.HISPj7KHQ7.SJowARcXwM(r0)
            androidx.compose.foundation.gestures.Orientation r21 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r17 == 0) goto L_0x02f0
            if (r7 == 0) goto L_0x02f0
            r22 = 1
            goto L_0x02f2
        L_0x02f0:
            r22 = 0
        L_0x02f2:
            androidx.compose.material.SwitchKt$Switch$2 r25 = androidx.compose.material.SwitchKt$Switch$2.INSTANCE
            r26 = 0
            r27 = 0
            r28 = 256(0x100, float:3.59E-43)
            r19 = r11
            r24 = r29
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.material.DxDJysLV5r.OooO0oo(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            oOOO0O0O.o000000o.DxDJysLV5r r1 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.OooO0oo(r0, r1)
            float r1 = DefaultSwitchPadding
            oOOO0O0O.o000000o.OooO0O0 r0 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0oO(r0, r1)
            float r1 = SwitchWidth
            float r2 = SwitchHeight
            boolean r3 = androidx.compose.ui.platform.C0348OooO0Oo.eyd3OXAZgV()
            if (r3 == 0) goto L_0x0322
            androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1 r3 = new androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1
            r3.<init>(r1, r2)
        L_0x031f:
            r24 = r3
            goto L_0x0327
        L_0x0322:
            kotlin.jvm.functions.Function1 r3 = androidx.compose.ui.platform.C0348OooO0Oo.HISPj7KHQ7()
            goto L_0x031f
        L_0x0327:
            androidx.compose.foundation.layout.OooOO0 r3 = new androidx.compose.foundation.layout.OooOO0
            r23 = 0
            r18 = r3
            r19 = r1
            r20 = r2
            r21 = r1
            r22 = r2
            r18.<init>(r19, r20, r21, r22, r23, r24)
            oOOO0O0O.o000000o.OooO0O0 r0 = r0.OoooO0O(r3)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r3 = 0
            oOOO0O0O.o0000OO.OooOOO0 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOO(r15, r1, r3, r15, r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r15.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r3 = r15.OooOOOO(r3)
            androidx.compose.ui.unit.LayoutDirection r3 = (androidx.compose.ui.unit.LayoutDirection) r3
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r4 = r15.OooOOOO(r4)
            oOOO0O0O.o0000Oo0.o00O0O r4 = (oOOO0O0O.o0000Oo0.o00O0O) r4
            androidx.compose.ui.node.HISPj7KHQ7 r5 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r5.getClass()
            kotlin.jvm.functions.Function0 r5 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r0 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r0)
            oOOO0O0O.o00oO0o.DxDJysLV5r r6 = r15.Oooo00O()
            boolean r6 = r6 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r6 == 0) goto L_0x0406
            r15.o0OOO0o()
            boolean r6 = r15.Oooo()
            if (r6 == 0) goto L_0x0387
            r15.OooOOOo(r5)
            goto L_0x038a
        L_0x0387:
            r15.o00000()
        L_0x038a:
            kotlin.jvm.functions.Function2 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r15, r15, r1, r15, r2)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r3, r1, r15)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r1, r15)
            r15.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r15)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r3 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r3, r0, r1, r15, r2)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r15.o0ooOO0(r0)
            oOOO0O0O.OooooOo.OooO0o r0 = oOOO0O0O.OooooOo.C0952OooO0o.HISPj7KHQ7
            r1 = 1571176015(0x5da63e4f, float:1.49738737E18)
            r15.o0ooOO0(r1)
            oOOO0O0O.o00oO0o.Oooo0oO r13 = r11.OooO0oo()
            int r1 = r9 << 3
            r2 = r1 & 112(0x70, float:1.57E-43)
            r4 = 6
            r2 = r2 | r4
            int r5 = r9 >> 3
            r5 = r5 & 896(0x380, float:1.256E-42)
            r2 = r2 | r5
            int r4 = r9 >> 6
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r4
            r16 = r2 | r1
            r1 = r3
            r9 = r0
            r10 = r35
            r11 = r17
            r12 = r30
            r0 = 1
            r14 = r29
            r2 = r15
            Wja3o2vx62(r9, r10, r11, r12, r13, r14, r15, r16)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r2, r1, r1, r1, r0)
            r2.OooOo(r1)
            r2.OooOo(r1)
            r3 = r8
            r4 = r17
            r5 = r29
            r6 = r30
        L_0x03ed:
            androidx.compose.runtime.OooO0Oo r9 = r2.OooOoo0()
            if (r9 != 0) goto L_0x03f4
            goto L_0x0405
        L_0x03f4:
            androidx.compose.material.SwitchKt$Switch$4 r10 = new androidx.compose.material.SwitchKt$Switch$4
            r0 = r10
            r1 = r35
            r2 = r36
            r7 = r42
            r8 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.OooOoO0(r10)
        L_0x0405:
            return
        L_0x0406:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0332OoooO0.HISPj7KHQ7(boolean, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.OooooOO.OooO0OO, oOOO0O0O.o00Ooo.Ooooooo, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final void Wja3o2vx62(C0953OooO0o0 oooO0o0, boolean z, boolean z2, C2602Ooooooo ooooooo, o00000O o00000o, C0932OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OyIbF7L6XB oyIbF7L6XB;
        int i3;
        long OooO0oo;
        C0953OooO0o0 oooO0o02 = oooO0o0;
        boolean z3 = z;
        boolean z4 = z2;
        C2602Ooooooo ooooooo2 = ooooooo;
        o00000O o00000o2 = o00000o;
        C0932OooO0O0 oooO0O02 = oooO0O0;
        int i4 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1834839253);
        if ((i4 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0o02) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i4 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oo(z3) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oo(z4) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(ooooooo2) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(o00000o2) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooO0O02) ? 131072 : 65536;
        }
        if ((i2 & 374491) != 74898 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new androidx.compose.runtime.snapshots.DxDJysLV5r();
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            androidx.compose.runtime.snapshots.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.snapshots.DxDJysLV5r) OooooOo;
            dxDJysLV5r.o0ooOO0(511388516);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(oooO0O02) | dxDJysLV5r.OooO0oO(dxDJysLV5r2);
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new SwitchKt$SwitchImpl$1$1(oooO0O02, dxDJysLV5r2, (C9872eyd3OXAZgV<? super SwitchKt$SwitchImpl$1$1>) null);
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooOo(false);
            C3017OooOo.BsUTWEAMAI(oooO0O02, (Function2) OooooOo2, dxDJysLV5r);
            float f = dxDJysLV5r2.isEmpty() ^ true ? ThumbPressedElevation : ThumbDefaultElevation;
            C2562OooOo0 oooOo0 = (C2562OooOo0) ooooooo2;
            C3036Oooo0oO Wja3o2vx62 = oooOo0.Wja3o2vx62(z4, z3, dxDJysLV5r);
            OyIbF7L6XB oyIbF7L6XB2 = OyIbF7L6XB.o0000OO0;
            OooO0O0 BsUTWEAMAI = OooO.BsUTWEAMAI(oooO0o02.HISPj7KHQ7(oyIbF7L6XB2, C1079HISPj7KHQ7.BsUTWEAMAI()));
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(Wja3o2vx62);
            Object OooooOo3 = dxDJysLV5r.OooooOo();
            if (OooO0oO2 || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo3 = new SwitchKt$SwitchImpl$2$1(Wja3o2vx62);
                dxDJysLV5r.o000000(OooooOo3);
            }
            dxDJysLV5r.OooOo(false);
            eyd3OXAZgV.HISPj7KHQ7(BsUTWEAMAI, (Function1) OooooOo3, dxDJysLV5r, 0);
            C3036Oooo0oO HISPj7KHQ72 = oooOo0.HISPj7KHQ7(z4, z3, dxDJysLV5r);
            C2570OooOoo0 oooOoo0 = (C2570OooOoo0) dxDJysLV5r.OooOOOO(C0310OooOOo0.Wja3o2vx62());
            float BsUTWEAMAI2 = ((C1482DxDJysLV5r) dxDJysLV5r.OooOOOO(C0310OooOOo0.HISPj7KHQ7())).BsUTWEAMAI() + f;
            dxDJysLV5r.o0ooOO0(-539245361);
            float f2 = f;
            if (!OooOO0O.OooO00o(((OooOO0O) HISPj7KHQ72.getValue()).OooO0oo(), ((C2552OooOO0O) dxDJysLV5r.OooOOOO(OooO0OO.eyd3OXAZgV())).OooO0OO()) || oooOoo0 == null) {
                oyIbF7L6XB = oyIbF7L6XB2;
                i3 = 1157296644;
                OooO0oo = ((OooOO0O) HISPj7KHQ72.getValue()).OooO0oo();
            } else {
                i3 = 1157296644;
                oyIbF7L6XB = oyIbF7L6XB2;
                OooO0oo = ((C2559OooOOo0) oooOoo0).HISPj7KHQ7(((OooOO0O) HISPj7KHQ72.getValue()).OooO0oo(), BsUTWEAMAI2, dxDJysLV5r, 0);
            }
            long j = OooO0oo;
            dxDJysLV5r.OooOo(false);
            OooO0O0 HISPj7KHQ73 = oooO0o02.HISPj7KHQ7(oyIbF7L6XB, C1079HISPj7KHQ7.SJowARcXwM());
            dxDJysLV5r.o0ooOO0(i3);
            boolean OooO0oO3 = dxDJysLV5r.OooO0oO(o00000o2);
            Object OooooOo4 = dxDJysLV5r.OooooOo();
            if (OooO0oO3 || OooooOo4 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo4 = new SwitchKt$SwitchImpl$3$1(o00000o2);
                dxDJysLV5r.o000000(OooooOo4);
            }
            dxDJysLV5r.OooOo(false);
            C9591OooOO0o.DxDJysLV5r(C4651Wja3o2vx62.OooO0OO(HISPj7KHQ7.DxDJysLV5r(OooO.OyIbF7L6XB(androidx.compose.foundation.OyIbF7L6XB.Wja3o2vx62(C8275HISPj7KHQ7.Oooo0oo(HISPj7KHQ73, (Function1) OooooOo4), oooO0O02, oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(false, ThumbRippleRadius, 0, dxDJysLV5r, 54, 4)), ThumbDiameter), f2, C3551cWbN6pumKk.Wja3o2vx62()), j, C3551cWbN6pumKk.Wja3o2vx62()), dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SwitchKt$SwitchImpl$4(oooO0o0, z, z2, ooooooo, o00000o, oooO0O0, i));
        }
    }

    public static final float eyd3OXAZgV() {
        return TrackStrokeWidth;
    }
}
