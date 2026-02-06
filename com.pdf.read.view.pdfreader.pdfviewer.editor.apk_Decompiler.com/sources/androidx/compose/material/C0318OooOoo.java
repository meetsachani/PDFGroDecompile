package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Ooooo00.C0837OooO0OO;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2588OoooOO0;

/* renamed from: androidx.compose.material.OooOoo  reason: case insensitive filesystem */
public abstract class C0318OooOoo {
    private static final float BaseRotationAngle = 286.0f;
    /* access modifiers changed from: private */
    public static final C0837OooO0OO CircularEasing = new C0837OooO0OO(0.4f, 0.2f);
    private static final float CircularIndicatorDiameter = ((float) 40);
    private static final int FirstLineHeadDelay = 0;
    private static final int FirstLineHeadDuration = 750;
    /* access modifiers changed from: private */
    public static final C0837OooO0OO FirstLineHeadEasing = new C0837OooO0OO(0.2f, 0.8f);
    private static final int FirstLineTailDelay = 333;
    private static final int FirstLineTailDuration = 850;
    /* access modifiers changed from: private */
    public static final C0837OooO0OO FirstLineTailEasing = new C0837OooO0OO(0.4f, 1.0f);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int HeadAndTailAnimationDuration = 666;
    private static final int HeadAndTailDelayDuration = 666;
    private static final float JumpRotationAngle = 290.0f;
    private static final int LinearAnimationDuration = 1800;
    private static final float LinearIndicatorHeight = C2588OoooOO0.HISPj7KHQ7();
    private static final float LinearIndicatorWidth = ((float) PsExtractor.VIDEO_STREAM_MASK);
    private static final float RotationAngleOffset = 216.0f;
    private static final int RotationDuration = 1332;
    private static final int RotationsPerCycle = 5;
    private static final int SecondLineHeadDelay = 1000;
    private static final int SecondLineHeadDuration = 567;
    /* access modifiers changed from: private */
    public static final C0837OooO0OO SecondLineHeadEasing = new C0837OooO0OO(0.0f, 0.65f);
    private static final int SecondLineTailDelay = 1267;
    private static final int SecondLineTailDuration = 533;
    /* access modifiers changed from: private */
    public static final C0837OooO0OO SecondLineTailEasing = new C0837OooO0OO(0.1f, 0.45f);
    private static final float StartAngleOffset = -90.0f;

