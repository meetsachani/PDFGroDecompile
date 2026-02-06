package oOOO0O0O.o0ooO0OO;

import oOOO0O0O.o0ooO0o0.C6785HISPj7KHQ7;
import oOOO0O0O.o0ooO0o0.C6787eyd3OXAZgV;

public final class o0000O0 {
    private static final int AES_128 = 4;
    private static final int AES_256 = 5;
    public final C6787eyd3OXAZgV HISPj7KHQ7;
    public C6785HISPj7KHQ7 Wja3o2vx62;
    private boolean aes;
    private boolean initiated;
    private byte[] iv = new byte[16];
    private int ivptr;
    private byte[] key;

    public o0000O0(byte[] bArr, int i, int i2) {
        boolean z = i2 == 4 || i2 == 5;
        this.aes = z;
        if (z) {
            byte[] bArr2 = new byte[i];
            this.key = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, i);
            return;
        }
        C6787eyd3OXAZgV eyd3oxazgv = new C6787eyd3OXAZgV();
        this.HISPj7KHQ7 = eyd3oxazgv;
        eyd3oxazgv.Wja3o2vx62(i, bArr);
    }

    public final byte[] HISPj7KHQ7() {
        C6785HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
        if (hISPj7KHQ7 == null || !this.aes) {
            return null;
        }
        return hISPj7KHQ7.HISPj7KHQ7();
    }

    public final byte[] Wja3o2vx62(int i, byte[] bArr) {
        if (!this.aes) {
            byte[] bArr2 = new byte[i];
            this.HISPj7KHQ7.HISPj7KHQ7(bArr, 0, i, bArr2);
            return bArr2;
        } else if (this.initiated) {
            return this.Wja3o2vx62.Wja3o2vx62(0, i, bArr);
        } else {
            int min = Math.min(this.iv.length - this.ivptr, i);
            System.arraycopy(bArr, 0, this.iv, this.ivptr, min);
            int i2 = i - min;
            int i3 = this.ivptr + min;
            this.ivptr = i3;
            byte[] bArr3 = this.iv;
            if (i3 != bArr3.length) {
                return null;
            }
            C6785HISPj7KHQ7 hISPj7KHQ7 = new C6785HISPj7KHQ7(false, this.key, bArr3);
            this.Wja3o2vx62 = hISPj7KHQ7;
            this.initiated = true;
            if (i2 > 0) {
                return hISPj7KHQ7.Wja3o2vx62(min, i2, bArr);
            }
            return null;
        }
    }
}
