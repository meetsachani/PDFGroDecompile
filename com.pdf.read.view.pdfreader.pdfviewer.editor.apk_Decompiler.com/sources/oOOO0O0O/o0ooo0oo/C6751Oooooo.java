package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.BadPasswordException;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfBoolean;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfLiteral;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0o0.C6784DxDJysLV5r;
import oOOO0O0O.o0ooO0o0.C6786Wja3o2vx62;
import oOOO0O0O.o0ooO0o0.C6787eyd3OXAZgV;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooooo  reason: case insensitive filesystem */
public final class C6751Oooooo {
    private static final int KEY_SALT_OFFSET = 40;
    private static final int OU_LENGHT = 48;
    public static long OooO0o0 = System.currentTimeMillis();
    private static final int SALT_LENGHT = 8;
    private static final int VALIDATION_SALT_OFFSET = 32;
    private static final byte[] metadataPad = {-1, -1, -1, -1};
    private static final byte[] pad = {40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, Byte.MIN_VALUE, 47, 12, -87, -2, 100, 83, 105, 122};
    private static final byte[] salt = {115, 65, 108, 84};
    public byte[] BsUTWEAMAI;
    public byte[] DxDJysLV5r;
    public byte[] HISPj7KHQ7;
    public byte[] OooO00o;
    public final o0O0O00 OooO0O0;
    public final byte[] OooO0OO;
    public final MessageDigest OooO0Oo;
    public long OyIbF7L6XB;
    public byte[] R7N8DF4OVS;
    public byte[] SJowARcXwM;
    public int Wja3o2vx62;
    private C6787eyd3OXAZgV arcfour;
    public byte[] cWbN6pumKk;
    private int cryptoMode;
    private boolean embeddedFilesOnly;
    private boolean encryptMetadata;
    public byte[] eyd3OXAZgV;
    private int keyLength;
    private int revision;

    public C6751Oooooo() {
        this.eyd3OXAZgV = new byte[0];
        this.DxDJysLV5r = new byte[32];
        this.BsUTWEAMAI = new byte[32];
        this.OooO0O0 = null;
        this.OooO0OO = new byte[5];
        this.arcfour = new C6787eyd3OXAZgV();
        try {
            this.OooO0Oo = MessageDigest.getInstance(SameMD5.TAG);
            this.OooO0O0 = new o0O0O00();
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static PdfLiteral DxDJysLV5r(boolean z, byte[] bArr) {
        C6756R7N8DF4OVS r7n8df4ovs = new C6756R7N8DF4OVS(90);
        if (bArr.length == 0) {
            bArr = eyd3OXAZgV();
        }
        r7n8df4ovs.OooO0oo(91);
        r7n8df4ovs.OooO0oo(60);
        for (byte OooO0O02 : bArr) {
            r7n8df4ovs.OooO0O0(OooO0O02);
        }
        r7n8df4ovs.OooO0oo(62);
        r7n8df4ovs.OooO0oo(60);
        if (z) {
            bArr = eyd3OXAZgV();
        }
        for (byte OooO0O03 : bArr) {
            r7n8df4ovs.OooO0O0(OooO0O03);
        }
        r7n8df4ovs.OooO0oo(62);
        r7n8df4ovs.OooO0oo(93);
        r7n8df4ovs.close();
        return new PdfLiteral(r7n8df4ovs.OooOOOo());
    }

    public static byte[] OooO0O0(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        if (bArr == null) {
            System.arraycopy(pad, 0, bArr2, 0, 32);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 32));
            if (bArr.length < 32) {
                System.arraycopy(pad, 0, bArr2, bArr.length, 32 - bArr.length);
            }
        }
        return bArr2;
    }

