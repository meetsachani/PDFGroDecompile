package oOOO0O0O.o0000o0O;

import androidx.compose.ui.text.platform.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB {
    private final int endIndex;
    private final OooO00o intrinsics;
    private final int startIndex;

    public OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, int i, int i2) {
        this.intrinsics = wja3o2vx62;
        this.startIndex = i;
        this.endIndex = i2;
    }

    public final int HISPj7KHQ7() {
        return this.endIndex;
    }

    public final OooO00o Wja3o2vx62() {
        return this.intrinsics;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.intrinsics, oyIbF7L6XB.intrinsics) && this.startIndex == oyIbF7L6XB.startIndex && this.endIndex == oyIbF7L6XB.endIndex;
    }

    public final int eyd3OXAZgV() {
        return this.startIndex;
    }

    public final int hashCode() {
        return Integer.hashCode(this.endIndex) + C0810OooO0o.Wja3o2vx62(this.startIndex, this.intrinsics.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.intrinsics);
        sb.append(", startIndex=");
        sb.append(this.startIndex);
        sb.append(", endIndex=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.endIndex, ')');
    }
}
