package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class n extends ByteArrayOutputStream {
    private final c a;

    public n(c cVar, int i) {
        this.a = cVar;
        this.buf = cVar.a(Math.max(i, 256));
    }

    private void a(int i) {
        int i2 = this.count + i;
        if (i2 > this.buf.length) {
            byte[] a2 = this.a.a(i2 * 2);
            System.arraycopy(this.buf, 0, a2, 0, this.count);
            this.a.a(this.buf);
            this.buf = a2;
        }
    }

    public void close() throws IOException {
        this.a.a(this.buf);
        this.buf = null;
        super.close();
    }

    public void finalize() {
        this.a.a(this.buf);
    }

    public synchronized void write(byte[] bArr, int i, int i2) {
        a(i2);
        if (bArr != null) {
            super.write(bArr, i, i2);
        }
    }

    public synchronized void write(int i) {
        a(1);
        super.write(i);
    }
}
