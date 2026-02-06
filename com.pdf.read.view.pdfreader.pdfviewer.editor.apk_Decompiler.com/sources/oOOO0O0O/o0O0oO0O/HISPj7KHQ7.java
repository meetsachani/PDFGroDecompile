package oOOO0O0O.o0O0OO0O;

import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class HISPj7KHQ7 extends InputStream {
    private static final int UNSET = -1;
    @NonNull
    private final ByteBuffer byteBuffer;
    private int markPos = -1;

    public HISPj7KHQ7(ByteBuffer byteBuffer2) {
        this.byteBuffer = byteBuffer2;
    }

    public final int available() {
        return this.byteBuffer.remaining();
    }

    public final synchronized void mark(int i) {
        this.markPos = this.byteBuffer.position();
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read() {
        if (!this.byteBuffer.hasRemaining()) {
            return -1;
        }
        return this.byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final synchronized void reset() {
        int i = this.markPos;
        if (i != -1) {
            this.byteBuffer.position(i);
        } else {
            throw new IOException("Cannot reset to unset mark position");
        }
    }

    public final long skip(long j) {
        if (!this.byteBuffer.hasRemaining()) {
            return -1;
        }
        long min = Math.min(j, (long) this.byteBuffer.remaining());
        ByteBuffer byteBuffer2 = this.byteBuffer;
        byteBuffer2.position((int) (((long) byteBuffer2.position()) + min));
        return min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (!this.byteBuffer.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, this.byteBuffer.remaining());
        this.byteBuffer.get(bArr, i, min);
        return min;
    }
}
