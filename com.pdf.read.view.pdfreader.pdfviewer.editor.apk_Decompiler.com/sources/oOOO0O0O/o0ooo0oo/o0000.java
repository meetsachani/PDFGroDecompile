package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import oOOO0O0O.o0ooO00o.C6671HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6675OooO0Oo;
import oOOO0O0O.o0ooO00o.C6682SJowARcXwM;

public final class o0000 implements DataInput {
    private byte back;
    private final C6675OooO0Oo byteSource;
    private long byteSourcePosition;
    private boolean isBack;

    public o0000(o0000 o0000) {
        this((C6675OooO0Oo) new C6682SJowARcXwM(o0000.byteSource));
    }

    public final int BsUTWEAMAI() {
        int read = read();
        int read2 = read();
        int read3 = read();
        int read4 = read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        throw new EOFException();
    }

    public final void DxDJysLV5r() {
        OooO00o(0);
    }

    public final long HISPj7KHQ7() {
        return this.byteSourcePosition - (this.isBack ? 1 : 0);
    }

    public final void OooO00o(long j) {
        this.byteSourcePosition = j;
        this.isBack = false;
    }

    public final int OyIbF7L6XB() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (read2 << 8) + read;
        }
        throw new EOFException();
    }

    public final short R7N8DF4OVS() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (short) ((read2 << 8) + read);
        }
        throw new EOFException();
    }

    public final long SJowARcXwM() {
        long read = (long) read();
        long read2 = (long) read();
        long read3 = (long) read();
        long read4 = (long) read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        throw new EOFException();
    }

    public final long Wja3o2vx62() {
        return this.byteSource.length();
    }

    public final long cWbN6pumKk() {
        long read = (long) read();
        long read2 = (long) read();
        long read3 = (long) read();
        long read4 = (long) read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new EOFException();
    }

    public final void close() {
        this.isBack = false;
        this.byteSource.close();
    }

    public final void eyd3OXAZgV(byte b2) {
        this.back = b2;
        this.isBack = true;
    }

    public final int read() {
        if (this.isBack) {
            this.isBack = false;
            return this.back & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        C6675OooO0Oo oooO0Oo = this.byteSource;
        long j = this.byteSourcePosition;
        this.byteSourcePosition = 1 + j;
        return oooO0Oo.Wja3o2vx62(j);
    }

    public final boolean readBoolean() {
        int read = read();
        if (read >= 0) {
            return read != 0;
        }
        throw new EOFException();
    }

    public final byte readByte() {
        int read = read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final char readChar() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (char) ((read << 8) + read2);
        }
        throw new EOFException();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    public final int readInt() {
        int read = read();
        int read2 = read();
        int read3 = read();
        int read4 = read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new EOFException();
    }

    public final String readLine() {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        int i = -1;
        while (!z) {
            i = read();
            if (!(i == -1 || i == 10)) {
                if (i != 13) {
                    sb.append((char) i);
                } else {
                    long HISPj7KHQ7 = HISPj7KHQ7();
                    if (read() != 10) {
                        OooO00o(HISPj7KHQ7);
                    }
                }
            }
            z = true;
        }
        if (i == -1 && sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public final long readLong() {
        return (((long) readInt()) << 32) + (((long) readInt()) & 4294967295L);
    }

    public final short readShort() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (short) ((read << 8) + read2);
        }
        throw new EOFException();
    }

    public final String readUTF() {
        return DataInputStream.readUTF(this);
    }

    public final int readUnsignedByte() {
        int read = read();
        if (read >= 0) {
            return read;
        }
        throw new EOFException();
    }

    public final int readUnsignedShort() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (read << 8) + read2;
        }
        throw new EOFException();
    }

    public final long skip(long j) {
        if (j <= 0) {
            return 0;
        }
        int i = 0;
        if (this.isBack) {
            this.isBack = false;
            if (j == 1) {
                return 1;
            }
            j--;
            i = 1;
        }
        long HISPj7KHQ7 = HISPj7KHQ7();
        long length = this.byteSource.length();
        long j2 = j + HISPj7KHQ7;
        if (j2 <= length) {
            length = j2;
        }
        OooO00o(length);
        return (length - HISPj7KHQ7) + ((long) i);
    }

    public final int skipBytes(int i) {
        return (int) skip((long) i);
    }

    public o0000(byte[] bArr) {
        this((C6675OooO0Oo) new C6671HISPj7KHQ7(bArr));
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int read = read(bArr, i + i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
            } else {
                throw new EOFException();
            }
        } while (i3 < i2);
    }

    public o0000(C6675OooO0Oo oooO0Oo) {
        this.isBack = false;
        this.byteSource = oooO0Oo;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int HISPj7KHQ7;
        int i5 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (!this.isBack || i2 <= 0) {
            i4 = i;
            i3 = i2;
        } else {
            this.isBack = false;
            bArr[i] = this.back;
            i3 = i2 - 1;
            i4 = i + 1;
            i5 = 1;
        }
        if (i3 > 0 && (HISPj7KHQ7 = this.byteSource.HISPj7KHQ7(this.byteSourcePosition, bArr, i4, i3)) > 0) {
            i5 += HISPj7KHQ7;
            this.byteSourcePosition += (long) HISPj7KHQ7;
        }
        if (i5 == 0) {
            return -1;
        }
        return i5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0000(java.lang.String r2, boolean r3) {
        /*
            r1 = this;
            oOOO0O0O.o0ooO00o.OooO0o0 r0 = new oOOO0O0O.o0ooO00o.OooO0o0
            r0.<init>()
            r0.eyd3OXAZgV(r3)
            r0.DxDJysLV5r()
            oOOO0O0O.o0ooO00o.OooO0Oo r2 = r0.Wja3o2vx62(r2)
            r1.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o0000.<init>(java.lang.String, boolean):void");
    }
}
