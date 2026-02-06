package oOOO0O0O.oO00ooOo;

import java.nio.ByteBuffer;
import java.util.Arrays;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO00ooOo.o0000oo  reason: case insensitive filesystem */
public final class C7623o0000oo implements o0Oo0oo {
    private static final byte[] HEX = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    public final byte[] HISPj7KHQ7(Object obj) {
        byte[] bytes = ((String) obj).getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);
        int i = 0;
        while (i < bytes.length) {
            byte b2 = bytes[i];
            if (b2 < 32 || b2 >= 126 || b2 == 37) {
                byte[] bArr = new byte[(((bytes.length - i) * 3) + i)];
                if (i != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i);
                }
                int i2 = i;
                while (i < bytes.length) {
                    byte b3 = bytes[i];
                    if (b3 < 32 || b3 >= 126 || b3 == 37) {
                        bArr[i2] = 37;
                        byte[] bArr2 = HEX;
                        bArr[i2 + 1] = bArr2[(b3 >> 4) & 15];
                        bArr[i2 + 2] = bArr2[b3 & 15];
                        i2 += 3;
                    } else {
                        bArr[i2] = b3;
                        i2++;
                    }
                    i++;
                }
                return Arrays.copyOf(bArr, i2);
            }
            i++;
        }
        return bytes;
    }

    public final Object OooO0o0(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            if (b2 < 32 || b2 >= 126 || (b2 == 37 && i + 2 < bArr.length)) {
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                int i2 = 0;
                while (i2 < bArr.length) {
                    if (bArr[i2] == 37 && i2 + 2 < bArr.length) {
                        try {
                            allocate.put((byte) Integer.parseInt(new String(bArr, i2 + 1, 2, C5391OyIbF7L6XB.HISPj7KHQ7), 16));
                            i2 += 3;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    allocate.put(bArr[i2]);
                    i2++;
                }
                return new String(allocate.array(), 0, allocate.position(), C5391OyIbF7L6XB.eyd3OXAZgV);
            }
        }
        return new String(bArr, 0);
    }
}
