package oOOO0O0O.o000OOoO;

import android.content.res.ColorStateList;
import android.graphics.Shader;

public final class DxDJysLV5r {
    private static final String LOG_TAG = "ComplexColorCompat";
    private int mColor;
    private final ColorStateList mColorStateList;
    private final Shader mShader;

    public DxDJysLV5r(Shader shader, ColorStateList colorStateList, int i) {
        this.mShader = shader;
        this.mColorStateList = colorStateList;
        this.mColor = i;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r15v14, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r3v6 */
    /* JADX WARNING: type inference failed for: r10v21, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01ca, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o000OOoO.DxDJysLV5r HISPj7KHQ7(int r29, android.content.res.Resources.Theme r30, android.content.res.Resources r31) {
        /*
            r0 = r30
            r1 = r31
            java.lang.String r2 = "gradient"
            r3 = r29
            android.content.res.XmlResourceParser r3 = r1.getXml(r3)
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r3)
        L_0x0010:
            int r5 = r3.next()
            r6 = 2
            r7 = 1
            if (r5 == r6) goto L_0x001b
            if (r5 == r7) goto L_0x001b
            goto L_0x0010
        L_0x001b:
            if (r5 != r6) goto L_0x028d
            java.lang.String r5 = r3.getName()
            r5.getClass()
            r8 = 0
            boolean r9 = r5.equals(r2)
            if (r9 != 0) goto L_0x005f
            java.lang.String r2 = "selector"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x0041
            android.content.res.ColorStateList r0 = oOOO0O0O.o000OOoO.eyd3OXAZgV.Wja3o2vx62(r1, r3, r4, r0)
            oOOO0O0O.o000OOoO.DxDJysLV5r r1 = new oOOO0O0O.o000OOoO.DxDJysLV5r
            int r2 = r0.getDefaultColor()
            r1.<init>(r8, r0, r2)
            return r1
        L_0x0041:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": unsupported complex color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x005f:
            java.lang.String r5 = r3.getName()
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x026f
            int[] r2 = oOOO0O0O.o000OO0o.C1422HISPj7KHQ7.DxDJysLV5r
            android.content.res.TypedArray r2 = oOOO0O0O.o000OOoO.C1448OooO0oo.BsUTWEAMAI(r1, r0, r4, r2)
            java.lang.String r5 = "startX"
            boolean r5 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r5)
            r9 = 0
            if (r5 != 0) goto L_0x007a
            r11 = r9
            goto L_0x0081
        L_0x007a:
            r5 = 8
            float r5 = r2.getFloat(r5, r9)
            r11 = r5
        L_0x0081:
            java.lang.String r5 = "startY"
            boolean r5 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r5)
            if (r5 != 0) goto L_0x008b
            r12 = r9
            goto L_0x0092
        L_0x008b:
            r5 = 9
            float r5 = r2.getFloat(r5, r9)
            r12 = r5
        L_0x0092:
            java.lang.String r5 = "endX"
            boolean r5 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r5)
            if (r5 != 0) goto L_0x009c
            r13 = r9
            goto L_0x00a3
        L_0x009c:
            r5 = 10
            float r5 = r2.getFloat(r5, r9)
            r13 = r5
        L_0x00a3:
            java.lang.String r5 = "endY"
            boolean r5 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r5)
            if (r5 != 0) goto L_0x00ad
            r14 = r9
            goto L_0x00b4
        L_0x00ad:
            r5 = 11
            float r5 = r2.getFloat(r5, r9)
            r14 = r5
        L_0x00b4:
            java.lang.String r5 = "centerX"
            boolean r5 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r5)
            r10 = 3
            if (r5 != 0) goto L_0x00bf
            r5 = r9
            goto L_0x00c3
        L_0x00bf:
            float r5 = r2.getFloat(r10, r9)
        L_0x00c3:
            java.lang.String r15 = "centerY"
            boolean r15 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r15)
            if (r15 != 0) goto L_0x00cd
            r15 = r9
            goto L_0x00d2
        L_0x00cd:
            r15 = 4
            float r15 = r2.getFloat(r15, r9)
        L_0x00d2:
            java.lang.String r8 = "type"
            boolean r8 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r8)
            r10 = 0
            if (r8 != 0) goto L_0x00dd
            r8 = r10
            goto L_0x00e1
        L_0x00dd:
            int r8 = r2.getInt(r6, r10)
        L_0x00e1:
            java.lang.String r6 = "startColor"
            boolean r6 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r6)
            if (r6 != 0) goto L_0x00eb
            r6 = r10
            goto L_0x00ef
        L_0x00eb:
            int r6 = r2.getColor(r10, r10)
        L_0x00ef:
            java.lang.String r9 = "centerColor"
            boolean r19 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r9)
            boolean r9 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r9)
            if (r9 != 0) goto L_0x00fd
            r9 = r10
            goto L_0x0102
        L_0x00fd:
            r9 = 7
            int r9 = r2.getColor(r9, r10)
        L_0x0102:
            java.lang.String r7 = "endColor"
            boolean r7 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r7)
            if (r7 != 0) goto L_0x010c
            r7 = r10
            goto L_0x0113
        L_0x010c:
            r7 = 1
            int r21 = r2.getColor(r7, r10)
            r7 = r21
        L_0x0113:
            java.lang.String r10 = "tileMode"
            boolean r10 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r10)
            if (r10 != 0) goto L_0x011f
            r22 = r5
            r5 = 0
            goto L_0x0128
        L_0x011f:
            r10 = 6
            r22 = r5
            r5 = 0
            int r10 = r2.getInt(r10, r5)
            r5 = r10
        L_0x0128:
            java.lang.String r10 = "gradientRadius"
            boolean r10 = oOOO0O0O.o000OOoO.C1448OooO0oo.DxDJysLV5r(r3, r10)
            if (r10 != 0) goto L_0x0134
            r23 = r15
            r10 = 0
            goto L_0x013c
        L_0x0134:
            r10 = 5
            r23 = r15
            r15 = 0
            float r10 = r2.getFloat(r10, r15)
        L_0x013c:
            r2.recycle()
            int r2 = r3.getDepth()
            r15 = 1
            int r2 = r2 + r15
            java.util.ArrayList r15 = new java.util.ArrayList
            r24 = r10
            r10 = 20
            r15.<init>(r10)
            r25 = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r10)
        L_0x0155:
            int r10 = r3.next()
            r26 = r13
            r13 = 1
            if (r10 == r13) goto L_0x01cb
            int r13 = r3.getDepth()
            r27 = r12
            if (r13 >= r2) goto L_0x0169
            r12 = 3
            if (r10 == r12) goto L_0x01cd
        L_0x0169:
            r12 = 2
            if (r10 == r12) goto L_0x0171
        L_0x016c:
            r13 = r26
            r12 = r27
            goto L_0x0155
        L_0x0171:
            if (r13 > r2) goto L_0x016c
            java.lang.String r10 = r3.getName()
            java.lang.String r12 = "item"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L_0x0180
            goto L_0x016c
        L_0x0180:
            int[] r10 = oOOO0O0O.o000OO0o.C1422HISPj7KHQ7.BsUTWEAMAI
            android.content.res.TypedArray r10 = oOOO0O0O.o000OOoO.C1448OooO0oo.BsUTWEAMAI(r1, r0, r4, r10)
            r12 = 0
            boolean r13 = r10.hasValue(r12)
            r12 = 1
            boolean r20 = r10.hasValue(r12)
            if (r13 == 0) goto L_0x01b0
            if (r20 == 0) goto L_0x01b0
            r13 = 0
            int r21 = r10.getColor(r13, r13)
            r13 = 0
            float r28 = r10.getFloat(r12, r13)
            r10.recycle()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r21)
            r14.add(r10)
            java.lang.Float r10 = java.lang.Float.valueOf(r28)
            r15.add(r10)
            goto L_0x016c
        L_0x01b0:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01cb:
            r27 = r12
        L_0x01cd:
            int r0 = r14.size()
            if (r0 <= 0) goto L_0x01d9
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r0.<init>((java.util.ArrayList) r14, (java.util.ArrayList) r15)
            goto L_0x01da
        L_0x01d9:
            r0 = 0
        L_0x01da:
            if (r0 == 0) goto L_0x01de
        L_0x01dc:
            r1 = 1
            goto L_0x01ec
        L_0x01de:
            if (r19 == 0) goto L_0x01e6
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r0.<init>((int) r6, (int) r9, (int) r7)
            goto L_0x01dc
        L_0x01e6:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r0 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r0.<init>((int) r6, (int) r7)
            goto L_0x01dc
        L_0x01ec:
            if (r8 == r1) goto L_0x022c
            r2 = 2
            if (r8 == r2) goto L_0x0219
            android.graphics.LinearGradient r3 = new android.graphics.LinearGradient
            if (r5 == r1) goto L_0x01ff
            if (r5 == r2) goto L_0x01fc
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L_0x01f9:
            r17 = r1
            goto L_0x0202
        L_0x01fc:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x01f9
        L_0x01ff:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x01f9
        L_0x0202:
            java.lang.Object r1 = r0.o0000OO
            r15 = r1
            int[] r15 = (int[]) r15
            java.lang.Object r0 = r0.o0000OOO
            r16 = r0
            float[] r16 = (float[]) r16
            r1 = 0
            r10 = r3
            r12 = r27
            r13 = r26
            r14 = r25
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x0260
        L_0x0219:
            r1 = 0
            android.graphics.SweepGradient r3 = new android.graphics.SweepGradient
            java.lang.Object r2 = r0.o0000OO
            int[] r2 = (int[]) r2
            java.lang.Object r0 = r0.o0000OOO
            float[] r0 = (float[]) r0
            r9 = r22
            r15 = r23
            r3.<init>(r9, r15, r2, r0)
            goto L_0x0260
        L_0x022c:
            r9 = r22
            r15 = r23
            r1 = 0
            r2 = 0
            int r2 = (r24 > r2 ? 1 : (r24 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0267
            android.graphics.RadialGradient r3 = new android.graphics.RadialGradient
            r2 = 1
            if (r5 == r2) goto L_0x0246
            r2 = 2
            if (r5 == r2) goto L_0x0243
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.CLAMP
        L_0x0240:
            r21 = r2
            goto L_0x0249
        L_0x0243:
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x0240
        L_0x0246:
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x0240
        L_0x0249:
            java.lang.Object r2 = r0.o0000OO
            r19 = r2
            int[] r19 = (int[]) r19
            java.lang.Object r0 = r0.o0000OOO
            r20 = r0
            float[] r20 = (float[]) r20
            r0 = r15
            r15 = r3
            r16 = r9
            r17 = r0
            r18 = r24
            r15.<init>(r16, r17, r18, r19, r20, r21)
        L_0x0260:
            oOOO0O0O.o000OOoO.DxDJysLV5r r0 = new oOOO0O0O.o000OOoO.DxDJysLV5r
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
        L_0x0267:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "<gradient> tag requires 'gradientRadius' attribute with radial type"
            r0.<init>(r1)
            throw r0
        L_0x026f:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid gradient color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x028d:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.DxDJysLV5r.HISPj7KHQ7(int, android.content.res.Resources$Theme, android.content.res.Resources):oOOO0O0O.o000OOoO.DxDJysLV5r");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.mColorStateList;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean BsUTWEAMAI() {
        /*
            r1 = this;
            android.graphics.Shader r0 = r1.mShader
            if (r0 != 0) goto L_0x0010
            android.content.res.ColorStateList r0 = r1.mColorStateList
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.DxDJysLV5r.BsUTWEAMAI():boolean");
    }

    public final boolean DxDJysLV5r() {
        return this.mShader != null;
    }

    public final boolean R7N8DF4OVS(int[] iArr) {
        if (BsUTWEAMAI()) {
            ColorStateList colorStateList = this.mColorStateList;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.mColor) {
                this.mColor = colorForState;
                return true;
            }
        }
        return false;
    }

    public final boolean SJowARcXwM() {
        return DxDJysLV5r() || this.mColor != 0;
    }

    public final int Wja3o2vx62() {
        return this.mColor;
    }

    public final void cWbN6pumKk(int i) {
        this.mColor = i;
    }

    public final Shader eyd3OXAZgV() {
        return this.mShader;
    }
}
