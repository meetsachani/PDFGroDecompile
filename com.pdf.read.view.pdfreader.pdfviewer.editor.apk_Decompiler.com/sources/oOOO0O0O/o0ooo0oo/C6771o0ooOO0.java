package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0oo0ooo.C6645OooO0oO;
import oOOO0O0O.o0oo0ooo.C6663cWbN6pumKk;
import oOOO0O0O.o0ooO000.C6666HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.o0ooOO0  reason: case insensitive filesystem */
public final class C6771o0ooOO0 implements C6645OooO0oO, C6666HISPj7KHQ7, C6798HISPj7KHQ7 {
    private final C6687DxDJysLV5r LOGGER;
    private o0ooOOo body;
    private boolean[] extendLastRow;
    private C6772o0ooOoO footer;
    private int footerRows;
    private o0OOO0o header;
    private boolean headersInEvent;
    private int horizontalAlignment;
    private boolean keepTogether;
    private boolean lockedWidth;
    private int numberOfWrittenRows;
    public PdfName o000;
    public float o0000OO;
    public ArrayList o0000OO0;
    public o00Ooo[] o0000OOO;
    public int o0000OOo;
    public float o0000Oo;
    public o00Ooo o0000Oo0;
    public float[] o0000OoO;
    public int o0000o;
    public float[] o0000o0;
    public int o0000o0O;
    public float o0000o0o;
    public float o0000oO0;
    public float o0000oOO;
    public boolean o0000oOo;
    public boolean o0000oo0;
    public boolean o0000ooO;
    public HashMap o000O000;
    public AccessibleElementId o000OoO;
    private boolean skipFirstHeader;
    private boolean skipLastFooter;
    private boolean splitLate;
    private boolean splitRows;

    public C6771o0ooOO0() {
        this.LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
        this.o0000OO0 = new ArrayList();
        this.o0000OO = 0.0f;
        this.o0000OOo = 0;
        this.o0000Oo0 = new o00Ooo(0);
        this.o0000Oo = 0.0f;
        this.o0000o0o = 80.0f;
        this.horizontalAlignment = 1;
        this.skipFirstHeader = false;
        this.skipLastFooter = false;
        this.o0000o = 1;
        this.lockedWidth = false;
        this.splitRows = true;
        this.extendLastRow = new boolean[]{false, false};
        this.splitLate = true;
        this.o0000oOo = true;
        this.o0000oo0 = true;
        this.o0000ooO = true;
        this.o000 = PdfName.TABLE;
        this.o000O000 = null;
        this.o000OoO = new AccessibleElementId();
        this.header = null;
        this.body = null;
        this.footer = null;
    }

    public static void BsUTWEAMAI(o0ooOOo o0ooooo, o000oOoO o000oooo) {
        if (o000oooo.o0000OOO.Oooo000().contains(o0ooooo.getRole())) {
            o000oooo.OooO0oO(o0ooooo);
        }
    }

    public static o0ooOOo OooOo0(o0ooOOo o0ooooo, o000oOoO o000oooo) {
        if (!o000oooo.o0000OOO.Oooo000().contains(o0ooooo.getRole())) {
            return null;
        }
        o000oooo.Oooo000(o0ooooo);
        return o0ooooo;
    }

    public final o00Ooo DxDJysLV5r(int i, int i2) {
        o00Ooo[] o00oooArr = ((oo000o) this.o0000OO0.get(i)).o0000OO;
        for (int i3 = 0; i3 < o00oooArr.length; i3++) {
            o00Ooo o00ooo = o00oooArr[i3];
            if (o00ooo != null && i2 >= i3 && i2 < o00ooo.OooO0oo() + i3) {
                return o00oooArr[i3];
            }
        }
        return null;
    }

    public final void HISPj7KHQ7(o00Ooo o00ooo) {
        boolean z;
        int i;
        o00Ooo[] o00oooArr;
        o00Ooo o00ooo2 = o00ooo instanceof C6770o00ooo ? new C6770o00ooo((C6770o00ooo) o00ooo) : new o00Ooo(o00ooo);
        int min = Math.min(Math.max(o00ooo2.OooO0oo(), 1), this.o0000OOO.length - this.o0000OOo);
        o00ooo2.OooOoOO(min);
        if (o00ooo2.OooOo00() == 1) {
            o00ooo2.Oooo00o(this.o0000o);
        }
        OooOooO();
        int i2 = this.o0000OOo;
        o00Ooo[] o00oooArr2 = this.o0000OOO;
        if (i2 < o00oooArr2.length) {
            o00oooArr2[i2] = o00ooo2;
            this.o0000OOo = i2 + min;
            z = true;
        } else {
            z = false;
        }
        OooOooO();
        while (true) {
            i = this.o0000OOo;
            o00oooArr = this.o0000OOO;
            if (i < o00oooArr.length) {
                break;
            }
            int length = this.o0000OoO.length;
            if (this.o0000o == 3) {
                o00Ooo[] o00oooArr3 = new o00Ooo[length];
                int length2 = o00oooArr.length;
                int i3 = 0;
                while (true) {
                    o00Ooo[] o00oooArr4 = this.o0000OOO;
                    if (i3 >= o00oooArr4.length) {
                        break;
                    }
                    o00Ooo o00ooo3 = o00oooArr4[i3];
                    int OooO0oo = o00ooo3.OooO0oo();
                    length2 -= OooO0oo;
                    o00oooArr3[length2] = o00ooo3;
                    i3 = (OooO0oo - 1) + i3 + 1;
                }
                this.o0000OOO = o00oooArr3;
            }
            oo000o oo000o = new oo000o(this.o0000OOO, (oo000o) null);
            if (this.o0000Oo > 0.0f) {
                oo000o.cWbN6pumKk(this.o0000o0);
                this.o0000OO = oo000o.eyd3OXAZgV() + this.o0000OO;
            }
            this.o0000OO0.add(oo000o);
            this.o0000OOO = new o00Ooo[length];
            this.o0000OOo = 0;
            OooOooO();
        }
        if (!z) {
            o00oooArr[i] = o00ooo2;
            this.o0000OOo = i + min;
        }
    }

