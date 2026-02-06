package oOOO0O0O.o0ooO0oO;

import com.inmobi.commons.core.configs.AdConfig;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;

/* renamed from: oOOO0O0O.o0ooO0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6790HISPj7KHQ7 {
    private String cmapName;
    private String ordering;
    private String registry;
    private int supplement;

    public final int BsUTWEAMAI() {
        return this.supplement;
    }

    public final String DxDJysLV5r() {
        return this.registry;
    }

    public abstract void HISPj7KHQ7(PdfString pdfString, PdfObject pdfObject);

    public final void OyIbF7L6XB(int i) {
        this.supplement = i;
    }

    public final void R7N8DF4OVS(String str) {
        this.cmapName = str;
    }

    public final void SJowARcXwM(String str) {
        this.registry = str;
    }

    public final void Wja3o2vx62(PdfString pdfString, PdfString pdfString2, PdfObject pdfObject) {
        byte[] bArr;
        byte[] bytes = pdfString.getBytes();
        int length = bytes.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        byte[] bytes2 = pdfString2.getBytes();
        int length2 = bytes2.length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bytes2, 0, bArr3, 0, bytes2.length);
        if (length != length2 || length == 0) {
            throw new IllegalArgumentException("Invalid map.");
        }
        boolean z = pdfObject instanceof PdfString;
        if (z) {
            byte[] bytes3 = ((PdfString) pdfObject).getBytes();
            bArr = new byte[bytes3.length];
            System.arraycopy(bytes3, 0, bArr, 0, bytes3.length);
        } else {
            bArr = null;
        }
        byte b2 = 0;
        for (int i = 0; i < length; i++) {
            b2 = (b2 << 8) | (bArr2[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        byte b3 = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            b3 = (b3 << 8) | (bArr3[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        for (int i3 = b2; i3 <= b3; i3++) {
            int i4 = i3;
            for (int i5 = length - 1; i5 >= 0; i5--) {
                bArr2[i5] = (byte) i4;
                i4 >>>= 8;
            }
            PdfString pdfString3 = new PdfString(bArr2);
            pdfString3.setHexWriting(true);
            if (pdfObject instanceof PdfArray) {
                HISPj7KHQ7(pdfString3, ((PdfArray) pdfObject).getPdfObject(i3 - b2));
            } else if (pdfObject instanceof PdfNumber) {
                HISPj7KHQ7(pdfString3, new PdfNumber((((PdfNumber) pdfObject).intValue() + i3) - b2));
            } else if (z) {
                PdfString pdfString4 = new PdfString(bArr);
                pdfString4.setHexWriting(true);
                int length3 = bArr.length - 1;
                bArr[length3] = (byte) (bArr[length3] + 1);
                HISPj7KHQ7(pdfString3, pdfString4);
            }
        }
    }

    public final void cWbN6pumKk(String str) {
        this.ordering = str;
    }

    public final String eyd3OXAZgV() {
        return this.ordering;
    }
}
