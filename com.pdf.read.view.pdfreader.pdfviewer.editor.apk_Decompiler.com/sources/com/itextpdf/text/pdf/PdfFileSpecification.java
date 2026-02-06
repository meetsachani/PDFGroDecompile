package com.itextpdf.text.pdf;

import com.itextpdf.text.pdf.collection.PdfCollectionItem;
import java.io.IOException;
import java.io.OutputStream;

public class PdfFileSpecification extends PdfDictionary {
    protected PdfIndirectReference ref;
    protected SJowARcXwM writer;

    public PdfFileSpecification() {
        super(PdfName.FILESPEC);
    }

    public static PdfFileSpecification fileEmbedded(SJowARcXwM sJowARcXwM, String str, String str2, byte[] bArr) throws IOException {
        return fileEmbedded(sJowARcXwM, str, str2, bArr, 9);
    }

    public static PdfFileSpecification fileExtern(SJowARcXwM sJowARcXwM, String str) {
        PdfFileSpecification pdfFileSpecification = new PdfFileSpecification();
        pdfFileSpecification.writer = sJowARcXwM;
        pdfFileSpecification.put(PdfName.F, new PdfString(str));
        pdfFileSpecification.setUnicodeFileName(str, false);
        return pdfFileSpecification;
    }

    public static PdfFileSpecification url(SJowARcXwM sJowARcXwM, String str) {
        PdfFileSpecification pdfFileSpecification = new PdfFileSpecification();
        pdfFileSpecification.writer = sJowARcXwM;
        pdfFileSpecification.put(PdfName.FS, PdfName.URL);
        pdfFileSpecification.put(PdfName.F, new PdfString(str));
        return pdfFileSpecification;
    }

    public void addCollectionItem(PdfCollectionItem pdfCollectionItem) {
        put(PdfName.CI, pdfCollectionItem);
    }

    public void addDescription(String str, boolean z) {
        put(PdfName.DESC, new PdfString(str, z ? PdfObject.TEXT_UNICODE : PdfObject.TEXT_PDFDOCENCODING));
    }

    public PdfIndirectReference getReference() throws IOException {
        PdfIndirectReference pdfIndirectReference = this.ref;
        if (pdfIndirectReference != null) {
            return pdfIndirectReference;
        }
        PdfIndirectReference HISPj7KHQ7 = this.writer.OooO(this).HISPj7KHQ7();
        this.ref = HISPj7KHQ7;
        return HISPj7KHQ7;
    }

    public void setMultiByteFileName(byte[] bArr) {
        put(PdfName.F, new PdfString(bArr).setHexWriting(true));
    }

    public void setUnicodeFileName(String str, boolean z) {
        put(PdfName.UF, new PdfString(str, z ? PdfObject.TEXT_UNICODE : PdfObject.TEXT_PDFDOCENCODING));
    }

