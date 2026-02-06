package oOOO0O0O.o00Oo0;

import oOOO0O0O.o00000Oo.OooOO0O;

public final class OooOOOO {
    private final long backgroundColor;
    private final long handleColor;

    public OooOOOO(long j, long j2) {
        this.handleColor = j;
        this.backgroundColor = j2;
    }

    public final long HISPj7KHQ7() {
        return this.backgroundColor;
    }

    public final long Wja3o2vx62() {
        return this.handleColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOOOO)) {
            return false;
        }
        OooOOOO oooOOOO = (OooOOOO) obj;
        return OooOO0O.OooO00o(this.handleColor, oooOOOO.handleColor) && OooOO0O.OooO00o(this.backgroundColor, oooOOOO.backgroundColor);
    }

    public final int hashCode() {
        long j = this.handleColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.backgroundColor) + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        return "SelectionColors(selectionHandleColor=" + OooOO0O.OooO0oO(this.handleColor) + ", selectionBackgroundColor=" + OooOO0O.OooO0oO(this.backgroundColor) + ')';
    }
}
