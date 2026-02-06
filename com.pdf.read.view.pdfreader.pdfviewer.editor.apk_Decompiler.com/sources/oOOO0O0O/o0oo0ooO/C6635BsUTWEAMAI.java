package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.ChapterAutoNumber;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public class C6635BsUTWEAMAI implements C6664eyd3OXAZgV, C6798HISPj7KHQ7 {
    public boolean o0000OO;
    public final ArrayList o0000OO0 = new ArrayList();
    public boolean o0000OOO;
    public C6650OooOOO o0000OOo;
    public float o0000Oo = 0.0f;
    public float o0000Oo0 = 0.0f;
    public float o0000OoO = 0.0f;
    public HashMap o0000o = null;
    public float o0000o0 = 0.0f;
    public int o0000o0O = 0;
    public PdfName o0000o0o = PdfName.DOCUMENT;
    public AccessibleElementId o0000oO0 = new AccessibleElementId();

    public C6635BsUTWEAMAI() {
        C6652OooOOOO oooOOOO = C6651OooOOO0.Wja3o2vx62;
        this.o0000OOo = oooOOOO;
        this.o0000Oo0 = 36.0f;
        this.o0000Oo = 36.0f;
        this.o0000OoO = 36.0f;
        this.o0000o0 = 36.0f;
    }

    public boolean BsUTWEAMAI(C6660R7N8DF4OVS r7n8df4ovs) {
        boolean z = false;
        if (this.o0000OOO) {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.has.been.closed.you.can.t.add.any.elements", new Object[0]));
        } else if (this.o0000OO || !r7n8df4ovs.isContent()) {
            if (r7n8df4ovs instanceof ChapterAutoNumber) {
                this.o0000o0O = ((ChapterAutoNumber) r7n8df4ovs).setAutomaticNumber(this.o0000o0O);
            }
            Iterator it2 = this.o0000OO0.iterator();
            while (it2.hasNext()) {
                z |= ((C6664eyd3OXAZgV) it2.next()).BsUTWEAMAI(r7n8df4ovs);
            }
            if (r7n8df4ovs instanceof C6645OooO0oO) {
                C6645OooO0oO oooO0oO = (C6645OooO0oO) r7n8df4ovs;
                if (!oooO0oO.isComplete()) {
                    oooO0oO.flushContent();
                }
            }
            return z;
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.is.not.open.yet.you.can.only.add.meta.information", new Object[0]));
        }
    }

    public void DxDJysLV5r(int i) {
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            ((C6664eyd3OXAZgV) it2.next()).DxDJysLV5r(i);
        }
    }

    public boolean HISPj7KHQ7() {
        if (!this.o0000OO || this.o0000OOO) {
            return false;
        }
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            ((C6664eyd3OXAZgV) it2.next()).HISPj7KHQ7();
        }
        return true;
    }

    public void Wja3o2vx62(C6650OooOOO oooOOO) {
        this.o0000OOo = oooOOO;
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            ((C6664eyd3OXAZgV) it2.next()).Wja3o2vx62(oooOOO);
        }
    }

    public void close() {
        if (!this.o0000OOO) {
            this.o0000OO = false;
            this.o0000OOO = true;
        }
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            ((C6664eyd3OXAZgV) it2.next()).close();
        }
    }

    public boolean eyd3OXAZgV(float f, float f2, float f3, float f4) {
        this.o0000Oo0 = f;
        this.o0000Oo = f2;
        this.o0000OoO = f3;
        this.o0000o0 = f4;
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            ((C6664eyd3OXAZgV) it2.next()).eyd3OXAZgV(f, f2, f3, f4);
        }
        return true;
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o0000o;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o0000o;
    }

    public final AccessibleElementId getId() {
        return this.o0000oO0;
    }

    public final PdfName getRole() {
        return this.o0000o0o;
    }

    public final boolean isInline() {
        return false;
    }

    public void open() {
        if (!this.o0000OOO) {
            this.o0000OO = true;
        }
        Iterator it2 = this.o0000OO0.iterator();
        while (it2.hasNext()) {
            C6664eyd3OXAZgV eyd3oxazgv = (C6664eyd3OXAZgV) it2.next();
            eyd3oxazgv.Wja3o2vx62(this.o0000OOo);
            eyd3oxazgv.eyd3OXAZgV(this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0);
            eyd3oxazgv.open();
        }
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o0000o == null) {
            this.o0000o = new HashMap();
        }
        this.o0000o.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
        this.o0000o0o = pdfName;
    }
}
