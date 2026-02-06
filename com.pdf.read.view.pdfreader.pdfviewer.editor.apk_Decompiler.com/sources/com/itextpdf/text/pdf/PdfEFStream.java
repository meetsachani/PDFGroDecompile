package com.itextpdf.text.pdf;

import java.io.InputStream;

public class PdfEFStream extends PdfStream {
    public PdfEFStream(InputStream inputStream, SJowARcXwM sJowARcXwM) {
        super(inputStream, sJowARcXwM);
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
            if (r1 == 0) goto L_0x0085
            boolean r3 = r1.OyIbF7L6XB()
            if (r3 == 0) goto L_0x0085
            com.itextpdf.text.pdf.PdfArray r3 = new com.itextpdf.text.pdf.PdfArray
            r3.<init>()
            com.itextpdf.text.pdf.PdfArray r4 = new com.itextpdf.text.pdf.PdfArray
            r4.<init>()
            com.itextpdf.text.pdf.PdfDictionary r5 = new com.itextpdf.text.pdf.PdfDictionary
            r5.<init>()
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.NAME
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.STDCF
            r5.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.CRYPT
            r3.add((com.itextpdf.text.pdf.PdfObject) r6)
            r4.add((com.itextpdf.text.pdf.PdfObject) r5)
            boolean r5 = r8.compressed
            if (r5 == 0) goto L_0x007b
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.FLATEDECODE
            r3.add((com.itextpdf.text.pdf.PdfObject) r5)
            com.itextpdf.text.pdf.PdfNull r5 = new com.itextpdf.text.pdf.PdfNull
            r5.<init>()
            r4.add((com.itextpdf.text.pdf.PdfObject) r5)
        L_0x007b:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.FILTER
            r8.put(r5, r3)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.DECODEPARMS
            r8.put(r3, r4)
        L_0x0085:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.LENGTH
            com.itextpdf.text.pdf.PdfObject r4 = r8.get(r3)
            if (r1 == 0) goto L_0x00af
            if (r4 == 0) goto L_0x00af
            boolean r5 = r4.isNumber()
            if (r5 == 0) goto L_0x00af
            r5 = r4
            com.itextpdf.text.pdf.PdfNumber r5 = (com.itextpdf.text.pdf.PdfNumber) r5
            int r5 = r5.intValue()
            com.itextpdf.text.pdf.PdfNumber r6 = new com.itextpdf.text.pdf.PdfNumber
            int r5 = r1.HISPj7KHQ7(r5)
            r6.<init>((int) r5)
            r8.put(r3, r6)
            r8.superToPdf(r9, r10)
            r8.put(r3, r4)
            goto L_0x00b2
        L_0x00af:
            r8.superToPdf(r9, r10)
        L_0x00b2:
            byte[] r9 = com.itextpdf.text.pdf.PdfStream.STARTSTREAM
            r10.write(r9)
            java.io.InputStream r9 = r8.inputStream
            if (r9 == 0) goto L_0x010d
            r8.rawLength = r2
            oOOO0O0O.o0ooO0OO.Oooo0o0 r9 = new oOOO0O0O.o0ooO0OO.Oooo0o0
            r9.<init>(r10)
            if (r1 == 0) goto L_0x00ca
            oOOO0O0O.o0ooO0OO.Oooo0o r1 = r1.SJowARcXwM(r9)
            r3 = r1
            goto L_0x00cc
        L_0x00ca:
            r1 = r9
            r3 = r0
        L_0x00cc:
            boolean r4 = r8.compressed
            if (r4 == 0) goto L_0x00e3
            java.util.zip.Deflater r0 = new java.util.zip.Deflater
            int r4 = r8.compressionLevel
            r0.<init>(r4)
            java.util.zip.DeflaterOutputStream r4 = new java.util.zip.DeflaterOutputStream
            r5 = 32768(0x8000, float:4.5918E-41)
            r4.<init>(r1, r0, r5)
            r5 = r4
            r4 = r0
            r0 = r5
            goto L_0x00e5
        L_0x00e3:
            r4 = r0
            r5 = r1
        L_0x00e5:
            r1 = 4192(0x1060, float:5.874E-42)
            byte[] r6 = new byte[r1]
        L_0x00e9:
            java.io.InputStream r1 = r8.inputStream
            int r1 = r1.read(r6)
            if (r1 > 0) goto L_0x0104
            if (r0 == 0) goto L_0x00f9
            r0.finish()
            r4.end()
        L_0x00f9:
            if (r3 == 0) goto L_0x00fe
            r3.Wja3o2vx62()
        L_0x00fe:
            long r0 = r9.o0000OO
            int r9 = (int) r0
            r8.inputStreamLength = r9
            goto L_0x0133
        L_0x0104:
            r5.write(r6, r2, r1)
            int r7 = r8.rawLength
            int r7 = r7 + r1
            r8.rawLength = r7
            goto L_0x00e9
        L_0x010d:
            if (r1 != 0) goto L_0x011d
            java.io.ByteArrayOutputStream r9 = r8.streamBytes
            if (r9 == 0) goto L_0x0117
            r9.writeTo(r10)
            goto L_0x0133
        L_0x0117:
            byte[] r9 = r8.bytes
            r10.write(r9)
            goto L_0x0133
        L_0x011d:
            java.io.ByteArrayOutputStream r9 = r8.streamBytes
            if (r9 == 0) goto L_0x012a
            byte[] r9 = r9.toByteArray()
            byte[] r9 = r1.R7N8DF4OVS(r9)
            goto L_0x0130
        L_0x012a:
            byte[] r9 = r8.bytes
            byte[] r9 = r1.R7N8DF4OVS(r9)
        L_0x0130:
            r10.write(r9)
        L_0x0133:
            byte[] r9 = com.itextpdf.text.pdf.PdfStream.ENDSTREAM
            r10.write(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.PdfEFStream.toPdf(com.itextpdf.text.pdf.SJowARcXwM, java.io.OutputStream):void");
    }

    public PdfEFStream(byte[] bArr) {
        super(bArr);
    }
}
