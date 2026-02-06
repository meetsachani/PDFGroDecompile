package com.itextpdf.text.pdf;

import com.itextpdf.awt.geom.AffineTransform;
import com.itextpdf.text.AccessibleElementId;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.HashSet;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6705OooOO0o;
import oOOO0O0O.o0ooO0OO.C6711OooOOo0;
import oOOO0O0O.o0ooO0OO.C6720OooOoOO;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.o000oOoO;
import oOOO0O0O.o0ooO0OO.o00Oo0;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class PdfAnnotation extends PdfDictionary implements C6798HISPj7KHQ7 {
    public static final PdfName AA_BLUR = PdfName.BL;
    public static final PdfName AA_DOWN;
    public static final PdfName AA_ENTER = PdfName.E;
    public static final PdfName AA_EXIT = PdfName.X;
    public static final PdfName AA_FOCUS = PdfName.FO;
    public static final PdfName AA_JS_CHANGE = PdfName.V;
    public static final PdfName AA_JS_FORMAT = PdfName.F;
    public static final PdfName AA_JS_KEY = PdfName.K;
    public static final PdfName AA_JS_OTHER_CHANGE = PdfName.C;
    public static final PdfName AA_UP = PdfName.U;
    public static final PdfName APPEARANCE_DOWN;
    public static final PdfName APPEARANCE_NORMAL;
    public static final PdfName APPEARANCE_ROLLOVER = PdfName.R;
    public static final int FLAGS_HIDDEN = 2;
    public static final int FLAGS_INVISIBLE = 1;
    public static final int FLAGS_LOCKED = 128;
    public static final int FLAGS_LOCKEDCONTENTS = 512;
    public static final int FLAGS_NOROTATE = 16;
    public static final int FLAGS_NOVIEW = 32;
    public static final int FLAGS_NOZOOM = 8;
    public static final int FLAGS_PRINT = 4;
    public static final int FLAGS_READONLY = 64;
    public static final int FLAGS_TOGGLENOVIEW = 256;
    public static final PdfName HIGHLIGHT_INVERT = PdfName.I;
    public static final PdfName HIGHLIGHT_NONE;
    public static final PdfName HIGHLIGHT_OUTLINE = PdfName.O;
    public static final PdfName HIGHLIGHT_PUSH = PdfName.P;
    public static final PdfName HIGHLIGHT_TOGGLE = PdfName.T;
    public static final int MARKUP_HIGHLIGHT = 0;
    public static final int MARKUP_SQUIGGLY = 3;
    public static final int MARKUP_STRIKEOUT = 2;
    public static final int MARKUP_UNDERLINE = 1;
    protected HashMap<PdfName, PdfObject> accessibleAttributes = null;
    protected boolean annotation = true;
    protected boolean form = false;
    private AccessibleElementId id = null;
    private int placeInPage = -1;
    protected PdfIndirectReference reference;
    protected PdfName role = null;
    protected HashSet<C6762o00000Oo> templates;
    protected boolean used = false;
    protected SJowARcXwM writer;

    static {
        PdfName pdfName = PdfName.N;
        HIGHLIGHT_NONE = pdfName;
        APPEARANCE_NORMAL = pdfName;
        PdfName pdfName2 = PdfName.D;
        APPEARANCE_DOWN = pdfName2;
        AA_DOWN = pdfName2;
    }

    public PdfAnnotation(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO) {
        this.writer = sJowARcXwM;
        if (oooOOO != null) {
            put(PdfName.RECT, new PdfRectangle(oooOOO));
        }
    }

    public static PdfAnnotation createFileAttachment(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, byte[] bArr, String str2, String str3) throws IOException {
        return createFileAttachment(sJowARcXwM, oooOOO, str, PdfFileSpecification.fileEmbedded(sJowARcXwM, str2, str3, bArr));
    }

    public static PdfAnnotation createFreeText(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, o000oOoO o000oooo) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.FREETEXT);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        OooOOOo.setDefaultAppearanceString(o000oooo);
        return OooOOOo;
    }

    public static PdfAnnotation createInk(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, float[][] fArr) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.INK);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        PdfArray pdfArray = new PdfArray();
        for (float[] fArr2 : fArr) {
            PdfArray pdfArray2 = new PdfArray();
            for (float pdfNumber : fArr2) {
                pdfArray2.add((PdfObject) new PdfNumber(pdfNumber));
            }
            pdfArray.add((PdfObject) pdfArray2);
        }
        OooOOOo.put(PdfName.INKLIST, pdfArray);
        return OooOOOo;
    }

    public static PdfAnnotation createLine(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, float f, float f2, float f3, float f4) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.LINE);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        PdfArray pdfArray = new PdfArray((PdfObject) new PdfNumber(f));
        pdfArray.add((PdfObject) new PdfNumber(f2));
        pdfArray.add((PdfObject) new PdfNumber(f3));
        pdfArray.add((PdfObject) new PdfNumber(f4));
        OooOOOo.put(PdfName.L, pdfArray);
        return OooOOOo;
    }

    public static PdfAnnotation createLink(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, PdfName pdfName) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.LINK);
        if (!pdfName.equals(HIGHLIGHT_INVERT)) {
            OooOOOo.put(PdfName.H, pdfName);
        }
        return OooOOOo;
    }

    public static PdfAnnotation createMarkup(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, int i, float[] fArr) {
        PdfName pdfName = PdfName.HIGHLIGHT;
        if (i == 1) {
            pdfName = PdfName.UNDERLINE;
        } else if (i == 2) {
            pdfName = PdfName.STRIKEOUT;
        } else if (i == 3) {
            pdfName = PdfName.SQUIGGLY;
        }
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, pdfName);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        PdfArray pdfArray = new PdfArray();
        for (float pdfNumber : fArr) {
            pdfArray.add((PdfObject) new PdfNumber(pdfNumber));
        }
        OooOOOo.put(PdfName.QUADPOINTS, pdfArray);
        return OooOOOo;
    }

    public static PdfAnnotation createPolygonPolyline(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, boolean z, PdfArray pdfArray) {
        PdfAnnotation OooOOOo = z ? sJowARcXwM.OooOOOo(oooOOO, PdfName.POLYGON) : sJowARcXwM.OooOOOo(oooOOO, PdfName.POLYLINE);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        OooOOOo.put(PdfName.VERTICES, new PdfArray(pdfArray));
        return OooOOOo;
    }

    public static PdfAnnotation createPopup(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, boolean z) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.POPUP);
        if (str != null) {
            OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
        if (z) {
            OooOOOo.put(PdfName.OPEN, PdfBoolean.PDFTRUE);
        }
        return OooOOOo;
    }

    public static PdfAnnotation createScreen(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, PdfFileSpecification pdfFileSpecification, String str2, boolean z) throws IOException {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.SCREEN);
        OooOOOo.put(PdfName.F, new PdfNumber(4));
        OooOOOo.put(PdfName.TYPE, PdfName.ANNOT);
        OooOOOo.setPage();
        PdfIndirectReference HISPj7KHQ7 = sJowARcXwM.OooO(PdfAction.rendition(str, pdfFileSpecification, str2, OooOOOo.getIndirectReference())).HISPj7KHQ7();
        if (z) {
            PdfDictionary pdfDictionary = new PdfDictionary();
            pdfDictionary.put(new PdfName("PV"), HISPj7KHQ7);
            OooOOOo.put(PdfName.AA, pdfDictionary);
        }
        OooOOOo.put(PdfName.A, HISPj7KHQ7);
        return OooOOOo;
    }

    public static PdfAnnotation createSquareCircle(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, boolean z) {
        PdfAnnotation OooOOOo = z ? sJowARcXwM.OooOOOo(oooOOO, PdfName.SQUARE) : sJowARcXwM.OooOOOo(oooOOO, PdfName.CIRCLE);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        return OooOOOo;
    }

    public static PdfAnnotation createStamp(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, String str2) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.STAMP);
        OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        OooOOOo.put(PdfName.NAME, new PdfName(str2));
        return OooOOOo;
    }

    public static PdfAnnotation createText(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, String str2, boolean z, String str3) {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.TEXT);
        if (str != null) {
            OooOOOo.put(PdfName.T, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
        if (str2 != null) {
            OooOOOo.put(PdfName.CONTENTS, new PdfString(str2, PdfObject.TEXT_UNICODE));
        }
        if (z) {
            OooOOOo.put(PdfName.OPEN, PdfBoolean.PDFTRUE);
        }
        if (str3 != null) {
            OooOOOo.put(PdfName.NAME, new PdfName(str3));
        }
        return OooOOOo;
    }

    public static PdfArray getMKColor(C6637HISPj7KHQ7 hISPj7KHQ7) {
        PdfArray pdfArray = new PdfArray();
        int R7N8DF4OVS = C6711OooOOo0.R7N8DF4OVS(hISPj7KHQ7);
        if (R7N8DF4OVS == 1) {
            pdfArray.add((PdfObject) new PdfNumber(((C6720OooOoOO) hISPj7KHQ7).SJowARcXwM()));
        } else if (R7N8DF4OVS == 2) {
            C6705OooOO0o oooOO0o = (C6705OooOO0o) hISPj7KHQ7;
            pdfArray.add((PdfObject) new PdfNumber(oooOO0o.DxDJysLV5r));
            pdfArray.add((PdfObject) new PdfNumber(oooOO0o.BsUTWEAMAI));
            pdfArray.add((PdfObject) new PdfNumber(oooOO0o.R7N8DF4OVS));
            pdfArray.add((PdfObject) new PdfNumber(oooOO0o.cWbN6pumKk));
        } else if (R7N8DF4OVS == 3 || R7N8DF4OVS == 4 || R7N8DF4OVS == 5) {
            throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("separations.patterns.and.shadings.are.not.allowed.in.mk.dictionary", new Object[0]));
        } else {
            pdfArray.add((PdfObject) new PdfNumber(((float) hISPj7KHQ7.DxDJysLV5r()) / 255.0f));
            pdfArray.add((PdfObject) new PdfNumber(((float) hISPj7KHQ7.eyd3OXAZgV()) / 255.0f));
            pdfArray.add((PdfObject) new PdfNumber(((float) hISPj7KHQ7.Wja3o2vx62()) / 255.0f));
        }
        return pdfArray;
    }

    public void applyCTM(AffineTransform affineTransform) {
        PdfName pdfName = PdfName.RECT;
        PdfArray asArray = getAsArray(pdfName);
        if (asArray != null) {
            put(pdfName, (asArray.size() == 4 ? new PdfRectangle(asArray.getAsNumber(0).floatValue(), asArray.getAsNumber(1).floatValue(), asArray.getAsNumber(2).floatValue(), asArray.getAsNumber(3).floatValue()) : new PdfRectangle(asArray.getAsNumber(0).floatValue(), asArray.getAsNumber(1).floatValue())).transform(affineTransform));
        }
    }

    public PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap<PdfName, PdfObject> hashMap = this.accessibleAttributes;
        if (hashMap != null) {
            return hashMap.get(pdfName);
        }
        return null;
    }

    public HashMap<PdfName, PdfObject> getAccessibleAttributes() {
        return this.accessibleAttributes;
    }

    public AccessibleElementId getId() {
        if (this.id == null) {
            this.id = new AccessibleElementId();
        }
        return this.id;
    }

    public PdfIndirectReference getIndirectReference() {
        if (this.reference == null) {
            this.reference = this.writer.o0000Oo.BsUTWEAMAI();
        }
        return this.reference;
    }

    public PdfDictionary getMK() {
        PdfName pdfName = PdfName.MK;
        PdfDictionary pdfDictionary = (PdfDictionary) get(pdfName);
        if (pdfDictionary != null) {
            return pdfDictionary;
        }
        PdfDictionary pdfDictionary2 = new PdfDictionary();
        put(pdfName, pdfDictionary2);
        return pdfDictionary2;
    }

    public int getPlaceInPage() {
        return this.placeInPage;
    }

    public PdfName getRole() {
        return this.role;
    }

    public HashSet<C6762o00000Oo> getTemplates() {
        return this.templates;
    }

    public boolean isAnnotation() {
        return this.annotation;
    }

    public boolean isForm() {
        return this.form;
    }

    public boolean isInline() {
        return false;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.accessibleAttributes == null) {
            this.accessibleAttributes = new HashMap<>();
        }
        this.accessibleAttributes.put(pdfName, pdfObject);
    }

    public void setAction(PdfAction pdfAction) {
        put(PdfName.A, pdfAction);
    }

    public void setAdditionalActions(PdfName pdfName, PdfAction pdfAction) {
        PdfName pdfName2 = PdfName.AA;
        PdfObject pdfObject = get(pdfName2);
        PdfDictionary pdfDictionary = (pdfObject == null || !pdfObject.isDictionary()) ? new PdfDictionary() : (PdfDictionary) pdfObject;
        pdfDictionary.put(pdfName, pdfAction);
        put(pdfName2, pdfDictionary);
    }

    public void setAppearance(PdfName pdfName, C6762o00000Oo o00000oo) {
        PdfName pdfName2 = PdfName.AP;
        PdfDictionary pdfDictionary = (PdfDictionary) get(pdfName2);
        if (pdfDictionary == null) {
            pdfDictionary = new PdfDictionary();
        }
        pdfDictionary.put(pdfName, o00000oo.o00oO0O());
        put(pdfName2, pdfDictionary);
        if (this.form) {
            if (this.templates == null) {
                this.templates = new HashSet<>();
            }
            this.templates.add(o00000oo);
        }
    }

    public void setAppearanceState(String str) {
        if (str == null) {
            remove(PdfName.AS);
        } else {
            put(PdfName.AS, new PdfName(str));
        }
    }

    public void setBorder(PdfBorderArray pdfBorderArray) {
        put(PdfName.BORDER, pdfBorderArray);
    }

    public void setBorderStyle(PdfBorderDictionary pdfBorderDictionary) {
        put(PdfName.BS, pdfBorderDictionary);
    }

    public void setColor(C6637HISPj7KHQ7 hISPj7KHQ7) {
        put(PdfName.C, new PdfColor(hISPj7KHQ7));
    }

    public void setDefaultAppearanceString(o000oOoO o000oooo) {
        byte[] OooOOOo = o000oooo.o0000OO0.OooOOOo();
        int length = OooOOOo.length;
        for (int i = 0; i < length; i++) {
            if (OooOOOo[i] == 10) {
                OooOOOo[i] = 32;
            }
        }
        put(PdfName.DA, new PdfString(OooOOOo));
    }

    public void setFlags(int i) {
        if (i == 0) {
            remove(PdfName.F);
        } else {
            put(PdfName.F, new PdfNumber(i));
        }
    }

    public void setHighlighting(PdfName pdfName) {
        if (pdfName.equals(HIGHLIGHT_INVERT)) {
            remove(PdfName.H);
        } else {
            put(PdfName.H, pdfName);
        }
    }

    public void setId(AccessibleElementId accessibleElementId) {
        this.id = accessibleElementId;
    }

    public void setLayer(o00Oo0 o00oo0) {
        put(PdfName.OC, o00oo0.getRef());
    }

    public void setMKAlternateCaption(String str) {
        getMK().put(PdfName.AC, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setMKAlternateIcon(C6762o00000Oo o00000oo) {
        getMK().put(PdfName.IX, o00000oo.o00oO0O());
    }

    public void setMKBackgroundColor(C6637HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 == null) {
            getMK().remove(PdfName.BG);
        } else {
            getMK().put(PdfName.BG, getMKColor(hISPj7KHQ7));
        }
    }

    public void setMKBorderColor(C6637HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 == null) {
            getMK().remove(PdfName.BC);
        } else {
            getMK().put(PdfName.BC, getMKColor(hISPj7KHQ7));
        }
    }

    public void setMKIconFit(PdfName pdfName, PdfName pdfName2, float f, float f2, boolean z) {
        PdfDictionary pdfDictionary = new PdfDictionary();
        PdfName pdfName3 = PdfName.A;
        if (!pdfName.equals(pdfName3)) {
            pdfDictionary.put(PdfName.SW, pdfName);
        }
        if (!pdfName2.equals(PdfName.P)) {
            pdfDictionary.put(PdfName.S, pdfName2);
        }
        if (!(f == 0.5f && f2 == 0.5f)) {
            PdfArray pdfArray = new PdfArray((PdfObject) new PdfNumber(f));
            pdfArray.add((PdfObject) new PdfNumber(f2));
            pdfDictionary.put(pdfName3, pdfArray);
        }
        if (z) {
            pdfDictionary.put(PdfName.FB, PdfBoolean.PDFTRUE);
        }
        getMK().put(PdfName.IF, pdfDictionary);
    }

    public void setMKNormalCaption(String str) {
        getMK().put(PdfName.CA, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setMKNormalIcon(C6762o00000Oo o00000oo) {
        getMK().put(PdfName.I, o00000oo.o00oO0O());
    }

    public void setMKRolloverCaption(String str) {
        getMK().put(PdfName.RC, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setMKRolloverIcon(C6762o00000Oo o00000oo) {
        getMK().put(PdfName.RI, o00000oo.o00oO0O());
    }

    public void setMKRotation(int i) {
        C5436HISPj7KHQ7.OooO0o0(i, getMK(), PdfName.R);
    }

    public void setMKTextPosition(int i) {
        C5436HISPj7KHQ7.OooO0o0(i, getMK(), PdfName.TP);
    }

    public void setName(String str) {
        put(PdfName.NM, new PdfString(str));
    }

    public void setPage(int i) {
        put(PdfName.P, this.writer.OooOoo0(i));
    }

    public void setPlaceInPage(int i) {
        this.placeInPage = i;
    }

    public void setPopup(PdfAnnotation pdfAnnotation) {
        put(PdfName.POPUP, pdfAnnotation.getIndirectReference());
        pdfAnnotation.put(PdfName.PARENT, getIndirectReference());
    }

    public void setRole(PdfName pdfName) {
        this.role = pdfName;
    }

    public void setRotate(int i) {
        put(PdfName.ROTATE, new PdfNumber(i));
    }

    public void setTitle(String str) {
        if (str == null) {
            remove(PdfName.T);
        } else {
            put(PdfName.T, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
    }

    public void setUsed() {
        this.used = true;
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 13, this);
        super.toPdf(sJowARcXwM, outputStream);
    }

    public static PdfAnnotation createFileAttachment(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, String str, PdfFileSpecification pdfFileSpecification) throws IOException {
        PdfAnnotation OooOOOo = sJowARcXwM.OooOOOo(oooOOO, PdfName.FILEATTACHMENT);
        if (str != null) {
            OooOOOo.put(PdfName.CONTENTS, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
        OooOOOo.put(PdfName.FS, pdfFileSpecification.getReference());
        return OooOOOo;
    }

    public void setPage() {
        PdfName pdfName = PdfName.P;
        SJowARcXwM sJowARcXwM = this.writer;
        put(pdfName, sJowARcXwM.OooOoo0(sJowARcXwM.o0000o0O));
    }

    public static PdfAnnotation createLink(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, PdfName pdfName, PdfAction pdfAction) {
        PdfAnnotation createLink = createLink(sJowARcXwM, oooOOO, pdfName);
        createLink.putEx(PdfName.A, pdfAction);
        return createLink;
    }

    public static PdfAnnotation createLink(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, PdfName pdfName, String str) {
        PdfAnnotation createLink = createLink(sJowARcXwM, oooOOO, pdfName);
        createLink.put(PdfName.DEST, new PdfString(str, PdfObject.TEXT_UNICODE));
        return createLink;
    }

    public static PdfAnnotation createLink(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO, PdfName pdfName, int i, PdfDestination pdfDestination) {
        PdfAnnotation createLink = createLink(sJowARcXwM, oooOOO, pdfName);
        PdfIndirectReference OooOoo0 = sJowARcXwM.OooOoo0(i);
        PdfDestination pdfDestination2 = new PdfDestination(pdfDestination);
        pdfDestination2.addPage(OooOoo0);
        createLink.put(PdfName.DEST, pdfDestination2);
        return createLink;
    }

    public void setAppearance(PdfName pdfName, String str, C6762o00000Oo o00000oo) {
        PdfDictionary pdfDictionary;
        PdfName pdfName2 = PdfName.AP;
        PdfDictionary pdfDictionary2 = (PdfDictionary) get(pdfName2);
        if (pdfDictionary2 == null) {
            pdfDictionary2 = new PdfDictionary();
        }
        PdfObject pdfObject = pdfDictionary2.get(pdfName);
        if (pdfObject == null || !pdfObject.isDictionary()) {
            pdfDictionary = new PdfDictionary();
        } else {
            pdfDictionary = (PdfDictionary) pdfObject;
        }
        pdfDictionary.put(new PdfName(str), o00000oo.o00oO0O());
        pdfDictionary2.put(pdfName, pdfDictionary);
        put(pdfName2, pdfDictionary2);
        if (this.form) {
            if (this.templates == null) {
                this.templates = new HashSet<>();
            }
            this.templates.add(o00000oo);
        }
    }

    public PdfAnnotation(SJowARcXwM sJowARcXwM, float f, float f2, float f3, float f4, PdfString pdfString, PdfString pdfString2) {
        this.writer = sJowARcXwM;
        put(PdfName.SUBTYPE, PdfName.TEXT);
        put(PdfName.T, pdfString);
        put(PdfName.RECT, new PdfRectangle(f, f2, f3, f4));
        put(PdfName.CONTENTS, pdfString2);
    }

    public PdfAnnotation(SJowARcXwM sJowARcXwM, float f, float f2, float f3, float f4, PdfAction pdfAction) {
        this.writer = sJowARcXwM;
        put(PdfName.SUBTYPE, PdfName.LINK);
        put(PdfName.RECT, new PdfRectangle(f, f2, f3, f4));
        put(PdfName.A, pdfAction);
        put(PdfName.BORDER, new PdfBorderArray(0.0f, 0.0f, 0.0f));
        put(PdfName.C, new PdfColor(0, 0, 255));
    }
}
