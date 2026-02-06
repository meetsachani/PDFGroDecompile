package oOOO0O0O.oO0OOO0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM {
    @NotNull
    private OooO00o downCoordinate;
    @NotNull
    private OooO00o upCoordinate;

    public SJowARcXwM(@NotNull OooO00o oooO00o, @NotNull OooO00o oooO00o2) {
        C8255OooO0o0.OooOOO0(oooO00o, "downCoordinate");
        C8255OooO0o0.OooOOO0(oooO00o2, "upCoordinate");
        this.downCoordinate = oooO00o;
        this.upCoordinate = oooO00o2;
    }

    public static /* synthetic */ SJowARcXwM copy$default(SJowARcXwM sJowARcXwM, OooO00o oooO00o, OooO00o oooO00o2, int i, Object obj) {
        if ((i & 1) != 0) {
            oooO00o = sJowARcXwM.downCoordinate;
        }
        if ((i & 2) != 0) {
            oooO00o2 = sJowARcXwM.upCoordinate;
        }
        return sJowARcXwM.copy(oooO00o, oooO00o2);
    }

    @NotNull
    public final OooO00o component1() {
        return this.downCoordinate;
    }

    @NotNull
    public final OooO00o component2() {
        return this.upCoordinate;
    }

    @NotNull
    public final SJowARcXwM copy(@NotNull OooO00o oooO00o, @NotNull OooO00o oooO00o2) {
        C8255OooO0o0.OooOOO0(oooO00o, "downCoordinate");
        C8255OooO0o0.OooOOO0(oooO00o2, "upCoordinate");
        return new SJowARcXwM(oooO00o, oooO00o2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJowARcXwM)) {
            return false;
        }
        SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
        return C8255OooO0o0.OooO0o(this.downCoordinate, sJowARcXwM.downCoordinate) && C8255OooO0o0.OooO0o(this.upCoordinate, sJowARcXwM.upCoordinate);
    }

    @NotNull
    public final OooO00o getDownCoordinate() {
        return this.downCoordinate;
    }

    @NotNull
    public final OooO00o getUpCoordinate() {
        return this.upCoordinate;
    }

    public int hashCode() {
        return this.upCoordinate.hashCode() + (this.downCoordinate.hashCode() * 31);
    }

    public final boolean ready() {
        return (this.downCoordinate.getX() == Integer.MIN_VALUE || this.downCoordinate.getY() == Integer.MIN_VALUE || this.upCoordinate.getX() == Integer.MIN_VALUE || this.upCoordinate.getY() == Integer.MIN_VALUE) ? false : true;
    }

    public final void setDownCoordinate(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "<set-?>");
        this.downCoordinate = oooO00o;
    }

    public final void setUpCoordinate(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "<set-?>");
        this.upCoordinate = oooO00o;
    }

    @NotNull
    public String toString() {
        return "ClickCoordinate(downCoordinate=" + this.downCoordinate + ", upCoordinate=" + this.upCoordinate + ')';
    }
}
