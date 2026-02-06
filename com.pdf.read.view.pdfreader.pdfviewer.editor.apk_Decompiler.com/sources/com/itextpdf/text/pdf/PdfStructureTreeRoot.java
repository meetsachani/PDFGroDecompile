package com.itextpdf.text.pdf;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0ooO0OO.o00O0O;
import oOOO0O0O.o0ooOO0O.C6799Wja3o2vx62;

public class PdfStructureTreeRoot extends PdfDictionary implements C6799Wja3o2vx62 {
    private PdfDictionary classMap = null;
    protected HashMap<PdfName, PdfObject> classes = null;
    private HashMap<String, PdfObject> idTreeMap;
    private HashMap<Integer, PdfIndirectReference> numTree = null;
    private HashMap<Integer, PdfObject> parentTree = new HashMap<>();
    private PdfIndirectReference reference;
    private SJowARcXwM writer;

    public PdfStructureTreeRoot(SJowARcXwM sJowARcXwM) {
        super(PdfName.STRUCTTREEROOT);
        this.writer = sJowARcXwM;
        this.reference = sJowARcXwM.o0000Oo.BsUTWEAMAI();
    }

    private void createNumTree() throws IOException {
        if (this.numTree == null) {
            this.numTree = new HashMap<>();
            for (Integer next : this.parentTree.keySet()) {
                PdfObject pdfObject = this.parentTree.get(next);
                if (pdfObject.isArray()) {
                    this.numTree.put(next, this.writer.OooO((PdfArray) pdfObject).HISPj7KHQ7());
                } else if (pdfObject instanceof PdfIndirectReference) {
                    this.numTree.put(next, (PdfIndirectReference) pdfObject);
                }
            }
        }
    }

