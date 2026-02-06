package oOOO0O0O.o0ooOooo;

import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;
import com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType;
import oOOO0O0O.o0ooO0OO.o000000O;

/* renamed from: oOOO0O0O.o0ooOooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6807Wja3o2vx62 {
    private int bpc;
    private PdfDictionary colorSpaceDic;
    private PdfDictionary dictionary;
    private int height;
    private byte[] icc;
    private byte[] imageBytes;
    private byte[] palette;
    private int pngBitDepth;
    private int pngColorType = -1;
    private PdfImageObject$ImageBytesType streamContentType = null;
    private int stride;
    private int width;

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.o0ooOooo.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v5, types: [oOOO0O0O.o0ooO0Oo.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v1, types: [oOOO0O0O.o0ooO0Oo.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0295  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0299  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6807Wja3o2vx62(com.itextpdf.text.pdf.PRStream r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            byte[] r2 = oOOO0O0O.o0ooO0OO.o000000O.OooO(r24)
            r23.<init>()
            r3 = -1
            r0.pngColorType = r3
            r4 = 0
            r0.streamContentType = r4
            r0.dictionary = r1
            r0.colorSpaceDic = r4
            oOOO0O0O.o0ooOooo.HISPj7KHQ7 r5 = new oOOO0O0O.o0ooOooo.HISPj7KHQ7
            r5.<init>()
            r5.HISPj7KHQ7 = r4
            java.util.HashMap r6 = new java.util.HashMap
            java.util.Map r7 = oOOO0O0O.o0ooO0OO.C6714OooOo0.Wja3o2vx62()
            r6.<init>(r7)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.JBIG2DECODE
            r6.put(r7, r5)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.DCTDECODE
            r6.put(r8, r5)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.JPXDECODE
            r6.put(r9, r5)
            byte[] r1 = oOOO0O0O.o0ooO0OO.o000000O.cWbN6pumKk(r2, r1, r6)
            r0.imageBytes = r1
            com.itextpdf.text.pdf.PdfName r1 = r5.HISPj7KHQ7
            if (r1 == 0) goto L_0x0066
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L_0x004a
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType.JBIG2
            r0.streamContentType = r1
            goto L_0x0400
        L_0x004a:
            com.itextpdf.text.pdf.PdfName r1 = r5.HISPj7KHQ7
            boolean r1 = r8.equals(r1)
            if (r1 == 0) goto L_0x0058
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType.JPG
            r0.streamContentType = r1
            goto L_0x0400
        L_0x0058:
            com.itextpdf.text.pdf.PdfName r1 = r5.HISPj7KHQ7
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L_0x0400
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType.JP2
            r0.streamContentType = r1
            goto L_0x0400
        L_0x0066:
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = r0.streamContentType
            if (r1 != 0) goto L_0x0401
            r0.pngColorType = r3
            com.itextpdf.text.pdf.PdfDictionary r1 = r0.dictionary
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.DECODE
            com.itextpdf.text.pdf.PdfArray r1 = r1.getAsArray(r2)
            com.itextpdf.text.pdf.PdfDictionary r2 = r0.dictionary
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.WIDTH
            com.itextpdf.text.pdf.PdfNumber r2 = r2.getAsNumber(r5)
            int r2 = r2.intValue()
            r0.width = r2
            com.itextpdf.text.pdf.PdfDictionary r2 = r0.dictionary
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.HEIGHT
            com.itextpdf.text.pdf.PdfNumber r2 = r2.getAsNumber(r5)
            int r2 = r2.intValue()
            r0.height = r2
            com.itextpdf.text.pdf.PdfDictionary r2 = r0.dictionary
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.BITSPERCOMPONENT
            com.itextpdf.text.pdf.PdfNumber r2 = r2.getAsNumber(r5)
            int r2 = r2.intValue()
            r0.bpc = r2
            r0.pngBitDepth = r2
            com.itextpdf.text.pdf.PdfDictionary r2 = r0.dictionary
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.COLORSPACE
            com.itextpdf.text.pdf.PdfObject r2 = r2.getDirectObject(r5)
            boolean r5 = r2 instanceof com.itextpdf.text.pdf.PdfName
            if (r5 == 0) goto L_0x00ba
            com.itextpdf.text.pdf.PdfDictionary r5 = r0.colorSpaceDic
            if (r5 == 0) goto L_0x00ba
            r6 = r2
            com.itextpdf.text.pdf.PdfName r6 = (com.itextpdf.text.pdf.PdfName) r6
            com.itextpdf.text.pdf.PdfObject r5 = r5.getDirectObject(r6)
            if (r5 == 0) goto L_0x00ba
            r2 = r5
        L_0x00ba:
            r0.palette = r4
            r0.icc = r4
            r4 = 0
            r0.stride = r4
            r5 = 1
            r0.HISPj7KHQ7(r2, r5)
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream
            r6.<init>()
            int r7 = r0.pngColorType
            if (r7 >= 0) goto L_0x03a0
            int r1 = r0.bpc
            r7 = 8
            if (r1 != r7) goto L_0x0392
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.DEVICECMYK
            boolean r1 = r1.equals(r2)
            r8 = 4
            if (r1 == 0) goto L_0x00de
            goto L_0x010b
        L_0x00de:
            boolean r1 = r2 instanceof com.itextpdf.text.pdf.PdfArray
            java.lang.String r9 = "the.color.space.1.is.not.supported"
            if (r1 == 0) goto L_0x0384
            r1 = r2
            com.itextpdf.text.pdf.PdfArray r1 = (com.itextpdf.text.pdf.PdfArray) r1
            com.itextpdf.text.pdf.PdfObject r10 = r1.getDirectObject(r4)
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.ICCBASED
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L_0x0376
            com.itextpdf.text.pdf.PdfObject r1 = r1.getDirectObject(r5)
            com.itextpdf.text.pdf.PRStream r1 = (com.itextpdf.text.pdf.PRStream) r1
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.N
            com.itextpdf.text.pdf.PdfNumber r2 = r1.getAsNumber(r2)
            int r2 = r2.intValue()
            if (r2 != r8) goto L_0x036a
            byte[] r1 = oOOO0O0O.o0ooO0OO.o000000O.OooO0oo(r1)
            r0.icc = r1
        L_0x010b:
            int r1 = r0.width
            int r1 = r1 * r8
            r0.stride = r1
            oOOO0O0O.o0ooO0Oo.OyIbF7L6XB r1 = new oOOO0O0O.o0ooO0Oo.OyIbF7L6XB
            r1.<init>()
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r9 = 277(0x115, float:3.88E-43)
            r10 = 4
            r2.<init>(r9, r8, r10)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            int[] r9 = new int[]{r7, r7, r7, r7}
            r10 = 3
            r11 = 258(0x102, float:3.62E-43)
            r2.<init>(r11, r10, r8)
            byte[] r10 = new byte[r7]
            r2.HISPj7KHQ7 = r10
            r10 = r4
            r11 = r10
        L_0x0132:
            r12 = 2
            if (r10 >= r8) goto L_0x0148
            r13 = r9[r10]
            byte[] r14 = r2.HISPj7KHQ7
            int r15 = r11 + 1
            int r3 = r13 >> 8
            byte r3 = (byte) r3
            r14[r11] = r3
            int r11 = r11 + r12
            byte r3 = (byte) r13
            r14[r15] = r3
            int r10 = r10 + 1
            r3 = -1
            goto L_0x0132
        L_0x0148:
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 262(0x106, float:3.67E-43)
            r9 = 5
            r10 = 4
            r2.<init>(r3, r9, r10)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            int r3 = r0.width
            r10 = 256(0x100, float:3.59E-43)
            r11 = 2
            r2.<init>(r10, r3, r11)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            int r3 = r0.height
            r11 = 257(0x101, float:3.6E-43)
            r13 = 2
            r2.<init>(r11, r3, r13)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 259(0x103, float:3.63E-43)
            r13 = 4
            r2.<init>(r3, r9, r13)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 317(0x13d, float:4.44E-43)
            r9 = 4
            r2.<init>(r3, r12, r9)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 278(0x116, float:3.9E-43)
            int r9 = r0.height
            r13 = 2
            r2.<init>(r3, r9, r13)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 300(0x12c, float:4.2E-43)
            int[] r9 = new int[]{r3, r5}
            r13 = 282(0x11a, float:3.95E-43)
            r2.<init>(r13, r9)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r9 = 283(0x11b, float:3.97E-43)
            int[] r3 = new int[]{r3, r5}
            r2.<init>(r9, r3)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r3 = 296(0x128, float:4.15E-43)
            r9 = 4
            r2.<init>(r3, r12, r9)
            r1.HISPj7KHQ7(r2)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r2 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            oOOO0O0O.o0oo0ooo.OooOo0 r3 = oOOO0O0O.o0oo0ooo.C6657OooOo0.HISPj7KHQ7()
            java.lang.String r3 = r3.eyd3OXAZgV()
            byte[] r9 = r3.getBytes()
            int r9 = r9.length
            int r9 = r9 + r5
            r13 = 305(0x131, float:4.27E-43)
            r2.<init>(r13, r12, r9)
            byte[] r3 = r3.getBytes()
            int r9 = r3.length
            int r9 = r9 + r5
            byte[] r9 = new byte[r9]
            r2.HISPj7KHQ7 = r9
            int r12 = r3.length
            java.lang.System.arraycopy(r3, r4, r9, r4, r12)
            r1.HISPj7KHQ7(r2)
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            byte[] r3 = r0.imageBytes
            int r9 = r0.height
            int r12 = r0.stride
            oOOO0O0O.o0ooO0Oo.Wja3o2vx62 r13 = new oOOO0O0O.o0ooO0Oo.Wja3o2vx62
            r13.<init>()
            r13.HISPj7KHQ7 = r2
            r13.BsUTWEAMAI = r4
            byte[] r14 = new byte[r10]
            r13.Wja3o2vx62 = r14
            r13.eyd3OXAZgV = r4
            r13.DxDJysLV5r = r7
            oOOO0O0O.o0ooO0Oo.eyd3OXAZgV r14 = new oOOO0O0O.o0ooO0Oo.eyd3OXAZgV
            r14.<init>()
            r15 = 4096(0x1000, float:5.74E-42)
            byte[] r11 = new byte[r15]
            r14.HISPj7KHQ7 = r11
            short[] r11 = new short[r15]
            r14.Wja3o2vx62 = r11
            int[] r11 = new int[r15]
            r14.BsUTWEAMAI = r11
            r11 = 9973(0x26f5, float:1.3975E-41)
            short[] r15 = new short[r11]
            r14.eyd3OXAZgV = r15
            r14.Wja3o2vx62(r7)
            r15 = 9
            r13.HISPj7KHQ7(r10, r15)
            byte[] r15 = new byte[r12]
            r16 = 510(0x1fe, float:7.15E-43)
            r5 = r4
            r7 = r5
            r17 = 9
            r18 = -1
        L_0x022a:
            if (r5 >= r9) goto L_0x02f2
            java.lang.System.arraycopy(r3, r7, r15, r4, r12)
            int r19 = r12 + -1
            r4 = r19
        L_0x0233:
            if (r4 < r8) goto L_0x0244
            byte r19 = r15[r4]
            int r20 = r4 + -4
            byte r20 = r15[r20]
            int r8 = r19 - r20
            byte r8 = (byte) r8
            r15[r4] = r8
            int r4 = r4 + -1
            r8 = 4
            goto L_0x0233
        L_0x0244:
            r4 = r16
            r8 = r17
            r10 = r18
            r11 = 0
        L_0x024b:
            if (r11 >= r12) goto L_0x02d3
            r19 = r3
            byte r3 = r15[r11]
            r20 = r9
            r9 = -1
            if (r10 != r9) goto L_0x0261
            r9 = r3 & 255(0xff, float:3.57E-43)
            short r9 = (short) r9
            r22 = r6
            r21 = r15
        L_0x025d:
            r6 = 9973(0x26f5, float:1.3975E-41)
        L_0x025f:
            r15 = -1
            goto L_0x0293
        L_0x0261:
            int r9 = r3 << 8
            short r9 = (short) r9
            r9 = r9 ^ r10
            r17 = 65535(0xffff, float:9.1834E-41)
            r9 = r9 & r17
            r21 = r15
            r15 = 9973(0x26f5, float:1.3975E-41)
            int r9 = r9 % r15
        L_0x026f:
            short[] r15 = r14.eyd3OXAZgV
            short r15 = r15[r9]
            r22 = r6
            r6 = -1
            if (r15 == r6) goto L_0x028f
            short[] r6 = r14.Wja3o2vx62
            short r6 = r6[r15]
            if (r6 != r10) goto L_0x0287
            byte[] r6 = r14.HISPj7KHQ7
            byte r6 = r6[r15]
            if (r6 != r3) goto L_0x0287
            short r6 = (short) r15
            r9 = r6
            goto L_0x025d
        L_0x0287:
            int r9 = r9 + 2039
            r6 = 9973(0x26f5, float:1.3975E-41)
            int r9 = r9 % r6
            r6 = r22
            goto L_0x026f
        L_0x028f:
            r6 = 9973(0x26f5, float:1.3975E-41)
            r9 = -1
            goto L_0x025f
        L_0x0293:
            if (r9 == r15) goto L_0x0299
            r10 = r9
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x02c7
        L_0x0299:
            r13.HISPj7KHQ7(r10, r8)
            int r9 = r14.HISPj7KHQ7(r10, r3)
            if (r9 <= r4) goto L_0x02c0
            r4 = 12
            if (r8 != r4) goto L_0x02b6
            r9 = 256(0x100, float:3.59E-43)
            r13.HISPj7KHQ7(r9, r8)
            r4 = 8
            r14.Wja3o2vx62(r4)
            r4 = 8
            r10 = 1
            int r4 = r4 + r10
            r8 = r4
            goto L_0x02bb
        L_0x02b6:
            r9 = 256(0x100, float:3.59E-43)
            r10 = 1
            int r8 = r8 + 1
        L_0x02bb:
            int r4 = r10 << r8
            int r4 = r4 + -2
            goto L_0x02c2
        L_0x02c0:
            r9 = 256(0x100, float:3.59E-43)
        L_0x02c2:
            short r3 = (short) r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            short r3 = (short) r3
            r10 = r3
        L_0x02c7:
            int r11 = r11 + 1
            r3 = r19
            r9 = r20
            r15 = r21
            r6 = r22
            goto L_0x024b
        L_0x02d3:
            r19 = r3
            r22 = r6
            r20 = r9
            r21 = r15
            r6 = 9973(0x26f5, float:1.3975E-41)
            r9 = 256(0x100, float:3.59E-43)
            int r7 = r7 + r12
            int r5 = r5 + 1
            r16 = r4
            r11 = r6
            r17 = r8
            r18 = r10
            r6 = r22
            r4 = 0
            r8 = 4
            r10 = r9
            r9 = r20
            goto L_0x022a
        L_0x02f2:
            r22 = r6
            r10 = r18
            r3 = -1
            r8 = r17
            if (r10 == r3) goto L_0x02fe
            r13.HISPj7KHQ7(r10, r8)
        L_0x02fe:
            r3 = 257(0x101, float:3.6E-43)
            r13.HISPj7KHQ7(r3, r8)
            int r3 = r13.eyd3OXAZgV
            int r4 = r13.DxDJysLV5r
            r5 = 8
            if (r4 != r5) goto L_0x030d
            r4 = 0
            goto L_0x030e
        L_0x030d:
            r4 = 1
        L_0x030e:
            int r3 = r3 + r4
            if (r3 <= 0) goto L_0x0328
            boolean r4 = r13.BsUTWEAMAI
            java.io.OutputStream r5 = r13.HISPj7KHQ7
            if (r4 == 0) goto L_0x031a
            r5.write(r3)
        L_0x031a:
            byte[] r4 = r13.Wja3o2vx62
            r6 = 0
            r5.write(r4, r6, r3)
            r4[r6] = r6
            r13.eyd3OXAZgV = r6
            r3 = 8
            r13.DxDJysLV5r = r3
        L_0x0328:
            byte[] r2 = r2.toByteArray()
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r3 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r4 = 273(0x111, float:3.83E-43)
            r5 = 1
            r6 = 4
            r3.<init>(r4, r6, r5)
            r3.HISPj7KHQ7 = r2
            r1.HISPj7KHQ7(r3)
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r3 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            r4 = 279(0x117, float:3.91E-43)
            int r2 = r2.length
            r5 = 2
            r3.<init>(r4, r2, r5)
            r1.HISPj7KHQ7(r3)
            byte[] r2 = r0.icc
            if (r2 == 0) goto L_0x0359
            oOOO0O0O.o0ooO0Oo.cWbN6pumKk r3 = new oOOO0O0O.o0ooO0Oo.cWbN6pumKk
            int r4 = r2.length
            r5 = 7
            r6 = 34675(0x8773, float:4.859E-41)
            r3.<init>(r6, r5, r4)
            r3.HISPj7KHQ7 = r2
            r1.HISPj7KHQ7(r3)
        L_0x0359:
            r2 = r22
            r1.Wja3o2vx62(r2)
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType.CCITT
            r0.streamContentType = r1
            byte[] r1 = r2.toByteArray()
            r0.imageBytes = r1
            goto L_0x0400
        L_0x036a:
            com.itextpdf.text.exceptions.UnsupportedPdfException r1 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.String r3 = "N.value.1.is.not.supported"
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.HISPj7KHQ7(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x0376:
            com.itextpdf.text.exceptions.UnsupportedPdfException r1 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r9, r2)
            r1.<init>(r2)
            throw r1
        L_0x0384:
            com.itextpdf.text.exceptions.UnsupportedPdfException r1 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r9, r2)
            r1.<init>(r2)
            throw r1
        L_0x0392:
            com.itextpdf.text.exceptions.UnsupportedPdfException r1 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.String r2 = "the.color.depth.1.is.not.supported"
            int r3 = r0.bpc
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.HISPj7KHQ7(r3, r2)
            r1.<init>(r2)
            throw r1
        L_0x03a0:
            r2 = r6
            oOOO0O0O.o0ooO0Oo.DxDJysLV5r r3 = new oOOO0O0O.o0ooO0Oo.DxDJysLV5r
            r3.<init>(r2)
            if (r1 == 0) goto L_0x03d3
            int r4 = r0.pngBitDepth
            r5 = 1
            if (r4 != r5) goto L_0x03d3
            r4 = 0
            com.itextpdf.text.pdf.PdfNumber r6 = r1.getAsNumber(r4)
            int r6 = r6.intValue()
            if (r6 != r5) goto L_0x03d3
            com.itextpdf.text.pdf.PdfNumber r1 = r1.getAsNumber(r5)
            int r1 = r1.intValue()
            if (r1 != 0) goto L_0x03d3
            byte[] r1 = r0.imageBytes
            int r1 = r1.length
        L_0x03c5:
            if (r4 >= r1) goto L_0x03d3
            byte[] r5 = r0.imageBytes
            byte r6 = r5[r4]
            r6 = r6 ^ 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r5[r4] = r6
            int r4 = r4 + 1
            goto L_0x03c5
        L_0x03d3:
            int r1 = r0.width
            int r4 = r0.height
            int r5 = r0.pngBitDepth
            int r6 = r0.pngColorType
            r3.R7N8DF4OVS(r1, r4, r5, r6)
            byte[] r1 = r0.icc
            if (r1 == 0) goto L_0x03e5
            r3.cWbN6pumKk(r1)
        L_0x03e5:
            byte[] r1 = r0.palette
            if (r1 == 0) goto L_0x03ec
            r3.SJowARcXwM(r1)
        L_0x03ec:
            byte[] r1 = r0.imageBytes
            int r4 = r0.stride
            r3.DxDJysLV5r(r4, r1)
            r3.BsUTWEAMAI()
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r1 = com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType.PNG
            r0.streamContentType = r1
            byte[] r1 = r2.toByteArray()
            r0.imageBytes = r1
        L_0x0400:
            return
        L_0x0401:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            com.itextpdf.text.pdf.parser.PdfImageObject$ImageBytesType r2 = r0.streamContentType
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "Decoding.can't.happen.on.this.type.of.stream.(.1.)"
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r3, r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooOooo.C6807Wja3o2vx62.<init>(com.itextpdf.text.pdf.PRStream):void");
    }

    public final void HISPj7KHQ7(PdfObject pdfObject, boolean z) {
        int i;
        if (pdfObject == null && (i = this.bpc) == 1) {
            this.stride = ((this.width * i) + 7) / 8;
            this.pngColorType = 0;
        } else if (PdfName.DEVICEGRAY.equals(pdfObject)) {
            this.stride = ((this.width * this.bpc) + 7) / 8;
            this.pngColorType = 0;
        } else if (PdfName.DEVICERGB.equals(pdfObject)) {
            int i2 = this.bpc;
            if (i2 == 8 || i2 == 16) {
                this.stride = (((this.width * i2) * 3) + 7) / 8;
                this.pngColorType = 2;
            }
        } else if (pdfObject instanceof PdfArray) {
            PdfArray pdfArray = (PdfArray) pdfObject;
            PdfObject directObject = pdfArray.getDirectObject(0);
            if (PdfName.CALGRAY.equals(directObject)) {
                this.stride = ((this.width * this.bpc) + 7) / 8;
                this.pngColorType = 0;
            } else if (PdfName.CALRGB.equals(directObject)) {
                int i3 = this.bpc;
                if (i3 == 8 || i3 == 16) {
                    this.stride = (((this.width * i3) * 3) + 7) / 8;
                    this.pngColorType = 2;
                }
            } else if (PdfName.ICCBASED.equals(directObject)) {
                PRStream pRStream = (PRStream) pdfArray.getDirectObject(1);
                int intValue = pRStream.getAsNumber(PdfName.N).intValue();
                if (intValue == 1) {
                    this.stride = ((this.width * this.bpc) + 7) / 8;
                    this.pngColorType = 0;
                    this.icc = o000000O.OooO0oo(pRStream);
                } else if (intValue == 3) {
                    this.stride = (((this.width * this.bpc) * 3) + 7) / 8;
                    this.pngColorType = 2;
                    this.icc = o000000O.OooO0oo(pRStream);
                }
            } else if (z && PdfName.INDEXED.equals(directObject)) {
                HISPj7KHQ7(pdfArray.getDirectObject(1), false);
                if (this.pngColorType == 2) {
                    PdfObject directObject2 = pdfArray.getDirectObject(3);
                    if (directObject2 instanceof PdfString) {
                        this.palette = ((PdfString) directObject2).getBytes();
                    } else if (directObject2 instanceof PRStream) {
                        this.palette = o000000O.OooO0oo((PRStream) directObject2);
                    }
                    this.stride = ((this.width * this.bpc) + 7) / 8;
                    this.pngColorType = 3;
                }
            }
        }
    }

    public final byte[] Wja3o2vx62() {
        return this.imageBytes;
    }
}
