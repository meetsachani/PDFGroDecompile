package com.itextpdf.text.pdf;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Paragraph;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o0oo0ooo.C6635BsUTWEAMAI;
import oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6638OooO;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6646OooO0oo;
import oOOO0O0O.o0oo0ooo.C6647OooOO0;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6744OoooOoO;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.C6770o00ooo;
import oOOO0O0O.o0ooO0OO.C6771o0ooOO0;
import oOOO0O0O.o0ooO0OO.C6772o0ooOoO;
import oOOO0O0O.o0ooO0OO.o00Ooo;
import oOOO0O0O.o0ooO0OO.o0OOO0o;
import oOOO0O0O.o0ooO0OO.o0ooOOo;
import oOOO0O0O.o0ooO0OO.oo000o;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;
import oOOO0O0O.o0ooOO0O.C6799Wja3o2vx62;

public class PdfStructureElement extends PdfDictionary implements C6799Wja3o2vx62 {
    private AccessibleElementId elementId;
    private transient PdfStructureElement parent;
    private PdfIndirectReference reference;
    private PdfName structureType;
    private transient PdfStructureTreeRoot top;

    public PdfStructureElement(PdfStructureElement pdfStructureElement, PdfName pdfName) {
        this.top = pdfStructureElement.top;
        init(pdfStructureElement, pdfName);
        this.parent = pdfStructureElement;
        put(PdfName.P, pdfStructureElement.reference);
        put(PdfName.TYPE, PdfName.STRUCTELEM);
    }

    private boolean colorsEqual(PdfArray pdfArray, float[] fArr) {
        return Float.compare(fArr[0], pdfArray.getAsNumber(0).floatValue()) == 0 && Float.compare(fArr[1], pdfArray.getAsNumber(1).floatValue()) == 0 && Float.compare(fArr[2], pdfArray.getAsNumber(2).floatValue()) == 0;
    }

    private PdfObject getParentAttribute(C6799Wja3o2vx62 wja3o2vx62, PdfName pdfName) {
        if (wja3o2vx62 == null) {
            return null;
        }
        return wja3o2vx62.getAttribute(pdfName);
    }

