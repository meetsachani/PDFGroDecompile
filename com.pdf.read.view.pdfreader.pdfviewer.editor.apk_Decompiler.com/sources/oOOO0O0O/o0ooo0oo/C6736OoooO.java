package oOOO0O0O.o0ooO0OO;

import com.facebook.share.internal.ShareConstants;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.itextpdf.text.pdf.HISPj7KHQ7;
import com.itextpdf.text.pdf.PdfAction;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6653OooOOOo;
import oOOO0O0O.o0oo0ooo.C6658OooOo00;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.OoooO  reason: case insensitive filesystem */
public final class C6736OoooO {
    private static final float ITALIC_ANGLE = 0.21256f;
    private static final String TABSTOP = "TABSTOP";
    private static final HashSet<String> keysAttributes;
    private static final HashSet<String> keysNoStroke;
    private static final char[] singleSpace = {' '};
    public final C6653OooOOOo BsUTWEAMAI;
    public final HISPj7KHQ7 DxDJysLV5r;
    public String HISPj7KHQ7 = "";
    public final float OooO00o;
    public final float OooO0O0;
    public final boolean OooO0OO = false;
    public final float OooO0Oo = 0.0f;
    public final C6798HISPj7KHQ7 OooO0o0 = null;
    public float OyIbF7L6XB = 1.0f;
    public HashMap R7N8DF4OVS = new HashMap();
    public boolean SJowARcXwM;
    public final String Wja3o2vx62 = "Cp1252";
    public final HashMap cWbN6pumKk = new HashMap();
    public C6753OoooooO eyd3OXAZgV;

    static {
        HashSet<String> hashSet = new HashSet<>();
        keysAttributes = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        keysNoStroke = hashSet2;
        hashSet.add(ShareConstants.ACTION);
        hashSet.add("UNDERLINE");
        hashSet.add("REMOTEGOTO");
        hashSet.add("LOCALGOTO");
        hashSet.add("LOCALDESTINATION");
        hashSet.add("GENERICTAG");
        hashSet.add("NEWPAGE");
        hashSet.add(ShareConstants.IMAGE_URL);
        hashSet.add("BACKGROUND");
        hashSet.add("PDFANNOTATION");
        hashSet.add("SKEW");
        hashSet.add("HSCALE");
        hashSet.add("SEPARATOR");
        hashSet.add("TAB");
        hashSet.add("TABSETTINGS");
        hashSet.add("CHAR_SPACING");
        hashSet.add("WORD_SPACING");
        hashSet.add("LINEHEIGHT");
        hashSet2.add("SUBSUPSCRIPT");
        hashSet2.add("SPLITCHARACTER");
        hashSet2.add("HYPHENATION");
        hashSet2.add("TEXTRENDERMODE");
    }

    public C6736OoooO(String str, C6736OoooO ooooO) {
        this.HISPj7KHQ7 = str;
        this.eyd3OXAZgV = ooooO.eyd3OXAZgV;
        HashMap hashMap = ooooO.R7N8DF4OVS;
        this.R7N8DF4OVS = hashMap;
        HashMap hashMap2 = ooooO.cWbN6pumKk;
        this.cWbN6pumKk = hashMap2;
        this.DxDJysLV5r = ooooO.DxDJysLV5r;
        this.OooO0OO = ooooO.OooO0OO;
        this.OooO0Oo = ooooO.OooO0Oo;
        Object[] objArr = (Object[]) hashMap.get(ShareConstants.IMAGE_URL);
        if (objArr != null) {
            C6641OooO0OO oooO0OO = (C6641OooO0OO) objArr[0];
            this.OooO00o = ((Float) objArr[1]).floatValue();
            this.OooO0O0 = ((Float) objArr[2]).floatValue();
            this.OooO0OO = ((Boolean) objArr[3]).booleanValue();
        }
        this.Wja3o2vx62 = this.eyd3OXAZgV.eyd3OXAZgV().o0000Oo;
        C6653OooOOOo oooOOOo = (C6653OooOOOo) hashMap2.get("SPLITCHARACTER");
        this.BsUTWEAMAI = oooOOOo;
        if (oooOOOo == null) {
            this.BsUTWEAMAI = C6708OooOOOO.HISPj7KHQ7;
        }
        this.OooO0o0 = ooooO.OooO0o0;
    }

