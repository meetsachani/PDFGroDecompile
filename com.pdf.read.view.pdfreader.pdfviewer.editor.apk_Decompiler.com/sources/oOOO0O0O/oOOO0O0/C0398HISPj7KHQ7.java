package oOOO0O0O.OooO0o0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.OooO0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0398HISPj7KHQ7 extends InputStream implements DataInput {
    private static final ByteOrder c = ByteOrder.LITTLE_ENDIAN;
    private static final ByteOrder d = ByteOrder.BIG_ENDIAN;
    private DataInputStream e;
    private ByteOrder f;
    public int o0000OO;
    public final int o0000OO0;

    public C0398HISPj7KHQ7(InputStream inputStream) {
        this.f = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.e = dataInputStream;
        int available = dataInputStream.available();
        this.o0000OO0 = available;
        this.o0000OO = 0;
        this.e.mark(available);
    }

    public final void Wja3o2vx62(long j) {
        long j2 = (long) this.o0000OO;
        if (j2 > j) {
            this.o0000OO = 0;
            this.e.reset();
            this.e.mark(this.o0000OO0);
        } else {
            j -= j2;
        }
        int i = (int) j;
        if (skipBytes(i) != i) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public final int available() {
        return this.e.available();
    }

    public final void eyd3OXAZgV(ByteOrder byteOrder) {
        this.f = byteOrder;
    }

    public final int read() {
        this.o0000OO++;
        return this.e.read();
    }

    public final boolean readBoolean() {
        this.o0000OO++;
        return this.e.readBoolean();
    }

    public final byte readByte() {
        int i = this.o0000OO + 1;
        this.o0000OO = i;
        if (i <= this.o0000OO0) {
            int read = this.e.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public final char readChar() {
        this.o0000OO += 2;
        return this.e.readChar();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr) {
        int length = this.o0000OO + bArr.length;
        this.o0000OO = length;
        if (length > this.o0000OO0) {
            throw new EOFException();
        } else if (this.e.read(bArr, 0, bArr.length) != bArr.length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    public final int readInt() {
        int i = this.o0000OO + 4;
        this.o0000OO = i;
        if (i <= this.o0000OO0) {
            int read = this.e.read();
            int read2 = this.e.read();
            int read3 = this.e.read();
            int read4 = this.e.read();
            if ((read | read2 | read3 | read4) >= 0) {
                ByteOrder byteOrder = this.f;
                if (byteOrder == c) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == d) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    public final long readLong() {
        int i = this.o0000OO + 8;
        this.o0000OO = i;
        if (i <= this.o0000OO0) {
            int read = this.e.read();
            int read2 = this.e.read();
            int read3 = this.e.read();
            int read4 = this.e.read();
            int read5 = this.e.read();
            int read6 = this.e.read();
            int read7 = this.e.read();
            int read8 = this.e.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                ByteOrder byteOrder = this.f;
                if (byteOrder == c) {
                    return (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8) + ((long) read);
                }
                int i2 = read2;
                if (byteOrder == d) {
                    return (((long) read) << 56) + (((long) i2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8) + ((long) read8);
                }
                throw new IOException("Invalid byte order: " + this.f);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public final short readShort() {
        int i = this.o0000OO + 2;
        this.o0000OO = i;
        if (i <= this.o0000OO0) {
            int read = this.e.read();
            int read2 = this.e.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f;
                if (byteOrder == c) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == d) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public final String readUTF() {
        this.o0000OO += 2;
        return this.e.readUTF();
    }

    public final int readUnsignedByte() {
        this.o0000OO++;
        return this.e.readUnsignedByte();
    }

    public final int readUnsignedShort() {
        int i = this.o0000OO + 2;
        this.o0000OO = i;
        if (i <= this.o0000OO0) {
            int read = this.e.read();
            int read2 = this.e.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f;
                if (byteOrder == c) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == d) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public final int skipBytes(int i) {
        int min = Math.min(i, this.o0000OO0 - this.o0000OO);
        int i2 = 0;
        while (i2 < min) {
            i2 += this.e.skipBytes(min - i2);
        }
        this.o0000OO += i2;
        return i2;
    }

    public C0398HISPj7KHQ7(byte[] bArr) {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.e.read(bArr, i, i2);
        this.o0000OO += read;
        return read;
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        int i3 = this.o0000OO + i2;
        this.o0000OO = i3;
        if (i3 > this.o0000OO0) {
            throw new EOFException();
        } else if (this.e.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }
}
