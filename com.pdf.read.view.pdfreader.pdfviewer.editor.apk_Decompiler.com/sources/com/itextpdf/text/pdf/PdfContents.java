package com.itextpdf.text.pdf;

import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO0OO.C6756R7N8DF4OVS;
import oOOO0O0O.o0ooO0OO.o000oOoO;

class PdfContents extends PdfStream {
    static final byte[] RESTORESTATE = C6636DxDJysLV5r.R7N8DF4OVS("Q\n");
    static final byte[] ROTATE180 = C6636DxDJysLV5r.R7N8DF4OVS("-1 0 0 -1 ");
    static final byte[] ROTATE270 = C6636DxDJysLV5r.R7N8DF4OVS("0 -1 1 0 ");
    static final byte[] ROTATE90 = C6636DxDJysLV5r.R7N8DF4OVS("0 1 -1 0 ");
    static final byte[] ROTATEFINAL = C6636DxDJysLV5r.R7N8DF4OVS(" cm\n");
    static final byte[] SAVESTATE = C6636DxDJysLV5r.R7N8DF4OVS("q\n");

    public PdfContents(o000oOoO o000oooo, o000oOoO o000oooo2, o000oOoO o000oooo3, o000oOoO o000oooo4, C6650OooOOO oooOOO) throws BadPdfFormatException {
        try {
            this.streamBytes = new ByteArrayOutputStream();
            this.compressed = true;
            if (o000oooo3 != null) {
                this.compressionLevel = o000oooo3.o0000OOO.o000;
            } else if (o000oooo2 != null) {
                this.compressionLevel = o000oooo2.o0000OOO.o000;
            }
            Deflater deflater = new Deflater(this.compressionLevel);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(this.streamBytes, deflater);
            int eyd3OXAZgV = oooOOO.eyd3OXAZgV();
            if (eyd3OXAZgV == 90) {
                deflaterOutputStream.write(ROTATE90);
                deflaterOutputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(C6756R7N8DF4OVS.OooOOO((double) oooOOO.o0000OOo, (C6756R7N8DF4OVS) null)));
                deflaterOutputStream.write(32);
                deflaterOutputStream.write(48);
                deflaterOutputStream.write(ROTATEFINAL);
            } else if (eyd3OXAZgV == 180) {
                deflaterOutputStream.write(ROTATE180);
                deflaterOutputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(C6756R7N8DF4OVS.OooOOO((double) oooOOO.o0000OOO, (C6756R7N8DF4OVS) null)));
                deflaterOutputStream.write(32);
                deflaterOutputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(C6756R7N8DF4OVS.OooOOO((double) oooOOO.o0000OOo, (C6756R7N8DF4OVS) null)));
                deflaterOutputStream.write(ROTATEFINAL);
            } else if (eyd3OXAZgV == 270) {
                deflaterOutputStream.write(ROTATE270);
                deflaterOutputStream.write(48);
                deflaterOutputStream.write(32);
                deflaterOutputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(C6756R7N8DF4OVS.OooOOO((double) oooOOO.o0000OOO, (C6756R7N8DF4OVS) null)));
                deflaterOutputStream.write(ROTATEFINAL);
            }
            if (o000oooo.o00Ooo(true) > 0) {
                deflaterOutputStream.write(SAVESTATE);
                C6756R7N8DF4OVS r7n8df4ovs = o000oooo.o0000OO0;
                deflaterOutputStream.write(r7n8df4ovs.o0000OO, 0, r7n8df4ovs.o0000OO0);
                deflaterOutputStream.write(RESTORESTATE);
            }
            if (o000oooo2.o00Ooo(true) > 0) {
                deflaterOutputStream.write(SAVESTATE);
                C6756R7N8DF4OVS r7n8df4ovs2 = o000oooo2.o0000OO0;
                deflaterOutputStream.write(r7n8df4ovs2.o0000OO, 0, r7n8df4ovs2.o0000OO0);
                deflaterOutputStream.write(RESTORESTATE);
            }
            if (o000oooo3 != null) {
                deflaterOutputStream.write(SAVESTATE);
                C6756R7N8DF4OVS r7n8df4ovs3 = o000oooo3.o0000OO0;
                deflaterOutputStream.write(r7n8df4ovs3.o0000OO, 0, r7n8df4ovs3.o0000OO0);
                deflaterOutputStream.write(RESTORESTATE);
            }
            if (o000oooo4.o00Ooo(true) > 0) {
                C6756R7N8DF4OVS r7n8df4ovs4 = o000oooo4.o0000OO0;
                deflaterOutputStream.write(r7n8df4ovs4.o0000OO, 0, r7n8df4ovs4.o0000OO0);
            }
            deflaterOutputStream.close();
            deflater.end();
            put(PdfName.LENGTH, new PdfNumber(this.streamBytes.size()));
            if (this.compressed) {
                put(PdfName.FILTER, PdfName.FLATEDECODE);
            }
        } catch (Exception e) {
            throw new BadPdfFormatException(e.getMessage());
        }
    }
}
