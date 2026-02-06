package oOOO0O0O.o0ooo0oo;

import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.itextpdf.text.xml.xmp.XmpBasicSchema;
import com.itextpdf.xmp.XMPException;
import java.util.GregorianCalendar;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooo0o.C6830HISPj7KHQ7;
import oOOO0O0O.o0oooO0.C6852eyd3OXAZgV;
import oOOO0O0O.o0oooO00.C6853HISPj7KHQ7;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO00o  reason: case insensitive filesystem */
public final class C6836OooO00o implements Cloneable {
    private static final int VALUE_BASE64 = 7;
    private static final int VALUE_BOOLEAN = 1;
    private static final int VALUE_CALENDAR = 6;
    private static final int VALUE_DATE = 5;
    private static final int VALUE_DOUBLE = 4;
    private static final int VALUE_INTEGER = 2;
    private static final int VALUE_LONG = 3;
    private static final int VALUE_STRING = 0;
    private String packetHeader = null;
    private C6838OooO0OO tree = new C6838OooO0OO((String) null, (String) null, (C6852eyd3OXAZgV) null);

    public static void BsUTWEAMAI(C6838OooO0OO oooO0OO, Object obj, C6852eyd3OXAZgV eyd3oxazgv) {
        String str;
        oooO0OO.OooO0Oo().OooO00o(eyd3oxazgv);
        if (!oooO0OO.OooO0Oo().OyIbF7L6XB()) {
            String str2 = null;
            if (obj == null) {
                str = null;
            } else if (obj instanceof Boolean) {
                str = ((Boolean) obj).booleanValue() ? "True" : "False";
            } else if (obj instanceof Integer) {
                str = String.valueOf(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                str = String.valueOf(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                str = String.valueOf(((Double) obj).doubleValue());
            } else if (obj instanceof C6843OyIbF7L6XB) {
                str = OooO0O0.OooOoO0((C6843OyIbF7L6XB) obj);
            } else if (obj instanceof GregorianCalendar) {
                int i = C6830HISPj7KHQ7.HISPj7KHQ7;
                str = OooO0O0.OooOoO0(new C6843OyIbF7L6XB((GregorianCalendar) obj));
            } else {
                str = obj instanceof byte[] ? new String(C6835HISPj7KHQ7.HISPj7KHQ7((byte[]) obj)) : obj.toString();
            }
            if (str != null) {
                int i2 = C6845SJowARcXwM.HISPj7KHQ7;
                StringBuffer stringBuffer = new StringBuffer(str);
                for (int i3 = 0; i3 < stringBuffer.length(); i3++) {
                    if (C6845SJowARcXwM.HISPj7KHQ7(stringBuffer.charAt(i3))) {
                        stringBuffer.setCharAt(i3, ' ');
                    }
                }
                str2 = stringBuffer.toString();
            }
            if (!oooO0OO.OooO0Oo().DxDJysLV5r(32) || !"xml:lang".equals(oooO0OO.OooO0OO())) {
                oooO0OO.OooOoo0(str2);
            } else {
                oooO0OO.OooOoo0(C6845SJowARcXwM.BsUTWEAMAI(str2));
            }
        } else if (obj == null || obj.toString().length() <= 0) {
            oooO0OO.OooOOo();
        } else {
            throw new XMPException("Composite nodes can't have values", 102);
        }
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009e, code lost:
        throw new com.itextpdf.xmp.XMPException("Language qualifier must be first", 102);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0117, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x019b, code lost:
        if (r7 != false) goto L_0x019d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01bd, code lost:
        if (r7 != false) goto L_0x019d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0239  */
    /* JADX WARNING: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(java.lang.String r19, java.lang.String r20, java.lang.String r21) {
        /*
            r18 = this;
            r0 = r21
            java.lang.String r1 = "http://purl.org/dc/elements/1.1/"
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OyIbF7L6XB(r1)
            int r2 = r19.length()
            if (r2 == 0) goto L_0x024d
            java.lang.String r2 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.BsUTWEAMAI(r20)
            java.lang.String r4 = "x-default"
            java.lang.String r5 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.BsUTWEAMAI(r4)
            r6 = r19
            oOOO0O0O.o0oooO00.HISPj7KHQ7 r1 = oOOO0O0O.o0OoooOo.C5505OooOOO0.ooOO(r1, r6)
            r6 = r18
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = r6.tree
            oOOO0O0O.o0oooO0.eyd3OXAZgV r8 = new oOOO0O0O.o0oooO0.eyd3OXAZgV
            r9 = 7680(0x1e00, float:1.0762E-41)
            r8.<init>(r9)
            r9 = 1
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0O(r7, r1, r9, r8)
            r7 = 102(0x66, float:1.43E-43)
            if (r1 == 0) goto L_0x0245
            oOOO0O0O.o0oooO0.eyd3OXAZgV r8 = r1.OooO0Oo()
            r10 = 4096(0x1000, float:5.74E-42)
            boolean r8 = r8.DxDJysLV5r(r10)
            if (r8 != 0) goto L_0x005f
            boolean r8 = r1.OooOO0()
            if (r8 != 0) goto L_0x0057
            oOOO0O0O.o0oooO0.eyd3OXAZgV r8 = r1.OooO0Oo()
            r11 = 2048(0x800, float:2.87E-42)
            boolean r8 = r8.DxDJysLV5r(r11)
            if (r8 == 0) goto L_0x0057
            oOOO0O0O.o0oooO0.eyd3OXAZgV r8 = r1.OooO0Oo()
            r8.cWbN6pumKk(r10, r9)
            goto L_0x005f
        L_0x0057:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Specified property is no alt-text array"
            r0.<init>(r1, r7)
            throw r0
        L_0x005f:
            java.util.Iterator r8 = r1.OooOOO()
        L_0x0063:
            boolean r11 = r8.hasNext()
            r12 = 0
            java.lang.String r13 = "xml:lang"
            r14 = 0
            if (r11 == 0) goto L_0x009f
            java.lang.Object r11 = r8.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r11 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r11
            boolean r15 = r11.OooOO0O()
            if (r15 == 0) goto L_0x0097
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = r11.OooO0oO(r9)
            java.lang.String r15 = r15.OooO0OO()
            boolean r15 = r13.equals(r15)
            if (r15 == 0) goto L_0x0097
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = r11.OooO0oO(r9)
            java.lang.String r15 = r15.OooO()
            boolean r15 = r4.equals(r15)
            if (r15 == 0) goto L_0x0063
            r8 = r9
            goto L_0x00a1
        L_0x0097:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Language qualifier must be first"
            r0.<init>(r1, r7)
            throw r0
        L_0x009f:
            r11 = r12
            r8 = r14
        L_0x00a1:
            if (r11 == 0) goto L_0x00af
            int r15 = r1.OyIbF7L6XB()
            if (r15 <= r9) goto L_0x00af
            r1.OooOOo0(r11)
            r1.HISPj7KHQ7(r9, r11)
        L_0x00af:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r15 = r1.OooO0Oo()
            boolean r10 = r15.DxDJysLV5r(r10)
            if (r10 == 0) goto L_0x023d
            boolean r10 = r1.OooOO0()
            if (r10 != 0) goto L_0x00cb
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r14)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r12}
            r3 = r14
            goto L_0x0178
        L_0x00cb:
            java.util.Iterator r10 = r1.OooOOO()
            r16 = r12
            r12 = r14
            r14 = r16
        L_0x00d4:
            boolean r17 = r10.hasNext()
            if (r17 == 0) goto L_0x0140
            java.lang.Object r17 = r10.next()
            r15 = r17
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r15
            oOOO0O0O.o0oooO0.eyd3OXAZgV r17 = r15.OooO0Oo()
            boolean r17 = r17.OyIbF7L6XB()
            if (r17 != 0) goto L_0x0138
            boolean r17 = r15.OooOO0O()
            if (r17 == 0) goto L_0x0130
            oOOO0O0O.o0ooo0oo.OooO0OO r17 = r15.OooO0oO(r9)
            java.lang.String r3 = r17.OooO0OO()
            boolean r3 = r13.equals(r3)
            if (r3 == 0) goto L_0x0130
            oOOO0O0O.o0ooo0oo.OooO0OO r3 = r15.OooO0oO(r9)
            java.lang.String r3 = r3.OooO()
            boolean r17 = r5.equals(r3)
            if (r17 == 0) goto L_0x0119
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r9)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r15}
        L_0x0117:
            r3 = 0
            goto L_0x0178
        L_0x0119:
            if (r2 == 0) goto L_0x0127
            boolean r17 = r3.startsWith(r2)
            if (r17 == 0) goto L_0x0127
            if (r14 != 0) goto L_0x0124
            r14 = r15
        L_0x0124:
            int r12 = r12 + 1
            goto L_0x00d4
        L_0x0127:
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x00d4
            r16 = r15
            goto L_0x00d4
        L_0x0130:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Alt-text array item has no language qualifier"
            r0.<init>(r1, r7)
            throw r0
        L_0x0138:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Alt-text array item is not simple"
            r0.<init>(r1, r7)
            throw r0
        L_0x0140:
            if (r12 != r9) goto L_0x014d
            java.lang.Integer r2 = new java.lang.Integer
            r3 = 2
            r2.<init>(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r14}
            goto L_0x0117
        L_0x014d:
            if (r12 <= r9) goto L_0x015a
            java.lang.Integer r2 = new java.lang.Integer
            r3 = 3
            r2.<init>(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r14}
            goto L_0x0117
        L_0x015a:
            r12 = r16
            if (r12 == 0) goto L_0x0169
            java.lang.Integer r2 = new java.lang.Integer
            r3 = 4
            r2.<init>(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r12}
            goto L_0x0117
        L_0x0169:
            java.lang.Integer r2 = new java.lang.Integer
            r3 = 5
            r2.<init>(r3)
            oOOO0O0O.o0ooo0oo.OooO0OO r3 = r1.cWbN6pumKk(r9)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            goto L_0x0117
        L_0x0178:
            r3 = r2[r3]
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2 = r2[r9]
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2
            boolean r7 = r4.equals(r5)
            if (r3 == 0) goto L_0x0227
            if (r3 == r9) goto L_0x01db
            r10 = 2
            if (r3 == r10) goto L_0x01c0
            r10 = 3
            if (r3 == r10) goto L_0x01ba
            r2 = 4
            if (r3 == r2) goto L_0x01aa
            r2 = 5
            if (r3 != r2) goto L_0x01a0
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r5, r0)
            if (r7 == 0) goto L_0x0231
        L_0x019d:
            r8 = r9
            goto L_0x0231
        L_0x01a0:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Unexpected result from ChooseLocalizedText"
            r2 = 9
            r0.<init>(r1, r2)
            throw r0
        L_0x01aa:
            if (r11 == 0) goto L_0x01b5
            int r2 = r1.OyIbF7L6XB()
            if (r2 != r9) goto L_0x01b5
            r11.OooOoo0(r0)
        L_0x01b5:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r5, r0)
            goto L_0x0231
        L_0x01ba:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r5, r0)
            if (r7 == 0) goto L_0x0231
            goto L_0x019d
        L_0x01c0:
            if (r8 == 0) goto L_0x01d7
            if (r11 == r2) goto L_0x01d7
            if (r11 == 0) goto L_0x01d7
            java.lang.String r3 = r11.OooO()
            java.lang.String r5 = r2.OooO()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x01d7
            r11.OooOoo0(r0)
        L_0x01d7:
            r2.OooOoo0(r0)
            goto L_0x0231
        L_0x01db:
            if (r7 != 0) goto L_0x01f8
            if (r8 == 0) goto L_0x01f4
            if (r11 == r2) goto L_0x01f4
            if (r11 == 0) goto L_0x01f4
            java.lang.String r3 = r11.OooO()
            java.lang.String r5 = r2.OooO()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x01f4
            r11.OooOoo0(r0)
        L_0x01f4:
            r2.OooOoo0(r0)
            goto L_0x0231
        L_0x01f8:
            java.util.Iterator r2 = r1.OooOOO()
        L_0x01fc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0221
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r3 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r3
            if (r3 == r11) goto L_0x01fc
            java.lang.String r5 = r3.OooO()
            if (r11 == 0) goto L_0x0215
            java.lang.String r7 = r11.OooO()
            goto L_0x0216
        L_0x0215:
            r7 = 0
        L_0x0216:
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x021d
            goto L_0x01fc
        L_0x021d:
            r3.OooOoo0(r0)
            goto L_0x01fc
        L_0x0221:
            if (r11 == 0) goto L_0x0231
            r11.OooOoo0(r0)
            goto L_0x0231
        L_0x0227:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r4, r0)
            if (r7 != 0) goto L_0x019d
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r5, r0)
            goto L_0x019d
        L_0x0231:
            if (r8 != 0) goto L_0x023c
            int r2 = r1.OyIbF7L6XB()
            if (r2 != r9) goto L_0x023c
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0O0(r1, r4, r0)
        L_0x023c:
            return
        L_0x023d:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Localized text array is not alt-text"
            r0.<init>(r1, r7)
            throw r0
        L_0x0245:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Failed to find or create array node"
            r0.<init>(r1, r7)
            throw r0
        L_0x024d:
            r6 = r18
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Empty array name"
            r2 = 4
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6836OooO00o.DxDJysLV5r(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void HISPj7KHQ7(String str, String str2, C6852eyd3OXAZgV eyd3oxazgv) {
        C3607eyd3OXAZgV.OyIbF7L6XB(DublinCoreSchema.DEFAULT_XPATH_URI);
        if (str.length() == 0) {
            throw new XMPException("Empty array name", 4);
        } else if ((eyd3oxazgv.BsUTWEAMAI() & -7681) == 0) {
            C6852eyd3OXAZgV OooooO0 = C4651Wja3o2vx62.OooooO0(eyd3oxazgv, (Object) null);
            C6853HISPj7KHQ7 ooOO = C5505OooOOO0.ooOO(DublinCoreSchema.DEFAULT_XPATH_URI, str);
            C6838OooO0OO OooOo0O = C4651Wja3o2vx62.OooOo0O(this.tree, ooOO, false, (C6852eyd3OXAZgV) null);
            if (OooOo0O != null) {
                if (!OooOo0O.OooO0Oo().DxDJysLV5r(512)) {
                    throw new XMPException("The named property is not an array", 102);
                }
            } else if (OooooO0.DxDJysLV5r(512)) {
                OooOo0O = C4651Wja3o2vx62.OooOo0O(this.tree, ooOO, true, OooooO0);
                if (OooOo0O == null) {
                    throw new XMPException("Failure creating array node", 102);
                }
            } else {
                throw new XMPException("Explicit arrayOptions required to create new array", 103);
            }
            C6838OooO0OO oooO0OO = new C6838OooO0OO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, (String) null, (C6852eyd3OXAZgV) null);
            C6852eyd3OXAZgV OooooO02 = C4651Wja3o2vx62.OooooO0((C6852eyd3OXAZgV) null, str2);
            int OyIbF7L6XB = OooOo0O.OyIbF7L6XB() + 1;
            if (1 <= OyIbF7L6XB) {
                OooOo0O.HISPj7KHQ7(OyIbF7L6XB, oooO0OO);
                BsUTWEAMAI(oooO0OO, str2, OooooO02);
                return;
            }
            throw new XMPException("Array index out of bounds", 104);
        } else {
            throw new XMPException("Only array form flags allowed for arrayOptions", 103);
        }
    }

    public final void OyIbF7L6XB() {
        this.tree.OooOoo();
    }

    public final void R7N8DF4OVS(String str) {
        this.tree.OooOoO(str);
    }

    public final void SJowARcXwM(String str, String str2, Object obj) {
        C3607eyd3OXAZgV.OyIbF7L6XB(str);
        C3607eyd3OXAZgV.SJowARcXwM(str2);
        C6852eyd3OXAZgV OooooO0 = C4651Wja3o2vx62.OooooO0((C6852eyd3OXAZgV) null, obj);
        C6838OooO0OO OooOo0O = C4651Wja3o2vx62.OooOo0O(this.tree, C5505OooOOO0.ooOO(str, str2), true, OooooO0);
        if (OooOo0O != null) {
            BsUTWEAMAI(OooOo0O, obj, OooooO0);
            return;
        }
        throw new XMPException("Specified property does not exist", 102);
    }

    public final boolean Wja3o2vx62() {
        try {
            C3607eyd3OXAZgV.OyIbF7L6XB(XmpBasicSchema.DEFAULT_XPATH_URI);
            C3607eyd3OXAZgV.SJowARcXwM("Thumbnails");
            return C4651Wja3o2vx62.OooOo0O(this.tree, C5505OooOOO0.ooOO(XmpBasicSchema.DEFAULT_XPATH_URI, "Thumbnails"), false, (C6852eyd3OXAZgV) null) != null;
        } catch (XMPException unused) {
            return false;
        }
    }

    public final void cWbN6pumKk(String str) {
        this.packetHeader = str;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0ooo0oo.OooO00o, java.lang.Object] */
    public final Object clone() {
        ? obj = new Object();
        obj.packetHeader = null;
        obj.tree = (C6838OooO0OO) this.tree.clone();
        return obj;
    }

    public final C6838OooO0OO eyd3OXAZgV() {
        return this.tree;
    }
}
