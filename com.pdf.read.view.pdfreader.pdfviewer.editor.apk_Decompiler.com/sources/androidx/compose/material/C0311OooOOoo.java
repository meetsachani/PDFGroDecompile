package androidx.compose.material;

/* renamed from: androidx.compose.material.OooOOoo  reason: case insensitive filesystem */
public abstract class C0311OooOOoo {
    private static final float RippleRadius = ((float) 24);

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(kotlin.jvm.functions.Function0 r19, oOOO0O0O.o000000o.OooO0O0 r20, boolean r21, oOOO0O0O.OooooOO.C0933OooO0OO r22, kotlin.jvm.functions.Function2 r23, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r24, int r25, int r26) {
        /*
            r7 = r19
            r8 = r23
            r9 = r25
            java.lang.String r0 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            r10 = r24
            androidx.compose.runtime.DxDJysLV5r r10 = (androidx.compose.runtime.DxDJysLV5r) r10
            r0 = -111063634(0xfffffffff9614dae, float:-7.3115145E34)
            r10.o0ooOOo(r0)
            r0 = r26 & 1
            if (r0 == 0) goto L_0x0021
            r0 = r9 | 6
            goto L_0x0031
        L_0x0021:
            r0 = r9 & 14
            if (r0 != 0) goto L_0x0030
            boolean r0 = r10.OooO0oO(r7)
            if (r0 == 0) goto L_0x002d
            r0 = 4
            goto L_0x002e
        L_0x002d:
            r0 = 2
        L_0x002e:
            r0 = r0 | r9
            goto L_0x0031
        L_0x0030:
            r0 = r9
        L_0x0031:
            r1 = r26 & 2
            if (r1 == 0) goto L_0x003a
            r0 = r0 | 48
        L_0x0037:
            r2 = r20
            goto L_0x004c
        L_0x003a:
            r2 = r9 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0037
            r2 = r20
            boolean r3 = r10.OooO0oO(r2)
            if (r3 == 0) goto L_0x0049
            r3 = 32
            goto L_0x004b
        L_0x0049:
            r3 = 16
        L_0x004b:
            r0 = r0 | r3
        L_0x004c:
            r3 = r26 & 4
            if (r3 == 0) goto L_0x0055
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0052:
            r4 = r21
            goto L_0x0067
        L_0x0055:
            r4 = r9 & 896(0x380, float:1.256E-42)
            if (r4 != 0) goto L_0x0052
            r4 = r21
            boolean r5 = r10.OooO0oo(r4)
            if (r5 == 0) goto L_0x0064
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x0066
        L_0x0064:
            r5 = 128(0x80, float:1.794E-43)
        L_0x0066:
            r0 = r0 | r5
        L_0x0067:
            r5 = r26 & 8
            if (r5 == 0) goto L_0x0070
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x006d:
            r6 = r22
            goto L_0x0082
        L_0x0070:
            r6 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r6 != 0) goto L_0x006d
            r6 = r22
            boolean r11 = r10.OooO0oO(r6)
            if (r11 == 0) goto L_0x007f
            r11 = 2048(0x800, float:2.87E-42)
            goto L_0x0081
        L_0x007f:
            r11 = 1024(0x400, float:1.435E-42)
        L_0x0081:
            r0 = r0 | r11
        L_0x0082:
            r11 = r26 & 16
            if (r11 == 0) goto L_0x008a
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x0088:
            r11 = r0
            goto L_0x009d
        L_0x008a:
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r9
            if (r11 != 0) goto L_0x0088
            boolean r11 = r10.OooO0oO(r8)
            if (r11 == 0) goto L_0x0099
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009b
        L_0x0099:
            r11 = 8192(0x2000, float:1.14794E-41)
        L_0x009b:
            r0 = r0 | r11
            goto L_0x0088
        L_0x009d:
            r0 = 46811(0xb6db, float:6.5596E-41)
            r0 = r0 & r11
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r12) goto L_0x00b3
            boolean r0 = r10.OoooO0()
            if (r0 != 0) goto L_0x00ac
            goto L_0x00b3
        L_0x00ac:
            r10.o0OoOo0()
            r3 = r4
            r4 = r6
            goto L_0x01d6
        L_0x00b3:
            if (r1 == 0) goto L_0x00b9
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r12 = r0
            goto L_0x00ba
        L_0x00b9:
            r12 = r2
        L_0x00ba:
            if (r3 == 0) goto L_0x00be
            r14 = 1
            goto L_0x00bf
        L_0x00be:
            r14 = r4
        L_0x00bf:
            r15 = 0
            if (r5 == 0) goto L_0x00de
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r10.o0ooOO0(r0)
            java.lang.Object r0 = r10.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r1) goto L_0x00d6
            oOOO0O0O.OooooOO.OooO0Oo r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r10)
        L_0x00d6:
            r10.OooOo(r15)
            oOOO0O0O.OooooOO.OooO0OO r0 = (oOOO0O0O.OooooOO.C0933OooO0OO) r0
            r16 = r0
            goto L_0x00e0
        L_0x00de:
            r16 = r6
        L_0x00e0:
            oOOO0O0O.o000000o.OooO0O0 r17 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r12)
            int r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Button
            float r1 = RippleRadius
            r0 = 0
            r2 = 0
            r5 = 54
            r18 = 4
            r4 = r10
            r13 = r6
            r6 = r18
            oOOO0O0O.oo000o.Wja3o2vx62 r2 = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(r0, r1, r2, r4, r5, r6)
            oOOO0O0O.o0000o0.BsUTWEAMAI r4 = new oOOO0O0O.o0000o0.BsUTWEAMAI
            r4.<init>(r13)
            r6 = 8
            r0 = r17
            r1 = r16
            r3 = r14
            r5 = r19
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.eyd3OXAZgV.BsUTWEAMAI(r0, r1, r2, r3, r4, r5, r6)
            oOOO0O0O.o000000o.DxDJysLV5r r1 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r10.o0ooOO0(r2)
            oOOO0O0O.o0000OO.OooOOO0 r1 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r1, r15, r10)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r10.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r10.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r3 = r10.OooOOOO(r3)
            androidx.compose.ui.unit.LayoutDirection r3 = (androidx.compose.ui.unit.LayoutDirection) r3
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r4 = r10.OooOOOO(r4)
            oOOO0O0O.o0000Oo0.o00O0O r4 = (oOOO0O0O.o0000Oo0.o00O0O) r4
            androidx.compose.ui.node.HISPj7KHQ7 r5 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r5.getClass()
            kotlin.jvm.functions.Function0 r5 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r0 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r0)
            oOOO0O0O.o00oO0o.DxDJysLV5r r6 = r10.Oooo00O()
            boolean r6 = r6 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r6 == 0) goto L_0x01ef
            r10.o0OOO0o()
            boolean r6 = r10.Oooo()
            if (r6 == 0) goto L_0x015f
            r10.OooOOOo(r5)
            goto L_0x0162
        L_0x015f:
            r10.o00000()
        L_0x0162:
            kotlin.jvm.functions.Function2 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r10, r10, r1, r10, r2)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r3, r1, r10)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r1, r10)
            r10.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r10)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r15, r0, r1, r10, r2)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r10.o0ooOO0(r0)
            r0 = -2146259096(0xffffffff8012af68, float:-1.715963E-39)
            r10.o0ooOO0(r0)
            if (r14 == 0) goto L_0x01a4
            r0 = 753555775(0x2cea593f, float:6.6605883E-12)
            r10.o0ooOO0(r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooOO0.HISPj7KHQ7()
            java.lang.Object r0 = r10.OooOOOO(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L_0x01a0:
            r10.OooOo(r15)
            goto L_0x01af
        L_0x01a4:
            r0 = 753555801(0x2cea5959, float:6.6605996E-12)
            r10.o0ooOO0(r0)
            float r0 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r10)
            goto L_0x01a0
        L_0x01af:
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.OooOO0.HISPj7KHQ7()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            oOOO0O0O.o00oO0o.OoooOoO r0 = r1.eyd3OXAZgV(r0)
            oOOO0O0O.o00oO0o.OoooOoO[] r0 = new oOOO0O0O.o00oO0o.C3046OoooOoO[]{r0}
            int r1 = r11 >> 9
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | 8
            androidx.compose.runtime.BsUTWEAMAI.Wja3o2vx62(r0, r8, r10, r1)
            r0 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r10, r15, r15, r15, r0)
            r10.OooOo(r15)
            r10.OooOo(r15)
            r2 = r12
            r3 = r14
            r4 = r16
        L_0x01d6:
            androidx.compose.runtime.OooO0Oo r10 = r10.OooOoo0()
            if (r10 != 0) goto L_0x01dd
            goto L_0x01ee
        L_0x01dd:
            androidx.compose.material.IconButtonKt$IconButton$3 r11 = new androidx.compose.material.IconButtonKt$IconButton$3
            r0 = r11
            r1 = r19
            r5 = r23
            r6 = r25
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.OooOoO0(r11)
        L_0x01ee:
            return
        L_0x01ef:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0311OooOOoo.HISPj7KHQ7(kotlin.jvm.functions.Function0, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.OooooOO.OooO0OO, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0200  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(boolean r19, kotlin.jvm.functions.Function1 r20, oOOO0O0O.o000000o.OooO0O0 r21, boolean r22, oOOO0O0O.OooooOO.C0933OooO0OO r23, kotlin.jvm.functions.Function2 r24, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r25, int r26, int r27) {
        /*
            r7 = r20
            r8 = r24
            r9 = r26
            java.lang.String r0 = "onCheckedChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            r10 = r25
            androidx.compose.runtime.DxDJysLV5r r10 = (androidx.compose.runtime.DxDJysLV5r) r10
            r0 = -54657793(0xfffffffffcbdfcff, float:-7.891804E36)
            r10.o0ooOOo(r0)
            r0 = r27 & 1
            if (r0 == 0) goto L_0x0023
            r0 = r9 | 6
            r11 = r19
            goto L_0x0035
        L_0x0023:
            r0 = r9 & 14
            r11 = r19
            if (r0 != 0) goto L_0x0034
            boolean r0 = r10.OooO0oo(r11)
            if (r0 == 0) goto L_0x0031
            r0 = 4
            goto L_0x0032
        L_0x0031:
            r0 = 2
        L_0x0032:
            r0 = r0 | r9
            goto L_0x0035
        L_0x0034:
            r0 = r9
        L_0x0035:
            r1 = r27 & 2
            if (r1 == 0) goto L_0x003c
            r0 = r0 | 48
            goto L_0x004c
        L_0x003c:
            r1 = r9 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L_0x004c
            boolean r1 = r10.OooO0oO(r7)
            if (r1 == 0) goto L_0x0049
            r1 = 32
            goto L_0x004b
        L_0x0049:
            r1 = 16
        L_0x004b:
            r0 = r0 | r1
        L_0x004c:
            r1 = r27 & 4
            if (r1 == 0) goto L_0x0055
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0052:
            r2 = r21
            goto L_0x0067
        L_0x0055:
            r2 = r9 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x0052
            r2 = r21
            boolean r3 = r10.OooO0oO(r2)
            if (r3 == 0) goto L_0x0064
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x0066
        L_0x0064:
            r3 = 128(0x80, float:1.794E-43)
        L_0x0066:
            r0 = r0 | r3
        L_0x0067:
            r3 = r27 & 8
            if (r3 == 0) goto L_0x0070
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x006d:
            r4 = r22
            goto L_0x0082
        L_0x0070:
            r4 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x006d
            r4 = r22
            boolean r5 = r10.OooO0oo(r4)
            if (r5 == 0) goto L_0x007f
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0081
        L_0x007f:
            r5 = 1024(0x400, float:1.435E-42)
        L_0x0081:
            r0 = r0 | r5
        L_0x0082:
            r5 = r27 & 16
            if (r5 == 0) goto L_0x008b
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x0088:
            r6 = r23
            goto L_0x009f
        L_0x008b:
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r9
            if (r6 != 0) goto L_0x0088
            r6 = r23
            boolean r12 = r10.OooO0oO(r6)
            if (r12 == 0) goto L_0x009c
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009e
        L_0x009c:
            r12 = 8192(0x2000, float:1.14794E-41)
        L_0x009e:
            r0 = r0 | r12
        L_0x009f:
            r12 = r27 & 32
            if (r12 == 0) goto L_0x00a8
            r12 = 196608(0x30000, float:2.75506E-40)
        L_0x00a5:
            r0 = r0 | r12
        L_0x00a6:
            r12 = r0
            goto L_0x00b9
        L_0x00a8:
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r9
            if (r12 != 0) goto L_0x00a6
            boolean r12 = r10.OooO0oO(r8)
            if (r12 == 0) goto L_0x00b6
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a5
        L_0x00b6:
            r12 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a5
        L_0x00b9:
            r0 = 374491(0x5b6db, float:5.24774E-40)
            r0 = r0 & r12
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r13) goto L_0x00d0
            boolean r0 = r10.OoooO0()
            if (r0 != 0) goto L_0x00c9
            goto L_0x00d0
        L_0x00c9:
            r10.o0OoOo0()
            r3 = r2
            r5 = r6
            goto L_0x01f9
        L_0x00d0:
            if (r1 == 0) goto L_0x00d6
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r13 = r0
            goto L_0x00d7
        L_0x00d6:
            r13 = r2
        L_0x00d7:
            if (r3 == 0) goto L_0x00db
            r15 = 1
            goto L_0x00dc
        L_0x00db:
            r15 = r4
        L_0x00dc:
            r4 = 0
            if (r5 == 0) goto L_0x00fb
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r10.o0ooOO0(r0)
            java.lang.Object r0 = r10.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r1) goto L_0x00f3
            oOOO0O0O.OooooOO.OooO0Oo r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r10)
        L_0x00f3:
            r10.OooOo(r4)
            oOOO0O0O.OooooOO.OooO0OO r0 = (oOOO0O0O.OooooOO.C0933OooO0OO) r0
            r16 = r0
            goto L_0x00fd
        L_0x00fb:
            r16 = r6
        L_0x00fd:
            oOOO0O0O.o000000o.OooO0O0 r17 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r13)
            int r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Checkbox
            float r1 = RippleRadius
            r0 = 0
            r2 = 0
            r5 = 54
            r18 = 4
            r14 = r4
            r4 = r10
            r14 = r6
            r6 = r18
            oOOO0O0O.oo000o.Wja3o2vx62 r3 = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(r0, r1, r2, r4, r5, r6)
            oOOO0O0O.o0000o0.BsUTWEAMAI r5 = new oOOO0O0O.o0000o0.BsUTWEAMAI
            r5.<init>(r14)
            r0 = r17
            r1 = r19
            r2 = r16
            r4 = r15
            r6 = r20
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.selection.HISPj7KHQ7.eyd3OXAZgV(r0, r1, r2, r3, r4, r5, r6)
            oOOO0O0O.o000000o.DxDJysLV5r r1 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r10.o0ooOO0(r2)
            r2 = 0
            oOOO0O0O.o0000OO.OooOOO0 r1 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r1, r2, r10)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r10.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r10.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r3 = r10.OooOOOO(r3)
            androidx.compose.ui.unit.LayoutDirection r3 = (androidx.compose.ui.unit.LayoutDirection) r3
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r4 = r10.OooOOOO(r4)
            oOOO0O0O.o0000Oo0.o00O0O r4 = (oOOO0O0O.o0000Oo0.o00O0O) r4
            androidx.compose.ui.node.HISPj7KHQ7 r5 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r5.getClass()
            kotlin.jvm.functions.Function0 r5 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r0 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r0)
            oOOO0O0O.o00oO0o.DxDJysLV5r r6 = r10.Oooo00O()
            boolean r6 = r6 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r6 == 0) goto L_0x0214
            r10.o0OOO0o()
            boolean r6 = r10.Oooo()
            if (r6 == 0) goto L_0x017e
            r10.OooOOOo(r5)
            goto L_0x0181
        L_0x017e:
            r10.o00000()
        L_0x0181:
            kotlin.jvm.functions.Function2 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r10, r10, r1, r10, r2)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r3, r1, r10)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r1, r10)
            r10.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r10)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r3 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r3, r0, r1, r10, r2)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r10.o0ooOO0(r0)
            r0 = -430124743(0xffffffffe65cd139, float:-2.6069503E23)
            r10.o0ooOO0(r0)
            if (r15 == 0) goto L_0x01c5
            r0 = -1866758102(0xffffffff90bb882a, float:-7.396829E-29)
            r10.o0ooOO0(r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooOO0.HISPj7KHQ7()
            java.lang.Object r0 = r10.OooOOOO(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
        L_0x01c1:
            r10.OooOo(r1)
            goto L_0x01d1
        L_0x01c5:
            r1 = 0
            r0 = -1866758076(0xffffffff90bb8844, float:-7.3968445E-29)
            r10.o0ooOO0(r0)
            float r0 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r10)
            goto L_0x01c1
        L_0x01d1:
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.OooOO0.HISPj7KHQ7()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            oOOO0O0O.o00oO0o.OoooOoO r0 = r1.eyd3OXAZgV(r0)
            oOOO0O0O.o00oO0o.OoooOoO[] r0 = new oOOO0O0O.o00oO0o.C3046OoooOoO[]{r0}
            int r1 = r12 >> 12
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | 8
            androidx.compose.runtime.BsUTWEAMAI.Wja3o2vx62(r0, r8, r10, r1)
            r0 = 1
            r1 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r10, r1, r1, r1, r0)
            r10.OooOo(r1)
            r10.OooOo(r1)
            r3 = r13
            r4 = r15
            r5 = r16
        L_0x01f9:
            androidx.compose.runtime.OooO0Oo r10 = r10.OooOoo0()
            if (r10 != 0) goto L_0x0200
            goto L_0x0213
        L_0x0200:
            androidx.compose.material.IconButtonKt$IconToggleButton$3 r12 = new androidx.compose.material.IconButtonKt$IconToggleButton$3
            r0 = r12
            r1 = r19
            r2 = r20
            r6 = r24
            r7 = r26
            r8 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.OooOoO0(r12)
        L_0x0213:
            return
        L_0x0214:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0311OooOOoo.Wja3o2vx62(boolean, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.OooooOO.OooO0OO, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
