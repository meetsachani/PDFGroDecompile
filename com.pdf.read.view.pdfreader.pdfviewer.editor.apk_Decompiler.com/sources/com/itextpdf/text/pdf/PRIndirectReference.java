package com.itextpdf.text.pdf;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.o0ooO0OO.C6752Oooooo0;
import oOOO0O0O.o0ooO0OO.o000000O;

public class PRIndirectReference extends PdfIndirectReference {
    protected o000000O reader;

    public PRIndirectReference(o000000O o000000o, int i, int i2) {
        this.type = 10;
        this.number = i;
        this.generation = i2;
        this.reader = o000000o;
    }

    public o000000O getReader() {
        return this.reader;
    }

    public void setNumber(int i, int i2) {
        this.number = i;
        this.generation = i2;
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        if (sJowARcXwM != null) {
            int OooOoO = sJowARcXwM.OooOoO(this.reader, this.number, this.generation);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(OooOoO);
            stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            stringBuffer.append(this.reader.OooOO0O() ? this.generation : 0);
            stringBuffer.append(" R");
            outputStream.write(C6752Oooooo0.eyd3OXAZgV(stringBuffer.toString(), (String) null));
            return;
        }
        super.toPdf((SJowARcXwM) null, outputStream);
    }

    public PRIndirectReference(o000000O o000000o, int i) {
        this(o000000o, i, 0);
    }
}