    public void buildTree() throws IOException {
        PdfDictionary pdfDictionary;
        PdfDictionary pdfDictionary2;
        createNumTree();
        HashMap<Integer, PdfIndirectReference> hashMap = this.numTree;
        SJowARcXwM sJowARcXwM = this.writer;
        if (hashMap.isEmpty()) {
            pdfDictionary = null;
        } else {
            Integer[] numArr = (Integer[]) hashMap.keySet().toArray(new Integer[hashMap.size()]);
            Arrays.sort(numArr);
            int i = 64;
            if (numArr.length <= 64) {
                pdfDictionary2 = new PdfDictionary();
                PdfArray pdfArray = new PdfArray();
                for (int i2 = 0; i2 < numArr.length; i2++) {
                    pdfArray.add((PdfObject) new PdfNumber(numArr[i2].intValue()));
                    pdfArray.add((PdfObject) hashMap.get(numArr[i2]));
                }
                pdfDictionary2.put(PdfName.NUMS, pdfArray);
            } else {
                int length = (numArr.length + 63) / 64;
                PdfIndirectReference[] pdfIndirectReferenceArr = new PdfIndirectReference[length];
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 * 64;
                    int min = Math.min(i4 + 64, numArr.length);
                    PdfDictionary pdfDictionary3 = new PdfDictionary();
                    PdfArray pdfArray2 = new PdfArray();
                    pdfArray2.add((PdfObject) new PdfNumber(numArr[i4].intValue()));
                    pdfArray2.add((PdfObject) new PdfNumber(numArr[min - 1].intValue()));
                    pdfDictionary3.put(PdfName.LIMITS, pdfArray2);
                    PdfArray pdfArray3 = new PdfArray();
                    while (i4 < min) {
                        pdfArray3.add((PdfObject) new PdfNumber(numArr[i4].intValue()));
                        pdfArray3.add((PdfObject) hashMap.get(numArr[i4]));
                        i4++;
                    }
                    pdfDictionary3.put(PdfName.NUMS, pdfArray3);
                    pdfIndirectReferenceArr[i3] = sJowARcXwM.OooO(pdfDictionary3).HISPj7KHQ7();
                }
                int i5 = 64;
                while (length > i) {
                    i5 *= i;
                    int length2 = ((numArr.length + i5) - 1) / i5;
                    int i6 = 0;
                    while (i6 < length2) {
                        int i7 = i6 * 64;
                        int min2 = Math.min(i7 + 64, length);
                        PdfDictionary pdfDictionary4 = new PdfDictionary();
                        PdfArray pdfArray4 = new PdfArray();
                        pdfArray4.add((PdfObject) new PdfNumber(numArr[i6 * i5].intValue()));
                        int i8 = i6 + 1;
                        pdfArray4.add((PdfObject) new PdfNumber(numArr[Math.min(i8 * i5, numArr.length) - 1].intValue()));
                        pdfDictionary4.put(PdfName.LIMITS, pdfArray4);
                        PdfArray pdfArray5 = new PdfArray();
                        while (i7 < min2) {
                            pdfArray5.add((PdfObject) pdfIndirectReferenceArr[i7]);
                            i7++;
                        }
                        pdfDictionary4.put(PdfName.KIDS, pdfArray5);
                        pdfIndirectReferenceArr[i6] = sJowARcXwM.OooO(pdfDictionary4).HISPj7KHQ7();
                        i6 = i8;
                        i = 64;
                    }
                    length = length2;
                }
                PdfArray pdfArray6 = new PdfArray();
                for (int i9 = 0; i9 < length; i9++) {
                    pdfArray6.add((PdfObject) pdfIndirectReferenceArr[i9]);
                }
                pdfDictionary2 = new PdfDictionary();
                pdfDictionary2.put(PdfName.KIDS, pdfArray6);
            }
            pdfDictionary = pdfDictionary2;
        }
        if (pdfDictionary != null) {
            put(PdfName.PARENTTREE, this.writer.OooO(pdfDictionary).HISPj7KHQ7());
        }
        if (this.classMap != null && !this.classes.isEmpty()) {
            for (Map.Entry next : this.classes.entrySet()) {
                PdfObject pdfObject = (PdfObject) next.getValue();
                if (pdfObject.isDictionary()) {
                    this.classMap.put((PdfName) next.getKey(), this.writer.OooO(pdfObject).HISPj7KHQ7());
                } else if (pdfObject.isArray()) {
                    PdfArray pdfArray7 = new PdfArray();
                    PdfArray pdfArray8 = (PdfArray) pdfObject;
                    for (int i10 = 0; i10 < pdfArray8.size(); i10++) {
                        if (pdfArray8.getPdfObject(i10).isDictionary()) {
                            pdfArray7.add((PdfObject) this.writer.OooO(pdfArray8.getAsDict(i10)).HISPj7KHQ7());
                        }
                    }
                    this.classMap.put((PdfName) next.getKey(), pdfArray7);
                }
            }
            put(PdfName.CLASSMAP, this.writer.OooO(this.classMap).HISPj7KHQ7());
        }
        HashMap<String, PdfObject> hashMap2 = this.idTreeMap;
        if (hashMap2 != null && !hashMap2.isEmpty()) {
            put(PdfName.IDTREE, o00O0O.Wja3o2vx62(this.idTreeMap, this.writer));
        }
        this.writer.OooOO0(this, this.reference);
    }

    public PdfObject getAttribute(PdfName pdfName) {
        PdfDictionary asDict = getAsDict(PdfName.A);
        if (asDict == null || !asDict.contains(pdfName)) {
            return null;
        }
        return asDict.get(pdfName);
    }

    public PdfObject getMappedClass(PdfName pdfName) {
        HashMap<PdfName, PdfObject> hashMap = this.classes;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(pdfName);
    }

    public HashMap<Integer, PdfIndirectReference> getNumTree() throws IOException {
        if (this.numTree == null) {
            createNumTree();
        }
        return this.numTree;
    }

    public PdfIndirectReference getReference() {
        return this.reference;
    }

    public SJowARcXwM getWriter() {
        return this.writer;
    }

    public void mapClass(PdfName pdfName, PdfObject pdfObject) {
        if (this.classMap == null) {
            this.classMap = new PdfDictionary();
            this.classes = new HashMap<>();
        }
        this.classes.put(pdfName, pdfObject);
    }

    public void mapRole(PdfName pdfName, PdfName pdfName2) {
        PdfName pdfName3 = PdfName.ROLEMAP;
        PdfDictionary pdfDictionary = (PdfDictionary) get(pdfName3);
        if (pdfDictionary == null) {
            pdfDictionary = new PdfDictionary();
            put(pdfName3, pdfDictionary);
        }
        pdfDictionary.put(pdfName, pdfName2);
    }

    public void putIDTree(String str, PdfObject pdfObject) {
        if (this.idTreeMap == null) {
            this.idTreeMap = new HashMap<>();
        }
        this.idTreeMap.put(str, pdfObject);
    }

    public void setAnnotationMark(int i, PdfIndirectReference pdfIndirectReference) {
        this.parentTree.put(Integer.valueOf(i), pdfIndirectReference);
    }

    public void setAttribute(PdfName pdfName, PdfObject pdfObject) {
        PdfName pdfName2 = PdfName.A;
        PdfDictionary asDict = getAsDict(pdfName2);
        if (asDict == null) {
            asDict = new PdfDictionary();
            put(pdfName2, asDict);
        }
        asDict.put(pdfName, pdfObject);
    }

    public void setPageMark(int i, PdfIndirectReference pdfIndirectReference) {
        Integer valueOf = Integer.valueOf(i);
        PdfArray pdfArray = (PdfArray) this.parentTree.get(valueOf);
        if (pdfArray == null) {
            pdfArray = new PdfArray();
            this.parentTree.put(valueOf, pdfArray);
        }
        pdfArray.add((PdfObject) pdfIndirectReference);
    }
}
