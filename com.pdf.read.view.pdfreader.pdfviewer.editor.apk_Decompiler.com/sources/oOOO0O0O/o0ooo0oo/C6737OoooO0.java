package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooO0OO.OoooO0  reason: case insensitive filesystem */
public final class C6737OoooO0 implements C6798HISPj7KHQ7 {
    private static final HashSet<String> allowedArtifactTypes = new HashSet<>(Arrays.asList(new String[]{"Pagination", C8024DxDJysLV5r.o0000OO, "Page", "Background"}));
    public HashMap o0000OO;
    public PdfName o0000OO0;
    public AccessibleElementId o0000OOO;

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
        return this.o0000OOO;
    }

    public final PdfName getRole() {
        return this.o0000OO0;
    }

    public final boolean isInline() {
        return true;
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.o0000OO == null) {
            this.o0000OO = new HashMap();
        }
        this.o0000OO.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
    }
}
