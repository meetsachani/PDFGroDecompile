package oOOO0O0O.oO0oooOo;

import java.io.EOFException;
import java.io.InputStream;

public final class o0ooOOo extends o0Oo0oo {
    private int _b1;
    private int _b2;
    private boolean _eofOn00 = true;
    private boolean _eofReached = false;

    public o0ooOOo(InputStream inputStream, int i) {
        super(inputStream, i);
        this._b1 = inputStream.read();
        int read = inputStream.read();
        this._b2 = read;
        if (read >= 0) {
            DxDJysLV5r();
            return;
        }
        throw new EOFException();
    }

    public final boolean DxDJysLV5r() {
        if (!this._eofReached && this._eofOn00 && this._b1 == 0 && this._b2 == 0) {
            this._eofReached = true;
            eyd3OXAZgV();
        }
        return this._eofReached;
    }

    public final void OyIbF7L6XB(boolean z) {
        this._eofOn00 = z;
        DxDJysLV5r();
    }

    public final int read() {
        if (DxDJysLV5r()) {
            return -1;
        }
        int read = this.o0000OO0.read();
        if (read >= 0) {
            int i = this._b1;
            this._b1 = this._b2;
            this._b2 = read;
            return i;
        }
        throw new EOFException();
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (this._eofOn00 || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this._eofReached) {
            return -1;
        }
        InputStream inputStream = this.o0000OO0;
        int read = inputStream.read(bArr, i + 2, i2 - 2);
        if (read >= 0) {
            bArr[i] = (byte) this._b1;
            bArr[i + 1] = (byte) this._b2;
            this._b1 = inputStream.read();
            int read2 = inputStream.read();
            this._b2 = read2;
            if (read2 >= 0) {
                return read + 2;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }
}
