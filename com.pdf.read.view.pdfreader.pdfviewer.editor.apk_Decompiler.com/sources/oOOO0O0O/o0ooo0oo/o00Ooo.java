package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class o00Ooo extends C6650OooOOO implements C6798HISPj7KHQ7 {
    private float cachedMaxHeight;
    private float calculatedHeight = 0.0f;
    private C6768o00o0O cellEvent;
    private int colspan = 1;
    private C6706OooOOO column = new C6706OooOOO((o000oOoO) null);
    private float fixedHeight = 0.0f;
    private C6641OooO0OO image;
    private float minimumHeight;
    private boolean noWrap = false;
    public final ArrayList o000O0O = null;
    public HashMap o000O0o = null;
    public PdfName o000OoO = PdfName.TD;
    public final AccessibleElementId o000Ooo = new AccessibleElementId();
    private float paddingBottom = 2.0f;
    private float paddingLeft = 2.0f;
    private float paddingRight = 2.0f;
    private float paddingTop = 2.0f;
    private int rotation;
    private int rowspan = 1;
    private C6771o0ooOO0 table;
    private boolean useBorderPadding = false;
    private boolean useDescender = false;
    private int verticalAlignment = 4;

    public o00Ooo() {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        this.o0000o0O = 0.5f;
        this.o0000OoO = 15;
        C6706OooOOO oooOOO = this.column;
        oooOOO.OooO0OO = 0.0f;
        oooOOO.OooO0Oo = 1.0f;
    }

    public final C6706OooOOO OooO() {
        return this.column;
    }

    public final float OooO0o() {
        return this.cachedMaxHeight;
    }

    public final void OooO0o0(C6660R7N8DF4OVS r7n8df4ovs) {
        if (this.table != null) {
            this.table = null;
            this.column.OooOO0((Phrase) null);
        }
        if (r7n8df4ovs instanceof C6771o0ooOO0) {
            ((C6771o0ooOO0) r7n8df4ovs).OooOoo0();
        }
        this.column.HISPj7KHQ7(r7n8df4ovs);
    }

    public final float OooO0oO() {
        return this.calculatedHeight;
    }

    public final int OooO0oo() {
        return this.colspan;
    }

    public final float OooOO0() {
        if (!this.useBorderPadding) {
            return this.paddingBottom;
        }
        return this.paddingBottom + (DxDJysLV5r(this.o0000oOO, 2) / (this.o0000o0 ? 1.0f : 2.0f));
    }

    public final float OooOO0O() {
        if (!this.useBorderPadding) {
            return this.paddingLeft;
        }
        return this.paddingLeft + (DxDJysLV5r(this.o0000o0o, 4) / (this.o0000o0 ? 1.0f : 2.0f));
    }

    public final float OooOO0o() {
        if (!this.useBorderPadding) {
            return this.paddingRight;
        }
        return this.paddingRight + (DxDJysLV5r(this.o0000o, 8) / (this.o0000o0 ? 1.0f : 2.0f));
    }

    public final float OooOOO() {
        return this.fixedHeight;
    }

    public final float OooOOO0() {
        if (!this.useBorderPadding) {
            return this.paddingTop;
        }
        return this.paddingTop + (DxDJysLV5r(this.o0000oO0, 1) / (this.o0000o0 ? 1.0f : 2.0f));
    }

    public final int OooOOOO() {
        return this.column.R7N8DF4OVS;
    }

    public final C6641OooO0OO OooOOOo() {
        return this.image;
    }

    public final float OooOOo() {
        return this.minimumHeight;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c6, code lost:
        if (r0 < r2) goto L_0x00bc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float OooOOo0() {
        /*
            r9 = this;
            int r0 = r9.rotation
            r1 = 90
            r2 = 1
            if (r0 == r1) goto L_0x000e
            r1 = 270(0x10e, float:3.78E-43)
            if (r0 != r1) goto L_0x000c
            goto L_0x000e
        L_0x000c:
            r0 = 0
            goto L_0x000f
        L_0x000e:
            r0 = r2
        L_0x000f:
            r1 = 0
            if (r0 == 0) goto L_0x0019
            float r3 = r9.fixedHeight
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0019
            goto L_0x001d
        L_0x0019:
            oOOO0O0O.o0ooO0OO.OooOOO r3 = r9.column
            if (r3 != 0) goto L_0x0026
        L_0x001d:
            float r0 = r9.o0000OOo
            float r2 = r9.fixedHeight
            float r0 = r0 - r2
            r9.o0000OO = r0
            goto L_0x00a4
        L_0x0026:
            oOOO0O0O.o0ooO0OO.OooOOO r3 = oOOO0O0O.o0ooO0OO.C6706OooOOO.DxDJysLV5r(r3)
            r4 = 1184645120(0x469c4000, float:20000.0)
            if (r0 == 0) goto L_0x0040
            float r5 = r9.o0000OOO
            float r6 = r9.OooOO0o()
            float r5 = r5 - r6
            float r6 = r9.o0000OO0
            float r7 = r9.OooOO0O()
            float r7 = r7 + r6
            r6 = r7
            r7 = r1
            goto L_0x006e
        L_0x0040:
            boolean r5 = r9.noWrap
            if (r5 == 0) goto L_0x0045
            goto L_0x004c
        L_0x0045:
            float r4 = r9.o0000OOO
            float r5 = r9.OooOO0o()
            float r4 = r4 - r5
        L_0x004c:
            float r5 = r9.o0000OOo
            float r6 = r9.OooOOO0()
            float r5 = r5 - r6
            float r6 = r9.o0000OO0
            float r7 = r9.OooOO0O()
            float r7 = r7 + r6
            boolean r6 = r9.OooOo0o()
            if (r6 == 0) goto L_0x006c
            float r6 = r9.o0000OOo
            float r8 = r9.OooOO0()
            float r8 = r8 + r6
            float r6 = r9.calculatedHeight
            float r8 = r8 - r6
            r6 = r8
            goto L_0x006e
        L_0x006c:
            r6 = -830472192(0xffffffffce800000, float:-1.07374182E9)
        L_0x006e:
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0073
            r4 = r7
        L_0x0073:
            int r8 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x0078
            r5 = r6
        L_0x0078:
            r3.OooO0oo(r7, r6, r4, r5)
            r3.OyIbF7L6XB(r2)     // Catch:{ DocumentException -> 0x00cc }
            if (r0 == 0) goto L_0x0094
            float r0 = r9.o0000OOo
            float r2 = r9.OooOOO0()
            float r0 = r0 - r2
            float r2 = r9.OooOO0()
            float r0 = r0 - r2
            float r2 = r3.cWbN6pumKk()
            float r0 = r0 - r2
            r9.o0000OO = r0
            goto L_0x00a4
        L_0x0094:
            float r0 = r3.OooO00o
            boolean r2 = r9.useDescender
            if (r2 == 0) goto L_0x009d
            float r2 = r3.OooOOO
            float r0 = r0 + r2
        L_0x009d:
            float r2 = r9.OooOO0()
            float r0 = r0 - r2
            r9.o0000OO = r0
        L_0x00a4:
            float r0 = r9.Wja3o2vx62()
            float r2 = r9.OooOOO0()
            float r3 = r9.OooOO0()
            float r3 = r3 + r2
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x00b6
            r0 = r1
        L_0x00b6:
            float r2 = r9.fixedHeight
            int r3 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x00be
        L_0x00bc:
            r0 = r2
            goto L_0x00c9
        L_0x00be:
            float r2 = r9.minimumHeight
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00c9
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x00c9
            goto L_0x00bc
        L_0x00c9:
            r9.cachedMaxHeight = r0
            return r0
        L_0x00cc:
            r0 = move-exception
            com.itextpdf.text.ExceptionConverter r1 = new com.itextpdf.text.ExceptionConverter
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o00Ooo.OooOOo0():float");
    }

    public final int OooOOoo() {
        return this.rowspan;
    }

    public final boolean OooOo() {
        return this.noWrap;
    }

    public final int OooOo0() {
        return this.verticalAlignment;
    }

    public final int OooOo00() {
        return this.column.HISPj7KHQ7;
    }

    public final boolean OooOo0O() {
        return this.cachedMaxHeight > 0.0f;
    }

    public final boolean OooOo0o() {
        return this.calculatedHeight > 0.0f;
    }

    public final void OooOoO(float f) {
        this.calculatedHeight = f;
    }

    public final boolean OooOoO0() {
        return this.useDescender;
    }

    public final void OooOoOO(int i) {
        this.colspan = i;
    }

    public final void OooOoo(float f) {
        this.fixedHeight = f;
        this.minimumHeight = 0.0f;
    }

    public final void OooOoo0(C6706OooOOO oooOOO) {
        this.column = oooOOO;
    }

    public final void OooOooO(float f) {
        this.minimumHeight = f;
        this.fixedHeight = 0.0f;
    }

    public final void OooOooo(float f) {
        this.paddingBottom = f;
        this.paddingTop = f;
        this.paddingLeft = f;
        this.paddingRight = f;
    }

    public final void Oooo000() {
        this.table = null;
        this.column.OooOO0((Phrase) null);
    }

    public final void Oooo00O(int i) {
        this.rowspan = i;
    }

    public final void Oooo00o(int i) {
        this.column.OooO0oO(i);
    }

    public final int eyd3OXAZgV() {
        return this.rotation;
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o000O0o;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o000O0o;
    }

    public final AccessibleElementId getId() {
        return this.o000Ooo;
    }

    public PdfName getRole() {
        return this.o000OoO;
    }

    public final boolean isInline() {
        return false;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o000O0o == null) {
            this.o000O0o = new HashMap();
        }
        this.o000O0o.put(pdfName, pdfObject);
    }

    public void setRole(PdfName pdfName) {
        this.o000OoO = pdfName;
    }

    public o00Ooo(int i) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        this.o0000o0O = 0.5f;
        this.o0000OoO = 15;
        this.column.getClass();
        C6706OooOOO oooOOO = this.column;
        oooOOO.OooO0OO = 0.0f;
        oooOOO.OooO0Oo = 1.0f;
    }

    public o00Ooo(C6641OooO0OO oooO0OO) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        this.o0000o0O = 0.5f;
        this.o0000OoO = 15;
        C6706OooOOO oooOOO = this.column;
        oooOOO.OooO0OO = 0.0f;
        oooOOO.OooO0Oo = 1.0f;
        OooOooo(0.25f);
    }

    public o00Ooo(o00Ooo o00ooo) {
        super(o00ooo.o0000OO0, o00ooo.o0000OO, o00ooo.o0000OOO, o00ooo.o0000OOo);
        HISPj7KHQ7(o00ooo);
        this.verticalAlignment = o00ooo.verticalAlignment;
        this.paddingLeft = o00ooo.paddingLeft;
        this.paddingRight = o00ooo.paddingRight;
        this.paddingTop = o00ooo.paddingTop;
        this.paddingBottom = o00ooo.paddingBottom;
        this.fixedHeight = o00ooo.fixedHeight;
        this.minimumHeight = o00ooo.minimumHeight;
        this.noWrap = o00ooo.noWrap;
        this.colspan = o00ooo.colspan;
        this.rowspan = o00ooo.rowspan;
        C6771o0ooOO0 o0oooo0 = o00ooo.table;
        if (o0oooo0 != null) {
            this.table = new C6771o0ooOO0(o0oooo0);
        }
        C6641OooO0OO.OooO0oo(o00ooo.image);
        this.useDescender = o00ooo.useDescender;
        this.column = C6706OooOOO.DxDJysLV5r(o00ooo.column);
        this.useBorderPadding = o00ooo.useBorderPadding;
        this.rotation = o00ooo.rotation;
        this.o000Ooo = o00ooo.o000Ooo;
        this.o000OoO = o00ooo.o000OoO;
        if (o00ooo.o000O0o != null) {
            this.o000O0o = new HashMap(o00ooo.o000O0o);
        }
        this.o000O0O = o00ooo.o000O0O;
    }
}
