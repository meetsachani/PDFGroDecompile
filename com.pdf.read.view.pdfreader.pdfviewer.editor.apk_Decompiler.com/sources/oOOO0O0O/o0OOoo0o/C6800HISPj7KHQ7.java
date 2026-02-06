package oOOO0O0O.o0ooOO0o;

import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.SJowARcXwM;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0ooO0OO.C6733Oooo0o0;

/* renamed from: oOOO0O0O.o0ooOO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6800HISPj7KHQ7 {
    public static final byte[][] R7N8DF4OVS = {C6636DxDJysLV5r.R7N8DF4OVS("\n"), C6636DxDJysLV5r.R7N8DF4OVS("%PDF-"), C6636DxDJysLV5r.R7N8DF4OVS("\n%âãÏÓ\n")};
    public char BsUTWEAMAI;
    public PdfName DxDJysLV5r;
    public boolean HISPj7KHQ7;
    public boolean Wja3o2vx62;
    public char eyd3OXAZgV;

    public final void HISPj7KHQ7(char c) {
        PdfName pdfName;
        this.BsUTWEAMAI = c;
        if (this.HISPj7KHQ7 || this.Wja3o2vx62) {
            switch (c) {
                case '2':
                    pdfName = SJowARcXwM.o000OoOO;
                    break;
                case '3':
                    pdfName = SJowARcXwM.o000OoOo;
                    break;
                case '4':
                    pdfName = SJowARcXwM.o000Ooo0;
                    break;
                case '5':
                    pdfName = SJowARcXwM.o000OooO;
                    break;
                case '6':
                    pdfName = SJowARcXwM.o000Oooo;
                    break;
                case '7':
                    pdfName = SJowARcXwM.o000o000;
                    break;
                default:
                    pdfName = SJowARcXwM.o000Ooo0;
                    break;
            }
            PdfName pdfName2 = this.DxDJysLV5r;
            if (pdfName2 == null || pdfName2.compareTo(pdfName) < 0) {
                this.DxDJysLV5r = pdfName;
                return;
            }
            return;
        }
        this.eyd3OXAZgV = c;
    }

    public final void Wja3o2vx62(C6733Oooo0o0 oooo0o0) {
        PdfName pdfName;
        boolean z = this.Wja3o2vx62;
        byte[][] bArr = R7N8DF4OVS;
        if (z) {
            oooo0o0.write(bArr[0]);
            return;
        }
        oooo0o0.write(bArr[1]);
        switch (this.eyd3OXAZgV) {
            case '2':
                pdfName = SJowARcXwM.o000OoOO;
                break;
            case '3':
                pdfName = SJowARcXwM.o000OoOo;
                break;
            case '4':
                pdfName = SJowARcXwM.o000Ooo0;
                break;
            case '5':
                pdfName = SJowARcXwM.o000OooO;
                break;
            case '6':
                pdfName = SJowARcXwM.o000Oooo;
                break;
            case '7':
                pdfName = SJowARcXwM.o000o000;
                break;
            default:
                pdfName = SJowARcXwM.o000Ooo0;
                break;
        }
        oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS(pdfName.toString().substring(1)));
        oooo0o0.write(bArr[2]);
        this.HISPj7KHQ7 = true;
    }
}
