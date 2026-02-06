package oOOO0O0O.oO00OoOO;

import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9570OooOOO0;

/* renamed from: oOOO0O0O.oO00OoOO.OooO0oo  reason: case insensitive filesystem */
public final class C7356OooO0oo extends C7352OooO0Oo {
    private static final int RUN_LENGTH_EOD = 128;

    public final void DxDJysLV5r(InputStream inputStream, OutputStream outputStream, C9570OooOOO0 oooOOO0) {
        Log.w("PdfBox-Android", "RunLengthDecodeFilter.encode is not implemented yet, skipping this stream.");
    }

    public final C7351OooO0OO HISPj7KHQ7(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i) {
        byte[] bArr = new byte[128];
        while (true) {
            int read = inputStream.read();
            if (read == -1 || read == 128) {
                break;
            }
            if (read <= 127) {
                int i2 = read + 1;
                while (i2 > 0) {
                    int read2 = inputStream.read(bArr, 0, i2);
                    if (read2 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, read2);
                    i2 -= read2;
                }
            } else {
                int read3 = inputStream.read();
                if (read3 == -1) {
                    break;
                }
                for (int i3 = 0; i3 < 257 - read; i3++) {
                    outputStream.write(read3);
                }
            }
        }
        return new C7351OooO0OO(oooO0oo);
    }
}
