package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import oOOO0O0O.o0ooO0OO.C6751Oooooo;
import oOOO0O0O.o0ooO0OO.o000000O;

public class PRStream extends PdfStream {
    protected int length;
    protected int objGen;
    protected int objNum;
    protected long offset;
    protected o000000O reader;

    public PRStream(PRStream pRStream, PdfDictionary pdfDictionary) {
        this.objNum = 0;
        this.objGen = 0;
        this.reader = pRStream.reader;
        this.offset = pRStream.offset;
        this.length = pRStream.length;
        this.compressed = pRStream.compressed;
        this.compressionLevel = pRStream.compressionLevel;
        this.streamBytes = pRStream.streamBytes;
        this.bytes = pRStream.bytes;
        this.objNum = pRStream.objNum;
        this.objGen = pRStream.objGen;
        if (pdfDictionary != null) {
            putAll(pdfDictionary);
        } else {
            this.hashMap.putAll(pRStream.hashMap);
        }
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public int getLength() {
        return this.length;
    }

    public int getObjGen() {
        return this.objGen;
    }

    public int getObjNum() {
        return this.objNum;
    }

    public long getOffset() {
        return this.offset;
    }

    public o000000O getReader() {
        return this.reader;
    }

    public void setData(byte[] bArr, boolean z) {
        setData(bArr, z, -1);
    }

    public void setDataRaw(byte[] bArr) {
        this.offset = -1;
        this.bytes = bArr;
        setLength(bArr.length);
    }

    public void setLength(int i) {
        this.length = i;
        put(PdfName.LENGTH, new PdfNumber(i));
    }

    public void setObjNum(int i, int i2) {
        this.objNum = i;
        this.objGen = i2;
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        byte[] OooO = o000000O.OooO(this);
        C6751Oooooo oooooo = sJowARcXwM != null ? sJowARcXwM.o0000oo0 : null;
        PdfName pdfName = PdfName.LENGTH;
        PdfObject pdfObject = get(pdfName);
        int length2 = OooO.length;
        if (oooooo != null) {
            length2 = oooooo.HISPj7KHQ7(length2);
        }
        put(pdfName, new PdfNumber(length2));
        superToPdf(sJowARcXwM, outputStream);
        put(pdfName, pdfObject);
        outputStream.write(PdfStream.STARTSTREAM);
        if (this.length > 0) {
            if (oooooo != null && !oooooo.OyIbF7L6XB()) {
                OooO = oooooo.R7N8DF4OVS(OooO);
            }
            outputStream.write(OooO);
        }
        outputStream.write(PdfStream.ENDSTREAM);
    }

    public void setData(byte[] bArr, boolean z, int i) {
        PdfName pdfName = PdfName.FILTER;
        remove(pdfName);
        this.offset = -1;
        if (z) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                this.bytes = byteArrayOutputStream.toByteArray();
                this.compressionLevel = i;
                put(pdfName, PdfName.FLATEDECODE);
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        } else {
            this.bytes = bArr;
        }
        setLength(this.bytes.length);
    }

    public PRStream(PRStream pRStream, PdfDictionary pdfDictionary, o000000O o000000o) {
        this(pRStream, pdfDictionary);
        this.reader = o000000o;
    }

    public void setData(byte[] bArr) {
        setData(bArr, true);
    }

    public PRStream(o000000O o000000o, long j) {
        this.objNum = 0;
        this.objGen = 0;
        this.reader = o000000o;
        this.offset = j;
    }

    public PRStream(o000000O o000000o, byte[] bArr) {
        this(o000000o, bArr, -1);
    }

    public PRStream(o000000O o000000o, byte[] bArr, int i) {
        this.objNum = 0;
        this.objGen = 0;
        this.reader = o000000o;
        this.offset = -1;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(i);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            this.bytes = byteArrayOutputStream.toByteArray();
            put(PdfName.FILTER, PdfName.FLATEDECODE);
            setLength(this.bytes.length);
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }
}
