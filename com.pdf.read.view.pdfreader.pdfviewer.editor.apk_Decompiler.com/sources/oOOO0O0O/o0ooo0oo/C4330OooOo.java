package oOOO0O0O.o0OOo0oO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOo  reason: case insensitive filesystem */
public final class C4330OooOo {
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final byte[] Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C4330OooOo(int i, byte[] bArr, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = bArr;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4330OooOo.class != obj.getClass()) {
            return false;
        }
        C4330OooOo oooOo = (C4330OooOo) obj;
        return this.HISPj7KHQ7 == oooOo.HISPj7KHQ7 && this.eyd3OXAZgV == oooOo.eyd3OXAZgV && this.DxDJysLV5r == oooOo.DxDJysLV5r && Arrays.equals(this.Wja3o2vx62, oooOo.Wja3o2vx62);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.Wja3o2vx62) + (this.HISPj7KHQ7 * 31)) * 31) + this.eyd3OXAZgV) * 31) + this.DxDJysLV5r;
    }
}
