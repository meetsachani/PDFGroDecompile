package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import oOOO0O0O.o0o00oo0.C6149OoooOoO;

/* renamed from: com.google.protobuf.Oooo0O0  reason: case insensitive filesystem */
public final class C5710Oooo0O0 extends InputStream {
    private final ByteBuffer buf;
    final /* synthetic */ NioByteString this$0;

    public C5710Oooo0O0(NioByteString nioByteString) {
        this.this$0 = nioByteString;
        this.buf = nioByteString.buffer.slice();
    }

    public int available() throws IOException {
        return this.buf.remaining();
    }

    public void mark(int i) {
        C6149OoooOoO.mark(this.buf);
    }

    public boolean markSupported() {
        return true;
    }

    public int read() throws IOException {
        if (!this.buf.hasRemaining()) {
            return -1;
        }
        return this.buf.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public void reset() throws IOException {
        try {
            C6149OoooOoO.reset(this.buf);
        } catch (InvalidMarkException e) {
            throw new IOException(e);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.buf.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, this.buf.remaining());
        this.buf.get(bArr, i, min);
        return min;
    }
}
