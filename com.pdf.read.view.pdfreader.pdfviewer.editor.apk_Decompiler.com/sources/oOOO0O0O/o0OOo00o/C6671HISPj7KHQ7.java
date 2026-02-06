package oOOO0O0O.o0ooO00o;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.o0ooO00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6671HISPj7KHQ7 implements C6675OooO0Oo {
    private byte[] array;

    public C6671HISPj7KHQ7(byte[] bArr) {
        bArr.getClass();
        this.array = bArr;
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.array;
        if (bArr2 == null) {
            throw new IllegalStateException("Already closed");
        } else if (j >= ((long) bArr2.length)) {
            return -1;
        } else {
            if (((long) i2) + j > ((long) bArr2.length)) {
                i2 = (int) (((long) bArr2.length) - j);
            }
            System.arraycopy(bArr2, (int) j, bArr, i, i2);
            return i2;
        }
    }

    public final int Wja3o2vx62(long j) {
        byte[] bArr = this.array;
        if (j >= ((long) bArr.length)) {
            return -1;
        }
        return bArr[(int) j] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void close() {
        this.array = null;
    }

    public final long length() {
        return (long) this.array.length;
    }
}
