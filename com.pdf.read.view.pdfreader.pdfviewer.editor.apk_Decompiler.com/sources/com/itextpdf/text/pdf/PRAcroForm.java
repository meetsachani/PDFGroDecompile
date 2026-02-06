package com.itextpdf.text.pdf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6734Oooo0oO;
import oOOO0O0O.o0ooO0OO.o000000O;

public class PRAcroForm extends PdfDictionary {
    HashMap<String, C6734Oooo0oO> fieldByName = new HashMap<>();
    ArrayList<C6734Oooo0oO> fields = new ArrayList<>();
    o000000O reader;
    ArrayList<PdfDictionary> stack = new ArrayList<>();

    public PRAcroForm(o000000O o000000o) {
        this.reader = o000000o;
    }

    public C6734Oooo0oO getField(String str) {
        return this.fieldByName.get(str);
    }

    public ArrayList<C6734Oooo0oO> getFields() {
        return this.fields;
    }

    public PRIndirectReference getRefByName(String str) {
        C6734Oooo0oO oooo0oO = this.fieldByName.get(str);
        if (oooo0oO == null) {
            return null;
        }
        return oooo0oO.HISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0ooO0OO.Oooo0oO, java.lang.Object] */
    public void iterateFields(PdfArray pdfArray, PRIndirectReference pRIndirectReference, String str) {
        String str2;
        ListIterator<PdfObject> listIterator = pdfArray.listIterator();
        while (listIterator.hasNext()) {
            PRIndirectReference pRIndirectReference2 = (PRIndirectReference) listIterator.next();
            PdfDictionary pdfDictionary = (PdfDictionary) o000000O.OooO0oO(pRIndirectReference2);
            PdfName pdfName = PdfName.T;
            PdfString pdfString = (PdfString) pdfDictionary.get(pdfName);
            boolean z = pdfString != null;
            if (!z) {
                pRIndirectReference2 = pRIndirectReference;
                str2 = str;
            } else if (str == null) {
                str2 = pdfString.toString();
            } else {
                str2 = str + '.' + pdfString.toString();
            }
            PdfArray pdfArray2 = (PdfArray) pdfDictionary.get(PdfName.KIDS);
            if (pdfArray2 != null) {
                pushAttrib(pdfDictionary);
                iterateFields(pdfArray2, pRIndirectReference2, str2);
                ArrayList<PdfDictionary> arrayList = this.stack;
                arrayList.remove(arrayList.size() - 1);
            } else if (pRIndirectReference2 != null) {
                PdfDictionary pdfDictionary2 = (PdfDictionary) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.stack);
                if (z) {
                    pdfDictionary2 = mergeAttrib(pdfDictionary2, pdfDictionary);
                }
                pdfDictionary2.put(pdfName, new PdfString(str2));
                ? obj = new Object();
                obj.HISPj7KHQ7 = pRIndirectReference2;
                this.fields.add(obj);
                this.fieldByName.put(str2, obj);
            }
        }
    }

    public PdfDictionary mergeAttrib(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2) {
        PdfDictionary pdfDictionary3 = new PdfDictionary();
        if (pdfDictionary != null) {
            pdfDictionary3.putAll(pdfDictionary);
        }
        for (PdfName next : pdfDictionary2.getKeys()) {
            if (next.equals(PdfName.DR) || next.equals(PdfName.DA) || next.equals(PdfName.Q) || next.equals(PdfName.FF) || next.equals(PdfName.DV) || next.equals(PdfName.V) || next.equals(PdfName.FT) || next.equals(PdfName.NM) || next.equals(PdfName.F)) {
                pdfDictionary3.put(next, pdfDictionary2.get(next));
            }
        }
        return pdfDictionary3;
    }

    public void pushAttrib(PdfDictionary pdfDictionary) {
        this.stack.add(mergeAttrib(!this.stack.isEmpty() ? (PdfDictionary) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.stack) : null, pdfDictionary));
    }

    public void readAcroForm(PdfDictionary pdfDictionary) {
        if (pdfDictionary != null) {
            this.hashMap = pdfDictionary.hashMap;
            pushAttrib(pdfDictionary);
            PdfArray pdfArray = (PdfArray) o000000O.OooO0oO(pdfDictionary.get(PdfName.FIELDS));
            if (pdfArray != null) {
                iterateFields(pdfArray, (PRIndirectReference) null, (String) null);
            }
        }
    }

    public int size() {
        return this.fields.size();
    }
}
