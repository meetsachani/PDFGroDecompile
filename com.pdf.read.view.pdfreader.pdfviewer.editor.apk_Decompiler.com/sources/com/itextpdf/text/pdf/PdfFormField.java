package com.itextpdf.text.pdf;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.o000000O;

public class PdfFormField extends PdfAnnotation {
    public static final int FF_COMB = 16777216;
    public static final int FF_COMBO = 131072;
    public static final int FF_DONOTSCROLL = 8388608;
    public static final int FF_DONOTSPELLCHECK = 4194304;
    public static final int FF_EDIT = 262144;
    public static final int FF_FILESELECT = 1048576;
    public static final int FF_MULTILINE = 4096;
    public static final int FF_MULTISELECT = 2097152;
    public static final int FF_NO_EXPORT = 4;
    public static final int FF_NO_TOGGLE_TO_OFF = 16384;
    public static final int FF_PASSWORD = 8192;
    public static final int FF_PUSHBUTTON = 65536;
    public static final int FF_RADIO = 32768;
    public static final int FF_RADIOSINUNISON = 33554432;
    public static final int FF_READ_ONLY = 1;
    public static final int FF_REQUIRED = 2;
    public static final int FF_RICHTEXT = 33554432;
    public static final PdfName IF_SCALE_ALWAYS;
    public static final PdfName IF_SCALE_ANAMORPHIC;
    public static final PdfName IF_SCALE_BIGGER = PdfName.B;
    public static final PdfName IF_SCALE_NEVER = PdfName.N;
    public static final PdfName IF_SCALE_PROPORTIONAL = PdfName.P;
    public static final PdfName IF_SCALE_SMALLER = PdfName.S;
    public static final int MK_CAPTION_ABOVE = 3;
    public static final int MK_CAPTION_BELOW = 2;
    public static final int MK_CAPTION_LEFT = 5;
    public static final int MK_CAPTION_OVERLAID = 6;
    public static final int MK_CAPTION_RIGHT = 4;
    public static final int MK_NO_CAPTION = 1;
    public static final int MK_NO_ICON = 0;
    public static final boolean MULTILINE = true;
    public static final boolean PASSWORD = true;
    public static final boolean PLAINTEXT = false;
    public static final int Q_CENTER = 1;
    public static final int Q_LEFT = 0;
    public static final int Q_RIGHT = 2;
    public static final boolean SINGLELINE = false;
    static PdfName[] mergeTarget = {PdfName.FONT, PdfName.XOBJECT, PdfName.COLORSPACE, PdfName.PATTERN};
    protected ArrayList<PdfFormField> kids;
    protected PdfFormField parent;

    static {
        PdfName pdfName = PdfName.A;
        IF_SCALE_ALWAYS = pdfName;
        IF_SCALE_ANAMORPHIC = pdfName;
    }

    public PdfFormField(SJowARcXwM sJowARcXwM, float f, float f2, float f3, float f4, PdfAction pdfAction) {
        super(sJowARcXwM, f, f2, f3, f4, pdfAction);
        put(PdfName.TYPE, PdfName.ANNOT);
        put(PdfName.SUBTYPE, PdfName.WIDGET);
        this.annotation = true;
    }

    public static PdfFormField createButton(SJowARcXwM sJowARcXwM, int i) {
        PdfFormField pdfFormField = new PdfFormField(sJowARcXwM);
        pdfFormField.setButton(i);
        return pdfFormField;
    }

    public static PdfFormField createCheckBox(SJowARcXwM sJowARcXwM) {
        return createButton(sJowARcXwM, 0);
    }

    public static PdfFormField createChoice(SJowARcXwM sJowARcXwM, int i, PdfArray pdfArray, int i2) {
        PdfFormField pdfFormField = new PdfFormField(sJowARcXwM);
        pdfFormField.put(PdfName.FT, PdfName.CH);
        pdfFormField.put(PdfName.FF, new PdfNumber(i));
        pdfFormField.put(PdfName.OPT, pdfArray);
        if (i2 > 0) {
            pdfFormField.put(PdfName.TI, new PdfNumber(i2));
        }
        return pdfFormField;
    }

