package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1734OyIbF7L6XB;
import oOOO0O0O.o000oOoo.C1740o000oOoO;
import oOOO0O0O.o000oOoo.C1745o00oO0O;

public final class OyIbF7L6XB extends OooO0O0 {
    private final byte[] buffer;
    private final int limit;
    private final int offset;
    private int position;

    public OyIbF7L6XB(byte[] bArr, int i) {
        if (((bArr.length - i) | i) >= 0) {
            this.buffer = bArr;
            this.offset = 0;
            this.position = 0;
            this.limit = i;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i)}));
    }

    public final void HISPj7KHQ7(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        try {
            byteBuffer.get(this.buffer, this.position, remaining);
            this.position += remaining;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(remaining)}), e);
        }
    }

    public final void OooOo(int i, byte[] bArr) {
        Oooo0o(i);
        Oooo(bArr, 0, i);
    }

    public final int OooOo0() {
        return this.limit - this.position;
    }

    public final void OooOo0O(byte b2) {
        try {
            byte[] bArr = this.buffer;
            int i = this.position;
            this.position = i + 1;
            bArr[i] = b2;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e);
        }
    }

    public final void OooOo0o(int i, boolean z) {
        Oooo0OO(i, 0);
        OooOo0O(z ? (byte) 1 : 0);
    }

    public final void OooOoO(ByteString byteString) {
        Oooo0o(byteString.size());
        byteString.writeTo((C1734OyIbF7L6XB) this);
    }

    public final void OooOoO0(int i, ByteString byteString) {
        Oooo0OO(i, 2);
        OooOoO(byteString);
    }

    public final void OooOoOO(int i, int i2) {
        Oooo0OO(i, 5);
        OooOoo0(i2);
    }

    public final void OooOoo(int i, long j) {
        Oooo0OO(i, 1);
        OooOooO(j);
    }

    public final void OooOoo0(int i) {
        try {
            byte[] bArr = this.buffer;
            int i2 = this.position;
            int i3 = i2 + 1;
            this.position = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.position = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.position = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.position = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e);
        }
    }

    public final void OooOooO(long j) {
        try {
            byte[] bArr = this.buffer;
            int i = this.position;
            int i2 = i + 1;
            this.position = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.position = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.position = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.position = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.position = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.position = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.position = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.position = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e);
        }
    }

    public final void OooOooo(int i, int i2) {
        Oooo0OO(i, 0);
        Oooo000(i2);
    }

    public final void Oooo(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.buffer, this.position, i2);
            this.position += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i2)}), e);
        }
    }

    public final void Oooo0(int i, String str) {
        Oooo0OO(i, 2);
        Oooo0O0(str);
    }

    public final void Oooo000(int i) {
        if (i >= 0) {
            Oooo0o(i);
        } else {
            Oooo0oo((long) i);
        }
    }

    public final void Oooo00O(int i, C1740o000oOoO o000oooo, C1731Oooooo0 oooooo0) {
        Oooo0OO(i, 2);
        Oooo0o(((C1672HISPj7KHQ7) o000oooo).HISPj7KHQ7(oooooo0));
        oooooo0.HISPj7KHQ7(o000oooo, this.HISPj7KHQ7);
    }

    public final void Oooo00o(C1740o000oOoO o000oooo) {
        Oooo0o(((C0353OooO0Oo) o000oooo).HISPj7KHQ7((C1731Oooooo0) null));
        ((C0353OooO0Oo) o000oooo).OooO0o0(this);
    }

    public final void Oooo0O0(String str) {
        int i = this.position;
        try {
            int OooOOOo = OooO0O0.OooOOOo(str.length() * 3);
            int OooOOOo2 = OooO0O0.OooOOOo(str.length());
            if (OooOOOo2 == OooOOOo) {
                int i2 = i + OooOOOo2;
                this.position = i2;
                int BsUTWEAMAI = C0359OooOOo0.BsUTWEAMAI(str, this.buffer, i2, OooOo0());
                this.position = i;
                Oooo0o((BsUTWEAMAI - i) - OooOOOo2);
                this.position = BsUTWEAMAI;
                return;
            }
            Oooo0o(C0359OooOOo0.R7N8DF4OVS(str));
            this.position = C0359OooOOo0.BsUTWEAMAI(str, this.buffer, this.position, OooOo0());
        } catch (Utf8$UnpairedSurrogateException e) {
            this.position = i;
            OooOOoo(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
        }
    }

    public final void Oooo0OO(int i, int i2) {
        Oooo0o((i << 3) | i2);
    }

    public final void Oooo0o(int i) {
        while ((i & -128) != 0) {
            byte[] bArr = this.buffer;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) ((i | 128) & 255);
            i >>>= 7;
        }
        try {
            byte[] bArr2 = this.buffer;
            int i3 = this.position;
            this.position = i3 + 1;
            bArr2[i3] = (byte) i;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e);
        }
    }

    public final void Oooo0o0(int i, int i2) {
        Oooo0OO(i, 0);
        Oooo0o(i2);
    }

    public final void Oooo0oO(int i, long j) {
        Oooo0OO(i, 0);
        Oooo0oo(j);
    }

    public final void Oooo0oo(long j) {
        if (!OooO0O0.HAS_UNSAFE_ARRAY_OPERATIONS || OooOo0() < 10) {
            while ((j & -128) != 0) {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = (byte) ((((int) j) | 128) & 255);
                j >>>= 7;
            }
            try {
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr2[i2] = (byte) ((int) j);
            } catch (IndexOutOfBoundsException e) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e);
            }
        } else {
            while ((j & -128) != 0) {
                byte[] bArr3 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                C1745o00oO0O.OooOOOo(bArr3, (long) i3, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i4 = this.position;
            this.position = i4 + 1;
            C1745o00oO0O.OooOOOo(bArr4, (long) i4, (byte) ((int) j));
        }
    }

    public final void Wja3o2vx62(byte[] bArr, int i, int i2) {
        Oooo(bArr, i, i2);
    }
}
