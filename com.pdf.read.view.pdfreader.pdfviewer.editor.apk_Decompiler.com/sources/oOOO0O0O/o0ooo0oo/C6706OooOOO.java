package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOOO  reason: case insensitive filesystem */
public final class C6706OooOOO {
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public int HISPj7KHQ7 = 1;
    private final C6687DxDJysLV5r LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
    public float OooO = 0.0f;
    public float OooO00o;
    public float OooO0O0 = 16.0f;
    public float OooO0OO = 16.0f;
    public float OooO0Oo = 0.0f;
    public o000oOoO[] OooO0o;
    public o000oOoO OooO0o0;
    public int OooO0oO;
    public float OooO0oo = 0.0f;
    public float OooOO0 = 0.0f;
    public float OooOO0O = 0.0f;
    public float OooOO0o = -1.0f;
    public float OooOOO;
    public boolean OooOOO0 = false;
    public boolean OooOOOO = false;
    public C6706OooOOO OooOOOo;
    public int OooOOo = 0;
    public LinkedList OooOOo0;
    public Phrase OooOOoo;
    public C6692DxDJysLV5r OyIbF7L6XB;
    public int R7N8DF4OVS = 0;
    public ArrayList SJowARcXwM;
    public float Wja3o2vx62;
    private boolean adjustFirstLine = true;
    private int arabicOptions = 0;
    public ArrayList cWbN6pumKk;
    public float eyd3OXAZgV;
    private float filledWidth;
    private float firstLineY;
    private boolean firstLineYDone = false;
    private boolean ignoreSpacingBefore = true;
    private boolean inheritGraphicState = false;
    private boolean lastWasNewline = true;
    private int linesWritten;
    private boolean repeatFirstLineIndent = true;
    private float spaceCharRatio = 0.0f;
    private int splittedRow = -2;
    private boolean useAscender = false;

