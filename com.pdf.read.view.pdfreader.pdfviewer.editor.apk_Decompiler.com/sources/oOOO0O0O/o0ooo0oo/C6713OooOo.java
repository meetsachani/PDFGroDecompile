package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.HISPj7KHQ7;
import com.itextpdf.text.pdf.OooO00o;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.Wja3o2vx62;
import com.itextpdf.text.pdf.fonts.otf.Language;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import oOOO0O0O.o0ooOoo.C6805eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOo  reason: case insensitive filesystem */
public final class C6713OooOo {
    public final Wja3o2vx62 BsUTWEAMAI;
    public final OooO00o DxDJysLV5r;
    public final PdfIndirectReference HISPj7KHQ7;
    public final boolean OooO00o;
    public boolean OooO0O0 = true;
    public final int OyIbF7L6XB;
    public final byte[] R7N8DF4OVS;
    public final C6724OooOooo SJowARcXwM;
    public final PdfName Wja3o2vx62;
    public final HashMap cWbN6pumKk;
    public final HISPj7KHQ7 eyd3OXAZgV;

    public C6713OooOo(PdfName pdfName, PdfIndirectReference pdfIndirectReference, HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62 = pdfName;
        this.HISPj7KHQ7 = pdfIndirectReference;
        this.eyd3OXAZgV = hISPj7KHQ7;
        int i = hISPj7KHQ7.o0000OO0;
        this.OyIbF7L6XB = i;
        if (i == 0 || i == 1) {
            this.R7N8DF4OVS = new byte[256];
        } else if (i == 2) {
            this.SJowARcXwM = new C6724OooOooo();
            this.BsUTWEAMAI = (Wja3o2vx62) hISPj7KHQ7;
        } else if (i == 3) {
            this.cWbN6pumKk = new HashMap();
            this.DxDJysLV5r = (OooO00o) hISPj7KHQ7;
            this.OooO00o = hISPj7KHQ7.o0000o0;
        }
    }

    public final byte[] HISPj7KHQ7(String str) {
        if (this.OyIbF7L6XB != 3 || this.DxDJysLV5r.OooOooO() == null) {
            throw new IllegalArgumentException("Make sure the font type if TTF Unicode and a valid GlyphSubstitutionTable exists!");
        }
        OooO00o oooO00o = this.DxDJysLV5r;
        Map OooOooO = oooO00o.OooOooO();
        TreeSet treeSet = new TreeSet(new OyIbF7L6XB(20));
        treeSet.addAll(OooOooO.keySet());
        String[] HISPj7KHQ72 = new C6758Wja3o2vx62((String[]) treeSet.toArray(new String[0])).HISPj7KHQ7(str);
        ArrayList arrayList = new ArrayList(50);
        for (String str2 : HISPj7KHQ72) {
            C6719OooOoO0 oooOoO0 = (C6719OooOoO0) OooOooO.get(str2);
            if (oooOoO0 != null) {
                arrayList.add(oooOoO0);
            } else {
                for (char c : str2.toCharArray()) {
                    int[] OooOOo0 = oooO00o.OooOOo0(c);
                    arrayList.add(new C6719OooOoO0(OooOOo0[0], OooOOo0[1], String.valueOf(c)));
                }
            }
        }
        Language OooOooo = oooO00o.OooOooo();
        if (OooOooo != null) {
            C6805eyd3OXAZgV eyd3oxazgv = C6717OooOo0o.HISPj7KHQ7[OooOooo.ordinal()] != 1 ? null : new C6805eyd3OXAZgV(Collections.unmodifiableMap(oooO00o.o000O0oo), oooO00o.OooOooO());
            if (eyd3oxazgv != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    C6719OooOoO0 oooOoO02 = (C6719OooOoO0) arrayList.get(i);
                    if (oooOoO02.eyd3OXAZgV.equals("ো")) {
                        C6719OooOoO0 Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62(2503);
                        C6719OooOoO0 Wja3o2vx623 = eyd3oxazgv.Wja3o2vx62(2494);
                        arrayList.set(i, Wja3o2vx622);
                        arrayList.add(i + 1, Wja3o2vx623);
                    } else if (oooOoO02.eyd3OXAZgV.equals("ৌ")) {
                        C6719OooOoO0 Wja3o2vx624 = eyd3oxazgv.Wja3o2vx62(2503);
                        C6719OooOoO0 Wja3o2vx625 = eyd3oxazgv.Wja3o2vx62(2519);
                        arrayList.set(i, Wja3o2vx624);
                        arrayList.add(i + 1, Wja3o2vx625);
                    }
                }
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    C6719OooOoO0 oooOoO03 = (C6719OooOoO0) arrayList.get(i2);
                    int i3 = i2 + 1;
                    C6719OooOoO0 oooOoO04 = i3 < arrayList.size() ? (C6719OooOoO0) arrayList.get(i3) : null;
                    if (oooOoO04 != null && eyd3oxazgv.HISPj7KHQ7().contains(oooOoO04.eyd3OXAZgV)) {
                        arrayList.set(i2, oooOoO04);
                        arrayList.set(i3, oooOoO03);
                        i2 = i3;
                    }
                    i2++;
                }
            }
            char[] cArr = new char[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                C6719OooOoO0 oooOoO05 = (C6719OooOoO0) arrayList.get(i4);
                int i5 = oooOoO05.HISPj7KHQ7;
                cArr[i4] = (char) i5;
                Integer valueOf = Integer.valueOf(i5);
                HashMap hashMap = this.cWbN6pumKk;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(valueOf, new int[]{oooOoO05.HISPj7KHQ7, oooOoO05.Wja3o2vx62, oooOoO05.eyd3OXAZgV.charAt(0)});
                }
            }
            return new String(cArr).getBytes("UnicodeBigUnmarked");
        }
        throw new IllegalArgumentException("The supported language field cannot be null in ".concat(OooO00o.class.getName()));
    }
}
