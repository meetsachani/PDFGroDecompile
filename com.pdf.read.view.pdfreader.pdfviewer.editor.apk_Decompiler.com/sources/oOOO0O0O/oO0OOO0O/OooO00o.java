package oOOO0O0O.oO0OOO0O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO00o {
    private final int x;
    private final int y;

    public OooO00o(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public static /* synthetic */ OooO00o copy$default(OooO00o oooO00o, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = oooO00o.x;
        }
        if ((i3 & 2) != 0) {
            i2 = oooO00o.y;
        }
        return oooO00o.copy(i, i2);
    }

    public final int component1() {
        return this.x;
    }

    public final int component2() {
        return this.y;
    }

    @NotNull
    public final OooO00o copy(int i, int i2) {
        return new OooO00o(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return this.x == oooO00o.x && this.y == oooO00o.y;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public int hashCode() {
        return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Coordinate(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.y, ')');
    }
}
