package oOOO0O0O.o0ooO0oO;

import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0OO.C6752Oooooo0;

/* renamed from: oOOO0O0O.o0ooO0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6791R7N8DF4OVS extends C6790HISPj7KHQ7 {
    private C6724OooOooo map = new C6724OooOooo(0);

    public final void HISPj7KHQ7(PdfString pdfString, PdfObject pdfObject) {
        if (pdfObject instanceof PdfNumber) {
            String DxDJysLV5r = pdfString.isHexWriting() ? C6752Oooooo0.DxDJysLV5r("UnicodeBigUnmarked", pdfString.getBytes()) : pdfString.toUnicodeString();
            this.map.BsUTWEAMAI(C6651OooOOO0.DxDJysLV5r(0, DxDJysLV5r) ? C6651OooOOO0.HISPj7KHQ7(0, DxDJysLV5r) : DxDJysLV5r.charAt(0), ((PdfNumber) pdfObject).intValue());
        }
    }

    public final int OooO00o(int i) {
        return this.map.eyd3OXAZgV(i);
    }
}
