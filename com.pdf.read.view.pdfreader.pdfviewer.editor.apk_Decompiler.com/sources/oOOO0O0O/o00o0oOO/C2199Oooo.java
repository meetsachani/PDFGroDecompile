package oOOO0O0O.o00O0OoO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o00O0OoO.Oooo  reason: case insensitive filesystem */
public final class C2199Oooo {
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final byte[] Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C2199Oooo(int i, byte[] bArr, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = bArr;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2199Oooo.class != obj.getClass()) {
            return false;
        }
        C2199Oooo oooo = (C2199Oooo) obj;
        return this.HISPj7KHQ7 == oooo.HISPj7KHQ7 && this.eyd3OXAZgV == oooo.eyd3OXAZgV && this.DxDJysLV5r == oooo.DxDJysLV5r && Arrays.equals(this.Wja3o2vx62, oooo.Wja3o2vx62);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.Wja3o2vx62) + (this.HISPj7KHQ7 * 31)) * 31) + this.eyd3OXAZgV) * 31) + this.DxDJysLV5r;
    }
}