    public C6706OooOOO(o000oOoO o000oooo) {
        this.OooO0o0 = o000oooo;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0ooO0OO.DxDJysLV5r, java.lang.Object] */
    public static C6706OooOOO DxDJysLV5r(C6706OooOOO oooOOO) {
        C6706OooOOO oooOOO2 = new C6706OooOOO((o000oOoO) null);
        if (oooOOO != null) {
            oooOOO2.OooO(oooOOO);
            if (oooOOO.OyIbF7L6XB != null) {
                C6692DxDJysLV5r dxDJysLV5r = oooOOO.OyIbF7L6XB;
                ? obj = new Object();
                obj.Wja3o2vx62 = 256;
                obj.eyd3OXAZgV = new char[256];
                obj.DxDJysLV5r = new C6736OoooO[256];
                obj.BsUTWEAMAI = 0;
                obj.R7N8DF4OVS = new byte[256];
                obj.cWbN6pumKk = new int[256];
                obj.SJowARcXwM = new ArrayList();
                obj.OyIbF7L6XB = 0;
                obj.OooO00o = 0;
                obj.OooO0O0 = 0;
                obj.OooO0Oo = new char[0];
                obj.OooO0o0 = new C6736OoooO[0];
                obj.OooO0o = 0;
                obj.OooO0oO = new byte[0];
                obj.OooO0oo = new int[0];
                obj.OooO = 0;
                obj.OooOO0 = 0;
                obj.OooOO0O = 0;
                obj.OooOO0o = false;
                obj.HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7;
                obj.Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62;
                obj.eyd3OXAZgV = (char[]) dxDJysLV5r.eyd3OXAZgV.clone();
                obj.DxDJysLV5r = (C6736OoooO[]) dxDJysLV5r.DxDJysLV5r.clone();
                obj.BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI;
                obj.R7N8DF4OVS = (byte[]) dxDJysLV5r.R7N8DF4OVS.clone();
                obj.cWbN6pumKk = (int[]) dxDJysLV5r.cWbN6pumKk.clone();
                obj.SJowARcXwM = new ArrayList(dxDJysLV5r.SJowARcXwM);
                obj.OyIbF7L6XB = dxDJysLV5r.OyIbF7L6XB;
                obj.OooO00o = dxDJysLV5r.OooO00o;
                obj.OooO0O0 = dxDJysLV5r.OooO0O0;
                obj.OooO0OO = dxDJysLV5r.OooO0OO;
                obj.OooO0Oo = (char[]) dxDJysLV5r.OooO0Oo.clone();
                obj.OooO0o0 = (C6736OoooO[]) dxDJysLV5r.OooO0o0.clone();
                obj.OooO0o = dxDJysLV5r.OooO0o;
                obj.OooO0oO = (byte[]) dxDJysLV5r.OooO0oO.clone();
                obj.OooO0oo = (int[]) dxDJysLV5r.OooO0oo.clone();
                obj.OooO = dxDJysLV5r.OooO;
                obj.OooOO0 = dxDJysLV5r.OooOO0;
                obj.OooOO0O = dxDJysLV5r.OooOO0O;
                obj.OooOOO0 = dxDJysLV5r.OooOOO0;
                obj.OooOOO = dxDJysLV5r.OooOOO;
                oooOOO2.OyIbF7L6XB = obj;
            }
        }
        return oooOOO2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r1 = r1.o0000OOO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean OooO0O0(oOOO0O0O.o0ooO0OO.o000oOoO r1) {
        /*
            if (r1 == 0) goto L_0x0010
            com.itextpdf.text.pdf.R7N8DF4OVS r0 = r1.o0000OOo
            if (r0 == 0) goto L_0x0010
            com.itextpdf.text.pdf.SJowARcXwM r1 = r1.o0000OOO
            if (r1 == 0) goto L_0x0010
            boolean r1 = r1.o000O0oo
            if (r1 == 0) goto L_0x0010
            r1 = 1
            goto L_0x0011
        L_0x0010:
            r1 = 0
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6706OooOOO.OooO0O0(oOOO0O0O.o0ooO0OO.o000oOoO):boolean");
    }

    public static void OooOO0o(o000oOoO o000oooo, Phrase phrase, float f, float f2) {
        o000oooo.OoooO0();
        C6706OooOOO oooOOO = new C6706OooOOO(o000oooo);
        oooOOO.Wja3o2vx62(phrase);
        oooOOO.OooO0OO = 2.0f;
        oooOOO.OooO0Oo = 0.0f;
        oooOOO.R7N8DF4OVS = 0;
        oooOOO.OooO0oo(0.0f + f, -1.0f + f2, 20000.0f + f, f2 + 2.0f);
        oooOOO.R7N8DF4OVS = 0;
        oooOOO.arabicOptions = 0;
        oooOOO.OooO0oO(1);
        try {
            oooOOO.OyIbF7L6XB(false);
            o000oooo.Oooo0oO();
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    public final float[] BsUTWEAMAI() {
        float R7N8DF4OVS2 = R7N8DF4OVS(this.cWbN6pumKk);
        int i = this.OooO0oO;
        if (i == 1 || i == 2) {
            return null;
        }
        float R7N8DF4OVS3 = R7N8DF4OVS(this.SJowARcXwM);
        if (this.OooO0oO == 2) {
            return null;
        }
        return new float[]{R7N8DF4OVS2, R7N8DF4OVS3};
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(com.itextpdf.text.Paragraph r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r6 instanceof oOOO0O0O.o0oo0ooo.C6641OooO0OO
            r1 = 0
            if (r0 == 0) goto L_0x0048
            oOOO0O0O.o0oo0ooo.OooO0OO r6 = (oOOO0O0O.o0oo0ooo.C6641OooO0OO) r6
            oOOO0O0O.o0ooO0OO.o0ooOO0 r0 = new oOOO0O0O.o0ooO0OO.o0ooOO0
            r0.<init>((int) r1)
            float r2 = r6.OooO()
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 != 0) goto L_0x0023
            r2 = 0
            r6.getClass()
            r0.OooOoo(r2)
            r0.OooOoO()
            goto L_0x0025
        L_0x0023:
            r0.o0000o0o = r2
        L_0x0025:
            r0.o0000oOO = r3
            r0.o0000oO0 = r3
            r0.OooOo()
            oOOO0O0O.o0ooO0OO.o00Ooo r2 = new oOOO0O0O.o0ooO0OO.o00Ooo
            r2.<init>((oOOO0O0O.o0oo0ooo.C6641OooO0OO) r6)
            r2.OooOooo(r3)
            int r3 = r6.o0000OoO
            r2.o0000OoO = r3
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r3 = r6.o0000oOo
            r2.o0000oOo = r3
            float r3 = r6.o0000o0O
            r2.o0000o0O = r3
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r6 = r6.o0000Oo
            r2.o0000Oo = r6
            r0.HISPj7KHQ7(r2)
            r6 = r0
        L_0x0048:
            int r0 = r6.type()
            r2 = 10
            r3 = 23
            if (r0 != r2) goto L_0x005b
            com.itextpdf.text.Paragraph r0 = new com.itextpdf.text.Paragraph
            oOOO0O0O.o0oo0ooo.Wja3o2vx62 r6 = (oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62) r6
            r0.<init>((oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62) r6)
        L_0x0059:
            r6 = r0
            goto L_0x0077
        L_0x005b:
            int r0 = r6.type()
            r2 = 11
            if (r0 != r2) goto L_0x006b
            com.itextpdf.text.Paragraph r0 = new com.itextpdf.text.Paragraph
            com.itextpdf.text.Phrase r6 = (com.itextpdf.text.Phrase) r6
            r0.<init>((com.itextpdf.text.Phrase) r6)
            goto L_0x0059
        L_0x006b:
            int r0 = r6.type()
            if (r0 != r3) goto L_0x0077
            r0 = r6
            oOOO0O0O.o0ooO0OO.o0ooOO0 r0 = (oOOO0O0O.o0ooO0OO.C6771o0ooOO0) r0
            r0.OooOO0O()
        L_0x0077:
            int r0 = r6.type()
            r2 = 12
            if (r0 == r2) goto L_0x00ac
            int r0 = r6.type()
            r4 = 14
            if (r0 == r4) goto L_0x00ac
            int r0 = r6.type()
            if (r0 == r3) goto L_0x00ac
            int r0 = r6.type()
            r3 = 55
            if (r0 == r3) goto L_0x00ac
            int r0 = r6.type()
            r3 = 37
            if (r0 != r3) goto L_0x009e
            goto L_0x00ac
        L_0x009e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "element.not.allowed"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r0, r1)
            r6.<init>(r0)
            throw r6
        L_0x00ac:
            boolean r0 = r5.OooOOOO
            if (r0 != 0) goto L_0x00bf
            r0 = 1
            r5.OooOOOO = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r5.OooOOo0 = r0
            r0 = 0
            r5.OyIbF7L6XB = r0
            r5.OooOOoo = r0
        L_0x00bf:
            int r0 = r6.type()
            if (r0 != r2) goto L_0x00d1
            com.itextpdf.text.Paragraph r6 = (com.itextpdf.text.Paragraph) r6
            java.util.LinkedList r0 = r5.OooOOo0
            java.util.List r6 = r6.breakUp()
            r0.addAll(r6)
            return
        L_0x00d1:
            java.util.LinkedList r0 = r5.OooOOo0
            r0.add(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6706OooOOO.HISPj7KHQ7(oOOO0O0O.o0oo0ooo.R7N8DF4OVS):void");
    }

    public final void OooO(C6706OooOOO oooOOO) {
        this.Wja3o2vx62 = oooOOO.Wja3o2vx62;
        this.eyd3OXAZgV = oooOOO.eyd3OXAZgV;
        this.R7N8DF4OVS = oooOOO.R7N8DF4OVS;
        this.cWbN6pumKk = null;
        if (oooOOO.cWbN6pumKk != null) {
            this.cWbN6pumKk = new ArrayList(oooOOO.cWbN6pumKk);
        }
        this.SJowARcXwM = null;
        if (oooOOO.SJowARcXwM != null) {
            this.SJowARcXwM = new ArrayList(oooOOO.SJowARcXwM);
        }
        this.OooO00o = oooOOO.OooO00o;
        this.OooO0O0 = oooOOO.OooO0O0;
        this.OooO0OO = oooOOO.OooO0OO;
        this.OooO0Oo = oooOOO.OooO0Oo;
        this.OooO0o0 = oooOOO.OooO0o0;
        this.OooO0o = oooOOO.OooO0o;
        this.OooO0oO = oooOOO.OooO0oO;
        this.OooO0oo = oooOOO.OooO0oo;
        this.OooO = oooOOO.OooO;
        this.OooOO0 = oooOOO.OooOO0;
        this.OooOO0O = oooOOO.OooOO0O;
        this.OooOO0o = oooOOO.OooOO0o;
        this.OooOOO0 = oooOOO.OooOOO0;
        this.spaceCharRatio = oooOOO.spaceCharRatio;
        this.lastWasNewline = oooOOO.lastWasNewline;
        this.repeatFirstLineIndent = oooOOO.repeatFirstLineIndent;
        this.linesWritten = oooOOO.linesWritten;
        this.arabicOptions = oooOOO.arabicOptions;
        this.HISPj7KHQ7 = oooOOO.HISPj7KHQ7;
        this.OooOOO = oooOOO.OooOOO;
        this.OooOOOO = oooOOO.OooOOOO;
        this.splittedRow = oooOOO.splittedRow;
        if (oooOOO.OooOOOO) {
            this.OooOOo0 = new LinkedList();
            Iterator it2 = oooOOO.OooOOo0.iterator();
            while (it2.hasNext()) {
                C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) it2.next();
                if (r7n8df4ovs instanceof C6771o0ooOO0) {
                    this.OooOOo0.add(new C6771o0ooOO0((C6771o0ooOO0) r7n8df4ovs));
                } else {
                    this.OooOOo0.add(r7n8df4ovs);
                }
            }
            C6706OooOOO oooOOO2 = oooOOO.OooOOOo;
            if (oooOOO2 != null) {
                this.OooOOOo = DxDJysLV5r(oooOOO2);
            }
        }
        this.OooOOo = oooOOO.OooOOo;
        this.firstLineY = oooOOO.firstLineY;
        this.DxDJysLV5r = oooOOO.DxDJysLV5r;
        this.BsUTWEAMAI = oooOOO.BsUTWEAMAI;
        this.firstLineYDone = oooOOO.firstLineYDone;
        this.OooOOoo = oooOOO.OooOOoo;
        this.useAscender = oooOOO.useAscender;
        this.filledWidth = oooOOO.filledWidth;
        this.adjustFirstLine = oooOOO.adjustFirstLine;
        this.inheritGraphicState = oooOOO.inheritGraphicState;
        this.ignoreSpacingBefore = oooOOO.ignoreSpacingBefore;
    }

    public final boolean OooO00o() {
        return this.ignoreSpacingBefore;
    }

    public final void OooO0OO() {
        this.adjustFirstLine = false;
    }

    public final void OooO0Oo(o000oOoO o000oooo) {
        this.OooO0o0 = o000oooo;
        this.OooO0o = null;
        C6706OooOOO oooOOO = this.OooOOOo;
        if (oooOOO != null) {
            oooOOO.OooO0Oo(o000oooo);
        }
    }

    public final void OooO0o() {
        this.filledWidth = 0.0f;
    }

    public final void OooO0o0(o000oOoO[] o000ooooArr) {
        this.OooO0o = o000ooooArr;
        this.OooO0o0 = o000ooooArr[3];
        C6706OooOOO oooOOO = this.OooOOOo;
        if (oooOOO != null) {
            oooOOO.OooO0o0(o000ooooArr);
        }
    }

    public final void OooO0oO(int i) {
        if (i < 0 || i > 3) {
            throw new RuntimeException(C6665HISPj7KHQ7.HISPj7KHQ7(i, "invalid.run.direction.1"));
        }
        this.HISPj7KHQ7 = i;
    }

    public final void OooO0oo(float f, float f2, float f3, float f4) {
        this.DxDJysLV5r = Math.min(f, f3);
        this.Wja3o2vx62 = Math.max(f2, f4);
        this.eyd3OXAZgV = Math.min(f2, f4);
        float max = Math.max(f, f3);
        this.BsUTWEAMAI = max;
        this.OooO00o = this.Wja3o2vx62;
        float f5 = max - this.DxDJysLV5r;
        this.OooOO0o = f5;
        if (f5 < 0.0f) {
            this.OooOO0o = 0.0f;
        }
        this.OooOOO0 = true;
    }

    public final void OooOO0(Phrase phrase) {
        this.OyIbF7L6XB = null;
        this.OooOOOO = false;
        this.OooOOOo = null;
        this.OooOOo0 = null;
        this.OooOOo = 0;
        this.splittedRow = -1;
        this.OooOOoo = phrase;
    }

    public final void OooOO0O(boolean z) {
        this.useAscender = z;
    }

    /* JADX WARNING: type inference failed for: r4v38, types: [oOOO0O0O.o0ooO0OO.OoooO0, java.lang.Object, oOOO0O0O.o0ooOO0O.HISPj7KHQ7] */
    /* JADX WARNING: Code restructure failed: missing block: B:399:0x0774, code lost:
        r24 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:463:0x08c9, code lost:
        r1 = r0.OyIbF7L6XB;
        r1.HISPj7KHQ7 = r1.OooO0OO;
        r2 = r1.OooO0o;
        r1.BsUTWEAMAI = r2;
        r1.OyIbF7L6XB = r1.OooO;
        r1.OooO00o = r1.OooOO0;
        r1.OooO0O0 = r1.OooOO0O;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x08e1, code lost:
        if (r1.OooOOO0 != false) goto L_0x08f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:465:0x08e3, code lost:
        java.lang.System.arraycopy(r1.OooO0Oo, 0, r1.eyd3OXAZgV, 0, r2);
        java.lang.System.arraycopy(r1.OooO0o0, 0, r1.DxDJysLV5r, 0, r1.BsUTWEAMAI);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:467:0x08f7, code lost:
        if (r1.HISPj7KHQ7 == 1) goto L_0x0911;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:468:0x08f9, code lost:
        r2 = r1.OooO0oO;
        r4 = r1.OooO0O0;
        java.lang.System.arraycopy(r2, r4, r1.R7N8DF4OVS, r4, r1.BsUTWEAMAI - r4);
        r2 = r1.OooO0oo;
        r4 = r1.OooO0O0;
        java.lang.System.arraycopy(r2, r4, r1.cWbN6pumKk, r4, r1.BsUTWEAMAI - r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:469:0x0911, code lost:
        r6 = r17;
     */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0397  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x03f2  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0409  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x040e  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x0438  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x0590  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x0593  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x05ce A[LOOP:5: B:308:0x05b5->B:314:0x05ce, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x05d9  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x064d  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x0657  */
    /* JADX WARNING: Removed duplicated region for block: B:524:0x0a2e  */
    /* JADX WARNING: Removed duplicated region for block: B:532:0x0a5e  */
    /* JADX WARNING: Removed duplicated region for block: B:533:0x0a60  */
    /* JADX WARNING: Removed duplicated region for block: B:536:0x0a6b  */
    /* JADX WARNING: Removed duplicated region for block: B:537:0x0a6e  */
    /* JADX WARNING: Removed duplicated region for block: B:541:0x0a82  */
    /* JADX WARNING: Removed duplicated region for block: B:564:0x05fe A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:606:0x0aba A[EDGE_INSN: B:606:0x0aba->B:549:0x0aba ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OyIbF7L6XB(boolean r35) {
        /*
            r34 = this;
            r0 = r34
            r1 = r35
            boolean r3 = r0.OooOOOO
            r4 = 0
            r6 = 3
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 1
            if (r3 == 0) goto L_0x06af
            boolean r3 = r0.OooOOO0
            if (r3 == 0) goto L_0x06a0
            r0.linesWritten = r4
            r0.OooOOO = r9
            r3 = r10
        L_0x0017:
            java.util.LinkedList r11 = r0.OooOOo0
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L_0x0022
            r7 = r10
            goto L_0x0690
        L_0x0022:
            java.util.LinkedList r11 = r0.OooOOo0
            java.lang.Object r11 = r11.getFirst()
            oOOO0O0O.o0oo0ooo.R7N8DF4OVS r11 = (oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS) r11
            int r12 = r11.type()
            r13 = 12
            if (r12 != r13) goto L_0x0184
            com.itextpdf.text.Paragraph r11 = (com.itextpdf.text.Paragraph) r11
            r12 = r4
            r13 = r12
        L_0x0036:
            if (r12 >= r7) goto L_0x014e
            float r13 = r0.OooO00o
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            if (r14 != 0) goto L_0x00ae
            oOOO0O0O.o0ooO0OO.OooOOO r14 = new oOOO0O0O.o0ooO0OO.OooOOO
            oOOO0O0O.o0ooO0OO.o000oOoO r15 = r0.OooO0o0
            r14.<init>(r15)
            r0.OooOOOo = r14
            int r15 = r11.getAlignment()
            r14.R7N8DF4OVS = r15
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            float r15 = r11.getIndentationLeft()
            float r16 = r11.getFirstLineIndent()
            float r15 = r16 + r15
            r14.OooO0oo = r15
            r14.lastWasNewline = r10
            r14.repeatFirstLineIndent = r4
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            float r15 = r11.getExtraParagraphSpace()
            r14.OooOO0O = r15
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            float r15 = r11.getIndentationLeft()
            r14.OooO = r15
            r14.lastWasNewline = r10
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            float r15 = r11.getIndentationRight()
            r14.OooOO0 = r15
            r14.lastWasNewline = r10
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            float r15 = r11.getLeading()
            float r5 = r11.getMultipliedLeading()
            r14.OooO0OO = r15
            r14.OooO0Oo = r5
            oOOO0O0O.o0ooO0OO.OooOOO r5 = r0.OooOOOo
            int r14 = r0.HISPj7KHQ7
            r5.OooO0oO(r14)
            oOOO0O0O.o0ooO0OO.OooOOO r5 = r0.OooOOOo
            int r14 = r0.arabicOptions
            r5.arabicOptions = r14
            float r14 = r0.spaceCharRatio
            r5.spaceCharRatio = r14
            r5.Wja3o2vx62(r11)
            if (r3 == 0) goto L_0x00a3
            boolean r5 = r0.adjustFirstLine
            if (r5 != 0) goto L_0x00ac
        L_0x00a3:
            float r5 = r0.OooO00o
            float r14 = r11.getSpacingBefore()
            float r5 = r5 - r14
            r0.OooO00o = r5
        L_0x00ac:
            r5 = r10
            goto L_0x00af
        L_0x00ae:
            r5 = r4
        L_0x00af:
            oOOO0O0O.o0ooO0OO.OooOOO r14 = r0.OooOOOo
            if (r3 != 0) goto L_0x00b9
            float r15 = r0.OooOOO
            int r15 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r15 != 0) goto L_0x00c0
        L_0x00b9:
            boolean r15 = r0.adjustFirstLine
            if (r15 == 0) goto L_0x00c0
            boolean r15 = r0.useAscender
            goto L_0x00c1
        L_0x00c0:
            r15 = r4
        L_0x00c1:
            r14.useAscender = r15
            boolean r15 = r0.inheritGraphicState
            r14.inheritGraphicState = r15
            float r15 = r0.DxDJysLV5r
            r14.DxDJysLV5r = r15
            float r15 = r0.BsUTWEAMAI
            r14.BsUTWEAMAI = r15
            float r15 = r0.OooO00o
            r14.OooO00o = r15
            float r15 = r0.OooOO0o
            r14.OooOO0o = r15
            boolean r15 = r0.OooOOO0
            r14.OooOOO0 = r15
            float r15 = r0.eyd3OXAZgV
            r14.eyd3OXAZgV = r15
            float r15 = r0.Wja3o2vx62
            r14.Wja3o2vx62 = r15
            boolean r14 = r11.getKeepTogether()
            if (r14 == 0) goto L_0x00f3
            if (r5 == 0) goto L_0x00f3
            if (r3 == 0) goto L_0x00f1
            boolean r5 = r0.adjustFirstLine
            if (r5 != 0) goto L_0x00f3
        L_0x00f1:
            r5 = r10
            goto L_0x00f4
        L_0x00f3:
            r5 = r4
        L_0x00f4:
            if (r1 != 0) goto L_0x00fd
            if (r5 == 0) goto L_0x00fb
            if (r12 != 0) goto L_0x00fb
            goto L_0x00fd
        L_0x00fb:
            r14 = r4
            goto L_0x00fe
        L_0x00fd:
            r14 = r10
        L_0x00fe:
            oOOO0O0O.o0ooO0OO.o000oOoO r15 = r0.OooO0o0
            boolean r15 = OooO0O0(r15)
            if (r15 == 0) goto L_0x010d
            if (r14 != 0) goto L_0x010d
            oOOO0O0O.o0ooO0OO.o000oOoO r15 = r0.OooO0o0
            r15.Oooo000(r11)
        L_0x010d:
            oOOO0O0O.o0ooO0OO.OooOOO r15 = r0.OooOOOo
            int r15 = r15.OyIbF7L6XB(r14)
            oOOO0O0O.o0ooO0OO.o000oOoO r4 = r0.OooO0o0
            boolean r4 = OooO0O0(r4)
            if (r4 == 0) goto L_0x0122
            if (r14 != 0) goto L_0x0122
            oOOO0O0O.o0ooO0OO.o000oOoO r4 = r0.OooO0o0
            r4.OooO0oO(r11)
        L_0x0122:
            oOOO0O0O.o0ooO0OO.OooOOO r4 = r0.OooOOOo
            r4.getClass()
            float r4 = r4.filledWidth
            float r14 = r0.filledWidth
            int r14 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r14 <= 0) goto L_0x0131
            r0.filledWidth = r4
        L_0x0131:
            r4 = r15 & 1
            if (r4 != 0) goto L_0x013d
            if (r5 == 0) goto L_0x013d
            r0.OooOOOo = r8
            r0.OooO00o = r13
            goto L_0x0690
        L_0x013d:
            if (r1 != 0) goto L_0x014d
            if (r5 != 0) goto L_0x0142
            goto L_0x014d
        L_0x0142:
            if (r12 != 0) goto L_0x0148
            r0.OooOOOo = r8
            r0.OooO00o = r13
        L_0x0148:
            int r12 = r12 + r10
            r13 = r15
            r4 = 0
            goto L_0x0036
        L_0x014d:
            r13 = r15
        L_0x014e:
            oOOO0O0O.o0ooO0OO.OooOOO r3 = r0.OooOOOo
            int r4 = r3.linesWritten
            if (r4 <= 0) goto L_0x0161
            float r5 = r3.OooO00o
            r0.OooO00o = r5
            int r5 = r0.linesWritten
            int r5 = r5 + r4
            r0.linesWritten = r5
            float r4 = r3.OooOOO
            r0.OooOOO = r4
        L_0x0161:
            float r3 = r3.OooO0O0
            r0.OooO0O0 = r3
            r3 = r13 & 1
            if (r3 == 0) goto L_0x0179
            r0.OooOOOo = r8
            java.util.LinkedList r3 = r0.OooOOo0
            r3.removeFirst()
            float r3 = r0.OooO00o
            float r4 = r11.getSpacingAfter()
            float r3 = r3 - r4
            r0.OooO00o = r3
        L_0x0179:
            r3 = r13 & 2
            if (r3 == 0) goto L_0x017f
            goto L_0x0690
        L_0x017f:
            r2 = r1
            r1 = -1
        L_0x0181:
            r3 = 0
            goto L_0x0698
        L_0x0184:
            int r4 = r11.type()
            r5 = 14
            if (r4 == r5) goto L_0x069b
            int r4 = r11.type()
            r5 = 23
            if (r4 != r5) goto L_0x0614
            oOOO0O0O.o0ooO0OO.o0ooOO0 r11 = (oOOO0O0O.o0ooO0OO.C6771o0ooOO0) r11
            int r4 = r0.HISPj7KHQ7
            int r5 = r11.o0000o
            r0.HISPj7KHQ7 = r5
            if (r5 != r6) goto L_0x01a0
            r5 = r10
            goto L_0x01a1
        L_0x01a0:
            r5 = 0
        L_0x01a1:
            java.util.ArrayList r12 = r11.o0000OO0
            int r12 = r12.size()
            int r13 = r11.o0000o0O
            if (r12 > r13) goto L_0x01b4
            java.util.LinkedList r4 = r0.OooOOo0
            r4.removeFirst()
            r17 = r3
            goto L_0x0302
        L_0x01b4:
            float r12 = r0.OooO00o
            float r13 = r0.OooOOO
            float r12 = r12 + r13
            int r13 = r0.OooOOo
            if (r13 != 0) goto L_0x01c4
            boolean r13 = r0.adjustFirstLine
            if (r13 == 0) goto L_0x01c4
            float r13 = r11.o0000oO0
            float r12 = r12 - r13
        L_0x01c4:
            r21 = r12
            float r12 = r0.eyd3OXAZgV
            int r12 = (r21 > r12 ? 1 : (r21 == r12 ? 0 : -1))
            if (r12 < 0) goto L_0x0318
            float r12 = r0.Wja3o2vx62
            int r12 = (r21 > r12 ? 1 : (r21 == r12 ? 0 : -1))
            if (r12 <= 0) goto L_0x01d4
            goto L_0x0318
        L_0x01d4:
            float r12 = r0.DxDJysLV5r
            r0.OooO0O0 = r9
            boolean r13 = r11.OooOOOO()
            if (r13 == 0) goto L_0x01e9
            float r13 = r11.o0000Oo
            float r14 = r0.filledWidth
            int r14 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r14 <= 0) goto L_0x01f4
            r0.filledWidth = r13
            goto L_0x01f4
        L_0x01e9:
            float r13 = r0.OooOO0o
            float r14 = r11.o0000o0o
            float r13 = r13 * r14
            r14 = 1120403456(0x42c80000, float:100.0)
            float r13 = r13 / r14
            r11.OooOoo(r13)
        L_0x01f4:
            r11.OooOo00()
            int r14 = r11.o0000o0O
            int r15 = r11.OooO0O0()
            int r9 = r14 - r15
            float r23 = r11.OooO00o()
            float r17 = r11.OooO0Oo()
            float r17 = r17 - r23
            boolean r18 = r11.OooOOOo()
            if (r18 == 0) goto L_0x021b
            int r6 = r0.OooOOo
            if (r6 > r9) goto L_0x021b
            boolean r7 = r11.o0000oOo
            if (r7 != 0) goto L_0x0219
            if (r6 == r9) goto L_0x021b
        L_0x0219:
            r6 = r10
            goto L_0x021c
        L_0x021b:
            r6 = 0
        L_0x021c:
            if (r6 != 0) goto L_0x0221
            float r7 = r21 - r17
            goto L_0x0223
        L_0x0221:
            r7 = r21
        L_0x0223:
            int r8 = r0.OooOOo
            if (r8 >= r14) goto L_0x0229
            r0.OooOOo = r14
        L_0x0229:
            boolean r8 = r11.OooOOo0()
            if (r8 == 0) goto L_0x023a
            float r8 = r0.eyd3OXAZgV
            float r8 = r7 - r8
            int r2 = r0.OooOOo
            oOOO0O0O.o0ooO0OO.o00oO0O r2 = r11.SJowARcXwM(r8, r2)
            goto L_0x023b
        L_0x023a:
            r2 = 0
        L_0x023b:
            boolean r8 = r11.OooOOo0()
            if (r8 == 0) goto L_0x024f
            int r8 = r2.HISPj7KHQ7
            java.util.ArrayList r10 = r11.o0000OO0
            int r10 = r10.size()
            r17 = 1
            int r10 = r10 + -1
            if (r8 >= r10) goto L_0x025b
        L_0x024f:
            float r7 = r7 - r23
            float r2 = r0.eyd3OXAZgV
            float r2 = r7 - r2
            int r8 = r0.OooOOo
            oOOO0O0O.o0ooO0OO.o00oO0O r2 = r11.SJowARcXwM(r2, r8)
        L_0x025b:
            float r8 = r0.eyd3OXAZgV
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 < 0) goto L_0x0318
            float r8 = r0.Wja3o2vx62
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0269
            goto L_0x0318
        L_0x0269:
            int r8 = r2.HISPj7KHQ7
            r10 = 1
            int r8 = r8 + r10
            float r10 = r2.Wja3o2vx62
            float r7 = r7 - r10
            r17 = r3
            oOOO0O0O.o0ooO0O.DxDJysLV5r r3 = r0.LOGGER
            r3.getClass()
            r18 = r7
            r3 = r8
        L_0x027a:
            int r7 = r0.OooOOo
            if (r3 <= r7) goto L_0x0291
            java.util.ArrayList r7 = r11.o0000OO0
            int r7 = r7.size()
            if (r3 >= r7) goto L_0x0291
            oOOO0O0O.o0ooO0OO.oo000o r7 = r11.OooO0oO(r3)
            boolean r7 = r7.o0000OO0
            if (r7 == 0) goto L_0x0291
            r7 = -1
            int r3 = r3 + r7
            goto L_0x027a
        L_0x0291:
            java.util.ArrayList r7 = r11.o0000OO0
            int r7 = r7.size()
            r19 = 1
            int r7 = r7 + -1
            if (r3 >= r7) goto L_0x02a7
            oOOO0O0O.o0ooO0OO.oo000o r7 = r11.OooO0oO(r3)
            boolean r7 = r7.o0000OO0
            if (r7 != 0) goto L_0x02a7
            int r3 = r3 + 1
        L_0x02a7:
            int r7 = r0.OooOOo
            if (r3 <= r7) goto L_0x02ad
            if (r3 < r8) goto L_0x02bb
        L_0x02ad:
            if (r3 != r14) goto L_0x02c2
            oOOO0O0O.o0ooO0OO.oo000o r7 = r11.OooO0oO(r14)
            boolean r7 = r7.o0000OO0
            if (r7 == 0) goto L_0x02c2
            boolean r7 = r11.o0000oo0
            if (r7 == 0) goto L_0x02c2
        L_0x02bb:
            float r7 = r0.eyd3OXAZgV
            r8 = 0
            r11.o0000oo0 = r8
            r8 = r3
            goto L_0x02c4
        L_0x02c2:
            r7 = r18
        L_0x02c4:
            oOOO0O0O.o0ooO0O.DxDJysLV5r r3 = r0.LOGGER
            r3.getClass()
            boolean r3 = r11.OooOOo()
            if (r3 == 0) goto L_0x02da
            if (r8 <= 0) goto L_0x02da
            r18 = r14
            r3 = 1
            int r14 = r8 + -1
            r2.HISPj7KHQ7(r11, r14)
            goto L_0x02dc
        L_0x02da:
            r18 = r14
        L_0x02dc:
            boolean r3 = r11.o0000oOo
            if (r3 != 0) goto L_0x02e2
            float r7 = r7 + r23
        L_0x02e2:
            boolean r3 = r11.OooOOoo()
            if (r3 != 0) goto L_0x031b
            int r2 = r0.splittedRow
            r3 = -1
            if (r2 == r3) goto L_0x02f1
            r0.splittedRow = r3
            goto L_0x035f
        L_0x02f1:
            int r2 = r0.OooOOo
            if (r8 != r2) goto L_0x035f
            java.util.ArrayList r2 = r11.o0000OO0
            int r2 = r2.size()
            if (r8 != r2) goto L_0x030c
            java.util.LinkedList r2 = r0.OooOOo0
            r2.removeFirst()
        L_0x0302:
            r3 = r17
        L_0x0304:
            r4 = 0
            r6 = 3
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 1
            goto L_0x0017
        L_0x030c:
            boolean r1 = r11.o0000oOo
            if (r1 != 0) goto L_0x0313
            r1 = 1
            if (r8 == r1) goto L_0x0318
        L_0x0313:
            java.util.ArrayList r1 = r11.o0000OO0
            r1.remove(r8)
        L_0x0318:
            r7 = 2
            goto L_0x0690
        L_0x031b:
            boolean r3 = r11.OooOOo()
            if (r3 == 0) goto L_0x0338
            int r3 = r0.OooOOo
            if (r3 < r8) goto L_0x0334
            int r3 = r0.splittedRow
            r14 = -2
            if (r3 != r14) goto L_0x0338
            int r3 = r11.o0000o0O
            if (r3 == 0) goto L_0x0334
            boolean r3 = r11.OooOOOo()
            if (r3 == 0) goto L_0x0338
        L_0x0334:
            r2 = -1
            r0.splittedRow = r2
            goto L_0x035f
        L_0x0338:
            java.util.ArrayList r3 = r11.o0000OO0
            int r3 = r3.size()
            if (r8 >= r3) goto L_0x035f
            float r2 = r2.eyd3OXAZgV
            float r2 = r2 - r10
            float r7 = r7 - r2
            float r2 = r0.eyd3OXAZgV
            float r2 = r7 - r2
            oOOO0O0O.o0ooO0OO.oo000o r3 = r11.OooO0oO(r8)
            oOOO0O0O.o0ooO0OO.oo000o r2 = r3.SJowARcXwM(r11, r8, r2)
            if (r2 != 0) goto L_0x0361
            oOOO0O0O.o0ooO0O.DxDJysLV5r r2 = r0.LOGGER
            r2.getClass()
            r2 = -1
            r0.splittedRow = r2
            int r2 = r0.OooOOo
            if (r2 != r8) goto L_0x035f
            goto L_0x0318
        L_0x035f:
            r10 = 1
            goto L_0x0395
        L_0x0361:
            int r3 = r0.splittedRow
            if (r8 == r3) goto L_0x0387
            r3 = 1
            int r10 = r8 + 1
            r0.splittedRow = r10
            oOOO0O0O.o0ooO0OO.o0ooOO0 r3 = new oOOO0O0O.o0ooO0OO.o0ooOO0
            r3.<init>((oOOO0O0O.o0ooO0OO.C6771o0ooOO0) r11)
            java.util.LinkedList r7 = r0.OooOOo0
            r10 = 0
            r7.set(r10, r3)
            java.util.ArrayList r7 = r3.o0000OO0
            r14 = r18
        L_0x0379:
            int r10 = r0.OooOOo
            if (r14 >= r10) goto L_0x0384
            r10 = 0
            r7.set(r14, r10)
            r10 = 1
            int r14 = r14 + r10
            goto L_0x0379
        L_0x0384:
            r10 = 1
            r11 = r3
            goto L_0x0388
        L_0x0387:
            r10 = 1
        L_0x0388:
            float r7 = r0.eyd3OXAZgV
            java.util.ArrayList r3 = r11.o0000OO0
            int r8 = r8 + r10
            r3.add(r8, r2)
            oOOO0O0O.o0ooO0O.DxDJysLV5r r2 = r0.LOGGER
            r2.getClass()
        L_0x0395:
            if (r1 != 0) goto L_0x0593
            int r2 = r11.OooO0o0()
            if (r2 == r10) goto L_0x03b1
            r3 = 2
            if (r2 == r3) goto L_0x03a9
            if (r5 == 0) goto L_0x03ae
            float r2 = r0.OooOO0o
        L_0x03a4:
            float r2 = r2 - r13
        L_0x03a5:
            float r2 = r2 + r12
            r20 = r2
            goto L_0x03b8
        L_0x03a9:
            if (r5 != 0) goto L_0x03ae
            float r2 = r0.OooOO0o
            goto L_0x03a4
        L_0x03ae:
            r20 = r12
            goto L_0x03b8
        L_0x03b1:
            float r2 = r0.OooOO0o
            float r2 = r2 - r13
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            goto L_0x03a5
        L_0x03b8:
            oOOO0O0O.o0ooO0OO.o0ooOO0 r2 = new oOOO0O0O.o0ooO0OO.o0ooOO0
            r2.<init>()
            r2.R7N8DF4OVS(r11)
            java.util.ArrayList r3 = r2.o0000OO0
            if (r6 != 0) goto L_0x03dd
            if (r9 <= 0) goto L_0x03dd
            r5 = 0
            java.util.ArrayList r10 = r11.OooO(r5, r9)
            oOOO0O0O.o0ooO0OO.o000oOoO r5 = r0.OooO0o0
            boolean r5 = OooO0O0(r5)
            if (r5 == 0) goto L_0x03d9
            oOOO0O0O.o0ooO0OO.o0OOO0o r5 = r2.OooO0OO()
            r5.o0000OO = r10
        L_0x03d9:
            r3.addAll(r10)
            goto L_0x03e4
        L_0x03dd:
            if (r15 >= 0) goto L_0x03e1
            r5 = 0
            goto L_0x03e2
        L_0x03e1:
            r5 = r15
        L_0x03e2:
            r2.o0000o0O = r5
        L_0x03e4:
            int r5 = r0.OooOOo
            java.util.ArrayList r5 = r11.OooO(r5, r8)
            oOOO0O0O.o0ooO0OO.o000oOoO r10 = r0.OooO0o0
            boolean r10 = OooO0O0(r10)
            if (r10 == 0) goto L_0x03f8
            oOOO0O0O.o0ooO0OO.o0ooOOo r10 = r2.cWbN6pumKk()
            r10.o0000OO = r5
        L_0x03f8:
            r3.addAll(r5)
            boolean r5 = r11.OooOOo0()
            r10 = 1
            r5 = r5 ^ r10
            java.util.ArrayList r12 = r11.o0000OO0
            int r12 = r12.size()
            if (r8 >= r12) goto L_0x040e
            r2.o0000oOo = r10
            r5 = 1
            r10 = 1
            goto L_0x0410
        L_0x040e:
            r10 = r5
            r5 = 0
        L_0x0410:
            if (r15 <= 0) goto L_0x0430
            boolean r12 = r2.o0000oOo
            if (r12 == 0) goto L_0x0430
            if (r10 == 0) goto L_0x0430
            int r10 = r9 + r15
            java.util.ArrayList r9 = r11.OooO(r9, r10)
            oOOO0O0O.o0ooO0OO.o000oOoO r10 = r0.OooO0o0
            boolean r10 = OooO0O0(r10)
            if (r10 == 0) goto L_0x042c
            oOOO0O0O.o0ooO0OO.o0ooOoO r10 = r2.OyIbF7L6XB()
            r10.o0000OO = r9
        L_0x042c:
            r3.addAll(r9)
            goto L_0x0431
        L_0x0430:
            r15 = 0
        L_0x0431:
            int r9 = r3.size()
            int r9 = r9 - r15
            if (r9 <= 0) goto L_0x0590
            int r9 = r3.size()
            r10 = 1
            int r9 = r9 - r10
            int r9 = r9 - r15
            java.lang.Object r3 = r3.get(r9)
            oOOO0O0O.o0ooO0OO.oo000o r3 = (oOOO0O0O.o0ooO0OO.oo000o) r3
            boolean r10 = r11.OooOOO0(r5)
            if (r10 == 0) goto L_0x0457
            float r10 = r3.eyd3OXAZgV()
            float r12 = r0.eyd3OXAZgV
            float r7 = r7 - r12
            float r7 = r7 + r10
            r3.o0000Oo0 = r7
            r7 = r12
            goto L_0x0458
        L_0x0457:
            r10 = 0
        L_0x0458:
            oOOO0O0O.o0ooO0OO.o000oOoO[] r12 = r0.OooO0o
            if (r12 == 0) goto L_0x0491
            r13 = 3
            r12 = r12[r13]
            boolean r12 = OooO0O0(r12)
            if (r12 == 0) goto L_0x046c
            oOOO0O0O.o0ooO0OO.o000oOoO[] r12 = r0.OooO0o
            r12 = r12[r13]
            r12.Oooo000(r11)
        L_0x046c:
            oOOO0O0O.o0ooO0OO.o000oOoO[] r12 = r0.OooO0o
            r18 = 0
            r19 = -1
            r17 = r2
            r22 = r12
            r17.OooOooo(r18, r19, r20, r21, r22)
            oOOO0O0O.o0ooO0OO.o000oOoO[] r12 = r0.OooO0o
            r13 = 3
            r12 = r12[r13]
            boolean r12 = OooO0O0(r12)
            if (r12 == 0) goto L_0x048b
            oOOO0O0O.o0ooO0OO.o000oOoO[] r12 = r0.OooO0o
            r12 = r12[r13]
            r12.OooO0oO(r11)
        L_0x048b:
            r26 = r4
            r25 = r7
            goto L_0x0552
        L_0x0491:
            oOOO0O0O.o0ooO0OO.o000oOoO r12 = r0.OooO0o0
            boolean r12 = OooO0O0(r12)
            if (r12 == 0) goto L_0x049e
            oOOO0O0O.o0ooO0OO.o000oOoO r12 = r0.OooO0o0
            r12.Oooo000(r11)
        L_0x049e:
            oOOO0O0O.o0ooO0OO.o000oOoO r12 = r0.OooO0o0
            float[] r13 = r2.o0000OoO
            int r13 = r13.length
            r14 = 0
            int r18 = java.lang.Math.min(r14, r13)
            if (r18 != 0) goto L_0x04ac
            r14 = 0
            goto L_0x04ad
        L_0x04ac:
            r14 = 1
        L_0x04ad:
            if (r14 == 0) goto L_0x04e3
            r25 = r7
            r7 = r18
            r15 = 0
        L_0x04b4:
            if (r7 >= r13) goto L_0x04c0
            float[] r1 = r2.o0000o0
            r1 = r1[r7]
            float r15 = r15 + r1
            r1 = 1
            int r7 = r7 + r1
            r1 = r35
            goto L_0x04b4
        L_0x04c0:
            r12.OoooO0()
            r1 = 1176256512(0x461c4000, float:10000.0)
            if (r18 != 0) goto L_0x04cc
            r7 = r1
            r26 = r4
            goto L_0x04cf
        L_0x04cc:
            r26 = r4
            r7 = 0
        L_0x04cf:
            float r4 = r20 - r7
            float r15 = r15 + r7
            float r15 = r15 + r1
            r1 = 1184645120(0x469c4000, float:20000.0)
            r7 = -971227136(0xffffffffc61c4000, float:-10000.0)
            r12.Oooo0(r4, r7, r15, r1)
            r12.OooO0o()
            r12.OooOooo()
            goto L_0x04e7
        L_0x04e3:
            r26 = r4
            r25 = r7
        L_0x04e7:
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r12.OooOOoo()
            oOOO0O0O.o0ooO0OO.o000oOoO r4 = r12.OooOOoo()
            oOOO0O0O.o0ooO0OO.o000oOoO r7 = r12.OooOOoo()
            oOOO0O0O.o0ooO0OO.o000oOoO[] r1 = new oOOO0O0O.o0ooO0OO.o000oOoO[]{r12, r1, r4, r7}
            r17 = r2
            r19 = r13
            r22 = r1
            r17.OooOooo(r18, r19, r20, r21, r22)
            r4 = 0
            r7 = r1[r4]
            oOOO0O0O.o0ooO0OO.OoooO0 r4 = new oOOO0O0O.o0ooO0OO.OoooO0
            r4.<init>()
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.ARTIFACT
            r4.o0000OO0 = r13
            r13 = 0
            r4.o0000OO = r13
            com.itextpdf.text.AccessibleElementId r13 = new com.itextpdf.text.AccessibleElementId
            r13.<init>()
            r4.o0000OOO = r13
            r7.Oooo000(r4)
            r7.OoooO0()
            r13 = 1
            r15 = r1[r13]
            r7.eyd3OXAZgV(r15)
            r7.Oooo0oO()
            r7.OoooO0()
            r13 = 2
            r7.OoooOoo(r13)
            r7.Oooo0o()
            r15 = r1[r13]
            r7.eyd3OXAZgV(r15)
            r7.Oooo0oO()
            r7.OooO0oO(r4)
            r4 = 3
            r1 = r1[r4]
            r7.eyd3OXAZgV(r1)
            if (r14 == 0) goto L_0x0545
            r12.Oooo0oO()
        L_0x0545:
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            boolean r1 = OooO0O0(r1)
            if (r1 == 0) goto L_0x0552
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            r1.OooO0oO(r11)
        L_0x0552:
            boolean r1 = r11.o0000oOo
            if (r1 != 0) goto L_0x0559
            r11.Wja3o2vx62(r8)
        L_0x0559:
            int r1 = r0.splittedRow
            if (r1 != r8) goto L_0x0571
            java.util.ArrayList r1 = r11.o0000OO0
            int r1 = r1.size()
            if (r8 >= r1) goto L_0x0571
            java.util.ArrayList r1 = r11.o0000OO0
            java.lang.Object r1 = r1.get(r8)
            oOOO0O0O.o0ooO0OO.oo000o r1 = (oOOO0O0O.o0ooO0OO.oo000o) r1
            r1.Wja3o2vx62(r2, r9)
            goto L_0x0585
        L_0x0571:
            if (r8 <= 0) goto L_0x0585
            java.util.ArrayList r1 = r11.o0000OO0
            int r1 = r1.size()
            if (r8 >= r1) goto L_0x0585
            oOOO0O0O.o0ooO0OO.oo000o r1 = r11.OooO0oO(r8)
            r4 = 1
            int r7 = r8 + -1
            r1.OyIbF7L6XB(r11, r7, r2, r9)
        L_0x0585:
            boolean r1 = r11.OooOOO0(r5)
            if (r1 == 0) goto L_0x058d
            r3.o0000Oo0 = r10
        L_0x058d:
            r7 = r25
            goto L_0x05a4
        L_0x0590:
            r26 = r4
            goto L_0x05a4
        L_0x0593:
            r26 = r4
            boolean r1 = r11.OooOO0o()
            if (r1 == 0) goto L_0x05a4
            float r1 = r0.eyd3OXAZgV
            r2 = -830472192(0xffffffffce800000, float:-1.07374182E9)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x05a4
            r7 = r1
        L_0x05a4:
            r0.OooO00o = r7
            r1 = 0
            r0.OooOOO = r1
            r0.OooO0O0 = r1
            if (r6 != 0) goto L_0x05b5
            boolean r1 = r11.o0000oOo
            if (r1 != 0) goto L_0x05b5
            float r7 = r7 + r23
            r0.OooO00o = r7
        L_0x05b5:
            java.util.ArrayList r1 = r11.o0000OO0
            int r1 = r1.size()
            if (r8 >= r1) goto L_0x05d1
            r1 = 0
            float r2 = r11.OooO0oo(r8, r1)
            r1 = 0
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 > 0) goto L_0x05d1
            boolean r1 = r11.OooOO0(r8)
            if (r1 == 0) goto L_0x05ce
            goto L_0x05d1
        L_0x05ce:
            r1 = 1
            int r8 = r8 + r1
            goto L_0x05b5
        L_0x05d1:
            java.util.ArrayList r1 = r11.o0000OO0
            int r1 = r1.size()
            if (r8 < r1) goto L_0x05fe
            float r1 = r0.OooO00o
            float r2 = r11.o0000oOO
            float r3 = r1 - r2
            float r4 = r0.eyd3OXAZgV
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x05e8
            r0.OooO00o = r4
            goto L_0x05eb
        L_0x05e8:
            float r1 = r1 - r2
            r0.OooO00o = r1
        L_0x05eb:
            java.util.LinkedList r1 = r0.OooOOo0
            r1.removeFirst()
            r1 = -1
            r0.splittedRow = r1
            r2 = 0
            r0.OooOOo = r2
            r2 = r26
            r0.HISPj7KHQ7 = r2
            r2 = r35
            goto L_0x0181
        L_0x05fe:
            r1 = -1
            int r2 = r0.splittedRow
            if (r2 <= r1) goto L_0x0610
            java.util.ArrayList r1 = r11.o0000OO0
            int r2 = r0.OooOOo
        L_0x0607:
            if (r2 >= r8) goto L_0x0610
            r3 = 0
            r1.set(r2, r3)
            r3 = 1
            int r2 = r2 + r3
            goto L_0x0607
        L_0x0610:
            r0.OooOOo = r8
            goto L_0x0318
        L_0x0614:
            r17 = r3
            r1 = -1
            int r2 = r11.type()
            r3 = 55
            if (r2 != r3) goto L_0x062e
            r2 = r35
            if (r2 == 0) goto L_0x0629
            java.util.LinkedList r3 = r0.OooOOo0
            r3.removeFirst()
            goto L_0x0696
        L_0x0629:
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOO(r11)
            r1 = 0
            throw r1
        L_0x062e:
            r2 = r35
            int r3 = r11.type()
            r4 = 37
            if (r3 != r4) goto L_0x0691
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x063d:
            r3.add(r11)
            java.util.LinkedList r5 = r0.OooOOo0
            r5.removeFirst()
            java.util.LinkedList r5 = r0.OooOOo0
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0657
            java.util.LinkedList r5 = r0.OooOOo0
            java.lang.Object r5 = r5.getFirst()
            oOOO0O0O.o0oo0ooo.R7N8DF4OVS r5 = (oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS) r5
            r11 = r5
            goto L_0x0658
        L_0x0657:
            r11 = 0
        L_0x0658:
            if (r11 == 0) goto L_0x0660
            int r5 = r11.type()
            if (r5 == r4) goto L_0x063d
        L_0x0660:
            oOOO0O0O.o0ooO0OO.OooOo0O r4 = new oOOO0O0O.o0ooO0OO.OooOo0O
            boolean r5 = r0.useAscender
            r4.<init>(r3, r5)
            float r5 = r0.DxDJysLV5r
            float r6 = r0.eyd3OXAZgV
            float r7 = r0.BsUTWEAMAI
            float r8 = r0.OooO00o
            r4.Wja3o2vx62(r5, r6, r7, r8)
            boolean r5 = r0.ignoreSpacingBefore
            oOOO0O0O.o0ooO0OO.OooOOO r6 = r4.OyIbF7L6XB
            r6.ignoreSpacingBefore = r5
            oOOO0O0O.o0ooO0OO.o000oOoO r5 = r0.OooO0o0
            int r5 = r4.HISPj7KHQ7(r5, r2)
            float r4 = r4.BsUTWEAMAI
            r0.OooO00o = r4
            r4 = 0
            r0.OooOOO = r4
            r4 = 1
            r6 = r5 & 1
            if (r6 != 0) goto L_0x0696
            java.util.LinkedList r1 = r0.OooOOo0
            r1.addAll(r3)
            r7 = r5
        L_0x0690:
            return r7
        L_0x0691:
            java.util.LinkedList r3 = r0.OooOOo0
            r3.removeFirst()
        L_0x0696:
            r3 = r17
        L_0x0698:
            r1 = r2
            goto L_0x0304
        L_0x069b:
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOO(r11)
            r1 = 0
            throw r1
        L_0x06a0:
            com.itextpdf.text.DocumentException r1 = new com.itextpdf.text.DocumentException
            java.lang.String r2 = "irregular.columns.are.not.supported.in.composite.mode"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r1.<init>((java.lang.String) r2)
            throw r1
        L_0x06af:
            r2 = r1
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            OooO0O0(r1)
            r34.eyd3OXAZgV()
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r1 = r0.OyIbF7L6XB
            if (r1 != 0) goto L_0x06be
            r1 = 1
            return r1
        L_0x06be:
            r1 = 1
            r3 = 0
            r0.OooOOO = r3
            r4 = 0
            r0.linesWritten = r4
            float r4 = r0.spaceCharRatio
            r5 = 2
            java.lang.Object[] r12 = new java.lang.Object[r5]
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r3)
            r12[r1] = r5
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.firstLineY = r1
            int r1 = r0.HISPj7KHQ7
            oOOO0O0O.o0ooO0OO.o000oOoO r3 = r0.OooO0o0
            if (r3 == 0) goto L_0x06fd
            com.itextpdf.text.pdf.R7N8DF4OVS r5 = r3.o0000OOo
            boolean r6 = OooO0O0(r3)
            if (r6 != 0) goto L_0x06f8
            oOOO0O0O.o0ooO0OO.o000oOoO r6 = r0.OooO0o0
            boolean r7 = r0.inheritGraphicState
            oOOO0O0O.o0ooO0OO.o000oOoO r8 = r6.OooOOoo()
            if (r7 == 0) goto L_0x06f5
            oOOO0O0O.o0ooO0OO.OoooOO0 r7 = r6.o0000Oo0
            r8.o0000Oo0 = r7
            java.util.ArrayList r6 = r6.o0000Oo
            r8.o0000Oo = r6
        L_0x06f5:
            r13 = r3
            r3 = r8
            goto L_0x0702
        L_0x06f8:
            oOOO0O0O.o0ooO0OO.o000oOoO r6 = r0.OooO0o0
            r13 = r3
            r3 = r6
            goto L_0x0702
        L_0x06fd:
            if (r2 == 0) goto L_0x0ac2
            r3 = 0
            r5 = 0
            r13 = 0
        L_0x0702:
            if (r2 != 0) goto L_0x0718
            r6 = 0
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r7 != 0) goto L_0x0710
            com.itextpdf.text.pdf.SJowARcXwM r4 = r3.o0000OOO
            float r4 = r4.OooOooo()
            goto L_0x0718
        L_0x0710:
            r6 = 981668463(0x3a83126f, float:0.001)
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x0718
            r4 = r6
        L_0x0718:
            boolean r6 = r0.OooOOO0
            if (r6 != 0) goto L_0x074f
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r6 = r0.OyIbF7L6XB
            java.util.ArrayList r6 = r6.SJowARcXwM
            java.util.Iterator r6 = r6.iterator()
            r7 = 0
        L_0x0725:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0747
            java.lang.Object r8 = r6.next()
            oOOO0O0O.o0ooO0OO.OoooO r8 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r8
            boolean r9 = r8.cWbN6pumKk()
            if (r9 != 0) goto L_0x0742
            oOOO0O0O.o0ooO0OO.OoooooO r8 = r8.eyd3OXAZgV
            float r8 = r8.DxDJysLV5r()
            float r7 = java.lang.Math.max(r7, r8)
            goto L_0x0725
        L_0x0742:
            r8.getClass()
            r1 = 0
            throw r1
        L_0x0747:
            float r6 = r0.OooO0OO
            float r8 = r0.OooO0Oo
            float r7 = r7 * r8
            float r7 = r7 + r6
            r0.OooO0O0 = r7
        L_0x074f:
            r6 = 0
            r8 = 0
            r10 = 0
        L_0x0752:
            boolean r7 = r0.lastWasNewline
            if (r7 == 0) goto L_0x0759
            float r7 = r0.OooO0oo
            goto L_0x075b
        L_0x0759:
            float r7 = r0.OooO
        L_0x075b:
            boolean r9 = r0.OooOOO0
            if (r9 == 0) goto L_0x0915
            float r9 = r0.OooOO0o
            float r11 = r0.OooOO0
            float r11 = r11 + r7
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 > 0) goto L_0x0778
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r1 = r0.OyIbF7L6XB
            boolean r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x0774
            r24 = 3
            goto L_0x0a08
        L_0x0774:
            r24 = 2
            goto L_0x0a08
        L_0x0778:
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r9 = r0.OyIbF7L6XB
            boolean r9 = r9.DxDJysLV5r()
            if (r9 == 0) goto L_0x0784
        L_0x0780:
            r24 = 1
            goto L_0x0a08
        L_0x0784:
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r9 = r0.OyIbF7L6XB
            float r11 = r0.DxDJysLV5r
            float r14 = r0.OooOO0o
            float r14 = r14 - r7
            float r15 = r0.OooOO0
            float r27 = r14 - r15
            int r14 = r0.R7N8DF4OVS
            int r15 = r0.arabicOptions
            r17 = r6
            float r6 = r0.eyd3OXAZgV
            r18 = r4
            float r4 = r0.OooO00o
            r19 = r13
            float r13 = r0.OooOOO
            r25 = r9
            r26 = r11
            r28 = r6
            r29 = r4
            r30 = r13
            r31 = r14
            r32 = r1
            r33 = r15
            oOOO0O0O.o0ooO0OO.ooOO r4 = r25.BsUTWEAMAI(r26, r27, r28, r29, r30, r31, r32, r33)
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r6 = r0.OyIbF7L6XB
            boolean r6 = r6.OooOO0o
            if (r4 != 0) goto L_0x07bc
        L_0x07b9:
            r6 = r17
            goto L_0x0780
        L_0x07bc:
            float r6 = r0.OooO0OO
            float r9 = r0.OooO0Oo
            r11 = 0
            r13 = 0
        L_0x07c2:
            java.util.ArrayList r14 = r4.HISPj7KHQ7
            int r15 = r14.size()
            if (r11 >= r15) goto L_0x07fe
            java.lang.Object r14 = r14.get(r11)
            oOOO0O0O.o0ooO0OO.OoooO r14 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r14
            boolean r15 = r14.cWbN6pumKk()
            r20 = r5
            boolean r5 = r14.OooO0OO
            if (r15 == 0) goto L_0x07e3
            r14.getClass()
            if (r5 != 0) goto L_0x07e1
        L_0x07df:
            r5 = 1
            goto L_0x07fa
        L_0x07e1:
            r5 = 0
            throw r5
        L_0x07e3:
            if (r5 == 0) goto L_0x07ed
            float r5 = r14.OooO0Oo
            float r5 = java.lang.Math.max(r5, r13)
        L_0x07eb:
            r13 = r5
            goto L_0x07df
        L_0x07ed:
            oOOO0O0O.o0ooO0OO.OoooooO r5 = r14.eyd3OXAZgV
            float r5 = r5.DxDJysLV5r()
            float r5 = r5 * r9
            float r5 = r5 + r6
            float r5 = java.lang.Math.max(r5, r13)
            goto L_0x07eb
        L_0x07fa:
            int r11 = r11 + r5
            r5 = r20
            goto L_0x07c2
        L_0x07fe:
            r20 = r5
            r5 = 1
            r11 = 0
            int r9 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r9 <= 0) goto L_0x0807
            r6 = r13
        L_0x0807:
            r9 = 2
            float[] r11 = new float[r9]
            r9 = 0
            r11[r9] = r6
            r13 = -971227136(0xffffffffc61c4000, float:-10000.0)
            r11[r5] = r13
            boolean r5 = r0.useAscender
            if (r5 == 0) goto L_0x085f
            float r5 = r0.firstLineY
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x085f
            r5 = 0
            r6 = 0
        L_0x0820:
            int r9 = r14.size()
            if (r5 >= r9) goto L_0x085b
            java.lang.Object r9 = r14.get(r5)
            oOOO0O0O.o0ooO0OO.OoooO r9 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r9
            boolean r11 = r9.cWbN6pumKk()
            if (r11 != 0) goto L_0x0856
            oOOO0O0O.o0ooO0OO.OoooooO r11 = r9.eyd3OXAZgV
            float r9 = r9.BsUTWEAMAI()
            r15 = 0
            int r16 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r16 <= 0) goto L_0x083e
            goto L_0x083f
        L_0x083e:
            r9 = 0
        L_0x083f:
            com.itextpdf.text.pdf.HISPj7KHQ7 r15 = r11.eyd3OXAZgV()
            float r11 = r11.DxDJysLV5r()
            r13 = 1
            float r11 = r15.SJowARcXwM(r11, r13)
            float r11 = r11 + r9
            float r6 = java.lang.Math.max(r6, r11)
            int r5 = r5 + r13
            r13 = -971227136(0xffffffffc61c4000, float:-10000.0)
            goto L_0x0820
        L_0x0856:
            r9.getClass()
            r1 = 0
            throw r1
        L_0x085b:
            r13 = 1
            r0.OooO0O0 = r6
            goto L_0x086e
        L_0x085f:
            r13 = 1
            r5 = 0
            r6 = r11[r5]
            r5 = r11[r13]
            float r9 = r0.OooOOO
            float r5 = r5 - r9
            float r5 = java.lang.Math.max(r6, r5)
            r0.OooO0O0 = r5
        L_0x086e:
            float r5 = r0.OooO00o
            float r6 = r0.Wja3o2vx62
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x08c9
            float r6 = r0.OooO0O0
            float r5 = r5 - r6
            float r6 = r0.eyd3OXAZgV
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0880
            goto L_0x08c9
        L_0x0880:
            r0.OooO00o = r5
            if (r2 != 0) goto L_0x08a6
            if (r8 != 0) goto L_0x08a6
            boolean r5 = r4.SJowARcXwM
            if (r5 == 0) goto L_0x089e
            oOOO0O0O.o0ooO0OO.o000oOoO r5 = r0.OooO0o0
            boolean r5 = r5.OooOoO0()
            if (r5 == 0) goto L_0x089e
            oOOO0O0O.o0ooO0OO.o000oOoO r5 = r0.OooO0o0
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.REVERSEDCHARS
            r8 = 0
            r9 = 0
            r5.OooO00o(r6, r9, r8)
            r17 = 1
            goto L_0x089f
        L_0x089e:
            r8 = 0
        L_0x089f:
            r3.OooO0OO(r8)
            r6 = r17
            r8 = 1
            goto L_0x08a8
        L_0x08a6:
            r6 = r17
        L_0x08a8:
            float r5 = r0.firstLineY
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x08b4
            float r5 = r0.OooO00o
            r0.firstLineY = r5
        L_0x08b4:
            float r5 = r0.OooOO0o
            float r9 = r4.eyd3OXAZgV
            float r5 = r5 - r9
            float r9 = r0.filledWidth
            int r9 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x08c1
            r0.filledWidth = r5
        L_0x08c1:
            float r5 = r0.DxDJysLV5r
            r17 = r6
            r14 = r8
            r13 = 0
            goto L_0x0a27
        L_0x08c9:
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r1 = r0.OyIbF7L6XB
            int r2 = r1.OooO0OO
            r1.HISPj7KHQ7 = r2
            int r2 = r1.OooO0o
            r1.BsUTWEAMAI = r2
            int r4 = r1.OooO
            r1.OyIbF7L6XB = r4
            int r4 = r1.OooOO0
            r1.OooO00o = r4
            int r4 = r1.OooOO0O
            r1.OooO0O0 = r4
            boolean r4 = r1.OooOOO0
            if (r4 != 0) goto L_0x08f4
            char[] r4 = r1.OooO0Oo
            char[] r5 = r1.eyd3OXAZgV
            r6 = 0
            java.lang.System.arraycopy(r4, r6, r5, r6, r2)
            oOOO0O0O.o0ooO0OO.OoooO[] r2 = r1.OooO0o0
            oOOO0O0O.o0ooO0OO.OoooO[] r4 = r1.DxDJysLV5r
            int r5 = r1.BsUTWEAMAI
            java.lang.System.arraycopy(r2, r6, r4, r6, r5)
        L_0x08f4:
            int r2 = r1.HISPj7KHQ7
            r4 = 1
            if (r2 == r4) goto L_0x0911
            byte[] r2 = r1.OooO0oO
            int r4 = r1.OooO0O0
            byte[] r5 = r1.R7N8DF4OVS
            int r6 = r1.BsUTWEAMAI
            int r6 = r6 - r4
            java.lang.System.arraycopy(r2, r4, r5, r4, r6)
            int[] r2 = r1.OooO0oo
            int r4 = r1.OooO0O0
            int[] r5 = r1.cWbN6pumKk
            int r1 = r1.BsUTWEAMAI
            int r1 = r1 - r4
            java.lang.System.arraycopy(r2, r4, r5, r4, r1)
        L_0x0911:
            r6 = r17
            goto L_0x0774
        L_0x0915:
            r18 = r4
            r20 = r5
            r17 = r6
            r19 = r13
            float r4 = r0.OooO00o
            float r5 = r0.OooO0O0
            float r4 = r4 - r5
        L_0x0922:
            float[] r5 = r34.BsUTWEAMAI()
            int r6 = r0.OooO0oO
            r9 = 1
            if (r6 != r9) goto L_0x092d
        L_0x092b:
            r15 = 0
            goto L_0x0973
        L_0x092d:
            float r11 = r0.OooO00o
            float r13 = r0.OooO0O0
            float r11 = r11 - r13
            r0.OooO00o = r11
            r11 = 2
            if (r6 != r11) goto L_0x0938
            goto L_0x096b
        L_0x0938:
            float[] r6 = r34.BsUTWEAMAI()
            int r13 = r0.OooO0oO
            if (r13 != r9) goto L_0x0941
            goto L_0x092b
        L_0x0941:
            if (r13 != r11) goto L_0x094b
            float r5 = r0.OooO00o
            float r6 = r0.OooO0O0
            float r5 = r5 - r6
            r0.OooO00o = r5
            goto L_0x096b
        L_0x094b:
            r11 = 0
            r13 = r5[r11]
            r14 = r6[r9]
            int r15 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r15 >= 0) goto L_0x096b
            r6 = r6[r11]
            r5 = r5[r9]
            int r15 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r15 < 0) goto L_0x095d
            goto L_0x096b
        L_0x095d:
            r15 = 4
            float[] r15 = new float[r15]
            r15[r11] = r13
            r15[r9] = r5
            r5 = 2
            r15[r5] = r6
            r5 = 3
            r15[r5] = r14
            goto L_0x0973
        L_0x096b:
            float r5 = r0.OooO0O0
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L_0x0922
            goto L_0x092b
        L_0x0973:
            if (r15 != 0) goto L_0x0988
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r1 = r0.OyIbF7L6XB
            boolean r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x097f
            r6 = 3
            goto L_0x0980
        L_0x097f:
            r6 = 2
        L_0x0980:
            r0.OooO00o = r4
            r24 = r6
            r6 = r17
            goto L_0x0a08
        L_0x0988:
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r5 = r0.OyIbF7L6XB
            boolean r5 = r5.DxDJysLV5r()
            if (r5 == 0) goto L_0x0994
            r0.OooO00o = r4
            goto L_0x07b9
        L_0x0994:
            r5 = 0
            r6 = r15[r5]
            r5 = 2
            r9 = r15[r5]
            float r6 = java.lang.Math.max(r6, r9)
            r9 = 1
            r11 = r15[r9]
            r9 = 3
            r13 = r15[r9]
            float r9 = java.lang.Math.min(r11, r13)
            float r9 = r9 - r6
            float r11 = r0.OooOO0
            float r13 = r7 + r11
            int r13 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r13 > 0) goto L_0x09bb
        L_0x09b1:
            r6 = r17
            r4 = r18
            r13 = r19
            r5 = r20
            goto L_0x0752
        L_0x09bb:
            oOOO0O0O.o0ooO0OO.DxDJysLV5r r13 = r0.OyIbF7L6XB
            float r9 = r9 - r7
            float r27 = r9 - r11
            int r9 = r0.R7N8DF4OVS
            int r11 = r0.arabicOptions
            float r14 = r0.eyd3OXAZgV
            float r15 = r0.OooO00o
            float r5 = r0.OooOOO
            r25 = r13
            r26 = r6
            r28 = r14
            r29 = r15
            r30 = r5
            r31 = r9
            r32 = r1
            r33 = r11
            oOOO0O0O.o0ooO0OO.ooOO r5 = r25.BsUTWEAMAI(r26, r27, r28, r29, r30, r31, r32, r33)
            if (r2 != 0) goto L_0x0a01
            if (r8 != 0) goto L_0x0a01
            boolean r8 = r5.SJowARcXwM
            if (r8 == 0) goto L_0x09fa
            oOOO0O0O.o0ooO0OO.o000oOoO r8 = r0.OooO0o0
            boolean r8 = r8.OooOoO0()
            if (r8 == 0) goto L_0x09fa
            oOOO0O0O.o0ooO0OO.o000oOoO r8 = r0.OooO0o0
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.REVERSEDCHARS
            r11 = 0
            r13 = 0
            r8.OooO00o(r9, r13, r11)
            r17 = 1
            goto L_0x09fc
        L_0x09fa:
            r11 = 0
            r13 = 0
        L_0x09fc:
            r3.OooO0OO(r11)
            r8 = 1
            goto L_0x0a02
        L_0x0a01:
            r13 = 0
        L_0x0a02:
            if (r5 != 0) goto L_0x0a24
            r0.OooO00o = r4
            goto L_0x07b9
        L_0x0a08:
            if (r8 == 0) goto L_0x0a23
            r3.OooOOOo()
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            if (r1 == r3) goto L_0x0a14
            r1.eyd3OXAZgV(r3)
        L_0x0a14:
            if (r6 == 0) goto L_0x0a23
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            boolean r1 = r1.OooOoO0()
            if (r1 == 0) goto L_0x0a23
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r0.OooO0o0
            r1.OooOOOO()
        L_0x0a23:
            return r24
        L_0x0a24:
            r4 = r5
            r5 = r6
            r14 = r8
        L_0x0a27:
            oOOO0O0O.o0ooO0OO.o000oOoO r6 = r0.OooO0o0
            OooO0O0(r6)
            if (r2 != 0) goto L_0x0a54
            r6 = 0
            r12[r6] = r10
            boolean r6 = r4.SJowARcXwM
            if (r6 == 0) goto L_0x0a37
            float r7 = r0.OooOO0
        L_0x0a37:
            float r5 = r5 + r7
            float r6 = r4.R7N8DF4OVS()
            float r6 = r6 + r5
            float r5 = r0.OooO00o
            r3.OooooOo(r6, r5)
            r6 = r20
            r7 = r4
            r8 = r3
            r9 = r19
            r10 = r12
            r11 = r18
            r6.OooOoO(r7, r8, r9, r10, r11)
            r5 = 0
            r6 = r12[r5]
            oOOO0O0O.o0ooO0OO.OoooooO r6 = (oOOO0O0O.o0ooO0OO.C6753OoooooO) r6
            r10 = r6
        L_0x0a54:
            boolean r5 = r0.repeatFirstLineIndent
            if (r5 == 0) goto L_0x0a60
            boolean r5 = r4.cWbN6pumKk()
            if (r5 == 0) goto L_0x0a60
            r5 = 1
            goto L_0x0a61
        L_0x0a60:
            r5 = 0
        L_0x0a61:
            r0.lastWasNewline = r5
            float r5 = r0.OooO00o
            boolean r6 = r4.cWbN6pumKk()
            if (r6 == 0) goto L_0x0a6e
            float r6 = r0.OooOO0O
            goto L_0x0a6f
        L_0x0a6e:
            r6 = 0
        L_0x0a6f:
            float r5 = r5 - r6
            r0.OooO00o = r5
            int r5 = r0.linesWritten
            r6 = 1
            int r5 = r5 + r6
            r0.linesWritten = r5
            r5 = 0
            r8 = 0
        L_0x0a7a:
            java.util.ArrayList r6 = r4.HISPj7KHQ7
            int r7 = r6.size()
            if (r8 >= r7) goto L_0x0aba
            java.lang.Object r6 = r6.get(r8)
            oOOO0O0O.o0ooO0OO.OoooO r6 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r6
            boolean r7 = r6.cWbN6pumKk()
            if (r7 == 0) goto L_0x0a98
            float r6 = r6.OooO0O0
            float r5 = java.lang.Math.min(r5, r6)
            r6 = 1
            r9 = 0
            r15 = 3
            goto L_0x0ab8
        L_0x0a98:
            oOOO0O0O.o0ooO0OO.OoooooO r7 = r6.eyd3OXAZgV
            float r6 = r6.BsUTWEAMAI()
            r9 = 0
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 >= 0) goto L_0x0aa4
            goto L_0x0aa5
        L_0x0aa4:
            r6 = r9
        L_0x0aa5:
            com.itextpdf.text.pdf.HISPj7KHQ7 r11 = r7.eyd3OXAZgV()
            float r7 = r7.DxDJysLV5r()
            r15 = 3
            float r7 = r11.SJowARcXwM(r7, r15)
            float r7 = r7 + r6
            float r5 = java.lang.Math.min(r5, r7)
            r6 = 1
        L_0x0ab8:
            int r8 = r8 + r6
            goto L_0x0a7a
        L_0x0aba:
            r6 = 1
            r9 = 0
            r15 = 3
            r0.OooOOO = r5
            r8 = r14
            goto L_0x09b1
        L_0x0ac2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "columntext.go.with.simulate.eq.eq.false.and.text.eq.eq.null"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6706OooOOO.OyIbF7L6XB(boolean):int");
    }

    public final float R7N8DF4OVS(ArrayList arrayList) {
        this.OooO0oO = 0;
        float f = this.OooO00o;
        if (f < this.eyd3OXAZgV || f > this.Wja3o2vx62) {
            this.OooO0oO = 1;
            return 0.0f;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            float[] fArr = (float[]) arrayList.get(i);
            float f2 = this.OooO00o;
            if (f2 >= fArr[0] && f2 <= fArr[1]) {
                return (fArr[2] * f2) + fArr[3];
            }
        }
        this.OooO0oO = 2;
        return 0.0f;
    }

    public final void SJowARcXwM() {
        OyIbF7L6XB(false);
    }

    public final void Wja3o2vx62(Phrase phrase) {
        if (phrase != null && !this.OooOOOO) {
            eyd3OXAZgV();
            if (this.OyIbF7L6XB == null) {
                this.OooOOoo = phrase;
                return;
            }
            for (C6662Wja3o2vx62 next : phrase.getChunks()) {
                C6692DxDJysLV5r dxDJysLV5r = this.OyIbF7L6XB;
                phrase.getTabSettings();
                dxDJysLV5r.SJowARcXwM.add(new C6736OoooO(next, (PdfAction) null));
            }
        }
    }

    public final float cWbN6pumKk() {
        return this.filledWidth;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0ooO0OO.DxDJysLV5r, java.lang.Object] */
    public final void eyd3OXAZgV() {
        if (this.OyIbF7L6XB == null && this.OooOOoo != null) {
            ? obj = new Object();
            obj.Wja3o2vx62 = 256;
            obj.eyd3OXAZgV = new char[256];
            obj.DxDJysLV5r = new C6736OoooO[256];
            obj.BsUTWEAMAI = 0;
            obj.R7N8DF4OVS = new byte[256];
            obj.cWbN6pumKk = new int[256];
            obj.SJowARcXwM = new ArrayList();
            obj.OyIbF7L6XB = 0;
            obj.OooO00o = 0;
            obj.OooO0O0 = 0;
            obj.OooO0Oo = new char[0];
            obj.OooO0o0 = new C6736OoooO[0];
            obj.OooO0o = 0;
            obj.OooO0oO = new byte[0];
            obj.OooO0oo = new int[0];
            obj.OooO = 0;
            obj.OooOO0 = 0;
            obj.OooOO0O = 0;
            obj.OooOO0o = false;
            this.OyIbF7L6XB = obj;
            for (C6662Wja3o2vx62 ooooO : this.OooOOoo.getChunks()) {
                C6692DxDJysLV5r dxDJysLV5r = this.OyIbF7L6XB;
                this.OooOOoo.getTabSettings();
                dxDJysLV5r.SJowARcXwM.add(new C6736OoooO(ooooO, (PdfAction) null));
            }
            this.OooOOoo = null;
        }
    }
}
