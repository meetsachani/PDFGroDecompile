package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOo0  reason: case insensitive filesystem */
public abstract class C6714OooOo0 {
    private static final Map<PdfName, C6712OooOOoo> defaults;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(PdfName.FLATEDECODE, new C6715OooOo00(4));
        hashMap.put(PdfName.FL, new C6715OooOo00(4));
        hashMap.put(PdfName.ASCIIHEXDECODE, new C6715OooOo00(1));
        hashMap.put(PdfName.AHX, new C6715OooOo00(1));
        hashMap.put(PdfName.ASCII85DECODE, new C6715OooOo00(0));
        hashMap.put(PdfName.A85, new C6715OooOo00(0));
        hashMap.put(PdfName.LZWDECODE, new C6715OooOo00(5));
        hashMap.put(PdfName.CCITTFAXDECODE, new C6715OooOo00(2));
        hashMap.put(PdfName.CRYPT, new C6715OooOo00(3));
        hashMap.put(PdfName.RUNLENGTHDECODE, new C6715OooOo00(6));
        defaults = Collections.unmodifiableMap(hashMap);
    }

    public static C6731Oooo0OO HISPj7KHQ7(PdfDictionary pdfDictionary) {
        C6730Oooo0O0 oooo0O0;
        C6731Oooo0OO oooo0OO = new C6731Oooo0OO();
        if (pdfDictionary instanceof PRStream) {
            PRStream pRStream = (PRStream) pdfDictionary;
            if (pRStream.getReader() != null) {
                oooo0O0 = pRStream.getReader().OooOO0;
                if (oooo0O0 != null && oooo0O0.HISPj7KHQ7) {
                    oooo0OO.Wja3o2vx62(oooo0O0.BsUTWEAMAI());
                }
                return oooo0OO;
            }
        }
        oooo0O0 = new C6730Oooo0O0();
        oooo0OO.Wja3o2vx62(oooo0O0.BsUTWEAMAI());
        return oooo0OO;
    }

    public static Map Wja3o2vx62() {
        return defaults;
    }
}