    public static PdfFormField createCombo(SJowARcXwM sJowARcXwM, boolean z, String[] strArr, int i) {
        return createChoice(sJowARcXwM, (z ? 262144 : 0) + 131072, processOptions(strArr), i);
    }

    public static PdfFormField createEmpty(SJowARcXwM sJowARcXwM) {
        return new PdfFormField(sJowARcXwM);
    }

    public static PdfFormField createList(SJowARcXwM sJowARcXwM, String[] strArr, int i) {
        return createChoice(sJowARcXwM, 0, processOptions(strArr), i);
    }

    public static PdfFormField createPushButton(SJowARcXwM sJowARcXwM) {
        return createButton(sJowARcXwM, 65536);
    }

    public static PdfFormField createRadioButton(SJowARcXwM sJowARcXwM, boolean z) {
        return createButton(sJowARcXwM, (z ? 16384 : 0) + 32768);
    }

    public static PdfFormField createSignature(SJowARcXwM sJowARcXwM) {
        PdfFormField pdfFormField = new PdfFormField(sJowARcXwM);
        pdfFormField.put(PdfName.FT, PdfName.SIG);
        return pdfFormField;
    }

    public static PdfFormField createTextField(SJowARcXwM sJowARcXwM, boolean z, boolean z2, int i) {
        PdfFormField pdfFormField = new PdfFormField(sJowARcXwM);
        pdfFormField.put(PdfName.FT, PdfName.TX);
        int i2 = 0;
        int i3 = z ? 4096 : 0;
        if (z2) {
            i2 = 8192;
        }
        pdfFormField.put(PdfName.FF, new PdfNumber(i3 + i2));
        if (i > 0) {
            pdfFormField.put(PdfName.MAXLEN, new PdfNumber(i));
        }
        return pdfFormField;
    }

