package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class o0ooOOo implements C6798HISPj7KHQ7 {
    public ArrayList o0000OO = null;
    public final AccessibleElementId o0000OO0 = new AccessibleElementId();
    public PdfName o0000OOO = PdfName.TBODY;
    public HashMap o0000OOo = null;

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap hashMap = this.o0000OOo;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        return this.o0000OOo;
    }

    public final AccessibleElementId getId() {
        return this.o0000OO0;
    }

    public PdfName getRole() {
        return this.o0000OOO;
    }

    public final boolean isInline() {
        return false;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o0000OOo == null) {
            this.o0000OOo = new HashMap();
        }
        this.o0000OOo.put(pdfName, pdfObject);
    }

    public void setRole(PdfName pdfName) {
        this.o0000OOO = pdfName;
    }
}
