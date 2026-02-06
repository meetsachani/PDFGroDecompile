package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import b.e;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OyIbF7L6XB implements e {
    public final C3241OooO0Oo o0000OO;
    public final HISPj7KHQ7 o0000OO0 = new Object();
    public boolean o0000OOO;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, b.HISPj7KHQ7] */
    public OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = r7n8df4ovs;
    }

    public final void close() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            this.o0000OO.close();
            HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            hISPj7KHQ7.getClass();
            try {
                hISPj7KHQ7.OooOOO(hISPj7KHQ7.o0000OO);
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
    }

    public final InputStream g() {
        return new C3244eyd3OXAZgV(this, 1);
    }

    public final boolean isOpen() {
        return !this.o0000OOO;
    }

    public final long o00000OO(HISPj7KHQ7 hISPj7KHQ7, long j) {
        if (hISPj7KHQ7 == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (!this.o0000OOO) {
            HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO0;
            if (hISPj7KHQ72.o0000OO == 0 && this.o0000OO.o00000OO(hISPj7KHQ72, 8192) == -1) {
                return -1;
            }
            return hISPj7KHQ72.o00000OO(hISPj7KHQ7, Math.min(8192, hISPj7KHQ72.o0000OO));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final int read(ByteBuffer byteBuffer) {
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7.o0000OO == 0 && this.o0000OO.o00000OO(hISPj7KHQ7, 8192) == -1) {
            return -1;
        }
        return hISPj7KHQ7.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.o0000OO + ")";
    }
}