    public void setVolatile(boolean z) {
        put(PdfName.V, new PdfBoolean(z));
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 10, this);
        super.toPdf(sJowARcXwM, outputStream);
    }

    public static PdfFileSpecification fileEmbedded(SJowARcXwM sJowARcXwM, String str, String str2, byte[] bArr, int i) throws IOException {
        return fileEmbedded(sJowARcXwM, str, str2, bArr, (String) null, (PdfDictionary) null, i);
    }

    public static PdfFileSpecification fileEmbedded(SJowARcXwM sJowARcXwM, String str, String str2, byte[] bArr, boolean z) throws IOException {
        return fileEmbedded(sJowARcXwM, str, str2, bArr, (String) null, (PdfDictionary) null, z ? 9 : 0);
    }

    public static PdfFileSpecification fileEmbedded(SJowARcXwM sJowARcXwM, String str, String str2, byte[] bArr, boolean z, String str3, PdfDictionary pdfDictionary) throws IOException {
        return fileEmbedded(sJowARcXwM, str, str2, bArr, str3, pdfDictionary, z ? 9 : 0);
    }

    /* JADX WARNING: type inference failed for: r7v1 */
    /* JADX WARNING: type inference failed for: r7v2, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r7v3, types: [com.itextpdf.text.pdf.PdfIndirectReference, com.itextpdf.text.pdf.PdfObject] */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: type inference failed for: r7v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010d A[SYNTHETIC, Splitter:B:50:0x010d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.itextpdf.text.pdf.PdfFileSpecification fileEmbedded(com.itextpdf.text.pdf.SJowARcXwM r5, java.lang.String r6, java.lang.String r7, byte[] r8, java.lang.String r9, com.itextpdf.text.pdf.PdfDictionary r10, int r11) throws java.io.IOException {
        /*
            com.itextpdf.text.pdf.PdfFileSpecification r0 = new com.itextpdf.text.pdf.PdfFileSpecification
            r0.<init>()
            r0.writer = r5
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.F
            com.itextpdf.text.pdf.PdfString r2 = new com.itextpdf.text.pdf.PdfString
            r2.<init>((java.lang.String) r7)
            r0.put(r1, r2)
            r1 = 0
            r0.setUnicodeFileName(r7, r1)
            r7 = 0
            if (r8 != 0) goto L_0x007e
            oOOO0O0O.o0ooO0OO.o00000oO r1 = r5.o0000Oo     // Catch:{ all -> 0x0030 }
            com.itextpdf.text.pdf.PdfIndirectReference r1 = r1.BsUTWEAMAI()     // Catch:{ all -> 0x0030 }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x0030 }
            r2.<init>(r6)     // Catch:{ all -> 0x0030 }
            boolean r2 = r2.canRead()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0033
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x0030 }
            r2.<init>(r6)     // Catch:{ all -> 0x0030 }
            r7 = r2
            goto L_0x0075
        L_0x0030:
            r5 = move-exception
            goto L_0x010b
        L_0x0033:
            java.lang.String r2 = "file:/"
            boolean r2 = r6.startsWith(r2)     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x006b
            java.lang.String r2 = "http://"
            boolean r2 = r6.startsWith(r2)     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x006b
            java.lang.String r2 = "https://"
            boolean r2 = r6.startsWith(r2)     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x006b
            java.lang.String r2 = "jar:"
            boolean r2 = r6.startsWith(r2)     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0054
            goto L_0x006b
        L_0x0054:
            java.io.InputStream r7 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00oO0O(r7, r6)     // Catch:{ all -> 0x0030 }
            if (r7 == 0) goto L_0x005b
            goto L_0x0075
        L_0x005b:
            java.io.IOException r5 = new java.io.IOException     // Catch:{ all -> 0x0030 }
            java.lang.String r8 = "1.not.found.as.file.or.resource"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch:{ all -> 0x0030 }
            java.lang.String r6 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r8, r6)     // Catch:{ all -> 0x0030 }
            r5.<init>(r6)     // Catch:{ all -> 0x0030 }
            throw r5     // Catch:{ all -> 0x0030 }
        L_0x006b:
            java.net.URL r2 = new java.net.URL     // Catch:{ all -> 0x0030 }
            r2.<init>(r6)     // Catch:{ all -> 0x0030 }
            java.io.InputStream r6 = r2.openStream()     // Catch:{ all -> 0x0030 }
            r7 = r6
        L_0x0075:
            com.itextpdf.text.pdf.PdfEFStream r6 = new com.itextpdf.text.pdf.PdfEFStream     // Catch:{ all -> 0x0030 }
            r6.<init>(r7, r5)     // Catch:{ all -> 0x0030 }
            r4 = r1
            r1 = r7
            r7 = r4
            goto L_0x0084
        L_0x007e:
            com.itextpdf.text.pdf.PdfEFStream r6 = new com.itextpdf.text.pdf.PdfEFStream     // Catch:{ all -> 0x0030 }
            r6.<init>(r8)     // Catch:{ all -> 0x0030 }
            r1 = r7
        L_0x0084:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.TYPE     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.EMBEDDEDFILE     // Catch:{ all -> 0x0099 }
            r6.put(r2, r3)     // Catch:{ all -> 0x0099 }
            r6.flateCompress(r11)     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfDictionary r11 = new com.itextpdf.text.pdf.PdfDictionary     // Catch:{ all -> 0x0099 }
            r11.<init>()     // Catch:{ all -> 0x0099 }
            if (r10 == 0) goto L_0x009c
            r11.merge(r10)     // Catch:{ all -> 0x0099 }
            goto L_0x009c
        L_0x0099:
            r5 = move-exception
            r7 = r1
            goto L_0x010b
        L_0x009c:
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.MODDATE     // Catch:{ all -> 0x0099 }
            boolean r2 = r11.contains(r10)     // Catch:{ all -> 0x0099 }
            if (r2 != 0) goto L_0x00ac
            com.itextpdf.text.pdf.PdfDate r2 = new com.itextpdf.text.pdf.PdfDate     // Catch:{ all -> 0x0099 }
            r2.<init>()     // Catch:{ all -> 0x0099 }
            r11.put(r10, r2)     // Catch:{ all -> 0x0099 }
        L_0x00ac:
            if (r8 != 0) goto L_0x00b4
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.PARAMS     // Catch:{ all -> 0x0099 }
            r6.put(r10, r7)     // Catch:{ all -> 0x0099 }
            goto L_0x00c7
        L_0x00b4:
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.SIZE     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfNumber r2 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ all -> 0x0099 }
            int r3 = r6.getRawLength()     // Catch:{ all -> 0x0099 }
            r2.<init>((int) r3)     // Catch:{ all -> 0x0099 }
            r11.put(r10, r2)     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.PARAMS     // Catch:{ all -> 0x0099 }
            r6.put(r10, r11)     // Catch:{ all -> 0x0099 }
        L_0x00c7:
            if (r9 == 0) goto L_0x00d3
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.SUBTYPE     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfName r2 = new com.itextpdf.text.pdf.PdfName     // Catch:{ all -> 0x0099 }
            r2.<init>((java.lang.String) r9)     // Catch:{ all -> 0x0099 }
            r6.put(r10, r2)     // Catch:{ all -> 0x0099 }
        L_0x00d3:
            oOOO0O0O.o0ooO0OO.o0OoOo0 r9 = r5.OooO(r6)     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfIndirectReference r9 = r9.HISPj7KHQ7()     // Catch:{ all -> 0x0099 }
            if (r8 != 0) goto L_0x00f1
            r6.writeLength()     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.SIZE     // Catch:{ all -> 0x0099 }
            com.itextpdf.text.pdf.PdfNumber r10 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ all -> 0x0099 }
            int r6 = r6.getRawLength()     // Catch:{ all -> 0x0099 }
            r10.<init>((int) r6)     // Catch:{ all -> 0x0099 }
            r11.put(r8, r10)     // Catch:{ all -> 0x0099 }
            r5.OooOO0(r11, r7)     // Catch:{ all -> 0x0099 }
        L_0x00f1:
            if (r1 == 0) goto L_0x00f6
            r1.close()     // Catch:{ Exception -> 0x00f6 }
        L_0x00f6:
            com.itextpdf.text.pdf.PdfDictionary r5 = new com.itextpdf.text.pdf.PdfDictionary
            r5.<init>()
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.F
            r5.put(r6, r9)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.UF
            r5.put(r6, r9)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.EF
            r0.put(r6, r5)
            return r0
        L_0x010b:
            if (r7 == 0) goto L_0x0110
            r7.close()     // Catch:{ Exception -> 0x0110 }
        L_0x0110:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.PdfFileSpecification.fileEmbedded(com.itextpdf.text.pdf.SJowARcXwM, java.lang.String, java.lang.String, byte[], java.lang.String, com.itextpdf.text.pdf.PdfDictionary, int):com.itextpdf.text.pdf.PdfFileSpecification");
    }
}
