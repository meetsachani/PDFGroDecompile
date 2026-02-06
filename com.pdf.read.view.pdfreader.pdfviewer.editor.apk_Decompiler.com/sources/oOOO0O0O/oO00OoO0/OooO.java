package oOOO0O0O.oO00ooo0;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo0000O.C9690o000o00O;
import oOOO0O0O.oOo0000O.DxDJysLV5r;

public final class OooO extends DxDJysLV5r {
    private final C8803OyIbF7L6XB buffer;

    public OooO(C8803OyIbF7L6XB oyIbF7L6XB) {
        this.buffer = oyIbF7L6XB;
    }

    public final int OooO0OO() {
        return (int) this.buffer.o000oOoO();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final C9690o000o00O OooOO0(int i) {
        ? obj = new Object();
        obj.write(this.buffer, (long) i);
        return new OooO(obj);
    }

    public final void OoooO0O(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    public final void close() {
        this.buffer.Wja3o2vx62();
    }

    public final void o000000o(OutputStream outputStream, int i) {
        this.buffer.o0000OO(outputStream, (long) i);
    }

    public final void o00oO0O(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int read = this.buffer.read(bArr, i, i2);
            if (read != -1) {
                i2 -= read;
                i += read;
            } else {
                throw new IndexOutOfBoundsException(OooOOO0.SJowARcXwM("EOF trying to read ", i2, " bytes"));
            }
        }
    }

    public final int readUnsignedByte() {
        try {
            return this.buffer.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    public final void skipBytes(int i) {
        try {
            this.buffer.skip((long) i);
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }
}