    private void init(PdfDictionary pdfDictionary, PdfName pdfName) {
        PdfArray pdfArray;
        PdfDictionary asDict;
        if (!this.top.getWriter().Oooo000().contains(pdfName)) {
            PdfDictionary asDict2 = this.top.getAsDict(PdfName.ROLEMAP);
            if (asDict2 == null || !asDict2.contains(pdfName)) {
                throw new ExceptionConverter(new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("unknown.structure.element.role.1", pdfName.toString())));
            }
            this.structureType = asDict2.getAsName(pdfName);
        } else {
            this.structureType = pdfName;
        }
        PdfName pdfName2 = PdfName.K;
        PdfObject pdfObject = pdfDictionary.get(pdfName2);
        if (pdfObject == null) {
            pdfArray = new PdfArray();
            pdfDictionary.put(pdfName2, pdfArray);
        } else if (pdfObject instanceof PdfArray) {
            pdfArray = (PdfArray) pdfObject;
        } else {
            PdfArray pdfArray2 = new PdfArray();
            pdfArray2.add(pdfObject);
            pdfDictionary.put(pdfName2, pdfArray2);
            pdfArray = pdfArray2;
        }
        if (pdfArray.size() > 0) {
            if (pdfArray.getAsNumber(0) != null) {
                pdfArray.remove(0);
            }
            if (pdfArray.size() > 0 && (asDict = pdfArray.getAsDict(0)) != null && PdfName.MCR.equals(asDict.getAsName(PdfName.TYPE))) {
                pdfArray.remove(0);
            }
        }
        put(PdfName.S, pdfName);
        PdfIndirectReference BsUTWEAMAI = this.top.getWriter().o0000Oo.BsUTWEAMAI();
        this.reference = BsUTWEAMAI;
        pdfArray.add((PdfObject) BsUTWEAMAI);
    }

    private void setColorAttribute(C6637HISPj7KHQ7 hISPj7KHQ7, PdfObject pdfObject, PdfName pdfName) {
        float[] fArr = {((float) hISPj7KHQ7.DxDJysLV5r()) / 255.0f, ((float) hISPj7KHQ7.eyd3OXAZgV()) / 255.0f, ((float) hISPj7KHQ7.Wja3o2vx62()) / 255.0f};
        if (pdfObject == null || !(pdfObject instanceof PdfArray)) {
            setAttribute(pdfName, new PdfArray(fArr));
        } else if (colorsEqual((PdfArray) pdfObject, fArr)) {
            setAttribute(pdfName, new PdfArray(fArr));
        } else {
            setAttribute(pdfName, new PdfArray(fArr));
        }
    }

    private void setTextAlignAttribute(int i) {
        PdfName pdfName = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : PdfName.JUSTIFY : PdfName.END : PdfName.CENTER : PdfName.START;
        PdfStructureElement pdfStructureElement = this.parent;
        PdfName pdfName2 = PdfName.TEXTALIGN;
        PdfObject parentAttribute = getParentAttribute(pdfStructureElement, pdfName2);
        if (parentAttribute instanceof PdfName) {
            PdfName pdfName3 = (PdfName) parentAttribute;
            if (pdfName != null && !pdfName3.equals(pdfName)) {
                setAttribute(pdfName2, pdfName);
            }
        } else if (pdfName != null && !PdfName.START.equals(pdfName)) {
            setAttribute(pdfName2, pdfName);
        }
    }

    public PdfObject getAttribute(PdfName pdfName) {
        PdfDictionary asDict = getAsDict(PdfName.A);
        if (asDict != null && asDict.contains(pdfName)) {
            return asDict.get(pdfName);
        }
        PdfDictionary parent2 = getParent();
        return parent2 instanceof PdfStructureElement ? ((PdfStructureElement) parent2).getAttribute(pdfName) : parent2 instanceof PdfStructureTreeRoot ? ((PdfStructureTreeRoot) parent2).getAttribute(pdfName) : new PdfNull();
    }

    public AccessibleElementId getElementId() {
        return this.elementId;
    }

    public PdfDictionary getParent() {
        return getParent(false);
    }

    public PdfIndirectReference getReference() {
        return this.reference;
    }

    public PdfName getStructureType() {
        return this.structureType;
    }

    public void setAnnotation(PdfAnnotation pdfAnnotation, PdfIndirectReference pdfIndirectReference) {
        PdfName pdfName = PdfName.K;
        PdfArray asArray = getAsArray(pdfName);
        if (asArray == null) {
            asArray = new PdfArray();
            PdfObject pdfObject = get(pdfName);
            if (pdfObject != null) {
                asArray.add(pdfObject);
            }
            put(pdfName, asArray);
        }
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.TYPE, PdfName.OBJR);
        pdfDictionary.put(PdfName.OBJ, pdfAnnotation.getIndirectReference());
        if (pdfAnnotation.getRole() == PdfName.FORM) {
            pdfDictionary.put(PdfName.PG, pdfIndirectReference);
        }
        asArray.add((PdfObject) pdfDictionary);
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

    public void setPageMark(int i, int i2) {
        if (i2 >= 0) {
            put(PdfName.K, new PdfNumber(i2));
        }
        this.top.setPageMark(i, this.reference);
    }

    public void setStructureElementParent(PdfStructureElement pdfStructureElement) {
        this.parent = pdfStructureElement;
    }

    public void setStructureTreeRoot(PdfStructureTreeRoot pdfStructureTreeRoot) {
        this.top = pdfStructureTreeRoot;
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 16, this);
        super.toPdf(sJowARcXwM, outputStream);
    }

    public void writeAttributes(C6798HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 instanceof ListItem) {
            writeAttributes((ListItem) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof Paragraph) {
            writeAttributes((Paragraph) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6662Wja3o2vx62) {
            writeAttributes((C6662Wja3o2vx62) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6641OooO0OO) {
            writeAttributes((C6641OooO0OO) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6647OooOO0) {
            writeAttributes((C6647OooOO0) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6638OooO) {
            writeAttributes((C6638OooO) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6771o0ooOO0) {
            writeAttributes((C6771o0ooOO0) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof oo000o) {
            writeAttributes((oo000o) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6770o00ooo) {
            writeAttributes((C6770o00ooo) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof o00Ooo) {
            writeAttributes((o00Ooo) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof o0OOO0o) {
            writeAttributes((o0OOO0o) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6772o0ooOoO) {
            writeAttributes((C6772o0ooOoO) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof o0ooOOo) {
            writeAttributes((o0ooOOo) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6762o00000Oo) {
            writeAttributes((C6762o00000Oo) hISPj7KHQ7);
        } else if (hISPj7KHQ7 instanceof C6635BsUTWEAMAI) {
            writeAttributes((C6635BsUTWEAMAI) hISPj7KHQ7);
        }
        if (hISPj7KHQ7.getAccessibleAttributes() != null) {
            for (PdfName pdfName : hISPj7KHQ7.getAccessibleAttributes().keySet()) {
                if (pdfName.equals(PdfName.ID)) {
                    PdfObject accessibleAttribute = hISPj7KHQ7.getAccessibleAttribute(pdfName);
                    put(pdfName, accessibleAttribute);
                    this.top.putIDTree(accessibleAttribute.toString(), getReference());
                } else if (pdfName.equals(PdfName.LANG) || pdfName.equals(PdfName.ALT) || pdfName.equals(PdfName.ACTUALTEXT) || pdfName.equals(PdfName.E) || pdfName.equals(PdfName.T)) {
                    put(pdfName, hISPj7KHQ7.getAccessibleAttribute(pdfName));
                } else {
                    setAttribute(pdfName, hISPj7KHQ7.getAccessibleAttribute(pdfName));
                }
            }
        }
    }

    public PdfDictionary getParent(boolean z) {
        PdfStructureElement pdfStructureElement = this.parent;
        return (pdfStructureElement != null || !z) ? pdfStructureElement : this.top;
    }

    public PdfStructureElement(PdfStructureTreeRoot pdfStructureTreeRoot, PdfName pdfName) {
        this.top = pdfStructureTreeRoot;
        init(pdfStructureTreeRoot, pdfName);
        put(PdfName.P, pdfStructureTreeRoot.getReference());
        put(PdfName.TYPE, PdfName.STRUCTELEM);
    }

    public PdfStructureElement(PdfDictionary pdfDictionary, PdfName pdfName, AccessibleElementId accessibleElementId) {
        this.elementId = accessibleElementId;
        if (pdfDictionary instanceof PdfStructureElement) {
            PdfStructureElement pdfStructureElement = (PdfStructureElement) pdfDictionary;
            this.top = pdfStructureElement.top;
            init(pdfDictionary, pdfName);
            this.parent = pdfStructureElement;
            put(PdfName.P, pdfStructureElement.reference);
            put(PdfName.TYPE, PdfName.STRUCTELEM);
        } else if (pdfDictionary instanceof PdfStructureTreeRoot) {
            PdfStructureTreeRoot pdfStructureTreeRoot = (PdfStructureTreeRoot) pdfDictionary;
            this.top = pdfStructureTreeRoot;
            init(pdfDictionary, pdfName);
            put(PdfName.P, pdfStructureTreeRoot.getReference());
            put(PdfName.TYPE, PdfName.STRUCTELEM);
        }
    }

    private void writeAttributes(C6662Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 != null) {
            wja3o2vx62.eyd3OXAZgV();
            HashMap hashMap = wja3o2vx62.o0000OOO;
            if (hashMap != null) {
                setAttribute(PdfName.O, PdfName.LAYOUT);
                if (hashMap.containsKey("UNDERLINE")) {
                    setAttribute(PdfName.TEXTDECORATIONTYPE, PdfName.UNDERLINE);
                }
                if (hashMap.containsKey("BACKGROUND")) {
                    C6637HISPj7KHQ7 hISPj7KHQ7 = (C6637HISPj7KHQ7) ((Object[]) hashMap.get("BACKGROUND"))[0];
                    setAttribute(PdfName.BACKGROUNDCOLOR, new PdfArray(new float[]{((float) hISPj7KHQ7.DxDJysLV5r()) / 255.0f, ((float) hISPj7KHQ7.eyd3OXAZgV()) / 255.0f, ((float) hISPj7KHQ7.Wja3o2vx62()) / 255.0f}));
                }
                C6799Wja3o2vx62 wja3o2vx622 = (C6799Wja3o2vx62) getParent(true);
                PdfName pdfName = PdfName.COLOR;
                PdfObject parentAttribute = getParentAttribute(wja3o2vx622, pdfName);
                C6659OyIbF7L6XB oyIbF7L6XB = wja3o2vx62.o0000OO;
                if (!(oyIbF7L6XB == null || oyIbF7L6XB.R7N8DF4OVS() == null)) {
                    setColorAttribute(wja3o2vx62.o0000OO.R7N8DF4OVS(), parentAttribute, pdfName);
                }
                PdfName pdfName2 = PdfName.TEXTDECORATIONTHICKNESS;
                PdfObject parentAttribute2 = getParentAttribute(wja3o2vx622, pdfName2);
                PdfName pdfName3 = PdfName.TEXTDECORATIONCOLOR;
                PdfObject parentAttribute3 = getParentAttribute(wja3o2vx622, pdfName3);
                if (hashMap.containsKey("UNDERLINE")) {
                    Object[][] objArr = (Object[][]) hashMap.get("UNDERLINE");
                    Object[] objArr2 = objArr[objArr.length - 1];
                    C6637HISPj7KHQ7 hISPj7KHQ72 = (C6637HISPj7KHQ7) objArr2[0];
                    float f = ((float[]) objArr2[1])[0];
                    if (!(parentAttribute2 instanceof PdfNumber)) {
                        setAttribute(pdfName2, new PdfNumber(f));
                    } else if (Float.compare(f, ((PdfNumber) parentAttribute2).floatValue()) != 0) {
                        setAttribute(pdfName2, new PdfNumber(f));
                    }
                    if (hISPj7KHQ72 != null) {
                        setColorAttribute(hISPj7KHQ72, parentAttribute3, pdfName3);
                    }
                }
                if (hashMap.containsKey("LINEHEIGHT")) {
                    float floatValue = ((Float) hashMap.get("LINEHEIGHT")).floatValue();
                    PdfName pdfName4 = PdfName.LINEHEIGHT;
                    PdfObject parentAttribute4 = getParentAttribute(wja3o2vx622, pdfName4);
                    if (!(parentAttribute4 instanceof PdfNumber)) {
                        setAttribute(pdfName4, new PdfNumber(floatValue));
                    } else if (Float.compare(((PdfNumber) parentAttribute4).floatValue(), floatValue) != 0) {
                        setAttribute(pdfName4, new PdfNumber(floatValue));
                    }
                }
            }
        }
    }

    private void writeAttributes(C6641OooO0OO oooO0OO) {
    }

    private void writeAttributes(C6762o00000Oo o00000oo) {
        if (o00000oo != null) {
            setAttribute(PdfName.O, PdfName.LAYOUT);
            if (o00000oo.o0000oO0.BsUTWEAMAI() > 0.0f) {
                setAttribute(PdfName.WIDTH, new PdfNumber(o00000oo.o0000oO0.BsUTWEAMAI()));
            }
            if (o00000oo.o0000oO0.Wja3o2vx62() > 0.0f) {
                setAttribute(PdfName.HEIGHT, new PdfNumber(o00000oo.o0000oO0.Wja3o2vx62()));
            }
            setAttribute(PdfName.BBOX, new PdfRectangle(o00000oo.o0000oO0));
        }
    }

    private void writeAttributes(Paragraph paragraph) {
        if (paragraph != null) {
            setAttribute(PdfName.O, PdfName.LAYOUT);
            if (Float.compare(paragraph.getSpacingBefore(), 0.0f) != 0) {
                setAttribute(PdfName.SPACEBEFORE, new PdfNumber(paragraph.getSpacingBefore()));
            }
            if (Float.compare(paragraph.getSpacingAfter(), 0.0f) != 0) {
                setAttribute(PdfName.SPACEAFTER, new PdfNumber(paragraph.getSpacingAfter()));
            }
            C6799Wja3o2vx62 wja3o2vx62 = (C6799Wja3o2vx62) getParent(true);
            PdfName pdfName = PdfName.COLOR;
            PdfObject parentAttribute = getParentAttribute(wja3o2vx62, pdfName);
            if (!(paragraph.getFont() == null || paragraph.getFont().R7N8DF4OVS() == null)) {
                setColorAttribute(paragraph.getFont().R7N8DF4OVS(), parentAttribute, pdfName);
            }
            PdfName pdfName2 = PdfName.TEXTINDENT;
            PdfObject parentAttribute2 = getParentAttribute(wja3o2vx62, pdfName2);
            if (Float.compare(paragraph.getFirstLineIndent(), 0.0f) != 0 && (!(parentAttribute2 instanceof PdfNumber) || Float.compare(((PdfNumber) parentAttribute2).floatValue(), new Float(paragraph.getFirstLineIndent()).floatValue()) != 0)) {
                setAttribute(pdfName2, new PdfNumber(paragraph.getFirstLineIndent()));
            }
            PdfName pdfName3 = PdfName.STARTINDENT;
            PdfObject parentAttribute3 = getParentAttribute(wja3o2vx62, pdfName3);
            if (parentAttribute3 instanceof PdfNumber) {
                if (Float.compare(((PdfNumber) parentAttribute3).floatValue(), paragraph.getIndentationLeft()) != 0) {
                    setAttribute(pdfName3, new PdfNumber(paragraph.getIndentationLeft()));
                }
            } else if (Math.abs(paragraph.getIndentationLeft()) > Float.MIN_VALUE) {
                setAttribute(pdfName3, new PdfNumber(paragraph.getIndentationLeft()));
            }
            PdfName pdfName4 = PdfName.ENDINDENT;
            PdfObject parentAttribute4 = getParentAttribute(wja3o2vx62, pdfName4);
            if (parentAttribute4 instanceof PdfNumber) {
                if (Float.compare(((PdfNumber) parentAttribute4).floatValue(), paragraph.getIndentationRight()) != 0) {
                    setAttribute(pdfName4, new PdfNumber(paragraph.getIndentationRight()));
                }
            } else if (Float.compare(paragraph.getIndentationRight(), 0.0f) != 0) {
                setAttribute(pdfName4, new PdfNumber(paragraph.getIndentationRight()));
            }
            setTextAlignAttribute(paragraph.getAlignment());
        }
    }

    private void writeAttributes(C6646OooO0oo oooO0oo) {
    }

    private void writeAttributes(ListItem listItem) {
        if (listItem != null) {
            PdfStructureElement pdfStructureElement = this.parent;
            PdfName pdfName = PdfName.STARTINDENT;
            PdfObject parentAttribute = getParentAttribute(pdfStructureElement, pdfName);
            if (parentAttribute instanceof PdfNumber) {
                if (Float.compare(((PdfNumber) parentAttribute).floatValue(), listItem.getIndentationLeft()) != 0) {
                    setAttribute(pdfName, new PdfNumber(listItem.getIndentationLeft()));
                }
            } else if (Math.abs(listItem.getIndentationLeft()) > Float.MIN_VALUE) {
                setAttribute(pdfName, new PdfNumber(listItem.getIndentationLeft()));
            }
            PdfStructureElement pdfStructureElement2 = this.parent;
            PdfName pdfName2 = PdfName.ENDINDENT;
            PdfObject parentAttribute2 = getParentAttribute(pdfStructureElement2, pdfName2);
            if (parentAttribute2 instanceof PdfNumber) {
                if (Float.compare(((PdfNumber) parentAttribute2).floatValue(), listItem.getIndentationRight()) != 0) {
                    setAttribute(pdfName2, new PdfNumber(listItem.getIndentationRight()));
                }
            } else if (Float.compare(listItem.getIndentationRight(), 0.0f) != 0) {
                setAttribute(pdfName2, new PdfNumber(listItem.getIndentationRight()));
            }
        }
    }

    private void writeAttributes(C6638OooO oooO) {
    }

    private void writeAttributes(C6647OooOO0 oooOO0) {
        if (oooOO0 != null) {
            PdfStructureElement pdfStructureElement = this.parent;
            PdfName pdfName = PdfName.STARTINDENT;
            PdfObject parentAttribute = getParentAttribute(pdfStructureElement, pdfName);
            if (parentAttribute instanceof PdfNumber) {
                if (Float.compare(((PdfNumber) parentAttribute).floatValue(), oooOO0.o0000OOo) != 0) {
                    setAttribute(pdfName, new PdfNumber(oooOO0.o0000OOo));
                }
            } else if (Math.abs(oooOO0.o0000OOo) > Float.MIN_VALUE) {
                setAttribute(pdfName, new PdfNumber(oooOO0.o0000OOo));
            }
        }
    }

    private void writeAttributes(C6771o0ooOO0 o0oooo0) {
        if (o0oooo0 != null) {
            setAttribute(PdfName.O, PdfName.TABLE);
            if (Float.compare(o0oooo0.o0000oO0, 0.0f) != 0) {
                setAttribute(PdfName.SPACEBEFORE, new PdfNumber(o0oooo0.o0000oO0));
            }
            if (Float.compare(o0oooo0.o0000oOO, 0.0f) != 0) {
                setAttribute(PdfName.SPACEAFTER, new PdfNumber(o0oooo0.o0000oOO));
            }
            float f = o0oooo0.o0000OO;
            if (f > 0.0f) {
                setAttribute(PdfName.HEIGHT, new PdfNumber(f));
            }
            float f2 = o0oooo0.o0000Oo;
            if (f2 > 0.0f) {
                setAttribute(PdfName.WIDTH, new PdfNumber(f2));
            }
        }
    }

    private void writeAttributes(oo000o oo000o) {
        if (oo000o != null) {
            setAttribute(PdfName.O, PdfName.TABLE);
        }
    }

    private void writeAttributes(o00Ooo o00ooo) {
        if (o00ooo != null) {
            setAttribute(PdfName.O, PdfName.TABLE);
            if (o00ooo.OooO0oo() != 1) {
                setAttribute(PdfName.COLSPAN, new PdfNumber(o00ooo.OooO0oo()));
            }
            if (o00ooo.OooOOoo() != 1) {
                setAttribute(PdfName.ROWSPAN, new PdfNumber(o00ooo.OooOOoo()));
            }
            ArrayList arrayList = o00ooo.o000O0O;
            if (arrayList != null) {
                PdfArray pdfArray = new PdfArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = ((C6770o00ooo) it2.next()).o000O00;
                    if (str != null) {
                        pdfArray.add((PdfObject) new PdfString(str));
                    }
                }
                if (!pdfArray.isEmpty()) {
                    setAttribute(PdfName.HEADERS, pdfArray);
                }
            }
            if (o00ooo.OooO0oO() > 0.0f) {
                setAttribute(PdfName.HEIGHT, new PdfNumber(o00ooo.OooO0oO()));
            }
            if (o00ooo.BsUTWEAMAI() > 0.0f) {
                setAttribute(PdfName.WIDTH, new PdfNumber(o00ooo.BsUTWEAMAI()));
            }
            C6637HISPj7KHQ7 hISPj7KHQ7 = o00ooo.o0000Oo;
            if (hISPj7KHQ7 != null) {
                setAttribute(PdfName.BACKGROUNDCOLOR, new PdfArray(new float[]{((float) hISPj7KHQ7.DxDJysLV5r()) / 255.0f, ((float) hISPj7KHQ7.eyd3OXAZgV()) / 255.0f, ((float) hISPj7KHQ7.Wja3o2vx62()) / 255.0f}));
            }
        }
    }

    private void writeAttributes(C6770o00ooo o00ooo) {
        if (o00ooo != null) {
            int i = o00ooo.o000Oo0;
            if (i != 0) {
                if (i == 1) {
                    setAttribute(PdfName.SCOPE, PdfName.ROW);
                } else if (i == 2) {
                    setAttribute(PdfName.SCOPE, PdfName.COLUMN);
                } else if (i == 3) {
                    setAttribute(PdfName.SCOPE, PdfName.BOTH);
                }
            }
            String str = o00ooo.o000O00;
            if (str != null) {
                setAttribute(PdfName.NAME, new PdfName(str));
            }
            writeAttributes((o00Ooo) o00ooo);
        }
    }

    private void writeAttributes(o0OOO0o o0ooo0o) {
        if (o0ooo0o != null) {
            setAttribute(PdfName.O, PdfName.TABLE);
        }
    }

    private void writeAttributes(o0ooOOo o0ooooo) {
    }

    private void writeAttributes(C6772o0ooOoO o0ooooo) {
    }

    private void writeAttributes(C6744OoooOoO ooooOoO) {
    }

    private void writeAttributes(C6635BsUTWEAMAI bsUTWEAMAI) {
    }
}
