package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1734OyIbF7L6XB;
import oOOO0O0O.o000oOoo.C1740o000oOoO;
import oOOO0O0O.o000oOoo.C1745o00oO0O;

public final class OooO00o extends OooO0O0 {
    public int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final byte[] eyd3OXAZgV;
    private final OutputStream out;

    public OooO00o(OutputStream outputStream, int i) {
        if (i >= 0) {
            int max = Math.max(i, 20);
            this.eyd3OXAZgV = new byte[max];
            this.DxDJysLV5r = max;
            if (outputStream != null) {
                this.out = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public final void HISPj7KHQ7(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        int i = this.BsUTWEAMAI;
        int i2 = this.DxDJysLV5r;
        int i3 = i2 - i;
        byte[] bArr = this.eyd3OXAZgV;
        if (i3 >= remaining) {
            byteBuffer.get(bArr, i, remaining);
            this.BsUTWEAMAI += remaining;
            return;
        }
        byteBuffer.get(bArr, i, i3);
        int i4 = remaining - i3;
        this.BsUTWEAMAI = i2;
        OoooOO0();
        while (i4 > i2) {
            byteBuffer.get(bArr, 0, i2);
            this.out.write(bArr, 0, i2);
            i4 -= i2;
        }
        byteBuffer.get(bArr, 0, i4);
        this.BsUTWEAMAI = i4;
    }

    public final void OooOo(int i, byte[] bArr) {
        Oooo0o(i);
        OoooOOO(bArr, 0, i);
    }

    public final int OooOo0() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void OooOo0O(byte b2) {
        if (this.BsUTWEAMAI == this.DxDJysLV5r) {
            OoooOO0();
        }
        int i = this.BsUTWEAMAI;
        this.BsUTWEAMAI = i + 1;
        this.eyd3OXAZgV[i] = b2;
    }

    public final void OooOo0o(int i, boolean z) {
        o000oOoO(11);
        OoooO0(i, 0);
        byte b2 = z ? (byte) 1 : 0;
        int i2 = this.BsUTWEAMAI;
        this.BsUTWEAMAI = i2 + 1;
        this.eyd3OXAZgV[i2] = b2;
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
        o000oOoO(14);
        OoooO0(i, 5);
        Oooo(i2);
    }

    public final void OooOoo(int i, long j) {
        o000oOoO(18);
        OoooO0(i, 1);
        OoooO00(j);
    }

    public final void OooOoo0(int i) {
        o000oOoO(4);
        Oooo(i);
    }

    public final void OooOooO(long j) {
        o000oOoO(8);
        OoooO00(j);
    }

    public final void OooOooo(int i, int i2) {
        o000oOoO(20);
        OoooO0(i, 0);
        if (i2 >= 0) {
            OoooO0O(i2);
        } else {
            OoooO((long) i2);
        }
    }

    public final void Oooo(int i) {
        int i2 = this.BsUTWEAMAI;
        int i3 = i2 + 1;
        this.BsUTWEAMAI = i3;
        byte[] bArr = this.eyd3OXAZgV;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.BsUTWEAMAI = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.BsUTWEAMAI = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.BsUTWEAMAI = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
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
        int i;
        try {
            int length = str.length() * 3;
            int OooOOOo = OooO0O0.OooOOOo(length);
            int i2 = OooOOOo + length;
            int i3 = this.DxDJysLV5r;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int BsUTWEAMAI2 = C0359OooOOo0.BsUTWEAMAI(str, bArr, 0, length);
                Oooo0o(BsUTWEAMAI2);
                OoooOOO(bArr, 0, BsUTWEAMAI2);
                return;
            }
            if (i2 > i3 - this.BsUTWEAMAI) {
                OoooOO0();
            }
            int OooOOOo2 = OooO0O0.OooOOOo(str.length());
            i = this.BsUTWEAMAI;
            byte[] bArr2 = this.eyd3OXAZgV;
            if (OooOOOo2 == OooOOOo) {
                int i4 = i + OooOOOo2;
                this.BsUTWEAMAI = i4;
                int BsUTWEAMAI3 = C0359OooOOo0.BsUTWEAMAI(str, bArr2, i4, i3 - i4);
                this.BsUTWEAMAI = i;
                OoooO0O((BsUTWEAMAI3 - i) - OooOOOo2);
                this.BsUTWEAMAI = BsUTWEAMAI3;
                return;
            }
            int R7N8DF4OVS = C0359OooOOo0.R7N8DF4OVS(str);
            OoooO0O(R7N8DF4OVS);
            this.BsUTWEAMAI = C0359OooOOo0.BsUTWEAMAI(str, bArr2, this.BsUTWEAMAI, R7N8DF4OVS);
        } catch (Utf8$UnpairedSurrogateException e) {
            this.BsUTWEAMAI = i;
            throw e;
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
        } catch (Utf8$UnpairedSurrogateException e3) {
            OooOOoo(str, e3);
        }
    }

    public final void Oooo0OO(int i, int i2) {
        Oooo0o((i << 3) | i2);
    }

    public final void Oooo0o(int i) {
        o000oOoO(5);
        OoooO0O(i);
    }

    public final void Oooo0o0(int i, int i2) {
        o000oOoO(20);
        OoooO0(i, 0);
        OoooO0O(i2);
    }

    public final void Oooo0oO(int i, long j) {
        o000oOoO(20);
        OoooO0(i, 0);
        OoooO(j);
    }

    public final void Oooo0oo(long j) {
        o000oOoO(10);
        OoooO(j);
    }

    public final void OoooO(long j) {
        boolean eyd3OXAZgV2 = OooO0O0.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.eyd3OXAZgV;
        if (eyd3OXAZgV2) {
            while ((j & -128) != 0) {
                int i = this.BsUTWEAMAI;
                this.BsUTWEAMAI = i + 1;
                C1745o00oO0O.OooOOOo(bArr, (long) i, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i2 = this.BsUTWEAMAI;
            this.BsUTWEAMAI = i2 + 1;
            C1745o00oO0O.OooOOOo(bArr, (long) i2, (byte) ((int) j));
            return;
        }
        while ((j & -128) != 0) {
            int i3 = this.BsUTWEAMAI;
            this.BsUTWEAMAI = i3 + 1;
            bArr[i3] = (byte) ((((int) j) | 128) & 255);
            j >>>= 7;
        }
        int i4 = this.BsUTWEAMAI;
        this.BsUTWEAMAI = i4 + 1;
        bArr[i4] = (byte) ((int) j);
    }

    public final void OoooO0(int i, int i2) {
        OoooO0O((i << 3) | i2);
    }

    public final void OoooO00(long j) {
        int i = this.BsUTWEAMAI;
        int i2 = i + 1;
        this.BsUTWEAMAI = i2;
        byte[] bArr = this.eyd3OXAZgV;
        bArr[i] = (byte) ((int) (j & 255));
        int i3 = i + 2;
        this.BsUTWEAMAI = i3;
        bArr[i2] = (byte) ((int) ((j >> 8) & 255));
        int i4 = i + 3;
        this.BsUTWEAMAI = i4;
        bArr[i3] = (byte) ((int) ((j >> 16) & 255));
        int i5 = i + 4;
        this.BsUTWEAMAI = i5;
        bArr[i4] = (byte) ((int) (255 & (j >> 24)));
        int i6 = i + 5;
        this.BsUTWEAMAI = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.BsUTWEAMAI = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.BsUTWEAMAI = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.BsUTWEAMAI = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void OoooO0O(int i) {
        boolean eyd3OXAZgV2 = OooO0O0.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.eyd3OXAZgV;
        if (eyd3OXAZgV2) {
            while ((i & -128) != 0) {
                int i2 = this.BsUTWEAMAI;
                this.BsUTWEAMAI = i2 + 1;
                C1745o00oO0O.OooOOOo(bArr, (long) i2, (byte) ((i | 128) & 255));
                i >>>= 7;
            }
            int i3 = this.BsUTWEAMAI;
            this.BsUTWEAMAI = i3 + 1;
            C1745o00oO0O.OooOOOo(bArr, (long) i3, (byte) i);
            return;
        }
        while ((i & -128) != 0) {
            int i4 = this.BsUTWEAMAI;
            this.BsUTWEAMAI = i4 + 1;
            bArr[i4] = (byte) ((i | 128) & 255);
            i >>>= 7;
        }
        int i5 = this.BsUTWEAMAI;
        this.BsUTWEAMAI = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public final void OoooOO0() {
        this.out.write(this.eyd3OXAZgV, 0, this.BsUTWEAMAI);
        this.BsUTWEAMAI = 0;
    }

    public final void OoooOOO(byte[] bArr, int i, int i2) {
        int i3 = this.BsUTWEAMAI;
        int i4 = this.DxDJysLV5r;
        int i5 = i4 - i3;
        byte[] bArr2 = this.eyd3OXAZgV;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.BsUTWEAMAI += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.BsUTWEAMAI = i4;
        OoooOO0();
        if (i7 <= i4) {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.BsUTWEAMAI = i7;
            return;
        }
        this.out.write(bArr, i6, i7);
    }

    public final void Wja3o2vx62(byte[] bArr, int i, int i2) {
        OoooOOO(bArr, i, i2);
    }

    public final void o000oOoO(int i) {
        if (this.DxDJysLV5r - this.BsUTWEAMAI < i) {
            OoooOO0();
        }
    }
}
