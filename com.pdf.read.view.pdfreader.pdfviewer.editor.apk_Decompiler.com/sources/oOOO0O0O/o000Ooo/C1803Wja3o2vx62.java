package oOOO0O0O.o000ooO;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o000ooO.Wja3o2vx62  reason: case insensitive filesystem */
public class C1803Wja3o2vx62 extends InputStream implements DataInput {
    private static final ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
    private static final ByteOrder LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
    private ByteOrder mByteOrder;
    private byte[] mSkipBuffer;
    public int o0000OO;
    public final DataInputStream o0000OO0;

    public C1803Wja3o2vx62(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    public final void Wja3o2vx62(ByteOrder byteOrder) {
        this.mByteOrder = byteOrder;
    }

    public final int available() {
        return this.o0000OO0.available();
    }

    public final void eyd3OXAZgV(int i) {
        int i2 = 0;
        while (i2 < i) {
            DataInputStream dataInputStream = this.o0000OO0;
            int i3 = i - i2;
            int skip = (int) dataInputStream.skip((long) i3);
            if (skip <= 0) {
                if (this.mSkipBuffer == null) {
                    this.mSkipBuffer = new byte[8192];
                }
                skip = dataInputStream.read(this.mSkipBuffer, 0, Math.min(8192, i3));
                if (skip == -1) {
                    throw new EOFException(OooOOO0.SJowARcXwM("Reached EOF while skipping ", i, " bytes."));
                }
            }
            i2 += skip;
        }
        this.o0000OO += i2;
    }

    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    public final int read() {
        this.o0000OO++;
        return this.o0000OO0.read();
    }

    public final boolean readBoolean() {
        this.o0000OO++;
        return this.o0000OO0.readBoolean();
    }

    public final byte readByte() {
        this.o0000OO++;
        int read = this.o0000OO0.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final char readChar() {
        this.o0000OO += 2;
        return this.o0000OO0.readChar();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        this.o0000OO += i2;
        this.o0000OO0.readFully(bArr, i, i2);
    }

    public final int readInt() {
        this.o0000OO += 4;
        DataInputStream dataInputStream = this.o0000OO0;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == LITTLE_ENDIAN) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == BIG_ENDIAN) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        }
        throw new EOFException();
    }

    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    public final long readLong() {
        this.o0000OO += 8;
        DataInputStream dataInputStream = this.o0000OO0;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == LITTLE_ENDIAN) {
                return (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8) + ((long) read);
            }
            int i = read;
            if (byteOrder == BIG_ENDIAN) {
                return (((long) i) << 56) + (((long) read2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8) + ((long) read8);
            }
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        }
        throw new EOFException();
    }

    public final short readShort() {
        this.o0000OO += 2;
        DataInputStream dataInputStream = this.o0000OO0;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == LITTLE_ENDIAN) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == BIG_ENDIAN) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        }
        throw new EOFException();
    }

    public final String readUTF() {
        this.o0000OO += 2;
        return this.o0000OO0.readUTF();
    }

    public final int readUnsignedByte() {
        this.o0000OO++;
        return this.o0000OO0.readUnsignedByte();
    }

    public final int readUnsignedShort() {
        this.o0000OO += 2;
        DataInputStream dataInputStream = this.o0000OO0;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == LITTLE_ENDIAN) {
                return (read2 << 8) + read;
            }
            if (byteOrder == BIG_ENDIAN) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        }
        throw new EOFException();
    }

    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C1803Wja3o2vx62(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public C1803Wja3o2vx62(InputStream inputStream, ByteOrder byteOrder) {
        this.mByteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.o0000OO0 = dataInputStream;
        dataInputStream.mark(0);
        this.o0000OO = 0;
        this.mByteOrder = byteOrder;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.o0000OO0.read(bArr, i, i2);
        this.o0000OO += read;
        return read;
    }

    public final void readFully(byte[] bArr) {
        this.o0000OO += bArr.length;
        this.o0000OO0.readFully(bArr);
    }
}
