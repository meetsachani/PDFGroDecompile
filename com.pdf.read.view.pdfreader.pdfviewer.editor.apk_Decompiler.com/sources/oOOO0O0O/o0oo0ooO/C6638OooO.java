package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.HashMap;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0ooo.OooO  reason: case insensitive filesystem */
public class C6638OooO implements C6798HISPj7KHQ7 {
    private AccessibleElementId id = null;
    public HashMap o0000OO = null;
    public PdfName o0000OO0 = PdfName.LBODY;

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o0000OO;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o0000OO;
    }

    public final AccessibleElementId getId() {
        if (this.id == null) {
            this.id = new AccessibleElementId();
        }
        return this.id;
    }

    public PdfName getRole() {
        return this.o0000OO0;
    }

    public boolean isInline() {
        return this instanceof C6647OooOO0;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o0000OO == null) {
            this.o0000OO = new HashMap();
        }
        this.o0000OO.put(pdfName, pdfObject);
    }

    public void setRole(PdfName pdfName) {
        this.o0000OO0 = pdfName;
    }
}
