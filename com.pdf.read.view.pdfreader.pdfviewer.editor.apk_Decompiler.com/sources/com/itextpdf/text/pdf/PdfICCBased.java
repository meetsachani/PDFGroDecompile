package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6721OooOoo;

public class PdfICCBased extends PdfStream {
    public PdfICCBased(C6721OooOoo oooOoo) {
        this(oooOoo, -1);
    }

    public PdfICCBased(C6721OooOoo oooOoo, int i) {
        try {
            int i2 = oooOoo.Wja3o2vx62;
            if (i2 == 1) {
                put(PdfName.ALTERNATE, PdfName.DEVICEGRAY);
            } else if (i2 == 3) {
                put(PdfName.ALTERNATE, PdfName.DEVICERGB);
            } else if (i2 == 4) {
                put(PdfName.ALTERNATE, PdfName.DEVICECMYK);
            } else {
                throw new PdfException(C6665HISPj7KHQ7.HISPj7KHQ7(i2, "1.component.s.is.not.supported"));
            }
            put(PdfName.N, new PdfNumber(i2));
            byte[] bArr = oooOoo.HISPj7KHQ7;
            this.bytes = bArr;
            put(PdfName.LENGTH, new PdfNumber(bArr.length));
            flateCompress(i);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }
}
