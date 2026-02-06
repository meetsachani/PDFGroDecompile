package oOOO0O0O.o00O000o;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 {
    public static final Wja3o2vx62 BsUTWEAMAI = new Wja3o2vx62(-1, -1, -1);
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public Wja3o2vx62(int i, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = C1919OooOo0o.OooOOoo(i3) ? C1919OooOo0o.OooOOO0(i3, i2) : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return this.HISPj7KHQ7 == wja3o2vx62.HISPj7KHQ7 && this.Wja3o2vx62 == wja3o2vx62.Wja3o2vx62 && this.eyd3OXAZgV == wja3o2vx62.eyd3OXAZgV;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.HISPj7KHQ7), Integer.valueOf(this.Wja3o2vx62), Integer.valueOf(this.eyd3OXAZgV)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", channelCount=");
        sb.append(this.Wja3o2vx62);
        sb.append(", encoding=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.eyd3OXAZgV, ']');
    }
}
