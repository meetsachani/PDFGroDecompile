package oOOO0O0O.o0000;

public abstract class eyd3OXAZgV {
    private static final int FILL_TYPE_WINDING = 0;
    private static final int LINECAP_BUTT = 0;
    private static final int LINECAP_ROUND = 1;
    private static final int LINECAP_SQUARE = 2;
    private static final int LINEJOIN_BEVEL = 2;
    private static final int LINEJOIN_MITER = 0;
    private static final int LINEJOIN_ROUND = 1;
    private static final String SHAPE_CLIP_PATH = "clip-path";
    private static final String SHAPE_GROUP = "group";
    private static final String SHAPE_PATH = "path";

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0233  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int HISPj7KHQ7(oOOO0O0O.o0000.HISPj7KHQ7 r28, android.content.res.Resources r29, android.util.AttributeSet r30, android.content.res.Resources.Theme r31, oOOO0O0O.o00000oo.C1138DxDJysLV5r r32, int r33) {
        /*
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            org.xmlpull.v1.XmlPullParser r4 = r28.cWbN6pumKk()
            int r4 = r4.getEventType()
            r5 = 1
            java.lang.String r6 = "group"
            r7 = 2
            if (r4 == r7) goto L_0x0036
            r1 = 3
            if (r4 == r1) goto L_0x001b
            goto L_0x0294
        L_0x001b:
            org.xmlpull.v1.XmlPullParser r0 = r28.cWbN6pumKk()
            java.lang.String r0 = r0.getName()
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L_0x0294
            int r0 = r33 + 1
            r1 = 0
            r2 = r1
        L_0x002d:
            if (r2 >= r0) goto L_0x0035
            r32.BsUTWEAMAI()
            int r2 = r2 + 1
            goto L_0x002d
        L_0x0035:
            return r1
        L_0x0036:
            org.xmlpull.v1.XmlPullParser r4 = r28.cWbN6pumKk()
            java.lang.String r4 = r4.getName()
            if (r4 == 0) goto L_0x0294
            int r8 = r4.hashCode()
            r9 = -1649314686(0xffffffff9db17482, float:-4.6971976E-21)
            java.lang.String r10 = ""
            if (r8 == r9) goto L_0x0246
            r9 = 0
            r11 = 3433509(0x346425, float:4.811371E-39)
            r12 = 1065353216(0x3f800000, float:1.0)
            if (r8 == r11) goto L_0x00dc
            r5 = 98629247(0x5e0f67f, float:2.1155407E-35)
            if (r8 == r5) goto L_0x005a
            goto L_0x0294
        L_0x005a:
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0062
            goto L_0x0294
        L_0x0062:
            int[] r4 = oOOO0O0O.o0000.Wja3o2vx62.BsUTWEAMAI()
            android.content.res.TypedArray r1 = r0.SJowARcXwM(r1, r3, r2, r4)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OyIbF7L6XB()
            java.lang.String r3 = "rotation"
            float r15 = r0.BsUTWEAMAI(r1, r3, r2, r9)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.cWbN6pumKk()
            float r16 = r1.getFloat(r2, r9)
            int r2 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r2)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.SJowARcXwM()
            float r17 = r1.getFloat(r2, r9)
            int r2 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r2)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO00o()
            java.lang.String r3 = "scaleX"
            float r18 = r0.BsUTWEAMAI(r1, r3, r2, r12)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO0O0()
            java.lang.String r3 = "scaleY"
            float r19 = r0.BsUTWEAMAI(r1, r3, r2, r12)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO0OO()
            java.lang.String r3 = "translateX"
            float r20 = r0.BsUTWEAMAI(r1, r3, r2, r9)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO0Oo()
            java.lang.String r3 = "translateY"
            float r21 = r0.BsUTWEAMAI(r1, r3, r2, r9)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.R7N8DF4OVS()
            java.lang.String r2 = r1.getString(r2)
            int r3 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r3)
            if (r2 != 0) goto L_0x00cd
            r14 = r10
            goto L_0x00ce
        L_0x00cd:
            r14 = r2
        L_0x00ce:
            r1.recycle()
            java.util.List r22 = oOOO0O0O.o00000oo.C1164OooOoO.BsUTWEAMAI()
            r13 = r32
            r13.HISPj7KHQ7(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto L_0x0294
        L_0x00dc:
            java.lang.String r6 = "path"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x00e6
            goto L_0x0294
        L_0x00e6:
            int[] r4 = oOOO0O0O.o0000.Wja3o2vx62.OooO0o()
            android.content.res.TypedArray r1 = r0.SJowARcXwM(r1, r3, r2, r4)
            org.xmlpull.v1.XmlPullParser r2 = r28.cWbN6pumKk()
            java.lang.String r4 = "pathData"
            boolean r2 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r2, r4)
            if (r2 == 0) goto L_0x023e
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO()
            java.lang.String r2 = r1.getString(r2)
            int r4 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r4)
            if (r2 != 0) goto L_0x010e
            r24 = r10
            goto L_0x0110
        L_0x010e:
            r24 = r2
        L_0x0110:
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooOO0()
            java.lang.String r2 = r1.getString(r2)
            int r4 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r4)
            java.util.List r25 = oOOO0O0O.o00000oo.C1164OooOoO.HISPj7KHQ7(r2)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.OooO0oo()
            java.lang.String r4 = "fillColor"
            oOOO0O0O.o000OOoO.DxDJysLV5r r2 = r0.DxDJysLV5r(r1, r3, r4, r2)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooO0oO()
            java.lang.String r6 = "fillAlpha"
            float r14 = r0.BsUTWEAMAI(r1, r6, r4, r12)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOO0()
            java.lang.String r6 = "strokeLineCap"
            r8 = -1
            int r4 = r0.R7N8DF4OVS(r1, r6, r4, r8)
            int r6 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Butt
            if (r4 == 0) goto L_0x015b
            if (r4 == r5) goto L_0x0156
            if (r4 == r7) goto L_0x014f
            r22 = r6
            goto L_0x0160
        L_0x014f:
            int r4 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Square
        L_0x0153:
            r22 = r4
            goto L_0x0160
        L_0x0156:
            int r4 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Round
            goto L_0x0153
        L_0x015b:
            int r4 = oOOO0O0O.o00000Oo.C1116Oooo0oo.Butt
            goto L_0x0153
        L_0x0160:
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOO()
            java.lang.String r6 = "strokeLineJoin"
            int r4 = r0.R7N8DF4OVS(r1, r6, r4, r8)
            int r6 = oOOO0O0O.o00000Oo.C1108Oooo.Bevel
            if (r4 == 0) goto L_0x0183
            if (r4 == r5) goto L_0x017e
            if (r4 == r7) goto L_0x0177
            r23 = r6
            goto L_0x0188
        L_0x0177:
            int r4 = oOOO0O0O.o00000Oo.C1108Oooo.Bevel
        L_0x017b:
            r23 = r4
            goto L_0x0188
        L_0x017e:
            int r4 = oOOO0O0O.o00000Oo.C1108Oooo.Round
            goto L_0x017b
        L_0x0183:
            int r4 = oOOO0O0O.o00000Oo.C1108Oooo.Miter
            goto L_0x017b
        L_0x0188:
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOOO()
            java.lang.String r5 = "strokeMiterLimit"
            float r17 = r0.BsUTWEAMAI(r1, r5, r4, r12)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOO0o()
            java.lang.String r5 = "strokeColor"
            oOOO0O0O.o000OOoO.DxDJysLV5r r3 = r0.DxDJysLV5r(r1, r3, r5, r4)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOO0O()
            java.lang.String r5 = "strokeAlpha"
            float r15 = r0.BsUTWEAMAI(r1, r5, r4, r12)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOOo()
            java.lang.String r5 = "strokeWidth"
            float r16 = r0.BsUTWEAMAI(r1, r5, r4, r12)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOo0()
            java.lang.String r5 = "trimPathEnd"
            float r19 = r0.BsUTWEAMAI(r1, r5, r4, r12)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOoo()
            java.lang.String r5 = "trimPathOffset"
            float r20 = r0.BsUTWEAMAI(r1, r5, r4, r9)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOo00()
            java.lang.String r5 = "trimPathStart"
            float r18 = r0.BsUTWEAMAI(r1, r5, r4, r9)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOOo()
            int r5 = FILL_TYPE_WINDING
            java.lang.String r6 = "fillType"
            int r0 = r0.R7N8DF4OVS(r1, r6, r4, r5)
            r1.recycle()
            boolean r1 = r2.SJowARcXwM()
            r4 = 0
            if (r1 == 0) goto L_0x0202
            android.graphics.Shader r1 = r2.eyd3OXAZgV()
            if (r1 == 0) goto L_0x01f2
            oOOO0O0O.o00000Oo.OooO0o0 r2 = new oOOO0O0O.o00000Oo.OooO0o0
            r2.<init>(r1)
            r26 = r2
            goto L_0x0204
        L_0x01f2:
            oOOO0O0O.o00000Oo.Oooo0oO r1 = new oOOO0O0O.o00000Oo.Oooo0oO
            int r2 = r2.Wja3o2vx62()
            long r5 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoO0(r2)
            r1.<init>(r5)
            r26 = r1
            goto L_0x0204
        L_0x0202:
            r26 = r4
        L_0x0204:
            boolean r1 = r3.SJowARcXwM()
            if (r1 == 0) goto L_0x0228
            android.graphics.Shader r1 = r3.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0218
            oOOO0O0O.o00000Oo.OooO0o0 r2 = new oOOO0O0O.o00000Oo.OooO0o0
            r2.<init>(r1)
            r27 = r2
            goto L_0x022a
        L_0x0218:
            oOOO0O0O.o00000Oo.Oooo0oO r1 = new oOOO0O0O.o00000Oo.Oooo0oO
            int r2 = r3.Wja3o2vx62()
            long r2 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoO0(r2)
            r1.<init>(r2)
            r27 = r1
            goto L_0x022a
        L_0x0228:
            r27 = r4
        L_0x022a:
            if (r0 != 0) goto L_0x0233
            int r0 = oOOO0O0O.o00000Oo.C1105OooOoo0.NonZero
        L_0x0230:
            r21 = r0
            goto L_0x0238
        L_0x0233:
            int r0 = oOOO0O0O.o00000Oo.C1105OooOoo0.EvenOdd
            goto L_0x0230
        L_0x0238:
            r13 = r32
            r13.Wja3o2vx62(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x0294
        L_0x023e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No path data available"
            r0.<init>(r1)
            throw r0
        L_0x0246:
            java.lang.String r6 = "clip-path"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x024f
            goto L_0x0294
        L_0x024f:
            int[] r4 = oOOO0O0O.o0000.Wja3o2vx62.Wja3o2vx62()
            android.content.res.TypedArray r1 = r0.SJowARcXwM(r1, r3, r2, r4)
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.eyd3OXAZgV()
            java.lang.String r2 = r1.getString(r2)
            int r3 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r3)
            if (r2 != 0) goto L_0x026a
            r12 = r10
            goto L_0x026b
        L_0x026a:
            r12 = r2
        L_0x026b:
            int r2 = oOOO0O0O.o0000.Wja3o2vx62.DxDJysLV5r()
            java.lang.String r2 = r1.getString(r2)
            int r3 = r1.getChangingConfigurations()
            r0.OyIbF7L6XB(r3)
            java.util.List r20 = oOOO0O0O.o00000oo.C1164OooOoO.HISPj7KHQ7(r2)
            r1.recycle()
            r16 = 1065353216(0x3f800000, float:1.0)
            r17 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r11 = r32
            r11.HISPj7KHQ7(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r0 = r33 + 1
            return r0
        L_0x0294:
            return r33
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000.eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.o0000.HISPj7KHQ7, android.content.res.Resources, android.util.AttributeSet, android.content.res.Resources$Theme, oOOO0O0O.o00000oo.DxDJysLV5r, int):int");
    }
}
