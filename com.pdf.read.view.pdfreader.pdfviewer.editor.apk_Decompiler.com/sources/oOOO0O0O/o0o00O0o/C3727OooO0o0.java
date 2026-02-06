package oOOO0O0O.o0O00o0o;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import java.io.InputStream;

/* renamed from: oOOO0O0O.o0O00o0o.OooO0o0  reason: case insensitive filesystem */
public final class C3727OooO0o0 implements C3725OooO0Oo {
    private final InputStream is;

    public C3727OooO0o0(InputStream inputStream) {
        this.is = inputStream;
    }

    public final int HISPj7KHQ7() {
        return (eyd3OXAZgV() << 8) | eyd3OXAZgV();
    }

    public final int Wja3o2vx62(int i, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = this.is.read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 != 0 || i3 != -1) {
            return i2;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    public final short eyd3OXAZgV() {
        int read = this.is.read();
        if (read != -1) {
            return (short) read;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    public final long skip(long j) {
        if (j < 0) {
            return 0;
        }
        long j2 = j;
        while (j2 > 0) {
            long skip = this.is.skip(j2);
            if (skip <= 0) {
                if (this.is.read() == -1) {
                    break;
                }
                skip = 1;
            }
            j2 -= skip;
        }
        return j - j2;
    }
}
