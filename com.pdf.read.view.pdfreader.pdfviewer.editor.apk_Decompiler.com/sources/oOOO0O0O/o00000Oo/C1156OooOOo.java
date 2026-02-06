package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOOo  reason: case insensitive filesystem */
public final class C1156OooOOo {
    private int endPosition = 0;
    private boolean endWithNegativeOrDot = false;

    public final void DxDJysLV5r(boolean z) {
        this.endWithNegativeOrDot = z;
    }

    public final int HISPj7KHQ7() {
        return this.endPosition;
    }

    public final boolean Wja3o2vx62() {
        return this.endWithNegativeOrDot;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1156OooOOo)) {
            return false;
        }
        C1156OooOOo oooOOo = (C1156OooOOo) obj;
        return this.endPosition == oooOOo.endPosition && this.endWithNegativeOrDot == oooOOo.endWithNegativeOrDot;
    }

    public final void eyd3OXAZgV(int i) {
        this.endPosition = i;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.endPosition) * 31;
        boolean z = this.endWithNegativeOrDot;
        if (z) {
            z = true;
        }
        return hashCode + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExtractFloatResult(endPosition=");
        sb.append(this.endPosition);
        sb.append(", endWithNegativeOrDot=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.endWithNegativeOrDot, ')');
    }
}
