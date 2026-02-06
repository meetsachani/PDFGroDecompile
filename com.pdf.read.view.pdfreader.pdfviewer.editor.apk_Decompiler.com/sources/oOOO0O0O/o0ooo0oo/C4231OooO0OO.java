package oOOO0O0O.o0OOo0Oo;

import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooO0OO  reason: case insensitive filesystem */
public final class C4231OooO0OO {
    public static final C4231OooO0OO BsUTWEAMAI = new C4231OooO0OO(-1, -1, -1);
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C4231OooO0OO(int i, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = C4650Oooo0o0.OooOOo(i3) ? C4650Oooo0o0.OooOO0(i3, i2) : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4231OooO0OO)) {
            return false;
        }
        C4231OooO0OO oooO0OO = (C4231OooO0OO) obj;
        return this.HISPj7KHQ7 == oooO0OO.HISPj7KHQ7 && this.Wja3o2vx62 == oooO0OO.Wja3o2vx62 && this.eyd3OXAZgV == oooO0OO.eyd3OXAZgV;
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
