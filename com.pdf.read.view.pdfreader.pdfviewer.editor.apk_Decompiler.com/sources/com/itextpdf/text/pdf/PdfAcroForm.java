package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;
import oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO0OO.C6713OooOo;
import oOOO0O0O.o0ooO0OO.C6720OooOoOO;
import oOOO0O0O.o0ooO0OO.C6738OoooO00;
import oOOO0O0O.o0ooO0OO.C6756R7N8DF4OVS;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.o000oOoO;

public class PdfAcroForm extends PdfDictionary {
    private PdfArray calculationOrder = new PdfArray();
    private PdfArray documentFields = new PdfArray();
    private HashSet<C6762o00000Oo> fieldTemplates = new HashSet<>();
    private int sigFlags = 0;
    private SJowARcXwM writer;

    public PdfAcroForm(SJowARcXwM sJowARcXwM) {
        this.writer = sJowARcXwM;
    }

    public void addCalculationOrder(PdfFormField pdfFormField) {
        this.calculationOrder.add((PdfObject) pdfFormField.getIndirectReference());
    }

    public PdfFormField addCheckBox(String str, String str2, boolean z, float f, float f2, float f3, float f4) {
        PdfFormField createCheckBox = PdfFormField.createCheckBox(this.writer);
        PdfFormField pdfFormField = createCheckBox;
        setCheckBoxParams(pdfFormField, str, str2, z, f, f2, f3, f4);
        drawCheckBoxAppearences(pdfFormField, str2, f, f2, f3, f4);
        addFormField(createCheckBox);
        return createCheckBox;
    }

    public PdfFormField addComboBox(String str, String[] strArr, String str2, boolean z, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        String[] strArr2 = strArr;
        PdfFormField createCombo = PdfFormField.createCombo(this.writer, z, strArr, 0);
        setChoiceParams(createCombo, str, str2, f2, f3, f4, f5);
        drawSingleLineOfText(createCombo, str2 == null ? strArr2[0] : str2, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createCombo);
        return createCombo;
    }

    public void addDocumentField(PdfIndirectReference pdfIndirectReference) {
        this.documentFields.add((PdfObject) pdfIndirectReference);
    }

    public void addFieldTemplates(HashSet<C6762o00000Oo> hashSet) {
        this.fieldTemplates.addAll(hashSet);
    }

    public void addFormField(PdfFormField pdfFormField) {
        this.writer.OyIbF7L6XB(pdfFormField);
    }

    public PdfFormField addHiddenField(String str, String str2) {
        PdfFormField createEmpty = PdfFormField.createEmpty(this.writer);
        createEmpty.setFieldName(str);
        createEmpty.setValueAsName(str2);
        addFormField(createEmpty);
        return createEmpty;
    }

