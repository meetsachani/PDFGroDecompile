package oOOO0O0O.o0000OoO;

/* renamed from: oOOO0O0O.o0000OoO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C1273DxDJysLV5r {
    private static final String errorMessage = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG";

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.o00000Oo.OooOOo0} */
    /* JADX WARNING: type inference failed for: r0v9, types: [androidx.compose.ui.graphics.vector.DxDJysLV5r] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final androidx.compose.ui.graphics.painter.HISPj7KHQ7 HISPj7KHQ7(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r27, int r28) {
        /*
            r0 = r28
            r1 = r27
            androidx.compose.runtime.DxDJysLV5r r1 = (androidx.compose.runtime.DxDJysLV5r) r1
            r2 = 473971343(0x1c403a8f, float:6.3603156E-22)
            r1.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.DxDJysLV5r()
            java.lang.Object r2 = r1.OooOOOO(r2)
            android.content.Context r2 = (android.content.Context) r2
            android.content.res.Resources r9 = r2.getResources()
            r3 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r1.o0ooOO0(r3)
            java.lang.Object r3 = r1.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x0032
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r1.o000000(r3)
        L_0x0032:
            r10 = 0
            r1.OooOo(r10)
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            r11 = 1
            r9.getValue(r0, r3, r11)
            java.lang.CharSequence r3 = r3.string
            java.lang.String r4 = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG"
            if (r3 == 0) goto L_0x0223
            java.lang.String r5 = ".xml"
            boolean r5 = oOOO0O0O.oO0oOo00.OooOO0.o000000O(r3, r5)
            if (r5 != r11) goto L_0x0223
            r3 = -738265321(0xffffffffd3fef717, float:-2.19013435E12)
            r1.o0ooOO0(r3)
            android.content.res.Resources$Theme r2 = r2.getTheme()
            java.lang.String r3 = "context.theme"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            r3 = 2112503116(0x7dea3d4c, float:3.8919703E37)
            r1.o0ooOO0(r3)
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.BsUTWEAMAI()
            java.lang.Object r3 = r1.OooOOOO(r3)
            r12 = r3
            oOOO0O0O.o0000OoO.eyd3OXAZgV r12 = (oOOO0O0O.o0000OoO.C1276eyd3OXAZgV) r12
            oOOO0O0O.o0000OoO.Wja3o2vx62 r13 = new oOOO0O0O.o0000OoO.Wja3o2vx62
            r13.<init>(r2, r0)
            oOOO0O0O.o0000OoO.HISPj7KHQ7 r3 = r12.Wja3o2vx62(r13)
            if (r3 != 0) goto L_0x0214
            android.content.res.XmlResourceParser r0 = r9.getXml(r0)
            java.lang.String r3 = "res.getXml(id)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            int r3 = r0.next()
        L_0x0082:
            r5 = 2
            if (r3 == r5) goto L_0x008c
            if (r3 == r11) goto L_0x008c
            int r3 = r0.next()
            goto L_0x0082
        L_0x008c:
            if (r3 != r5) goto L_0x020c
            java.lang.String r3 = r0.getName()
            java.lang.String r6 = "vector"
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r6)
            if (r3 == 0) goto L_0x0206
            android.util.AttributeSet r14 = android.util.Xml.asAttributeSet(r0)
            oOOO0O0O.o0000.HISPj7KHQ7 r15 = new oOOO0O0O.o0000.HISPj7KHQ7
            r15.<init>(r0)
            java.lang.String r3 = "attrs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r3)
            int[] r3 = oOOO0O0O.o0000.Wja3o2vx62.OooOo0o()
            android.content.res.TypedArray r3 = r15.SJowARcXwM(r9, r2, r14, r3)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.HISPj7KHQ7()
            boolean r25 = r15.Wja3o2vx62(r3, r4)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOoO0()
            java.lang.String r6 = "viewportWidth"
            r7 = 0
            float r20 = r15.BsUTWEAMAI(r3, r6, r4, r7)
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOo()
            java.lang.String r6 = "viewportHeight"
            float r21 = r15.BsUTWEAMAI(r3, r6, r4, r7)
            int r4 = (r20 > r7 ? 1 : (r20 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x01eb
            int r4 = (r21 > r7 ? 1 : (r21 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x01d0
            int r4 = oOOO0O0O.o0000.Wja3o2vx62.OooOoO()
            float r4 = r3.getDimension(r4, r7)
            int r6 = r3.getChangingConfigurations()
            r15.OyIbF7L6XB(r6)
            int r6 = oOOO0O0O.o0000.Wja3o2vx62.OooO0o0()
            float r6 = r3.getDimension(r6, r7)
            int r7 = r3.getChangingConfigurations()
            r15.OyIbF7L6XB(r7)
            int r7 = oOOO0O0O.o0000.Wja3o2vx62.OooOo0()
            boolean r7 = r3.hasValue(r7)
            if (r7 == 0) goto L_0x012c
            android.util.TypedValue r7 = new android.util.TypedValue
            r7.<init>()
            int r8 = oOOO0O0O.o0000.Wja3o2vx62.OooOo0()
            r3.getValue(r8, r7)
            int r7 = r7.type
            if (r7 != r5) goto L_0x0114
            long r7 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
        L_0x0111:
            r22 = r7
            goto L_0x0131
        L_0x0114:
            int r5 = oOOO0O0O.o0000.Wja3o2vx62.OooOo0()
            android.content.res.ColorStateList r5 = r15.eyd3OXAZgV(r3, r2, r5)
            if (r5 == 0) goto L_0x0127
            int r5 = r5.getDefaultColor()
            long r7 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoO0(r5)
            goto L_0x0111
        L_0x0127:
            long r7 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            goto L_0x0111
        L_0x012c:
            long r7 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            goto L_0x0111
        L_0x0131:
            int r5 = oOOO0O0O.o0000.Wja3o2vx62.OooOo0O()
            r7 = -1
            int r5 = r3.getInt(r5, r7)
            int r8 = r3.getChangingConfigurations()
            r15.OyIbF7L6XB(r8)
            r8 = 3
            if (r5 == r7) goto L_0x0175
            if (r5 == r8) goto L_0x0170
            r7 = 5
            if (r5 == r7) goto L_0x016b
            r7 = 9
            if (r5 == r7) goto L_0x0166
            switch(r5) {
                case 14: goto L_0x0161;
                case 15: goto L_0x015c;
                case 16: goto L_0x0157;
                default: goto L_0x0150;
            }
        L_0x0150:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.SrcIn
        L_0x0154:
            r24 = r5
            goto L_0x017a
        L_0x0157:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.Plus
            goto L_0x0154
        L_0x015c:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.Screen
            goto L_0x0154
        L_0x0161:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.Modulate
            goto L_0x0154
        L_0x0166:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.SrcAtop
            goto L_0x0154
        L_0x016b:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.SrcIn
            goto L_0x0154
        L_0x0170:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.SrcOver
            goto L_0x0154
        L_0x0175:
            int r5 = oOOO0O0O.o00000Oo.OooO00o.SrcIn
            goto L_0x0154
        L_0x017a:
            android.util.DisplayMetrics r5 = r9.getDisplayMetrics()
            float r5 = r5.density
            float r18 = r4 / r5
            android.util.DisplayMetrics r4 = r9.getDisplayMetrics()
            float r4 = r4.density
            float r19 = r6 / r4
            r3.recycle()
            oOOO0O0O.o00000oo.DxDJysLV5r r26 = new oOOO0O0O.o00000oo.DxDJysLV5r
            java.lang.String r17 = ""
            r16 = r26
            r16.<init>(r17, r18, r19, r20, r21, r22, r24, r25)
            r16 = r10
        L_0x0198:
            int r3 = r0.getEventType()
            if (r3 == r11) goto L_0x01bf
            int r3 = r0.getDepth()
            if (r3 >= r11) goto L_0x01ab
            int r3 = r0.getEventType()
            if (r3 != r8) goto L_0x01ab
            goto L_0x01bf
        L_0x01ab:
            r3 = r15
            r4 = r9
            r5 = r14
            r6 = r2
            r7 = r26
            r17 = r8
            r8 = r16
            int r16 = oOOO0O0O.o0000.eyd3OXAZgV.HISPj7KHQ7(r3, r4, r5, r6, r7, r8)
            r0.next()
            r8 = r17
            goto L_0x0198
        L_0x01bf:
            oOOO0O0O.o0000OoO.HISPj7KHQ7 r3 = new oOOO0O0O.o0000OoO.HISPj7KHQ7
            oOOO0O0O.o00000oo.BsUTWEAMAI r0 = r26.DxDJysLV5r()
            int r2 = r15.HISPj7KHQ7()
            r3.<init>(r0, r2)
            r12.DxDJysLV5r(r13, r3)
            goto L_0x0214
        L_0x01d0:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<VectorGraphic> tag requires viewportHeight > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01eb:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<VectorGraphic> tag requires viewportWidth > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0206:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L_0x020c:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
        L_0x0214:
            oOOO0O0O.o00000oo.BsUTWEAMAI r0 = r3.Wja3o2vx62()
            r1.OooOo(r10)
            androidx.compose.ui.graphics.vector.DxDJysLV5r r0 = androidx.compose.ui.graphics.vector.eyd3OXAZgV.DxDJysLV5r(r0, r1)
            r1.OooOo(r10)
            goto L_0x0284
        L_0x0223:
            r2 = -738265196(0xffffffffd3fef794, float:-2.19015073E12)
            r1.o0ooOO0(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r28)
            r5 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r1.o0ooOO0(r5)
            boolean r3 = r1.OooO0oO(r3)
            boolean r2 = r1.OooO0oO(r2)
            r2 = r2 | r3
            java.lang.Object r3 = r1.OooooOo()
            if (r2 != 0) goto L_0x0248
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x0262
        L_0x0248:
            r2 = 0
            android.graphics.drawable.Drawable r0 = r9.getDrawable(r0, r2)     // Catch:{ all -> 0x0290 }
            if (r0 == 0) goto L_0x0288
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0     // Catch:{ all -> 0x0290 }
            android.graphics.Bitmap r0 = r0.getBitmap()     // Catch:{ all -> 0x0290 }
            java.lang.String r2 = "res.getDrawable(id, null…as BitmapDrawable).bitmap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)     // Catch:{ all -> 0x0290 }
            oOOO0O0O.o00000Oo.DxDJysLV5r r3 = new oOOO0O0O.o00000Oo.DxDJysLV5r     // Catch:{ all -> 0x0290 }
            r3.<init>(r0)     // Catch:{ all -> 0x0290 }
            r1.o000000(r3)
        L_0x0262:
            r1.OooOo(r10)
            r5 = r3
            oOOO0O0O.o00000Oo.OooOOo0 r5 = (oOOO0O0O.o00000Oo.C1096OooOOo0) r5
            oOOO0O0O.o00000oO.HISPj7KHQ7 r0 = new oOOO0O0O.o00000oO.HISPj7KHQ7
            long r6 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.Zero
            r2 = r5
            oOOO0O0O.o00000Oo.DxDJysLV5r r2 = (oOOO0O0O.o00000Oo.C1087DxDJysLV5r) r2
            int r3 = r2.DxDJysLV5r()
            int r2 = r2.eyd3OXAZgV()
            long r8 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.eyd3OXAZgV(r3, r2)
            r4 = r0
            r4.<init>(r5, r6, r8)
            r1.OooOo(r10)
        L_0x0284:
            r1.OooOo(r10)
            return r0
        L_0x0288:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ all -> 0x0290 }
            java.lang.String r1 = "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"
            r0.<init>(r1)     // Catch:{ all -> 0x0290 }
            throw r0     // Catch:{ all -> 0x0290 }
        L_0x0290:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000OoO.C1273DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.o00oO0o.cWbN6pumKk, int):androidx.compose.ui.graphics.painter.HISPj7KHQ7");
    }
}
