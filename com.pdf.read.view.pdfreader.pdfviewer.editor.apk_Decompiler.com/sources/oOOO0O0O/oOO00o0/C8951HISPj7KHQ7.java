package oOOO0O0O.oOO00o0;

import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;
import org.bouncycastle.crypto.CryptoServicePurpose;

/* renamed from: oOOO0O0O.oOO00o0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8951HISPj7KHQ7 implements C8940OooO0O0, C9193R7N8DF4OVS {
    private static final int BYTE_LENGTH = 64;
    public final CryptoServicePurpose HISPj7KHQ7;
    private long byteCount;
    private final byte[] xBuf = new byte[4];
    private int xBufOff;

    public C8951HISPj7KHQ7(C8951HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7;
        SJowARcXwM(hISPj7KHQ7);
    }

    public abstract void OooO00o();

    public abstract void OooO0O0(long j);

    public abstract void OooO0OO(int i, byte[] bArr);

    public final void OyIbF7L6XB() {
        long j = this.byteCount << 3;
        byte b2 = Byte.MIN_VALUE;
        while (true) {
            Wja3o2vx62(b2);
            if (this.xBufOff != 0) {
                b2 = 0;
            } else {
                OooO0O0(j);
                OooO00o();
                return;
            }
        }
    }

    public final void SJowARcXwM(C8951HISPj7KHQ7 hISPj7KHQ7) {
        byte[] bArr = hISPj7KHQ7.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = hISPj7KHQ7.xBufOff;
        this.byteCount = hISPj7KHQ7.byteCount;
    }

    public final void Wja3o2vx62(byte b2) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        bArr[i] = b2;
        if (i2 == bArr.length) {
            OooO0OO(0, bArr);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    public final void cWbN6pumKk(int i, int i2, byte[] bArr) {
        int i3 = 0;
        int max = Math.max(0, i2);
        if (this.xBufOff != 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= max) {
                    i3 = i4;
                    break;
                }
                byte[] bArr2 = this.xBuf;
                int i5 = this.xBufOff;
                int i6 = i5 + 1;
                this.xBufOff = i6;
                int i7 = i4 + 1;
                bArr2[i5] = bArr[i4 + i];
                if (i6 == 4) {
                    OooO0OO(0, bArr2);
                    this.xBufOff = 0;
                    i3 = i7;
                    break;
                }
                i4 = i7;
            }
        }
        int i8 = max - 3;
        while (i3 < i8) {
            OooO0OO(i + i3, bArr);
            i3 += 4;
        }
        while (i3 < max) {
            byte[] bArr3 = this.xBuf;
            int i9 = this.xBufOff;
            this.xBufOff = i9 + 1;
            bArr3[i9] = bArr[i3 + i];
            i3++;
        }
        this.byteCount += (long) max;
    }

    public void reset() {
        this.byteCount = 0;
        this.xBufOff = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i < bArr.length) {
                bArr[i] = 0;
                i++;
            } else {
                return;
            }
        }
    }

    public C8951HISPj7KHQ7(CryptoServicePurpose cryptoServicePurpose) {
        this.HISPj7KHQ7 = cryptoServicePurpose;
        this.xBufOff = 0;
    }
}
