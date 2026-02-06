package oOOO0O0O.oO0oooOo;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;

public final class o00oO0O extends o0Oo0oo {
    private static final byte[] EMPTY_BYTES = new byte[0];
    private final int _originalLength;
    private int _remaining;

    public o00oO0O(InputStream inputStream, int i, int i2) {
        super(inputStream, i2);
        if (i <= 0) {
            if (i >= 0) {
                eyd3OXAZgV();
            } else {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
        }
        this._originalLength = i;
        this._remaining = i;
    }

    public final int DxDJysLV5r() {
        return this._remaining;
    }

    public final byte[] OooO0O0() {
        if (this._remaining == 0) {
            return EMPTY_BYTES;
        }
        int Wja3o2vx62 = Wja3o2vx62();
        int i = this._remaining;
        if (i < Wja3o2vx62) {
            byte[] bArr = new byte[i];
            int Wja3o2vx622 = i - C9185HISPj7KHQ7.Wja3o2vx62(this.o0000OO0, bArr, 0, i);
            this._remaining = Wja3o2vx622;
            if (Wja3o2vx622 == 0) {
                eyd3OXAZgV();
                return bArr;
            }
            throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
        }
        throw new IOException("corrupted stream - out of bounds length found: " + this._remaining + " >= " + Wja3o2vx62);
    }

    public final void OyIbF7L6XB(byte[] bArr) {
        int i = this._remaining;
        if (i != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        } else if (i != 0) {
            int Wja3o2vx62 = Wja3o2vx62();
            int i2 = this._remaining;
            if (i2 < Wja3o2vx62) {
                int Wja3o2vx622 = i2 - C9185HISPj7KHQ7.Wja3o2vx62(this.o0000OO0, bArr, 0, bArr.length);
                this._remaining = Wja3o2vx622;
                if (Wja3o2vx622 == 0) {
                    eyd3OXAZgV();
                    return;
                }
                throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
            }
            throw new IOException("corrupted stream - out of bounds length found: " + this._remaining + " >= " + Wja3o2vx62);
        }
    }

    public final int read() {
        if (this._remaining == 0) {
            return -1;
        }
        int read = this.o0000OO0.read();
        if (read >= 0) {
            int i = this._remaining - 1;
            this._remaining = i;
            if (i == 0) {
                eyd3OXAZgV();
            }
            return read;
        }
        throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this._remaining;
        if (i3 == 0) {
            return -1;
        }
        int read = this.o0000OO0.read(bArr, i, Math.min(i2, i3));
        if (read >= 0) {
            int i4 = this._remaining - read;
            this._remaining = i4;
            if (i4 == 0) {
                eyd3OXAZgV();
            }
            return read;
        }
        throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
    }
}
