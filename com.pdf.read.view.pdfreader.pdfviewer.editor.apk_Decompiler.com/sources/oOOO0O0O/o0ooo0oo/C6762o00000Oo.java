package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.pdf.DxDJysLV5r;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfFormXObject;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfStream;
import com.itextpdf.text.pdf.PdfTransparencyGroup;
import com.itextpdf.text.pdf.SJowARcXwM;
import java.util.HashMap;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.o00000Oo  reason: case insensitive filesystem */
public class C6762o00000Oo extends o000oOoO implements C6798HISPj7KHQ7 {
    private PdfDictionary additional = null;
    private AccessibleElementId id = null;
    public boolean o000 = false;
    public DxDJysLV5r o0000o;
    public int o0000o0O = 1;
    public PdfIndirectReference o0000o0o;
    public C6650OooOOO o0000oO0 = new C6650OooOOO(0.0f, 0.0f);
    public PdfArray o0000oOO;
    public PdfTransparencyGroup o0000oOo;
    public o00Oo0 o0000oo0;
    public PdfIndirectReference o0000ooO;
    public PdfName o000O000 = PdfName.FIGURE;
    public HashMap o000OoO = null;

    public C6762o00000Oo() {
        super((SJowARcXwM) null);
    }

    public final PdfIndirectReference OooOOo() {
        PdfIndirectReference pdfIndirectReference = this.o0000ooO;
        if (pdfIndirectReference != null) {
            return pdfIndirectReference;
        }
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        return sJowARcXwM.OooOoo0(sJowARcXwM.o0000o0O);
    }

    public o000oOoO OooOOoo() {
        C6762o00000Oo o00000oo = new C6762o00000Oo();
        o00000oo.o0000OOO = this.o0000OOO;
        o00000oo.o0000OOo = this.o0000OOo;
        o00000oo.o0000o0o = this.o0000o0o;
        o00000oo.o0000o = this.o0000o;
        o00000oo.o0000oO0 = new C6650OooOOO(this.o0000oO0);
        o00000oo.o0000oOo = this.o0000oOo;
        o00000oo.o0000oo0 = this.o0000oo0;
        PdfArray pdfArray = this.o0000oOO;
        if (pdfArray != null) {
            o00000oo.o0000oOO = new PdfArray(pdfArray);
        }
        o00000oo.o0000OoO = this.o0000OoO;
        o00000oo.additional = this.additional;
        o00000oo.o000 = this.o000;
        o00000oo.o0000o0 = this;
        return o00000oo;
    }

    public final DxDJysLV5r OooOo() {
        return this.o0000o;
    }

    public final boolean OooOoO0() {
        return super.OooOoO0() && this.o000;
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o000OoO;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o000OoO;
    }

    public final AccessibleElementId getId() {
        if (this.id == null) {
            this.id = new AccessibleElementId();
        }
        return this.id;
    }

    public final PdfName getRole() {
        return this.o000O000;
    }

    public final boolean isInline() {
        return true;
    }

    public final PdfIndirectReference o00oO0O() {
        if (this.o0000o0o == null) {
            this.o0000o0o = this.o0000OOO.o0000Oo.BsUTWEAMAI();
        }
        return this.o0000o0o;
    }

    public PdfStream o00oO0o(int i) {
        return new PdfFormXObject(this, i);
    }

    public PdfObject o0ooOO0() {
        return this.o0000o.Wja3o2vx62();
    }

    public final void o0ooOOo(AccessibleElementId accessibleElementId) {
        this.id = accessibleElementId;
    }

    public final void o0ooOoO(float f, float f2, float f3, float f4, float f5, float f6) {
        PdfArray pdfArray = new PdfArray();
        this.o0000oOO = pdfArray;
        pdfArray.add((PdfObject) new PdfNumber(f));
        this.o0000oOO.add((PdfObject) new PdfNumber(f2));
        this.o0000oOO.add((PdfObject) new PdfNumber(f3));
        this.o0000oOO.add((PdfObject) new PdfNumber(f4));
        this.o0000oOO.add((PdfObject) new PdfNumber(f5));
        this.o0000oOO.add((PdfObject) new PdfNumber(f6));
    }

    public final PdfDictionary oo000o() {
        return this.additional;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o000OoO == null) {
            this.o000OoO = new HashMap();
        }
        this.o000OoO.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
        this.o000O000 = pdfName;
    }

    public C6762o00000Oo(SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM);
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r();
        this.o0000o = dxDJysLV5r;
        dxDJysLV5r.eyd3OXAZgV.merge(sJowARcXwM.o000Oo00);
        this.o0000o0o = this.o0000OOO.o0000Oo.BsUTWEAMAI();
    }
}
