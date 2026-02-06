package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.PRIndirectReference;
import com.itextpdf.text.pdf.PdfIndirectReference;

public final class o0000O00 {
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;

    public o0000O00(int i, int i2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (oOOO0O0O.o0ooO0OO.o0000O00) r4;
        r0 = r4.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof oOOO0O0O.o0ooO0OO.o0000O00
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.o0ooO0OO.o0000O00 r4 = (oOOO0O0O.o0ooO0OO.o0000O00) r4
            int r0 = r4.Wja3o2vx62
            int r2 = r3.Wja3o2vx62
            if (r2 != r0) goto L_0x0015
            int r0 = r3.HISPj7KHQ7
            int r4 = r4.HISPj7KHQ7
            if (r0 != r4) goto L_0x0015
            r1 = 1
        L_0x0015:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o0000O00.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.Wja3o2vx62 << 16) + this.HISPj7KHQ7;
    }

    public final String toString() {
        return Integer.toString(this.HISPj7KHQ7) + ' ' + this.Wja3o2vx62;
    }

    public o0000O00(PdfIndirectReference pdfIndirectReference) {
        this.HISPj7KHQ7 = pdfIndirectReference.getNumber();
        this.Wja3o2vx62 = pdfIndirectReference.getGeneration();
    }

    public o0000O00(PRIndirectReference pRIndirectReference) {
        this.HISPj7KHQ7 = pRIndirectReference.getNumber();
        this.Wja3o2vx62 = pRIndirectReference.getGeneration();
    }
}
