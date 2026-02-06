package com.itextpdf.text.pdf;

import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6756R7N8DF4OVS;

public class PdfNumber extends PdfObject {
    private double value;

    public PdfNumber(String str) {
        super(2);
        try {
            this.value = Double.parseDouble(str.trim());
            setContent(str);
        } catch (NumberFormatException e) {
            throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("1.is.not.a.valid.number.2", str, e.toString()));
        }
    }

    public double doubleValue() {
        return this.value;
    }

    public float floatValue() {
        return (float) this.value;
    }

    public void increment() {
        double d = this.value + 1.0d;
        this.value = d;
        setContent(C6756R7N8DF4OVS.OooOOO(d, (C6756R7N8DF4OVS) null));
    }

    public int intValue() {
        return (int) this.value;
    }

    public long longValue() {
        return (long) this.value;
    }

    public PdfNumber(int i) {
        super(2);
        this.value = (double) i;
        setContent(String.valueOf(i));
    }

    public PdfNumber(long j) {
        super(2);
        this.value = (double) j;
        setContent(String.valueOf(j));
    }

    public PdfNumber(double d) {
        super(2);
        this.value = d;
        setContent(C6756R7N8DF4OVS.OooOOO(d, (C6756R7N8DF4OVS) null));
    }

    public PdfNumber(float f) {
        this((double) f);
    }
}
