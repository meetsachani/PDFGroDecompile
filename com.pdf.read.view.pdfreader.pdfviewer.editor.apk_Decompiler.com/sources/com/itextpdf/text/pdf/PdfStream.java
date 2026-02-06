package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.o000000O;

public class PdfStream extends PdfDictionary {
    public static final int BEST_COMPRESSION = 9;
    public static final int BEST_SPEED = 1;
    public static final int DEFAULT_COMPRESSION = -1;
    static final byte[] ENDSTREAM;
    public static final int NO_COMPRESSION = 0;
    static final int SIZESTREAM;
    static final byte[] STARTSTREAM;
    protected boolean compressed = false;
    protected int compressionLevel = 0;
    protected InputStream inputStream;
    protected int inputStreamLength = -1;
    protected int rawLength;
    protected PdfIndirectReference ref;
    protected ByteArrayOutputStream streamBytes = null;
    protected SJowARcXwM writer;

    static {
        byte[] R7N8DF4OVS = C6636DxDJysLV5r.R7N8DF4OVS("stream\n");
        STARTSTREAM = R7N8DF4OVS;
        byte[] R7N8DF4OVS2 = C6636DxDJysLV5r.R7N8DF4OVS("\nendstream");
        ENDSTREAM = R7N8DF4OVS2;
        SIZESTREAM = R7N8DF4OVS.length + R7N8DF4OVS2.length;
    }

    public PdfStream(byte[] bArr) {
        this.type = 7;
        this.bytes = bArr;
        this.rawLength = bArr.length;
        put(PdfName.LENGTH, new PdfNumber(bArr.length));
    }

    public void flateCompress() {
        flateCompress(-1);
    }

    public int getRawLength() {
        return this.rawLength;
    }

