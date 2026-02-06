package com.itextpdf.text.pdf;

import java.io.IOException;
import java.util.ArrayList;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.o00Oo0;

public class PdfLayer extends PdfDictionary implements o00Oo0 {
    protected ArrayList<PdfLayer> children;
    private boolean on = true;
    private boolean onPanel = true;
    protected PdfLayer parent;
    protected PdfIndirectReference ref;
    protected String title;

    public PdfLayer(String str) {
        this.title = str;
    }

    public static PdfLayer createTitle(String str, SJowARcXwM sJowARcXwM) {
        if (str != null) {
            PdfLayer pdfLayer = new PdfLayer(str);
            sJowARcXwM.Oooo0(pdfLayer);
            return pdfLayer;
        }
        throw new NullPointerException(C6665HISPj7KHQ7.Wja3o2vx62("title.cannot.be.null", new Object[0]));
    }

    private PdfDictionary getUsage() {
        PdfName pdfName = PdfName.USAGE;
        PdfDictionary asDict = getAsDict(pdfName);
        if (asDict != null) {
            return asDict;
        }
        PdfDictionary pdfDictionary = new PdfDictionary();
        put(pdfName, pdfDictionary);
        return pdfDictionary;
    }

    public void addChild(PdfLayer pdfLayer) {
        if (pdfLayer.parent == null) {
            pdfLayer.parent = this;
            if (this.children == null) {
                this.children = new ArrayList<>();
            }
            this.children.add(pdfLayer);
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.layer.1.already.has.a.parent", pdfLayer.getAsString(PdfName.NAME).toUnicodeString()));
    }

    public ArrayList<PdfLayer> getChildren() {
        return this.children;
    }

    public PdfLayer getParent() {
        return this.parent;
    }

    public PdfObject getPdfObject() {
        return this;
    }

    public PdfIndirectReference getRef() {
        return this.ref;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isOn() {
        return this.on;
    }

    public boolean isOnPanel() {
        return this.onPanel;
    }

    public void setCreatorInfo(String str, String str2) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.CREATOR, new PdfString(str, PdfObject.TEXT_UNICODE));
        pdfDictionary.put(PdfName.SUBTYPE, new PdfName(str2));
        usage.put(PdfName.CREATORINFO, pdfDictionary);
    }

    public void setExport(boolean z) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.EXPORTSTATE, z ? PdfName.ON : PdfName.OFF);
        usage.put(PdfName.EXPORT, pdfDictionary);
    }

    public void setLanguage(String str, boolean z) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.LANG, new PdfString(str, PdfObject.TEXT_UNICODE));
        if (z) {
            pdfDictionary.put(PdfName.PREFERRED, PdfName.ON);
        }
        usage.put(PdfName.LANGUAGE, pdfDictionary);
    }

    public void setName(String str) {
        put(PdfName.NAME, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setOn(boolean z) {
        this.on = z;
    }

    public void setOnPanel(boolean z) {
        this.onPanel = z;
    }

    public void setPageElement(String str) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.SUBTYPE, new PdfName(str));
        usage.put(PdfName.PAGEELEMENT, pdfDictionary);
    }

    public void setPrint(String str, boolean z) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.SUBTYPE, new PdfName(str));
        pdfDictionary.put(PdfName.PRINTSTATE, z ? PdfName.ON : PdfName.OFF);
        usage.put(PdfName.PRINT, pdfDictionary);
    }

    public void setRef(PdfIndirectReference pdfIndirectReference) {
        this.ref = pdfIndirectReference;
    }

    public void setUser(String str, String... strArr) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.TYPE, new PdfName(str));
        PdfArray pdfArray = new PdfArray();
        for (String pdfString : strArr) {
            pdfArray.add((PdfObject) new PdfString(pdfString, PdfObject.TEXT_UNICODE));
        }
        usage.put(PdfName.NAME, pdfArray);
        usage.put(PdfName.USER, pdfDictionary);
    }

    public void setView(boolean z) {
        PdfDictionary usage = getUsage();
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(PdfName.VIEWSTATE, z ? PdfName.ON : PdfName.OFF);
        usage.put(PdfName.VIEW, pdfDictionary);
    }

    public void setZoom(float f, float f2) {
        if (f > 0.0f || f2 >= 0.0f) {
            PdfDictionary usage = getUsage();
            PdfDictionary pdfDictionary = new PdfDictionary();
            if (f > 0.0f) {
                pdfDictionary.put(PdfName.MIN_LOWER_CASE, new PdfNumber(f));
            }
            if (f2 >= 0.0f) {
                pdfDictionary.put(PdfName.MAX_LOWER_CASE, new PdfNumber(f2));
            }
            usage.put(PdfName.ZOOM, pdfDictionary);
        }
    }

    public PdfLayer(String str, SJowARcXwM sJowARcXwM) throws IOException {
        super(PdfName.OCG);
        setName(str);
        if (sJowARcXwM instanceof cWbN6pumKk) {
            this.ref = sJowARcXwM.OooO(this).HISPj7KHQ7();
        } else {
            this.ref = sJowARcXwM.o0000Oo.BsUTWEAMAI();
        }
        sJowARcXwM.Oooo0(this);
    }
}
