package oOOO0O0O.o000OOoO;

import android.util.TypedValue;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final ThreadLocal<TypedValue> sTempTypedValue = new ThreadLocal<>();

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0016  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList HISPj7KHQ7(android.content.res.Resources r4, android.content.res.XmlResourceParser r5, android.content.res.Resources.Theme r6) {
        /*
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r5)
        L_0x0004:
            int r1 = r5.next()
            r2 = 2
            if (r1 == r2) goto L_0x000f
            r3 = 1
            if (r1 == r3) goto L_0x000f
            goto L_0x0004
        L_0x000f:
            if (r1 != r2) goto L_0x0016
            android.content.res.ColorStateList r4 = Wja3o2vx62(r4, r5, r0, r6)
            return r4
        L_0x0016:
            org.xmlpull.v1.XmlPullParserException r4 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r5 = "No start tag found"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.eyd3OXAZgV.HISPj7KHQ7(android.content.res.Resources, android.content.res.XmlResourceParser, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }

    /* JADX WARNING: type inference failed for: r7v12, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x015e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList Wja3o2vx62(android.content.res.Resources r18, android.content.res.XmlResourceParser r19, android.util.AttributeSet r20, android.content.res.Resources.Theme r21) {
        /*
            r0 = r18
            r1 = r20
            r2 = r21
            java.lang.String r3 = r19.getName()
            java.lang.String r4 = "selector"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0196
            int r3 = r19.getDepth()
            r4 = 1
            int r3 = r3 + r4
            r5 = 20
            int[][] r6 = new int[r5][]
            int[] r5 = new int[r5]
            r7 = 0
            r8 = r7
        L_0x0020:
            int r9 = r19.next()
            if (r9 == r4) goto L_0x0185
            int r10 = r19.getDepth()
            r11 = 3
            if (r10 >= r3) goto L_0x002f
            if (r9 == r11) goto L_0x0185
        L_0x002f:
            r12 = 2
            if (r9 != r12) goto L_0x0182
            if (r10 > r3) goto L_0x0182
            java.lang.String r9 = r19.getName()
            java.lang.String r10 = "item"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0042
            goto L_0x0182
        L_0x0042:
            int[] r9 = oOOO0O0O.o000OO0o.C1422HISPj7KHQ7.HISPj7KHQ7
            if (r2 != 0) goto L_0x004b
            android.content.res.TypedArray r9 = r0.obtainAttributes(r1, r9)
            goto L_0x004f
        L_0x004b:
            android.content.res.TypedArray r9 = r2.obtainStyledAttributes(r1, r9, r7, r7)
        L_0x004f:
            r10 = -1
            int r13 = r9.getResourceId(r7, r10)
            r14 = -65281(0xffffffffffff00ff, float:NaN)
            r15 = 31
            if (r13 == r10) goto L_0x008e
            java.lang.ThreadLocal<android.util.TypedValue> r10 = sTempTypedValue
            java.lang.Object r16 = r10.get()
            android.util.TypedValue r16 = (android.util.TypedValue) r16
            if (r16 != 0) goto L_0x006e
            android.util.TypedValue r12 = new android.util.TypedValue
            r12.<init>()
            r10.set(r12)
            goto L_0x0070
        L_0x006e:
            r12 = r16
        L_0x0070:
            r0.getValue(r13, r12, r4)
            int r10 = r12.type
            r12 = 28
            if (r10 < r12) goto L_0x007c
            if (r10 > r15) goto L_0x007c
            goto L_0x008e
        L_0x007c:
            android.content.res.XmlResourceParser r10 = r0.getXml(r13)     // Catch:{ Exception -> 0x0089 }
            android.content.res.ColorStateList r10 = HISPj7KHQ7(r0, r10, r2)     // Catch:{ Exception -> 0x0089 }
            int r10 = r10.getDefaultColor()     // Catch:{ Exception -> 0x0089 }
            goto L_0x0092
        L_0x0089:
            int r10 = r9.getColor(r7, r14)
            goto L_0x0092
        L_0x008e:
            int r10 = r9.getColor(r7, r14)
        L_0x0092:
            boolean r12 = r9.hasValue(r4)
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r12 == 0) goto L_0x009f
            float r11 = r9.getFloat(r4, r13)
            goto L_0x00ab
        L_0x009f:
            boolean r12 = r9.hasValue(r11)
            if (r12 == 0) goto L_0x00aa
            float r11 = r9.getFloat(r11, r13)
            goto L_0x00ab
        L_0x00aa:
            r11 = r13
        L_0x00ab:
            int r12 = android.os.Build.VERSION.SDK_INT
            r14 = 4
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r12 < r15) goto L_0x00be
            r12 = 2
            boolean r15 = r9.hasValue(r12)
            if (r15 == 0) goto L_0x00be
            float r4 = r9.getFloat(r12, r4)
            goto L_0x00c2
        L_0x00be:
            float r4 = r9.getFloat(r14, r4)
        L_0x00c2:
            r9.recycle()
            int r9 = r20.getAttributeCount()
            int[] r12 = new int[r9]
            r14 = r7
            r15 = r14
        L_0x00cd:
            if (r15 >= r9) goto L_0x00fd
            int r13 = r1.getAttributeNameResource(r15)
            r7 = 16843173(0x10101a5, float:2.3694738E-38)
            if (r13 == r7) goto L_0x00f5
            r7 = 16843551(0x101031f, float:2.3695797E-38)
            if (r13 == r7) goto L_0x00f5
            r7 = 2130968662(0x7f040056, float:1.7545984E38)
            if (r13 == r7) goto L_0x00f5
            r7 = 2130969343(0x7f0402ff, float:1.7547365E38)
            if (r13 == r7) goto L_0x00f5
            int r7 = r14 + 1
            r0 = 0
            boolean r17 = r1.getAttributeBooleanValue(r15, r0)
            if (r17 == 0) goto L_0x00f1
            goto L_0x00f2
        L_0x00f1:
            int r13 = -r13
        L_0x00f2:
            r12[r14] = r13
            r14 = r7
        L_0x00f5:
            int r15 = r15 + 1
            r0 = r18
            r7 = 0
            r13 = 1065353216(0x3f800000, float:1.0)
            goto L_0x00cd
        L_0x00fd:
            int[] r0 = android.util.StateSet.trimStateSet(r12, r14)
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x0110
            r7 = 1120403456(0x42c80000, float:100.0)
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x0110
            r7 = 1
        L_0x010d:
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0112
        L_0x0110:
            r7 = 0
            goto L_0x010d
        L_0x0112:
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 != 0) goto L_0x0119
            if (r7 != 0) goto L_0x0119
            goto L_0x0144
        L_0x0119:
            int r9 = android.graphics.Color.alpha(r10)
            float r9 = (float) r9
            float r9 = r9 * r11
            r11 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 + r11
            int r9 = (int) r9
            r11 = 255(0xff, float:3.57E-43)
            r12 = 0
            int r9 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooO0O0(r9, r12, r11)
            if (r7 == 0) goto L_0x013c
            oOOO0O0O.o000OOoO.HISPj7KHQ7 r7 = oOOO0O0O.o000OOoO.HISPj7KHQ7.HISPj7KHQ7(r10)
            float r10 = r7.DxDJysLV5r()
            float r7 = r7.eyd3OXAZgV()
            int r10 = oOOO0O0O.o000OOoO.HISPj7KHQ7.BsUTWEAMAI(r10, r7, r4)
        L_0x013c:
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r4 = r4 & r10
            int r7 = r9 << 24
            r10 = r4 | r7
        L_0x0144:
            int r4 = r8 + 1
            int r7 = r5.length
            r9 = 8
            if (r4 <= r7) goto L_0x0159
            r7 = 4
            if (r8 > r7) goto L_0x0150
            r7 = r9
            goto L_0x0152
        L_0x0150:
            int r7 = r8 * 2
        L_0x0152:
            int[] r7 = new int[r7]
            r11 = 0
            java.lang.System.arraycopy(r5, r11, r7, r11, r8)
            r5 = r7
        L_0x0159:
            r5[r8] = r10
            int r7 = r6.length
            if (r4 <= r7) goto L_0x0177
            java.lang.Class r7 = r6.getClass()
            java.lang.Class r7 = r7.getComponentType()
            r10 = 4
            if (r8 > r10) goto L_0x016a
            goto L_0x016c
        L_0x016a:
            int r9 = r8 * 2
        L_0x016c:
            java.lang.Object r7 = java.lang.reflect.Array.newInstance(r7, r9)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r9 = 0
            java.lang.System.arraycopy(r6, r9, r7, r9, r8)
            r6 = r7
        L_0x0177:
            r6[r8] = r0
            int[][] r6 = (int[][]) r6
            r0 = r18
            r8 = r4
        L_0x017e:
            r4 = 1
            r7 = 0
            goto L_0x0020
        L_0x0182:
            r0 = r18
            goto L_0x017e
        L_0x0185:
            int[] r0 = new int[r8]
            int[][] r1 = new int[r8][]
            r2 = 0
            java.lang.System.arraycopy(r5, r2, r0, r2, r8)
            java.lang.System.arraycopy(r6, r2, r1, r2, r8)
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            r2.<init>(r1, r0)
            return r2
        L_0x0196:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r19.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid color state list tag "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.eyd3OXAZgV.Wja3o2vx62(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }
}
