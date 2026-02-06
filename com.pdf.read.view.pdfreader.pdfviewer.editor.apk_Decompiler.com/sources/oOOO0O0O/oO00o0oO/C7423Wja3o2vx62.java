package oOOO0O0O.oO00o0Oo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO00o0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7423Wja3o2vx62 {
    private static final byte[] HEX_BYTES = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
    private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static void HISPj7KHQ7(byte b2, OutputStream outputStream) {
        byte[] bArr = HEX_BYTES;
        outputStream.write(bArr[(b2 & 240) >> 4]);
        outputStream.write(bArr[b2 & 15]);
    }
}
