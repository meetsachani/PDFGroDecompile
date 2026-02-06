package oOOO0O0O.o0OO0O0;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;

public final class DxDJysLV5r extends InputStream {
    private byte[] _b;
    private final Wja3o2vx62 _ctxt;
    private final int _end;
    private final InputStream _in;
    private int _ptr;

    public DxDJysLV5r(Wja3o2vx62 wja3o2vx62, InputStream inputStream, byte[] bArr, int i, int i2) {
        this._ctxt = wja3o2vx62;
        this._in = inputStream;
        this._b = bArr;
        this._ptr = i;
        this._end = i2;
    }

    public final void Wja3o2vx62() {
        byte[] bArr = this._b;
        if (bArr != null) {
            this._b = null;
            Wja3o2vx62 wja3o2vx62 = this._ctxt;
            if (wja3o2vx62 != null) {
                wja3o2vx62.HISPj7KHQ7(bArr);
            }
        }
    }

    public final int available() {
        return this._b != null ? this._end - this._ptr : this._in.available();
    }

    public final void close() {
        Wja3o2vx62();
        this._in.close();
    }

    public final void mark(int i) {
        if (this._b == null) {
            this._in.mark(i);
        }
    }

    public final boolean markSupported() {
        return this._b == null && this._in.markSupported();
    }

    public final int read() {
        byte[] bArr = this._b;
        if (bArr == null) {
            return this._in.read();
        }
        int i = this._ptr;
        int i2 = i + 1;
        this._ptr = i2;
        byte b2 = bArr[i];
        if (i2 >= this._end) {
            Wja3o2vx62();
        }
        return b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void reset() {
        if (this._b == null) {
            this._in.reset();
        }
    }

    public final long skip(long j) {
        long j2;
        if (this._b != null) {
            int i = this._end;
            int i2 = this._ptr;
            j2 = (long) (i - i2);
            if (j2 > j) {
                this._ptr = i2 + ((int) j);
                return j;
            }
            Wja3o2vx62();
            j -= j2;
        } else {
            j2 = 0;
        }
        return j > 0 ? j2 + this._in.skip(j) : j2;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final int read(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this._b;
        if (bArr2 == null) {
            return this._in.read(bArr, i, i2);
        }
        int i3 = this._end;
        int i4 = this._ptr;
        int i5 = i3 - i4;
        if (i2 > i5) {
            i2 = i5;
        }
        System.arraycopy(bArr2, i4, bArr, i, i2);
        int i6 = this._ptr + i2;
        this._ptr = i6;
        if (i6 >= this._end) {
            Wja3o2vx62();
        }
        return i2;
    }
}
