package oOOO0O0O.oO00OoOO;

import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00o0Oo.C7423Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9570OooOOO0;

/* renamed from: oOOO0O0O.oO00OoOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7347DxDJysLV5r extends C7352OooO0Oo {
    private static final int[] REVERSE_HEX = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    public final void DxDJysLV5r(InputStream inputStream, OutputStream outputStream, C9570OooOOO0 oooOOO0) {
        while (true) {
            int read = inputStream.read();
            if (read != -1) {
                C7423Wja3o2vx62.HISPj7KHQ7((byte) read, outputStream);
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    public final C7351OooO0OO HISPj7KHQ7(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i) {
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                break;
            }
            while (true) {
                if (read != 0 && read != 9 && read != 10 && read != 12 && read != 13 && read != 32) {
                    break;
                }
                read = inputStream.read();
            }
            if (read == -1 || read == 62) {
                break;
            }
            int[] iArr = REVERSE_HEX;
            if (iArr[read] == -1) {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(read, "Invalid hex, int: ", " char: ");
                OooOO0.append((char) read);
                Log.e("PdfBox-Android", OooOO0.toString());
            }
            int i2 = iArr[read] * 16;
            int read2 = inputStream.read();
            if (read2 == -1 || read2 == 62) {
                outputStream.write(i2);
            } else {
                if (iArr[read2] == -1) {
                    StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(read2, "Invalid hex, int: ", " char: ");
                    OooOO02.append((char) read2);
                    Log.e("PdfBox-Android", OooOO02.toString());
                }
                outputStream.write(i2 + iArr[read2]);
            }
        }
        outputStream.flush();
        return new C7351OooO0OO(oooO0oo);
    }
}
