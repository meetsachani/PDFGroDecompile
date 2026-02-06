package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.InvalidPdfException;
import com.itextpdf.text.pdf.PRIndirectReference;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0oo0ooo.C6652OooOOOO;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public final class o000000 {
    private boolean keepPages;
    private int lastPageRead = -1;
    private ArrayList<PdfDictionary> pageInh;
    private Set<PdfObject> pagesNodes = new HashSet();
    private final o000000O reader;
    private ArrayList<PRIndirectReference> refsn;
    private C6724OooOooo refsp;
    private int sizep;

    public o000000(o000000O o000000o) {
        this.reader = o000000o;
        if (o000000o.partial) {
            this.refsp = new C6724OooOooo();
            this.sizep = ((PdfNumber) o000000O.OooO0oO(o000000o.R7N8DF4OVS.get(PdfName.COUNT))).intValue();
        } else if (this.refsn == null) {
            this.refsp = null;
            this.refsn = new ArrayList<>();
            this.pageInh = new ArrayList<>();
            eyd3OXAZgV((PRIndirectReference) o000000o.SJowARcXwM.get(PdfName.PAGES));
            this.pageInh = null;
            o000000o.R7N8DF4OVS.put(PdfName.COUNT, new PdfNumber(this.refsn.size()));
        }
    }

    public final void BsUTWEAMAI(int i) {
        int i2;
        if (this.refsp != null && i - 1 >= 0 && i2 < R7N8DF4OVS() && i2 == this.lastPageRead) {
            this.lastPageRead = -1;
            this.reader.lastXrefPartial = this.refsp.eyd3OXAZgV(i2);
            this.reader.OooOoO0();
            this.refsp.R7N8DF4OVS(i2);
        }
    }

    public final void DxDJysLV5r() {
        C6724OooOooo oooOooo = this.refsp;
        if (oooOooo != null && !this.keepPages) {
            this.keepPages = true;
            oooOooo.HISPj7KHQ7();
        }
    }

    public final PRIndirectReference HISPj7KHQ7(int i) {
        int i2 = i - 1;
        if (i2 < 0) {
            return null;
        }
        try {
            if (i2 >= R7N8DF4OVS()) {
                return null;
            }
            ArrayList<PRIndirectReference> arrayList = this.refsn;
            if (arrayList != null) {
                return arrayList.get(i2);
            }
            int eyd3OXAZgV = this.refsp.eyd3OXAZgV(i2);
            if (eyd3OXAZgV == 0) {
                PRIndirectReference Wja3o2vx62 = Wja3o2vx62(i2);
                if (this.reader.lastXrefPartial == -1) {
                    this.lastPageRead = -1;
                } else {
                    this.lastPageRead = i2;
                }
                this.reader.lastXrefPartial = -1;
                this.refsp.BsUTWEAMAI(i2, Wja3o2vx62.getNumber());
                if (this.keepPages) {
                    this.lastPageRead = -1;
                }
                return Wja3o2vx62;
            }
            if (this.lastPageRead != i2) {
                this.lastPageRead = -1;
            }
            if (this.keepPages) {
                this.lastPageRead = -1;
            }
            return new PRIndirectReference(this.reader, eyd3OXAZgV);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final int R7N8DF4OVS() {
        ArrayList<PRIndirectReference> arrayList = this.refsn;
        return arrayList != null ? arrayList.size() : this.sizep;
    }

    public final PRIndirectReference Wja3o2vx62(int i) {
        PdfDictionary pdfDictionary = new PdfDictionary();
        PdfDictionary pdfDictionary2 = this.reader.R7N8DF4OVS;
        int i2 = 0;
        while (true) {
            int i3 = 0;
            while (true) {
                PdfName[] pdfNameArr = o000000O.OooOO0o;
                if (i3 >= pdfNameArr.length) {
                    break;
                }
                PdfObject pdfObject = pdfDictionary2.get(pdfNameArr[i3]);
                if (pdfObject != null) {
                    pdfDictionary.put(pdfNameArr[i3], pdfObject);
                }
                i3++;
            }
            ListIterator<PdfObject> listIterator = ((PdfArray) o000000O.OooO0oO(pdfDictionary2.get(PdfName.KIDS))).listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                PRIndirectReference pRIndirectReference = (PRIndirectReference) listIterator.next();
                PdfDictionary pdfDictionary3 = (PdfDictionary) o000000O.OooO0o0(pRIndirectReference);
                int eyd3OXAZgV = this.reader.lastXrefPartial;
                PdfObject OooO0oO = o000000O.OooO0oO(pdfDictionary3.get(PdfName.COUNT));
                this.reader.lastXrefPartial = eyd3OXAZgV;
                int intValue = ((OooO0oO == null || OooO0oO.type() != 2) ? 1 : ((PdfNumber) OooO0oO).intValue()) + i2;
                if (i >= intValue) {
                    this.reader.OooOoO0();
                    i2 = intValue;
                } else if (OooO0oO == null) {
                    pdfDictionary3.mergeDifferent(pdfDictionary);
                    return pRIndirectReference;
                } else {
                    this.reader.OooOoO0();
                    pdfDictionary2 = pdfDictionary3;
                }
            }
        }
    }

    public final void eyd3OXAZgV(PRIndirectReference pRIndirectReference) {
        int i = 0;
        PdfDictionary pdfDictionary = (PdfDictionary) o000000O.OooO0o0(pRIndirectReference);
        if (pdfDictionary != null) {
            if (this.pagesNodes.add(o000000O.OooO0o0(pRIndirectReference))) {
                PdfArray asArray = pdfDictionary.getAsArray(PdfName.KIDS);
                if (asArray == null) {
                    pdfDictionary.put(PdfName.TYPE, PdfName.PAGE);
                    PdfDictionary pdfDictionary2 = (PdfDictionary) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.pageInh);
                    for (PdfName next : pdfDictionary2.getKeys()) {
                        if (pdfDictionary.get(next) == null) {
                            pdfDictionary.put(next, pdfDictionary2.get(next));
                        }
                    }
                    PdfName pdfName = PdfName.MEDIABOX;
                    if (pdfDictionary.get(pdfName) == null) {
                        C6652OooOOOO oooOOOO = C6651OooOOO0.HISPj7KHQ7;
                        pdfDictionary.put(pdfName, new PdfArray(new float[]{0.0f, 0.0f, oooOOOO.o0000OOO, oooOOOO.o0000OOo}));
                    }
                    this.refsn.add(pRIndirectReference);
                    return;
                }
                pdfDictionary.put(PdfName.TYPE, PdfName.PAGES);
                PdfDictionary pdfDictionary3 = new PdfDictionary();
                if (!this.pageInh.isEmpty()) {
                    pdfDictionary3.putAll((PdfDictionary) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.pageInh));
                }
                int i2 = 0;
                while (true) {
                    PdfName[] pdfNameArr = o000000O.OooOO0o;
                    if (i2 >= pdfNameArr.length) {
                        break;
                    }
                    PdfObject pdfObject = pdfDictionary.get(pdfNameArr[i2]);
                    if (pdfObject != null) {
                        pdfDictionary3.put(pdfNameArr[i2], pdfObject);
                    }
                    i2++;
                }
                this.pageInh.add(pdfDictionary3);
                while (true) {
                    if (i >= asArray.size()) {
                        break;
                    }
                    PdfObject pdfObject2 = asArray.getPdfObject(i);
                    if (!pdfObject2.isIndirect()) {
                        while (i < asArray.size()) {
                            asArray.remove(i);
                        }
                    } else {
                        eyd3OXAZgV((PRIndirectReference) pdfObject2);
                        i++;
                    }
                }
                ArrayList<PdfDictionary> arrayList = this.pageInh;
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.pages.tree", new Object[0]));
        }
    }
}
