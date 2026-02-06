package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import oOOO0O0O.o0oo0ooo.C6635BsUTWEAMAI;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooO0O.C6688HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6689Wja3o2vx62;
import oOOO0O0O.o0ooO0O.C6690eyd3OXAZgV;
import oOOO0O0O.o0ooO0OO.C6743OoooOo0;
import oOOO0O0O.o0ooO0OO.C6754Ooooooo;
import oOOO0O0O.o0ooO0OO.C6761o000000o;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.o000000;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o00000OO;
import oOOO0O0O.o0ooO0OO.o0000O00;
import oOOO0O0O.o0ooO0OO.o0000Ooo;
import oOOO0O0O.o0ooO0OO.o0OoOo0;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class BsUTWEAMAI extends SJowARcXwM {
    private static final C6687DxDJysLV5r LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
    private static final PdfName annotId;
    private static int annotIdCnt = 0;
    private static final PdfName iTextTag = new PdfName("_iTextTag_");
    public static final C6690eyd3OXAZgV o000o0o0 = C6689Wja3o2vx62.HISPj7KHQ7();
    private static final Integer zero = 0;
    private PdfIndirectReference acroForm;
    private ArrayList<String> calculationOrder;
    private ArrayList<Object> calculationOrderRefs;
    private int currentStructArrayNumber = 0;
    private HashMap<String, Object> fieldTree;
    private boolean hasSignature;
    private boolean mergeFieldsInternalCall = false;
    private HashMap<Integer, o0OoOo0> mergedMap;
    private HashSet<Object> mergedRadioButtons = new HashSet<>();
    private HashSet<o0OoOo0> mergedSet;
    private HashMap<Object, PdfString> mergedTextFields = new HashMap<>();
    private boolean needAppearances = false;
    public HashMap o000o00;
    public final HashMap o000o00O;
    public final HashMap o000o00o;
    public PRIndirectReference o000o0O;
    public o000000O o000o0O0;
    public LinkedHashMap o000o0OO;
    public final ArrayList o000o0Oo;
    public final HashSet oooo00o;
    private HashSet<o000000O> readersWithImportedStructureTreeRootKids = new HashSet<>();
    private PdfDictionary resources;
    private boolean rotateContents = true;
    private o00000OO structTreeController;
    private HashMap<PdfArray, ArrayList<Integer>> tabOrder;
    private HashMap<o0000O00, o0OoOo0> unmergedIndirectRefsMap;
    private HashMap<Integer, o0OoOo0> unmergedMap;

    static {
        PdfName pdfName = new PdfName("iTextAnnotId");
        annotId = pdfName;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        hashSet.add(PdfName.SUBTYPE);
        hashSet.add(PdfName.CONTENTS);
        hashSet.add(PdfName.RECT);
        hashSet.add(PdfName.NM);
        hashSet.add(PdfName.M);
        hashSet.add(PdfName.F);
        hashSet.add(PdfName.BS);
        hashSet.add(PdfName.BORDER);
        hashSet.add(PdfName.AP);
        hashSet.add(PdfName.AS);
        hashSet.add(PdfName.C);
        hashSet.add(PdfName.A);
        hashSet.add(PdfName.STRUCTPARENT);
        hashSet.add(PdfName.OC);
        hashSet.add(PdfName.H);
        hashSet.add(PdfName.MK);
        hashSet.add(PdfName.DA);
        hashSet.add(PdfName.Q);
        hashSet.add(PdfName.P);
        hashSet.add(PdfName.TYPE);
        hashSet.add(pdfName);
        hashSet2.add(PdfName.AA);
        hashSet2.add(PdfName.FT);
        hashSet2.add(PdfName.TU);
        hashSet2.add(PdfName.TM);
        hashSet2.add(PdfName.FF);
        hashSet2.add(PdfName.V);
        hashSet2.add(PdfName.DV);
        hashSet2.add(PdfName.DS);
        hashSet2.add(PdfName.RV);
        hashSet2.add(PdfName.OPT);
        hashSet2.add(PdfName.MAXLEN);
        hashSet2.add(PdfName.TI);
        hashSet2.add(PdfName.I);
        hashSet2.add(PdfName.LOCK);
        hashSet2.add(PdfName.SV);
    }

    public BsUTWEAMAI(C6635BsUTWEAMAI bsUTWEAMAI, FileOutputStream fileOutputStream) {
        super(new R7N8DF4OVS(), fileOutputStream);
        R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        bsUTWEAMAI.o0000OO0.add(r7n8df4ovs);
        if (r7n8df4ovs instanceof C6798HISPj7KHQ7) {
            r7n8df4ovs.o0000o0o = bsUTWEAMAI.o0000o0o;
            r7n8df4ovs.o0000oO0 = bsUTWEAMAI.o0000oO0;
            HashMap hashMap = bsUTWEAMAI.o0000o;
            if (hashMap != null) {
                for (PdfName pdfName : hashMap.keySet()) {
                    r7n8df4ovs.setAccessibleAttribute(pdfName, (PdfObject) bsUTWEAMAI.o0000o.get(pdfName));
                }
            }
        }
        this.o0000OOO.OooO00o(this);
        this.o000o00O = new HashMap();
        this.o000o00o = new HashMap();
        this.oooo00o = new HashSet();
        this.o000o0OO = new LinkedHashMap();
        this.o000o0Oo = new ArrayList();
        new ArrayList();
    }

    public static boolean Oooo0o0(PdfDictionary pdfDictionary, HashSet hashSet) {
        PdfObject pdfObject = pdfDictionary.get(PdfName.PG);
        return pdfObject != null && !hashSet.contains(new o0000O00((PdfIndirectReference) pdfObject));
    }

    public static void o000oOoO(PdfArray pdfArray, HashSet hashSet) {
        int i = 0;
        while (i < pdfArray.size()) {
            PdfObject pdfObject = pdfArray.getPdfObject(i);
            if ((pdfObject.type() == 0 && !hashSet.contains(new o0000O00((PdfIndirectReference) pdfObject))) || (pdfObject.isDictionary() && Oooo0o0((PdfDictionary) pdfObject, hashSet))) {
                pdfArray.remove(i);
                i--;
            }
            i++;
        }
    }

    public final o0OoOo0 OooOO0(PdfObject pdfObject, PdfIndirectReference pdfIndirectReference) {
        return OooOO0O(pdfObject, pdfIndirectReference, false);
    }

    public final o0OoOo0 OooOO0O(PdfObject pdfObject, PdfIndirectReference pdfIndirectReference, boolean z) {
        if (z) {
            OoooOOO(pdfObject);
        }
        if (!this.o000O0oo || this.o000o0OO == null || (!pdfObject.isArray() && !pdfObject.isDictionary() && !pdfObject.isStream() && !pdfObject.isNull())) {
            return super.OooOO0(pdfObject, pdfIndirectReference);
        }
        o0000O00 o0000o00 = new o0000O00(pdfIndirectReference);
        o0OoOo0 o0oooo0 = (o0OoOo0) this.o000o0OO.get(o0000o00);
        if (o0oooo0 != null) {
            return o0oooo0;
        }
        o0OoOo0 o0oooo02 = new o0OoOo0(pdfIndirectReference.getNumber(), pdfIndirectReference.getGeneration(), pdfObject, this);
        this.o000o0OO.put(o0000o00, o0oooo02);
        return o0oooo02;
    }

    public final void OooOOO(o0OoOo0 o0oooo0) {
        if (this.o000O0oo && this.o000o0OO != null) {
            this.o000o0Oo.add(o0oooo0);
            o0000O00 o0000o00 = new o0000O00(o0oooo0.HISPj7KHQ7, o0oooo0.Wja3o2vx62);
            if (!this.o000o0OO.containsKey(o0000o00)) {
                this.o000o0OO.put(o0000o00, o0oooo0);
            }
        }
    }

    public final void OooOOoo() {
    }

    public final PdfDictionary OooOo0(PdfIndirectReference pdfIndirectReference) {
        try {
            PdfDocument$PdfCatalog OooO0oo = this.o0000OOO.OooO0oo(pdfIndirectReference);
            OooOOO0(OooO0oo);
            return OooO0oo;
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    public final void OooOo00() {
        try {
            OoooO0O();
        } catch (ClassCastException unused) {
        } catch (Throwable th) {
            OoooO();
            throw th;
        }
        OoooO();
    }

    public final C6688HISPj7KHQ7 OooOo0o() {
        return o000o0o0;
    }

    public final void Oooo(PdfArray pdfArray, ArrayList arrayList, HashSet hashSet, HashSet hashSet2) {
        Iterator<PdfObject> it2 = pdfArray.iterator();
        while (it2.hasNext()) {
            PdfObject next = it2.next();
            int type = next.type();
            if (type == 0) {
                OoooO0((PdfIndirectReference) next, arrayList, hashSet);
            } else if (type == 5) {
                Oooo((PdfArray) next, arrayList, hashSet, hashSet2);
            } else if (type == 6 || type == 7) {
                OoooO00((PdfDictionary) next, arrayList, hashSet, hashSet2);
            }
        }
    }

    public final void Oooo0OO(C6754Ooooooo ooooooo) {
        int i = ooooooo.o000Ooo;
        C6761o000000o o000000o = ooooooo.o000O0o;
        this.o000Oo0 = o000000o;
        o000000O o000000o2 = o000000o.Wja3o2vx62;
        this.o000o0O0 = o000000o2;
        HashMap hashMap = this.o000o00O;
        HashMap hashMap2 = (HashMap) hashMap.get(o000000o2);
        this.o000o00 = hashMap2;
        if (hashMap2 == null) {
            HashMap hashMap3 = new HashMap();
            this.o000o00 = hashMap3;
            hashMap.put(o000000o2, hashMap3);
        }
        PdfDictionary OooO0OO = this.o000o0O0.OooO0OO(i);
        PRIndirectReference HISPj7KHQ7 = this.o000o0O0.OyIbF7L6XB.HISPj7KHQ7(i);
        this.o000o0O0.OyIbF7L6XB.BsUTWEAMAI(i);
        o0000O00 o0000o00 = new o0000O00(HISPj7KHQ7);
        C6743OoooOo0 ooooOo0 = (C6743OoooOo0) this.o000o00.get(o0000o00);
        if (ooooOo0 != null && !ooooOo0.Wja3o2vx62) {
            this.o0000o0.add(ooooOo0.HISPj7KHQ7);
            ooooOo0.Wja3o2vx62 = true;
        }
        PdfIndirectReference OooOoo0 = OooOoo0(this.o0000o0O);
        if (ooooOo0 == null) {
            ooooOo0 = new C6743OoooOo0(OooOoo0);
            this.o000o00.put(o0000o00, ooooOo0);
        }
        ooooOo0.Wja3o2vx62 = true;
        if (this.o000O0oo) {
            this.o000o0O = (PRIndirectReference) this.o000o0O0.SJowARcXwM.get(PdfName.STRUCTTREEROOT);
        }
        this.o0000OoO.HISPj7KHQ7(Oooo0o(OooO0OO));
        ooooooo.o000O0O = false;
        int i2 = this.o0000o0O + 1;
        this.o0000o0O = i2;
        this.o0000OOO.DxDJysLV5r(i2);
        this.o000o0O = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x001d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.itextpdf.text.pdf.PdfDictionary Oooo0o(com.itextpdf.text.pdf.PdfDictionary r11) {
        /*
            r10 = this;
            com.itextpdf.text.pdf.PdfDictionary r0 = new com.itextpdf.text.pdf.PdfDictionary
            int r1 = r11.size()
            r0.<init>((int) r1)
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.TYPE
            com.itextpdf.text.pdf.PdfObject r1 = r11.get(r1)
            com.itextpdf.text.pdf.PdfObject r1 = oOOO0O0O.o0ooO0OO.o000000O.OooO0oO(r1)
            java.util.HashMap r2 = r10.o000o00o
            java.util.Set r3 = r11.getKeys()
            java.util.Iterator r3 = r3.iterator()
        L_0x001d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0081
            java.lang.Object r4 = r3.next()
            com.itextpdf.text.pdf.PdfName r4 = (com.itextpdf.text.pdf.PdfName) r4
            com.itextpdf.text.pdf.PdfObject r5 = r11.get(r4)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.PAGE
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0052
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.B
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x001d
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.PARENT
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x001d
            r2.put(r5, r11)
            com.itextpdf.text.pdf.PdfObject r5 = r10.Oooo0oo(r5)
            if (r5 == 0) goto L_0x001d
            r0.put(r4, r5)
            goto L_0x001d
        L_0x0052:
            boolean r6 = r10.o000O0oo
            if (r6 == 0) goto L_0x0077
            boolean r6 = r5.isIndirect()
            if (r6 == 0) goto L_0x0077
            r6 = r5
            com.itextpdf.text.pdf.PRIndirectReference r6 = (com.itextpdf.text.pdf.PRIndirectReference) r6
            com.itextpdf.text.pdf.PRIndirectReference r7 = r10.o000o0O
            if (r7 != 0) goto L_0x0064
            goto L_0x0077
        L_0x0064:
            int r8 = r6.number
            int r9 = r7.number
            if (r8 != r9) goto L_0x0077
            int r6 = r6.generation
            int r7 = r7.generation
            if (r6 != r7) goto L_0x0077
            com.itextpdf.text.pdf.PdfStructureTreeRoot r5 = r10.o000OO00
            com.itextpdf.text.pdf.PdfIndirectReference r5 = r5.getReference()
            goto L_0x007b
        L_0x0077:
            com.itextpdf.text.pdf.PdfObject r5 = r10.Oooo0oo(r5)
        L_0x007b:
            if (r5 == 0) goto L_0x001d
            r0.put(r4, r5)
            goto L_0x001d
        L_0x0081:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.BsUTWEAMAI.Oooo0o(com.itextpdf.text.pdf.PdfDictionary):com.itextpdf.text.pdf.PdfDictionary");
    }

    public final PdfIndirectReference Oooo0oO(PRIndirectReference pRIndirectReference) {
        PdfIndirectReference pdfIndirectReference;
        PdfObject OooO0oO;
        o0000O00 o0000o00 = new o0000O00(pRIndirectReference);
        C6743OoooOo0 ooooOo0 = (C6743OoooOo0) this.o000o00.get(o0000o00);
        PdfObject OooO0oO2 = o000000O.OooO0oO(pRIndirectReference);
        if (ooooOo0 != null) {
            boolean z = ooooOo0.Wja3o2vx62;
            pdfIndirectReference = ooooOo0.HISPj7KHQ7;
            if (z) {
                return pdfIndirectReference;
            }
        } else {
            pdfIndirectReference = this.o0000Oo.BsUTWEAMAI();
            ooooOo0 = new C6743OoooOo0(pdfIndirectReference);
            this.o000o00.put(o0000o00, ooooOo0);
        }
        if (!(OooO0oO2 == null || !OooO0oO2.isDictionary() || (OooO0oO = o000000O.OooO0oO(((PdfDictionary) OooO0oO2).get(PdfName.TYPE))) == null)) {
            if (PdfName.PAGE.equals(OooO0oO)) {
                return pdfIndirectReference;
            }
            if (PdfName.CATALOG.equals(OooO0oO)) {
                C6687DxDJysLV5r dxDJysLV5r = LOGGER;
                C6665HISPj7KHQ7.Wja3o2vx62("make.copy.of.catalog.dictionary.is.forbidden", new Object[0]);
                dxDJysLV5r.getClass();
                return null;
            }
        }
        ooooOo0.Wja3o2vx62 = true;
        if (OooO0oO2 != null) {
            this.o000o00o.put(OooO0oO2, pRIndirectReference);
        }
        PdfObject Oooo0oo = Oooo0oo(OooO0oO2);
        if (this.oooo00o.contains(OooO0oO2)) {
            ooooOo0.Wja3o2vx62 = false;
        }
        if (Oooo0oo != null) {
            OooOO0O(Oooo0oo, pdfIndirectReference, false);
            return pdfIndirectReference;
        }
        this.o000o00.remove(o0000o00);
        return null;
    }

    public final PdfObject Oooo0oo(PdfObject pdfObject) {
        if (pdfObject == null) {
            return PdfNull.PDFNULL;
        }
        int i = pdfObject.type;
        HashMap hashMap = this.o000o00o;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 8:
                return pdfObject;
            case 5:
                PdfArray pdfArray = (PdfArray) pdfObject;
                PdfArray pdfArray2 = new PdfArray(pdfArray.size());
                ListIterator<PdfObject> listIterator = pdfArray.listIterator();
                while (listIterator.hasNext()) {
                    PdfObject next = listIterator.next();
                    hashMap.put(next, pdfArray);
                    PdfObject Oooo0oo = Oooo0oo(next);
                    if (Oooo0oo != null) {
                        pdfArray2.add(Oooo0oo);
                    }
                }
                return pdfArray2;
            case 6:
                return Oooo0o((PdfDictionary) pdfObject);
            case 7:
                PRStream pRStream = (PRStream) pdfObject;
                PRStream pRStream2 = new PRStream(pRStream, (PdfDictionary) null);
                for (PdfName next2 : pRStream.getKeys()) {
                    PdfObject pdfObject2 = pRStream.get(next2);
                    hashMap.put(pdfObject2, pRStream);
                    PdfObject Oooo0oo2 = Oooo0oo(pdfObject2);
                    if (Oooo0oo2 != null) {
                        pRStream2.put(next2, Oooo0oo2);
                    }
                }
                return pRStream2;
            case 10:
                return Oooo0oO((PRIndirectReference) pdfObject);
            default:
                if (i < 0) {
                    String pdfObject3 = ((PdfLiteral) pdfObject).toString();
                    return (pdfObject3.equals("true") || pdfObject3.equals(PdfBoolean.FALSE)) ? new PdfBoolean(pdfObject3) : new PdfLiteral(pdfObject3);
                }
                PrintStream printStream = System.out;
                printStream.println("CANNOT COPY type " + pdfObject.type);
                return null;
        }
    }

    public final void OoooO() {
        Iterator it2 = this.o000o0Oo.iterator();
        while (it2.hasNext()) {
            o0OoOo0 o0oooo0 = (o0OoOo0) it2.next();
            this.o000o0OO.remove(new o0000O00(o0oooo0.HISPj7KHQ7, o0oooo0.Wja3o2vx62));
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.o000o0OO.entrySet()) {
            if (entry.getValue() != null) {
                o0OoOo0 o0oooo02 = (o0OoOo0) entry.getValue();
                this.o0000Oo.HISPj7KHQ7(o0oooo02.eyd3OXAZgV, o0oooo02.HISPj7KHQ7, o0oooo02.Wja3o2vx62, true);
            } else {
                hashSet.add(entry.getKey());
            }
        }
        Iterator it3 = new ArrayList(this.o0000Oo.HISPj7KHQ7).iterator();
        while (it3.hasNext()) {
            o0000Ooo o0000ooo = (o0000Ooo) it3.next();
            if (hashSet.contains(new o0000O00(o0000ooo.HISPj7KHQ7(), 0))) {
                this.o0000Oo.HISPj7KHQ7.remove(o0000ooo);
            }
        }
        this.o000o0OO = null;
    }

    public final void OoooO0(PdfIndirectReference pdfIndirectReference, ArrayList arrayList, HashSet hashSet) {
        o0000O00 o0000o00 = new o0000O00(pdfIndirectReference);
        o0OoOo0 o0oooo0 = (o0OoOo0) this.o000o0OO.get(o0000o00);
        if (o0oooo0 != null) {
            PdfObject pdfObject = o0oooo0.eyd3OXAZgV;
            if (pdfObject.isDictionary() && Oooo0o0((PdfDictionary) pdfObject, hashSet)) {
                return;
            }
        }
        if (!hashSet.contains(o0000o00)) {
            hashSet.add(o0000o00);
            arrayList.add(pdfIndirectReference);
        }
    }

    public final void OoooO00(PdfDictionary pdfDictionary, ArrayList arrayList, HashSet hashSet, HashSet hashSet2) {
        if (!Oooo0o0(pdfDictionary, hashSet)) {
            for (PdfName next : pdfDictionary.getKeys()) {
                PdfObject pdfObject = pdfDictionary.get(next);
                if (!next.equals(PdfName.P)) {
                    if (!next.equals(PdfName.C)) {
                        int type = pdfObject.type();
                        if (type == 0) {
                            OoooO0((PdfIndirectReference) pdfObject, arrayList, hashSet);
                        } else if (type == 5) {
                            Oooo((PdfArray) pdfObject, arrayList, hashSet, hashSet2);
                        } else if (type == 6 || type == 7) {
                            OoooO00((PdfDictionary) pdfObject, arrayList, hashSet, hashSet2);
                        }
                    } else if (pdfObject.isArray()) {
                        Iterator<PdfObject> it2 = ((PdfArray) pdfObject).iterator();
                        while (it2.hasNext()) {
                            PdfObject next2 = it2.next();
                            if (next2.isName()) {
                                hashSet2.add((PdfName) next2);
                            }
                        }
                    } else if (pdfObject.isName()) {
                        hashSet2.add((PdfName) pdfObject);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: com.itextpdf.text.pdf.PdfIndirectReference} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x007f, code lost:
        if (com.itextpdf.text.pdf.PdfName.OBJR.equals(r12.getAsName(com.itextpdf.text.pdf.PdfName.TYPE)) != false) goto L_0x0081;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OoooO0O() {
        /*
            r15 = this;
            com.itextpdf.text.pdf.PdfStructureTreeRoot r0 = r15.o000OO00
            java.util.HashMap r0 = r0.getNumTree()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = r15.o0000o0
            java.util.Iterator r4 = r3.iterator()
        L_0x0016:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x002e
            java.lang.Object r5 = r4.next()
            com.itextpdf.text.pdf.PdfIndirectReference r5 = (com.itextpdf.text.pdf.PdfIndirectReference) r5
            r2.add(r5)
            oOOO0O0O.o0ooO0OO.o0000O00 r6 = new oOOO0O0O.o0ooO0OO.o0000O00
            r6.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r5)
            r1.add(r6)
            goto L_0x0016
        L_0x002e:
            int r4 = r0.size()
            int r4 = r4 + -1
            r5 = 0
            r6 = r5
        L_0x0036:
            r7 = 0
            if (r4 < 0) goto L_0x0153
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            java.lang.Object r8 = r0.get(r8)
            com.itextpdf.text.pdf.PdfIndirectReference r8 = (com.itextpdf.text.pdf.PdfIndirectReference) r8
            if (r8 != 0) goto L_0x0047
            goto L_0x014f
        L_0x0047:
            oOOO0O0O.o0ooO0OO.o0000O00 r9 = new oOOO0O0O.o0ooO0OO.o0000O00
            r9.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r8)
            java.util.LinkedHashMap r10 = r15.o000o0OO
            java.lang.Object r10 = r10.get(r9)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r10 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r10
            com.itextpdf.text.pdf.PdfObject r10 = r10.eyd3OXAZgV
            boolean r11 = r10.isDictionary()
            if (r11 == 0) goto L_0x00c8
            com.itextpdf.text.pdf.PdfDictionary r10 = (com.itextpdf.text.pdf.PdfDictionary) r10
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.PG
            com.itextpdf.text.pdf.PdfObject r11 = r10.get(r11)
            boolean r11 = r3.contains(r11)
            if (r11 == 0) goto L_0x006b
            goto L_0x00b7
        L_0x006b:
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.K
            com.itextpdf.text.pdf.PdfDictionary r12 = r10.getAsDict(r11)
            if (r12 == 0) goto L_0x0083
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.OBJR
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.TYPE
            com.itextpdf.text.pdf.PdfName r11 = r12.getAsName(r11)
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00a9
        L_0x0081:
            r7 = r12
            goto L_0x00a9
        L_0x0083:
            com.itextpdf.text.pdf.PdfArray r10 = r10.getAsArray(r11)
            if (r10 != 0) goto L_0x008a
            goto L_0x00a9
        L_0x008a:
            r11 = r5
        L_0x008b:
            int r12 = r10.size()
            if (r11 >= r12) goto L_0x00a9
            com.itextpdf.text.pdf.PdfDictionary r12 = r10.getAsDict(r11)
            if (r12 == 0) goto L_0x00a6
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.OBJR
            com.itextpdf.text.pdf.PdfName r14 = com.itextpdf.text.pdf.PdfName.TYPE
            com.itextpdf.text.pdf.PdfName r14 = r12.getAsName(r14)
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x00a6
            goto L_0x0081
        L_0x00a6:
            int r11 = r11 + 1
            goto L_0x008b
        L_0x00a9:
            if (r7 == 0) goto L_0x00bf
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.PG
            com.itextpdf.text.pdf.PdfObject r7 = r7.get(r10)
            boolean r7 = r3.contains(r7)
            if (r7 == 0) goto L_0x00bf
        L_0x00b7:
            r1.add(r9)
            r2.add(r8)
            goto L_0x014f
        L_0x00bf:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r0.remove(r7)
            goto L_0x014f
        L_0x00c8:
            boolean r11 = r10.isArray()
            if (r11 == 0) goto L_0x014f
            r1.add(r9)
            r2.add(r8)
            com.itextpdf.text.pdf.PdfArray r10 = (com.itextpdf.text.pdf.PdfArray) r10
            int r8 = r6 + 1
            java.lang.Object r6 = r3.get(r6)
            com.itextpdf.text.pdf.PdfIndirectReference r6 = (com.itextpdf.text.pdf.PdfIndirectReference) r6
            r2.add(r6)
            oOOO0O0O.o0ooO0OO.o0000O00 r9 = new oOOO0O0O.o0ooO0OO.o0000O00
            r9.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r6)
            r1.add(r9)
            r9 = r5
        L_0x00ea:
            int r11 = r10.size()
            if (r9 >= r11) goto L_0x014e
            com.itextpdf.text.pdf.PdfObject r11 = r10.getDirectObject(r9)
            com.itextpdf.text.pdf.PdfIndirectReference r11 = (com.itextpdf.text.pdf.PdfIndirectReference) r11
            boolean r12 = r11.equals(r7)
            if (r12 == 0) goto L_0x00fd
            goto L_0x014b
        L_0x00fd:
            oOOO0O0O.o0ooO0OO.o0000O00 r7 = new oOOO0O0O.o0ooO0OO.o0000O00
            r7.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r11)
            r1.add(r7)
            r2.add(r11)
            java.util.LinkedHashMap r12 = r15.o000o0OO
            java.lang.Object r7 = r12.get(r7)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r7 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r7
            com.itextpdf.text.pdf.PdfObject r12 = r7.eyd3OXAZgV
            boolean r12 = r12.isDictionary()
            if (r12 == 0) goto L_0x014a
            com.itextpdf.text.pdf.PdfObject r7 = r7.eyd3OXAZgV
            com.itextpdf.text.pdf.PdfDictionary r7 = (com.itextpdf.text.pdf.PdfDictionary) r7
            com.itextpdf.text.pdf.PdfName r12 = com.itextpdf.text.pdf.PdfName.PG
            com.itextpdf.text.pdf.PdfObject r13 = r7.get(r12)
            com.itextpdf.text.pdf.PdfIndirectReference r13 = (com.itextpdf.text.pdf.PdfIndirectReference) r13
            if (r13 == 0) goto L_0x014a
            boolean r14 = r3.contains(r13)
            if (r14 != 0) goto L_0x014a
            boolean r13 = r13.equals(r6)
            if (r13 != 0) goto L_0x014a
            r7.put(r12, r6)
            com.itextpdf.text.pdf.PdfName r12 = com.itextpdf.text.pdf.PdfName.K
            com.itextpdf.text.pdf.PdfArray r7 = r7.getAsArray(r12)
            if (r7 == 0) goto L_0x014a
            com.itextpdf.text.pdf.PdfObject r12 = r7.getDirectObject(r5)
            boolean r12 = r12.isNumber()
            if (r12 == 0) goto L_0x014a
            r7.remove(r5)
        L_0x014a:
            r7 = r11
        L_0x014b:
            int r9 = r9 + 1
            goto L_0x00ea
        L_0x014e:
            r6 = r8
        L_0x014f:
            int r4 = r4 + -1
            goto L_0x0036
        L_0x0153:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r3 = r5
        L_0x0159:
            int r4 = r2.size()
            if (r3 >= r4) goto L_0x019d
            oOOO0O0O.o0ooO0OO.o0000O00 r4 = new oOOO0O0O.o0ooO0OO.o0000O00
            java.lang.Object r6 = r2.get(r3)
            com.itextpdf.text.pdf.PdfIndirectReference r6 = (com.itextpdf.text.pdf.PdfIndirectReference) r6
            r4.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r6)
            java.util.LinkedHashMap r6 = r15.o000o0OO
            java.lang.Object r4 = r6.get(r4)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r4 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r4
            if (r4 == 0) goto L_0x019a
            com.itextpdf.text.pdf.PdfObject r4 = r4.eyd3OXAZgV
            if (r4 != 0) goto L_0x0179
            goto L_0x019a
        L_0x0179:
            int r6 = r4.type()
            if (r6 == 0) goto L_0x0195
            r8 = 5
            if (r6 == r8) goto L_0x018f
            r8 = 6
            if (r6 == r8) goto L_0x0189
            r8 = 7
            if (r6 == r8) goto L_0x0189
            goto L_0x019a
        L_0x0189:
            com.itextpdf.text.pdf.PdfDictionary r4 = (com.itextpdf.text.pdf.PdfDictionary) r4
            r15.OoooO00(r4, r2, r1, r0)
            goto L_0x019a
        L_0x018f:
            com.itextpdf.text.pdf.PdfArray r4 = (com.itextpdf.text.pdf.PdfArray) r4
            r15.Oooo(r4, r2, r1, r0)
            goto L_0x019a
        L_0x0195:
            com.itextpdf.text.pdf.PdfIndirectReference r4 = (com.itextpdf.text.pdf.PdfIndirectReference) r4
            r15.OoooO0(r4, r2, r1)
        L_0x019a:
            int r3 = r3 + 1
            goto L_0x0159
        L_0x019d:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            r4 = r5
        L_0x01a8:
            int r6 = r3.size()
            if (r4 >= r6) goto L_0x01ee
            java.util.LinkedHashMap r6 = r15.o000o0OO
            java.lang.Object r8 = r3.get(r4)
            java.lang.Object r6 = r6.get(r8)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r6 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r6
            if (r6 == 0) goto L_0x01eb
            com.itextpdf.text.pdf.PdfObject r6 = r6.eyd3OXAZgV
            boolean r8 = r6.isDictionary()
            if (r8 != 0) goto L_0x01c5
            goto L_0x01eb
        L_0x01c5:
            com.itextpdf.text.pdf.PdfDictionary r6 = (com.itextpdf.text.pdf.PdfDictionary) r6
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.P
            com.itextpdf.text.pdf.PdfObject r6 = r6.get(r8)
            if (r6 == 0) goto L_0x01eb
            int r8 = r6.type()
            if (r8 != 0) goto L_0x01eb
            oOOO0O0O.o0ooO0OO.o0000O00 r8 = new oOOO0O0O.o0ooO0OO.o0000O00
            com.itextpdf.text.pdf.PdfIndirectReference r6 = (com.itextpdf.text.pdf.PdfIndirectReference) r6
            r8.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r6)
            boolean r9 = r1.contains(r8)
            if (r9 != 0) goto L_0x01eb
            r1.add(r8)
            r3.add(r8)
            r2.add(r6)
        L_0x01eb:
            int r4 = r4 + 1
            goto L_0x01a8
        L_0x01ee:
            java.util.Iterator r2 = r2.iterator()
        L_0x01f2:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0288
            java.lang.Object r3 = r2.next()
            com.itextpdf.text.pdf.PdfIndirectReference r3 = (com.itextpdf.text.pdf.PdfIndirectReference) r3
            java.util.LinkedHashMap r4 = r15.o000o0OO
            oOOO0O0O.o0ooO0OO.o0000O00 r6 = new oOOO0O0O.o0ooO0OO.o0000O00
            r6.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r3)
            java.lang.Object r3 = r4.get(r6)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r3
            if (r3 == 0) goto L_0x01f2
            com.itextpdf.text.pdf.PdfObject r3 = r3.eyd3OXAZgV
            boolean r4 = r3.isDictionary()
            if (r4 != 0) goto L_0x0216
            goto L_0x01f2
        L_0x0216:
            com.itextpdf.text.pdf.PdfDictionary r3 = (com.itextpdf.text.pdf.PdfDictionary) r3
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.PG
            com.itextpdf.text.pdf.PdfObject r4 = r3.get(r4)
            if (r4 == 0) goto L_0x01f2
            oOOO0O0O.o0ooO0OO.o0000O00 r6 = new oOOO0O0O.o0ooO0OO.o0000O00
            com.itextpdf.text.pdf.PdfIndirectReference r4 = (com.itextpdf.text.pdf.PdfIndirectReference) r4
            r6.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r4)
            boolean r4 = r1.contains(r6)
            if (r4 == 0) goto L_0x022e
            goto L_0x01f2
        L_0x022e:
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.K
            com.itextpdf.text.pdf.PdfArray r4 = r3.getAsArray(r4)
            if (r4 != 0) goto L_0x0237
            goto L_0x01f2
        L_0x0237:
            r6 = r5
        L_0x0238:
            int r8 = r4.size()
            if (r6 >= r8) goto L_0x01f2
            com.itextpdf.text.pdf.PdfObject r8 = r4.getPdfObject(r6)
            int r9 = r8.type()
            if (r9 == 0) goto L_0x024f
            int r8 = r6 + -1
            r4.remove(r6)
            r6 = r8
            goto L_0x0285
        L_0x024f:
            java.util.LinkedHashMap r9 = r15.o000o0OO
            oOOO0O0O.o0ooO0OO.o0000O00 r10 = new oOOO0O0O.o0ooO0OO.o0000O00
            com.itextpdf.text.pdf.PdfIndirectReference r8 = (com.itextpdf.text.pdf.PdfIndirectReference) r8
            r10.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r8)
            java.lang.Object r8 = r9.get(r10)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r8 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r8
            if (r8 == 0) goto L_0x0285
            com.itextpdf.text.pdf.PdfObject r8 = r8.eyd3OXAZgV
            boolean r9 = r8.isDictionary()
            if (r9 == 0) goto L_0x0285
            com.itextpdf.text.pdf.PdfDictionary r8 = (com.itextpdf.text.pdf.PdfDictionary) r8
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.PG
            com.itextpdf.text.pdf.PdfObject r8 = r8.get(r9)
            if (r8 == 0) goto L_0x0285
            oOOO0O0O.o0ooO0OO.o0000O00 r10 = new oOOO0O0O.o0ooO0OO.o0000O00
            r11 = r8
            com.itextpdf.text.pdf.PdfIndirectReference r11 = (com.itextpdf.text.pdf.PdfIndirectReference) r11
            r10.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r11)
            boolean r10 = r1.contains(r10)
            if (r10 == 0) goto L_0x0285
            r3.put(r9, r8)
            goto L_0x01f2
        L_0x0285:
            int r6 = r6 + 1
            goto L_0x0238
        L_0x0288:
            java.util.HashMap r2 = new java.util.HashMap
            int r3 = r0.size()
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x0295:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x02b1
            java.lang.Object r3 = r0.next()
            com.itextpdf.text.pdf.PdfName r3 = (com.itextpdf.text.pdf.PdfName) r3
            com.itextpdf.text.pdf.PdfStructureTreeRoot r4 = r15.o000OO00
            java.util.HashMap<com.itextpdf.text.pdf.PdfName, com.itextpdf.text.pdf.PdfObject> r4 = r4.classes
            java.lang.Object r4 = r4.get(r3)
            com.itextpdf.text.pdf.PdfObject r4 = (com.itextpdf.text.pdf.PdfObject) r4
            if (r4 == 0) goto L_0x0295
            r2.put(r3, r4)
            goto L_0x0295
        L_0x02b1:
            com.itextpdf.text.pdf.PdfStructureTreeRoot r0 = r15.o000OO00
            r0.classes = r2
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.K
            com.itextpdf.text.pdf.PdfArray r0 = r0.getAsArray(r2)
            if (r0 == 0) goto L_0x02dd
        L_0x02bd:
            int r2 = r0.size()
            if (r5 >= r2) goto L_0x02dd
            com.itextpdf.text.pdf.PdfObject r2 = r0.getPdfObject(r5)
            com.itextpdf.text.pdf.PdfIndirectReference r2 = (com.itextpdf.text.pdf.PdfIndirectReference) r2
            oOOO0O0O.o0ooO0OO.o0000O00 r3 = new oOOO0O0O.o0ooO0OO.o0000O00
            r3.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r2)
            boolean r2 = r1.contains(r3)
            if (r2 != 0) goto L_0x02da
            int r2 = r5 + -1
            r0.remove(r5)
            r5 = r2
        L_0x02da:
            int r5 = r5 + 1
            goto L_0x02bd
        L_0x02dd:
            java.util.LinkedHashMap r0 = r15.o000o0OO
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x02e7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0349
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            boolean r3 = r1.contains(r3)
            if (r3 != 0) goto L_0x0301
            r2.setValue(r7)
            goto L_0x02e7
        L_0x0301:
            java.lang.Object r3 = r2.getValue()
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r3
            com.itextpdf.text.pdf.PdfObject r3 = r3.eyd3OXAZgV
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L_0x031d
            java.lang.Object r2 = r2.getValue()
            oOOO0O0O.o0ooO0OO.o0OoOo0 r2 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r2
            com.itextpdf.text.pdf.PdfObject r2 = r2.eyd3OXAZgV
            com.itextpdf.text.pdf.PdfArray r2 = (com.itextpdf.text.pdf.PdfArray) r2
            o000oOoO(r2, r1)
            goto L_0x02e7
        L_0x031d:
            java.lang.Object r3 = r2.getValue()
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r3
            com.itextpdf.text.pdf.PdfObject r3 = r3.eyd3OXAZgV
            boolean r3 = r3.isDictionary()
            if (r3 == 0) goto L_0x02e7
            java.lang.Object r2 = r2.getValue()
            oOOO0O0O.o0ooO0OO.o0OoOo0 r2 = (oOOO0O0O.o0ooO0OO.o0OoOo0) r2
            com.itextpdf.text.pdf.PdfObject r2 = r2.eyd3OXAZgV
            com.itextpdf.text.pdf.PdfDictionary r2 = (com.itextpdf.text.pdf.PdfDictionary) r2
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.K
            com.itextpdf.text.pdf.PdfObject r2 = r2.get(r3)
            if (r2 == 0) goto L_0x02e7
            boolean r3 = r2.isArray()
            if (r3 == 0) goto L_0x02e7
            com.itextpdf.text.pdf.PdfArray r2 = (com.itextpdf.text.pdf.PdfArray) r2
            o000oOoO(r2, r1)
            goto L_0x02e7
        L_0x0349:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.BsUTWEAMAI.OoooO0O():void");
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [oOOO0O0O.o0ooO0OO.o00000Oo, oOOO0O0O.o0ooO0OO.Ooooooo, oOOO0O0O.o0ooO0OO.o000oOoO, java.lang.Object] */
    public final C6754Ooooooo OoooOO0(o000000O o000000o, int i) {
        this.oooo00o.clear();
        this.o000o00o.clear();
        C6761o000000o o000000o2 = this.o000Oo0;
        if (o000000o2 == null) {
            this.o000Oo0 = OooOoo(o000000o);
        } else if (o000000o2.Wja3o2vx62 != o000000o) {
            this.o000Oo0 = OooOoo(o000000o);
        }
        C6761o000000o o000000o3 = this.o000Oo0;
        o000000O o000000o4 = o000000o3.Wja3o2vx62;
        if (!o000000o4.OooOO0o()) {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("pdfreader.not.opened.with.owner.password", new Object[0]));
        } else if (i < 1 || i > o000000o4.OyIbF7L6XB.R7N8DF4OVS()) {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.HISPj7KHQ7(i, "invalid.page.number.1"));
        } else {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = o000000o3.DxDJysLV5r;
            C6754Ooooooo ooooooo = (C6754Ooooooo) hashMap.get(valueOf);
            C6754Ooooooo ooooooo2 = ooooooo;
            if (ooooooo == null) {
                ? o00000oo = new C6762o00000Oo();
                o00000oo.o000O0O = true;
                o00000oo.o000O0o = o000000o3;
                o00000oo.o000Ooo = i;
                o00000oo.o0000OOO = o000000o3.BsUTWEAMAI;
                o000000 o000000 = o000000o4.OyIbF7L6XB;
                o000000.BsUTWEAMAI(i);
                PdfNumber asNumber = ((PdfDictionary) o000000O.OooO0o0(o000000.HISPj7KHQ7(i))).getAsNumber(PdfName.ROTATE);
                if (asNumber != null) {
                    asNumber.intValue();
                }
                o000000 o0000002 = o000000o4.OyIbF7L6XB;
                o0000002.BsUTWEAMAI(i);
                PdfArray asArray = ((PdfDictionary) o000000O.OooO0o0(o0000002.HISPj7KHQ7(i))).getAsArray(PdfName.MEDIABOX);
                float floatValue = ((PdfNumber) o000000O.OooO0oO(asArray.getPdfObject(0))).floatValue();
                float floatValue2 = ((PdfNumber) o000000O.OooO0oO(asArray.getPdfObject(1))).floatValue();
                float floatValue3 = ((PdfNumber) o000000O.OooO0oO(asArray.getPdfObject(2))).floatValue();
                float floatValue4 = ((PdfNumber) o000000O.OooO0oO(asArray.getPdfObject(3))).floatValue();
                C6650OooOOO oooOOO = new C6650OooOOO(Math.min(floatValue, floatValue3), Math.min(floatValue2, floatValue4), Math.max(floatValue, floatValue3), Math.max(floatValue2, floatValue4));
                o00000oo.o0000oO0 = oooOOO;
                o00000oo.o0ooOoO(1.0f, 0.0f, 0.0f, 1.0f, -oooOOO.o0000OO0, -oooOOO.o0000OO);
                o00000oo.o0000o0O = 2;
                hashMap.put(valueOf, o00000oo);
                ooooooo2 = o00000oo;
            }
            return ooooooo2;
        }
    }

    public final void OoooOOO(PdfObject pdfObject) {
        boolean isDictionary = pdfObject.isDictionary();
        HashMap hashMap = this.o000o00O;
        if (isDictionary || pdfObject.isStream()) {
            PdfDictionary pdfDictionary = (PdfDictionary) pdfObject;
            for (PdfName next : pdfDictionary.getKeys()) {
                PdfObject pdfObject2 = pdfDictionary.get(next);
                if (pdfObject2.isIndirect()) {
                    PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject2;
                    C6743OoooOo0 ooooOo0 = (C6743OoooOo0) ((HashMap) hashMap.get(pRIndirectReference.getReader())).get(new o0000O00(pRIndirectReference));
                    if (ooooOo0 != null) {
                        pdfDictionary.put(next, ooooOo0.HISPj7KHQ7);
                    }
                } else {
                    OoooOOO(pdfObject2);
                }
            }
        } else if (pdfObject.isArray()) {
            PdfArray pdfArray = (PdfArray) pdfObject;
            for (int i = 0; i < pdfArray.size(); i++) {
                PdfObject pdfObject3 = pdfArray.getPdfObject(i);
                if (pdfObject3.isIndirect()) {
                    PRIndirectReference pRIndirectReference2 = (PRIndirectReference) pdfObject3;
                    C6743OoooOo0 ooooOo02 = (C6743OoooOo0) ((HashMap) hashMap.get(pRIndirectReference2.getReader())).get(new o0000O00(pRIndirectReference2));
                    if (ooooOo02 != null) {
                        pdfArray.set(i, ooooOo02.HISPj7KHQ7);
                    }
                } else {
                    OoooOOO(pdfObject3);
                }
            }
        }
    }

    public final void OyIbF7L6XB(PdfAnnotation pdfAnnotation) {
    }

    public final void cWbN6pumKk(PdfPage pdfPage, PdfContents pdfContents) {
    }

    public final void close() {
        if (this.o0000OO) {
            this.o0000OOO.close();
            super.close();
        }
    }
}
