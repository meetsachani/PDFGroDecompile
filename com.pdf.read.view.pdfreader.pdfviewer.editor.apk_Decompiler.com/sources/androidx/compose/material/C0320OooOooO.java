package androidx.compose.material;

/* renamed from: androidx.compose.material.OooOooO  reason: case insensitive filesystem */
public abstract class C0320OooOooO {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize = ((float) 12);
    private static final float RadioButtonPadding;
    private static final float RadioButtonRippleRadius = ((float) 24);
    private static final float RadioButtonSize;
    /* access modifiers changed from: private */
    public static final float RadioRadius;
    /* access modifiers changed from: private */
    public static final float RadioStrokeWidth;

    static {
        float f = (float) 2;
        RadioButtonPadding = f;
        float f2 = (float) 20;
        RadioButtonSize = f2;
        RadioRadius = f2 / f;
        RadioStrokeWidth = f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: oOOO0O0O.o00Ooo.OooOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: oOOO0O0O.o00Ooo.OooOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: oOOO0O0O.o00Ooo.OooOOo} */
    /* JADX WARNING: type inference failed for: r3v19 */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0178, code lost:
        if (r3 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x017d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(boolean r25, kotlin.jvm.functions.Function0 r26, oOOO0O0O.o000000o.OooO0O0 r27, boolean r28, oOOO0O0O.OooooOO.C0933OooO0OO r29, oOOO0O0O.o00Ooo.C2609o000oOoO r30, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r31, int r32, int r33) {
        /*
            r7 = r25
            r8 = r26
            r9 = r32
            r10 = r31
            androidx.compose.runtime.DxDJysLV5r r10 = (androidx.compose.runtime.DxDJysLV5r) r10
            r0 = 1314435585(0x4e58b201, float:9.0888608E8)
            r10.o0ooOOo(r0)
            r0 = r33 & 1
            if (r0 == 0) goto L_0x0017
            r0 = r9 | 6
            goto L_0x0027
        L_0x0017:
            r0 = r9 & 14
            if (r0 != 0) goto L_0x0026
            boolean r0 = r10.OooO0oo(r7)
            if (r0 == 0) goto L_0x0023
            r0 = 4
            goto L_0x0024
        L_0x0023:
            r0 = 2
        L_0x0024:
            r0 = r0 | r9
            goto L_0x0027
        L_0x0026:
            r0 = r9
        L_0x0027:
            r2 = r33 & 2
            if (r2 == 0) goto L_0x002e
            r0 = r0 | 48
            goto L_0x003e
        L_0x002e:
            r2 = r9 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x003e
            boolean r2 = r10.OooO0oO(r8)
            if (r2 == 0) goto L_0x003b
            r2 = 32
            goto L_0x003d
        L_0x003b:
            r2 = 16
        L_0x003d:
            r0 = r0 | r2
        L_0x003e:
            r2 = r33 & 4
            if (r2 == 0) goto L_0x0047
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0044:
            r3 = r27
            goto L_0x0059
        L_0x0047:
            r3 = r9 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x0044
            r3 = r27
            boolean r4 = r10.OooO0oO(r3)
            if (r4 == 0) goto L_0x0056
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0058
        L_0x0056:
            r4 = 128(0x80, float:1.794E-43)
        L_0x0058:
            r0 = r0 | r4
        L_0x0059:
            r4 = r33 & 8
            if (r4 == 0) goto L_0x0062
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x005f:
            r5 = r28
            goto L_0x0074
        L_0x0062:
            r5 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x005f
            r5 = r28
            boolean r6 = r10.OooO0oo(r5)
            if (r6 == 0) goto L_0x0071
            r6 = 2048(0x800, float:2.87E-42)
            goto L_0x0073
        L_0x0071:
            r6 = 1024(0x400, float:1.435E-42)
        L_0x0073:
            r0 = r0 | r6
        L_0x0074:
            r6 = r33 & 16
            if (r6 == 0) goto L_0x007d
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x007a:
            r11 = r29
            goto L_0x0091
        L_0x007d:
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r9
            if (r11 != 0) goto L_0x007a
            r11 = r29
            boolean r12 = r10.OooO0oO(r11)
            if (r12 == 0) goto L_0x008e
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0090
        L_0x008e:
            r12 = 8192(0x2000, float:1.14794E-41)
        L_0x0090:
            r0 = r0 | r12
        L_0x0091:
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r9
            if (r12 != 0) goto L_0x00ab
            r12 = r33 & 32
            if (r12 != 0) goto L_0x00a5
            r12 = r30
            boolean r13 = r10.OooO0oO(r12)
            if (r13 == 0) goto L_0x00a7
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a9
        L_0x00a5:
            r12 = r30
        L_0x00a7:
            r13 = 65536(0x10000, float:9.18355E-41)
        L_0x00a9:
            r0 = r0 | r13
            goto L_0x00ad
        L_0x00ab:
            r12 = r30
        L_0x00ad:
            r13 = 374491(0x5b6db, float:5.24774E-40)
            r0 = r0 & r13
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r13) goto L_0x00c5
            boolean r0 = r10.OoooO0()
            if (r0 != 0) goto L_0x00bd
            goto L_0x00c5
        L_0x00bd:
            r10.o0OoOo0()
            r4 = r5
            r5 = r11
            r6 = r12
            goto L_0x0261
        L_0x00c5:
            r10.o00O0O()
            r0 = r9 & 1
            oOOO0O0O.o000000o.OyIbF7L6XB r13 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r14 = 0
            if (r0 == 0) goto L_0x00e0
            boolean r0 = r10.Oooo0oO()
            if (r0 == 0) goto L_0x00d6
            goto L_0x00e0
        L_0x00d6:
            r10.o0OoOo0()
            r1 = r12
            r0 = r14
            r12 = r5
            r14 = r11
            r11 = r3
            goto L_0x01a7
        L_0x00e0:
            if (r2 == 0) goto L_0x00e3
            r3 = r13
        L_0x00e3:
            if (r4 == 0) goto L_0x00e7
            r0 = 1
            goto L_0x00e8
        L_0x00e7:
            r0 = r5
        L_0x00e8:
            if (r6 == 0) goto L_0x0104
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r10.o0ooOO0(r2)
            java.lang.Object r2 = r10.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r4) goto L_0x00fe
            oOOO0O0O.OooooOO.OooO0Oo r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r10)
        L_0x00fe:
            r10.OooOo(r14)
            oOOO0O0O.OooooOO.OooO0OO r2 = (oOOO0O0O.OooooOO.C0933OooO0OO) r2
            r11 = r2
        L_0x0104:
            r2 = r33 & 32
            if (r2 == 0) goto L_0x019c
            r2 = 1370708026(0x51b3583a, float:9.6284918E10)
            r10.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r10.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r4 = r2.OooO00o()
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r10.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r1 = r2.cWbN6pumKk()
            r6 = 1058642330(0x3f19999a, float:0.6)
            long r1 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r1, r6)
            oOOO0O0O.o00oO0o.OoooOo0 r6 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r6 = r10.OooOOOO(r6)
            oOOO0O0O.o00Ooo.OooOO0O r6 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r6
            long r14 = r6.cWbN6pumKk()
            float r6 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r10)
            long r14 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r14, r6)
            oOOO0O0O.o00000Oo.OooOO0O r6 = new oOOO0O0O.o00000Oo.OooOO0O
            r6.<init>(r4)
            oOOO0O0O.o00000Oo.OooOO0O r12 = new oOOO0O0O.o00000Oo.OooOO0O
            r12.<init>(r1)
            r27 = r0
            oOOO0O0O.o00000Oo.OooOO0O r0 = new oOOO0O0O.o00000Oo.OooOO0O
            r0.<init>(r14)
            r22 = r3
            r3 = 1618982084(0x607fb4c4, float:7.370227E19)
            r10.o0ooOO0(r3)
            boolean r3 = r10.OooO0oO(r6)
            boolean r6 = r10.OooO0oO(r12)
            r3 = r3 | r6
            boolean r0 = r10.OooO0oO(r0)
            r0 = r0 | r3
            java.lang.Object r3 = r10.OooooOo()
            if (r0 != 0) goto L_0x017d
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r0) goto L_0x017b
            goto L_0x017d
        L_0x017b:
            r0 = 0
            goto L_0x018d
        L_0x017d:
            oOOO0O0O.o00Ooo.OooOOo r3 = new oOOO0O0O.o00Ooo.OooOOo
            r20 = r14
            r15 = r3
            r16 = r4
            r18 = r1
            r15.<init>(r16, r18, r20)
            r10.o000000(r3)
            goto L_0x017b
        L_0x018d:
            r10.OooOo(r0)
            r1 = r3
            oOOO0O0O.o00Ooo.OooOOo r1 = (oOOO0O0O.o00Ooo.C2558OooOOo) r1
            r10.OooOo(r0)
            r12 = r27
            r14 = r11
            r11 = r22
            goto L_0x01a7
        L_0x019c:
            r27 = r0
            r22 = r3
            r0 = r14
            r14 = r11
            r1 = r12
            r11 = r22
            r12 = r27
        L_0x01a7:
            r10.OooOoO0()
            if (r7 == 0) goto L_0x01b2
            float r2 = RadioButtonDotSize
            r3 = 2
            float r3 = (float) r3
            float r2 = r2 / r3
            goto L_0x01b3
        L_0x01b2:
            float r2 = (float) r0
        L_0x01b3:
            r3 = 100
            r4 = 0
            r5 = 6
            oOOO0O0O.Ooooo00.Oooo00o r3 = oOOO0O0O.o00oo000.OooO0O0.Oooo00o(r3, r0, r4, r5)
            r0 = 48
            oOOO0O0O.Ooooo00.BsUTWEAMAI r15 = androidx.compose.animation.core.Wja3o2vx62.HISPj7KHQ7(r2, r3, r10, r0)
            r6 = r1
            oOOO0O0O.o00Ooo.OooOOo r6 = (oOOO0O0O.o00Ooo.C2558OooOOo) r6
            oOOO0O0O.o00oO0o.o00000O r5 = r6.HISPj7KHQ7(r12, r7, r10)
            r0 = 1941632354(0x73baf562, float:2.962476E31)
            r10.o0ooOO0(r0)
            if (r8 == 0) goto L_0x0200
            int r4 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.RadioButton
            float r1 = RadioButtonRippleRadius
            r0 = 0
            r2 = 0
            r16 = 54
            r17 = 4
            r23 = r4
            r4 = r10
            r24 = r5
            r5 = r16
            r16 = r6
            r6 = r17
            oOOO0O0O.oo000o.Wja3o2vx62 r3 = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(r0, r1, r2, r4, r5, r6)
            oOOO0O0O.o0000o0.BsUTWEAMAI r5 = new oOOO0O0O.o0000o0.BsUTWEAMAI
            r0 = r23
            r5.<init>(r0)
            r0 = r13
            r1 = r25
            r2 = r14
            r4 = r12
            r6 = r26
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.selection.HISPj7KHQ7.HISPj7KHQ7(r0, r1, r2, r3, r4, r5, r6)
        L_0x01fe:
            r1 = 0
            goto L_0x0206
        L_0x0200:
            r24 = r5
            r16 = r6
            r0 = r13
            goto L_0x01fe
        L_0x0206:
            r10.OooOo(r1)
            if (r8 == 0) goto L_0x020f
            oOOO0O0O.o000000o.OooO0O0 r13 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r13)
        L_0x020f:
            oOOO0O0O.o000000o.OooO0O0 r1 = r11.OoooO0O(r13)
            oOOO0O0O.o000000o.OooO0O0 r0 = r1.OoooO0O(r0)
            oOOO0O0O.o000000o.DxDJysLV5r r1 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.OooO0oo(r0, r1)
            float r1 = RadioButtonPadding
            oOOO0O0O.o000000o.OooO0O0 r0 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0oO(r0, r1)
            float r1 = RadioButtonSize
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.OyIbF7L6XB(r0, r1)
            r1 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r10.o0ooOO0(r1)
            r1 = r24
            boolean r2 = r10.OooO0oO(r1)
            boolean r3 = r10.OooO0oO(r15)
            r2 = r2 | r3
            java.lang.Object r3 = r10.OooooOo()
            if (r2 != 0) goto L_0x024b
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x0249
            goto L_0x024b
        L_0x0249:
            r1 = 0
            goto L_0x0254
        L_0x024b:
            androidx.compose.material.RadioButtonKt$RadioButton$2$1 r3 = new androidx.compose.material.RadioButtonKt$RadioButton$2$1
            r3.<init>(r1, r15)
            r10.o000000(r3)
            goto L_0x0249
        L_0x0254:
            r10.OooOo(r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r0, r3, r10, r1)
            r3 = r11
            r4 = r12
            r5 = r14
            r6 = r16
        L_0x0261:
            androidx.compose.runtime.OooO0Oo r10 = r10.OooOoo0()
            if (r10 != 0) goto L_0x0268
            goto L_0x0279
        L_0x0268:
            androidx.compose.material.RadioButtonKt$RadioButton$3 r11 = new androidx.compose.material.RadioButtonKt$RadioButton$3
            r0 = r11
            r1 = r25
            r2 = r26
            r7 = r32
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.OooOoO0(r11)
        L_0x0279:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0320OooOooO.HISPj7KHQ7(boolean, kotlin.jvm.functions.Function0, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.OooooOO.OooO0OO, oOOO0O0O.o00Ooo.o000oOoO, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
