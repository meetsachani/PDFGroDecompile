package oOOO0O0O.o0ooOO0O;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.HashMap;

/* renamed from: oOOO0O0O.o0ooOO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public interface C6798HISPj7KHQ7 {
    PdfObject getAccessibleAttribute(PdfName pdfName);

    HashMap getAccessibleAttributes();

    AccessibleElementId getId();

    PdfName getRole();

    boolean isInline();

    void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject);

    void setRole(PdfName pdfName);
}
