package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.SJowARcXwM;
import java.io.IOException;
import java.util.ArrayList;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public final class o0OO00O {
    private int leafSize = 10;
    private ArrayList<PdfIndirectReference> pages = new ArrayList<>();
    private ArrayList<PdfIndirectReference> parents = new ArrayList<>();
    private PdfIndirectReference topParent;
    private SJowARcXwM writer;

    public o0OO00O(SJowARcXwM sJowARcXwM) {
        this.writer = sJowARcXwM;
    }

    public final void HISPj7KHQ7(PdfDictionary pdfDictionary) {
        try {
            if (this.pages.size() % this.leafSize == 0) {
                this.parents.add(this.writer.o0000Oo.BsUTWEAMAI());
            }
            ArrayList<PdfIndirectReference> arrayList = this.parents;
            pdfDictionary.put(PdfName.PARENT, arrayList.get(arrayList.size() - 1));
            SJowARcXwM sJowARcXwM = this.writer;
            PdfIndirectReference OooOoo0 = sJowARcXwM.OooOoo0(sJowARcXwM.o0000o0O);
            this.writer.OooOO0(pdfDictionary, OooOoo0);
            this.pages.add(OooOoo0);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final PdfIndirectReference Wja3o2vx62() {
        int i;
        int i2;
        if (!this.pages.isEmpty()) {
            ArrayList<PdfIndirectReference> arrayList = this.parents;
            ArrayList<PdfIndirectReference> arrayList2 = this.pages;
            ArrayList<PdfIndirectReference> arrayList3 = new ArrayList<>();
            int i3 = 1;
            while (true) {
                int i4 = this.leafSize;
                i3 *= i4;
                int size = arrayList2.size();
                int i5 = this.leafSize;
                int i6 = size % i5;
                if (i6 != 0) {
                    i5 = i6;
                }
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    if (i7 == arrayList.size() - 1) {
                        i2 = this.pages.size() % i3;
                        if (i2 == 0) {
                            i2 = i3;
                        }
                        i = i5;
                    } else {
                        i2 = i3;
                        i = i4;
                    }
                    PdfDictionary pdfDictionary = new PdfDictionary(PdfName.PAGES);
                    pdfDictionary.put(PdfName.COUNT, new PdfNumber(i2));
                    PdfArray pdfArray = new PdfArray();
                    int i8 = i7 * i4;
                    pdfArray.getArrayList().addAll(arrayList2.subList(i8, i + i8));
                    pdfDictionary.put(PdfName.KIDS, pdfArray);
                    if (arrayList.size() > 1) {
                        if (i7 % this.leafSize == 0) {
                            arrayList3.add(this.writer.o0000Oo.BsUTWEAMAI());
                        }
                        pdfDictionary.put(PdfName.PARENT, arrayList3.get(i7 / this.leafSize));
                    }
                    this.writer.OooOO0(pdfDictionary, arrayList.get(i7));
                }
                if (arrayList.size() == 1) {
                    PdfIndirectReference pdfIndirectReference = arrayList.get(0);
                    this.topParent = pdfIndirectReference;
                    return pdfIndirectReference;
                }
                arrayList2 = arrayList;
                arrayList = arrayList3;
                arrayList3 = new ArrayList<>();
            }
        } else {
            throw new IOException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.has.no.pages", new Object[0]));
        }
    }
}