    public static byte[] eyd3OXAZgV() {
        try {
            MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
            long currentTimeMillis = System.currentTimeMillis();
            long freeMemory = Runtime.getRuntime().freeMemory();
            StringBuilder sb = new StringBuilder();
            sb.append(currentTimeMillis);
            sb.append(Marker.ANY_NON_NULL_MARKER);
            sb.append(freeMemory);
            sb.append(Marker.ANY_NON_NULL_MARKER);
            long j = OooO0o0;
            OooO0o0 = 1 + j;
            sb.append(j);
            return instance.digest(sb.toString().getBytes());
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final byte[] BsUTWEAMAI(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            o0000O0 o0000o0 = new o0000O0(this.HISPj7KHQ7, this.Wja3o2vx62, this.revision);
            byte[] Wja3o2vx622 = o0000o0.Wja3o2vx62(bArr.length, bArr);
            if (Wja3o2vx622 != null) {
                byteArrayOutputStream.write(Wja3o2vx622);
            }
            byte[] HISPj7KHQ72 = o0000o0.HISPj7KHQ7();
            if (HISPj7KHQ72 != null) {
                byteArrayOutputStream.write(HISPj7KHQ72);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    public final int HISPj7KHQ7(int i) {
        int i2 = this.revision;
        return (i2 == 4 || i2 == 5) ? (i & 2147483632) + 32 : i;
    }

    public final boolean OooO00o() {
        return this.encryptMetadata;
    }

    public final boolean OooO0OO(PdfDictionary pdfDictionary, byte[] bArr) {
        byte[] bArr2;
        boolean z;
        PdfDictionary pdfDictionary2 = pdfDictionary;
        boolean z2 = false;
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } catch (BadPasswordException e) {
                throw e;
            } catch (Exception e2) {
                throw new ExceptionConverter(e2);
            }
        } else {
            bArr2 = bArr;
        }
        byte[] R7N8DF4OVS2 = C6636DxDJysLV5r.R7N8DF4OVS(pdfDictionary2.get(PdfName.O).toString());
        byte[] R7N8DF4OVS3 = C6636DxDJysLV5r.R7N8DF4OVS(pdfDictionary2.get(PdfName.U).toString());
        byte[] R7N8DF4OVS4 = C6636DxDJysLV5r.R7N8DF4OVS(pdfDictionary2.get(PdfName.OE).toString());
        byte[] R7N8DF4OVS5 = C6636DxDJysLV5r.R7N8DF4OVS(pdfDictionary2.get(PdfName.UE).toString());
        byte[] R7N8DF4OVS6 = C6636DxDJysLV5r.R7N8DF4OVS(pdfDictionary2.get(PdfName.PERMS).toString());
        this.R7N8DF4OVS = R7N8DF4OVS4;
        this.cWbN6pumKk = R7N8DF4OVS5;
        this.SJowARcXwM = R7N8DF4OVS6;
        this.DxDJysLV5r = R7N8DF4OVS2;
        this.BsUTWEAMAI = R7N8DF4OVS3;
        this.OyIbF7L6XB = ((PdfNumber) pdfDictionary2.get(PdfName.P)).longValue();
        MessageDigest instance = MessageDigest.getInstance("SHA-256");
        instance.update(bArr2, 0, Math.min(bArr2.length, 127));
        int i = 32;
        instance.update(R7N8DF4OVS2, 32, 8);
        instance.update(R7N8DF4OVS3, 0, 48);
        byte[] digest = instance.digest();
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = true;
                break;
            } else if (digest[i2] != R7N8DF4OVS2[i2]) {
                z = false;
                break;
            } else {
                i2++;
                i = 32;
            }
        }
        if (z) {
            instance.update(bArr2, 0, Math.min(bArr2.length, 127));
            instance.update(R7N8DF4OVS2, 40, 8);
            instance.update(R7N8DF4OVS3, 0, 48);
            this.HISPj7KHQ7 = new C6786Wja3o2vx62(false, instance.digest()).HISPj7KHQ7(R7N8DF4OVS4.length, R7N8DF4OVS4);
        } else {
            instance.update(bArr2, 0, Math.min(bArr2.length, 127));
            int i3 = 32;
            instance.update(R7N8DF4OVS3, 32, 8);
            byte[] digest2 = instance.digest();
            int i4 = 0;
            while (i4 < i3) {
                if (digest2[i4] == R7N8DF4OVS3[i4]) {
                    i4++;
                    i3 = 32;
                } else {
                    throw new BadPasswordException(C6665HISPj7KHQ7.Wja3o2vx62("bad.user.password", new Object[0]));
                }
            }
            instance.update(bArr2, 0, Math.min(bArr2.length, 127));
            instance.update(R7N8DF4OVS3, 40, 8);
            this.HISPj7KHQ7 = new C6786Wja3o2vx62(false, instance.digest()).HISPj7KHQ7(R7N8DF4OVS5.length, R7N8DF4OVS5);
        }
        byte[] HISPj7KHQ72 = new C6786Wja3o2vx62(false, this.HISPj7KHQ7).HISPj7KHQ7(R7N8DF4OVS6.length, R7N8DF4OVS6);
        if (HISPj7KHQ72[9] == 97 && HISPj7KHQ72[10] == 100 && HISPj7KHQ72[11] == 98) {
            byte b2 = (HISPj7KHQ72[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((HISPj7KHQ72[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            byte b3 = HISPj7KHQ72[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            this.OyIbF7L6XB = (long) (b2 | (b3 << 16) | (b3 << 24));
            if (HISPj7KHQ72[8] == 84) {
                z2 = true;
            }
            this.encryptMetadata = z2;
            return z;
        }
        throw new BadPasswordException(C6665HISPj7KHQ7.Wja3o2vx62("bad.user.password", new Object[0]));
    }

    public final void OooO0Oo(int i, int i2) {
        this.cryptoMode = i;
        this.encryptMetadata = (i & 8) != 8;
        this.embeddedFilesOnly = (i & 24) == 24;
        int i3 = i & 7;
        if (i3 == 0) {
            this.encryptMetadata = true;
            this.embeddedFilesOnly = false;
            this.keyLength = 40;
            this.revision = 2;
        } else if (i3 == 1) {
            this.embeddedFilesOnly = false;
            if (i2 > 0) {
                this.keyLength = i2;
            } else {
                this.keyLength = 128;
            }
            this.revision = 3;
        } else if (i3 == 2) {
            this.keyLength = 128;
            this.revision = 4;
        } else if (i3 == 3) {
            this.keyLength = 256;
            this.Wja3o2vx62 = 32;
            this.revision = 5;
        } else {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("no.valid.encryption.mode", new Object[0]));
        }
    }

    public final void OooO0o(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        if (bArr4.length == 0) {
            bArr4 = this.OooO0Oo.digest(eyd3OXAZgV());
        }
        int i = this.revision;
        int i2 = (((i == 3 || i == 4 || i == 5) ? -3904 : -64) | 2052) & -4;
        long j = (long) i2;
        this.OyIbF7L6XB = j;
        if (i == 5) {
            try {
                this.OooO00o = eyd3OXAZgV();
                byte[] HISPj7KHQ72 = C6784DxDJysLV5r.HISPj7KHQ7(8);
                byte[] HISPj7KHQ73 = C6784DxDJysLV5r.HISPj7KHQ7(8);
                this.HISPj7KHQ7 = C6784DxDJysLV5r.HISPj7KHQ7(32);
                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                instance.update(bArr3, 0, Math.min(bArr3.length, 127));
                instance.update(HISPj7KHQ72);
                byte[] bArr5 = new byte[48];
                this.BsUTWEAMAI = bArr5;
                instance.digest(bArr5, 0, 32);
                System.arraycopy(HISPj7KHQ72, 0, this.BsUTWEAMAI, 32, 8);
                System.arraycopy(HISPj7KHQ73, 0, this.BsUTWEAMAI, 40, 8);
                instance.update(bArr3, 0, Math.min(bArr3.length, 127));
                instance.update(HISPj7KHQ73);
                C6786Wja3o2vx62 wja3o2vx62 = new C6786Wja3o2vx62(true, instance.digest());
                byte[] bArr6 = this.HISPj7KHQ7;
                this.cWbN6pumKk = wja3o2vx62.HISPj7KHQ7(bArr6.length, bArr6);
                byte[] HISPj7KHQ74 = C6784DxDJysLV5r.HISPj7KHQ7(8);
                byte[] HISPj7KHQ75 = C6784DxDJysLV5r.HISPj7KHQ7(8);
                instance.update(bArr4, 0, Math.min(bArr4.length, 127));
                instance.update(HISPj7KHQ74);
                instance.update(this.BsUTWEAMAI);
                byte[] bArr7 = new byte[48];
                this.DxDJysLV5r = bArr7;
                instance.digest(bArr7, 0, 32);
                System.arraycopy(HISPj7KHQ74, 0, this.DxDJysLV5r, 32, 8);
                System.arraycopy(HISPj7KHQ75, 0, this.DxDJysLV5r, 40, 8);
                instance.update(bArr4, 0, Math.min(bArr4.length, 127));
                instance.update(HISPj7KHQ75);
                instance.update(this.BsUTWEAMAI);
                C6786Wja3o2vx62 wja3o2vx622 = new C6786Wja3o2vx62(true, instance.digest());
                byte[] bArr8 = this.HISPj7KHQ7;
                this.R7N8DF4OVS = wja3o2vx622.HISPj7KHQ7(bArr8.length, bArr8);
                byte[] HISPj7KHQ76 = C6784DxDJysLV5r.HISPj7KHQ7(16);
                HISPj7KHQ76[0] = (byte) i2;
                HISPj7KHQ76[1] = (byte) (i2 >> 8);
                byte b2 = (byte) -1;
                HISPj7KHQ76[2] = b2;
                HISPj7KHQ76[3] = b2;
                HISPj7KHQ76[4] = -1;
                HISPj7KHQ76[5] = -1;
                HISPj7KHQ76[6] = -1;
                HISPj7KHQ76[7] = -1;
                HISPj7KHQ76[8] = this.encryptMetadata ? (byte) 84 : 70;
                HISPj7KHQ76[9] = 97;
                HISPj7KHQ76[10] = 100;
                HISPj7KHQ76[11] = 98;
                this.SJowARcXwM = new C6786Wja3o2vx62(true, this.HISPj7KHQ7).HISPj7KHQ7(HISPj7KHQ76.length, HISPj7KHQ76);
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        } else {
            byte[] OooO0O02 = OooO0O0(bArr);
            this.DxDJysLV5r = Wja3o2vx62(OooO0O02, OooO0O0(bArr4));
            byte[] eyd3OXAZgV2 = eyd3OXAZgV();
            this.OooO00o = eyd3OXAZgV2;
            OooO0oO(eyd3OXAZgV2, OooO0O02, this.DxDJysLV5r, j);
            OooO0oo();
        }
    }

    public final void OooO0o0(int i, int i2) {
        if (this.revision != 5) {
            MessageDigest messageDigest = this.OooO0Oo;
            messageDigest.reset();
            byte[] bArr = this.OooO0OO;
            bArr[0] = (byte) i;
            bArr[1] = (byte) (i >> 8);
            bArr[2] = (byte) (i >> 16);
            bArr[3] = (byte) i2;
            bArr[4] = (byte) (i2 >> 8);
            messageDigest.update(this.eyd3OXAZgV);
            messageDigest.update(bArr);
            if (this.revision == 4) {
                messageDigest.update(salt);
            }
            this.HISPj7KHQ7 = messageDigest.digest();
            int length = this.eyd3OXAZgV.length + 5;
            this.Wja3o2vx62 = length;
            if (length > 16) {
                this.Wja3o2vx62 = 16;
            }
        }
    }

    public final void OooO0oO(byte[] bArr, byte[] bArr2, byte[] bArr3, long j) {
        this.OooO00o = bArr;
        this.DxDJysLV5r = bArr3;
        this.OyIbF7L6XB = j;
        this.eyd3OXAZgV = new byte[(this.keyLength / 8)];
        MessageDigest messageDigest = this.OooO0Oo;
        messageDigest.reset();
        messageDigest.update(bArr2);
        messageDigest.update(bArr3);
        messageDigest.update(new byte[]{(byte) ((int) j), (byte) ((int) (j >> 8)), (byte) ((int) (j >> 16)), (byte) ((int) (j >> 24))}, 0, 4);
        if (bArr != null) {
            messageDigest.update(bArr);
        }
        if (!this.encryptMetadata) {
            messageDigest.update(metadataPad);
        }
        byte[] bArr4 = new byte[this.eyd3OXAZgV.length];
        System.arraycopy(messageDigest.digest(), 0, bArr4, 0, this.eyd3OXAZgV.length);
        int i = this.revision;
        if (i == 3 || i == 4) {
            for (int i2 = 0; i2 < 50; i2++) {
                System.arraycopy(messageDigest.digest(bArr4), 0, bArr4, 0, this.eyd3OXAZgV.length);
            }
        }
        byte[] bArr5 = this.eyd3OXAZgV;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    public final void OooO0oo() {
        byte[] bArr;
        int i = this.revision;
        if (i == 3 || i == 4) {
            byte[] bArr2 = pad;
            MessageDigest messageDigest = this.OooO0Oo;
            messageDigest.update(bArr2);
            byte[] digest = messageDigest.digest(this.OooO00o);
            System.arraycopy(digest, 0, this.BsUTWEAMAI, 0, 16);
            for (int i2 = 16; i2 < 32; i2++) {
                this.BsUTWEAMAI[i2] = 0;
            }
            for (int i3 = 0; i3 < 20; i3++) {
                int i4 = 0;
                while (true) {
                    bArr = this.eyd3OXAZgV;
                    if (i4 >= bArr.length) {
                        break;
                    }
                    digest[i4] = (byte) (bArr[i4] ^ i3);
                    i4++;
                }
                this.arcfour.Wja3o2vx62(bArr.length, digest);
                C6787eyd3OXAZgV eyd3oxazgv = this.arcfour;
                byte[] bArr3 = this.BsUTWEAMAI;
                eyd3oxazgv.HISPj7KHQ7(bArr3, 0, 16, bArr3);
            }
            return;
        }
        C6787eyd3OXAZgV eyd3oxazgv2 = this.arcfour;
        byte[] bArr4 = this.eyd3OXAZgV;
        eyd3oxazgv2.getClass();
        eyd3oxazgv2.Wja3o2vx62(bArr4.length, bArr4);
        C6787eyd3OXAZgV eyd3oxazgv3 = this.arcfour;
        byte[] bArr5 = pad;
        byte[] bArr6 = this.BsUTWEAMAI;
        eyd3oxazgv3.getClass();
        eyd3oxazgv3.HISPj7KHQ7(bArr5, 0, bArr5.length, bArr6);
    }

    public final boolean OyIbF7L6XB() {
        return this.embeddedFilesOnly;
    }

    public final byte[] R7N8DF4OVS(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C6732Oooo0o SJowARcXwM2 = SJowARcXwM(byteArrayOutputStream);
            SJowARcXwM2.write(bArr);
            SJowARcXwM2.Wja3o2vx62();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    public final C6732Oooo0o SJowARcXwM(OutputStream outputStream) {
        return new C6732Oooo0o(outputStream, this.HISPj7KHQ7, this.Wja3o2vx62, this.revision);
    }

    public final byte[] Wja3o2vx62(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        MessageDigest messageDigest = this.OooO0Oo;
        byte[] digest = messageDigest.digest(bArr2);
        int i = this.revision;
        if (i == 3 || i == 4) {
            int i2 = this.keyLength / 8;
            byte[] bArr4 = new byte[i2];
            for (int i3 = 0; i3 < 50; i3++) {
                messageDigest.update(digest, 0, i2);
                System.arraycopy(messageDigest.digest(), 0, digest, 0, i2);
            }
            System.arraycopy(bArr, 0, bArr3, 0, 32);
            for (int i4 = 0; i4 < 20; i4++) {
                for (int i5 = 0; i5 < i2; i5++) {
                    bArr4[i5] = (byte) (digest[i5] ^ i4);
                }
                C6787eyd3OXAZgV eyd3oxazgv = this.arcfour;
                eyd3oxazgv.getClass();
                eyd3oxazgv.Wja3o2vx62(i2, bArr4);
                C6787eyd3OXAZgV eyd3oxazgv2 = this.arcfour;
                eyd3oxazgv2.getClass();
                eyd3oxazgv2.HISPj7KHQ7(bArr3, 0, 32, bArr3);
            }
        } else {
            this.arcfour.Wja3o2vx62(5, digest);
            C6787eyd3OXAZgV eyd3oxazgv3 = this.arcfour;
            eyd3oxazgv3.getClass();
            eyd3oxazgv3.HISPj7KHQ7(bArr, 0, bArr.length, bArr3);
        }
        return bArr3;
    }

    public final PdfDictionary cWbN6pumKk() {
        PdfDictionary pdfDictionary = new PdfDictionary();
        o0O0O00 o0o0o00 = this.OooO0O0;
        if (o0o0o00.eyd3OXAZgV() > 0) {
            pdfDictionary.put(PdfName.FILTER, PdfName.PUBSEC);
            PdfName pdfName = PdfName.R;
            pdfDictionary.put(pdfName, new PdfNumber(this.revision));
            try {
                PdfArray Wja3o2vx622 = o0o0o00.Wja3o2vx62();
                int i = this.revision;
                if (i == 2) {
                    C5436HISPj7KHQ7.OooO0o0(1, pdfDictionary, PdfName.V);
                    pdfDictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S4);
                    pdfDictionary.put(PdfName.RECIPIENTS, Wja3o2vx622);
                } else if (i != 3 || !this.encryptMetadata) {
                    if (i == 5) {
                        C5436HISPj7KHQ7.OooO0o0(5, pdfDictionary, pdfName);
                        C5436HISPj7KHQ7.OooO0o0(5, pdfDictionary, PdfName.V);
                    } else {
                        C5436HISPj7KHQ7.OooO0o0(4, pdfDictionary, pdfName);
                        C5436HISPj7KHQ7.OooO0o0(4, pdfDictionary, PdfName.V);
                    }
                    pdfDictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S5);
                    PdfDictionary pdfDictionary2 = new PdfDictionary();
                    pdfDictionary2.put(PdfName.RECIPIENTS, Wja3o2vx622);
                    if (!this.encryptMetadata) {
                        pdfDictionary2.put(PdfName.ENCRYPTMETADATA, PdfBoolean.PDFFALSE);
                    }
                    int i2 = this.revision;
                    if (i2 == 4) {
                        pdfDictionary2.put(PdfName.CFM, PdfName.AESV2);
                        C5436HISPj7KHQ7.OooO0o0(128, pdfDictionary2, PdfName.LENGTH);
                    } else if (i2 == 5) {
                        pdfDictionary2.put(PdfName.CFM, PdfName.AESV3);
                        C5436HISPj7KHQ7.OooO0o0(256, pdfDictionary2, PdfName.LENGTH);
                    } else {
                        pdfDictionary2.put(PdfName.CFM, PdfName.V2);
                    }
                    PdfDictionary pdfDictionary3 = new PdfDictionary();
                    PdfName pdfName2 = PdfName.DEFAULTCRYPTFILTER;
                    pdfDictionary3.put(pdfName2, pdfDictionary2);
                    pdfDictionary.put(PdfName.CF, pdfDictionary3);
                    if (this.embeddedFilesOnly) {
                        pdfDictionary.put(PdfName.EFF, pdfName2);
                        PdfName pdfName3 = PdfName.STRF;
                        PdfName pdfName4 = PdfName.IDENTITY;
                        pdfDictionary.put(pdfName3, pdfName4);
                        pdfDictionary.put(PdfName.STMF, pdfName4);
                    } else {
                        pdfDictionary.put(PdfName.STRF, pdfName2);
                        pdfDictionary.put(PdfName.STMF, pdfName2);
                    }
                } else {
                    C5436HISPj7KHQ7.OooO0o0(2, pdfDictionary, PdfName.V);
                    C5436HISPj7KHQ7.OooO0o0(128, pdfDictionary, PdfName.LENGTH);
                    pdfDictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S4);
                    pdfDictionary.put(PdfName.RECIPIENTS, Wja3o2vx622);
                }
                try {
                    MessageDigest instance = this.revision == 5 ? MessageDigest.getInstance("SHA-256") : MessageDigest.getInstance("SHA-1");
                    instance.update(o0o0o00.DxDJysLV5r());
                    if (o0o0o00.eyd3OXAZgV() <= 0) {
                        if (!this.encryptMetadata) {
                            instance.update(new byte[]{-1, -1, -1, -1});
                        }
                        byte[] digest = instance.digest();
                        if (this.revision == 5) {
                            this.HISPj7KHQ7 = digest;
                        } else {
                            int i3 = this.keyLength / 8;
                            byte[] bArr = new byte[i3];
                            this.eyd3OXAZgV = bArr;
                            System.arraycopy(digest, 0, bArr, 0, i3);
                        }
                    } else {
                        o0o0o00.HISPj7KHQ7(0);
                        throw null;
                    }
                } catch (Exception e) {
                    throw new ExceptionConverter(e);
                }
            } catch (Exception e2) {
                throw new ExceptionConverter(e2);
            }
        } else {
            pdfDictionary.put(PdfName.FILTER, PdfName.STANDARD);
            pdfDictionary.put(PdfName.O, new PdfLiteral(o0000O0O.Wja3o2vx62(this.DxDJysLV5r)));
            pdfDictionary.put(PdfName.U, new PdfLiteral(o0000O0O.Wja3o2vx62(this.BsUTWEAMAI)));
            pdfDictionary.put(PdfName.P, new PdfNumber(this.OyIbF7L6XB));
            PdfName pdfName5 = PdfName.R;
            pdfDictionary.put(pdfName5, new PdfNumber(this.revision));
            int i4 = this.revision;
            if (i4 == 2) {
                C5436HISPj7KHQ7.OooO0o0(1, pdfDictionary, PdfName.V);
            } else if (i4 == 3 && this.encryptMetadata) {
                C5436HISPj7KHQ7.OooO0o0(2, pdfDictionary, PdfName.V);
                C5436HISPj7KHQ7.OooO0o0(128, pdfDictionary, PdfName.LENGTH);
            } else if (i4 == 5) {
                if (!this.encryptMetadata) {
                    pdfDictionary.put(PdfName.ENCRYPTMETADATA, PdfBoolean.PDFFALSE);
                }
                pdfDictionary.put(PdfName.OE, new PdfLiteral(o0000O0O.Wja3o2vx62(this.R7N8DF4OVS)));
                pdfDictionary.put(PdfName.UE, new PdfLiteral(o0000O0O.Wja3o2vx62(this.cWbN6pumKk)));
                pdfDictionary.put(PdfName.PERMS, new PdfLiteral(o0000O0O.Wja3o2vx62(this.SJowARcXwM)));
                pdfDictionary.put(PdfName.V, new PdfNumber(this.revision));
                PdfName pdfName6 = PdfName.LENGTH;
                pdfDictionary.put(pdfName6, new PdfNumber(256));
                PdfDictionary pdfDictionary4 = new PdfDictionary();
                C5436HISPj7KHQ7.OooO0o0(32, pdfDictionary4, pdfName6);
                if (this.embeddedFilesOnly) {
                    pdfDictionary4.put(PdfName.AUTHEVENT, PdfName.EFOPEN);
                    pdfDictionary.put(PdfName.EFF, PdfName.STDCF);
                    PdfName pdfName7 = PdfName.STRF;
                    PdfName pdfName8 = PdfName.IDENTITY;
                    pdfDictionary.put(pdfName7, pdfName8);
                    pdfDictionary.put(PdfName.STMF, pdfName8);
                } else {
                    pdfDictionary4.put(PdfName.AUTHEVENT, PdfName.DOCOPEN);
                    PdfName pdfName9 = PdfName.STRF;
                    PdfName pdfName10 = PdfName.STDCF;
                    pdfDictionary.put(pdfName9, pdfName10);
                    pdfDictionary.put(PdfName.STMF, pdfName10);
                }
                pdfDictionary4.put(PdfName.CFM, PdfName.AESV3);
                PdfDictionary pdfDictionary5 = new PdfDictionary();
                pdfDictionary5.put(PdfName.STDCF, pdfDictionary4);
                pdfDictionary.put(PdfName.CF, pdfDictionary5);
            } else {
                if (!this.encryptMetadata) {
                    pdfDictionary.put(PdfName.ENCRYPTMETADATA, PdfBoolean.PDFFALSE);
                }
                C5436HISPj7KHQ7.OooO0o0(4, pdfDictionary, pdfName5);
                C5436HISPj7KHQ7.OooO0o0(4, pdfDictionary, PdfName.V);
                PdfName pdfName11 = PdfName.LENGTH;
                pdfDictionary.put(pdfName11, new PdfNumber(128));
                PdfDictionary pdfDictionary6 = new PdfDictionary();
                C5436HISPj7KHQ7.OooO0o0(16, pdfDictionary6, pdfName11);
                if (this.embeddedFilesOnly) {
                    pdfDictionary6.put(PdfName.AUTHEVENT, PdfName.EFOPEN);
                    pdfDictionary.put(PdfName.EFF, PdfName.STDCF);
                    PdfName pdfName12 = PdfName.STRF;
                    PdfName pdfName13 = PdfName.IDENTITY;
                    pdfDictionary.put(pdfName12, pdfName13);
                    pdfDictionary.put(PdfName.STMF, pdfName13);
                } else {
                    pdfDictionary6.put(PdfName.AUTHEVENT, PdfName.DOCOPEN);
                    PdfName pdfName14 = PdfName.STRF;
                    PdfName pdfName15 = PdfName.STDCF;
                    pdfDictionary.put(pdfName14, pdfName15);
                    pdfDictionary.put(PdfName.STMF, pdfName15);
                }
                if (this.revision == 4) {
                    pdfDictionary6.put(PdfName.CFM, PdfName.AESV2);
                } else {
                    pdfDictionary6.put(PdfName.CFM, PdfName.V2);
                }
                PdfDictionary pdfDictionary7 = new PdfDictionary();
                pdfDictionary7.put(PdfName.STDCF, pdfDictionary6);
                pdfDictionary.put(PdfName.CF, pdfDictionary7);
            }
        }
        return pdfDictionary;
    }

    public C6751Oooooo(C6751Oooooo oooooo) {
        this();
        byte[] bArr = oooooo.HISPj7KHQ7;
        if (bArr != null) {
            this.HISPj7KHQ7 = (byte[]) bArr.clone();
        }
        this.Wja3o2vx62 = oooooo.Wja3o2vx62;
        this.eyd3OXAZgV = (byte[]) oooooo.eyd3OXAZgV.clone();
        this.DxDJysLV5r = (byte[]) oooooo.DxDJysLV5r.clone();
        this.BsUTWEAMAI = (byte[]) oooooo.BsUTWEAMAI.clone();
        this.OyIbF7L6XB = oooooo.OyIbF7L6XB;
        byte[] bArr2 = oooooo.OooO00o;
        if (bArr2 != null) {
            this.OooO00o = (byte[]) bArr2.clone();
        }
        this.revision = oooooo.revision;
        this.keyLength = oooooo.keyLength;
        this.encryptMetadata = oooooo.encryptMetadata;
        this.embeddedFilesOnly = oooooo.embeddedFilesOnly;
        this.OooO0O0 = oooooo.OooO0O0;
        byte[] bArr3 = oooooo.cWbN6pumKk;
        if (bArr3 != null) {
            this.cWbN6pumKk = (byte[]) bArr3.clone();
        }
        byte[] bArr4 = oooooo.R7N8DF4OVS;
        if (bArr4 != null) {
            this.R7N8DF4OVS = (byte[]) bArr4.clone();
        }
        byte[] bArr5 = oooooo.SJowARcXwM;
        if (bArr5 != null) {
            this.SJowARcXwM = (byte[]) bArr5.clone();
        }
    }
}