    public PdfFormField addHtmlPostButton(String str, String str2, String str3, String str4, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        String str5 = str4;
        PdfFormField pdfFormField = new PdfFormField(this.writer, f2, f3, f4, f5, PdfAction.createSubmitForm(str4, (Object[]) null, 4));
        String str6 = str;
        String str7 = str3;
        setButtonParams(pdfFormField, 65536, str, str3);
        drawButton(pdfFormField, str2, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(pdfFormField);
        return pdfFormField;
    }

    public PdfFormField addMap(String str, String str2, String str3, o000oOoO o000oooo, float f, float f2, float f3, float f4) {
        String str4 = str3;
        PdfFormField pdfFormField = new PdfFormField(this.writer, f, f2, f3, f4, PdfAction.createSubmitForm(str3, (Object[]) null, 20));
        String str5 = str;
        setButtonParams(pdfFormField, 65536, str, (String) null);
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f3 - f, f4 - f2);
        o000oOoO o000oooo2 = o000oooo;
        o0OOO0o.eyd3OXAZgV(o000oooo);
        pdfFormField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, o0OOO0o);
        addFormField(pdfFormField);
        return pdfFormField;
    }

    public PdfFormField addMultiLineTextField(String str, String str2, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField createTextField = PdfFormField.createTextField(this.writer, true, false, 0);
        PdfFormField pdfFormField = createTextField;
        String str3 = str2;
        setTextFieldParams(pdfFormField, str3, str, f2, f3, f4, f5);
        drawMultiLineOfText(pdfFormField, str3, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createTextField);
        return createTextField;
    }

    public PdfFormField addRadioButton(PdfFormField pdfFormField, String str, float f, float f2, float f3, float f4) {
        PdfFormField createEmpty = PdfFormField.createEmpty(this.writer);
        createEmpty.setWidget(new C6650OooOOO(f, f2, f3, f4), PdfAnnotation.HIGHLIGHT_TOGGLE);
        if (((PdfName) pdfFormField.get(PdfName.V)).toString().substring(1).equals(str)) {
            createEmpty.setAppearanceState(str);
        } else {
            createEmpty.setAppearanceState("Off");
        }
        drawRadioAppearences(createEmpty, str, f, f2, f3, f4);
        pdfFormField.addKid(createEmpty);
        return createEmpty;
    }

    public void addRadioGroup(PdfFormField pdfFormField) {
        addFormField(pdfFormField);
    }

    public PdfFormField addResetButton(String str, String str2, String str3, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField pdfFormField = new PdfFormField(this.writer, f2, f3, f4, f5, PdfAction.createResetForm((Object[]) null, 0));
        String str4 = str;
        String str5 = str3;
        setButtonParams(pdfFormField, 65536, str, str3);
        drawButton(pdfFormField, str2, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(pdfFormField);
        return pdfFormField;
    }

    public PdfFormField addSelectList(String str, String[] strArr, String str2, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField createList = PdfFormField.createList(this.writer, strArr, 0);
        setChoiceParams(createList, str, str2, f2, f3, f4, f5);
        StringBuffer stringBuffer = new StringBuffer();
        for (String append : strArr) {
            stringBuffer.append(append);
            stringBuffer.append(10);
        }
        drawMultiLineOfText(createList, stringBuffer.toString(), hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createList);
        return createList;
    }

    public PdfFormField addSignature(String str, float f, float f2, float f3, float f4) {
        PdfFormField createSignature = PdfFormField.createSignature(this.writer);
        PdfFormField pdfFormField = createSignature;
        setSignatureParams(pdfFormField, str, f, f2, f3, f4);
        drawSignatureAppearences(pdfFormField, f, f2, f3, f4);
        addFormField(createSignature);
        return createSignature;
    }

    public PdfFormField addSingleLinePasswordField(String str, String str2, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField createTextField = PdfFormField.createTextField(this.writer, false, true, 0);
        PdfFormField pdfFormField = createTextField;
        String str3 = str2;
        setTextFieldParams(pdfFormField, str3, str, f2, f3, f4, f5);
        drawSingleLineOfText(pdfFormField, str3, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createTextField);
        return createTextField;
    }

    public PdfFormField addSingleLineTextField(String str, String str2, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField createTextField = PdfFormField.createTextField(this.writer, false, false, 0);
        PdfFormField pdfFormField = createTextField;
        String str3 = str2;
        setTextFieldParams(pdfFormField, str3, str, f2, f3, f4, f5);
        drawSingleLineOfText(pdfFormField, str3, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createTextField);
        return createTextField;
    }

    public void drawButton(PdfFormField pdfFormField, String str, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        double d;
        double d2;
        double d3;
        float f6 = f;
        float f7 = f4 - f2;
        float f8 = f5 - f3;
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f7, f8);
        double d4 = (double) 0.0f;
        double d5 = (double) f7;
        double d6 = (double) f8;
        if (d4 > d5) {
            d = d4;
            d2 = d5;
        } else {
            d2 = d4;
            d = d5;
        }
        if (d4 > d6) {
            d3 = d4;
        } else {
            d3 = d6;
            d6 = d4;
        }
        o0OOO0o.OoooO0();
        o0OOO0o.OoooOOO(new C6637HISPj7KHQ7(0, 0, 0));
        o0OOO0o.Ooooo0o(1.0f);
        o0OOO0o.OoooOoo(0);
        double d7 = d - d2;
        double d8 = d3 - d6;
        o0OOO0o.Oooo00o(d2, d6, d7, d8);
        o0OOO0o.o00o0O();
        o0OOO0o.Ooooo0o(1.0f);
        o0OOO0o.OoooOoo(0);
        o0OOO0o.OoooOO0(new C6637HISPj7KHQ7(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM));
        o0OOO0o.Oooo00o(d2 + 0.5d, d6 + 0.5d, d7 - 1.0d, d8 - 1.0d);
        o0OOO0o.OooOOo0();
        o0OOO0o.OoooOOO(new C6637HISPj7KHQ7(255, 255, 255));
        o0OOO0o.Ooooo0o(1.0f);
        o0OOO0o.OoooOoo(0);
        double d9 = d2 + 1.0d;
        double d10 = d6 + 1.0d;
        o0OOO0o.OooOoo(d9, d10);
        double d11 = d3 - 1.0d;
        o0OOO0o.OooOoO(d9, d11);
        double d12 = d - 1.0d;
        o0OOO0o.OooOoO(d12, d11);
        o0OOO0o.o00o0O();
        o0OOO0o.OoooOOO(new C6637HISPj7KHQ7(160, 160, 160));
        o0OOO0o.Ooooo0o(1.0f);
        o0OOO0o.OoooOoo(0);
        o0OOO0o.OooOoo(d9, d10);
        o0OOO0o.OooOoO(d12, d10);
        o0OOO0o.OooOoO(d12, d11);
        o0OOO0o.o00o0O();
        o0OOO0o.Oooo0o0();
        o0OOO0o.OooO0OO(false);
        o0OOO0o.OoooOOo(hISPj7KHQ7, f6);
        o0OOO0o.o00Oo0(1, str, (float) ((d7 / 2.0d) + d2), (float) (((d8 - ((double) f6)) / 2.0d) + d6));
        o0OOO0o.OooOOOo();
        o0OOO0o.Oooo0oO();
        pdfFormField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, o0OOO0o);
    }

    public void drawCheckBoxAppearences(PdfFormField pdfFormField, String str, float f, float f2, float f3, float f4) {
        try {
            HISPj7KHQ7 DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r("ZapfDingbats", "Cp1252", false, true, (byte[]) null, false);
            float f5 = f4 - f2;
            float f6 = f3 - f;
            C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f6, f5);
            C6738OoooO00 ooooO00 = (C6738OoooO00) o0OOO0o.OooOOoo();
            ooooO00.OoooOOo(DxDJysLV5r, f5);
            ooooO00.Oooo0o0();
            pdfFormField.setDefaultAppearanceString(ooooO00);
            o0OOO0o.OooOOO(f6, f5);
            o0OOO0o.OoooO0();
            o0OOO0o.Oooo0o0();
            o0OOO0o.OooO0OO(false);
            o0OOO0o.OoooOOo(DxDJysLV5r, f5);
            o0OOO0o.o00Oo0(1, "4", f6 / 2.0f, (f5 / 2.0f) - (0.3f * f5));
            o0OOO0o.OooOOOo();
            o0OOO0o.Oooo0oO();
            PdfName pdfName = PdfAnnotation.APPEARANCE_NORMAL;
            pdfFormField.setAppearance(pdfName, str, o0OOO0o);
            C6738OoooO00 o0OOO0o2 = C6738OoooO00.o0OOO0o(this.writer, f6, f5);
            o0OOO0o2.OooOOO(f6, f5);
            pdfFormField.setAppearance(pdfName, "Off", o0OOO0o2);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public void drawMultiLineOfText(PdfFormField pdfFormField, String str, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f6, f7);
        C6738OoooO00 ooooO00 = (C6738OoooO00) o0OOO0o.OooOOoo();
        ooooO00.OoooOOo(hISPj7KHQ7, f);
        ooooO00.Oooo0o0();
        pdfFormField.setDefaultAppearanceString(ooooO00);
        o0OOO0o.OooOOO(f6, f7);
        o0OOO0o.o0000OO0.DxDJysLV5r("/Tx BMC ");
        o0OOO0o.OoooO0();
        o0OOO0o.Oooo0(3.0f, 3.0f, f6 - 6.0f, f7 - 6.0f);
        o0OOO0o.OooO0o();
        o0OOO0o.OooOooo();
        o0OOO0o.OooO0OO(false);
        o0OOO0o.OoooOOo(hISPj7KHQ7, f);
        o0OOO0o.Oooo0o0();
        o0OOO0o.OooooOo(4.0f, 5.0f);
        StringTokenizer stringTokenizer = new StringTokenizer(str, "\n");
        while (stringTokenizer.hasMoreTokens()) {
            f7 -= 1.2f * f;
            o0OOO0o.o00Oo0(0, stringTokenizer.nextToken(), 3.0f, f7);
        }
        o0OOO0o.OooOOOo();
        o0OOO0o.Oooo0oO();
        o0OOO0o.o0000OO0.DxDJysLV5r("EMC ");
        pdfFormField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, o0OOO0o);
    }

    public void drawRadioAppearences(PdfFormField pdfFormField, String str, float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f5, f6);
        o0OOO0o.OooOOO0(f5, f6, true);
        PdfName pdfName = PdfAnnotation.APPEARANCE_NORMAL;
        pdfFormField.setAppearance(pdfName, str, o0OOO0o);
        C6738OoooO00 o0OOO0o2 = C6738OoooO00.o0OOO0o(this.writer, f5, f6);
        o0OOO0o2.OooOOO0(f5, f6, false);
        pdfFormField.setAppearance(pdfName, "Off", o0OOO0o2);
    }

    public void drawSignatureAppearences(PdfFormField pdfFormField, float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f5, f6);
        o0OOO0o.OoooOoO(1.0f);
        o0OOO0o.Oooo0(0.0f, 0.0f, f5, f6);
        o0OOO0o.OooOOo0();
        o0OOO0o.Oooo(new C6720OooOoOO(0.0f), false);
        C6756R7N8DF4OVS r7n8df4ovs = o0OOO0o.o0000OO0;
        r7n8df4ovs.Wja3o2vx62((double) 0.0f);
        r7n8df4ovs.DxDJysLV5r(" G");
        r7n8df4ovs.OooO0oo(o0OOO0o.o0000OoO);
        o0OOO0o.Ooooo0o(1.0f);
        o0OOO0o.Oooo0(0.5f, 0.5f, f5 - 0.5f, f6 - 0.5f);
        o0OOO0o.OooO();
        o0OOO0o.OoooO0();
        o0OOO0o.Oooo0(1.0f, 1.0f, f5 - 2.0f, f6 - 2.0f);
        o0OOO0o.OooO0o();
        o0OOO0o.OooOooo();
        o0OOO0o.Oooo0oO();
        pdfFormField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, o0OOO0o);
    }

    public void drawSingleLineOfText(PdfFormField pdfFormField, String str, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        C6738OoooO00 o0OOO0o = C6738OoooO00.o0OOO0o(this.writer, f6, f7);
        C6738OoooO00 ooooO00 = (C6738OoooO00) o0OOO0o.OooOOoo();
        ooooO00.OoooOOo(hISPj7KHQ7, f);
        ooooO00.Oooo0o0();
        pdfFormField.setDefaultAppearanceString(ooooO00);
        o0OOO0o.OooOOO(f6, f7);
        o0OOO0o.o0000OO0.DxDJysLV5r("/Tx BMC ");
        o0OOO0o.OoooO0();
        o0OOO0o.Oooo0(3.0f, 3.0f, f6 - 6.0f, f7 - 6.0f);
        o0OOO0o.OooO0o();
        o0OOO0o.OooOooo();
        o0OOO0o.OooO0OO(false);
        o0OOO0o.OoooOOo(hISPj7KHQ7, f);
        o0OOO0o.Oooo0o0();
        o0OOO0o.OooooOo(4.0f, (f7 / 2.0f) - (f * 0.3f));
        o0OOO0o.o0OoOo0(str);
        o0OOO0o.OooOOOo();
        o0OOO0o.Oooo0oO();
        o0OOO0o.o0000OO0.DxDJysLV5r("EMC ");
        pdfFormField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, o0OOO0o);
    }

    public PdfFormField getRadioGroup(String str, String str2, boolean z) {
        PdfFormField createRadioButton = PdfFormField.createRadioButton(this.writer, z);
        createRadioButton.setFieldName(str);
        createRadioButton.setValueAsName(str2);
        return createRadioButton;
    }

    public boolean isValid() {
        if (this.documentFields.size() == 0) {
            return false;
        }
        put(PdfName.FIELDS, this.documentFields);
        int i = this.sigFlags;
        if (i != 0) {
            put(PdfName.SIGFLAGS, new PdfNumber(i));
        }
        if (this.calculationOrder.size() > 0) {
            put(PdfName.CO, this.calculationOrder);
        }
        if (this.fieldTemplates.isEmpty()) {
            return true;
        }
        PdfDictionary pdfDictionary = new PdfDictionary();
        Iterator<C6762o00000Oo> it2 = this.fieldTemplates.iterator();
        while (it2.hasNext()) {
            PdfFormField.mergeResources(pdfDictionary, (PdfDictionary) it2.next().o0ooOO0());
        }
        put(PdfName.DR, pdfDictionary);
        put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
        PdfDictionary pdfDictionary2 = (PdfDictionary) pdfDictionary.get(PdfName.FONT);
        if (pdfDictionary2 != null) {
            for (C6713OooOo oooOo : this.writer.o000O000.values()) {
                if (pdfDictionary2.get(oooOo.Wja3o2vx62) != null) {
                    oooOo.OooO0O0 = false;
                }
            }
        }
        return true;
    }

    public void setButtonParams(PdfFormField pdfFormField, int i, String str, String str2) {
        pdfFormField.setButton(i);
        pdfFormField.setFlags(4);
        pdfFormField.setPage();
        pdfFormField.setFieldName(str);
        if (str2 != null) {
            pdfFormField.setValueAsString(str2);
        }
    }

    public void setCheckBoxParams(PdfFormField pdfFormField, String str, String str2, boolean z, float f, float f2, float f3, float f4) {
        pdfFormField.setWidget(new C6650OooOOO(f, f2, f3, f4), PdfAnnotation.HIGHLIGHT_TOGGLE);
        pdfFormField.setFieldName(str);
        if (z) {
            pdfFormField.setValueAsName(str2);
            pdfFormField.setAppearanceState(str2);
        } else {
            pdfFormField.setValueAsName("Off");
            pdfFormField.setAppearanceState("Off");
        }
        pdfFormField.setFlags(4);
        pdfFormField.setPage();
        pdfFormField.setBorderStyle(new PdfBorderDictionary(1.0f, 0));
    }

    public void setChoiceParams(PdfFormField pdfFormField, String str, String str2, float f, float f2, float f3, float f4) {
        pdfFormField.setWidget(new C6650OooOOO(f, f2, f3, f4), PdfAnnotation.HIGHLIGHT_INVERT);
        if (str2 != null) {
            pdfFormField.setValueAsString(str2);
            pdfFormField.setDefaultValueAsString(str2);
        }
        pdfFormField.setFieldName(str);
        pdfFormField.setFlags(4);
        pdfFormField.setPage();
        pdfFormField.setBorderStyle(new PdfBorderDictionary(2.0f, 0));
    }

    public void setNeedAppearances(boolean z) {
        put(PdfName.NEEDAPPEARANCES, new PdfBoolean(z));
    }

    public void setSigFlags(int i) {
        this.sigFlags = i | this.sigFlags;
    }

    public void setSignatureParams(PdfFormField pdfFormField, String str, float f, float f2, float f3, float f4) {
        pdfFormField.setWidget(new C6650OooOOO(f, f2, f3, f4), PdfAnnotation.HIGHLIGHT_INVERT);
        pdfFormField.setFieldName(str);
        pdfFormField.setFlags(4);
        pdfFormField.setPage();
        pdfFormField.setMKBorderColor(C6637HISPj7KHQ7.Wja3o2vx62);
        pdfFormField.setMKBackgroundColor(C6637HISPj7KHQ7.HISPj7KHQ7);
    }

    public void setTextFieldParams(PdfFormField pdfFormField, String str, String str2, float f, float f2, float f3, float f4) {
        pdfFormField.setWidget(new C6650OooOOO(f, f2, f3, f4), PdfAnnotation.HIGHLIGHT_INVERT);
        pdfFormField.setValueAsString(str);
        pdfFormField.setDefaultValueAsString(str);
        pdfFormField.setFieldName(str2);
        pdfFormField.setFlags(4);
        pdfFormField.setPage();
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 15, this);
        super.toPdf(sJowARcXwM, outputStream);
    }

    public PdfFormField addComboBox(String str, String[][] strArr, String str2, boolean z, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        String str3;
        String[][] strArr2 = strArr;
        PdfFormField createCombo = PdfFormField.createCombo(this.writer, z, strArr, 0);
        setChoiceParams(createCombo, str, str2, f2, f3, f4, f5);
        int length = strArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str3 = null;
                break;
            }
            String[] strArr3 = strArr2[i];
            String str4 = str2;
            if (strArr3[0].equals(str2)) {
                str3 = strArr3[1];
                break;
            }
            i++;
        }
        if (str3 == null) {
            str3 = strArr2[0][1];
        }
        drawSingleLineOfText(createCombo, str3, hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createCombo);
        return createCombo;
    }

    public PdfFormField addSelectList(String str, String[][] strArr, String str2, HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3, float f4, float f5) {
        PdfFormField createList = PdfFormField.createList(this.writer, strArr, 0);
        setChoiceParams(createList, str, str2, f2, f3, f4, f5);
        StringBuffer stringBuffer = new StringBuffer();
        for (String[] strArr2 : strArr) {
            stringBuffer.append(strArr2[1]);
            stringBuffer.append(10);
        }
        drawMultiLineOfText(createList, stringBuffer.toString(), hISPj7KHQ7, f, f2, f3, f4, f5);
        addFormField(createList);
        return createList;
    }
}
