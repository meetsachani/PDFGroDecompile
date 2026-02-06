package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.log.Level;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.HashMap;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public final class oo000o implements C6798HISPj7KHQ7 {
    private final C6687DxDJysLV5r LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
    private int[] canvasesPos;
    public final o00Ooo[] o0000OO;
    public final boolean o0000OO0;
    public float[] o0000OOO;
    public final float[] o0000OOo;
    public boolean o0000Oo;
    public float o0000Oo0;
    public boolean o0000OoO;
    public PdfName o0000o0;
    public HashMap o0000o0O;
    public final AccessibleElementId o0000o0o;

    public oo000o(o00Ooo[] o00oooArr, oo000o oo000o) {
        int i = 0;
        this.o0000OO0 = false;
        this.o0000Oo0 = 0.0f;
        this.o0000Oo = false;
        this.o0000OoO = false;
        this.o0000o0 = PdfName.TR;
        this.o0000o0O = null;
        this.o0000o0o = new AccessibleElementId();
        this.o0000OO = o00oooArr;
        this.o0000OOO = new float[o00oooArr.length];
        this.o0000OOo = new float[o00oooArr.length];
        while (true) {
            float[] fArr = this.o0000OOo;
            if (i >= fArr.length) {
                break;
            }
            fArr[i] = 0.0f;
            i++;
        }
        if (oo000o != null) {
            this.o0000o0o = oo000o.o0000o0o;
            this.o0000o0 = oo000o.o0000o0;
            if (oo000o.o0000o0O != null) {
                this.o0000o0O = new HashMap(oo000o.o0000o0O);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = r0.o0000OOO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean DxDJysLV5r(oOOO0O0O.o0ooO0OO.o000oOoO r0) {
        /*
            if (r0 == 0) goto L_0x000c
            com.itextpdf.text.pdf.SJowARcXwM r0 = r0.o0000OOO
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.o000O0oo
            if (r0 == 0) goto L_0x000c
            r0 = 1
            goto L_0x000d
        L_0x000c:
            r0 = 0
        L_0x000d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.oo000o.DxDJysLV5r(oOOO0O0O.o0ooO0OO.o000oOoO):boolean");
    }

    public final void BsUTWEAMAI(o000oOoO[] o000ooooArr) {
        for (int i = 0; i < 4; i++) {
            o000oOoO o000oooo = o000ooooArr[i];
            C6756R7N8DF4OVS r7n8df4ovs = o000oooo.o0000OO0;
            int i2 = r7n8df4ovs.o0000OO0;
            o000oooo.Oooo0oO();
            int[] iArr = this.canvasesPos;
            int i3 = i * 2;
            if (i2 == iArr[i3 + 1]) {
                int i4 = iArr[i3];
                if (i4 > r7n8df4ovs.o0000OO0 || i4 < 0) {
                    throw new IndexOutOfBoundsException(C6665HISPj7KHQ7.Wja3o2vx62("the.new.size.must.be.positive.and.lt.eq.of.the.current.size", new Object[0]));
                }
                r7n8df4ovs.o0000OO0 = i4;
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.o0000Oo0 = 0.0f;
        this.LOGGER.getClass();
        int i = 0;
        while (true) {
            o00Ooo[] o00oooArr = this.o0000OO;
            if (i < o00oooArr.length) {
                o00Ooo o00ooo = o00oooArr[i];
                if (o00ooo != null) {
                    float OooO0oO = o00ooo.OooOo0o() ? o00ooo.OooO0oO() : o00ooo.OooOOo0();
                    if (OooO0oO > this.o0000Oo0 && o00ooo.OooOOoo() == 1) {
                        this.o0000Oo0 = OooO0oO;
                    }
                }
                i++;
            } else {
                this.o0000Oo = true;
                return;
            }
        }
    }

    public final void OyIbF7L6XB(C6771o0ooOO0 o0oooo0, int i, C6771o0ooOO0 o0oooo02, int i2) {
        int i3 = 0;
        while (true) {
            o00Ooo[] o00oooArr = this.o0000OO;
            if (i3 < o00oooArr.length) {
                o00Ooo o00ooo = o00oooArr[i3];
                if (o00ooo == null) {
                    int i4 = i;
                    while (o0oooo0.OooO0oO(i4).o0000OO[i3] == null && i4 > 0) {
                        i4--;
                    }
                    int i5 = i2;
                    while (o0oooo02.OooO0oO(i5).o0000OO[i3] == null && i5 > 0) {
                        i5--;
                    }
                    o00Ooo o00ooo2 = o0oooo0.OooO0oO(i4).o0000OO[i3];
                    o00Ooo o00ooo3 = o0oooo02.OooO0oO(i5).o0000OO[i3];
                    if (o00ooo2 != null) {
                        o00Ooo o00ooo4 = new o00Ooo(o00ooo3);
                        o00oooArr[i3] = o00ooo4;
                        int i6 = (i2 - i5) + 1;
                        o00ooo4.Oooo00O(o00ooo3.OooOOoo() - i6);
                        o00ooo2.Oooo00O(i6);
                        this.o0000Oo = false;
                    }
                    i3++;
                } else {
                    i3 += o00ooo.OooO0oo();
                }
            } else {
                return;
            }
        }
    }

    public final void R7N8DF4OVS(o000oOoO[] o000ooooArr, float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.canvasesPos == null) {
            this.canvasesPos = new int[8];
        }
        for (int i = 0; i < 4; i++) {
            o000oOoO o000oooo = o000ooooArr[i];
            C6756R7N8DF4OVS r7n8df4ovs = o000oooo.o0000OO0;
            int i2 = i * 2;
            this.canvasesPos[i2] = r7n8df4ovs.o0000OO0;
            o000oooo.OoooO0();
            o000ooooArr[i].OooOO0O((double) f, (double) f2, (double) f3, (double) f4, (double) f5, (double) f6);
            this.canvasesPos[i2 + 1] = r7n8df4ovs.o0000OO0;
        }
    }

    public final oo000o SJowARcXwM(C6771o0ooOO0 o0oooo0, int i, float f) {
        int i2;
        float[] fArr;
        o00Ooo[] o00oooArr;
        o00Ooo o00ooo;
        C6771o0ooOO0 o0oooo02 = o0oooo0;
        int i3 = i;
        float f2 = f;
        C6687DxDJysLV5r dxDJysLV5r = this.LOGGER;
        Level level = Level.ERROR;
        dxDJysLV5r.getClass();
        o00Ooo[] o00oooArr2 = this.o0000OO;
        o00Ooo[] o00oooArr3 = new o00Ooo[o00oooArr2.length];
        float[] fArr2 = new float[o00oooArr2.length];
        float[] fArr3 = new float[o00oooArr2.length];
        float[] fArr4 = new float[o00oooArr2.length];
        int i4 = 0;
        boolean z = true;
        while (i4 < o00oooArr2.length) {
            o00Ooo o00ooo2 = o00oooArr2[i4];
            if (o00ooo2 == null) {
                if (o0oooo02.OooOo0O(i3, i4)) {
                    int i5 = i3;
                    while (true) {
                        i5--;
                        if (!o0oooo02.OooOo0O(i5, i4)) {
                            break;
                        }
                        o0oooo02.OooO0oO(i5).eyd3OXAZgV();
                    }
                    oo000o OooO0oO = o0oooo02.OooO0oO(i5);
                    if (!(OooO0oO == null || (o00ooo = o00oooArr[i4]) == null)) {
                        o00Ooo o00ooo3 = new o00Ooo(o00ooo);
                        o00oooArr3[i4] = o00ooo3;
                        o00ooo3.OooOoo0((C6706OooOOO) null);
                        o00oooArr3[i4].Oooo00O(((o00oooArr = OooO0oO.o0000OO)[i4].OooOOoo() - i3) + i5);
                        z = false;
                    }
                }
                fArr = fArr4;
            } else {
                fArr2[i4] = o00ooo2.OooO0oO();
                fArr3[i4] = o00ooo2.OooOOO();
                fArr4[i4] = o00ooo2.OooOOo();
                o00ooo2.OooOOOo();
                o00Ooo o00ooo4 = new o00Ooo(o00ooo2);
                C6706OooOOO DxDJysLV5r = C6706OooOOO.DxDJysLV5r(o00ooo2.OooO());
                float OooOO0O = o00ooo2.OooOO0O() + o00ooo2.o0000OO0;
                float OooOO0 = (o00ooo2.OooOO0() + o00ooo2.o0000OOo) - f2;
                float OooOO0o = o00ooo2.o0000OOO - o00ooo2.OooOO0o();
                float OooOOO0 = o00ooo2.o0000OOo - o00ooo2.OooOOO0();
                int eyd3OXAZgV = o00ooo2.eyd3OXAZgV();
                fArr = fArr4;
                if (eyd3OXAZgV == 90 || eyd3OXAZgV == 270) {
                    if (OooOO0 > OooOOO0) {
                        OooOOO0 = OooOO0;
                    }
                    if (OooOO0O > OooOO0o) {
                        OooOO0o = OooOO0O;
                    }
                    DxDJysLV5r.OooO0oo(OooOO0, OooOO0O, OooOOO0, OooOO0o);
                    OooOOO0 = OooOO0o;
                } else {
                    float f3 = OooOO0 + 1.0E-5f;
                    if (o00ooo2.OooOo()) {
                        OooOO0o = 20000.0f;
                    }
                    if (OooOO0O > OooOO0o) {
                        OooOO0o = OooOO0O;
                    }
                    if (f3 > OooOOO0) {
                        OooOOO0 = f3;
                    }
                    DxDJysLV5r.OooO0oo(OooOO0O, f3, OooOO0o, OooOOO0);
                }
                try {
                    int OyIbF7L6XB = DxDJysLV5r.OyIbF7L6XB(true);
                    boolean z2 = DxDJysLV5r.OooO00o == OooOOO0;
                    if (z2) {
                        o00ooo4.OooOoo0(C6706OooOOO.DxDJysLV5r(o00ooo2.OooO()));
                        DxDJysLV5r.OooO0o();
                    } else if ((OyIbF7L6XB & 1) == 0) {
                        o00ooo4.OooOoo0(DxDJysLV5r);
                        DxDJysLV5r.OooO0o();
                    } else {
                        o00ooo4.Oooo000();
                    }
                    z = z && z2;
                    o00oooArr3[i4] = o00ooo4;
                    o00ooo2.OooOoO(f2);
                } catch (DocumentException e) {
                    throw new ExceptionConverter(e);
                }
            }
            i4++;
            o0oooo02 = o0oooo0;
            i3 = i;
            fArr4 = fArr;
        }
        float[] fArr5 = fArr4;
        if (z) {
            int i6 = 0;
            while (i6 < o00oooArr2.length) {
                o00Ooo o00ooo5 = o00oooArr2[i6];
                if (o00ooo5 == null) {
                    i2 = 1;
                } else {
                    o00ooo5.OooOoO(fArr2[i6]);
                    float f4 = fArr3[i6];
                    if (f4 > 0.0f) {
                        o00ooo5.OooOoo(f4);
                    } else {
                        o00ooo5.OooOooO(fArr5[i6]);
                    }
                    i2 = 1;
                }
                i6 += i2;
            }
            return null;
        }
        HISPj7KHQ7();
        oo000o oo000o = new oo000o(o00oooArr3, this);
        oo000o.o0000OOO = (float[]) this.o0000OOO.clone();
        return oo000o;
    }

    public final void Wja3o2vx62(C6771o0ooOO0 o0oooo0, int i) {
        int i2 = 0;
        while (true) {
            o00Ooo[] o00oooArr = this.o0000OO;
            if (i2 < o00oooArr.length) {
                o00Ooo o00ooo = o0oooo0.OooO0oO(i).o0000OO[i2];
                int i3 = i;
                while (o00ooo == null && i3 > 0) {
                    i3--;
                    o00ooo = o0oooo0.OooO0oO(i3).o0000OO[i2];
                }
                o00Ooo o00ooo2 = o00oooArr[i2];
                if (!(o00ooo2 == null || o00ooo == null)) {
                    o00ooo2.OooOoo0(o00ooo.OooO());
                    this.o0000Oo = false;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void cWbN6pumKk(float[] fArr) {
        int length = fArr.length;
        o00Ooo[] o00oooArr = this.o0000OO;
        if (length == o00oooArr.length) {
            int i = 0;
            System.arraycopy(fArr, 0, this.o0000OOO, 0, o00oooArr.length);
            this.o0000Oo = false;
            float f = 0.0f;
            while (i < fArr.length) {
                o00Ooo o00ooo = o00oooArr[i];
                if (o00ooo == null) {
                    f += fArr[i];
                } else {
                    o00ooo.o0000OO0 = f;
                    int OooO0oo = o00ooo.OooO0oo() + i;
                    while (i < OooO0oo) {
                        f += fArr[i];
                        i++;
                    }
                    i--;
                    o00ooo.o0000OOO = f;
                    o00ooo.o0000OOo = 0.0f;
                }
                i++;
            }
        }
    }

    public final float eyd3OXAZgV() {
        if (!this.o0000Oo) {
            HISPj7KHQ7();
        }
        return this.o0000Oo0;
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o0000o0O;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o0000o0O;
    }

    public final AccessibleElementId getId() {
        return this.o0000o0o;
    }

    public final PdfName getRole() {
        return this.o0000o0;
    }

    public final boolean isInline() {
        return false;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o0000o0O == null) {
            this.o0000o0O = new HashMap();
        }
        this.o0000o0O.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
        this.o0000o0 = pdfName;
    }

    public oo000o(oo000o oo000o) {
        o00Ooo[] o00oooArr;
        int i = 0;
        this.o0000OO0 = false;
        this.o0000Oo0 = 0.0f;
        this.o0000Oo = false;
        this.o0000OoO = false;
        this.o0000o0 = PdfName.TR;
        this.o0000o0O = null;
        this.o0000o0o = new AccessibleElementId();
        this.o0000OO0 = oo000o.o0000OO0;
        this.o0000Oo0 = oo000o.o0000Oo0;
        this.o0000Oo = oo000o.o0000Oo;
        this.o0000OO = new o00Ooo[oo000o.o0000OO.length];
        int i2 = 0;
        while (true) {
            o00oooArr = this.o0000OO;
            if (i2 >= o00oooArr.length) {
                break;
            }
            o00Ooo o00ooo = oo000o.o0000OO[i2];
            if (o00ooo != null) {
                if (o00ooo instanceof C6770o00ooo) {
                    o00oooArr[i2] = new C6770o00ooo((C6770o00ooo) o00ooo);
                } else {
                    o00oooArr[i2] = new o00Ooo(o00ooo);
                }
            }
            i2++;
        }
        float[] fArr = new float[o00oooArr.length];
        this.o0000OOO = fArr;
        System.arraycopy(oo000o.o0000OOO, 0, fArr, 0, o00oooArr.length);
        this.o0000OOo = new float[this.o0000OO.length];
        while (true) {
            float[] fArr2 = this.o0000OOo;
            if (i >= fArr2.length) {
                break;
            }
            fArr2[i] = 0.0f;
            i++;
        }
        this.o0000o0o = oo000o.o0000o0o;
        this.o0000o0 = oo000o.o0000o0;
        if (oo000o.o0000o0O != null) {
            this.o0000o0O = new HashMap(oo000o.o0000o0O);
        }
    }
}
