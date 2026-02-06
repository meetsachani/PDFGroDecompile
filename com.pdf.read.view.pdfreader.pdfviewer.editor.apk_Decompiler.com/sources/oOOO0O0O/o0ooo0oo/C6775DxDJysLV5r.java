package oOOO0O0O.o0ooO0Oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooO0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6775DxDJysLV5r {
    private static final byte[] IDAT = C6636DxDJysLV5r.R7N8DF4OVS("IDAT");
    private static final byte[] IEND = C6636DxDJysLV5r.R7N8DF4OVS("IEND");
    private static final byte[] IHDR = C6636DxDJysLV5r.R7N8DF4OVS("IHDR");
    private static final byte[] PLTE = C6636DxDJysLV5r.R7N8DF4OVS("PLTE");
    private static final byte[] PNG_SIGNTURE = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static int[] crc_table;
    private static final byte[] iCCP = C6636DxDJysLV5r.R7N8DF4OVS("iCCP");
    private OutputStream outp;

    public C6775DxDJysLV5r(ByteArrayOutputStream byteArrayOutputStream) {
        this.outp = byteArrayOutputStream;
        byteArrayOutputStream.write(PNG_SIGNTURE);
    }

    public static void HISPj7KHQ7(OutputStream outputStream, int i) {
        outputStream.write((byte) (i >> 24));
        outputStream.write((byte) (i >> 16));
        outputStream.write((byte) (i >> 8));
        outputStream.write((byte) i);
    }

    public static int Wja3o2vx62(int i, int i2, byte[] bArr) {
        int[] iArr = crc_table;
        if (iArr == null && iArr == null) {
            int[] iArr2 = new int[256];
            for (int i3 = 0; i3 < 256; i3++) {
                int i4 = i3;
                for (int i5 = 0; i5 < 8; i5++) {
                    i4 = (i4 & 1) != 0 ? (i4 >>> 1) ^ -306674912 : i4 >>> 1;
                }
                iArr2[i3] = i4;
            }
            crc_table = iArr2;
        }
        for (int i6 = 0; i6 < i2; i6++) {
            i = (i >>> 8) ^ crc_table[(bArr[i6] ^ i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        }
        return i;
    }

    public final void BsUTWEAMAI() {
        eyd3OXAZgV(IEND, new byte[0]);
    }

    public final void DxDJysLV5r(int i, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        int i2 = 0;
        while (i2 < bArr.length - i) {
            deflaterOutputStream.write(0);
            deflaterOutputStream.write(bArr, i2, i);
            i2 += i;
        }
        int length = bArr.length - i2;
        if (length > 0) {
            deflaterOutputStream.write(0);
            deflaterOutputStream.write(bArr, i2, length);
        }
        deflaterOutputStream.close();
        eyd3OXAZgV(IDAT, byteArrayOutputStream.toByteArray());
    }

    public final void R7N8DF4OVS(int i, int i2, int i3, int i4) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        HISPj7KHQ7(byteArrayOutputStream, i);
        HISPj7KHQ7(byteArrayOutputStream, i2);
        byteArrayOutputStream.write(i3);
        byteArrayOutputStream.write(i4);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        eyd3OXAZgV(IHDR, byteArrayOutputStream.toByteArray());
    }

    public final void SJowARcXwM(byte[] bArr) {
        eyd3OXAZgV(PLTE, bArr);
    }

    public final void cWbN6pumKk(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(73);
        byteArrayOutputStream.write(67);
        byteArrayOutputStream.write(67);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        deflaterOutputStream.write(bArr);
        deflaterOutputStream.close();
        eyd3OXAZgV(iCCP, byteArrayOutputStream.toByteArray());
    }

    public final void eyd3OXAZgV(byte[] bArr, byte[] bArr2) {
        HISPj7KHQ7(this.outp, bArr2.length);
        this.outp.write(bArr, 0, 4);
        this.outp.write(bArr2);
        HISPj7KHQ7(this.outp, ~Wja3o2vx62(Wja3o2vx62(-1, bArr.length, bArr), bArr2.length, bArr2));
    }
}
