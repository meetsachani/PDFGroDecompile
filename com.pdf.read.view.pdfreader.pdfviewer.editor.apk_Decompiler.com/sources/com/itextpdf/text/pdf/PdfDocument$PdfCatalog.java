package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.o0ooO0OO.C6745OoooOoo;
import oOOO0O0O.o0ooO0OO.o00O0O;

class PdfDocument$PdfCatalog extends PdfDictionary {
    SJowARcXwM writer;

    public PdfDocument$PdfCatalog(PdfIndirectReference pdfIndirectReference, SJowARcXwM sJowARcXwM) {
        super(PdfDictionary.CATALOG);
        this.writer = sJowARcXwM;
        put(PdfName.PAGES, pdfIndirectReference);
    }

    public void addNames(TreeMap<String, C6745OoooOoo> treeMap, HashMap<String, PdfObject> hashMap, HashMap<String, PdfObject> hashMap2, SJowARcXwM sJowARcXwM) {
        if (!treeMap.isEmpty() || !hashMap.isEmpty() || !hashMap2.isEmpty()) {
            try {
                PdfDictionary pdfDictionary = new PdfDictionary();
                if (!treeMap.isEmpty()) {
                    HashMap hashMap3 = new HashMap();
                    for (Map.Entry next : treeMap.entrySet()) {
                        String str = (String) next.getKey();
                        C6745OoooOoo ooooOoo = (C6745OoooOoo) next.getValue();
                        if (ooooOoo.eyd3OXAZgV != null) {
                            hashMap3.put(str, ooooOoo.Wja3o2vx62);
                        }
                    }
                    if (hashMap3.size() > 0) {
                        pdfDictionary.put(PdfName.DESTS, sJowARcXwM.OooO(o00O0O.Wja3o2vx62(hashMap3, sJowARcXwM)).HISPj7KHQ7());
                    }
                }
                if (!hashMap.isEmpty()) {
                    pdfDictionary.put(PdfName.JAVASCRIPT, sJowARcXwM.OooO(o00O0O.Wja3o2vx62(hashMap, sJowARcXwM)).HISPj7KHQ7());
                }
                if (!hashMap2.isEmpty()) {
                    pdfDictionary.put(PdfName.EMBEDDEDFILES, sJowARcXwM.OooO(o00O0O.Wja3o2vx62(hashMap2, sJowARcXwM)).HISPj7KHQ7());
                }
                if (pdfDictionary.size() > 0) {
                    put(PdfName.NAMES, sJowARcXwM.OooO(pdfDictionary).HISPj7KHQ7());
                }
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        }
    }

    public void setAdditionalActions(PdfDictionary pdfDictionary) {
        try {
            put(PdfName.AA, this.writer.OooO(pdfDictionary).HISPj7KHQ7());
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public void setOpenAction(PdfAction pdfAction) {
        put(PdfName.OPENACTION, pdfAction);
    }
}