    public void superToPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        super.toPdf(sJowARcXwM, outputStream);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: oOOO0O0O.o0ooO0OO.Oooo0o} */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0041, code lost:
        if (r4.equals(r3.getPdfObject(0)) != false) goto L_0x0029;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void toPdf(com.itextpdf.text.pdf.SJowARcXwM r9, java.io.OutputStream r10) throws java.io.IOException {
        /*
            r8 = this;
            java.io.InputStream r0 = r8.inputStream
            if (r0 == 0) goto L_0x000f
            boolean r0 = r8.compressed
            if (r0 == 0) goto L_0x000f
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.FILTER
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.FLATEDECODE
            r8.put(r0, r1)
        L_0x000f:
            r0 = 0
            if (r9 == 0) goto L_0x0015
            oOOO0O0O.o0ooO0OO.Oooooo r1 = r9.o0000oo0
            goto L_0x0016
        L_0x0015:
            r1 = r0
        L_0x0016:
            r2 = 0
            if (r1 == 0) goto L_0x0044
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.FILTER
            com.itextpdf.text.pdf.PdfObject r3 = r8.get(r3)
            if (r3 == 0) goto L_0x0044
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.CRYPT
            boolean r5 = r4.equals(r3)
            if (r5 == 0) goto L_0x002b
        L_0x0029:
            r1 = r0
            goto L_0x0044
        L_0x002b:
            boolean r5 = r3.isArray()
            if (r5 == 0) goto L_0x0044
            com.itextpdf.text.pdf.PdfArray r3 = (com.itextpdf.text.pdf.PdfArray) r3
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x0044
            com.itextpdf.text.pdf.PdfObject r3 = r3.getPdfObject(r2)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0044
            goto L_0x0029
        L_0x0044:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.LENGTH
            com.itextpdf.text.pdf.PdfObject r4 = r8.get(r3)
            if (r1 == 0) goto L_0x006e
            if (r4 == 0) goto L_0x006e
            boolean r5 = r4.isNumber()
            if (r5 == 0) goto L_0x006e
            r5 = r4
            com.itextpdf.text.pdf.PdfNumber r5 = (com.itextpdf.text.pdf.PdfNumber) r5
            int r5 = r5.intValue()
            com.itextpdf.text.pdf.PdfNumber r6 = new com.itextpdf.text.pdf.PdfNumber
            int r5 = r1.HISPj7KHQ7(r5)
            r6.<init>((int) r5)
            r8.put(r3, r6)
            r8.superToPdf(r9, r10)
            r8.put(r3, r4)
            goto L_0x0071
        L_0x006e:
            r8.superToPdf(r9, r10)
        L_0x0071:
            r3 = 9
            com.itextpdf.text.pdf.SJowARcXwM.OooOOOO(r9, r3, r8)
            byte[] r9 = STARTSTREAM
            r10.write(r9)
            java.io.InputStream r9 = r8.inputStream
            if (r9 == 0) goto L_0x00d7
            r8.rawLength = r2
            oOOO0O0O.o0ooO0OO.Oooo0o0 r9 = new oOOO0O0O.o0ooO0OO.Oooo0o0
            r9.<init>(r10)
            if (r1 == 0) goto L_0x0094
            boolean r3 = r1.OyIbF7L6XB()
            if (r3 != 0) goto L_0x0094
            oOOO0O0O.o0ooO0OO.Oooo0o r1 = r1.SJowARcXwM(r9)
            r3 = r1
            goto L_0x0096
        L_0x0094:
            r1 = r9
            r3 = r0
        L_0x0096:
            boolean r4 = r8.compressed
            if (r4 == 0) goto L_0x00ad
            java.util.zip.Deflater r0 = new java.util.zip.Deflater
            int r4 = r8.compressionLevel
            r0.<init>(r4)
            java.util.zip.DeflaterOutputStream r4 = new java.util.zip.DeflaterOutputStream
            r5 = 32768(0x8000, float:4.5918E-41)
            r4.<init>(r1, r0, r5)
            r5 = r4
            r4 = r0
            r0 = r5
            goto L_0x00af
        L_0x00ad:
            r4 = r0
            r5 = r1
        L_0x00af:
            r1 = 4192(0x1060, float:5.874E-42)
            byte[] r6 = new byte[r1]
        L_0x00b3:
            java.io.InputStream r1 = r8.inputStream
            int r1 = r1.read(r6)
            if (r1 > 0) goto L_0x00ce
            if (r0 == 0) goto L_0x00c3
            r0.finish()
            r4.end()
        L_0x00c3:
            if (r3 == 0) goto L_0x00c8
            r3.Wja3o2vx62()
        L_0x00c8:
            long r0 = r9.o0000OO
            int r9 = (int) r0
            r8.inputStreamLength = r9
            goto L_0x0103
        L_0x00ce:
            r5.write(r6, r2, r1)
            int r7 = r8.rawLength
            int r7 = r7 + r1
            r8.rawLength = r7
            goto L_0x00b3
        L_0x00d7:
            if (r1 == 0) goto L_0x00f6
            boolean r9 = r1.OyIbF7L6XB()
            if (r9 != 0) goto L_0x00f6
            java.io.ByteArrayOutputStream r9 = r8.streamBytes
            if (r9 == 0) goto L_0x00ec
            byte[] r9 = r9.toByteArray()
            byte[] r9 = r1.R7N8DF4OVS(r9)
            goto L_0x00f2
        L_0x00ec:
            byte[] r9 = r8.bytes
            byte[] r9 = r1.R7N8DF4OVS(r9)
        L_0x00f2:
            r10.write(r9)
            goto L_0x0103
        L_0x00f6:
            java.io.ByteArrayOutputStream r9 = r8.streamBytes
            if (r9 == 0) goto L_0x00fe
            r9.writeTo(r10)
            goto L_0x0103
        L_0x00fe:
            byte[] r9 = r8.bytes
            r10.write(r9)
        L_0x0103:
            byte[] r9 = ENDSTREAM
            r10.write(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.PdfStream.toPdf(com.itextpdf.text.pdf.SJowARcXwM, java.io.OutputStream):void");
    }

    public String toString() {
        PdfName pdfName = PdfName.TYPE;
        if (get(pdfName) == null) {
            return "Stream";
        }
        return "Stream of type: " + get(pdfName);
    }

    public void writeContent(OutputStream outputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.streamBytes;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.writeTo(outputStream);
            return;
        }
        byte[] bArr = this.bytes;
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    public void writeLength() throws IOException {
        if (this.inputStream != null) {
            int i = this.inputStreamLength;
            if (i != -1) {
                this.writer.OooOO0O(new PdfNumber(i), this.ref, false);
                return;
            }
            throw new IOException(C6665HISPj7KHQ7.Wja3o2vx62("writelength.can.only.be.called.after.output.of.the.stream.body", new Object[0]));
        }
        throw new UnsupportedOperationException(C6665HISPj7KHQ7.Wja3o2vx62("writelength.can.only.be.called.in.a.contructed.pdfstream.inputstream.pdfwriter", new Object[0]));
    }

    public void flateCompress(int i) {
        if (!this.compressed) {
            this.compressionLevel = i;
            if (this.inputStream != null) {
                this.compressed = true;
                return;
            }
            PdfName pdfName = PdfName.FILTER;
            PdfObject OooO0o0 = o000000O.OooO0o0(get(pdfName));
            if (OooO0o0 != null) {
                if (OooO0o0.isName()) {
                    if (PdfName.FLATEDECODE.equals(OooO0o0)) {
                        return;
                    }
                } else if (!OooO0o0.isArray()) {
                    throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("stream.could.not.be.compressed.filter.is.not.a.name.or.array", new Object[0]));
                } else if (((PdfArray) OooO0o0).contains(PdfName.FLATEDECODE)) {
                    return;
                }
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                ByteArrayOutputStream byteArrayOutputStream2 = this.streamBytes;
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.writeTo(deflaterOutputStream);
                } else {
                    deflaterOutputStream.write(this.bytes);
                }
                deflaterOutputStream.close();
                deflater.end();
                this.streamBytes = byteArrayOutputStream;
                this.bytes = null;
                put(PdfName.LENGTH, new PdfNumber(byteArrayOutputStream.size()));
                if (OooO0o0 == null) {
                    put(pdfName, PdfName.FLATEDECODE);
                } else {
                    PdfArray pdfArray = new PdfArray(OooO0o0);
                    pdfArray.add(0, PdfName.FLATEDECODE);
                    put(pdfName, pdfArray);
                }
                this.compressed = true;
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        }
    }

    public PdfStream(InputStream inputStream2, SJowARcXwM sJowARcXwM) {
        this.type = 7;
        this.inputStream = inputStream2;
        this.writer = sJowARcXwM;
        PdfIndirectReference BsUTWEAMAI = sJowARcXwM.o0000Oo.BsUTWEAMAI();
        this.ref = BsUTWEAMAI;
        put(PdfName.LENGTH, BsUTWEAMAI);
    }

    public PdfStream() {
        this.type = 7;
    }
}
