package oOOO0O0O.o0O0OO0O;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class DxDJysLV5r extends FilterInputStream {
    private static final String TAG = "ContentLengthStream";
    private static final int UNKNOWN = -1;
    private final long contentLength;
    private int readSoFar;

    public DxDJysLV5r(InputStream inputStream, long j) {
        super(inputStream);
        this.contentLength = j;
    }

    public final void Wja3o2vx62(int i) {
        if (i >= 0) {
            this.readSoFar += i;
        } else if (this.contentLength - ((long) this.readSoFar) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.contentLength + ", but read: " + this.readSoFar);
        }
    }

    public final synchronized int available() {
        return (int) Math.max(this.contentLength - ((long) this.readSoFar), (long) this.in.available());
    }

    public final synchronized int read() {
        int read;
        read = super.read();
        Wja3o2vx62(read >= 0 ? 1 : -1);
        return read;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        Wja3o2vx62(read);
        return read;
    }
}
