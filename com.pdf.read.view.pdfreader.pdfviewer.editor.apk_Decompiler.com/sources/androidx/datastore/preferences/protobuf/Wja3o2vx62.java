package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

public final class Wja3o2vx62 extends InputStream {
    private final ByteBuffer buf;

    public Wja3o2vx62(ByteString.NioByteString nioByteString) {
        this.buf = nioByteString.buffer.slice();
    }

    public final int available() {
        return this.buf.remaining();
    }

    public final void mark(int i) {
        this.buf.mark();
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read() {
        if (!this.buf.hasRemaining()) {
            return -1;
        }
        return this.buf.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void reset() {
        try {
            this.buf.reset();
        } catch (InvalidMarkException e) {
            throw new IOException(e);
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (!this.buf.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, this.buf.remaining());
        this.buf.get(bArr, i, min);
        return min;
    }
}