    public static void mergeResources(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2, cWbN6pumKk cwbn6pumkk) {
        int i = 0;
        while (true) {
            PdfName[] pdfNameArr = mergeTarget;
            if (i < pdfNameArr.length) {
                PdfName pdfName = pdfNameArr[i];
                PdfDictionary asDict = pdfDictionary2.getAsDict(pdfName);
                if (asDict != null) {
                    PdfDictionary pdfDictionary3 = (PdfDictionary) o000000O.OooO0o(pdfDictionary.get(pdfName), pdfDictionary);
                    if (pdfDictionary3 == null) {
                        pdfDictionary3 = new PdfDictionary();
                    }
                    pdfDictionary3.mergeDifferent(asDict);
                    pdfDictionary.put(pdfName, pdfDictionary3);
                    if (cwbn6pumkk != null) {
                        cwbn6pumkk.Oooo0oO(pdfDictionary3);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static PdfArray processOptions(String[] strArr) {
        PdfArray pdfArray = new PdfArray();
        for (String pdfString : strArr) {
            pdfArray.add((PdfObject) new PdfString(pdfString, PdfObject.TEXT_UNICODE));
        }
        return pdfArray;
    }

    public static PdfAnnotation shallowDuplicate(PdfAnnotation pdfAnnotation) {
        PdfFormField pdfFormField;
        if (pdfAnnotation.isForm()) {
            PdfFormField pdfFormField2 = new PdfFormField(pdfAnnotation.writer);
            PdfFormField pdfFormField3 = (PdfFormField) pdfAnnotation;
            pdfFormField2.parent = pdfFormField3.parent;
            pdfFormField2.kids = pdfFormField3.kids;
            pdfFormField = pdfFormField2;
        } else {
            pdfFormField = pdfAnnotation.writer.OooOOOo((C6650OooOOO) null, (PdfName) pdfAnnotation.get(PdfName.SUBTYPE));
        }
        pdfFormField.merge(pdfAnnotation);
        pdfFormField.form = pdfAnnotation.form;
        pdfFormField.annotation = pdfAnnotation.annotation;
        pdfFormField.templates = pdfAnnotation.templates;
        return pdfFormField;
    }

    public void addKid(PdfFormField pdfFormField) {
        pdfFormField.parent = this;
        if (this.kids == null) {
            this.kids = new ArrayList<>();
        }
        this.kids.add(pdfFormField);
    }

    public ArrayList<PdfFormField> getKids() {
        return this.kids;
    }

    public PdfFormField getParent() {
        return this.parent;
    }

    public void setButton(int i) {
        put(PdfName.FT, PdfName.BTN);
        if (i != 0) {
            put(PdfName.FF, new PdfNumber(i));
        }
    }

    public void setDefaultValueAsName(String str) {
        put(PdfName.DV, new PdfName(str));
    }

    public void setDefaultValueAsString(String str) {
        put(PdfName.DV, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public int setFieldFlags(int i) {
        PdfName pdfName = PdfName.FF;
        PdfNumber pdfNumber = (PdfNumber) get(pdfName);
        int intValue = pdfNumber == null ? 0 : pdfNumber.intValue();
        put(pdfName, new PdfNumber(i | intValue));
        return intValue;
    }

    public void setFieldName(String str) {
        if (str != null) {
            put(PdfName.T, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
    }

    public void setMappingName(String str) {
        put(PdfName.TM, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setQuadding(int i) {
        put(PdfName.Q, new PdfNumber(i));
    }

    public void setRichValue(String str) {
        put(PdfName.RV, new PdfString(str));
    }

    public void setUsed() {
        this.used = true;
        PdfFormField pdfFormField = this.parent;
        if (pdfFormField != null) {
            put(PdfName.PARENT, pdfFormField.getIndirectReference());
        }
        if (this.kids != null) {
            PdfArray pdfArray = new PdfArray();
            for (int i = 0; i < this.kids.size(); i++) {
                pdfArray.add((PdfObject) this.kids.get(i).getIndirectReference());
            }
            put(PdfName.KIDS, pdfArray);
        }
        if (this.templates != null) {
            PdfDictionary pdfDictionary = new PdfDictionary();
            Iterator<C6762o00000Oo> it2 = this.templates.iterator();
            while (it2.hasNext()) {
                mergeResources(pdfDictionary, (PdfDictionary) it2.next().o0ooOO0());
            }
            put(PdfName.DR, pdfDictionary);
        }
    }

    public void setUserName(String str) {
        put(PdfName.TU, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setValue(PdfSignature pdfSignature) {
        put(PdfName.V, pdfSignature);
    }

    public void setValueAsName(String str) {
        put(PdfName.V, new PdfName(str));
    }

    public void setValueAsString(String str) {
        put(PdfName.V, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setWidget(C6650OooOOO oooOOO, PdfName pdfName) {
        put(PdfName.TYPE, PdfName.ANNOT);
        put(PdfName.SUBTYPE, PdfName.WIDGET);
        put(PdfName.RECT, new PdfRectangle(oooOOO));
        this.annotation = true;
        if (pdfName != null && !pdfName.equals(PdfAnnotation.HIGHLIGHT_INVERT)) {
            put(PdfName.H, pdfName);
        }
    }

    public static PdfFormField createCombo(SJowARcXwM sJowARcXwM, boolean z, String[][] strArr, int i) {
        return createChoice(sJowARcXwM, (z ? 262144 : 0) + 131072, processOptions(strArr), i);
    }

    public static PdfFormField createList(SJowARcXwM sJowARcXwM, String[][] strArr, int i) {
        return createChoice(sJowARcXwM, 0, processOptions(strArr), i);
    }

    public static PdfArray processOptions(String[][] strArr) {
        PdfArray pdfArray = new PdfArray();
        for (String[] strArr2 : strArr) {
            PdfArray pdfArray2 = new PdfArray((PdfObject) new PdfString(strArr2[0], PdfObject.TEXT_UNICODE));
            pdfArray2.add((PdfObject) new PdfString(strArr2[1], PdfObject.TEXT_UNICODE));
            pdfArray.add((PdfObject) pdfArray2);
        }
        return pdfArray;
    }

    public PdfFormField(SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM, (C6650OooOOO) null);
        this.form = true;
        this.annotation = false;
        this.role = PdfName.FORM;
    }

    public static void mergeResources(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2) {
        mergeResources(pdfDictionary, pdfDictionary2, (cWbN6pumKk) null);
    }
}
