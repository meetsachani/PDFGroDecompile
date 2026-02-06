package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.SJowARcXwM;
import java.io.OutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

public final class o0OoOo0 {
    public static final byte[] BsUTWEAMAI;
    public static final byte[] R7N8DF4OVS;
    public final SJowARcXwM DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final PdfObject eyd3OXAZgV;

    static {
        byte[] R7N8DF4OVS2 = C6636DxDJysLV5r.R7N8DF4OVS(" obj\n");
        BsUTWEAMAI = R7N8DF4OVS2;
        byte[] R7N8DF4OVS3 = C6636DxDJysLV5r.R7N8DF4OVS("\nendobj\n");
        R7N8DF4OVS = R7N8DF4OVS3;
        int length = R7N8DF4OVS2.length;
        int length2 = R7N8DF4OVS3.length;
    }

    public o0OoOo0(int i, int i2, PdfObject pdfObject, SJowARcXwM sJowARcXwM) {
        this.DxDJysLV5r = sJowARcXwM;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = pdfObject;
        C6751Oooooo oooooo = sJowARcXwM != null ? sJowARcXwM.o0000oo0 : null;
        if (oooooo != null) {
            oooooo.OooO0o0(i, i2);
        }
    }

    public final PdfIndirectReference HISPj7KHQ7() {
        return new PdfIndirectReference(this.eyd3OXAZgV.type(), this.HISPj7KHQ7, this.Wja3o2vx62);
    }

    public final void Wja3o2vx62(OutputStream outputStream) {
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(this.HISPj7KHQ7)));
        outputStream.write(32);
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(this.Wja3o2vx62)));
        outputStream.write(BsUTWEAMAI);
        this.eyd3OXAZgV.toPdf(this.DxDJysLV5r, outputStream);
        outputStream.write(R7N8DF4OVS);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.HISPj7KHQ7);
        stringBuffer.append(' ');
        stringBuffer.append(this.Wja3o2vx62);
        stringBuffer.append(" R: ");
        PdfObject pdfObject = this.eyd3OXAZgV;
        stringBuffer.append(pdfObject != null ? pdfObject.toString() : "null");
        return stringBuffer.toString();
    }
}
