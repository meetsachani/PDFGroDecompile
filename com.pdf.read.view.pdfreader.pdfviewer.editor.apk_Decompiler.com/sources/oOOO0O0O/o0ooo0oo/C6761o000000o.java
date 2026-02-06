package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.PdfLiteral;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.SJowARcXwM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: oOOO0O0O.o0ooO0OO.o000000o  reason: case insensitive filesystem */
public final class C6761o000000o {
    public static final PdfNumber OyIbF7L6XB = new PdfNumber(1);
    public static final PdfLiteral SJowARcXwM = new PdfLiteral("[1 0 0 1 0 0]");
    public SJowARcXwM BsUTWEAMAI;
    public HashMap DxDJysLV5r;
    public int[] HISPj7KHQ7;
    public HashSet R7N8DF4OVS;
    public o000000O Wja3o2vx62;
    public ArrayList cWbN6pumKk;
    public o0000 eyd3OXAZgV;

    public final void HISPj7KHQ7() {
        while (!this.cWbN6pumKk.isEmpty()) {
            ArrayList arrayList = this.cWbN6pumKk;
            this.cWbN6pumKk = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                HashSet hashSet = this.R7N8DF4OVS;
                if (!hashSet.contains(num)) {
                    hashSet.add(num);
                    int intValue = num.intValue();
                    o000000O o000000o = this.Wja3o2vx62;
                    PdfObject OooO0Oo = o000000o.OooO0Oo(intValue);
                    o000000o.OooOoO0();
                    int i2 = this.HISPj7KHQ7[intValue];
                    SJowARcXwM sJowARcXwM = this.BsUTWEAMAI;
                    sJowARcXwM.OooOOO(sJowARcXwM.o0000Oo.HISPj7KHQ7(OooO0Oo, i2, 0, true));
                }
            }
        }
    }
}