    public final ArrayList OooO(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0 && i2 <= this.o0000OO0.size()) {
            while (i < i2) {
                oo000o OooO0oO = OooO0oO(i);
                if (!OooO0oO.o0000OoO) {
                    oo000o oo000o = new oo000o(OooO0oO);
                    o00Ooo[] o00oooArr = oo000o.o0000OO;
                    for (int i3 = 0; i3 < o00oooArr.length; i3++) {
                        o00Ooo o00ooo = o00oooArr[i3];
                        if (!(o00ooo == null || o00ooo.OooOOoo() == 1)) {
                            int min = Math.min(i2, o00ooo.OooOOoo() + i);
                            float f = 0.0f;
                            for (int i4 = i + 1; i4 < min; i4++) {
                                f += OooO0oO(i4).eyd3OXAZgV();
                            }
                            if (i3 >= 0 && i3 < oo000o.o0000OO.length) {
                                oo000o.o0000OOo[i3] = f;
                            }
                        }
                    }
                    oo000o.o0000OoO = true;
                    OooO0oO = oo000o;
                }
                arrayList.add(OooO0oO);
                i++;
            }
        }
        return arrayList;
    }

    public final float OooO00o() {
        int min = Math.min(this.o0000OO0.size(), this.o0000o0O);
        float f = 0.0f;
        for (int max = Math.max(0, this.o0000o0O - this.footerRows); max < min; max++) {
            oo000o oo000o = (oo000o) this.o0000OO0.get(max);
            if (oo000o != null) {
                f = oo000o.eyd3OXAZgV() + f;
            }
        }
        return f;
    }

    public final int OooO0O0() {
        return this.footerRows;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0ooO0OO.o0ooOOo, oOOO0O0O.o0ooO0OO.o0OOO0o] */
    public final o0OOO0o OooO0OO() {
        if (this.header == null) {
            ? o0ooooo = new o0ooOOo();
            o0ooooo.o0000Oo0 = PdfName.THEAD;
            this.header = o0ooooo;
        }
        return this.header;
    }

    public final float OooO0Oo() {
        int min = Math.min(this.o0000OO0.size(), this.o0000o0O);
        float f = 0.0f;
        for (int i = 0; i < min; i++) {
            oo000o oo000o = (oo000o) this.o0000OO0.get(i);
            if (oo000o != null) {
                f = oo000o.eyd3OXAZgV() + f;
            }
        }
        return f;
    }

    public final boolean OooO0o() {
        return this.keepTogether;
    }

    public final int OooO0o0() {
        return this.horizontalAlignment;
    }

    public final oo000o OooO0oO(int i) {
        return (oo000o) this.o0000OO0.get(i);
    }

    public final float OooO0oo(int i, boolean z) {
        oo000o oo000o;
        int i2;
        float f;
        if (this.o0000Oo <= 0.0f || i < 0 || i >= this.o0000OO0.size() || (oo000o = (oo000o) this.o0000OO0.get(i)) == null) {
            return 0.0f;
        }
        if (z) {
            oo000o.cWbN6pumKk(this.o0000o0);
        }
        float eyd3OXAZgV = oo000o.eyd3OXAZgV();
        for (int i3 = 0; i3 < this.o0000OoO.length; i3++) {
            if (OooOo0O(i, i3)) {
                int i4 = 1;
                while (true) {
                    i2 = i - i4;
                    if (!OooOo0O(i2, i3)) {
                        break;
                    }
                    i4++;
                }
                o00Ooo o00ooo = ((oo000o) this.o0000OO0.get(i2)).o0000OO[i3];
                if (o00ooo == null || o00ooo.OooOOoo() != i4 + 1) {
                    f = 0.0f;
                } else {
                    f = o00ooo.OooOOo0();
                    while (i4 > 0) {
                        f -= OooO0oo(i - i4, false);
                        i4--;
                    }
                }
                if (f > eyd3OXAZgV) {
                    eyd3OXAZgV = f;
                }
            }
        }
        oo000o.o0000Oo0 = eyd3OXAZgV;
        return eyd3OXAZgV;
    }

    public final boolean OooOO0(int i) {
        if (i < this.o0000OO0.size()) {
            oo000o OooO0oO = OooO0oO(i);
            int i2 = 0;
            while (true) {
                o00Ooo[] o00oooArr = OooO0oO.o0000OO;
                if (i2 >= o00oooArr.length) {
                    break;
                }
                o00Ooo o00ooo = o00oooArr[i2];
                if (o00ooo != null && o00ooo.OooOOoo() > 1) {
                    return true;
                }
                i2++;
            }
        }
        oo000o OooO0oO2 = i > 0 ? OooO0oO(i - 1) : null;
        if (OooO0oO2 != null) {
            int i3 = 0;
            while (true) {
                o00Ooo[] o00oooArr2 = OooO0oO2.o0000OO;
                if (i3 >= o00oooArr2.length) {
                    break;
                }
                o00Ooo o00ooo2 = o00oooArr2[i3];
                if (o00ooo2 != null && o00ooo2.OooOOoo() > 1) {
                    return true;
                }
                i3++;
            }
        }
        for (int i4 = 0; i4 < this.o0000OoO.length; i4++) {
            if (OooOo0O(i - 1, i4)) {
                return true;
            }
        }
        return false;
    }

    public final void OooOO0O() {
        this.LOGGER.getClass();
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            oo000o oo000o = (oo000o) it2.next();
            if (oo000o != null) {
                oo000o.o0000Oo = false;
                for (o00Ooo o00ooo : oo000o.o0000OO) {
                    if (o00ooo != null) {
                        o00ooo.OooOoO(0.0f);
                    }
                }
            }
        }
    }

    public final boolean OooOO0o() {
        return this.extendLastRow[0];
    }

    public final boolean OooOOO() {
        return this.headersInEvent;
    }

    public final boolean OooOOO0(boolean z) {
        return z ? this.extendLastRow[0] : this.extendLastRow[1];
    }

    public final boolean OooOOOO() {
        return this.lockedWidth;
    }

    public final boolean OooOOOo() {
        return this.skipFirstHeader;
    }

    public final boolean OooOOo() {
        return this.splitLate;
    }

    public final boolean OooOOo0() {
        return this.skipLastFooter;
    }

    public final boolean OooOOoo() {
        return this.splitRows;
    }

    public final void OooOo() {
        this.horizontalAlignment = 0;
    }

    public final void OooOo00() {
        int i = this.footerRows;
        int i2 = this.o0000o0O;
        if (i > i2) {
            this.footerRows = i2;
        }
    }

    public final boolean OooOo0O(int i, int i2) {
        o00Ooo o00ooo;
        if (i2 >= this.o0000OoO.length || i2 < 0 || i < 1) {
            return false;
        }
        int i3 = i - 1;
        if (((oo000o) this.o0000OO0.get(i3)) == null) {
            return false;
        }
        o00Ooo DxDJysLV5r = DxDJysLV5r(i3, i2);
        while (o00ooo == null && i3 > 0) {
            i3--;
            if (((oo000o) this.o0000OO0.get(i3)) == null) {
                return false;
            }
            DxDJysLV5r = DxDJysLV5r(i3, i2);
        }
        int i4 = i - i3;
        if (o00ooo.OooOOoo() == 1 && i4 > 1) {
            int i5 = i2 - 1;
            oo000o oo000o = (oo000o) this.o0000OO0.get(i3 + 1);
            i4--;
            o00ooo = oo000o.o0000OO[i5];
            while (o00ooo == null && i5 > 0) {
                i5--;
                o00ooo = oo000o.o0000OO[i5];
            }
        }
        return o00ooo != null && o00ooo.OooOOoo() > i4;
    }

    public final void OooOo0o(boolean z) {
        this.headersInEvent = z;
    }

    public final void OooOoO() {
        this.lockedWidth = true;
    }

    public final void OooOoO0(boolean z) {
        this.keepTogether = z;
    }

    public final void OooOoOO() {
        this.skipFirstHeader = false;
    }

    public final void OooOoo(float f) {
        if (this.o0000Oo != f) {
            this.o0000Oo = f;
            this.o0000OO = 0.0f;
            eyd3OXAZgV();
            if (this.o0000Oo > 0.0f) {
                this.o0000OO = 0.0f;
                for (int i = 0; i < this.o0000OO0.size(); i++) {
                    this.o0000OO = OooO0oo(i, true) + this.o0000OO;
                }
            }
        }
    }

    public final void OooOoo0() {
        this.splitLate = false;
    }

    public final void OooOooO() {
        int i = this.o0000o == 3 ? -1 : 1;
        while (OooOo0O(this.o0000OO0.size(), this.o0000OOo)) {
            this.o0000OOo += i;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0234, code lost:
        if (r2.eyd3OXAZgV() == 180) goto L_0x022b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0313  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float OooOooo(int r31, int r32, float r33, float r34, oOOO0O0O.o0ooO0OO.o000oOoO[] r35) {
        /*
            r30 = this;
            r1 = r30
            r0 = r31
            r2 = r32
            r10 = r35
            r11 = 1
            float r3 = r1.o0000Oo
            r12 = 0
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            r13 = 0
            if (r3 <= 0) goto L_0x055a
            java.util.ArrayList r3 = r1.o0000OO0
            int r14 = r3.size()
            if (r14 > 0) goto L_0x001a
            return r34
        L_0x001a:
            float[] r3 = r1.o0000OoO
            int r3 = r3.length
            if (r0 >= 0) goto L_0x0021
            r0 = r13
            goto L_0x0025
        L_0x0021:
            int r0 = java.lang.Math.min(r0, r3)
        L_0x0025:
            if (r2 >= 0) goto L_0x0029
        L_0x0027:
            r15 = r3
            goto L_0x002e
        L_0x0029:
            int r3 = java.lang.Math.min(r2, r3)
            goto L_0x0027
        L_0x002e:
            oOOO0O0O.o0ooO0O.DxDJysLV5r r2 = r1.LOGGER
            com.itextpdf.text.log.Level r3 = com.itextpdf.text.log.Level.ERROR
            r2.getClass()
            boolean r2 = r1.o0000ooO
            if (r2 == 0) goto L_0x003f
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r1.SJowARcXwM(r2, r13)
        L_0x003f:
            java.util.ArrayList r9 = r1.OooO(r13, r14)
            java.util.Iterator r16 = r9.iterator()
            r17 = r34
            r7 = r13
            r2 = 0
        L_0x004b:
            boolean r3 = r16.hasNext()
            if (r3 == 0) goto L_0x0559
            java.lang.Object r3 = r16.next()
            r6 = r3
            oOOO0O0O.o0ooO0OO.oo000o r6 = (oOOO0O0O.o0ooO0OO.oo000o) r6
            oOOO0O0O.o0ooO0OO.o0OOO0o r3 = r30.OooO0OO()
            java.util.ArrayList r3 = r3.o0000OO
            r18 = 3
            if (r3 == 0) goto L_0x007d
            oOOO0O0O.o0ooO0OO.o0OOO0o r3 = r30.OooO0OO()
            java.util.ArrayList r3 = r3.o0000OO
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L_0x007d
            if (r2 != 0) goto L_0x007d
            oOOO0O0O.o0ooO0OO.o0OOO0o r2 = r30.OooO0OO()
            r3 = r10[r18]
            oOOO0O0O.o0ooO0OO.o0ooOOo r2 = OooOo0(r2, r3)
        L_0x007a:
            r19 = r2
            goto L_0x00bf
        L_0x007d:
            oOOO0O0O.o0ooO0OO.o0ooOOo r3 = r30.cWbN6pumKk()
            java.util.ArrayList r3 = r3.o0000OO
            if (r3 == 0) goto L_0x009e
            oOOO0O0O.o0ooO0OO.o0ooOOo r3 = r30.cWbN6pumKk()
            java.util.ArrayList r3 = r3.o0000OO
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L_0x009e
            if (r2 != 0) goto L_0x009e
            oOOO0O0O.o0ooO0OO.o0ooOOo r2 = r30.cWbN6pumKk()
            r3 = r10[r18]
            oOOO0O0O.o0ooO0OO.o0ooOOo r2 = OooOo0(r2, r3)
            goto L_0x007a
        L_0x009e:
            oOOO0O0O.o0ooO0OO.o0ooOoO r3 = r30.OyIbF7L6XB()
            java.util.ArrayList r3 = r3.o0000OO
            if (r3 == 0) goto L_0x007a
            oOOO0O0O.o0ooO0OO.o0ooOoO r3 = r30.OyIbF7L6XB()
            java.util.ArrayList r3 = r3.o0000OO
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L_0x007a
            if (r2 != 0) goto L_0x007a
            oOOO0O0O.o0ooO0OO.o0ooOoO r2 = r30.OyIbF7L6XB()
            r3 = r10[r18]
            oOOO0O0O.o0ooO0OO.o0ooOOo r2 = OooOo0(r2, r3)
            goto L_0x007a
        L_0x00bf:
            if (r6 == 0) goto L_0x049d
            boolean r2 = r6.o0000Oo
            if (r2 != 0) goto L_0x00c8
            r6.HISPj7KHQ7()
        L_0x00c8:
            oOOO0O0O.o0ooO0OO.o00Ooo[] r5 = r6.o0000OO
            if (r15 >= 0) goto L_0x00cf
            int r2 = r5.length
        L_0x00cd:
            r4 = r2
            goto L_0x00d5
        L_0x00cf:
            int r2 = r5.length
            int r2 = java.lang.Math.min(r15, r2)
            goto L_0x00cd
        L_0x00d5:
            if (r0 >= 0) goto L_0x00d9
            r2 = r13
            goto L_0x00da
        L_0x00d9:
            r2 = r0
        L_0x00da:
            if (r2 < r4) goto L_0x00e7
            r23 = r0
            r1 = r6
            r11 = r7
            r31 = r15
            r28 = 0
            r15 = r9
            goto L_0x0496
        L_0x00e7:
            r3 = r33
        L_0x00e9:
            if (r2 < 0) goto L_0x00fd
            r20 = r5[r2]
            if (r20 == 0) goto L_0x00f0
            goto L_0x00fd
        L_0x00f0:
            if (r2 <= 0) goto L_0x00f9
            float[] r13 = r6.o0000OOO
            int r21 = r2 + -1
            r13 = r13[r21]
            float r3 = r3 - r13
        L_0x00f9:
            int r2 = r2 + -1
            r13 = 0
            goto L_0x00e9
        L_0x00fd:
            if (r2 >= 0) goto L_0x0100
            r2 = 0
        L_0x0100:
            r13 = r5[r2]
            if (r13 == 0) goto L_0x0107
            float r13 = r13.o0000OO0
            float r3 = r3 - r13
        L_0x0107:
            r13 = r3
            r3 = r10[r18]
            boolean r3 = oOOO0O0O.o0ooO0OO.oo000o.DxDJysLV5r(r3)
            if (r3 == 0) goto L_0x0115
            r3 = r10[r18]
            r3.Oooo000(r6)
        L_0x0115:
            r3 = r2
        L_0x0116:
            if (r3 >= r4) goto L_0x0480
            r2 = r5[r3]
            if (r2 != 0) goto L_0x012e
            r23 = r0
            r27 = r3
            r24 = r4
            r25 = r5
            r1 = r6
            r0 = r11
            r31 = r15
            r28 = 0
            r11 = r7
            r15 = r9
            goto L_0x0465
        L_0x012e:
            r21 = r10[r18]
            boolean r21 = oOOO0O0O.o0ooO0OO.oo000o.DxDJysLV5r(r21)
            if (r21 == 0) goto L_0x013b
            r12 = r10[r18]
            r12.Oooo000(r2)
        L_0x013b:
            float r12 = r6.o0000Oo0
            float[] r8 = r6.o0000OOo
            r8 = r8[r3]
            float r12 = r12 + r8
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r8 = r2.o0000Oo
            if (r8 != 0) goto L_0x0157
            boolean r23 = r2.cWbN6pumKk()
            if (r23 == 0) goto L_0x014d
            goto L_0x0157
        L_0x014d:
            r23 = r0
            r34 = r3
            r24 = r4
            r25 = r5
        L_0x0155:
            r0 = 0
            goto L_0x0198
        L_0x0157:
            float r11 = r2.o0000OOO
            float r11 = r11 + r13
            r23 = r0
            float r0 = r2.o0000OOo
            float r0 = r0 + r17
            float r1 = r2.o0000OO0
            float r1 = r1 + r13
            r34 = r3
            float r3 = r0 - r12
            r24 = r4
            if (r8 == 0) goto L_0x017f
            r22 = 1
            r4 = r10[r22]
            r4.OoooOO0(r8)
            float r8 = r11 - r1
            r25 = r5
            float r5 = r0 - r3
            r4.Oooo0(r1, r3, r8, r5)
            r4.OooOOo0()
            goto L_0x0181
        L_0x017f:
            r25 = r5
        L_0x0181:
            boolean r4 = r2.cWbN6pumKk()
            if (r4 == 0) goto L_0x0155
            oOOO0O0O.o0oo0ooo.OooOOO r4 = new oOOO0O0O.o0oo0ooo.OooOOO
            r4.<init>(r1, r3, r11, r0)
            r4.HISPj7KHQ7(r2)
            r0 = 0
            r4.o0000Oo = r0
            r1 = 2
            r3 = r10[r1]
            r3.Oooo0O0(r4)
        L_0x0198:
            r2.OooOOOo()
            float r1 = r2.o0000OOo
            float r1 = r1 + r17
            float r3 = r2.OooOOO0()
            float r1 = r1 - r3
            float r3 = r2.Wja3o2vx62()
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            r4 = 6
            r5 = 5
            r8 = 1073741824(0x40000000, float:2.0)
            if (r3 > 0) goto L_0x01da
            int r3 = r2.OooOo0()
            if (r3 == r5) goto L_0x01ca
            if (r3 == r4) goto L_0x01b9
            goto L_0x01da
        L_0x01b9:
            float r1 = r2.o0000OOo
            float r1 = r1 + r17
            float r1 = r1 - r12
            float r3 = r2.Wja3o2vx62()
            float r3 = r3 + r1
            float r1 = r2.OooOOO0()
        L_0x01c7:
            float r1 = r3 - r1
            goto L_0x01da
        L_0x01ca:
            float r1 = r2.o0000OOo
            float r1 = r1 + r17
            float r3 = r2.Wja3o2vx62()
            float r3 = r3 - r12
            float r3 = r3 / r8
            float r3 = r3 + r1
            float r1 = r2.OooOOO0()
            goto L_0x01c7
        L_0x01da:
            int r3 = r2.eyd3OXAZgV()
            r0 = 90
            if (r3 == r0) goto L_0x01ea
            int r3 = r2.eyd3OXAZgV()
            r8 = 270(0x10e, float:3.78E-43)
            if (r3 != r8) goto L_0x01f7
        L_0x01ea:
            r27 = r34
            r32 = r2
            r1 = r6
            r11 = r7
            r31 = r15
            r28 = 0
            r15 = r9
            goto L_0x0323
        L_0x01f7:
            float r0 = r2.OooOOO()
            float r3 = r2.o0000OOO
            float r3 = r3 + r13
            float r4 = r2.OooOO0o()
            float r3 = r3 - r4
            float r4 = r2.o0000OO0
            float r4 = r4 + r13
            float r5 = r2.OooOO0O()
            float r5 = r5 + r4
            boolean r4 = r2.OooOo()
            r8 = 180(0xb4, float:2.52E-43)
            if (r4 == 0) goto L_0x023c
            int r4 = r2.OooOOOO()
            r11 = 1
            if (r4 == r11) goto L_0x0237
            r11 = 2
            if (r4 == r11) goto L_0x022d
            int r4 = r2.eyd3OXAZgV()
            if (r4 != r8) goto L_0x0228
            r4 = 1184645120(0x469c4000, float:20000.0)
        L_0x0226:
            float r5 = r5 - r4
            goto L_0x023c
        L_0x0228:
            r4 = 1184645120(0x469c4000, float:20000.0)
        L_0x022b:
            float r3 = r3 + r4
            goto L_0x023c
        L_0x022d:
            r4 = 1184645120(0x469c4000, float:20000.0)
            int r11 = r2.eyd3OXAZgV()
            if (r11 != r8) goto L_0x0226
            goto L_0x022b
        L_0x0237:
            r4 = 1176256512(0x461c4000, float:10000.0)
            float r3 = r3 + r4
            goto L_0x0226
        L_0x023c:
            oOOO0O0O.o0ooO0OO.OooOOO r11 = r2.OooO()
            r11.OooO0o0(r10)
            float r4 = r2.OooOOO0()
            float r4 = r12 - r4
            float r26 = r2.OooOO0()
            float r4 = r4 - r26
            float r4 = r1 - r4
            r21 = 0
            int r0 = (r0 > r21 ? 1 : (r0 == r21 ? 0 : -1))
            if (r0 <= 0) goto L_0x0273
            float r0 = r2.Wja3o2vx62()
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 <= 0) goto L_0x0273
            float r0 = r2.o0000OOo
            float r0 = r0 + r17
            float r1 = r2.OooOOO0()
            float r1 = r0 - r1
            float r0 = r2.o0000OOo
            float r0 = r0 + r17
            float r0 = r0 - r12
            float r4 = r2.OooOO0()
            float r4 = r4 + r0
        L_0x0273:
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x02a0
            boolean r0 = r11.OooOOOO
            if (r0 == 0) goto L_0x0294
            java.util.LinkedList r0 = r11.OooOOo0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0294
            java.util.LinkedList r0 = r11.OooOOo0
            java.lang.Object r0 = r0.getFirst()
            oOOO0O0O.o0oo0ooo.R7N8DF4OVS r0 = (oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS) r0
            int r0 = r0.type()
            r8 = 55
            if (r0 != r8) goto L_0x0294
            goto L_0x02a0
        L_0x0294:
            r27 = r34
            r12 = r2
            r1 = r6
            r11 = r7
            r31 = r15
            r28 = 0
            r15 = r9
            goto L_0x0457
        L_0x02a0:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0317
            r0 = 981668463(0x3a83126f, float:0.001)
            float r4 = r4 - r0
            r11.OooO0oo(r5, r4, r3, r1)
            int r0 = r2.eyd3OXAZgV()
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L_0x02e0
            float r8 = r5 + r3
            float r0 = r17 + r17
            float r0 = r0 - r12
            float r3 = r2.OooOO0()
            float r3 = r3 + r0
            float r0 = r2.OooOOO0()
            float r0 = r3 - r0
            r12 = 0
            r26 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 0
            r3 = r2
            r2 = r6
            r27 = r34
            r32 = r3
            r3 = r35
            r1 = r6
            r6 = r12
            r12 = r7
            r7 = r26
            r28 = 0
            r31 = r15
            r15 = r9
            r9 = r0
            r2.R7N8DF4OVS(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x02eb
        L_0x02e0:
            r27 = r34
            r32 = r2
            r1 = r6
            r12 = r7
            r31 = r15
            r28 = 0
            r15 = r9
        L_0x02eb:
            r11.SJowARcXwM()     // Catch:{ DocumentException -> 0x0302, all -> 0x02fe }
            int r0 = r32.eyd3OXAZgV()
            r2 = 180(0xb4, float:2.52E-43)
            if (r0 != r2) goto L_0x02f9
            r1.BsUTWEAMAI(r10)
        L_0x02f9:
            r11 = r12
        L_0x02fa:
            r12 = r32
            goto L_0x0457
        L_0x02fe:
            r0 = move-exception
            r2 = 180(0xb4, float:2.52E-43)
            goto L_0x030d
        L_0x0302:
            r0 = move-exception
            r2 = 180(0xb4, float:2.52E-43)
            r3 = r0
            com.itextpdf.text.ExceptionConverter r0 = new com.itextpdf.text.ExceptionConverter     // Catch:{ all -> 0x030c }
            r0.<init>(r3)     // Catch:{ all -> 0x030c }
            throw r0     // Catch:{ all -> 0x030c }
        L_0x030c:
            r0 = move-exception
        L_0x030d:
            int r3 = r32.eyd3OXAZgV()
            if (r3 != r2) goto L_0x0316
            r1.BsUTWEAMAI(r10)
        L_0x0316:
            throw r0
        L_0x0317:
            r27 = r34
            r1 = r6
            r31 = r15
            r28 = 0
            r15 = r9
            r12 = r2
            r11 = r7
            goto L_0x0457
        L_0x0323:
            float r2 = r32.OooOOO0()
            float r2 = r12 - r2
            float r3 = r32.OooOO0()
            float r2 = r2 - r3
            float r3 = r32.BsUTWEAMAI()
            float r6 = r32.OooOO0O()
            float r3 = r3 - r6
            float r6 = r32.OooOO0o()
            float r3 = r3 - r6
            oOOO0O0O.o0ooO0OO.OooOOO r6 = r32.OooO()
            oOOO0O0O.o0ooO0OO.OooOOO r6 = oOOO0O0O.o0ooO0OO.C6706OooOOO.DxDJysLV5r(r6)
            r6.OooO0o0(r10)
            r7 = 981668463(0x3a83126f, float:0.001)
            float r7 = r7 + r2
            float r8 = -r3
            r9 = 0
            r6.OooO0oo(r9, r9, r7, r8)
            r7 = 1
            r6.OyIbF7L6XB(r7)     // Catch:{ DocumentException -> 0x0478 }
            float r7 = r6.OooO00o
            float r7 = -r7
            int r8 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r8 <= 0) goto L_0x0363
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 > 0) goto L_0x0360
            goto L_0x0363
        L_0x0360:
            r21 = r7
            goto L_0x0365
        L_0x0363:
            r21 = r9
        L_0x0365:
            int r3 = (r21 > r9 ? 1 : (r21 == r9 ? 0 : -1))
            if (r3 <= 0) goto L_0x02fa
            boolean r3 = r32.OooOoO0()
            if (r3 == 0) goto L_0x0373
            float r3 = r6.OooOOO
            float r21 = r21 - r3
        L_0x0373:
            r3 = r21
            oOOO0O0O.o0ooO0OO.OooOOO r8 = r32.OooO()
            r8.OooO0o0(r10)
            r6 = 994352038(0x3b449ba6, float:0.003)
            float r2 = r2 + r6
            r6 = -1153131610(0xffffffffbb449ba6, float:-0.003)
            r7 = -1165815185(0xffffffffba83126f, float:-0.001)
            r8.OooO0oo(r6, r7, r2, r3)
            int r2 = r32.eyd3OXAZgV()
            if (r2 != r0) goto L_0x03ed
            r7 = r32
            float r0 = r7.o0000OOo
            float r0 = r0 + r17
            float r0 = r0 - r12
            float r2 = r7.OooOO0()
            float r0 = r0 + r2
            int r2 = r7.OooOo0()
            if (r2 == r5) goto L_0x03bd
            if (r2 == r4) goto L_0x03ae
            float r2 = r7.o0000OO0
            float r2 = r2 + r13
            float r4 = r7.OooOO0O()
            float r4 = r4 + r2
            float r4 = r4 + r3
            r12 = r4
            goto L_0x03d4
        L_0x03ae:
            float r2 = r7.o0000OO0
            float r2 = r2 + r13
            float r3 = r7.BsUTWEAMAI()
            float r3 = r3 + r2
            float r2 = r7.OooOO0o()
            float r3 = r3 - r2
            r12 = r3
            goto L_0x03d4
        L_0x03bd:
            float r2 = r7.o0000OO0
            float r2 = r2 + r13
            float r4 = r7.BsUTWEAMAI()
            float r5 = r7.OooOO0O()
            float r5 = r5 + r4
            float r4 = r7.OooOO0o()
            float r5 = r5 - r4
            float r5 = r5 + r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r3
            float r5 = r5 + r2
            r12 = r5
        L_0x03d4:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r21 = 0
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r2 = r1
            r3 = r35
            r29 = r7
            r7 = r21
            r21 = r8
            r8 = r12
            r12 = r9
            r9 = r0
            r2.R7N8DF4OVS(r3, r4, r5, r6, r7, r8, r9)
            r12 = r29
            goto L_0x0442
        L_0x03ed:
            r21 = r8
            r12 = r9
            r9 = r32
            float r0 = r9.o0000OOo
            float r0 = r0 + r17
            float r2 = r9.OooOOO0()
            float r0 = r0 - r2
            int r2 = r9.OooOo0()
            if (r2 == r5) goto L_0x041d
            if (r2 == r4) goto L_0x0413
            float r2 = r9.o0000OO0
            float r2 = r2 + r13
            float r4 = r9.BsUTWEAMAI()
            float r4 = r4 + r2
            float r2 = r9.OooOO0o()
            float r4 = r4 - r2
            float r4 = r4 - r3
            r8 = r4
            goto L_0x0434
        L_0x0413:
            float r2 = r9.o0000OO0
            float r2 = r2 + r13
            float r3 = r9.OooOO0O()
            float r3 = r3 + r2
            r8 = r3
            goto L_0x0434
        L_0x041d:
            float r2 = r9.o0000OO0
            float r2 = r2 + r13
            float r4 = r9.BsUTWEAMAI()
            float r5 = r9.OooOO0O()
            float r5 = r5 + r4
            float r4 = r9.OooOO0o()
            float r5 = r5 - r4
            float r5 = r5 - r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r3
            float r5 = r5 + r2
            r8 = r5
        L_0x0434:
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r4 = 0
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r1
            r3 = r35
            r12 = r9
            r9 = r0
            r2.R7N8DF4OVS(r3, r4, r5, r6, r7, r8, r9)
        L_0x0442:
            r21.SJowARcXwM()     // Catch:{ DocumentException -> 0x044b }
            r1.BsUTWEAMAI(r10)
            goto L_0x0457
        L_0x0449:
            r0 = move-exception
            goto L_0x0453
        L_0x044b:
            r0 = move-exception
            r2 = r0
            com.itextpdf.text.ExceptionConverter r0 = new com.itextpdf.text.ExceptionConverter     // Catch:{ all -> 0x0449 }
            r0.<init>(r2)     // Catch:{ all -> 0x0449 }
            throw r0     // Catch:{ all -> 0x0449 }
        L_0x0453:
            r1.BsUTWEAMAI(r10)
            throw r0
        L_0x0457:
            r0 = r10[r18]
            boolean r0 = oOOO0O0O.o0ooO0OO.oo000o.DxDJysLV5r(r0)
            if (r0 == 0) goto L_0x0464
            r0 = r10[r18]
            r0.OooO0oO(r12)
        L_0x0464:
            r0 = 1
        L_0x0465:
            int r3 = r27 + 1
            r6 = r1
            r7 = r11
            r9 = r15
            r4 = r24
            r5 = r25
            r12 = 0
            r1 = r30
            r15 = r31
            r11 = r0
            r0 = r23
            goto L_0x0116
        L_0x0478:
            r0 = move-exception
            r1 = r0
            com.itextpdf.text.ExceptionConverter r0 = new com.itextpdf.text.ExceptionConverter
            r0.<init>(r1)
            throw r0
        L_0x0480:
            r23 = r0
            r1 = r6
            r11 = r7
            r31 = r15
            r28 = 0
            r15 = r9
            r0 = r10[r18]
            boolean r0 = oOOO0O0O.o0ooO0OO.oo000o.DxDJysLV5r(r0)
            if (r0 == 0) goto L_0x0496
            r0 = r10[r18]
            r0.OooO0oO(r1)
        L_0x0496:
            float r0 = r1.eyd3OXAZgV()
            float r17 = r17 - r0
            goto L_0x04a6
        L_0x049d:
            r23 = r0
            r1 = r6
            r11 = r7
            r31 = r15
            r28 = 0
            r15 = r9
        L_0x04a6:
            oOOO0O0O.o0ooO0OO.o0OOO0o r0 = r30.OooO0OO()
            java.util.ArrayList r0 = r0.o0000OO
            if (r0 == 0) goto L_0x04de
            oOOO0O0O.o0ooO0OO.o0OOO0o r0 = r30.OooO0OO()
            java.util.ArrayList r0 = r0.o0000OO
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x04de
            r0 = 1
            int r2 = r14 + -1
            if (r11 == r2) goto L_0x04d1
            oOOO0O0O.o0ooO0OO.o0OOO0o r2 = r30.OooO0OO()
            java.util.ArrayList r2 = r2.o0000OO
            int r7 = r11 + 1
            java.lang.Object r0 = r15.get(r7)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L_0x04de
        L_0x04d1:
            oOOO0O0O.o0ooO0OO.o0OOO0o r0 = r30.OooO0OO()
            r1 = r10[r18]
            BsUTWEAMAI(r0, r1)
        L_0x04da:
            r2 = r28
        L_0x04dc:
            r0 = 1
            goto L_0x054b
        L_0x04de:
            oOOO0O0O.o0ooO0OO.o0ooOOo r0 = r30.cWbN6pumKk()
            java.util.ArrayList r0 = r0.o0000OO
            if (r0 == 0) goto L_0x0513
            oOOO0O0O.o0ooO0OO.o0ooOOo r0 = r30.cWbN6pumKk()
            java.util.ArrayList r0 = r0.o0000OO
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0513
            r0 = 1
            int r2 = r14 + -1
            if (r11 == r2) goto L_0x0509
            oOOO0O0O.o0ooO0OO.o0ooOOo r2 = r30.cWbN6pumKk()
            java.util.ArrayList r2 = r2.o0000OO
            int r7 = r11 + 1
            java.lang.Object r0 = r15.get(r7)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L_0x0513
        L_0x0509:
            oOOO0O0O.o0ooO0OO.o0ooOOo r0 = r30.cWbN6pumKk()
            r1 = r10[r18]
            BsUTWEAMAI(r0, r1)
            goto L_0x04da
        L_0x0513:
            oOOO0O0O.o0ooO0OO.o0ooOoO r0 = r30.OyIbF7L6XB()
            java.util.ArrayList r0 = r0.o0000OO
            if (r0 == 0) goto L_0x0548
            oOOO0O0O.o0ooO0OO.o0ooOoO r0 = r30.OyIbF7L6XB()
            java.util.ArrayList r0 = r0.o0000OO
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0548
            r0 = 1
            int r1 = r14 + -1
            if (r11 == r1) goto L_0x053e
            oOOO0O0O.o0ooO0OO.o0ooOoO r1 = r30.OyIbF7L6XB()
            java.util.ArrayList r1 = r1.o0000OO
            int r7 = r11 + 1
            java.lang.Object r0 = r15.get(r7)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L_0x0548
        L_0x053e:
            oOOO0O0O.o0ooO0OO.o0ooOoO r0 = r30.OyIbF7L6XB()
            r1 = r10[r18]
            BsUTWEAMAI(r0, r1)
            goto L_0x04da
        L_0x0548:
            r2 = r19
            goto L_0x04dc
        L_0x054b:
            int r7 = r11 + 1
            r1 = r30
            r11 = r0
            r9 = r15
            r0 = r23
            r12 = 0
            r13 = 0
            r15 = r31
            goto L_0x004b
        L_0x0559:
            return r17
        L_0x055a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "the.table.width.must.be.greater.than.zero"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6771o0ooOO0.OooOooo(int, int, float, float, oOOO0O0O.o0ooO0OO.o000oOoO[]):float");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0ooO0OO.o0ooOOo, oOOO0O0O.o0ooO0OO.o0ooOoO] */
    public final C6772o0ooOoO OyIbF7L6XB() {
        if (this.footer == null) {
            ? o0ooooo = new o0ooOOo();
            o0ooooo.o0000Oo0 = PdfName.TFOOT;
            this.footer = o0ooooo;
        }
        return this.footer;
    }

    public final void R7N8DF4OVS(C6771o0ooOO0 o0oooo0) {
        this.o0000ooO = o0oooo0.o0000ooO;
        int length = o0oooo0.o0000OoO.length;
        float[] fArr = new float[length];
        this.o0000OoO = fArr;
        float[] fArr2 = o0oooo0.o0000OoO;
        this.o0000o0 = new float[fArr2.length];
        System.arraycopy(fArr2, 0, fArr, 0, length);
        System.arraycopy(o0oooo0.o0000o0, 0, this.o0000o0, 0, this.o0000OoO.length);
        this.o0000Oo = o0oooo0.o0000Oo;
        this.o0000OO = o0oooo0.o0000OO;
        this.o0000OOo = 0;
        this.o0000o = o0oooo0.o0000o;
        o00Ooo o00ooo = o0oooo0.o0000Oo0;
        if (o00ooo instanceof C6770o00ooo) {
            this.o0000Oo0 = new C6770o00ooo((C6770o00ooo) o00ooo);
        } else {
            this.o0000Oo0 = new o00Ooo(o00ooo);
        }
        this.o0000OOO = new o00Ooo[o0oooo0.o0000OOO.length];
        this.splitRows = o0oooo0.splitRows;
        this.o0000oOO = o0oooo0.o0000oOO;
        this.o0000oO0 = o0oooo0.o0000oO0;
        this.o0000o0O = o0oooo0.o0000o0O;
        this.footerRows = o0oooo0.footerRows;
        this.lockedWidth = o0oooo0.lockedWidth;
        this.extendLastRow = o0oooo0.extendLastRow;
        this.headersInEvent = o0oooo0.headersInEvent;
        this.o0000o0o = o0oooo0.o0000o0o;
        this.splitLate = o0oooo0.splitLate;
        this.skipFirstHeader = o0oooo0.skipFirstHeader;
        this.skipLastFooter = o0oooo0.skipLastFooter;
        this.horizontalAlignment = o0oooo0.horizontalAlignment;
        this.keepTogether = o0oooo0.keepTogether;
        this.o0000oOo = o0oooo0.o0000oOo;
        this.o0000oo0 = o0oooo0.o0000oo0;
        this.o000OoO = o0oooo0.o000OoO;
        this.o000 = o0oooo0.o000;
        if (o0oooo0.o000O000 != null) {
            this.o000O000 = new HashMap(o0oooo0.o000O000);
        }
        this.header = o0oooo0.OooO0OO();
        this.body = o0oooo0.cWbN6pumKk();
        this.footer = o0oooo0.OyIbF7L6XB();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: oOOO0O0O.o0ooO0OO.o00oO0o[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: oOOO0O0O.o0ooO0OO.o00oO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: oOOO0O0O.o0ooO0OO.o00oO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: oOOO0O0O.o0ooO0OO.o00oO0o} */
    /* JADX WARNING: type inference failed for: r7v4, types: [java.lang.Object, oOOO0O0O.o0ooO0OO.o00oO0o] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0ooO0OO.o00oO0O SJowARcXwM(float r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = 1
            oOOO0O0O.o0ooO0O.DxDJysLV5r r2 = r0.LOGGER
            com.itextpdf.text.log.Level r3 = com.itextpdf.text.log.Level.ERROR
            r2.getClass()
            if (r18 <= 0) goto L_0x0011
            java.util.ArrayList r2 = r0.o0000OO0
            r2.size()
        L_0x0011:
            float[] r2 = r0.o0000OoO
            int r2 = r2.length
            oOOO0O0O.o0ooO0OO.o00oO0o[] r3 = new oOOO0O0O.o0ooO0OO.C6769o00oO0o[r2]
            r5 = 0
        L_0x0017:
            r6 = 0
            if (r5 >= r2) goto L_0x0029
            oOOO0O0O.o0ooO0OO.o00oO0o r7 = new oOOO0O0O.o0ooO0OO.o00oO0o
            r7.<init>()
            r7.HISPj7KHQ7 = r6
            r7.Wja3o2vx62 = r1
            r7.eyd3OXAZgV = r1
            r3[r5] = r7
            int r5 = r5 + r1
            goto L_0x0017
        L_0x0029:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r7 = r18
            r8 = r6
            r9 = r8
        L_0x0032:
            java.util.ArrayList r10 = r0.o0000OO0
            int r10 = r10.size()
            if (r7 >= r10) goto L_0x00bf
            oOOO0O0O.o0ooO0OO.oo000o r10 = r0.OooO0oO(r7)
            float r11 = r10.o0000Oo0
            r13 = r6
            r12 = 0
        L_0x0042:
            if (r12 >= r2) goto L_0x009c
            oOOO0O0O.o0ooO0OO.o00Ooo[] r14 = r10.o0000OO
            r14 = r14[r12]
            r15 = r3[r12]
            if (r14 != 0) goto L_0x0052
            int r14 = r15.Wja3o2vx62
            int r14 = r14 - r1
            r15.Wja3o2vx62 = r14
            goto L_0x007e
        L_0x0052:
            r15.getClass()
            int r4 = r14.OooOOoo()
            r15.Wja3o2vx62 = r4
            int r4 = r14.OooO0oo()
            r15.eyd3OXAZgV = r4
            boolean r4 = r14.OooOo0O()
            if (r4 == 0) goto L_0x006c
            float r4 = r14.OooO0o()
            goto L_0x0070
        L_0x006c:
            float r4 = r14.OooOOo0()
        L_0x0070:
            float r4 = java.lang.Math.max(r4, r11)
            float r4 = r4 + r8
            r15.HISPj7KHQ7 = r4
            oOOO0O0O.o0ooO0O.DxDJysLV5r r4 = r0.LOGGER
            com.itextpdf.text.log.Level r14 = com.itextpdf.text.log.Level.ERROR
            r4.getClass()
        L_0x007e:
            int r4 = r15.Wja3o2vx62
            if (r4 != r1) goto L_0x0089
            float r4 = r15.HISPj7KHQ7
            int r14 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r14 <= 0) goto L_0x0089
            r13 = r4
        L_0x0089:
            r4 = r1
        L_0x008a:
            int r14 = r15.eyd3OXAZgV
            if (r4 >= r14) goto L_0x0099
            int r14 = r12 + r4
            r14 = r3[r14]
            float r6 = r15.HISPj7KHQ7
            r14.HISPj7KHQ7 = r6
            int r4 = r4 + r1
            r6 = 0
            goto L_0x008a
        L_0x0099:
            int r12 = r12 + r14
            r6 = 0
            goto L_0x0042
        L_0x009c:
            r4 = 0
            r6 = 0
        L_0x009e:
            if (r4 >= r2) goto L_0x00ab
            r11 = r3[r4]
            float r11 = r11.HISPj7KHQ7
            int r12 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r12 <= 0) goto L_0x00a9
            r6 = r11
        L_0x00a9:
            int r4 = r4 + r1
            goto L_0x009e
        L_0x00ab:
            float r4 = r13 - r8
            r10.o0000Oo0 = r4
            r10.o0000Oo = r1
            boolean r4 = r0.splitLate
            if (r4 == 0) goto L_0x00b7
            r4 = r6
            goto L_0x00b8
        L_0x00b7:
            r4 = r13
        L_0x00b8:
            float r4 = r17 - r4
            r10 = 0
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L_0x00c1
        L_0x00bf:
            r2 = 0
            goto L_0x00d4
        L_0x00c1:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            float r8 = r6 - r8
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r5.put(r4, r8)
            int r7 = r7 + r1
            r9 = r6
            r6 = r10
            r8 = r13
            goto L_0x0032
        L_0x00d4:
            r0.o0000ooO = r2
            oOOO0O0O.o0ooO0OO.o00oO0O r2 = new oOOO0O0O.o0ooO0OO.o00oO0O
            int r7 = r7 - r1
            r2.<init>(r7, r9, r8, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6771o0ooOO0.SJowARcXwM(float, int):oOOO0O0O.o0ooO0OO.o00oO0O");
    }

    public final void Wja3o2vx62(int i) {
        this.numberOfWrittenRows += i;
    }

    public final o0ooOOo cWbN6pumKk() {
        if (this.body == null) {
            this.body = new o0ooOOo();
        }
        return this.body;
    }

    public final void eyd3OXAZgV() {
        float f = 0.0f;
        if (this.o0000Oo > 0.0f) {
            for (float f2 : this.o0000OoO) {
                f += f2;
            }
            for (int i = 0; i < r0; i++) {
                this.o0000o0[i] = (this.o0000Oo * this.o0000OoO[i]) / f;
            }
        }
    }

    public final void flushContent() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.o0000o0O; i++) {
            arrayList.add(this.o0000OO0.get(i));
        }
        this.o0000OO0 = arrayList;
        this.o0000OO = 0.0f;
        if (this.o0000Oo > 0.0f) {
            this.o0000OO = OooO0Oo();
        }
        if (this.numberOfWrittenRows > 0) {
            this.skipFirstHeader = true;
        }
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o000O000;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o000O000;
    }

    public final List getChunks() {
        return new ArrayList();
    }

    public final AccessibleElementId getId() {
        return this.o000OoO;
    }

    public final float getPaddingTop() {
        return 0.0f;
    }

    public final PdfName getRole() {
        return this.o000;
    }

    public final float getSpacingBefore() {
        return this.o0000oO0;
    }

    public final boolean isComplete() {
        return this.o0000oOo;
    }

    public final boolean isContent() {
        return true;
    }

    public final boolean isInline() {
        return false;
    }

    public final boolean isNestable() {
        return true;
    }

    public final boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o000O000 == null) {
            this.o000O000 = new HashMap();
        }
        this.o000O000.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
        this.o000 = pdfName;
    }

    public final int type() {
        return 23;
    }

    public C6771o0ooOO0(int i) {
        this.LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
        this.o0000OO0 = new ArrayList();
        this.o0000OO = 0.0f;
        this.o0000OOo = 0;
        this.o0000Oo0 = new o00Ooo(0);
        this.o0000Oo = 0.0f;
        this.o0000o0o = 80.0f;
        this.horizontalAlignment = 1;
        this.skipFirstHeader = false;
        this.skipLastFooter = false;
        this.o0000o = 1;
        this.lockedWidth = false;
        this.splitRows = true;
        this.extendLastRow = new boolean[]{false, false};
        this.splitLate = true;
        this.o0000oOo = true;
        this.o0000oo0 = true;
        this.o0000ooO = true;
        this.o000 = PdfName.TABLE;
        this.o000O000 = null;
        this.o000OoO = new AccessibleElementId();
        this.header = null;
        this.body = null;
        this.footer = null;
        float[] fArr = new float[1];
        this.o0000OoO = fArr;
        fArr[0] = 1.0f;
        this.o0000o0 = new float[fArr.length];
        eyd3OXAZgV();
        this.o0000OOO = new o00Ooo[this.o0000o0.length];
        this.keepTogether = false;
    }

    public C6771o0ooOO0(C6771o0ooOO0 o0oooo0) {
        o00Ooo o00ooo;
        this.LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
        this.o0000OO0 = new ArrayList();
        this.o0000OO = 0.0f;
        this.o0000OOo = 0;
        this.o0000Oo0 = new o00Ooo(0);
        this.o0000Oo = 0.0f;
        this.o0000o0o = 80.0f;
        this.horizontalAlignment = 1;
        this.skipFirstHeader = false;
        this.skipLastFooter = false;
        this.o0000o = 1;
        this.lockedWidth = false;
        this.splitRows = true;
        this.extendLastRow = new boolean[]{false, false};
        this.splitLate = true;
        this.o0000oOo = true;
        this.o0000oo0 = true;
        this.o0000ooO = true;
        this.o000 = PdfName.TABLE;
        this.o000O000 = null;
        this.o000OoO = new AccessibleElementId();
        this.header = null;
        this.body = null;
        this.footer = null;
        R7N8DF4OVS(o0oooo0);
        int i = 0;
        while (true) {
            o00Ooo[] o00oooArr = this.o0000OOO;
            if (i < o00oooArr.length && (o00ooo = o0oooo0.o0000OOO[i]) != null) {
                o00oooArr[i] = new o00Ooo(o00ooo);
                i++;
            }
        }
        for (int i2 = 0; i2 < o0oooo0.o0000OO0.size(); i2++) {
            oo000o oo000o = (oo000o) o0oooo0.o0000OO0.get(i2);
            if (oo000o != null) {
                oo000o = new oo000o(oo000o);
            }
            this.o0000OO0.add(oo000o);
        }
    }
}
