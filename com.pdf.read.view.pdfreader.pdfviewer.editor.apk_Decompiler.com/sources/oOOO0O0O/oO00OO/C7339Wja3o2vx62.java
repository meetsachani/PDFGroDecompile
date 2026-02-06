package oOOO0O0O.oO00Oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.oO00Oo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7339Wja3o2vx62 implements DataInput {
    private final byte[] buff = new byte[8];
    private boolean closed = false;
    public long o0000OO = 0;
    public ByteOrder o0000OO0 = ByteOrder.BIG_ENDIAN;
    public long o0000OOO = 0;
    public int o0000OOo = 0;
    private final C7337HISPj7KHQ7 offsetStack = new C7337HISPj7KHQ7();
    private final C7337HISPj7KHQ7 posStack = new C7337HISPj7KHQ7();

    public final void HISPj7KHQ7() {
        if (this.closed) {
            throw new IOException("stream is closed");
        }
    }

    public void Wja3o2vx62(long j) {
        HISPj7KHQ7();
        if (j > this.o0000OO) {
            throw new IndexOutOfBoundsException("Trying to flush outside of current position");
        } else if (j >= this.o0000OOO) {
            this.o0000OOO = j;
        } else {
            throw new IndexOutOfBoundsException("Trying to flush within already flushed portion");
        }
    }

    public void close() {
        HISPj7KHQ7();
        this.closed = true;
    }

    public final void eyd3OXAZgV(long j) {
        HISPj7KHQ7();
        if (j >= this.o0000OOO) {
            this.o0000OOo = 0;
            this.o0000OO = j;
            return;
        }
        throw new IllegalArgumentException("trying to seek before flushed pos");
    }

    public final void finalize() {
        if (!this.closed) {
            try {
                close();
            } finally {
                super.finalize();
            }
        }
    }

    public abstract int read();

    public abstract int read(byte[] bArr, int i, int i2);

    public final boolean readBoolean() {
        int read = read();
        if (read >= 0) {
            return read != 0;
        }
        throw new EOFException("EOF reached");
    }

    public final byte readByte() {
        int read = read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException("EOF reached");
    }

    public final char readChar() {
        return (char) readShort();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        while (i2 > 0) {
            int read = read(bArr, i, i2);
            if (read != -1) {
                i += read;
                i2 -= read;
            } else {
                throw new EOFException();
            }
        }
    }

    public final int readInt() {
        if (read(this.buff, 0, 4) < 0) {
            throw new EOFException();
        } else if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.buff;
            return (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        } else {
            byte[] bArr2 = this.buff;
            return (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr2[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        r1 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String readLine() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 80
            r0.<init>(r1)
            r1 = 1
        L_0x0008:
            int r2 = r7.read()
            r3 = -1
            if (r2 == r3) goto L_0x0034
            r1 = 10
            r4 = 0
            if (r2 != r1) goto L_0x0015
            goto L_0x002c
        L_0x0015:
            r5 = 13
            if (r2 != r5) goto L_0x002e
            int r2 = r7.read()
            if (r2 == r1) goto L_0x002c
            if (r2 == r3) goto L_0x002c
            r7.HISPj7KHQ7()
            long r1 = r7.o0000OO
            r5 = 1
            long r1 = r1 - r5
            r7.eyd3OXAZgV(r1)
        L_0x002c:
            r1 = r4
            goto L_0x0034
        L_0x002e:
            char r1 = (char) r2
            r0.append(r1)
            r1 = r4
            goto L_0x0008
        L_0x0034:
            if (r1 == 0) goto L_0x0038
            r0 = 0
            goto L_0x003c
        L_0x0038:
            java.lang.String r0 = r0.toString()
        L_0x003c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00Oo.C7339Wja3o2vx62.readLine():java.lang.String");
    }

    public final long readLong() {
        if (read(this.buff, 0, 8) < 0) {
            throw new EOFException();
        } else if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.buff;
            byte b2 = ((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            int i = (bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
            return ((((long) b2) & 4294967295L) << 32) | (((long) ((bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i | ((bArr[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16))) & 4294967295L);
        } else {
            byte[] bArr2 = this.buff;
            byte b3 = (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr2[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            byte b4 = ((bArr2[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr2[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            byte b5 = bArr2[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            return (((long) b3) & 4294967295L) | ((((long) (b5 | (((bArr2[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b4))) & 4294967295L) << 32);
        }
    }

    public final short readShort() {
        byte b2;
        if (read(this.buff, 0, 2) >= 0) {
            if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
                byte[] bArr = this.buff;
                b2 = (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[0] << 8);
            } else {
                byte[] bArr2 = this.buff;
                b2 = (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr2[1] << 8);
            }
            return (short) b2;
        }
        throw new EOFException();
    }

    public final String readUTF() {
        ByteOrder byteOrder = this.o0000OO0;
        this.o0000OO0 = ByteOrder.BIG_ENDIAN;
        int readUnsignedShort = readUnsignedShort();
        char[] cArr = new char[readUnsignedShort];
        readFully(new byte[readUnsignedShort], 0, readUnsignedShort);
        this.o0000OO0 = byteOrder;
        return new DataInputStream(new ByteArrayInputStream(this.buff)).readUTF();
    }

    public final int readUnsignedByte() {
        int read = read();
        if (read >= 0) {
            return read;
        }
        throw new EOFException("EOF reached");
    }

    public final int readUnsignedShort() {
        return readShort() & 65535;
    }

    public final int skipBytes(int i) {
        long j = (long) i;
        HISPj7KHQ7();
        eyd3OXAZgV(this.o0000OO + j);
        return (int) j;
    }

    public final void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }
}
