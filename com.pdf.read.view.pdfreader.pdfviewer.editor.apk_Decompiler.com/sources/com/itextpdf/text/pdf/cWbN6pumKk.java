package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.BadPasswordException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooO0O.C6688HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6689Wja3o2vx62;
import oOOO0O0O.o0ooO0O.C6690eyd3OXAZgV;
import oOOO0O0O.o0ooO0OO.C6721OooOoo;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0OO.C6733Oooo0o0;
import oOOO0O0O.o0ooO0OO.C6751Oooooo;
import oOOO0O0O.o0ooO0OO.C6761o000000o;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o00000O;
import oOOO0O0O.o0ooO0OO.o000oOoO;
import oOOO0O0O.o0ooO0OO.o00Oo0;
import oOOO0O0O.o0ooOO0o.C6801Wja3o2vx62;

public final class cWbN6pumKk extends SJowARcXwM {
    private static HashMap<String, String> fromShortToFullAnnotationFontNames;
    private double[] DEFAULT_MATRIX;
    private HashMap<String, PdfIndirectReference> builtInAnnotationFonts;
    private C6687DxDJysLV5r logger;
    public final HashMap o000o00 = new HashMap();
    public final o000000O o000o00O;
    public final C6724OooOooo o000o00o;
    public final HashSet o000o0O;
    public boolean o000o0O0;
    public final boolean o000o0OO;
    public final int o000o0Oo;
    public final C6690eyd3OXAZgV o000o0o;
    public final HashMap o000o0o0;
    public final HashMap oooo00o;
    private boolean originalLayersAreRead;
    private boolean rotateContents;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        fromShortToFullAnnotationFontNames = hashMap;
        hashMap.put("CoBO", "Courier-BoldOblique");
        fromShortToFullAnnotationFontNames.put("CoBo", "Courier-Bold");
        fromShortToFullAnnotationFontNames.put("CoOb", "Courier-Oblique");
        fromShortToFullAnnotationFontNames.put("Cour", "Courier");
        fromShortToFullAnnotationFontNames.put("HeBO", "Helvetica-BoldOblique");
        fromShortToFullAnnotationFontNames.put("HeBo", "Helvetica-Bold");
        fromShortToFullAnnotationFontNames.put("HeOb", "Helvetica-Oblique");
        fromShortToFullAnnotationFontNames.put("Helv", "Helvetica");
        fromShortToFullAnnotationFontNames.put("Symb", "Symbol");
        fromShortToFullAnnotationFontNames.put("TiBI", "Times-BoldItalic");
        fromShortToFullAnnotationFontNames.put("TiBo", "Times-Bold");
        fromShortToFullAnnotationFontNames.put("TiIt", "Times-Italic");
        fromShortToFullAnnotationFontNames.put("TiRo", "Times-Roman");
        fromShortToFullAnnotationFontNames.put("ZaDb", "ZapfDingbats");
    }

    public cWbN6pumKk(o000000O o000000o, FileOutputStream fileOutputStream) {
        super(new R7N8DF4OVS(), fileOutputStream);
        new HashMap();
        this.o000o00o = new C6724OooOooo();
        this.oooo00o = new HashMap();
        int i = 0;
        this.o000o0O0 = false;
        this.rotateContents = true;
        new HashSet();
        new C6801Wja3o2vx62();
        this.o000o0O = new HashSet();
        this.o000o0o0 = new HashMap();
        this.o000o0o = C6689Wja3o2vx62.HISPj7KHQ7();
        this.originalLayersAreRead = false;
        this.builtInAnnotationFonts = new HashMap<>();
        this.DEFAULT_MATRIX = new double[]{1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d};
        this.logger = C6686BsUTWEAMAI.HISPj7KHQ7();
        if (!o000000o.OooOO0o()) {
            throw new BadPasswordException(C6665HISPj7KHQ7.Wja3o2vx62("pdfreader.not.opened.with.owner.password", new Object[0]));
        } else if (!o000000o.OooO0OO) {
            o000000o.OooO0OO = true;
            o000000o.OyIbF7L6XB.DxDJysLV5r();
            this.o000o00O = o000000o;
            o000000o.HISPj7KHQ7.cWbN6pumKk();
            this.o000o0OO = false;
            if (o000000o.OooO00o && o000000O.OooOO0O) {
                this.o0000oo0 = new C6751Oooooo(o000000o.OooO0o0);
            }
            this.o0000oO0.HISPj7KHQ7(o000000o.OooO0Oo);
            PdfDictionary asDict = o000000o.SJowARcXwM.getAsDict(PdfName.MARKINFO);
            if (!(asDict == null || !PdfBoolean.PDFTRUE.equals(asDict.getAsBoolean(PdfName.MARKED)) || o000000o.SJowARcXwM.getAsDict(PdfName.STRUCTTREEROOT) == null)) {
                if (!this.o0000OO) {
                    this.o000O0oo = true;
                    this.o000O = 1;
                } else {
                    throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("tagging.must.be.set.before.opening.the.document", new Object[0]));
                }
            }
            open();
            this.o0000OOO.OooO00o(this);
            this.o000o0Oo = o000000o.BsUTWEAMAI.size();
            PdfArray asArray = this.o000o00O.SJowARcXwM.getAsArray(PdfName.OUTPUTINTENTS);
            if (asArray != null && asArray.size() > 0) {
                PdfStream pdfStream = null;
                while (i < asArray.size() && ((r2 = asArray.getAsDict(i)) == null || (pdfStream = r2.getAsStream(PdfName.DESTOUTPUTPROFILE)) == null)) {
                    i++;
                }
                if (pdfStream instanceof PRStream) {
                    try {
                        C6721OooOoo.Wja3o2vx62(o000000O.OooO0oo((PRStream) pdfStream));
                    } catch (IOException e) {
                        throw new ExceptionConverter(e);
                    }
                }
            }
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.original.document.was.reused.read.it.again.from.file", new Object[0]));
        }
    }

    public static PdfArray Oooo0o(PdfDictionary pdfDictionary) {
        PdfArray asArray = pdfDictionary.getAsArray(PdfName.KIDS);
        return asArray != null ? Oooo0o(asArray.getAsDict(asArray.size() - 1)) : pdfDictionary.getAsArray(PdfName.NAMES);
    }

    public final o000oOoO OooOo() {
        throw new UnsupportedOperationException(C6665HISPj7KHQ7.Wja3o2vx62("use.pdfstamper.getundercontent.or.pdfstamper.getovercontent", new Object[0]));
    }

    public final C6688HISPj7KHQ7 OooOo0o() {
        return this.o000o0o;
    }

    public final int OooOoO(o000000O o000000o, int i, int i2) {
        C6724OooOooo oooOooo = (C6724OooOooo) this.o000o00.get(o000000o);
        if (oooOooo != null) {
            int eyd3OXAZgV = oooOooo.eyd3OXAZgV(i);
            if (eyd3OXAZgV != 0) {
                return eyd3OXAZgV;
            }
            int DxDJysLV5r = this.o0000Oo.DxDJysLV5r();
            oooOooo.BsUTWEAMAI(i, DxDJysLV5r);
            return DxDJysLV5r;
        }
        C6761o000000o o000000o2 = this.o000Oo0;
        if (o000000o2 != null) {
            int[] iArr = o000000o2.HISPj7KHQ7;
            if (iArr[i] == 0) {
                iArr[i] = o000000o2.BsUTWEAMAI.o0000Oo.DxDJysLV5r();
                o000000o2.cWbN6pumKk.add(Integer.valueOf(i));
            }
            return iArr[i];
        } else if (this.o000o0OO && i < this.o000o0Oo) {
            return i;
        } else {
            C6724OooOooo oooOooo2 = this.o000o00o;
            int eyd3OXAZgV2 = oooOooo2.eyd3OXAZgV(i);
            if (eyd3OXAZgV2 != 0) {
                return eyd3OXAZgV2;
            }
            int DxDJysLV5r2 = this.o0000Oo.DxDJysLV5r();
            oooOooo2.BsUTWEAMAI(i, DxDJysLV5r2);
            return DxDJysLV5r2;
        }
    }

    public final o000oOoO OooOoO0() {
        throw new UnsupportedOperationException(C6665HISPj7KHQ7.Wja3o2vx62("use.pdfstamper.getundercontent.or.pdfstamper.getovercontent", new Object[0]));
    }

    public final PdfIndirectReference OooOoo0(int i) {
        PRIndirectReference HISPj7KHQ7 = this.o000o00O.OyIbF7L6XB.HISPj7KHQ7(i);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.HISPj7KHQ7(i, "invalid.page.number.1"));
    }

    public final void Oooo0(o00Oo0 o00oo0) {
        PdfDictionary asDict;
        if (!this.originalLayersAreRead) {
            this.originalLayersAreRead = true;
            LinkedHashSet linkedHashSet = this.o0OoO0o;
            if (linkedHashSet.isEmpty() && (asDict = this.o000o00O.SJowARcXwM.getAsDict(PdfName.OCPROPERTIES)) != null) {
                PdfName pdfName = PdfName.OCGS;
                PdfArray asArray = asDict.getAsArray(pdfName);
                if (asArray == null) {
                    asArray = new PdfArray();
                    asDict.put(pdfName, asArray);
                }
                HashMap hashMap = new HashMap();
                ListIterator<PdfObject> listIterator = asArray.listIterator();
                while (listIterator.hasNext()) {
                    PdfIndirectReference pdfIndirectReference = (PdfIndirectReference) listIterator.next();
                    PdfLayer pdfLayer = new PdfLayer((String) null);
                    pdfLayer.setRef(pdfIndirectReference);
                    pdfLayer.setOnPanel(false);
                    pdfLayer.merge((PdfDictionary) o000000O.OooO0o0(pdfIndirectReference));
                    hashMap.put(pdfIndirectReference.toString(), pdfLayer);
                }
                PdfDictionary asDict2 = asDict.getAsDict(PdfName.D);
                PdfArray asArray2 = asDict2.getAsArray(PdfName.OFF);
                if (asArray2 != null) {
                    ListIterator<PdfObject> listIterator2 = asArray2.listIterator();
                    while (listIterator2.hasNext()) {
                        ((PdfLayer) hashMap.get(((PdfIndirectReference) listIterator2.next()).toString())).setOn(false);
                    }
                }
                PdfArray asArray3 = asDict2.getAsArray(PdfName.ORDER);
                if (asArray3 != null) {
                    Oooo0OO((PdfLayer) null, asArray3, hashMap);
                }
                linkedHashSet.addAll(hashMap.values());
                PdfArray asArray4 = asDict2.getAsArray(PdfName.RBGROUPS);
                this.o000OOo0 = asArray4;
                if (asArray4 == null) {
                    this.o000OOo0 = new PdfArray();
                }
                PdfArray asArray5 = asDict2.getAsArray(PdfName.LOCKED);
                this.o000OOoO = asArray5;
                if (asArray5 == null) {
                    this.o000OOoO = new PdfArray();
                }
            }
        }
        super.Oooo0(o00oo0);
    }

    public final void Oooo0OO(PdfLayer pdfLayer, PdfArray pdfArray, HashMap hashMap) {
        int i = 0;
        while (i < pdfArray.size()) {
            PdfObject pdfObject = pdfArray.getPdfObject(i);
            if (pdfObject.isIndirect()) {
                PdfLayer pdfLayer2 = (PdfLayer) hashMap.get(pdfObject.toString());
                if (pdfLayer2 != null) {
                    pdfLayer2.setOnPanel(true);
                    Oooo0(pdfLayer2);
                    if (pdfLayer != null) {
                        pdfLayer.addChild(pdfLayer2);
                    }
                    int i2 = i + 1;
                    if (pdfArray.size() > i2 && pdfArray.getPdfObject(i2).isArray()) {
                        Oooo0OO(pdfLayer2, (PdfArray) pdfArray.getPdfObject(i2), hashMap);
                        i = i2;
                    }
                }
            } else if (pdfObject.isArray()) {
                PdfArray pdfArray2 = (PdfArray) pdfObject;
                if (!pdfArray2.isEmpty()) {
                    PdfObject pdfObject2 = pdfArray2.getPdfObject(0);
                    if (pdfObject2.isString()) {
                        PdfLayer pdfLayer3 = new PdfLayer(pdfObject2.toString());
                        pdfLayer3.setOnPanel(true);
                        Oooo0(pdfLayer3);
                        if (pdfLayer != null) {
                            pdfLayer.addChild(pdfLayer3);
                        }
                        PdfArray pdfArray3 = new PdfArray();
                        ListIterator<PdfObject> listIterator = pdfArray2.listIterator();
                        while (listIterator.hasNext()) {
                            pdfArray3.add(listIterator.next());
                        }
                        Oooo0OO(pdfLayer3, pdfArray3, hashMap);
                    } else {
                        Oooo0OO(pdfLayer, (PdfArray) pdfObject2, hashMap);
                    }
                } else {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }

    public final void Oooo0o0(int i, PdfIndirectReference pdfIndirectReference) {
        PdfIndirectReference pdfIndirectReference2;
        PdfLiteral pdfLiteral;
        Iterator it2 = this.oooo00o.values().iterator();
        if (!it2.hasNext()) {
            o000000O o000000o = this.o000o00O;
            int number = ((PRIndirectReference) o000000o.cWbN6pumKk.get(PdfName.ROOT)).getNumber();
            boolean z = this.o000o0OO;
            if (!z) {
                int i2 = 1;
                while (i2 < o000000o.BsUTWEAMAI.size()) {
                    PdfObject OooO0Oo = o000000o.OooO0Oo(i2);
                    o000000o.OooOoO0();
                    int i3 = i;
                    if (!(OooO0Oo == null || i3 == i2)) {
                        this.o0000Oo.HISPj7KHQ7(OooO0Oo, OooOoO(o000000o, i2, 0), 0, i2 != number);
                    }
                    i2++;
                }
                C6751Oooooo oooooo = this.o0000oo0;
                if (oooooo != null) {
                    pdfIndirectReference2 = z ? o000000o.OooO00o() : OooOO0o(oooooo.cWbN6pumKk()).HISPj7KHQ7();
                    pdfLiteral = C6751Oooooo.DxDJysLV5r(true, this.o0000oo0.OooO00o);
                } else {
                    PdfArray asArray = o000000o.cWbN6pumKk.getAsArray(PdfName.ID);
                    pdfIndirectReference2 = null;
                    pdfLiteral = (asArray == null || asArray.getAsString(0) == null) ? C6751Oooooo.DxDJysLV5r(true, C6751Oooooo.eyd3OXAZgV()) : C6751Oooooo.DxDJysLV5r(true, asArray.getAsString(0).getBytes());
                }
                PdfIndirectReference pdfIndirectReference3 = new PdfIndirectReference(0, OooOoO(o000000o, ((PRIndirectReference) o000000o.cWbN6pumKk.get(PdfName.ROOT)).getNumber(), 0));
                this.o0000Oo.cWbN6pumKk(this.o0000OO0, pdfIndirectReference3, pdfIndirectReference, pdfIndirectReference2, pdfLiteral, this.o0000o);
                boolean z2 = this.o0000ooO;
                C6733Oooo0o0 oooo0o0 = this.o0000OO0;
                if (z2) {
                    SJowARcXwM.Oooo0O0(oooo0o0);
                    oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS("startxref\n"));
                    oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(this.o0000Oo.eyd3OXAZgV)));
                    oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS("\n%%EOF\n"));
                } else {
                    new PdfWriter$PdfTrailer(this.o0000Oo.R7N8DF4OVS(), this.o0000Oo.eyd3OXAZgV, pdfIndirectReference3, pdfIndirectReference, pdfIndirectReference2, pdfLiteral, this.o0000o).toPdf(this, oooo0o0);
                }
                oooo0o0.flush();
                oooo0o0.close();
                this.o000o0o.HISPj7KHQ7();
                return;
            }
            throw null;
        }
        ((o00000O) it2.next()).getClass();
        Oooo0oO((PdfObject) null);
        PdfName pdfName = PdfName.CONTENTS;
        throw null;
    }

    public final void Oooo0oO(PdfObject pdfObject) {
        if (this.o000o0OO && pdfObject != null) {
            PRIndirectReference indRef = pdfObject.type() == 10 ? (PRIndirectReference) pdfObject : pdfObject.getIndRef();
            if (indRef != null) {
                indRef.getNumber();
                throw null;
            }
        }
    }

    public final void OyIbF7L6XB(PdfAnnotation pdfAnnotation) {
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("unsupported.in.this.context.use.pdfstamper.addannotation", new Object[0]));
    }
}
