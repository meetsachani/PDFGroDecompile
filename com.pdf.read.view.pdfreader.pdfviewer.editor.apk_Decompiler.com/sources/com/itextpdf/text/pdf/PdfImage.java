package com.itextpdf.text.pdf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;

public class PdfImage extends PdfStream {
    static final int TRANSFERSIZE = 4096;
    protected C6641OooO0OO image;
    protected PdfName name = null;

    public PdfImage(C6641OooO0OO oooO0OO, String str, PdfIndirectReference pdfIndirectReference) throws BadPdfFormatException {
        if (str == null) {
            generateImgResName(oooO0OO);
        } else {
            this.name = new PdfName(str);
        }
        put(PdfName.TYPE, PdfName.XOBJECT);
        put(PdfName.SUBTYPE, PdfName.IMAGE);
        put(PdfName.WIDTH, new PdfNumber(oooO0OO.BsUTWEAMAI()));
        put(PdfName.HEIGHT, new PdfNumber(oooO0OO.Wja3o2vx62()));
        oooO0OO.getClass();
        if (pdfIndirectReference != null) {
            if (oooO0OO.OooOO0()) {
                put(PdfName.SMASK, pdfIndirectReference);
            } else {
                put(PdfName.MASK, pdfIndirectReference);
            }
        }
        oooO0OO.getClass();
        try {
            oooO0OO.getClass();
            oooO0OO.getClass();
            oooO0OO.getClass();
            oooO0OO.getClass();
            throw null;
        } catch (IOException e) {
            throw new BadPdfFormatException(e.getMessage());
        } catch (Throwable th) {
            throw th;
        }
    }

    private void generateImgResName(C6641OooO0OO oooO0OO) {
        oooO0OO.getClass();
        throw null;
    }

    public static void transferBytes(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[4096];
        if (i < 0) {
            i = 2147418112;
        }
        while (i != 0) {
            int read = inputStream.read(bArr, 0, Math.min(i, 4096));
            if (read >= 0) {
                outputStream.write(bArr, 0, read);
                i -= read;
            } else {
                return;
            }
        }
    }

    public C6641OooO0OO getImage() {
        return this.image;
    }

    public void importAll(PdfImage pdfImage) {
        this.name = pdfImage.name;
        this.compressed = pdfImage.compressed;
        this.compressionLevel = pdfImage.compressionLevel;
        this.streamBytes = pdfImage.streamBytes;
        this.bytes = pdfImage.bytes;
        this.hashMap = pdfImage.hashMap;
    }

    public PdfName name() {
        return this.name;
    }
}
