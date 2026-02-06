package com.itextpdf.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.o0ooO0OO.C6751Oooooo;
import oOOO0O0O.o0ooO0OO.C6752Oooooo0;
import oOOO0O0O.o0ooO0OO.C6756R7N8DF4OVS;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o0000O0O;

public class PdfString extends PdfObject {
    protected String encoding;
    protected boolean hexWriting;
    protected int objGen;
    protected int objNum;
    protected String originalValue;
    protected String value;

    public PdfString() {
        super(3);
        this.value = "";
        this.originalValue = null;
        this.encoding = PdfObject.TEXT_PDFDOCENCODING;
        this.objNum = 0;
        this.objGen = 0;
        this.hexWriting = false;
    }

    public void decrypt(o000000O o000000o) {
        C6751Oooooo oooooo = o000000o.OooO0o0;
        if (oooooo != null) {
            this.originalValue = this.value;
            oooooo.OooO0o0(this.objNum, this.objGen);
            byte[] eyd3OXAZgV = C6752Oooooo0.eyd3OXAZgV(this.value, (String) null);
            this.bytes = eyd3OXAZgV;
            byte[] BsUTWEAMAI = oooooo.BsUTWEAMAI(eyd3OXAZgV);
            this.bytes = BsUTWEAMAI;
            this.value = C6752Oooooo0.DxDJysLV5r((String) null, BsUTWEAMAI);
        }
    }

    public byte[] getBytes() {
        if (this.bytes == null) {
            String str = this.encoding;
            if (str != null && str.equals(PdfObject.TEXT_UNICODE)) {
                String str2 = this.value;
                char[] cArr = C6752Oooooo0.HISPj7KHQ7;
                if (str2 != null) {
                    int length = str2.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            char charAt = str2.charAt(i);
                            if (charAt >= 128 && ((charAt <= 160 || charAt > 255) && !C6752Oooooo0.DxDJysLV5r.Wja3o2vx62(charAt))) {
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
                this.bytes = C6752Oooooo0.eyd3OXAZgV(this.value, PdfObject.TEXT_PDFDOCENCODING);
            }
            this.bytes = C6752Oooooo0.eyd3OXAZgV(this.value, this.encoding);
        }
        return this.bytes;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public byte[] getOriginalBytes() {
        String str = this.originalValue;
        return str == null ? getBytes() : C6752Oooooo0.eyd3OXAZgV(str, (String) null);
    }

    public boolean isHexWriting() {
        return this.hexWriting;
    }

    public PdfString setHexWriting(boolean z) {
        this.hexWriting = z;
        return this;
    }

    public void setObjNum(int i, int i2) {
        this.objNum = i;
        this.objGen = i2;
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 11, this);
        byte[] bytes = getBytes();
        C6751Oooooo oooooo = sJowARcXwM != null ? sJowARcXwM.o0000oo0 : null;
        if (oooooo != null && !oooooo.OyIbF7L6XB()) {
            bytes = oooooo.R7N8DF4OVS(bytes);
        }
        if (this.hexWriting) {
            C6756R7N8DF4OVS r7n8df4ovs = new C6756R7N8DF4OVS();
            r7n8df4ovs.OooO0oo(60);
            for (byte OooO0O0 : bytes) {
                r7n8df4ovs.OooO0O0(OooO0O0);
            }
            r7n8df4ovs.OooO0oo(62);
            outputStream.write(r7n8df4ovs.OooOOOo());
            return;
        }
        outputStream.write(o0000O0O.Wja3o2vx62(bytes));
    }

    public String toString() {
        return this.value;
    }

    public String toUnicodeString() {
        String str = this.encoding;
        if (str != null && str.length() != 0) {
            return this.value;
        }
        getBytes();
        byte[] bArr = this.bytes;
        return (bArr.length >= 2 && bArr[0] == -2 && bArr[1] == -1) ? C6752Oooooo0.DxDJysLV5r(PdfObject.TEXT_UNICODE, bArr) : C6752Oooooo0.DxDJysLV5r(PdfObject.TEXT_PDFDOCENCODING, bArr);
    }

    public PdfString(String str) {
        super(3);
        this.originalValue = null;
        this.encoding = PdfObject.TEXT_PDFDOCENCODING;
        this.objNum = 0;
        this.objGen = 0;
        this.hexWriting = false;
        this.value = str;
    }

    public PdfString(String str, String str2) {
        super(3);
        this.originalValue = null;
        this.objNum = 0;
        this.objGen = 0;
        this.hexWriting = false;
        this.value = str;
        this.encoding = str2;
    }

    public PdfString(byte[] bArr) {
        super(3);
        this.value = "";
        this.originalValue = null;
        this.encoding = PdfObject.TEXT_PDFDOCENCODING;
        this.objNum = 0;
        this.objGen = 0;
        this.hexWriting = false;
        this.value = C6752Oooooo0.DxDJysLV5r((String) null, bArr);
        this.encoding = "";
    }
}
