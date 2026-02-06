package oOOO0O0O.o00OoO;

import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o00OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2377HISPj7KHQ7 {
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public Object eyd3OXAZgV;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2377HISPj7KHQ7)) {
            return false;
        }
        C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) obj;
        int i = this.HISPj7KHQ7;
        if (i != hISPj7KHQ7.HISPj7KHQ7) {
            return false;
        }
        if (i == 8 && Math.abs(this.DxDJysLV5r - this.Wja3o2vx62) == 1 && this.DxDJysLV5r == hISPj7KHQ7.Wja3o2vx62 && this.Wja3o2vx62 == hISPj7KHQ7.DxDJysLV5r) {
            return true;
        }
        if (this.DxDJysLV5r != hISPj7KHQ7.DxDJysLV5r || this.Wja3o2vx62 != hISPj7KHQ7.Wja3o2vx62) {
            return false;
        }
        Object obj2 = this.eyd3OXAZgV;
        if (obj2 != null) {
            if (!obj2.equals(hISPj7KHQ7.eyd3OXAZgV)) {
                return false;
            }
        } else if (hISPj7KHQ7.eyd3OXAZgV != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.HISPj7KHQ7 * 31) + this.Wja3o2vx62) * 31) + this.DxDJysLV5r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(d9.i.d);
        int i = this.HISPj7KHQ7;
        sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.Wja3o2vx62);
        sb.append("c:");
        sb.append(this.DxDJysLV5r);
        sb.append(",p:");
        return C0810OooO0o.OooOO0(sb, this.eyd3OXAZgV, d9.i.e);
    }
}
