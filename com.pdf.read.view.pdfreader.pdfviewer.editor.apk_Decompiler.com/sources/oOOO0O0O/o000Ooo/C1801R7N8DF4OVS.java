package oOOO0O0O.o000ooO;

import java.io.InputStream;

/* renamed from: oOOO0O0O.o000ooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1801R7N8DF4OVS extends C1803Wja3o2vx62 {
    public C1801R7N8DF4OVS(byte[] bArr) {
        super(bArr);
        this.o0000OO0.mark(Integer.MAX_VALUE);
    }

    public final void seek(long j) {
        int i = this.o0000OO;
        if (((long) i) > j) {
            this.o0000OO = 0;
            this.o0000OO0.reset();
        } else {
            j -= (long) i;
        }
        eyd3OXAZgV((int) j);
    }

    public C1801R7N8DF4OVS(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.o0000OO0.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
