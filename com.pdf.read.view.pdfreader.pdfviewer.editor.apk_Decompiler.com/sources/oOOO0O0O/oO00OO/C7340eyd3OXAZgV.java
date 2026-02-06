package oOOO0O0O.oO00Oo;

import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.oO00Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C7340eyd3OXAZgV extends C7339Wja3o2vx62 implements DataOutput {
    private final byte[] buff = new byte[8];

    public final void BsUTWEAMAI(int i, long j) {
        HISPj7KHQ7();
        int i2 = this.o0000OOo;
        if (i2 > 0) {
            int read = read();
            if (read == -1) {
                read = 0;
            } else {
                HISPj7KHQ7();
                eyd3OXAZgV(this.o0000OO - 1);
            }
            int i3 = 8 - i2;
            if (i >= i3) {
                int i4 = -1 >>> (32 - i3);
                i -= i3;
                ((C7335BsUTWEAMAI) this).write((int) (((long) (read & (~i4))) | ((j >> i) & ((long) i4))));
            } else {
                int i5 = i2 + i;
                int i6 = -1 >>> i;
                int i7 = 8 - i5;
                ((C7335BsUTWEAMAI) this).write((int) (((long) (read & (~(i6 << i7)))) | ((((long) i6) & j) << i7)));
                HISPj7KHQ7();
                eyd3OXAZgV(this.o0000OO - 1);
                this.o0000OOo = i5;
                i = 0;
            }
        }
        while (i > 7) {
            ((C7335BsUTWEAMAI) this).write((int) ((j >> (i - 8)) & ((long) 255)));
            i -= 8;
        }
        if (i > 0) {
            ((C7335BsUTWEAMAI) this).write((int) ((j << (8 - i)) & ((long) 255)));
            HISPj7KHQ7();
            eyd3OXAZgV(this.o0000OO - 1);
            this.o0000OOo = i;
        }
    }

    public final void DxDJysLV5r() {
        int i;
        HISPj7KHQ7();
        int i2 = this.o0000OOo;
        if (i2 != 0) {
            int read = read();
            if (read == -1) {
                i = 0;
                this.o0000OOo = 0;
            } else {
                HISPj7KHQ7();
                eyd3OXAZgV(this.o0000OO - 1);
                i = (-1 << (8 - i2)) & read;
            }
            ((C7335BsUTWEAMAI) this).write(i);
        }
    }

    public final void write(byte[] bArr) {
        ((C7335BsUTWEAMAI) this).write(bArr, 0, bArr.length);
    }

    public final void writeBoolean(boolean z) {
        ((C7335BsUTWEAMAI) this).write(z ? 1 : 0);
    }

    public final void writeByte(int i) {
        ((C7335BsUTWEAMAI) this).write(i);
    }

    public final void writeBytes(String str) {
        write(str.getBytes());
    }

    public final void writeChar(int i) {
        writeShort(i);
    }

    public final void writeChars(String str) {
        char[] charArray = str.toCharArray();
        if (r0 < 0 || r0 > charArray.length) {
            throw new IndexOutOfBoundsException();
        }
        for (char writeShort : charArray) {
            writeShort(writeShort);
        }
    }

    public final void writeDouble(double d) {
        writeLong(Double.doubleToLongBits(d));
    }

    public final void writeFloat(float f) {
        writeInt(Float.floatToIntBits(f));
    }

    public final void writeInt(int i) {
        if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.buff;
            bArr[0] = (byte) (i >> 24);
            bArr[1] = (byte) (i >> 16);
            bArr[2] = (byte) (i >> 8);
            bArr[3] = (byte) i;
        } else {
            byte[] bArr2 = this.buff;
            bArr2[3] = (byte) (i >> 24);
            bArr2[2] = (byte) (i >> 16);
            bArr2[1] = (byte) (i >> 8);
            bArr2[0] = (byte) i;
        }
        ((C7335BsUTWEAMAI) this).write(this.buff, 0, 4);
    }

    public final void writeLong(long j) {
        int i;
        long j2 = j;
        if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.buff;
            bArr[0] = (byte) ((int) (j2 >> 56));
            bArr[1] = (byte) ((int) (j2 >> 48));
            bArr[2] = (byte) ((int) (j2 >> 40));
            bArr[3] = (byte) ((int) (j2 >> 32));
            bArr[4] = (byte) ((int) (j2 >> 24));
            bArr[5] = (byte) ((int) (j2 >> 16));
            bArr[6] = (byte) ((int) (j2 >> 8));
            bArr[7] = (byte) ((int) j2);
            i = 8;
        } else {
            byte[] bArr2 = this.buff;
            bArr2[7] = (byte) ((int) (j2 >> 56));
            bArr2[6] = (byte) ((int) (j2 >> 48));
            bArr2[5] = (byte) ((int) (j2 >> 40));
            bArr2[4] = (byte) ((int) (j2 >> 32));
            bArr2[3] = (byte) ((int) (j2 >> 24));
            bArr2[2] = (byte) ((int) (j2 >> 16));
            i = 8;
            bArr2[1] = (byte) ((int) (j2 >> 8));
            bArr2[0] = (byte) ((int) j2);
        }
        ((C7335BsUTWEAMAI) this).write(this.buff, 0, i);
    }

    public final void writeShort(int i) {
        if (this.o0000OO0 == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.buff;
            bArr[0] = (byte) (i >> 8);
            bArr[1] = (byte) i;
        } else {
            byte[] bArr2 = this.buff;
            bArr2[1] = (byte) (i >> 8);
            bArr2[0] = (byte) i;
        }
        ((C7335BsUTWEAMAI) this).write(this.buff, 0, 2);
    }

    public final void writeUTF(String str) {
        ByteOrder byteOrder = this.o0000OO0;
        this.o0000OO0 = ByteOrder.BIG_ENDIAN;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new DataOutputStream(byteArrayOutputStream).writeUTF(str);
        ((C7335BsUTWEAMAI) this).write(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
        this.o0000OO0 = byteOrder;
    }
}