    public static C6658OooOo00 DxDJysLV5r(C6736OoooO ooooO, float f) {
        Object[] objArr = (Object[]) ooooO.R7N8DF4OVS.get("TAB");
        if (objArr == null) {
            return null;
        }
        Float f2 = (Float) objArr[0];
        if (!Float.isNaN(f2.floatValue())) {
            return C6658OooOo00.Wja3o2vx62(f, f2.floatValue());
        }
        C2371HISPj7KHQ7.OooOo00(ooooO.R7N8DF4OVS.get("TABSETTINGS"));
        return C6658OooOo00.Wja3o2vx62(f, 36.0f);
    }

    public static boolean SJowARcXwM(int i) {
        return (i >= 8203 && i <= 8207) || (i >= 8234 && i <= 8238) || i == 173;
    }

    public final float BsUTWEAMAI() {
        Float f = (Float) Wja3o2vx62("SUBSUPSCRIPT");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final void HISPj7KHQ7(float f) {
        Object[] objArr = (Object[]) this.R7N8DF4OVS.get("TAB");
        if (objArr != null) {
            this.R7N8DF4OVS.put("TAB", new Object[]{objArr[0], objArr[1], objArr[2], new Float(f)});
        }
    }

    public final void OooO00o() {
        HISPj7KHQ7 eyd3OXAZgV2 = this.eyd3OXAZgV.eyd3OXAZgV();
        if (eyd3OXAZgV2.o0000OO0 != 2 || eyd3OXAZgV2.OooO0OO(32) == 32) {
            if (this.HISPj7KHQ7.length() > 1 && this.HISPj7KHQ7.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                this.HISPj7KHQ7 = this.HISPj7KHQ7.substring(1);
                this.eyd3OXAZgV.BsUTWEAMAI(32);
            }
        } else if (this.HISPj7KHQ7.length() > 1 && this.HISPj7KHQ7.startsWith("\u0001")) {
            this.HISPj7KHQ7 = this.HISPj7KHQ7.substring(1);
            this.eyd3OXAZgV.BsUTWEAMAI(1);
        }
    }

    public final float OooO0O0() {
        HISPj7KHQ7 eyd3OXAZgV2 = this.eyd3OXAZgV.eyd3OXAZgV();
        if (eyd3OXAZgV2.o0000OO0 != 2 || eyd3OXAZgV2.OooO0OO(32) == 32) {
            if (this.HISPj7KHQ7.length() <= 1 || !this.HISPj7KHQ7.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                return 0.0f;
            }
            this.HISPj7KHQ7 = C0810OooO0o.SJowARcXwM(1, 0, this.HISPj7KHQ7);
            return this.eyd3OXAZgV.BsUTWEAMAI(32);
        } else if (this.HISPj7KHQ7.length() <= 1 || !this.HISPj7KHQ7.endsWith("\u0001")) {
            return 0.0f;
        } else {
            this.HISPj7KHQ7 = C0810OooO0o.SJowARcXwM(1, 0, this.HISPj7KHQ7);
            return this.eyd3OXAZgV.BsUTWEAMAI(1);
        }
    }

    public final float OooO0OO(String str) {
        if (R7N8DF4OVS("SEPARATOR")) {
            return 0.0f;
        }
        if (!cWbN6pumKk()) {
            float R7N8DF4OVS2 = this.eyd3OXAZgV.R7N8DF4OVS(str);
            if (R7N8DF4OVS("CHAR_SPACING")) {
                R7N8DF4OVS2 += ((Float) Wja3o2vx62("CHAR_SPACING")).floatValue() * ((float) str.length());
            }
            if (!R7N8DF4OVS("WORD_SPACING")) {
                return R7N8DF4OVS2;
            }
            int i = 0;
            int i2 = -1;
            while (true) {
                i2 = str.indexOf(32, i2 + 1);
                if (i2 >= 0) {
                    i++;
                } else {
                    return R7N8DF4OVS2 + (((Float) Wja3o2vx62("WORD_SPACING")).floatValue() * ((float) i));
                }
            }
        } else {
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e0, code lost:
        r2 = r11 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0126, code lost:
        if (r0.BsUTWEAMAI.HISPj7KHQ7(0, singleSpace, (oOOO0O0O.o0ooO0OO.C6736OoooO[]) null) != false) goto L_0x012a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0ooO0OO.C6736OoooO OyIbF7L6XB(float r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = 0
            r0.SJowARcXwM = r1
            java.lang.String r2 = ""
            java.util.HashMap r4 = r0.cWbN6pumKk
            java.lang.String r5 = "HYPHENATION"
            java.lang.Object r4 = r4.get(r5)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r4)
            java.lang.String r4 = r0.HISPj7KHQ7
            int r4 = r4.length()
            java.lang.String r5 = r0.HISPj7KHQ7
            char[] r5 = r5.toCharArray()
            oOOO0O0O.o0ooO0OO.OoooooO r6 = r0.eyd3OXAZgV
            com.itextpdf.text.pdf.HISPj7KHQ7 r6 = r6.eyd3OXAZgV()
            int r7 = r6.o0000OO0
            java.lang.String r8 = " "
            java.lang.String r9 = "\u0001"
            r10 = 32
            r11 = 2
            r12 = 1
            r13 = -1
            r14 = 10
            r15 = 0
            if (r7 != r11) goto L_0x008d
            int r7 = r6.OooO0OO(r10)
            if (r7 == r10) goto L_0x008d
            r11 = r1
            r7 = r13
        L_0x003c:
            if (r11 >= r4) goto L_0x010b
            char r3 = r5[r11]
            int r10 = r6.OooO0OO(r3)
            char r10 = (char) r10
            if (r10 != r14) goto L_0x0067
            r0.SJowARcXwM = r12
            java.lang.String r2 = r0.HISPj7KHQ7
            int r3 = r11 + 1
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = r0.HISPj7KHQ7
            java.lang.String r1 = r3.substring(r1, r11)
            r0.HISPj7KHQ7 = r1
            int r1 = r1.length()
            if (r1 >= r12) goto L_0x0061
            r0.HISPj7KHQ7 = r9
        L_0x0061:
            oOOO0O0O.o0ooO0OO.OoooO r1 = new oOOO0O0O.o0ooO0OO.OoooO
            r1.<init>((java.lang.String) r2, (oOOO0O0O.o0ooO0OO.C6736OoooO) r0)
            return r1
        L_0x0067:
            float r3 = r0.eyd3OXAZgV(r3)
            float r15 = r15 + r3
            r3 = 32
            if (r10 != r3) goto L_0x0073
            int r3 = r11 + 1
            r7 = r3
        L_0x0073:
            int r3 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r3 <= 0) goto L_0x0079
            goto L_0x010b
        L_0x0079:
            oOOO0O0O.o0ooO0OO.OoooO[] r3 = new oOOO0O0O.o0ooO0OO.C6736OoooO[]{r19}
            oOOO0O0O.o0oo0ooo.OooOOOo r10 = r0.BsUTWEAMAI
            boolean r3 = r10.HISPj7KHQ7(r11, r5, r3)
            if (r3 == 0) goto L_0x0088
            int r3 = r11 + 1
            r13 = r3
        L_0x0088:
            int r11 = r11 + 1
            r10 = 32
            goto L_0x003c
        L_0x008d:
            r11 = r1
            r3 = r13
        L_0x008f:
            if (r11 >= r4) goto L_0x00cb
            char r6 = r5[r11]
            r7 = 13
            if (r6 == r7) goto L_0x00dc
            if (r6 != r14) goto L_0x009a
            goto L_0x00dc
        L_0x009a:
            boolean r7 = oOOO0O0O.o0oo0ooo.C6651OooOOO0.BsUTWEAMAI(r5, r11)
            if (r7 == 0) goto L_0x00ba
            char r10 = r5[r11]
            int r17 = r11 + 1
            char r17 = r5[r17]
            r18 = 55296(0xd800, float:7.7486E-41)
            int r10 = r10 - r18
            int r10 = r10 * 1024
            int r10 = r10 + r17
            int r10 = r10 + 9216
            float r10 = r0.eyd3OXAZgV(r10)
        L_0x00b5:
            float r10 = r10 + r15
            r15 = r10
            r10 = 32
            goto L_0x00bf
        L_0x00ba:
            float r10 = r0.eyd3OXAZgV(r6)
            goto L_0x00b5
        L_0x00bf:
            if (r6 != r10) goto L_0x00c3
            int r3 = r11 + 1
        L_0x00c3:
            if (r7 == 0) goto L_0x00c7
            int r11 = r11 + 1
        L_0x00c7:
            int r6 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r6 <= 0) goto L_0x00cd
        L_0x00cb:
            r7 = r3
            goto L_0x010b
        L_0x00cd:
            oOOO0O0O.o0oo0ooo.OooOOOo r6 = r0.BsUTWEAMAI
            r7 = 0
            boolean r6 = r6.HISPj7KHQ7(r11, r5, r7)
            if (r6 == 0) goto L_0x00d9
            int r6 = r11 + 1
            r13 = r6
        L_0x00d9:
            int r11 = r11 + 1
            goto L_0x008f
        L_0x00dc:
            r0.SJowARcXwM = r12
            if (r6 != r7) goto L_0x00eb
            int r2 = r11 + 1
            if (r2 >= r4) goto L_0x00eb
            char r2 = r5[r2]
            if (r2 != r14) goto L_0x00eb
            r16 = 2
            goto L_0x00ed
        L_0x00eb:
            r16 = r12
        L_0x00ed:
            java.lang.String r2 = r0.HISPj7KHQ7
            int r3 = r11 + r16
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = r0.HISPj7KHQ7
            java.lang.String r1 = r3.substring(r1, r11)
            r0.HISPj7KHQ7 = r1
            int r1 = r1.length()
            if (r1 >= r12) goto L_0x0105
            r0.HISPj7KHQ7 = r8
        L_0x0105:
            oOOO0O0O.o0ooO0OO.OoooO r1 = new oOOO0O0O.o0ooO0OO.OoooO
            r1.<init>((java.lang.String) r2, (oOOO0O0O.o0ooO0OO.C6736OoooO) r0)
            return r1
        L_0x010b:
            if (r11 != r4) goto L_0x010f
            r3 = 0
            return r3
        L_0x010f:
            r3 = 0
            if (r13 >= 0) goto L_0x011c
            java.lang.String r1 = r0.HISPj7KHQ7
            r0.HISPj7KHQ7 = r2
            oOOO0O0O.o0ooO0OO.OoooO r2 = new oOOO0O0O.o0ooO0OO.OoooO
            r2.<init>((java.lang.String) r1, (oOOO0O0O.o0ooO0OO.C6736OoooO) r0)
            return r2
        L_0x011c:
            if (r7 <= r13) goto L_0x0129
            char[] r2 = singleSpace
            oOOO0O0O.o0oo0ooo.OooOOOo r4 = r0.BsUTWEAMAI
            boolean r2 = r4.HISPj7KHQ7(r1, r2, r3)
            if (r2 == 0) goto L_0x0129
            goto L_0x012a
        L_0x0129:
            r7 = r13
        L_0x012a:
            java.lang.String r2 = r0.HISPj7KHQ7
            java.lang.String r2 = r2.substring(r7)
            java.lang.String r3 = r0.HISPj7KHQ7
            java.lang.String r3 = r3.substring(r1, r7)
            oOOO0O0O.o0ooO0OO.OoooooO r4 = r0.eyd3OXAZgV
            com.itextpdf.text.pdf.HISPj7KHQ7 r4 = r4.eyd3OXAZgV()
            int r5 = r4.o0000OO0
            r6 = 2
            if (r5 != r6) goto L_0x0154
            r5 = 32
            int r4 = r4.OooO0OO(r5)
            if (r4 == r5) goto L_0x0154
        L_0x0149:
            boolean r4 = r3.endsWith(r9)
            if (r4 == 0) goto L_0x0163
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.SJowARcXwM(r12, r1, r3)
            goto L_0x0149
        L_0x0154:
            boolean r4 = r3.endsWith(r8)
            if (r4 != 0) goto L_0x016b
            java.lang.String r4 = "\t"
            boolean r4 = r3.endsWith(r4)
            if (r4 == 0) goto L_0x0163
            goto L_0x016b
        L_0x0163:
            r0.HISPj7KHQ7 = r3
            oOOO0O0O.o0ooO0OO.OoooO r1 = new oOOO0O0O.o0ooO0OO.OoooO
            r1.<init>((java.lang.String) r2, (oOOO0O0O.o0ooO0OO.C6736OoooO) r0)
            return r1
        L_0x016b:
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.SJowARcXwM(r12, r1, r3)
            goto L_0x0154
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6736OoooO.OyIbF7L6XB(float):oOOO0O0O.o0ooO0OO.OoooO");
    }

