package oOOO0O0O.o00Oo0;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB {
    private final ResolvedTextDirection direction;
    private final int offset;
    private final long selectableId;

    public OyIbF7L6XB(ResolvedTextDirection resolvedTextDirection, int i, long j) {
        C8255OooO0o0.OooOOO0(resolvedTextDirection, "direction");
        this.direction = resolvedTextDirection;
        this.offset = i;
        this.selectableId = j;
    }

    public final ResolvedTextDirection HISPj7KHQ7() {
        return this.direction;
    }

    public final int Wja3o2vx62() {
        return this.offset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return this.direction == oyIbF7L6XB.direction && this.offset == oyIbF7L6XB.offset && this.selectableId == oyIbF7L6XB.selectableId;
    }

    public final long eyd3OXAZgV() {
        return this.selectableId;
    }

    public final int hashCode() {
        return Long.hashCode(this.selectableId) + C0810OooO0o.Wja3o2vx62(this.offset, this.direction.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.direction);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", selectableId=");
        return C0810OooO0o.OooO(sb, this.selectableId, ')');
    }
}
