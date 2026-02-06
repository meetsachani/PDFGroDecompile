package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.InvalidPdfException;
import com.itextpdf.text.pdf.PRIndirectReference;
import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PRTokeniser$TokenType;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfBoolean;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNull;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6671HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6675OooO0Oo;
import oOOO0O0O.o0ooO00o.C6677OooO0o0;
import oOOO0O0O.o0ooO00o.C6679OooO0oo;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooO0O.C6689Wja3o2vx62;
import oOOO0O0O.o0ooO0O.C6690eyd3OXAZgV;
import oOOO0O0O.o0ooOO0o.C6801Wja3o2vx62;

public final class o000000O {
    private static final C6687DxDJysLV5r LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
    public static boolean OooOO0O = false;
    public static final PdfName[] OooOO0o = {PdfName.MEDIABOX, PdfName.ROTATE, PdfName.RESOURCES, PdfName.CROPBOX};
    public static final byte[] OooOOO = C6752Oooooo0.eyd3OXAZgV("endobj", (String) null);
    public static final byte[] OooOOO0 = C6752Oooooo0.eyd3OXAZgV("endstream", (String) null);
    public static final C6690eyd3OXAZgV OooOOOO = C6689Wja3o2vx62.HISPj7KHQ7();
    public ArrayList BsUTWEAMAI;
    public C6726Oooo0 DxDJysLV5r;
    public C6735Oooo0oo HISPj7KHQ7;
    public long OooO;
    public boolean OooO00o = false;
    public boolean OooO0O0 = false;
    public boolean OooO0OO = false;
    public char OooO0Oo;
    public final byte[] OooO0o = null;
    public C6751Oooooo OooO0o0;
    public final ArrayList OooO0oO = new ArrayList();
    public int OooO0oo;
    public C6730Oooo0O0 OooOO0;
    public o000000 OyIbF7L6XB;
    public PdfDictionary R7N8DF4OVS;
    public PdfDictionary SJowARcXwM;
    public long[] Wja3o2vx62;
    private boolean appendable;
    public PdfDictionary cWbN6pumKk;
    private PRIndirectReference cryptoRef;
    private boolean encryptionError;
    public HashMap eyd3OXAZgV;
    private long fileLength;
    private boolean hybridXref;
    /* access modifiers changed from: private */
    public int lastXrefPartial = -1;
    private int objGen;
    private int objNum;
    private boolean ownerPasswordUsed;
    /* access modifiers changed from: private */
    public boolean partial;
    private int readDepth = 0;
    private final C6801Wja3o2vx62 viewerPreferences = new C6801Wja3o2vx62();