    public static final void BsUTWEAMAI(C1286SJowARcXwM sJowARcXwM, float f, float f2, float f3, long j, C1283OooO0Oo oooO0Oo) {
        OooO0O0(sJowARcXwM, (((f2 / (CircularIndicatorDiameter / ((float) 2))) * 57.29578f) / 2.0f) + f, Math.max(f3, 0.1f), j, oooO0Oo);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1} */
    /* JADX WARNING: type inference failed for: r11v5 */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0106, code lost:
        if (r11 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x0108;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void DxDJysLV5r(float r14, oOOO0O0O.o000000o.OooO0O0 r15, long r16, long r18, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r20, int r21, int r22) {
        /*
            r1 = r14
            r7 = r21
            r0 = r20
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r2 = -850309746(0xffffffffcd514d8e, float:-2.19470048E8)
            r0.o0ooOOo(r2)
            r2 = r22 & 1
            if (r2 == 0) goto L_0x0014
            r2 = r7 | 6
            goto L_0x0024
        L_0x0014:
            r2 = r7 & 14
            if (r2 != 0) goto L_0x0023
            boolean r2 = r0.OooO0Oo(r14)
            if (r2 == 0) goto L_0x0020
            r2 = 4
            goto L_0x0021
        L_0x0020:
            r2 = 2
        L_0x0021:
            r2 = r2 | r7
            goto L_0x0024
        L_0x0023:
            r2 = r7
        L_0x0024:
            r3 = r22 & 2
            if (r3 == 0) goto L_0x002c
            r2 = r2 | 48
        L_0x002a:
            r4 = r15
            goto L_0x003d
        L_0x002c:
            r4 = r7 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x002a
            r4 = r15
            boolean r5 = r0.OooO0oO(r15)
            if (r5 == 0) goto L_0x003a
            r5 = 32
            goto L_0x003c
        L_0x003a:
            r5 = 16
        L_0x003c:
            r2 = r2 | r5
        L_0x003d:
            r5 = r7 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x0056
            r5 = r22 & 4
            if (r5 != 0) goto L_0x0050
            r5 = r16
            boolean r8 = r0.OooO0o(r5)
            if (r8 == 0) goto L_0x0052
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x0054
        L_0x0050:
            r5 = r16
        L_0x0052:
            r8 = 128(0x80, float:1.794E-43)
        L_0x0054:
            r2 = r2 | r8
            goto L_0x0058
        L_0x0056:
            r5 = r16
        L_0x0058:
            r8 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L_0x0071
            r8 = r22 & 8
            if (r8 != 0) goto L_0x006b
            r8 = r18
            boolean r10 = r0.OooO0o(r8)
            if (r10 == 0) goto L_0x006d
            r10 = 2048(0x800, float:2.87E-42)
            goto L_0x006f
        L_0x006b:
            r8 = r18
        L_0x006d:
            r10 = 1024(0x400, float:1.435E-42)
        L_0x006f:
            r2 = r2 | r10
            goto L_0x0073
        L_0x0071:
            r8 = r18
        L_0x0073:
            r2 = r2 & 5851(0x16db, float:8.199E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r2 != r10) goto L_0x0088
            boolean r2 = r0.OoooO0()
            if (r2 != 0) goto L_0x0080
            goto L_0x0088
        L_0x0080:
            r0.o0OoOo0()
            r2 = r4
            r3 = r5
        L_0x0085:
            r5 = r8
            goto L_0x0121
        L_0x0088:
            r0.o00O0O()
            r2 = r7 & 1
            if (r2 == 0) goto L_0x009c
            boolean r2 = r0.Oooo0oO()
            if (r2 == 0) goto L_0x0096
            goto L_0x009c
        L_0x0096:
            r0.o0OoOo0()
            r2 = r4
            r3 = r5
            goto L_0x00c2
        L_0x009c:
            if (r3 == 0) goto L_0x00a1
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x00a2
        L_0x00a1:
            r2 = r4
        L_0x00a2:
            r3 = r22 & 4
            if (r3 == 0) goto L_0x00b5
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r0.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r3 = r3.SJowARcXwM()
            goto L_0x00b6
        L_0x00b5:
            r3 = r5
        L_0x00b6:
            r5 = r22 & 8
            if (r5 == 0) goto L_0x00c2
            r5 = 1047904911(0x3e75c28f, float:0.24)
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r3, r5)
            r8 = r5
        L_0x00c2:
            r0.OooOoO0()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r5 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r6 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r6, r10)
            r6 = 0
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.foundation.eyd3OXAZgV.OooO0O0(r2, r14, r5, r6)
            float r10 = LinearIndicatorWidth
            float r11 = LinearIndicatorHeight
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.foundation.layout.OooO.OooO0OO(r5, r10, r11)
            oOOO0O0O.o00000Oo.OooOO0O r10 = new oOOO0O0O.o00000Oo.OooOO0O
            r10.<init>(r8)
            java.lang.Float r11 = java.lang.Float.valueOf(r14)
            oOOO0O0O.o00000Oo.OooOO0O r12 = new oOOO0O0O.o00000Oo.OooOO0O
            r12.<init>(r3)
            r13 = 1618982084(0x607fb4c4, float:7.370227E19)
            r0.o0ooOO0(r13)
            boolean r10 = r0.OooO0oO(r10)
            boolean r11 = r0.OooO0oO(r11)
            r10 = r10 | r11
            boolean r11 = r0.OooO0oO(r12)
            r10 = r10 | r11
            java.lang.Object r11 = r0.OooooOo()
            if (r10 != 0) goto L_0x0108
            java.lang.Object r10 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r10) goto L_0x0117
        L_0x0108:
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1 r11 = new androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$1$1
            r15 = r11
            r16 = r8
            r18 = r14
            r19 = r3
            r15.<init>(r16, r18, r19)
            r0.o000000(r11)
        L_0x0117:
            r0.OooOo(r6)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r5, r11, r0, r6)
            goto L_0x0085
        L_0x0121:
            androidx.compose.runtime.OooO0Oo r9 = r0.OooOoo0()
            if (r9 != 0) goto L_0x0128
            goto L_0x0136
        L_0x0128:
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$2 r10 = new androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$2
            r0 = r10
            r1 = r14
            r7 = r21
            r8 = r22
            r0.<init>(r1, r2, r3, r5, r7, r8)
            r9.OooOoO0(r10)
        L_0x0136:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0318OooOoo.DxDJysLV5r(float, oOOO0O0O.o000000o.OooO0O0, long, long, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(float r16, float r17, int r18, int r19, long r20, oOOO0O0O.o000000o.OooO0O0 r22, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r23) {
        /*
            r1 = r16
            r6 = r18
            r0 = r23
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r2 = -409649739(0xffffffffe7953db5, float:-1.4095418E24)
            r0.o0ooOOo(r2)
            r2 = r19 & 1
            if (r2 == 0) goto L_0x0015
            r2 = r6 | 6
            goto L_0x0025
        L_0x0015:
            r2 = r6 & 14
            if (r2 != 0) goto L_0x0024
            boolean r2 = r0.OooO0Oo(r1)
            if (r2 == 0) goto L_0x0021
            r2 = 4
            goto L_0x0022
        L_0x0021:
            r2 = 2
        L_0x0022:
            r2 = r2 | r6
            goto L_0x0025
        L_0x0024:
            r2 = r6
        L_0x0025:
            r3 = r19 & 2
            if (r3 == 0) goto L_0x002e
            r2 = r2 | 48
        L_0x002b:
            r4 = r22
            goto L_0x0040
        L_0x002e:
            r4 = r6 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x002b
            r4 = r22
            boolean r5 = r0.OooO0oO(r4)
            if (r5 == 0) goto L_0x003d
            r5 = 32
            goto L_0x003f
        L_0x003d:
            r5 = 16
        L_0x003f:
            r2 = r2 | r5
        L_0x0040:
            r5 = r6 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x0057
            r5 = r19 & 4
            r7 = r20
            if (r5 != 0) goto L_0x0053
            boolean r5 = r0.OooO0o(r7)
            if (r5 == 0) goto L_0x0053
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x0055
        L_0x0053:
            r5 = 128(0x80, float:1.794E-43)
        L_0x0055:
            r2 = r2 | r5
            goto L_0x0059
        L_0x0057:
            r7 = r20
        L_0x0059:
            r5 = r19 & 8
            if (r5 == 0) goto L_0x0062
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L_0x005f:
            r9 = r17
            goto L_0x0074
        L_0x0062:
            r9 = r6 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x005f
            r9 = r17
            boolean r10 = r0.OooO0Oo(r9)
            if (r10 == 0) goto L_0x0071
            r10 = 2048(0x800, float:2.87E-42)
            goto L_0x0073
        L_0x0071:
            r10 = 1024(0x400, float:1.435E-42)
        L_0x0073:
            r2 = r2 | r10
        L_0x0074:
            r2 = r2 & 5851(0x16db, float:8.199E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r2 != r10) goto L_0x0089
            boolean r2 = r0.OoooO0()
            if (r2 != 0) goto L_0x0081
            goto L_0x0089
        L_0x0081:
            r0.o0OoOo0()
            r2 = r4
            r3 = r7
        L_0x0086:
            r5 = r9
            goto L_0x00f9
        L_0x0089:
            r0.o00O0O()
            r2 = r6 & 1
            if (r2 == 0) goto L_0x009d
            boolean r2 = r0.Oooo0oO()
            if (r2 == 0) goto L_0x0097
            goto L_0x009d
        L_0x0097:
            r0.o0OoOo0()
            r2 = r4
            r3 = r7
            goto L_0x00be
        L_0x009d:
            if (r3 == 0) goto L_0x00a2
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x00a3
        L_0x00a2:
            r2 = r4
        L_0x00a3:
            r3 = r19 & 4
            if (r3 == 0) goto L_0x00b6
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r0.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r3 = r3.SJowARcXwM()
            goto L_0x00b7
        L_0x00b6:
            r3 = r7
        L_0x00b7:
            if (r5 == 0) goto L_0x00be
            float r5 = oOOO0O0O.o00Ooo.C2588OoooOO0.HISPj7KHQ7()
            r9 = r5
        L_0x00be:
            r0.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r5 = r0.OooOOOO(r5)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r5 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r5
            oOOO0O0O.o0000Ooo.OooO0Oo r7 = new oOOO0O0O.o0000Ooo.OooO0Oo
            float r13 = r5.Oooo(r9)
            int r11 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Butt
            r14 = 0
            r12 = 0
            r15 = 26
            r10 = r7
            r10.<init>(r11, r12, r13, r14, r15)
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r5 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r8 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r8, r10)
            r8 = 0
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.foundation.eyd3OXAZgV.OooO0O0(r2, r1, r5, r8)
            float r10 = CircularIndicatorDiameter
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.foundation.layout.OooO.OooO0O0(r5, r10)
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1 r10 = new androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$1
            r10.<init>(r1, r3, r7)
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r5, r10, r0, r8)
            goto L_0x0086
        L_0x00f9:
            androidx.compose.runtime.OooO0Oo r8 = r0.OooOoo0()
            if (r8 != 0) goto L_0x0100
            goto L_0x010f
        L_0x0100:
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2 r9 = new androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$2
            r0 = r9
            r1 = r16
            r6 = r18
            r7 = r19
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r8.OooOoO0(r9)
        L_0x010f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0318OooOoo.HISPj7KHQ7(float, float, int, int, long, oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk):void");
    }

    public static final void OooO0O0(C1286SJowARcXwM sJowARcXwM, float f, float f2, long j, C1283OooO0Oo oooO0Oo) {
        float f3 = (float) 2;
        float BsUTWEAMAI = oooO0Oo.BsUTWEAMAI() / f3;
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()) - (f3 * BsUTWEAMAI);
        C1286SJowARcXwM.OooOooO(sJowARcXwM, j, f, f2, Wja3o2vx62.BsUTWEAMAI(BsUTWEAMAI, BsUTWEAMAI), HISPj7KHQ7.SJowARcXwM(cWbN6pumKk, cWbN6pumKk), oooO0Oo, 832);
    }

    public static final void OooO0OO(C1286SJowARcXwM sJowARcXwM, float f, float f2, long j, float f3) {
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM());
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM()) / ((float) 2);
        boolean z = sJowARcXwM.getLayoutDirection() == LayoutDirection.Ltr;
        C1286SJowARcXwM.OoooOo0(sJowARcXwM, j, Wja3o2vx62.BsUTWEAMAI((z ? f : 1.0f - f2) * cWbN6pumKk, BsUTWEAMAI), Wja3o2vx62.BsUTWEAMAI((z ? f2 : 1.0f - f) * cWbN6pumKk, BsUTWEAMAI), f3, 0, 496);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(float r18, int r19, int r20, long r21, oOOO0O0O.o000000o.OooO0O0 r23, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r24) {
        /*
            r5 = r19
            r0 = r24
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = -392089979(0xffffffffe8a12e85, float:-6.089273E24)
            r0.o0ooOOo(r1)
            r1 = r20 & 1
            r2 = 2
            if (r1 == 0) goto L_0x0017
            r3 = r5 | 6
            r4 = r3
            r3 = r23
            goto L_0x002b
        L_0x0017:
            r3 = r5 & 14
            if (r3 != 0) goto L_0x0028
            r3 = r23
            boolean r4 = r0.OooO0oO(r3)
            if (r4 == 0) goto L_0x0025
            r4 = 4
            goto L_0x0026
        L_0x0025:
            r4 = r2
        L_0x0026:
            r4 = r4 | r5
            goto L_0x002b
        L_0x0028:
            r3 = r23
            r4 = r5
        L_0x002b:
            r6 = r5 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto L_0x0044
            r6 = r20 & 2
            if (r6 != 0) goto L_0x003e
            r6 = r21
            boolean r8 = r0.OooO0o(r6)
            if (r8 == 0) goto L_0x0040
            r8 = 32
            goto L_0x0042
        L_0x003e:
            r6 = r21
        L_0x0040:
            r8 = 16
        L_0x0042:
            r4 = r4 | r8
            goto L_0x0046
        L_0x0044:
            r6 = r21
        L_0x0046:
            r8 = r20 & 4
            if (r8 == 0) goto L_0x004f
            r4 = r4 | 384(0x180, float:5.38E-43)
        L_0x004c:
            r9 = r18
            goto L_0x0061
        L_0x004f:
            r9 = r5 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x004c
            r9 = r18
            boolean r10 = r0.OooO0Oo(r9)
            if (r10 == 0) goto L_0x005e
            r10 = 256(0x100, float:3.59E-43)
            goto L_0x0060
        L_0x005e:
            r10 = 128(0x80, float:1.794E-43)
        L_0x0060:
            r4 = r4 | r10
        L_0x0061:
            r4 = r4 & 731(0x2db, float:1.024E-42)
            r10 = 146(0x92, float:2.05E-43)
            if (r4 != r10) goto L_0x0076
            boolean r4 = r0.OoooO0()
            if (r4 != 0) goto L_0x006e
            goto L_0x0076
        L_0x006e:
            r0.o0OoOo0()
            r1 = r3
            r2 = r6
            r4 = r9
            goto L_0x0153
        L_0x0076:
            r0.o00O0O()
            r4 = r5 & 1
            if (r4 == 0) goto L_0x008c
            boolean r4 = r0.Oooo0oO()
            if (r4 == 0) goto L_0x0084
            goto L_0x008c
        L_0x0084:
            r0.o0OoOo0()
            r16 = r3
            r3 = r6
        L_0x008a:
            r1 = r9
            goto L_0x00b3
        L_0x008c:
            if (r1 == 0) goto L_0x0091
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0092
        L_0x0091:
            r1 = r3
        L_0x0092:
            r3 = r20 & 2
            if (r3 == 0) goto L_0x00a5
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r0.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r3 = r3.SJowARcXwM()
            goto L_0x00a6
        L_0x00a5:
            r3 = r6
        L_0x00a6:
            if (r8 == 0) goto L_0x00b0
            float r6 = oOOO0O0O.o00Ooo.C2588OoooOO0.HISPj7KHQ7()
            r16 = r1
            r1 = r6
            goto L_0x00b3
        L_0x00b0:
            r16 = r1
            goto L_0x008a
        L_0x00b3:
            r0.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r6 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r6 = r0.OooOOOO(r6)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r6 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r6
            oOOO0O0O.o0000Ooo.OooO0Oo r13 = new oOOO0O0O.o0000Ooo.OooO0Oo
            float r10 = r6.Oooo(r1)
            int r8 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Square
            r11 = 0
            r9 = 0
            r12 = 26
            r7 = r13
            r7.<init>(r8, r9, r10, r11, r12)
            androidx.compose.animation.core.DxDJysLV5r r12 = androidx.compose.animation.core.BsUTWEAMAI.OooO0OO(r0)
            r15 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r15)
            r6 = 5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            oOOO0O0O.Ooooo00.Oooo0 r9 = androidx.compose.animation.core.SJowARcXwM.eyd3OXAZgV()
            r6 = 6660(0x1a04, float:9.333E-42)
            oOOO0O0O.Ooooo00.OooO0oo r10 = oOOO0O0O.Ooooo00.C0843OooOO0.Wja3o2vx62()
            oOOO0O0O.Ooooo00.Oooo00o r6 = oOOO0O0O.o00oo000.OooO0O0.Oooo00o(r6, r15, r10, r2)
            oOOO0O0O.Ooooo00.OooOOOO r10 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r6)
            r6 = r12
            r11 = r0
            oOOO0O0O.Ooooo00.OooOOOo r6 = androidx.compose.animation.core.BsUTWEAMAI.R7N8DF4OVS(r6, r7, r8, r9, r10, r11)
            r7 = 1332(0x534, float:1.867E-42)
            oOOO0O0O.Ooooo00.OooO0oo r8 = oOOO0O0O.Ooooo00.C0843OooOO0.Wja3o2vx62()
            oOOO0O0O.Ooooo00.Oooo00o r2 = oOOO0O0O.o00oo000.OooO0O0.Oooo00o(r7, r15, r8, r2)
            oOOO0O0O.Ooooo00.OooOOOO r2 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r2)
            r7 = 1133445120(0x438f0000, float:286.0)
            oOOO0O0O.Ooooo00.OooOOOo r2 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r12, r7, r2, r0)
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2 r7 = androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$endAngle$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r7 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r7)
            oOOO0O0O.Ooooo00.OooOOOO r7 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r7)
            r8 = 1133576192(0x43910000, float:290.0)
            oOOO0O0O.Ooooo00.OooOOOo r14 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r12, r8, r7, r0)
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2 r7 = androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$startAngle$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r7 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r7)
            oOOO0O0O.Ooooo00.OooOOOO r7 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r7)
            oOOO0O0O.Ooooo00.OooOOOo r17 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r12, r8, r7, r0)
            oOOO0O0O.o000000o.OooO0O0 r7 = androidx.compose.foundation.eyd3OXAZgV.OooO00o(r16)
            float r8 = CircularIndicatorDiameter
            oOOO0O0O.o000000o.OooO0O0 r12 = androidx.compose.foundation.layout.OooO.OooO0O0(r7, r8)
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3 r11 = new androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3
            r7 = r11
            r8 = r1
            r9 = r3
            r18 = r1
            r1 = r11
            r11 = r13
            r13 = r12
            r12 = r6
            r6 = r13
            r13 = r14
            r14 = r17
            r21 = r3
            r3 = r15
            r15 = r2
            r7.<init>(r8, r9, r11, r12, r13, r14, r15)
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r6, r1, r0, r3)
            r4 = r18
            r2 = r21
            r1 = r16
        L_0x0153:
            androidx.compose.runtime.OooO0Oo r7 = r0.OooOoo0()
            if (r7 != 0) goto L_0x015a
            goto L_0x0167
        L_0x015a:
            androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$4 r8 = new androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$4
            r0 = r8
            r5 = r19
            r6 = r20
            r0.<init>(r1, r2, r4, r5, r6)
            r7.OooOoO0(r8)
        L_0x0167:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0318OooOoo.Wja3o2vx62(float, int, int, long, oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x0121 A[LOOP:0: B:55:0x011e->B:57:0x0121, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void eyd3OXAZgV(oOOO0O0O.o000000o.OooO0O0 r16, long r17, long r19, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r21, int r22, int r23) {
        /*
            r6 = r22
            r0 = r21
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = -819397058(0xffffffffcf28fe3e, float:-2.8352343E9)
            r0.o0ooOOo(r1)
            r1 = r23 & 1
            if (r1 == 0) goto L_0x0016
            r2 = r6 | 6
            r3 = r2
            r2 = r16
            goto L_0x002a
        L_0x0016:
            r2 = r6 & 14
            if (r2 != 0) goto L_0x0027
            r2 = r16
            boolean r3 = r0.OooO0oO(r2)
            if (r3 == 0) goto L_0x0024
            r3 = 4
            goto L_0x0025
        L_0x0024:
            r3 = 2
        L_0x0025:
            r3 = r3 | r6
            goto L_0x002a
        L_0x0027:
            r2 = r16
            r3 = r6
        L_0x002a:
            r4 = r6 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x0043
            r4 = r23 & 2
            if (r4 != 0) goto L_0x003d
            r4 = r17
            boolean r7 = r0.OooO0o(r4)
            if (r7 == 0) goto L_0x003f
            r7 = 32
            goto L_0x0041
        L_0x003d:
            r4 = r17
        L_0x003f:
            r7 = 16
        L_0x0041:
            r3 = r3 | r7
            goto L_0x0045
        L_0x0043:
            r4 = r17
        L_0x0045:
            r7 = r6 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L_0x005e
            r7 = r23 & 4
            if (r7 != 0) goto L_0x0058
            r7 = r19
            boolean r9 = r0.OooO0o(r7)
            if (r9 == 0) goto L_0x005a
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x005c
        L_0x0058:
            r7 = r19
        L_0x005a:
            r9 = 128(0x80, float:1.794E-43)
        L_0x005c:
            r3 = r3 | r9
            goto L_0x0060
        L_0x005e:
            r7 = r19
        L_0x0060:
            r3 = r3 & 731(0x2db, float:1.024E-42)
            r9 = 146(0x92, float:2.05E-43)
            if (r3 != r9) goto L_0x0075
            boolean r3 = r0.OoooO0()
            if (r3 != 0) goto L_0x006d
            goto L_0x0075
        L_0x006d:
            r0.o0OoOo0()
            r1 = r2
            r2 = r4
            r4 = r7
            goto L_0x015e
        L_0x0075:
            r0.o00O0O()
            r3 = r6 & 1
            if (r3 == 0) goto L_0x008a
            boolean r3 = r0.Oooo0oO()
            if (r3 == 0) goto L_0x0083
            goto L_0x008a
        L_0x0083:
            r0.o0OoOo0()
            r1 = r2
            r2 = r4
        L_0x0088:
            r4 = r7
            goto L_0x00af
        L_0x008a:
            if (r1 == 0) goto L_0x008f
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0090
        L_0x008f:
            r1 = r2
        L_0x0090:
            r2 = r23 & 2
            if (r2 == 0) goto L_0x00a3
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r2 = r2.SJowARcXwM()
            goto L_0x00a4
        L_0x00a3:
            r2 = r4
        L_0x00a4:
            r4 = r23 & 4
            if (r4 == 0) goto L_0x0088
            r4 = 1047904911(0x3e75c28f, float:0.24)
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r2, r4)
        L_0x00af:
            r0.OooOoO0()
            androidx.compose.animation.core.DxDJysLV5r r7 = androidx.compose.animation.core.BsUTWEAMAI.OooO0OO(r0)
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$2 r8 = androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r8)
            oOOO0O0O.Ooooo00.OooOOOO r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r8)
            r9 = 1065353216(0x3f800000, float:1.0)
            oOOO0O0O.Ooooo00.OooOOOo r12 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r7, r9, r8, r0)
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$2 r8 = androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r8)
            oOOO0O0O.Ooooo00.OooOOOO r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r8)
            oOOO0O0O.Ooooo00.OooOOOo r13 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r7, r9, r8, r0)
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$2 r8 = androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r8)
            oOOO0O0O.Ooooo00.OooOOOO r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r8)
            oOOO0O0O.Ooooo00.OooOOOo r14 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r7, r9, r8, r0)
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$2 r8 = androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$2.INSTANCE
            oOOO0O0O.Ooooo00.OooOo00 r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOo0(r8)
            oOOO0O0O.Ooooo00.OooOOOO r8 = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(r8)
            oOOO0O0O.Ooooo00.OooOOOo r15 = androidx.compose.animation.core.BsUTWEAMAI.DxDJysLV5r(r7, r9, r8, r0)
            oOOO0O0O.o000000o.OooO0O0 r7 = androidx.compose.foundation.eyd3OXAZgV.OooO00o(r1)
            float r8 = LinearIndicatorWidth
            float r9 = LinearIndicatorHeight
            oOOO0O0O.o000000o.OooO0O0 r10 = androidx.compose.foundation.layout.OooO.OooO0OO(r7, r8, r9)
            oOOO0O0O.o00000Oo.OooOO0O r7 = new oOOO0O0O.o00000Oo.OooOO0O
            r7.<init>(r4)
            oOOO0O0O.o00000Oo.OooOO0O r8 = new oOOO0O0O.o00000Oo.OooOO0O
            r8.<init>(r2)
            r16 = r7
            r17 = r12
            r18 = r13
            r19 = r8
            r20 = r14
            r21 = r15
            java.lang.Object[] r7 = new java.lang.Object[]{r16, r17, r18, r19, r20, r21}
            r8 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r0.o0ooOO0(r8)
            r8 = 0
            r9 = 0
        L_0x011e:
            r11 = 6
            if (r8 >= r11) goto L_0x012b
            r11 = r7[r8]
            boolean r11 = r0.OooO0oO(r11)
            r9 = r9 | r11
            int r8 = r8 + 1
            goto L_0x011e
        L_0x012b:
            java.lang.Object r7 = r0.OooooOo()
            if (r9 != 0) goto L_0x013f
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r8) goto L_0x0138
            goto L_0x013f
        L_0x0138:
            r17 = r1
            r18 = r4
            r1 = r10
            r4 = 0
            goto L_0x0152
        L_0x013f:
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1 r11 = new androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1
            r7 = r11
            r8 = r4
            r17 = r1
            r18 = r4
            r1 = r10
            r5 = r11
            r4 = 0
            r10 = r2
            r7.<init>(r8, r10, r12, r13, r14, r15)
            r0.o000000(r5)
            r7 = r5
        L_0x0152:
            r0.OooOo(r4)
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r1, r7, r0, r4)
            r1 = r17
            r4 = r18
        L_0x015e:
            androidx.compose.runtime.OooO0Oo r8 = r0.OooOoo0()
            if (r8 != 0) goto L_0x0165
            goto L_0x0172
        L_0x0165:
            androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$4 r9 = new androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$4
            r0 = r9
            r6 = r22
            r7 = r23
            r0.<init>(r1, r2, r4, r6, r7)
            r8.OooOoO0(r9)
        L_0x0172:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0318OooOoo.eyd3OXAZgV(oOOO0O0O.o000000o.OooO0O0, long, long, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
