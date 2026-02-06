package oOOO0O0O.oOOO0;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* renamed from: oOOO0O0O.oOOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9185HISPj7KHQ7 {
    private static int BUFFER_SIZE = 4096;

    public static byte[] HISPj7KHQ7(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = BUFFER_SIZE;
        byte[] bArr = new byte[i];
        while (true) {
            int read = inputStream.read(bArr, 0, i);
            if (read < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static int Wja3o2vx62(InputStream inputStream, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i + i3, i2 - i3);
            if (read < 0) {
                break;
            }
            i3 += read;
        }
        return i3;
    }
}
