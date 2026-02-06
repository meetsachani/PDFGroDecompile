package oOOO0O0O.ooooO000;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;

/* renamed from: oOOO0O0O.ooooO000.SJowARcXwM  reason: case insensitive filesystem */
public final class C10019SJowARcXwM extends FilterInputStream {
    public C10019SJowARcXwM(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int Wja3o2vx62 = C9185HISPj7KHQ7.Wja3o2vx62(this.in, bArr, i, i2);
        if (Wja3o2vx62 > 0) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
