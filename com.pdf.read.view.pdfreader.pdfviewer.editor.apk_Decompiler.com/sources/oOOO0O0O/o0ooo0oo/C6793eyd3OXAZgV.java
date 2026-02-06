package oOOO0O0O.o0ooO0oO;

import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;
import java.util.HashMap;

/* renamed from: oOOO0O0O.o0ooO0oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6793eyd3OXAZgV extends C6790HISPj7KHQ7 {
    private final byte[] EMPTY = new byte[0];
    private HashMap<Integer, byte[]> map = new HashMap<>();

    public final void HISPj7KHQ7(PdfString pdfString, PdfObject pdfObject) {
        if (pdfObject instanceof PdfNumber) {
            byte[] bytes = pdfString.getBytes();
            byte[] bArr = new byte[bytes.length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            this.map.put(Integer.valueOf(((PdfNumber) pdfObject).intValue()), bArr);
        }
    }

    public final byte[] OooO00o(int i) {
        byte[] bArr = this.map.get(Integer.valueOf(i));
        return bArr == null ? this.EMPTY : bArr;
    }
}
