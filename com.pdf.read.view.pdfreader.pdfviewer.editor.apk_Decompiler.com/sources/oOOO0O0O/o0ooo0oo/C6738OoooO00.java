package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.DxDJysLV5r;
import com.itextpdf.text.pdf.HISPj7KHQ7;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.SJowARcXwM;
import com.itextpdf.text.pdf.eyd3OXAZgV;
import java.util.HashMap;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;

/* renamed from: oOOO0O0O.o0ooO0OO.OoooO00  reason: case insensitive filesystem */
public final class C6738OoooO00 extends C6762o00000Oo {
    public static final HashMap o000O0o;

    static {
        HashMap hashMap = new HashMap();
        o000O0o = hashMap;
        hashMap.put("Courier-BoldOblique", new PdfName("CoBO"));
        hashMap.put("Courier-Bold", new PdfName("CoBo"));
        hashMap.put("Courier-Oblique", new PdfName("CoOb"));
        hashMap.put("Courier", new PdfName("Cour"));
        hashMap.put("Helvetica-BoldOblique", new PdfName("HeBO"));
        hashMap.put("Helvetica-Bold", new PdfName("HeBo"));
        hashMap.put("Helvetica-Oblique", new PdfName("HeOb"));
        hashMap.put("Helvetica", PdfName.HELV);
        hashMap.put("Symbol", new PdfName("Symb"));
        hashMap.put("Times-BoldItalic", new PdfName("TiBI"));
        hashMap.put("Times-Bold", new PdfName("TiBo"));
        hashMap.put("Times-Italic", new PdfName("TiIt"));
        hashMap.put("Times-Roman", new PdfName("TiRo"));
        hashMap.put("ZapfDingbats", PdfName.ZADB);
        hashMap.put("HYSMyeongJo-Medium", new PdfName("HySm"));
        hashMap.put("HYGoThic-Medium", new PdfName("HyGo"));
        hashMap.put("HeiseiKakuGo-W5", new PdfName("KaGo"));
        hashMap.put("HeiseiMin-W3", new PdfName("KaMi"));
        hashMap.put("MHei-Medium", new PdfName("MHei"));
        hashMap.put("MSung-Light", new PdfName("MSun"));
        hashMap.put("STSong-Light", new PdfName("STSo"));
        hashMap.put("MSungStd-Light", new PdfName("MSun"));
        hashMap.put("STSongStd-Light", new PdfName("STSo"));
        hashMap.put("HYSMyeongJoStd-Medium", new PdfName("HySm"));
        hashMap.put("KozMinPro-Regular", new PdfName("KaMi"));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0ooO0OO.o00000Oo, oOOO0O0O.o0ooO0OO.OoooO00, oOOO0O0O.o0ooO0OO.o000oOoO] */
    public static C6738OoooO00 o0OOO0o(SJowARcXwM sJowARcXwM, float f, float f2) {
        ? o00000oo = new C6762o00000Oo(sJowARcXwM);
        o00000oo.o0000OoO = 32;
        o00000oo.o0000oO0.OooO0O0();
        o00000oo.o0000oO0.OooO0OO(f);
        o00000oo.o0000oO0.OooO00o();
        o00000oo.o0000oO0.OooO0Oo(f2);
        sJowARcXwM.OooO0O0((PdfName) null, o00000oo);
        return o00000oo;
    }

    public final o000oOoO OooOOoo() {
        C6762o00000Oo o00000oo = new C6762o00000Oo();
        o00000oo.o0000OoO = 32;
        o00000oo.o0000OOO = this.o0000OOO;
        o00000oo.o0000OOo = this.o0000OOo;
        o00000oo.o0000o0o = this.o0000o0o;
        o00000oo.o0000o = this.o0000o;
        o00000oo.o0000oO0 = new C6650OooOOO(this.o0000oO0);
        o00000oo.o0000oOo = this.o0000oOo;
        o00000oo.o0000oo0 = this.o0000oo0;
        PdfArray pdfArray = this.o0000oOO;
        if (pdfArray != null) {
            o00000oo.o0000oOO = new PdfArray(pdfArray);
        }
        o00000oo.o0000OoO = this.o0000OoO;
        return o00000oo;
    }

    public final void OoooOOo(HISPj7KHQ7 hISPj7KHQ7, float f) {
        OooO0o0();
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        ooooOO0.eyd3OXAZgV = f;
        if (hISPj7KHQ7.o0000OO0 == 4) {
            ooooOO0.HISPj7KHQ7 = new C6713OooOo((PdfName) null, ((eyd3OXAZgV) hISPj7KHQ7).OooO(), hISPj7KHQ7);
        } else {
            ooooOO0.HISPj7KHQ7 = this.o0000OOO.OooO0o(hISPj7KHQ7);
        }
        PdfName pdfName = (PdfName) o000O0o.get(hISPj7KHQ7.OyIbF7L6XB());
        if (pdfName == null) {
            if (!hISPj7KHQ7.o0000o0o || hISPj7KHQ7.o0000OO0 != 3) {
                pdfName = new PdfName(hISPj7KHQ7.OyIbF7L6XB());
                this.o0000Oo0.HISPj7KHQ7.OooO0O0 = false;
            } else {
                pdfName = this.o0000Oo0.HISPj7KHQ7.Wja3o2vx62;
            }
        }
        DxDJysLV5r dxDJysLV5r = this.o0000o;
        PdfIndirectReference pdfIndirectReference = this.o0000Oo0.HISPj7KHQ7.HISPj7KHQ7;
        dxDJysLV5r.HISPj7KHQ7.put(dxDJysLV5r.eyd3OXAZgV(pdfName), pdfIndirectReference);
        byte[] bytes = pdfName.getBytes();
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.getClass();
        r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f);
        r7n8df4ovs.DxDJysLV5r(" Tf");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }
}
