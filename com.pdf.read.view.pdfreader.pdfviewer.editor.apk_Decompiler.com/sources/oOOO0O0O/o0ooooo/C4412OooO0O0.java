package oOOO0O0O.o0OOoOo;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0O0  reason: case insensitive filesystem */
public final class C4412OooO0O0 {
    private static final byte[] START_CODE = {0, 0, 1};
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public byte[] eyd3OXAZgV;
    private boolean isFilling;

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2) {
        if (this.isFilling) {
            int i3 = i2 - i;
            byte[] bArr2 = this.eyd3OXAZgV;
            int length = bArr2.length;
            int i4 = this.HISPj7KHQ7;
            if (length < i4 + i3) {
                this.eyd3OXAZgV = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.eyd3OXAZgV, this.HISPj7KHQ7, i3);
            this.HISPj7KHQ7 += i3;
        }
    }

    public final boolean Wja3o2vx62(int i, int i2) {
        if (this.isFilling) {
            int i3 = this.HISPj7KHQ7 - i2;
            this.HISPj7KHQ7 = i3;
            if (this.Wja3o2vx62 == 0 && i == 181) {
                this.Wja3o2vx62 = i3;
            } else {
                this.isFilling = false;
                return true;
            }
        } else if (i == 179) {
            this.isFilling = true;
        }
        byte[] bArr = START_CODE;
        HISPj7KHQ7(bArr, 0, bArr.length);
        return false;
    }

    public final void eyd3OXAZgV() {
        this.isFilling = false;
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = 0;
    }
}
