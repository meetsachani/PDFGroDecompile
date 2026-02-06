package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooO0OO  reason: case insensitive filesystem */
public final class C6697OooO0OO extends C6699OooO0o {
    public final int eyd3OXAZgV;

    public C6697OooO0OO(int i) {
        this.eyd3OXAZgV = i;
    }

    public final void HISPj7KHQ7(byte[] bArr) {
        int i = 0;
        int i2 = this.eyd3OXAZgV;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        bArr[this.HISPj7KHQ7] = (byte) ((this.Wja3o2vx62 >>> 24) & 255);
                        i = 1;
                    } else {
                        return;
                    }
                }
                bArr[this.HISPj7KHQ7 + i] = (byte) ((this.Wja3o2vx62 >>> 16) & 255);
                i++;
            }
            bArr[this.HISPj7KHQ7 + i] = (byte) ((this.Wja3o2vx62 >>> 8) & 255);
            i++;
        }
        bArr[this.HISPj7KHQ7 + i] = (byte) (this.Wja3o2vx62 & 255);
    }

    public final void Wja3o2vx62(int[] iArr) {
        int i = iArr[0];
        this.HISPj7KHQ7 = i;
        iArr[0] = i + this.eyd3OXAZgV;
    }

    public C6697OooO0OO(int i, int i2) {
        this.eyd3OXAZgV = i;
        this.Wja3o2vx62 = i2;
    }
}
