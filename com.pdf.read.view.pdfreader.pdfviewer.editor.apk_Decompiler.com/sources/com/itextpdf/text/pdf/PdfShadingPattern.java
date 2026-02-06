package com.itextpdf.text.pdf;

import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6707OooOOO0;
import oOOO0O0O.o0ooO0OO.o00000;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

public class PdfShadingPattern extends PdfDictionary {
    protected float[] matrix = {1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    protected PdfName patternName;
    protected PdfIndirectReference patternReference;
    protected o00000 shading;
    protected SJowARcXwM writer;

    public PdfShadingPattern(o00000 o00000) {
        throw null;
    }

    public void addToBody() throws IOException {
        put(PdfName.SHADING, getShadingReference());
        put(PdfName.MATRIX, new PdfArray(this.matrix));
        this.writer.OooOO0(this, getPatternReference());
    }

    public C6707OooOOO0 getColorDetails() {
        throw null;
    }

    public float[] getMatrix() {
        return this.matrix;
    }

    public PdfName getPatternName() {
        return this.patternName;
    }

    public PdfIndirectReference getPatternReference() {
        if (this.patternReference == null) {
            this.patternReference = this.writer.o0000Oo.BsUTWEAMAI();
        }
        return this.patternReference;
    }

    public o00000 getShading() {
        return null;
    }

    public PdfName getShadingName() {
        throw null;
    }

    public PdfIndirectReference getShadingReference() {
        throw null;
    }

    public void setMatrix(float[] fArr) {
        if (fArr.length == 6) {
            this.matrix = fArr;
            return;
        }
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("the.matrix.size.must.be.6", new Object[0]));
    }

    public void setName(int i) {
        this.patternName = new PdfName(C2371HISPj7KHQ7.cWbN6pumKk(i, C8026OyIbF7L6XB.OooO0Oo));
    }
}