    public o000000O(String str, byte[] bArr) {
        C6677OooO0o0 oooO0o0 = new C6677OooO0o0();
        oooO0o0.eyd3OXAZgV(false);
        oooO0o0.DxDJysLV5r();
        C6675OooO0Oo Wja3o2vx622 = oooO0o0.Wja3o2vx62(str);
        this.OooO0o = bArr;
        this.partial = false;
        this.OooOO0 = null;
        try {
            this.HISPj7KHQ7 = OooO0O0(Wja3o2vx622);
            if (this.partial) {
                OooOOoo();
            } else {
                OooOOo();
            }
            OooOOOO.HISPj7KHQ7();
        } catch (IOException e) {
            Wja3o2vx622.close();
            throw e;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:0|(1:2)(1:3)|4|(3:5|6|(1:8)(1:43))|13|14|15|16|17|18) */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:22|23|24|25|44) */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:27|28|29|30|31|32|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x002e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0037 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0043 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x004b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] HISPj7KHQ7(byte[] r3, boolean r4, java.io.ByteArrayOutputStream r5) {
        /*
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r3)
            java.util.zip.InflaterInputStream r3 = new java.util.zip.InflaterInputStream
            r3.<init>(r0)
            if (r4 == 0) goto L_0x000f
            r0 = 4092(0xffc, float:5.734E-42)
            goto L_0x0010
        L_0x000f:
            r0 = 1
        L_0x0010:
            byte[] r0 = new byte[r0]
        L_0x0012:
            int r1 = r3.read(r0)     // Catch:{ MemoryLimitsAwareException -> 0x001f, Exception -> 0x0032 }
            if (r1 < 0) goto L_0x0021
            r2 = 0
            r5.write(r0, r2, r1)     // Catch:{ MemoryLimitsAwareException -> 0x001f, Exception -> 0x0032 }
            goto L_0x0012
        L_0x001d:
            r4 = move-exception
            goto L_0x0048
        L_0x001f:
            r4 = move-exception
            goto L_0x0047
        L_0x0021:
            r3.close()     // Catch:{ MemoryLimitsAwareException -> 0x001f, Exception -> 0x0032 }
            r5.close()     // Catch:{ MemoryLimitsAwareException -> 0x001f, Exception -> 0x0032 }
            byte[] r4 = r5.toByteArray()     // Catch:{ MemoryLimitsAwareException -> 0x001f, Exception -> 0x0032 }
            r3.close()     // Catch:{ IOException -> 0x002e }
        L_0x002e:
            r5.close()     // Catch:{ IOException -> 0x0031 }
        L_0x0031:
            return r4
        L_0x0032:
            if (r4 == 0) goto L_0x003c
            r3.close()     // Catch:{ IOException -> 0x0037 }
        L_0x0037:
            r5.close()     // Catch:{ IOException -> 0x003a }
        L_0x003a:
            r3 = 0
            return r3
        L_0x003c:
            byte[] r4 = r5.toByteArray()     // Catch:{ all -> 0x001d }
            r3.close()     // Catch:{ IOException -> 0x0043 }
        L_0x0043:
            r5.close()     // Catch:{ IOException -> 0x0046 }
        L_0x0046:
            return r4
        L_0x0047:
            throw r4     // Catch:{ all -> 0x001d }
        L_0x0048:
            r3.close()     // Catch:{ IOException -> 0x004b }
        L_0x004b:
            r5.close()     // Catch:{ IOException -> 0x004e }
        L_0x004e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.HISPj7KHQ7(byte[], boolean, java.io.ByteArrayOutputStream):byte[]");
    }

    public static byte[] OooO(PRStream pRStream) {
        o0000 cWbN6pumKk2 = pRStream.getReader().HISPj7KHQ7.cWbN6pumKk();
        try {
            cWbN6pumKk2.DxDJysLV5r();
            return OooOO0(pRStream, cWbN6pumKk2);
        } finally {
            try {
                cWbN6pumKk2.close();
            } catch (Exception unused) {
            }
        }
    }

    public static C6735Oooo0oo OooO0O0(C6675OooO0Oo oooO0Oo) {
        C6735Oooo0oo oooo0oo = new C6735Oooo0oo(new o0000(oooO0Oo));
        String OooO0o2 = oooo0oo.OooO0o(1024);
        int indexOf = OooO0o2.indexOf("%PDF-");
        if (indexOf >= 0 || (indexOf = OooO0o2.indexOf("%FDF-")) >= 0) {
            return indexOf != 0 ? new C6735Oooo0oo(new o0000((C6675OooO0Oo) new C6679OooO0oo(oooO0Oo, (long) indexOf))) : oooo0oo;
        }
        throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("pdf.header.not.found", new Object[0]));
    }

    public static PdfObject OooO0o(PdfObject pdfObject, PdfObject pdfObject2) {
        PRIndirectReference indRef;
        PdfObject pdfBoolean;
        if (pdfObject == null) {
            return null;
        }
        if (pdfObject.isIndirect()) {
            return OooO0o0(pdfObject);
        }
        if (!(pdfObject2 == null || (indRef = pdfObject2.getIndRef()) == null || !indRef.getReader().appendable)) {
            int type = pdfObject.type();
            if (type == 1) {
                pdfBoolean = new PdfBoolean(((PdfBoolean) pdfObject).booleanValue());
            } else if (type != 4) {
                if (type == 8) {
                    pdfObject = new PdfNull();
                }
                pdfObject.setIndRef(indRef);
            } else {
                pdfBoolean = new PdfName(pdfObject.getBytes());
            }
            pdfObject = pdfBoolean;
            pdfObject.setIndRef(indRef);
        }
        return pdfObject;
    }

    public static PdfObject OooO0o0(PdfObject pdfObject) {
        PdfObject pdfBoolean;
        if (pdfObject == null) {
            return null;
        }
        if (!pdfObject.isIndirect()) {
            return pdfObject;
        }
        try {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            int number = pRIndirectReference.getNumber();
            boolean z = pRIndirectReference.getReader().appendable;
            PdfObject OooO0Oo2 = pRIndirectReference.getReader().OooO0Oo(number);
            if (OooO0Oo2 == null) {
                return null;
            }
            if (z) {
                int type = OooO0Oo2.type();
                if (type == 1) {
                    pdfBoolean = new PdfBoolean(((PdfBoolean) OooO0Oo2).booleanValue());
                } else if (type != 4) {
                    if (type == 8) {
                        OooO0Oo2 = new PdfNull();
                    }
                    OooO0Oo2.setIndRef(pRIndirectReference);
                } else {
                    pdfBoolean = new PdfName(OooO0Oo2.getBytes());
                }
                OooO0Oo2 = pdfBoolean;
                OooO0Oo2.setIndRef(pRIndirectReference);
            }
            return OooO0Oo2;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static PdfObject OooO0oO(PdfObject pdfObject) {
        int i;
        PdfObject OooO0o02 = OooO0o0(pdfObject);
        if (pdfObject != null && pdfObject.isIndirect() && (pdfObject instanceof PRIndirectReference)) {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            o000000O reader = pRIndirectReference.getReader();
            if (reader.partial && (i = reader.lastXrefPartial) != -1 && i == pRIndirectReference.getNumber()) {
                reader.BsUTWEAMAI.set(reader.lastXrefPartial, (Object) null);
            }
            reader.lastXrefPartial = -1;
        }
        return OooO0o02;
    }

    public static byte[] OooO0oo(PRStream pRStream) {
        o0000 cWbN6pumKk2 = pRStream.getReader().HISPj7KHQ7.cWbN6pumKk();
        try {
            cWbN6pumKk2.DxDJysLV5r();
            return cWbN6pumKk(OooOO0(pRStream, cWbN6pumKk2), pRStream, C6714OooOo0.Wja3o2vx62());
        } finally {
            try {
                cWbN6pumKk2.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] OooOO0(PRStream pRStream, o0000 o0000) {
        o000000O reader = pRStream.getReader();
        if (pRStream.getOffset() < 0) {
            return pRStream.getBytes();
        }
        int length = pRStream.getLength();
        byte[] bArr = new byte[length];
        o0000.OooO00o(pRStream.getOffset());
        int i = 0;
        o0000.readFully(bArr, 0, length);
        C6751Oooooo oooooo = reader.OooO0o0;
        if (oooooo != null) {
            PdfObject OooO0oO2 = OooO0oO(pRStream.get(PdfName.FILTER));
            ArrayList<PdfObject> arrayList = new ArrayList<>();
            if (OooO0oO2 != null) {
                if (OooO0oO2.isName()) {
                    arrayList.add(OooO0oO2);
                } else if (OooO0oO2.isArray()) {
                    arrayList = ((PdfArray) OooO0oO2).getArrayList();
                }
            }
            while (i < arrayList.size()) {
                PdfObject OooO0oO3 = OooO0oO(arrayList.get(i));
                if (OooO0oO3 == null || !OooO0oO3.toString().equals("/Crypt")) {
                    i++;
                }
            }
            oooooo.OooO0o0(pRStream.getObjNum(), pRStream.getObjGen());
            return oooooo.BsUTWEAMAI(bArr);
        }
        return bArr;
    }

    public static PdfObject OooOOO0(PdfObject pdfObject) {
        if (pdfObject == null || pdfObject.isNull()) {
            return null;
        }
        PdfObject OooO0oO2 = OooO0oO(pdfObject);
        if (pdfObject.isIndirect()) {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            o000000O reader = pRIndirectReference.getReader();
            int number = pRIndirectReference.getNumber();
            reader.BsUTWEAMAI.set(number, (Object) null);
            if (reader.partial) {
                reader.Wja3o2vx62[number * 2] = -1;
            }
        }
        return OooO0oO2;
    }

    public static byte[] SJowARcXwM(PdfDictionary pdfDictionary, byte[] bArr) {
        PdfObject OooO0o02;
        PdfDictionary pdfDictionary2 = pdfDictionary;
        byte[] bArr2 = bArr;
        if (pdfDictionary2 == null || !pdfDictionary.isDictionary() || (OooO0o02 = OooO0o0(pdfDictionary2.get(PdfName.PREDICTOR))) == null || !OooO0o02.isNumber()) {
            return bArr2;
        }
        int intValue = ((PdfNumber) OooO0o02).intValue();
        if (intValue < 10 && intValue != 2) {
            return bArr2;
        }
        PdfObject OooO0o03 = OooO0o0(pdfDictionary2.get(PdfName.COLUMNS));
        int intValue2 = (OooO0o03 == null || !OooO0o03.isNumber()) ? 1 : ((PdfNumber) OooO0o03).intValue();
        PdfObject OooO0o04 = OooO0o0(pdfDictionary2.get(PdfName.COLORS));
        int intValue3 = (OooO0o04 == null || !OooO0o04.isNumber()) ? 1 : ((PdfNumber) OooO0o04).intValue();
        PdfObject OooO0o05 = OooO0o0(pdfDictionary2.get(PdfName.BITSPERCOMPONENT));
        int intValue4 = (OooO0o05 == null || !OooO0o05.isNumber()) ? 8 : ((PdfNumber) OooO0o05).intValue();
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr2));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr2.length);
        int i = (intValue3 * intValue4) / 8;
        int i2 = (((intValue3 * intValue2) * intValue4) + 7) / 8;
        byte[] bArr3 = new byte[i2];
        byte[] bArr4 = new byte[i2];
        if (intValue == 2) {
            if (intValue4 == 8) {
                int length = bArr2.length / i2;
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 * i2;
                    for (int i5 = i; i5 < i2; i5++) {
                        int i6 = i4 + i5;
                        bArr2[i6] = (byte) (bArr2[i6] + bArr2[i6 - i]);
                    }
                }
            }
            return bArr2;
        }
        while (true) {
            try {
                int read = dataInputStream.read();
                if (read < 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                dataInputStream.readFully(bArr3, 0, i2);
                if (read != 0) {
                    if (read == 1) {
                        for (int i7 = i; i7 < i2; i7++) {
                            bArr3[i7] = (byte) (bArr3[i7] + bArr3[i7 - i]);
                        }
                    } else if (read == 2) {
                        for (int i8 = 0; i8 < i2; i8++) {
                            bArr3[i8] = (byte) (bArr3[i8] + bArr4[i8]);
                        }
                    } else if (read == 3) {
                        for (int i9 = 0; i9 < i; i9++) {
                            bArr3[i9] = (byte) ((bArr4[i9] / 2) + bArr3[i9]);
                        }
                        for (int i10 = i; i10 < i2; i10++) {
                            bArr3[i10] = (byte) ((((bArr3[i10 - i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (bArr4[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) / 2) + bArr3[i10]);
                        }
                    } else if (read == 4) {
                        for (int i11 = 0; i11 < i; i11++) {
                            bArr3[i11] = (byte) (bArr3[i11] + bArr4[i11]);
                        }
                        for (int i12 = i; i12 < i2; i12++) {
                            int i13 = i12 - i;
                            byte b2 = bArr3[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            byte b3 = bArr4[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            byte b4 = bArr4[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            int i14 = (b2 + b3) - b4;
                            int abs = Math.abs(i14 - b2);
                            int abs2 = Math.abs(i14 - b3);
                            int abs3 = Math.abs(i14 - b4);
                            if (abs > abs2 || abs > abs3) {
                                b2 = abs2 <= abs3 ? b3 : b4;
                            }
                            bArr3[i12] = (byte) (bArr3[i12] + ((byte) b2));
                        }
                    } else {
                        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("png.filter.unknown", new Object[0]));
                    }
                }
                try {
                    byteArrayOutputStream.write(bArr3);
                } catch (IOException unused) {
                }
                byte[] bArr5 = bArr4;
                bArr4 = bArr3;
                bArr3 = bArr5;
            } catch (Exception unused2) {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0112 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] cWbN6pumKk(byte[] r10, com.itextpdf.text.pdf.PdfDictionary r11, java.util.Map r12) {
        /*
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.FILTER
            com.itextpdf.text.pdf.PdfObject r0 = r11.get(r0)
            com.itextpdf.text.pdf.PdfObject r0 = OooO0oO(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 == 0) goto L_0x0027
            boolean r2 = r0.isName()
            if (r2 == 0) goto L_0x001b
            r1.add(r0)
            goto L_0x0027
        L_0x001b:
            boolean r2 = r0.isArray()
            if (r2 == 0) goto L_0x0027
            com.itextpdf.text.pdf.PdfArray r0 = (com.itextpdf.text.pdf.PdfArray) r0
            java.util.ArrayList r1 = r0.getArrayList()
        L_0x0027:
            boolean r0 = r11 instanceof com.itextpdf.text.pdf.PRStream
            r2 = 0
            if (r0 == 0) goto L_0x003c
            r0 = r11
            com.itextpdf.text.pdf.PRStream r0 = (com.itextpdf.text.pdf.PRStream) r0
            oOOO0O0O.o0ooO0OO.o000000O r3 = r0.getReader()
            if (r3 == 0) goto L_0x003c
            oOOO0O0O.o0ooO0OO.o000000O r0 = r0.getReader()
            oOOO0O0O.o0ooO0OO.Oooo0O0 r0 = r0.OooOO0
            goto L_0x003d
        L_0x003c:
            r0 = r2
        L_0x003d:
            r3 = 0
            if (r0 == 0) goto L_0x0066
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5 = r3
        L_0x0046:
            int r6 = r1.size()
            if (r5 >= r6) goto L_0x005f
            java.lang.Object r6 = r1.get(r5)
            com.itextpdf.text.pdf.PdfName r6 = (com.itextpdf.text.pdf.PdfName) r6
            boolean r6 = r4.add(r6)
            if (r6 != 0) goto L_0x005c
            r0.HISPj7KHQ7()
            goto L_0x005f
        L_0x005c:
            int r5 = r5 + 1
            goto L_0x0046
        L_0x005f:
            int r4 = r1.size()
            if (r5 != r4) goto L_0x0066
            r0 = r2
        L_0x0066:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.DECODEPARMS
            com.itextpdf.text.pdf.PdfObject r5 = r11.get(r5)
            com.itextpdf.text.pdf.PdfObject r5 = OooO0oO(r5)
            if (r5 == 0) goto L_0x0083
            boolean r6 = r5.isDictionary()
            if (r6 != 0) goto L_0x008d
            boolean r6 = r5.isArray()
            if (r6 != 0) goto L_0x008d
        L_0x0083:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.DP
            com.itextpdf.text.pdf.PdfObject r5 = r11.get(r5)
            com.itextpdf.text.pdf.PdfObject r5 = OooO0oO(r5)
        L_0x008d:
            if (r5 == 0) goto L_0x00a5
            boolean r6 = r5.isDictionary()
            if (r6 == 0) goto L_0x0099
            r4.add(r5)
            goto L_0x00a5
        L_0x0099:
            boolean r6 = r5.isArray()
            if (r6 == 0) goto L_0x00a5
            com.itextpdf.text.pdf.PdfArray r5 = (com.itextpdf.text.pdf.PdfArray) r5
            java.util.ArrayList r4 = r5.getArrayList()
        L_0x00a5:
            int r5 = r1.size()
            if (r3 >= r5) goto L_0x0125
            java.lang.Object r5 = r1.get(r3)
            com.itextpdf.text.pdf.PdfName r5 = (com.itextpdf.text.pdf.PdfName) r5
            java.lang.Object r6 = r12.get(r5)
            oOOO0O0O.o0ooO0OO.OooOOoo r6 = (oOOO0O0O.o0ooO0OO.C6712OooOOoo) r6
            if (r6 == 0) goto L_0x0115
            int r7 = r4.size()
            if (r3 >= r7) goto L_0x0106
            java.lang.Object r7 = r4.get(r3)
            com.itextpdf.text.pdf.PdfObject r7 = (com.itextpdf.text.pdf.PdfObject) r7
            com.itextpdf.text.pdf.PdfObject r7 = OooO0o0(r7)
            boolean r8 = r7 instanceof com.itextpdf.text.pdf.PdfDictionary
            if (r8 == 0) goto L_0x00d0
            com.itextpdf.text.pdf.PdfDictionary r7 = (com.itextpdf.text.pdf.PdfDictionary) r7
            goto L_0x0107
        L_0x00d0:
            if (r7 == 0) goto L_0x0106
            boolean r8 = r7 instanceof com.itextpdf.text.pdf.PdfNull
            if (r8 != 0) goto L_0x0106
            boolean r8 = r7 instanceof com.itextpdf.text.pdf.PdfLiteral
            if (r8 == 0) goto L_0x00ee
            java.lang.String r8 = "null"
            byte[] r8 = r8.getBytes()
            r9 = r7
            com.itextpdf.text.pdf.PdfLiteral r9 = (com.itextpdf.text.pdf.PdfLiteral) r9
            byte[] r9 = r9.getBytes()
            boolean r8 = java.util.Arrays.equals(r8, r9)
            if (r8 == 0) goto L_0x00ee
            goto L_0x0106
        L_0x00ee:
            com.itextpdf.text.exceptions.UnsupportedPdfException r10 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.Class r11 = r7.getClass()
            java.lang.String r11 = r11.toString()
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r12 = "the.decode.parameter.type.1.is.not.supported"
            java.lang.String r11 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r12, r11)
            r10.<init>(r11)
            throw r10
        L_0x0106:
            r7 = r2
        L_0x0107:
            byte[] r10 = r6.HISPj7KHQ7(r10, r5, r7, r11)
            if (r0 == 0) goto L_0x0112
            int r5 = r10.length
            long r5 = (long) r5
            r0.Wja3o2vx62(r5)
        L_0x0112:
            int r3 = r3 + 1
            goto L_0x00a5
        L_0x0115:
            com.itextpdf.text.exceptions.UnsupportedPdfException r10 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.String r11 = "the.filter.1.is.not.supported"
            java.lang.Object[] r12 = new java.lang.Object[]{r5}
            java.lang.String r11 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r11, r12)
            r10.<init>(r11)
            throw r10
        L_0x0125:
            if (r0 == 0) goto L_0x012a
            r0.eyd3OXAZgV()
        L_0x012a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.cWbN6pumKk(byte[], com.itextpdf.text.pdf.PdfDictionary, java.util.Map):byte[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008c, code lost:
        r6 = OooOOO;
        r8 = r6.length;
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0090, code lost:
        if (r9 >= r8) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0096, code lost:
        if (r3[r9] == r6[r9]) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009a, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009d, code lost:
        r8 = r14 - 16;
        r0.HISPj7KHQ7.OooO0oO(r8);
        r2 = r0.HISPj7KHQ7.OooO0o(16).indexOf("endstream");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b0, code lost:
        if (r2 < 0) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b2, code lost:
        r14 = r8 + ((long) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b5, code lost:
        r12 = r14 - r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(com.itextpdf.text.pdf.PRStream r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            long r2 = r2.OooO00o()
            long r4 = r19.getOffset()
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.LENGTH
            com.itextpdf.text.pdf.PdfObject r6 = r1.get(r6)
            com.itextpdf.text.pdf.PdfObject r6 = OooO0oO(r6)
            java.lang.String r7 = "endstream"
            r8 = 1
            r9 = 0
            if (r6 == 0) goto L_0x0065
            int r12 = r6.type()
            r13 = 2
            if (r12 != r13) goto L_0x0065
            com.itextpdf.text.pdf.PdfNumber r6 = (com.itextpdf.text.pdf.PdfNumber) r6
            int r6 = r6.intValue()
            long r12 = (long) r6
            long r14 = r12 + r4
            r16 = 20
            long r2 = r2 - r16
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0037
            goto L_0x0067
        L_0x0037:
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            r2.OooO0oO(r14)
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            r3 = 20
            java.lang.String r2 = r2.OooO0o(r3)
            java.lang.String r3 = "\nendstream"
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L_0x0063
            java.lang.String r3 = "\r\nendstream"
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L_0x0063
            java.lang.String r3 = "\rendstream"
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L_0x0063
            boolean r2 = r2.startsWith(r7)
            if (r2 != 0) goto L_0x0063
            goto L_0x0067
        L_0x0063:
            r8 = r9
            goto L_0x0067
        L_0x0065:
            r12 = 0
        L_0x0067:
            if (r8 == 0) goto L_0x00ea
            r2 = 16
            byte[] r3 = new byte[r2]
            oOOO0O0O.o0ooO0OO.Oooo0oo r6 = r0.HISPj7KHQ7
            r6.OooO0oO(r4)
        L_0x0072:
            oOOO0O0O.o0ooO0OO.Oooo0oo r6 = r0.HISPj7KHQ7
            long r14 = r6.BsUTWEAMAI()
            oOOO0O0O.o0ooO0OO.Oooo0oo r6 = r0.HISPj7KHQ7
            boolean r6 = r6.OooO0o0(r9, r3)
            if (r6 != 0) goto L_0x0081
            goto L_0x00bb
        L_0x0081:
            byte[] r6 = OooOOO0
            int r8 = r6.length
        L_0x0084:
            if (r9 >= r8) goto L_0x00b5
            byte r10 = r3[r9]
            byte r11 = r6[r9]
            if (r10 == r11) goto L_0x00b8
            byte[] r6 = OooOOO
            int r8 = r6.length
            r9 = 0
        L_0x0090:
            if (r9 >= r8) goto L_0x009d
            byte r10 = r3[r9]
            byte r11 = r6[r9]
            if (r10 == r11) goto L_0x009a
            r9 = 0
            goto L_0x0072
        L_0x009a:
            int r9 = r9 + 1
            goto L_0x0090
        L_0x009d:
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r0.HISPj7KHQ7
            r8 = 16
            long r8 = r14 - r8
            r3.OooO0oO(r8)
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r0.HISPj7KHQ7
            java.lang.String r2 = r3.OooO0o(r2)
            int r2 = r2.indexOf(r7)
            if (r2 < 0) goto L_0x00b5
            long r2 = (long) r2
            long r14 = r8 + r2
        L_0x00b5:
            long r12 = r14 - r4
            goto L_0x00bb
        L_0x00b8:
            int r9 = r9 + 1
            goto L_0x0084
        L_0x00bb:
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            r3 = 2
            long r3 = r14 - r3
            r2.OooO0oO(r3)
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            int r2 = r2.OooO0Oo()
            r3 = 13
            r4 = 1
            if (r2 != r3) goto L_0x00d1
            long r12 = r12 - r4
        L_0x00d1:
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            long r14 = r14 - r4
            r2.OooO0oO(r14)
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r0.HISPj7KHQ7
            int r2 = r2.OooO0Oo()
            r3 = 10
            if (r2 != r3) goto L_0x00e2
            long r12 = r12 - r4
        L_0x00e2:
            r2 = 0
            int r4 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x00ea
            r10 = r2
            goto L_0x00eb
        L_0x00ea:
            r10 = r12
        L_0x00eb:
            int r2 = (int) r10
            r1.setLength(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.BsUTWEAMAI(com.itextpdf.text.pdf.PRStream):void");
    }

    public final PdfIndirectReference OooO00o() {
        PRIndirectReference pRIndirectReference = this.cryptoRef;
        if (pRIndirectReference == null) {
            return null;
        }
        return new PdfIndirectReference(0, pRIndirectReference.getNumber(), this.cryptoRef.getGeneration());
    }

    public final PdfDictionary OooO0OO(int i) {
        PdfDictionary pdfDictionary = (PdfDictionary) OooO0o0(this.OyIbF7L6XB.HISPj7KHQ7(i));
        if (pdfDictionary == null) {
            return null;
        }
        if (this.appendable) {
            pdfDictionary.setIndRef(this.OyIbF7L6XB.HISPj7KHQ7(i));
        }
        return pdfDictionary;
    }

    public final PdfObject OooO0Oo(int i) {
        try {
            this.lastXrefPartial = -1;
            if (i >= 0) {
                if (i < this.BsUTWEAMAI.size()) {
                    PdfObject pdfObject = (PdfObject) this.BsUTWEAMAI.get(i);
                    if (this.partial) {
                        if (pdfObject == null) {
                            if (i * 2 >= this.Wja3o2vx62.length) {
                                return null;
                            }
                            PdfObject OooOo00 = OooOo00(i);
                            this.lastXrefPartial = -1;
                            if (OooOo00 != null) {
                                this.lastXrefPartial = i;
                            }
                            return OooOo00;
                        }
                    }
                    return pdfObject;
                }
            }
            return null;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final boolean OooOO0O() {
        return this.appendable;
    }

    public final boolean OooOO0o() {
        return !this.OooO00o || this.ownerPasswordUsed || OooOO0O;
    }

    /* JADX WARNING: Removed duplicated region for block: B:158:0x034c  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x03e5  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0412 A[LOOP:2: B:194:0x040c->B:196:0x0412, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0424  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO() {
        /*
            r21 = this;
            r1 = r21
            boolean r0 = r1.OooO00o
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            com.itextpdf.text.pdf.PdfDictionary r0 = r1.cWbN6pumKk
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.ENCRYPT
            com.itextpdf.text.pdf.PdfObject r0 = r0.get(r2)
            if (r0 == 0) goto L_0x0435
            java.lang.String r2 = r0.toString()
            java.lang.String r3 = "null"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x001f
            goto L_0x0435
        L_0x001f:
            r2 = 1
            r1.encryptionError = r2
            r1.OooO00o = r2
            com.itextpdf.text.pdf.PdfObject r3 = OooO0o0(r0)
            com.itextpdf.text.pdf.PdfDictionary r3 = (com.itextpdf.text.pdf.PdfDictionary) r3
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.CF
            com.itextpdf.text.pdf.PdfDictionary r5 = r3.getAsDict(r4)
            if (r5 == 0) goto L_0x004f
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.STDCF
            com.itextpdf.text.pdf.PdfDictionary r5 = r5.getAsDict(r6)
            if (r5 == 0) goto L_0x004f
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.AUTHEVENT
            com.itextpdf.text.pdf.PdfName r5 = r5.getAsName(r6)
            if (r5 == 0) goto L_0x004f
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.EFOPEN
            int r5 = r5.compareTo((com.itextpdf.text.pdf.PdfName) r6)
            if (r5 != 0) goto L_0x004f
            boolean r5 = r1.ownerPasswordUsed
            if (r5 != 0) goto L_0x004f
            return
        L_0x004f:
            com.itextpdf.text.pdf.PdfDictionary r5 = r1.cWbN6pumKk
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.ID
            com.itextpdf.text.pdf.PdfArray r5 = r5.getAsArray(r6)
            java.util.ArrayList r6 = r1.OooO0oO
            r8 = 0
            if (r5 == 0) goto L_0x0079
            com.itextpdf.text.pdf.PdfObject r9 = r5.getPdfObject(r8)
            r6.remove(r9)
            java.lang.String r9 = r9.toString()
            byte[] r9 = oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r.R7N8DF4OVS(r9)
            int r10 = r5.size()
            if (r10 <= r2) goto L_0x007a
            com.itextpdf.text.pdf.PdfObject r5 = r5.getPdfObject(r2)
            r6.remove(r5)
            goto L_0x007a
        L_0x0079:
            r9 = 0
        L_0x007a:
            if (r9 != 0) goto L_0x007e
            byte[] r9 = new byte[r8]
        L_0x007e:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.FILTER
            com.itextpdf.text.pdf.PdfObject r5 = r3.get(r5)
            com.itextpdf.text.pdf.PdfObject r5 = OooO0oO(r5)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.STANDARD
            boolean r11 = r5.equals(r10)
            java.lang.String r12 = "no.compatible.encryption.found"
            java.lang.String r13 = "cf.not.found.encryption"
            java.lang.String r15 = "false"
            java.lang.String r14 = "illegal.length.value"
            if (r11 == 0) goto L_0x0223
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.U
            com.itextpdf.text.pdf.PdfObject r17 = r3.get(r11)
            java.lang.String r17 = r17.toString()
            com.itextpdf.text.pdf.PdfObject r11 = r3.get(r11)
            r6.remove(r11)
            byte[] r11 = oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r.R7N8DF4OVS(r17)
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.O
            com.itextpdf.text.pdf.PdfObject r18 = r3.get(r2)
            java.lang.String r18 = r18.toString()
            com.itextpdf.text.pdf.PdfObject r2 = r3.get(r2)
            r6.remove(r2)
            byte[] r2 = oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r.R7N8DF4OVS(r18)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.OE
            boolean r19 = r3.contains(r7)
            if (r19 == 0) goto L_0x00d1
            com.itextpdf.text.pdf.PdfObject r7 = r3.get(r7)
            r6.remove(r7)
        L_0x00d1:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.UE
            boolean r19 = r3.contains(r7)
            if (r19 == 0) goto L_0x00e0
            com.itextpdf.text.pdf.PdfObject r7 = r3.get(r7)
            r6.remove(r7)
        L_0x00e0:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.PERMS
            boolean r19 = r3.contains(r7)
            if (r19 == 0) goto L_0x00ef
            com.itextpdf.text.pdf.PdfObject r7 = r3.get(r7)
            r6.remove(r7)
        L_0x00ef:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.P
            com.itextpdf.text.pdf.PdfObject r7 = r3.get(r7)
            boolean r19 = r7.isNumber()
            if (r19 == 0) goto L_0x0214
            com.itextpdf.text.pdf.PdfNumber r7 = (com.itextpdf.text.pdf.PdfNumber) r7
            r19 = r9
            long r8 = r7.longValue()
            r1.OooO = r8
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.R
            com.itextpdf.text.pdf.PdfObject r7 = r3.get(r7)
            boolean r8 = r7.isNumber()
            if (r8 == 0) goto L_0x0205
            com.itextpdf.text.pdf.PdfNumber r7 = (com.itextpdf.text.pdf.PdfNumber) r7
            int r7 = r7.intValue()
            r1.OooO0oo = r7
            r8 = 2
            if (r7 == r8) goto L_0x01ff
            r8 = 3
            if (r7 == r8) goto L_0x01c2
            r8 = 4
            if (r7 == r8) goto L_0x014f
            r8 = 5
            if (r7 != r8) goto L_0x0141
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ENCRYPTMETADATA
            com.itextpdf.text.pdf.PdfObject r4 = r3.get(r4)
            if (r4 == 0) goto L_0x013e
            java.lang.String r4 = r4.toString()
            boolean r4 = r4.equals(r15)
            if (r4 == 0) goto L_0x013e
            r4 = 11
        L_0x0139:
            r7 = r4
            r4 = r11
        L_0x013b:
            r8 = 0
            goto L_0x033c
        L_0x013e:
            r4 = r11
            r7 = 3
            goto L_0x013b
        L_0x0141:
            com.itextpdf.text.exceptions.UnsupportedPdfException r0 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.String r2 = "unknown.encryption.type.r.eq.1"
            int r3 = r1.OooO0oo
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.HISPj7KHQ7(r3, r2)
            r0.<init>(r2)
            throw r0
        L_0x014f:
            com.itextpdf.text.pdf.PdfObject r4 = r3.get(r4)
            com.itextpdf.text.pdf.PdfDictionary r4 = (com.itextpdf.text.pdf.PdfDictionary) r4
            if (r4 == 0) goto L_0x01b5
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.STDCF
            com.itextpdf.text.pdf.PdfObject r4 = r4.get(r7)
            com.itextpdf.text.pdf.PdfDictionary r4 = (com.itextpdf.text.pdf.PdfDictionary) r4
            if (r4 == 0) goto L_0x01a6
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.V2
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.CFM
            com.itextpdf.text.pdf.PdfObject r9 = r4.get(r8)
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L_0x0172
            r20 = 1
            goto L_0x0180
        L_0x0172:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.AESV2
            com.itextpdf.text.pdf.PdfObject r4 = r4.get(r8)
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L_0x0199
            r20 = 2
        L_0x0180:
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ENCRYPTMETADATA
            com.itextpdf.text.pdf.PdfObject r4 = r3.get(r4)
            if (r4 == 0) goto L_0x0195
            java.lang.String r4 = r4.toString()
            boolean r4 = r4.equals(r15)
            if (r4 == 0) goto L_0x0195
            r4 = r20 | 8
            goto L_0x0139
        L_0x0195:
            r4 = r11
            r7 = r20
            goto L_0x013b
        L_0x0199:
            com.itextpdf.text.exceptions.UnsupportedPdfException r0 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r12, r2)
            r0.<init>(r2)
            throw r0
        L_0x01a6:
            r2 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r3 = "stdcf.not.found.encryption"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r3, r2)
            r0.<init>(r2)
            throw r0
        L_0x01b5:
            r2 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r13, r2)
            r0.<init>(r2)
            throw r0
        L_0x01c2:
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.LENGTH
            com.itextpdf.text.pdf.PdfObject r4 = r3.get(r4)
            boolean r7 = r4.isNumber()
            if (r7 == 0) goto L_0x01f2
            com.itextpdf.text.pdf.PdfNumber r4 = (com.itextpdf.text.pdf.PdfNumber) r4
            int r4 = r4.intValue()
            r7 = 128(0x80, float:1.794E-43)
            if (r4 > r7) goto L_0x01e5
            r7 = 40
            if (r4 < r7) goto L_0x01e5
            int r7 = r4 % 8
            if (r7 != 0) goto L_0x01e5
            r8 = r4
            r4 = r11
            r7 = 1
            goto L_0x033c
        L_0x01e5:
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            r4 = 0
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r14, r2)
            r0.<init>(r2)
            throw r0
        L_0x01f2:
            r4 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r14, r2)
            r0.<init>(r2)
            throw r0
        L_0x01ff:
            r4 = 0
            r7 = r4
            r8 = r7
            r4 = r11
            goto L_0x033c
        L_0x0205:
            r4 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r2 = "illegal.r.value"
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x0214:
            r4 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r2 = "illegal.p.value"
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x0223:
            r19 = r9
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.PUBSEC
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x0337
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.V
            com.itextpdf.text.pdf.PdfObject r0 = r3.get(r0)
            boolean r2 = r0.isNumber()
            if (r2 == 0) goto L_0x0328
            com.itextpdf.text.pdf.PdfNumber r0 = (com.itextpdf.text.pdf.PdfNumber) r0
            int r0 = r0.intValue()
            r2 = 1
            if (r0 == r2) goto L_0x0316
            r2 = 2
            if (r0 == r2) goto L_0x02d5
            r2 = 4
            if (r0 == r2) goto L_0x0258
            r2 = 5
            if (r0 != r2) goto L_0x024c
            goto L_0x0258
        L_0x024c:
            com.itextpdf.text.exceptions.UnsupportedPdfException r2 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            java.lang.String r3 = "unknown.encryption.type.v.eq.1"
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.HISPj7KHQ7(r0, r3)
            r2.<init>(r0)
            throw r2
        L_0x0258:
            com.itextpdf.text.pdf.PdfObject r0 = r3.get(r4)
            com.itextpdf.text.pdf.PdfDictionary r0 = (com.itextpdf.text.pdf.PdfDictionary) r0
            if (r0 == 0) goto L_0x02c8
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.DEFAULTCRYPTFILTER
            com.itextpdf.text.pdf.PdfObject r0 = r0.get(r2)
            com.itextpdf.text.pdf.PdfDictionary r0 = (com.itextpdf.text.pdf.PdfDictionary) r0
            if (r0 == 0) goto L_0x02b9
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.V2
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.CFM
            com.itextpdf.text.pdf.PdfObject r4 = r0.get(r3)
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x0279
            goto L_0x0292
        L_0x0279:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.AESV2
            com.itextpdf.text.pdf.PdfObject r4 = r0.get(r3)
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x0286
            goto L_0x0292
        L_0x0286:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.AESV3
            com.itextpdf.text.pdf.PdfObject r3 = r0.get(r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x02ac
        L_0x0292:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.ENCRYPTMETADATA
            com.itextpdf.text.pdf.PdfObject r2 = r0.get(r2)
            if (r2 == 0) goto L_0x02a2
            java.lang.String r2 = r2.toString()
            boolean r2 = r2.equals(r15)
        L_0x02a2:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.RECIPIENTS
            com.itextpdf.text.pdf.PdfObject r0 = r0.get(r2)
            com.itextpdf.text.pdf.PdfArray r0 = (com.itextpdf.text.pdf.PdfArray) r0
        L_0x02aa:
            r0 = 0
            goto L_0x031f
        L_0x02ac:
            com.itextpdf.text.exceptions.UnsupportedPdfException r0 = new com.itextpdf.text.exceptions.UnsupportedPdfException
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r12, r2)
            r0.<init>(r2)
            throw r0
        L_0x02b9:
            r2 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r3 = "defaultcryptfilter.not.found.encryption"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r3, r2)
            r0.<init>(r2)
            throw r0
        L_0x02c8:
            r2 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r13, r2)
            r0.<init>(r2)
            throw r0
        L_0x02d5:
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.LENGTH
            com.itextpdf.text.pdf.PdfObject r0 = r3.get(r0)
            boolean r2 = r0.isNumber()
            if (r2 == 0) goto L_0x0309
            com.itextpdf.text.pdf.PdfNumber r0 = (com.itextpdf.text.pdf.PdfNumber) r0
            int r0 = r0.intValue()
            r2 = 128(0x80, float:1.794E-43)
            if (r0 > r2) goto L_0x02fc
            r2 = 40
            if (r0 < r2) goto L_0x02fc
            int r0 = r0 % 8
            if (r0 != 0) goto L_0x02fc
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.RECIPIENTS
            com.itextpdf.text.pdf.PdfObject r0 = r3.get(r0)
            com.itextpdf.text.pdf.PdfArray r0 = (com.itextpdf.text.pdf.PdfArray) r0
            goto L_0x02aa
        L_0x02fc:
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r14, r2)
            r0.<init>(r2)
            throw r0
        L_0x0309:
            r2 = 0
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r14, r2)
            r0.<init>(r2)
            throw r0
        L_0x0316:
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.RECIPIENTS
            com.itextpdf.text.pdf.PdfObject r0 = r3.get(r0)
            com.itextpdf.text.pdf.PdfArray r0 = (com.itextpdf.text.pdf.PdfArray) r0
            goto L_0x02aa
        L_0x031f:
            throw r0     // Catch:{ Exception -> 0x0320 }
        L_0x0320:
            r0 = move-exception
            r2 = r0
            com.itextpdf.text.ExceptionConverter r0 = new com.itextpdf.text.ExceptionConverter
            r0.<init>(r2)
            throw r0
        L_0x0328:
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r2 = "illegal.v.value"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x0337:
            r2 = 0
            r4 = 0
            r7 = 0
            goto L_0x013b
        L_0x033c:
            oOOO0O0O.o0ooO0OO.Oooooo r9 = new oOOO0O0O.o0ooO0OO.Oooooo
            r9.<init>()
            r1.OooO0o0 = r9
            r9.OooO0Oo(r7, r8)
            boolean r9 = r5.equals(r10)
            if (r9 == 0) goto L_0x03e5
            int r5 = r1.OooO0oo
            byte[] r7 = r1.OooO0o
            r8 = 5
            if (r5 != r8) goto L_0x0367
            oOOO0O0O.o0ooO0OO.Oooooo r2 = r1.OooO0o0
            boolean r2 = r2.OooO0OO(r3, r7)
            r1.ownerPasswordUsed = r2
            oOOO0O0O.o0ooO0OO.Oooooo r2 = r1.OooO0o0
            r9 = r19
            r2.OooO00o = r9
            long r2 = r2.OyIbF7L6XB
            r1.OooO = r2
            goto L_0x040b
        L_0x0367:
            r9 = r19
            oOOO0O0O.o0ooO0OO.Oooooo r3 = r1.OooO0o0
            long r14 = r1.OooO
            r3.getClass()
            byte[] r5 = oOOO0O0O.o0ooO0OO.C6751Oooooo.OooO0O0(r7)
            byte[] r12 = r3.Wja3o2vx62(r2, r5)
            r10 = r3
            r11 = r9
            r13 = r2
            r10.OooO0oO(r11, r12, r13, r14)
            r3.OooO0oo()
            oOOO0O0O.o0ooO0OO.Oooooo r3 = r1.OooO0o0
            byte[] r3 = r3.BsUTWEAMAI
            int r5 = r1.OooO0oo
            r8 = 16
            r16 = 32
            r10 = 3
            if (r5 == r10) goto L_0x0395
            r10 = 4
            if (r5 != r10) goto L_0x0392
            goto L_0x0395
        L_0x0392:
            r5 = r16
            goto L_0x0396
        L_0x0395:
            r5 = r8
        L_0x0396:
            r10 = 0
        L_0x0397:
            if (r10 >= r5) goto L_0x03e1
            byte r11 = r4[r10]
            byte r12 = r3[r10]
            if (r11 == r12) goto L_0x03dd
            oOOO0O0O.o0ooO0OO.Oooooo r3 = r1.OooO0o0
            long r14 = r1.OooO
            r3.getClass()
            byte[] r12 = oOOO0O0O.o0ooO0OO.C6751Oooooo.OooO0O0(r7)
            r10 = r3
            r11 = r9
            r13 = r2
            r10.OooO0oO(r11, r12, r13, r14)
            r3.OooO0oo()
            oOOO0O0O.o0ooO0OO.Oooooo r2 = r1.OooO0o0
            byte[] r2 = r2.BsUTWEAMAI
            int r3 = r1.OooO0oo
            r5 = 3
            if (r3 == r5) goto L_0x03c2
            r11 = 4
            if (r3 != r11) goto L_0x03c0
            goto L_0x03c2
        L_0x03c0:
            r8 = r16
        L_0x03c2:
            r3 = 0
        L_0x03c3:
            if (r3 >= r8) goto L_0x040b
            byte r5 = r4[r3]
            byte r7 = r2[r3]
            if (r5 != r7) goto L_0x03ce
            int r3 = r3 + 1
            goto L_0x03c3
        L_0x03ce:
            com.itextpdf.text.exceptions.BadPasswordException r0 = new com.itextpdf.text.exceptions.BadPasswordException
            java.lang.String r2 = "bad.user.password"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x03dd:
            r11 = 4
            int r10 = r10 + 1
            goto L_0x0397
        L_0x03e1:
            r10 = 1
            r1.ownerPasswordUsed = r10
            goto L_0x040b
        L_0x03e5:
            r9 = r19
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.PUBSEC
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x040b
            oOOO0O0O.o0ooO0OO.Oooooo r2 = r1.OooO0o0
            r2.OooO00o = r9
            r3 = r7 & 7
            r4 = 3
            if (r3 != r4) goto L_0x03fd
            r3 = 0
            r2.HISPj7KHQ7 = r3
        L_0x03fb:
            r2 = 1
            goto L_0x0409
        L_0x03fd:
            r3 = 0
            int r8 = r8 / 8
            byte[] r4 = new byte[r8]
            r2.eyd3OXAZgV = r4
            r2 = 0
            java.lang.System.arraycopy(r3, r2, r4, r2, r8)
            goto L_0x03fb
        L_0x0409:
            r1.ownerPasswordUsed = r2
        L_0x040b:
            r2 = 0
        L_0x040c:
            int r3 = r6.size()
            if (r2 >= r3) goto L_0x041e
            java.lang.Object r3 = r6.get(r2)
            com.itextpdf.text.pdf.PdfString r3 = (com.itextpdf.text.pdf.PdfString) r3
            r3.decrypt(r1)
            int r2 = r2 + 1
            goto L_0x040c
        L_0x041e:
            boolean r2 = r0.isIndirect()
            if (r2 == 0) goto L_0x0432
            com.itextpdf.text.pdf.PRIndirectReference r0 = (com.itextpdf.text.pdf.PRIndirectReference) r0
            r1.cryptoRef = r0
            java.util.ArrayList r2 = r1.BsUTWEAMAI
            int r0 = r0.getNumber()
            r3 = 0
            r2.set(r0, r3)
        L_0x0432:
            r0 = 0
            r1.encryptionError = r0
        L_0x0435:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.OooOOO():void");
    }

    public final void OooOOOO() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        int i = 2;
        ArrayList arrayList2 = new ArrayList(this.Wja3o2vx62.length / 2);
        this.BsUTWEAMAI = arrayList2;
        arrayList2.addAll(Collections.nCopies(this.Wja3o2vx62.length / 2, (Object) null));
        while (true) {
            long[] jArr = this.Wja3o2vx62;
            if (i < jArr.length) {
                long j = jArr[i];
                if (j > 0 && jArr[i + 1] <= 0) {
                    this.HISPj7KHQ7.OooO0oO(j);
                    this.HISPj7KHQ7.OooO0OO();
                    C6735Oooo0oo oooo0oo = this.HISPj7KHQ7;
                    PRTokeniser$TokenType pRTokeniser$TokenType = oooo0oo.HISPj7KHQ7;
                    PRTokeniser$TokenType pRTokeniser$TokenType2 = PRTokeniser$TokenType.NUMBER;
                    if (pRTokeniser$TokenType == pRTokeniser$TokenType2) {
                        this.objNum = Integer.parseInt(oooo0oo.Wja3o2vx62);
                        this.HISPj7KHQ7.OooO0OO();
                        C6735Oooo0oo oooo0oo2 = this.HISPj7KHQ7;
                        if (oooo0oo2.HISPj7KHQ7 == pRTokeniser$TokenType2) {
                            this.objGen = Integer.parseInt(oooo0oo2.Wja3o2vx62);
                            this.HISPj7KHQ7.OooO0OO();
                            if (this.HISPj7KHQ7.Wja3o2vx62.equals("obj")) {
                                PdfObject OooOOOo = OooOOOo();
                                if (OooOOOo.isStream()) {
                                    arrayList.add((PRStream) OooOOOo);
                                }
                                this.BsUTWEAMAI.set(i / 2, OooOOOo);
                            } else {
                                this.HISPj7KHQ7.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("token.obj.expected", new Object[0]));
                                throw null;
                            }
                        } else {
                            oooo0oo2.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("invalid.generation.number", new Object[0]));
                            throw null;
                        }
                    } else {
                        oooo0oo.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("invalid.object.number", new Object[0]));
                        throw null;
                    }
                }
                i += 2;
            } else {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    BsUTWEAMAI((PRStream) arrayList.get(i2));
                }
                OooOOO();
                HashMap hashMap = this.eyd3OXAZgV;
                if (hashMap != null) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        C6724OooOooo oooOooo = (C6724OooOooo) entry.getValue();
                        PRStream pRStream = (PRStream) this.BsUTWEAMAI.get(intValue);
                        if (pRStream != null) {
                            int intValue2 = pRStream.getAsNumber(PdfName.FIRST).intValue();
                            int intValue3 = pRStream.getAsNumber(PdfName.N).intValue();
                            byte[] cWbN6pumKk2 = cWbN6pumKk(OooOO0(pRStream, this.HISPj7KHQ7.DxDJysLV5r()), pRStream, C6714OooOo0.Wja3o2vx62());
                            C6735Oooo0oo oooo0oo3 = this.HISPj7KHQ7;
                            this.HISPj7KHQ7 = new C6735Oooo0oo(new o0000((C6675OooO0Oo) new C6671HISPj7KHQ7(cWbN6pumKk2)));
                            try {
                                int[] iArr = new int[intValue3];
                                int[] iArr2 = new int[intValue3];
                                boolean z = true;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= intValue3) {
                                        break;
                                    }
                                    z = this.HISPj7KHQ7.OooO0O0();
                                    if (!z) {
                                        break;
                                    }
                                    C6735Oooo0oo oooo0oo4 = this.HISPj7KHQ7;
                                    PRTokeniser$TokenType pRTokeniser$TokenType3 = oooo0oo4.HISPj7KHQ7;
                                    PRTokeniser$TokenType pRTokeniser$TokenType4 = PRTokeniser$TokenType.NUMBER;
                                    if (pRTokeniser$TokenType3 != pRTokeniser$TokenType4) {
                                        break;
                                    }
                                    iArr2[i3] = Integer.parseInt(oooo0oo4.Wja3o2vx62);
                                    z = this.HISPj7KHQ7.OooO0O0();
                                    if (!z) {
                                        break;
                                    }
                                    C6735Oooo0oo oooo0oo5 = this.HISPj7KHQ7;
                                    if (oooo0oo5.HISPj7KHQ7 != pRTokeniser$TokenType4) {
                                        break;
                                    }
                                    iArr[i3] = Integer.parseInt(oooo0oo5.Wja3o2vx62) + intValue2;
                                    i3++;
                                }
                                z = false;
                                if (z) {
                                    for (int i4 = 0; i4 < intValue3; i4++) {
                                        if (oooOooo.Wja3o2vx62(i4)) {
                                            this.HISPj7KHQ7.OooO0oO((long) iArr[i4]);
                                            this.HISPj7KHQ7.OooO0O0();
                                            C6735Oooo0oo oooo0oo6 = this.HISPj7KHQ7;
                                            if (oooo0oo6.HISPj7KHQ7 == PRTokeniser$TokenType.NUMBER) {
                                                obj = new PdfNumber(oooo0oo6.Wja3o2vx62);
                                            } else {
                                                oooo0oo6.OooO0oO((long) iArr[i4]);
                                                obj = OooOOOo();
                                            }
                                            this.BsUTWEAMAI.set(iArr2[i4], obj);
                                        }
                                    }
                                    this.HISPj7KHQ7 = oooo0oo3;
                                } else {
                                    throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("error.reading.objstm", new Object[0]));
                                }
                            } catch (Throwable th) {
                                this.HISPj7KHQ7 = oooo0oo3;
                                throw th;
                            }
                        }
                        this.BsUTWEAMAI.set(intValue, (Object) null);
                    }
                    this.eyd3OXAZgV = null;
                }
                this.Wja3o2vx62 = null;
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:69:0x014f A[LOOP:3: B:69:0x014f->B:106:0x014f, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x018a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.itextpdf.text.pdf.PdfObject OooOOOo() {
        /*
            r9 = this;
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            r0.OooO0OO()
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = r0.HISPj7KHQ7
            int[] r1 = oOOO0O0O.o0ooO0OO.o000OOo.HISPj7KHQ7
            int r2 = r0.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "unexpected.gt.gt"
            r3 = 1
            r4 = 0
            r5 = 0
            switch(r1) {
                case 1: goto L_0x0111;
                case 2: goto L_0x00d8;
                case 3: goto L_0x00ce;
                case 4: goto L_0x00ae;
                case 5: goto L_0x0091;
                case 6: goto L_0x0079;
                case 7: goto L_0x006b;
                default: goto L_0x0019;
            }
        L_0x0019:
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            java.lang.String r1 = r1.Wja3o2vx62
            java.lang.String r2 = "null"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0032
            int r0 = r9.readDepth
            if (r0 != 0) goto L_0x002f
            com.itextpdf.text.pdf.PdfNull r0 = new com.itextpdf.text.pdf.PdfNull
            r0.<init>()
            return r0
        L_0x002f:
            com.itextpdf.text.pdf.PdfNull r0 = com.itextpdf.text.pdf.PdfNull.PDFNULL
            return r0
        L_0x0032:
            java.lang.String r2 = "true"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0047
            int r0 = r9.readDepth
            if (r0 != 0) goto L_0x0044
            com.itextpdf.text.pdf.PdfBoolean r0 = new com.itextpdf.text.pdf.PdfBoolean
            r0.<init>((boolean) r3)
            return r0
        L_0x0044:
            com.itextpdf.text.pdf.PdfBoolean r0 = com.itextpdf.text.pdf.PdfBoolean.PDFTRUE
            return r0
        L_0x0047:
            java.lang.String r2 = "false"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x005c
            int r0 = r9.readDepth
            if (r0 != 0) goto L_0x0059
            com.itextpdf.text.pdf.PdfBoolean r0 = new com.itextpdf.text.pdf.PdfBoolean
            r0.<init>((boolean) r5)
            return r0
        L_0x0059:
            com.itextpdf.text.pdf.PdfBoolean r0 = com.itextpdf.text.pdf.PdfBoolean.PDFFALSE
            return r0
        L_0x005c:
            com.itextpdf.text.pdf.PdfLiteral r1 = new com.itextpdf.text.pdf.PdfLiteral
            int r0 = r0.ordinal()
            int r0 = -r0
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r9.HISPj7KHQ7
            java.lang.String r2 = r2.Wja3o2vx62
            r1.<init>((int) r0, (java.lang.String) r2)
            return r1
        L_0x006b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "unexpected.end.of.file"
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0079:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            int r1 = r0.eyd3OXAZgV
            if (r1 < 0) goto L_0x0087
            com.itextpdf.text.pdf.PRIndirectReference r2 = new com.itextpdf.text.pdf.PRIndirectReference
            int r0 = r0.DxDJysLV5r
            r2.<init>(r9, r1, r0)
            return r2
        L_0x0087:
            oOOO0O0O.o0ooO0O.DxDJysLV5r r0 = LOGGER
            com.itextpdf.text.log.Level r1 = com.itextpdf.text.log.Level.ERROR
            r0.getClass()
            com.itextpdf.text.pdf.PdfNull r0 = com.itextpdf.text.pdf.PdfNull.PDFNULL
            return r0
        L_0x0091:
            java.util.Map<java.lang.String, com.itextpdf.text.pdf.PdfName> r0 = com.itextpdf.text.pdf.PdfName.staticNames
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            java.lang.String r1 = r1.Wja3o2vx62
            java.lang.Object r0 = r0.get(r1)
            com.itextpdf.text.pdf.PdfName r0 = (com.itextpdf.text.pdf.PdfName) r0
            int r1 = r9.readDepth
            if (r1 <= 0) goto L_0x00a4
            if (r0 == 0) goto L_0x00a4
            return r0
        L_0x00a4:
            com.itextpdf.text.pdf.PdfName r0 = new com.itextpdf.text.pdf.PdfName
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            java.lang.String r1 = r1.Wja3o2vx62
            r0.<init>(r1, r5)
            return r0
        L_0x00ae:
            com.itextpdf.text.pdf.PdfString r0 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            java.lang.String r1 = r1.Wja3o2vx62
            r0.<init>(r1, r4)
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            boolean r1 = r1.BsUTWEAMAI
            com.itextpdf.text.pdf.PdfString r0 = r0.setHexWriting(r1)
            int r1 = r9.objNum
            int r2 = r9.objGen
            r0.setObjNum(r1, r2)
            java.util.ArrayList r1 = r9.OooO0oO
            if (r1 == 0) goto L_0x00cd
            r1.add(r0)
        L_0x00cd:
            return r0
        L_0x00ce:
            com.itextpdf.text.pdf.PdfNumber r0 = new com.itextpdf.text.pdf.PdfNumber
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            java.lang.String r1 = r1.Wja3o2vx62
            r0.<init>((java.lang.String) r1)
            return r0
        L_0x00d8:
            int r0 = r9.readDepth
            int r0 = r0 + r3
            r9.readDepth = r0
            com.itextpdf.text.pdf.PdfArray r0 = new com.itextpdf.text.pdf.PdfArray
            r0.<init>()
        L_0x00e2:
            com.itextpdf.text.pdf.PdfObject r1 = r9.OooOOOo()
            int r6 = r1.type()
            int r6 = -r6
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_ARRAY
            int r7 = r7.ordinal()
            if (r6 != r7) goto L_0x00f9
            int r1 = r9.readDepth
            int r1 = r1 - r3
            r9.readDepth = r1
            return r0
        L_0x00f9:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_DIC
            int r7 = r7.ordinal()
            if (r6 == r7) goto L_0x0105
            r0.add((com.itextpdf.text.pdf.PdfObject) r1)
            goto L_0x00e2
        L_0x0105:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.OooO0oo(r1)
            throw r4
        L_0x0111:
            int r0 = r9.readDepth
            int r0 = r0 + r3
            r9.readDepth = r0
            com.itextpdf.text.pdf.PdfDictionary r0 = new com.itextpdf.text.pdf.PdfDictionary
            r0.<init>()
        L_0x011b:
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            r1.OooO0OO()
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r6 = r1.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_DIC
            if (r6 != r7) goto L_0x0190
            int r2 = r9.readDepth
            int r2 = r2 - r3
            r9.readDepth = r2
            long r1 = r1.BsUTWEAMAI()
        L_0x0131:
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r9.HISPj7KHQ7
            boolean r3 = r3.OooO0O0()
            if (r3 == 0) goto L_0x0141
            oOOO0O0O.o0ooO0OO.Oooo0oo r4 = r9.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r4 = r4.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.COMMENT
            if (r4 == r5) goto L_0x0131
        L_0x0141:
            if (r3 == 0) goto L_0x018a
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r9.HISPj7KHQ7
            java.lang.String r3 = r3.Wja3o2vx62
            java.lang.String r4 = "stream"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x018a
        L_0x014f:
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            int r1 = r1.OooO0Oo()
            r2 = 32
            if (r1 == r2) goto L_0x014f
            r2 = 9
            if (r1 == r2) goto L_0x014f
            if (r1 == 0) goto L_0x014f
            r2 = 12
            if (r1 == r2) goto L_0x014f
            r2 = 10
            if (r1 == r2) goto L_0x016d
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r9.HISPj7KHQ7
            int r1 = r1.OooO0Oo()
        L_0x016d:
            if (r1 == r2) goto L_0x0174
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r9.HISPj7KHQ7
            r2.HISPj7KHQ7(r1)
        L_0x0174:
            com.itextpdf.text.pdf.PRStream r1 = new com.itextpdf.text.pdf.PRStream
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r9.HISPj7KHQ7
            long r2 = r2.BsUTWEAMAI()
            r1.<init>((oOOO0O0O.o0ooO0OO.o000000O) r9, (long) r2)
            r1.putAll(r0)
            int r0 = r9.objNum
            int r2 = r9.objGen
            r1.setObjNum(r0, r2)
            return r1
        L_0x018a:
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r9.HISPj7KHQ7
            r3.OooO0oO(r1)
            return r0
        L_0x0190:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r8 = com.itextpdf.text.pdf.PRTokeniser$TokenType.NAME
            if (r6 != r8) goto L_0x01d3
            com.itextpdf.text.pdf.PdfName r1 = new com.itextpdf.text.pdf.PdfName
            oOOO0O0O.o0ooO0OO.Oooo0oo r6 = r9.HISPj7KHQ7
            java.lang.String r6 = r6.Wja3o2vx62
            r1.<init>(r6, r5)
            com.itextpdf.text.pdf.PdfObject r6 = r9.OooOOOo()
            int r8 = r6.type()
            int r8 = -r8
            int r7 = r7.ordinal()
            if (r8 == r7) goto L_0x01c7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_ARRAY
            int r7 = r7.ordinal()
            if (r8 == r7) goto L_0x01b9
            r0.put(r1, r6)
            goto L_0x011b
        L_0x01b9:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            java.lang.String r1 = "unexpected.close.bracket"
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.OooO0oo(r1)
            throw r4
        L_0x01c7:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r9.HISPj7KHQ7
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.OooO0oo(r1)
            throw r4
        L_0x01d3:
            java.lang.String r0 = r1.Wja3o2vx62
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "dictionary.key.1.is.not.a.name"
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r0)
            r1.OooO0oo(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.OooOOOo():com.itextpdf.text.pdf.PdfObject");
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x018a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOo() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = "rebuild.failed.1.original.message.2"
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r1.HISPj7KHQ7
            oOOO0O0O.o0ooO0OO.o0000 r0 = r0.DxDJysLV5r()
            long r3 = r0.Wja3o2vx62()
            r1.fileLength = r3
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r1.HISPj7KHQ7
            char r0 = r0.Wja3o2vx62()
            r1.OooO0Oo = r0
            oOOO0O0O.o0ooO0OO.Oooo0O0 r0 = r1.OooOO0
            if (r0 != 0) goto L_0x0025
            oOOO0O0O.o0ooO0OO.Oooo0O0 r0 = new oOOO0O0O.o0ooO0OO.Oooo0O0
            long r3 = r1.fileLength
            r0.<init>(r3)
            r1.OooOO0 = r0
        L_0x0025:
            r3 = -1
            r5 = 1
            r17.OooOo0O()     // Catch:{ Exception -> 0x002c }
            goto L_0x0033
        L_0x002c:
            r0 = move-exception
            r6 = r0
            r1.OooO0O0 = r5     // Catch:{ Exception -> 0x01f3 }
            r17.OooOo()     // Catch:{ Exception -> 0x01f3 }
        L_0x0033:
            r6 = 0
            r17.OooOOOO()     // Catch:{ Exception -> 0x0038 }
            goto L_0x0051
        L_0x0038:
            r0 = move-exception
            r7 = r0
            boolean r0 = r7 instanceof com.itextpdf.text.exceptions.BadPasswordException
            if (r0 != 0) goto L_0x01e9
            boolean r0 = r1.OooO0O0
            if (r0 != 0) goto L_0x01df
            boolean r0 = r1.encryptionError
            if (r0 != 0) goto L_0x01df
            r1.OooO0O0 = r5
            r1.OooO00o = r6
            r17.OooOo()     // Catch:{ Exception -> 0x01c8 }
            r17.OooOOOO()     // Catch:{ Exception -> 0x01c8 }
        L_0x0051:
            java.util.ArrayList r0 = r1.OooO0oO
            r0.clear()
            r17.OooOOo0()
            java.util.ArrayList r0 = r1.BsUTWEAMAI
            int r0 = r0.size()
            boolean[] r2 = new boolean[r0]
            com.itextpdf.text.pdf.PdfDictionary r7 = r1.cWbN6pumKk
            java.util.Stack r8 = new java.util.Stack
            r8.<init>()
            r8.push(r7)
        L_0x006b:
            boolean r7 = r8.empty()
            r9 = 0
            if (r7 != 0) goto L_0x019b
            java.lang.Object r7 = r8.pop()
            if (r7 != 0) goto L_0x0079
            goto L_0x006b
        L_0x0079:
            boolean r10 = r7 instanceof com.itextpdf.text.pdf.PdfObject
            r11 = 2
            if (r10 == 0) goto L_0x00c4
            com.itextpdf.text.pdf.PdfObject r7 = (com.itextpdf.text.pdf.PdfObject) r7
            int r10 = r7.type()
            r12 = 5
            if (r10 == r12) goto L_0x00b8
            r12 = 6
            if (r10 == r12) goto L_0x00a6
            r12 = 7
            if (r10 == r12) goto L_0x00a6
            r9 = 10
            if (r10 == r9) goto L_0x0092
            goto L_0x006b
        L_0x0092:
            com.itextpdf.text.pdf.PRIndirectReference r7 = (com.itextpdf.text.pdf.PRIndirectReference) r7
            int r9 = r7.getNumber()
            boolean r10 = r2[r9]
            if (r10 != 0) goto L_0x006b
            r2[r9] = r5
            com.itextpdf.text.pdf.PdfObject r7 = OooO0oO(r7)
            r8.push(r7)
            goto L_0x006b
        L_0x00a6:
            com.itextpdf.text.pdf.PdfDictionary r7 = (com.itextpdf.text.pdf.PdfDictionary) r7
            int r10 = r7.size()
            com.itextpdf.text.pdf.PdfName[] r10 = new com.itextpdf.text.pdf.PdfName[r10]
            java.util.Set r12 = r7.getKeys()
            r12.toArray(r10)
            r13 = r6
            r12 = r9
            goto L_0x00ef
        L_0x00b8:
            com.itextpdf.text.pdf.PdfArray r7 = (com.itextpdf.text.pdf.PdfArray) r7
            java.util.ArrayList r7 = r7.getArrayList()
            r13 = r6
            r10 = r9
            r12 = r10
            r9 = r7
            r7 = r12
            goto L_0x00ef
        L_0x00c4:
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r10 = r7[r6]
            boolean r12 = r10 instanceof java.util.ArrayList
            if (r12 == 0) goto L_0x00dc
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            r12 = r7[r5]
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r13 = r12
            r12 = r7
            r7 = r9
            r9 = r10
            r10 = r7
            goto L_0x00ef
        L_0x00dc:
            com.itextpdf.text.pdf.PdfName[] r10 = (com.itextpdf.text.pdf.PdfName[]) r10
            r12 = r7[r5]
            com.itextpdf.text.pdf.PdfDictionary r12 = (com.itextpdf.text.pdf.PdfDictionary) r12
            r13 = r7[r11]
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r16 = r12
            r12 = r7
            r7 = r16
        L_0x00ef:
            if (r9 == 0) goto L_0x0145
        L_0x00f1:
            int r7 = r9.size()
            if (r13 >= r7) goto L_0x0198
            java.lang.Object r7 = r9.get(r13)
            com.itextpdf.text.pdf.PdfObject r7 = (com.itextpdf.text.pdf.PdfObject) r7
            boolean r10 = r7.isIndirect()
            if (r10 == 0) goto L_0x0126
            r10 = r7
            com.itextpdf.text.pdf.PRIndirectReference r10 = (com.itextpdf.text.pdf.PRIndirectReference) r10
            int r10 = r10.getNumber()
            java.util.ArrayList r11 = r1.BsUTWEAMAI
            int r11 = r11.size()
            if (r10 >= r11) goto L_0x011e
            boolean r11 = r1.partial
            if (r11 != 0) goto L_0x0126
            java.util.ArrayList r11 = r1.BsUTWEAMAI
            java.lang.Object r10 = r11.get(r10)
            if (r10 != 0) goto L_0x0126
        L_0x011e:
            com.itextpdf.text.pdf.PdfNull r7 = com.itextpdf.text.pdf.PdfNull.PDFNULL
            r9.set(r13, r7)
            int r13 = r13 + 1
            goto L_0x00f1
        L_0x0126:
            if (r12 != 0) goto L_0x0136
            int r13 = r13 + 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r10}
            r8.push(r9)
            goto L_0x0141
        L_0x0136:
            int r13 = r13 + 1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r13)
            r12[r5] = r9
            r8.push(r12)
        L_0x0141:
            r8.push(r7)
            goto L_0x0198
        L_0x0145:
            int r9 = r10.length
            if (r13 >= r9) goto L_0x0198
            r9 = r10[r13]
            com.itextpdf.text.pdf.PdfObject r14 = r7.get(r9)
            boolean r15 = r14.isIndirect()
            if (r15 == 0) goto L_0x017a
            r15 = r14
            com.itextpdf.text.pdf.PRIndirectReference r15 = (com.itextpdf.text.pdf.PRIndirectReference) r15
            int r15 = r15.getNumber()
            if (r15 < 0) goto L_0x0171
            java.util.ArrayList r6 = r1.BsUTWEAMAI
            int r6 = r6.size()
            if (r15 >= r6) goto L_0x0171
            boolean r6 = r1.partial
            if (r6 != 0) goto L_0x017a
            java.util.ArrayList r6 = r1.BsUTWEAMAI
            java.lang.Object r6 = r6.get(r15)
            if (r6 != 0) goto L_0x017a
        L_0x0171:
            com.itextpdf.text.pdf.PdfNull r6 = com.itextpdf.text.pdf.PdfNull.PDFNULL
            r7.put(r9, r6)
            int r13 = r13 + 1
            r6 = 0
            goto L_0x0145
        L_0x017a:
            if (r12 != 0) goto L_0x018a
            int r13 = r13 + 1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r6 = new java.lang.Object[]{r10, r7, r6}
            r8.push(r6)
            goto L_0x0195
        L_0x018a:
            int r13 = r13 + 1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            r12[r11] = r6
            r8.push(r12)
        L_0x0195:
            r8.push(r14)
        L_0x0198:
            r6 = 0
            goto L_0x006b
        L_0x019b:
            boolean r6 = r1.partial
            if (r6 == 0) goto L_0x01b9
            r6 = r5
        L_0x01a0:
            if (r6 >= r0) goto L_0x01c7
            boolean r7 = r2[r6]
            if (r7 != 0) goto L_0x01b6
            long[] r7 = r1.Wja3o2vx62
            int r8 = r6 * 2
            r7[r8] = r3
            int r8 = r8 + r5
            r10 = 0
            r7[r8] = r10
            java.util.ArrayList r7 = r1.BsUTWEAMAI
            r7.set(r6, r9)
        L_0x01b6:
            int r6 = r6 + 1
            goto L_0x01a0
        L_0x01b9:
            if (r5 >= r0) goto L_0x01c7
            boolean r3 = r2[r5]
            if (r3 != 0) goto L_0x01c4
            java.util.ArrayList r3 = r1.BsUTWEAMAI
            r3.set(r5, r9)
        L_0x01c4:
            int r5 = r5 + 1
            goto L_0x01b9
        L_0x01c7:
            return
        L_0x01c8:
            r0 = move-exception
            com.itextpdf.text.exceptions.InvalidPdfException r3 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r0 = r0.getMessage()
            java.lang.String r4 = r7.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r4}
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r0)
            r3.<init>(r0)
            throw r3
        L_0x01df:
            com.itextpdf.text.exceptions.InvalidPdfException r0 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r2 = r7.getMessage()
            r0.<init>(r2)
            throw r0
        L_0x01e9:
            com.itextpdf.text.exceptions.BadPasswordException r0 = new com.itextpdf.text.exceptions.BadPasswordException
            java.lang.String r2 = r7.getMessage()
            r0.<init>(r2)
            throw r0
        L_0x01f3:
            r0 = move-exception
            com.itextpdf.text.exceptions.InvalidPdfException r3 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r0 = r0.getMessage()
            java.lang.String r4 = r6.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r4}
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r0)
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.OooOOo():void");
    }

    public final void OooOOo0() {
        PdfDictionary asDict = this.cWbN6pumKk.getAsDict(PdfName.ROOT);
        this.SJowARcXwM = asDict;
        if (asDict != null) {
            PdfName pdfName = PdfName.PAGES;
            PdfDictionary asDict2 = asDict.getAsDict(pdfName);
            this.R7N8DF4OVS = asDict2;
            if (asDict2 == null || (!pdfName.equals(asDict2.get(PdfName.TYPE)) && !pdfName.equals(this.R7N8DF4OVS.get(new PdfName("Types"))))) {
                throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.has.no.page.root", new Object[0]));
            }
            this.OyIbF7L6XB = new o000000(this);
            return;
        }
        throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.has.no.catalog.object", new Object[0]));
    }

    public final void OooOOoo() {
        this.fileLength = this.HISPj7KHQ7.DxDJysLV5r().Wja3o2vx62();
        this.OooO0Oo = this.HISPj7KHQ7.Wja3o2vx62();
        if (this.OooOO0 == null) {
            this.OooOO0 = new C6730Oooo0O0(this.fileLength);
        }
        try {
            OooOo0O();
        } catch (Exception e) {
            try {
                this.OooO0O0 = true;
                OooOo();
            } catch (Exception e2) {
                throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("rebuild.failed.1.original.message.2", e2.getMessage(), e.getMessage()), e2);
            }
        }
        ArrayList arrayList = new ArrayList(this.Wja3o2vx62.length / 2);
        this.BsUTWEAMAI = arrayList;
        arrayList.addAll(Collections.nCopies(this.Wja3o2vx62.length / 2, (Object) null));
        OooOOO();
        C6726Oooo0 oooo0 = this.DxDJysLV5r;
        if (oooo0 != null) {
            long[] Wja3o2vx622 = oooo0.Wja3o2vx62();
            for (long j : Wja3o2vx622) {
                int i = (int) (2 * j);
                this.DxDJysLV5r.eyd3OXAZgV(j, this.Wja3o2vx62[i]);
                this.Wja3o2vx62[i] = -1;
            }
        }
        OooOOo0();
    }

    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [int, boolean] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f1 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo() {
        /*
            r19 = this;
            r0 = r19
            r1 = 2
            r2 = 1
            r3 = 0
            r0.hybridXref = r3
            oOOO0O0O.o0ooO0OO.Oooo0oo r4 = r0.HISPj7KHQ7
            r5 = 0
            r4.OooO0oO(r5)
            r4 = 1024(0x400, float:1.435E-42)
            long[][] r4 = new long[r4][]
            r7 = 0
            r0.cWbN6pumKk = r7
            r8 = 64
            byte[] r8 = new byte[r8]
        L_0x0019:
            oOOO0O0O.o0ooO0OO.Oooo0oo r9 = r0.HISPj7KHQ7
            long r9 = r9.BsUTWEAMAI()
            oOOO0O0O.o0ooO0OO.Oooo0oo r11 = r0.HISPj7KHQ7
            boolean r11 = r11.OooO0o0(r2, r8)
            r12 = 2
            if (r11 != 0) goto L_0x0056
            com.itextpdf.text.pdf.PdfDictionary r7 = r0.cWbN6pumKk
            if (r7 == 0) goto L_0x0048
            long r12 = r12 * r5
            int r7 = (int) r12
            long[] r7 = new long[r7]
            r0.Wja3o2vx62 = r7
            r7 = r3
        L_0x0034:
            long r8 = (long) r7
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 >= 0) goto L_0x0047
            r8 = r4[r7]
            if (r8 == 0) goto L_0x0045
            long[] r9 = r0.Wja3o2vx62
            int r10 = r7 * 2
            r11 = r8[r3]
            r9[r10] = r11
        L_0x0045:
            int r7 = r7 + r2
            goto L_0x0034
        L_0x0047:
            return
        L_0x0048:
            com.itextpdf.text.exceptions.InvalidPdfException r1 = new com.itextpdf.text.exceptions.InvalidPdfException
            java.lang.String r2 = "trailer.not.found"
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x0056:
            byte r11 = r8[r3]
            r14 = 116(0x74, float:1.63E-43)
            if (r11 != r14) goto L_0x0099
            java.lang.String r11 = oOOO0O0O.o0ooO0OO.C6752Oooooo0.DxDJysLV5r(r7, r8)
            java.lang.String r12 = "trailer"
            boolean r11 = r11.startsWith(r12)
            if (r11 != 0) goto L_0x006a
            goto L_0x00f1
        L_0x006a:
            oOOO0O0O.o0ooO0OO.Oooo0oo r11 = r0.HISPj7KHQ7
            r11.OooO0oO(r9)
            oOOO0O0O.o0ooO0OO.Oooo0oo r9 = r0.HISPj7KHQ7
            r9.OooO0O0()
            oOOO0O0O.o0ooO0OO.Oooo0oo r9 = r0.HISPj7KHQ7
            long r9 = r9.BsUTWEAMAI()
            com.itextpdf.text.pdf.PdfObject r11 = r19.OooOOOo()     // Catch:{ Exception -> 0x0093 }
            com.itextpdf.text.pdf.PdfDictionary r11 = (com.itextpdf.text.pdf.PdfDictionary) r11     // Catch:{ Exception -> 0x0093 }
            com.itextpdf.text.pdf.PdfName r12 = com.itextpdf.text.pdf.PdfName.ROOT     // Catch:{ Exception -> 0x0093 }
            com.itextpdf.text.pdf.PdfObject r12 = r11.get(r12)     // Catch:{ Exception -> 0x0093 }
            if (r12 == 0) goto L_0x008b
            r0.cWbN6pumKk = r11     // Catch:{ Exception -> 0x0093 }
            goto L_0x0090
        L_0x008b:
            oOOO0O0O.o0ooO0OO.Oooo0oo r11 = r0.HISPj7KHQ7     // Catch:{ Exception -> 0x0093 }
            r11.OooO0oO(r9)     // Catch:{ Exception -> 0x0093 }
        L_0x0090:
            r11 = r2
            goto L_0x0121
        L_0x0093:
            oOOO0O0O.o0ooO0OO.Oooo0oo r11 = r0.HISPj7KHQ7
            r11.OooO0oO(r9)
            goto L_0x0090
        L_0x0099:
            r14 = 48
            if (r11 < r14) goto L_0x0090
            r14 = 57
            if (r11 > r14) goto L_0x0090
            oOOO0O0O.o0ooO0OO.Oooo0oo r11 = new oOOO0O0O.o0ooO0OO.Oooo0oo     // Catch:{ Exception -> 0x00da }
            oOOO0O0O.o0ooO0OO.o0000 r14 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ Exception -> 0x00da }
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r15 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ Exception -> 0x00da }
            r15.<init>(r8)     // Catch:{ Exception -> 0x00da }
            r14.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r15)     // Catch:{ Exception -> 0x00da }
            r11.<init>(r14)     // Catch:{ Exception -> 0x00da }
            boolean r14 = r11.OooO0O0()     // Catch:{ Exception -> 0x00da }
            if (r14 == 0) goto L_0x00da
            com.itextpdf.text.pdf.PRTokeniser$TokenType r14 = r11.HISPj7KHQ7     // Catch:{ Exception -> 0x00da }
            com.itextpdf.text.pdf.PRTokeniser$TokenType r15 = com.itextpdf.text.pdf.PRTokeniser$TokenType.NUMBER     // Catch:{ Exception -> 0x00da }
            if (r14 == r15) goto L_0x00bd
            goto L_0x00da
        L_0x00bd:
            java.lang.String r14 = r11.Wja3o2vx62     // Catch:{ Exception -> 0x00da }
            int r14 = java.lang.Integer.parseInt(r14)     // Catch:{ Exception -> 0x00da }
            boolean r16 = r11.OooO0O0()     // Catch:{ Exception -> 0x00da }
            if (r16 == 0) goto L_0x00da
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = r11.HISPj7KHQ7     // Catch:{ Exception -> 0x00da }
            if (r7 == r15) goto L_0x00ce
            goto L_0x00da
        L_0x00ce:
            java.lang.String r7 = r11.Wja3o2vx62     // Catch:{ Exception -> 0x00da }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ Exception -> 0x00da }
            boolean r15 = r11.OooO0O0()     // Catch:{ Exception -> 0x00da }
            if (r15 != 0) goto L_0x00dc
        L_0x00da:
            r7 = 0
            goto L_0x00ef
        L_0x00dc:
            java.lang.String r11 = r11.Wja3o2vx62     // Catch:{ Exception -> 0x00da }
            java.lang.String r15 = "obj"
            boolean r11 = r11.equals(r15)     // Catch:{ Exception -> 0x00da }
            if (r11 != 0) goto L_0x00e7
            goto L_0x00da
        L_0x00e7:
            long r14 = (long) r14     // Catch:{ Exception -> 0x00da }
            long r12 = (long) r7     // Catch:{ Exception -> 0x00da }
            long[] r7 = new long[r1]     // Catch:{ Exception -> 0x00da }
            r7[r3] = r14     // Catch:{ Exception -> 0x00da }
            r7[r2] = r12     // Catch:{ Exception -> 0x00da }
        L_0x00ef:
            if (r7 != 0) goto L_0x00f4
        L_0x00f1:
            r7 = 0
            goto L_0x0019
        L_0x00f4:
            r11 = r7[r3]
            r13 = r7[r2]
            int r15 = r4.length
            long r1 = (long) r15
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x0109
            r1 = 2
            long r1 = r1 * r11
            int r1 = (int) r1
            long[][] r1 = new long[r1][]
            int r2 = (int) r5
            java.lang.System.arraycopy(r4, r3, r1, r3, r2)
            r4 = r1
        L_0x0109:
            int r1 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r1 < 0) goto L_0x0111
            r1 = 1
            long r5 = r11 + r1
        L_0x0111:
            int r1 = (int) r11
            r2 = r4[r1]
            r11 = 1
            if (r2 == 0) goto L_0x011d
            r17 = r2[r11]
            int r2 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r2 < 0) goto L_0x0121
        L_0x011d:
            r7[r3] = r9
            r4[r1] = r7
        L_0x0121:
            r2 = r11
            r1 = 2
            goto L_0x00f1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000000O.OooOo():void");
    }

    public final boolean OooOo0(long j) {
        C6735Oooo0oo oooo0oo;
        PRTokeniser$TokenType pRTokeniser$TokenType;
        PdfArray pdfArray;
        long j2;
        int i;
        PdfArray pdfArray2;
        int i2;
        this.HISPj7KHQ7.OooO0oO(j);
        int i3 = 0;
        if (!this.HISPj7KHQ7.OooO0O0() || (oooo0oo = this.HISPj7KHQ7).HISPj7KHQ7 != (pRTokeniser$TokenType = PRTokeniser$TokenType.NUMBER)) {
            return false;
        }
        int parseInt = Integer.parseInt(oooo0oo.Wja3o2vx62);
        if (this.HISPj7KHQ7.OooO0O0()) {
            C6735Oooo0oo oooo0oo2 = this.HISPj7KHQ7;
            if (oooo0oo2.HISPj7KHQ7 == pRTokeniser$TokenType) {
                if (!oooo0oo2.OooO0O0() || !this.HISPj7KHQ7.Wja3o2vx62.equals("obj")) {
                    return false;
                }
                PdfObject OooOOOo = OooOOOo();
                if (!OooOOOo.isStream()) {
                    return false;
                }
                PRStream pRStream = (PRStream) OooOOOo;
                if (!PdfName.XREF.equals(pRStream.get(PdfName.TYPE))) {
                    return false;
                }
                if (this.cWbN6pumKk == null) {
                    PdfDictionary pdfDictionary = new PdfDictionary();
                    this.cWbN6pumKk = pdfDictionary;
                    pdfDictionary.putAll(pRStream);
                }
                pRStream.setLength(((PdfNumber) pRStream.get(PdfName.LENGTH)).intValue());
                int intValue = ((PdfNumber) pRStream.get(PdfName.SIZE)).intValue();
                PdfObject pdfObject = pRStream.get(PdfName.INDEX);
                if (pdfObject == null) {
                    pdfArray = new PdfArray();
                    pdfArray.add(new int[]{0, intValue});
                } else {
                    pdfArray = (PdfArray) pdfObject;
                }
                PdfArray pdfArray3 = (PdfArray) pRStream.get(PdfName.W);
                PdfObject pdfObject2 = pRStream.get(PdfName.PREV);
                long longValue = pdfObject2 != null ? ((PdfNumber) pdfObject2).longValue() : -1;
                int i4 = 2;
                OyIbF7L6XB(intValue * 2);
                if (this.eyd3OXAZgV == null && !this.partial) {
                    this.eyd3OXAZgV = new HashMap();
                }
                if (this.DxDJysLV5r == null && this.partial) {
                    this.DxDJysLV5r = new C6726Oooo0();
                }
                byte[] cWbN6pumKk2 = cWbN6pumKk(OooOO0(pRStream, this.HISPj7KHQ7.DxDJysLV5r()), pRStream, C6714OooOo0.Wja3o2vx62());
                int[] iArr = new int[3];
                for (int i5 = 0; i5 < 3; i5++) {
                    iArr[i5] = pdfArray3.getAsNumber(i5).intValue();
                }
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int i8 = 1;
                    if (i6 >= pdfArray.size()) {
                        break;
                    }
                    int intValue2 = pdfArray.getAsNumber(i6).intValue();
                    int intValue3 = pdfArray.getAsNumber(i6 + 1).intValue();
                    OyIbF7L6XB((intValue2 + intValue3) * 2);
                    while (true) {
                        int i9 = intValue3 - 1;
                        if (intValue3 <= 0) {
                            break;
                        }
                        if (iArr[i3] > 0) {
                            int i10 = i3;
                            i = i10;
                            while (i10 < iArr[i3]) {
                                i10++;
                                i = (cWbN6pumKk2[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i << 8);
                                i7++;
                            }
                        } else {
                            i = i8;
                        }
                        int i11 = i3;
                        byte[] bArr = cWbN6pumKk2;
                        long j3 = 0;
                        while (i11 < iArr[i8]) {
                            j3 = (j3 << 8) + ((long) (bArr[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                            i11++;
                            i7++;
                            i = i;
                            i8 = 1;
                        }
                        int i12 = i;
                        char c = 2;
                        int i13 = 0;
                        int i14 = 0;
                        while (i13 < iArr[c]) {
                            int i15 = i14 << 8;
                            int i16 = i7 + 1;
                            int i17 = (bArr[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + i15;
                            i13++;
                            c = 2;
                            int i18 = i16;
                            i14 = i17;
                            i7 = i18;
                        }
                        int i19 = intValue2 * 2;
                        long[] jArr = this.Wja3o2vx62;
                        if (jArr[i19] == 0) {
                            int i20 = i19 + 1;
                            if (jArr[i20] == 0) {
                                if (i12 != 0) {
                                    pdfArray2 = pdfArray;
                                    int i21 = i12;
                                    i2 = i7;
                                    int i22 = i21;
                                    if (i22 == 1) {
                                        jArr[i19] = j3;
                                    } else if (i22 == 2) {
                                        jArr[i19] = (long) i14;
                                        jArr[i20] = j3;
                                        if (this.partial) {
                                            this.DxDJysLV5r.eyd3OXAZgV(j3, 0);
                                        } else {
                                            Integer valueOf = Integer.valueOf((int) j3);
                                            C6724OooOooo oooOooo = (C6724OooOooo) this.eyd3OXAZgV.get(valueOf);
                                            if (oooOooo == null) {
                                                C6724OooOooo oooOooo2 = new C6724OooOooo();
                                                oooOooo2.BsUTWEAMAI(i14, 1);
                                                this.eyd3OXAZgV.put(valueOf, oooOooo2);
                                            } else {
                                                oooOooo.BsUTWEAMAI(i14, 1);
                                            }
                                        }
                                    }
                                } else {
                                    pdfArray2 = pdfArray;
                                    i2 = i7;
                                    jArr[i19] = -1;
                                }
                                intValue2++;
                                intValue3 = i9;
                                cWbN6pumKk2 = bArr;
                                i7 = i2;
                                pdfArray = pdfArray2;
                                i3 = 0;
                                i8 = 1;
                            }
                        }
                        pdfArray2 = pdfArray;
                        i2 = i7;
                        intValue2++;
                        intValue3 = i9;
                        cWbN6pumKk2 = bArr;
                        i7 = i2;
                        pdfArray = pdfArray2;
                        i3 = 0;
                        i8 = 1;
                    }
                    byte[] bArr2 = cWbN6pumKk2;
                    PdfArray pdfArray4 = pdfArray;
                    i6 += 2;
                    i3 = 0;
                    i4 = 2;
                }
                int i23 = parseInt * i4;
                int i24 = i23 + 1;
                long[] jArr2 = this.Wja3o2vx62;
                if (i24 < jArr2.length && jArr2[i23] == 0 && jArr2[i24] == 0) {
                    j2 = -1;
                    jArr2[i23] = -1;
                } else {
                    j2 = -1;
                }
                if (longValue == j2) {
                    return true;
                }
                return OooOo0(longValue);
            }
        }
        return false;
    }

    public final PdfObject OooOo00(int i) {
        ArrayList arrayList = this.OooO0oO;
        arrayList.clear();
        int i2 = i * 2;
        long[] jArr = this.Wja3o2vx62;
        long j = jArr[i2];
        if (j < 0) {
            return null;
        }
        int i3 = i2 + 1;
        long j2 = jArr[i3];
        if (j2 > 0) {
            j = this.DxDJysLV5r.HISPj7KHQ7(j2);
        }
        if (j == 0) {
            return null;
        }
        this.HISPj7KHQ7.OooO0oO(j);
        this.HISPj7KHQ7.OooO0OO();
        C6735Oooo0oo oooo0oo = this.HISPj7KHQ7;
        PRTokeniser$TokenType pRTokeniser$TokenType = oooo0oo.HISPj7KHQ7;
        PRTokeniser$TokenType pRTokeniser$TokenType2 = PRTokeniser$TokenType.NUMBER;
        if (pRTokeniser$TokenType == pRTokeniser$TokenType2) {
            this.objNum = Integer.parseInt(oooo0oo.Wja3o2vx62);
            this.HISPj7KHQ7.OooO0OO();
            C6735Oooo0oo oooo0oo2 = this.HISPj7KHQ7;
            if (oooo0oo2.HISPj7KHQ7 == pRTokeniser$TokenType2) {
                this.objGen = Integer.parseInt(oooo0oo2.Wja3o2vx62);
                this.HISPj7KHQ7.OooO0OO();
                if (this.HISPj7KHQ7.Wja3o2vx62.equals("obj")) {
                    PdfObject OooOOOo = OooOOOo();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((PdfString) arrayList.get(i4)).decrypt(this);
                    }
                    if (OooOOOo.isStream()) {
                        BsUTWEAMAI((PRStream) OooOOOo);
                    }
                    long[] jArr2 = this.Wja3o2vx62;
                    if (jArr2[i3] > 0) {
                        PRStream pRStream = (PRStream) OooOOOo;
                        int intValue = pRStream.getAsNumber(PdfName.FIRST).intValue();
                        byte[] cWbN6pumKk2 = cWbN6pumKk(OooOO0(pRStream, this.HISPj7KHQ7.DxDJysLV5r()), pRStream, C6714OooOo0.Wja3o2vx62());
                        C6735Oooo0oo oooo0oo3 = this.HISPj7KHQ7;
                        this.HISPj7KHQ7 = new C6735Oooo0oo(new o0000((C6675OooO0Oo) new C6671HISPj7KHQ7(cWbN6pumKk2)));
                        boolean z = true;
                        int i5 = ((int) jArr2[i2]) + 1;
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            try {
                                z = this.HISPj7KHQ7.OooO0O0();
                                if (z) {
                                    C6735Oooo0oo oooo0oo4 = this.HISPj7KHQ7;
                                    PRTokeniser$TokenType pRTokeniser$TokenType3 = oooo0oo4.HISPj7KHQ7;
                                    PRTokeniser$TokenType pRTokeniser$TokenType4 = PRTokeniser$TokenType.NUMBER;
                                    if (pRTokeniser$TokenType3 != pRTokeniser$TokenType4) {
                                        break;
                                    }
                                    z = oooo0oo4.OooO0O0();
                                    if (!z) {
                                        break;
                                    }
                                    C6735Oooo0oo oooo0oo5 = this.HISPj7KHQ7;
                                    if (oooo0oo5.HISPj7KHQ7 != pRTokeniser$TokenType4) {
                                        break;
                                    }
                                    i7 = Integer.parseInt(oooo0oo5.Wja3o2vx62) + intValue;
                                    i6++;
                                } else {
                                    break;
                                }
                            } catch (Throwable th) {
                                this.HISPj7KHQ7 = oooo0oo3;
                                throw th;
                            }
                        }
                        z = false;
                        if (z) {
                            long j3 = (long) i7;
                            this.HISPj7KHQ7.OooO0oO(j3);
                            this.HISPj7KHQ7.OooO0O0();
                            C6735Oooo0oo oooo0oo6 = this.HISPj7KHQ7;
                            if (oooo0oo6.HISPj7KHQ7 == PRTokeniser$TokenType.NUMBER) {
                                OooOOOo = new PdfNumber(oooo0oo6.Wja3o2vx62);
                            } else {
                                oooo0oo6.OooO0oO(j3);
                                OooOOOo = OooOOOo();
                            }
                            this.HISPj7KHQ7 = oooo0oo3;
                        } else {
                            throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("error.reading.objstm", new Object[0]));
                        }
                    }
                    this.BsUTWEAMAI.set(i, OooOOOo);
                    return OooOOOo;
                }
                this.HISPj7KHQ7.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("token.obj.expected", new Object[0]));
                throw null;
            }
            oooo0oo2.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("invalid.generation.number", new Object[0]));
            throw null;
        }
        oooo0oo.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("invalid.object.number", new Object[0]));
        throw null;
    }

    public final void OooOo0O() {
        this.hybridXref = false;
        C6735Oooo0oo oooo0oo = this.HISPj7KHQ7;
        oooo0oo.OooO0oO(oooo0oo.SJowARcXwM());
        this.HISPj7KHQ7.OooO0O0();
        if (this.HISPj7KHQ7.Wja3o2vx62.equals("startxref")) {
            this.HISPj7KHQ7.OooO0O0();
            C6735Oooo0oo oooo0oo2 = this.HISPj7KHQ7;
            if (oooo0oo2.HISPj7KHQ7 == PRTokeniser$TokenType.NUMBER) {
                long parseLong = Long.parseLong(oooo0oo2.Wja3o2vx62);
                this.HISPj7KHQ7.BsUTWEAMAI();
                try {
                    if (OooOo0(parseLong)) {
                        return;
                    }
                } catch (Exception unused) {
                }
                this.Wja3o2vx62 = null;
                this.HISPj7KHQ7.OooO0oO(parseLong);
                PdfDictionary OooOo0o = OooOo0o();
                this.cWbN6pumKk = OooOo0o;
                while (true) {
                    PdfNumber pdfNumber = (PdfNumber) OooOo0o.get(PdfName.PREV);
                    if (pdfNumber != null) {
                        if (pdfNumber.longValue() != parseLong) {
                            parseLong = pdfNumber.longValue();
                            this.HISPj7KHQ7.OooO0oO(parseLong);
                            OooOo0o = OooOo0o();
                        } else {
                            throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("trailer.prev.entry.points.to.its.own.cross.reference.section", new Object[0]));
                        }
                    } else {
                        return;
                    }
                }
            } else {
                throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("startxref.is.not.followed.by.a.number", new Object[0]));
            }
        } else {
            throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("startxref.not.found", new Object[0]));
        }
    }

    public final PdfDictionary OooOo0o() {
        this.HISPj7KHQ7.OooO0OO();
        if (!this.HISPj7KHQ7.Wja3o2vx62.equals("xref")) {
            this.HISPj7KHQ7.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("xref.subsection.not.found", new Object[0]));
            throw null;
        }
        while (true) {
            this.HISPj7KHQ7.OooO0OO();
            if (this.HISPj7KHQ7.Wja3o2vx62.equals("trailer")) {
                PdfDictionary pdfDictionary = (PdfDictionary) OooOOOo();
                OyIbF7L6XB(((PdfNumber) pdfDictionary.get(PdfName.SIZE)).intValue() * 2);
                PdfObject pdfObject = pdfDictionary.get(PdfName.XREFSTM);
                if (pdfObject != null && pdfObject.isNumber()) {
                    try {
                        OooOo0((long) ((PdfNumber) pdfObject).intValue());
                        this.hybridXref = true;
                    } catch (IOException e) {
                        this.Wja3o2vx62 = null;
                        throw e;
                    }
                }
                return pdfDictionary;
            }
            C6735Oooo0oo oooo0oo = this.HISPj7KHQ7;
            PRTokeniser$TokenType pRTokeniser$TokenType = oooo0oo.HISPj7KHQ7;
            PRTokeniser$TokenType pRTokeniser$TokenType2 = PRTokeniser$TokenType.NUMBER;
            if (pRTokeniser$TokenType == pRTokeniser$TokenType2) {
                int parseInt = Integer.parseInt(oooo0oo.Wja3o2vx62);
                this.HISPj7KHQ7.OooO0OO();
                C6735Oooo0oo oooo0oo2 = this.HISPj7KHQ7;
                if (oooo0oo2.HISPj7KHQ7 == pRTokeniser$TokenType2) {
                    int parseInt2 = Integer.parseInt(oooo0oo2.Wja3o2vx62) + parseInt;
                    if (parseInt == 1) {
                        long BsUTWEAMAI2 = this.HISPj7KHQ7.BsUTWEAMAI();
                        this.HISPj7KHQ7.OooO0OO();
                        long parseLong = Long.parseLong(this.HISPj7KHQ7.Wja3o2vx62);
                        this.HISPj7KHQ7.OooO0OO();
                        int parseInt3 = Integer.parseInt(this.HISPj7KHQ7.Wja3o2vx62);
                        if (parseLong == 0 && parseInt3 == 65535) {
                            parseInt--;
                            parseInt2--;
                        }
                        this.HISPj7KHQ7.OooO0oO(BsUTWEAMAI2);
                    }
                    OyIbF7L6XB(parseInt2 * 2);
                    while (true) {
                        if (parseInt < parseInt2) {
                            this.HISPj7KHQ7.OooO0OO();
                            long parseLong2 = Long.parseLong(this.HISPj7KHQ7.Wja3o2vx62);
                            this.HISPj7KHQ7.OooO0OO();
                            Integer.parseInt(this.HISPj7KHQ7.Wja3o2vx62);
                            this.HISPj7KHQ7.OooO0OO();
                            int i = parseInt * 2;
                            if (this.HISPj7KHQ7.Wja3o2vx62.equals(dc.q)) {
                                long[] jArr = this.Wja3o2vx62;
                                if (jArr[i] == 0 && jArr[i + 1] == 0) {
                                    jArr[i] = parseLong2;
                                }
                            } else if (this.HISPj7KHQ7.Wja3o2vx62.equals("f")) {
                                long[] jArr2 = this.Wja3o2vx62;
                                if (jArr2[i] == 0 && jArr2[i + 1] == 0) {
                                    jArr2[i] = -1;
                                }
                            } else {
                                this.HISPj7KHQ7.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("invalid.cross.reference.entry.in.this.xref.subsection", new Object[0]));
                                throw null;
                            }
                            parseInt++;
                        }
                    }
                } else {
                    oooo0oo2.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("number.of.entries.in.this.xref.subsection.not.found", new Object[0]));
                    throw null;
                }
            } else {
                oooo0oo.OooO0oo(C6665HISPj7KHQ7.Wja3o2vx62("object.number.of.the.first.object.in.this.xref.subsection.not.found", new Object[0]));
                throw null;
            }
        }
    }

    public final void OooOoO0() {
        int i;
        if (this.partial && (i = this.lastXrefPartial) != -1) {
            this.BsUTWEAMAI.set(i, (Object) null);
            this.lastXrefPartial = -1;
        }
    }

    public final void OyIbF7L6XB(int i) {
        if (i != 0) {
            long[] jArr = this.Wja3o2vx62;
            if (jArr == null) {
                this.Wja3o2vx62 = new long[i];
            } else if (jArr.length < i) {
                long[] jArr2 = new long[i];
                System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
                this.Wja3o2vx62 = jArr2;
            }
        }
    }

    public final void R7N8DF4OVS() {
        try {
            this.HISPj7KHQ7.eyd3OXAZgV();
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }
}