    public final boolean R7N8DF4OVS(String str) {
        if (this.R7N8DF4OVS.containsKey(str)) {
            return true;
        }
        return this.cWbN6pumKk.containsKey(str);
    }

    public final Object Wja3o2vx62(String str) {
        return this.R7N8DF4OVS.containsKey(str) ? this.R7N8DF4OVS.get(str) : this.cWbN6pumKk.get(str);
    }

    public final boolean cWbN6pumKk() {
        return false;
    }

    public final float eyd3OXAZgV(int i) {
        if (SJowARcXwM(i)) {
            return 0.0f;
        }
        if (R7N8DF4OVS("CHAR_SPACING")) {
            return (((Float) Wja3o2vx62("CHAR_SPACING")).floatValue() * this.eyd3OXAZgV.o0000OO0) + this.eyd3OXAZgV.BsUTWEAMAI(i);
        } else if (!cWbN6pumKk()) {
            return this.eyd3OXAZgV.BsUTWEAMAI(i);
        } else {
            throw null;
        }
    }

    public final String toString() {
        return this.HISPj7KHQ7;
    }

    public C6736OoooO(C6662Wja3o2vx62 wja3o2vx62, PdfAction pdfAction) {
        Object[][] objArr;
        Object[][] objArr2;
        this.HISPj7KHQ7 = wja3o2vx62.Wja3o2vx62();
        C6659OyIbF7L6XB oyIbF7L6XB = wja3o2vx62.o0000OO;
        float SJowARcXwM2 = oyIbF7L6XB.SJowARcXwM();
        SJowARcXwM2 = SJowARcXwM2 == -1.0f ? 12.0f : SJowARcXwM2;
        HISPj7KHQ7 eyd3OXAZgV2 = oyIbF7L6XB.eyd3OXAZgV();
        this.DxDJysLV5r = eyd3OXAZgV2;
        int OyIbF7L6XB2 = oyIbF7L6XB.OyIbF7L6XB();
        OyIbF7L6XB2 = OyIbF7L6XB2 == -1 ? 0 : OyIbF7L6XB2;
        if (eyd3OXAZgV2 == null) {
            this.DxDJysLV5r = oyIbF7L6XB.DxDJysLV5r(false);
        } else {
            if ((OyIbF7L6XB2 & 1) != 0) {
                this.R7N8DF4OVS.put("TEXTRENDERMODE", new Object[]{2, new Float(SJowARcXwM2 / 30.0f), null});
            }
            if ((OyIbF7L6XB2 & 2) != 0) {
                this.R7N8DF4OVS.put("SKEW", new float[]{0.0f, ITALIC_ANGLE});
            }
        }
        this.eyd3OXAZgV = new C6753OoooooO(this.DxDJysLV5r, SJowARcXwM2);
        HashMap hashMap = wja3o2vx62.o0000OOO;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = (String) entry.getKey();
                if (keysAttributes.contains(str)) {
                    this.R7N8DF4OVS.put(str, entry.getValue());
                } else if (keysNoStroke.contains(str)) {
                    this.cWbN6pumKk.put(str, entry.getValue());
                }
            }
            if ("".equals(hashMap.get("GENERICTAG"))) {
                this.R7N8DF4OVS.put("GENERICTAG", wja3o2vx62.Wja3o2vx62());
            }
        }
        if (oyIbF7L6XB.OooO0OO()) {
            Object[] objArr3 = {null, new float[]{0.0f, 0.06666667f, 0.0f, -0.33333334f, 0.0f}};
            Object[][] objArr4 = (Object[][]) this.R7N8DF4OVS.get("UNDERLINE");
            if (objArr4 == null) {
                objArr2 = new Object[][]{objArr3};
            } else {
                Object[][] objArr5 = new Object[(objArr4.length + 1)][];
                System.arraycopy(objArr4, 0, objArr5, 0, objArr4.length);
                objArr5[objArr4.length] = objArr3;
                objArr2 = objArr5;
            }
            this.R7N8DF4OVS.put("UNDERLINE", objArr2);
        }
        if (oyIbF7L6XB.OooO0O0()) {
            Object[] objArr6 = {null, new float[]{0.0f, 0.06666667f, 0.0f, 0.33333334f, 0.0f}};
            Object[][] objArr7 = (Object[][]) this.R7N8DF4OVS.get("UNDERLINE");
            if (objArr7 == null) {
                objArr = new Object[][]{objArr6};
            } else {
                Object[][] objArr8 = new Object[(objArr7.length + 1)][];
                System.arraycopy(objArr7, 0, objArr8, 0, objArr7.length);
                objArr8[objArr7.length] = objArr6;
                objArr = objArr8;
            }
            this.R7N8DF4OVS.put("UNDERLINE", objArr);
        }
        if (pdfAction != null) {
            this.R7N8DF4OVS.put(ShareConstants.ACTION, pdfAction);
        }
        this.cWbN6pumKk.put("COLOR", oyIbF7L6XB.R7N8DF4OVS());
        this.cWbN6pumKk.put("ENCODING", this.eyd3OXAZgV.eyd3OXAZgV().o0000Oo);
        Float f = (Float) this.R7N8DF4OVS.get("LINEHEIGHT");
        if (f != null) {
            this.OooO0OO = true;
            this.OooO0Oo = f.floatValue();
        }
        Object[] objArr9 = (Object[]) this.R7N8DF4OVS.get(ShareConstants.IMAGE_URL);
        if (objArr9 != null) {
            this.R7N8DF4OVS.remove("HSCALE");
            C6641OooO0OO oooO0OO = (C6641OooO0OO) objArr9[0];
            this.OooO00o = ((Float) objArr9[1]).floatValue();
            this.OooO0O0 = ((Float) objArr9[2]).floatValue();
            this.OooO0OO = ((Boolean) objArr9[3]).booleanValue();
        }
        Float f2 = (Float) this.R7N8DF4OVS.get("HSCALE");
        if (f2 != null) {
            this.eyd3OXAZgV.o0000OO0 = f2.floatValue();
        }
        this.Wja3o2vx62 = this.eyd3OXAZgV.eyd3OXAZgV().o0000Oo;
        C6653OooOOOo oooOOOo = (C6653OooOOOo) this.cWbN6pumKk.get("SPLITCHARACTER");
        this.BsUTWEAMAI = oooOOOo;
        if (oooOOOo == null) {
            this.BsUTWEAMAI = C6708OooOOOO.HISPj7KHQ7;
        }
        this.OooO0o0 = wja3o2vx62;
    }
}
