package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;

class BaseFont$StreamFont extends PdfStream {
    public BaseFont$StreamFont(byte[] bArr, int[] iArr, int i) throws DocumentException {
        try {
            this.bytes = bArr;
            put(PdfName.LENGTH, new PdfNumber(bArr.length));
            int i2 = 0;
            while (i2 < iArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("Length");
                int i3 = i2 + 1;
                sb.append(i3);
                put(new PdfName(sb.toString()), new PdfNumber(iArr[i2]));
                i2 = i3;
            }
            flateCompress(i);
        } catch (Exception e) {
            throw new DocumentException(e);
        }
    }

    public BaseFont$StreamFont(byte[] bArr, String str, int i) throws DocumentException {
        try {
            this.bytes = bArr;
            put(PdfName.LENGTH, new PdfNumber(bArr.length));
            if (str != null) {
                put(PdfName.SUBTYPE, new PdfName(str));
            }
            flateCompress(i);
        } catch (Exception e) {
            throw new DocumentException(e);
        }
    }
}
