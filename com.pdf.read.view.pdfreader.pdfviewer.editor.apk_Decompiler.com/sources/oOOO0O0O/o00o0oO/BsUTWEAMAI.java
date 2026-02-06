package oOOO0O0O.o00O0oO;

import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2193OooOoO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class BsUTWEAMAI extends C2193OooOoO0 {
    private final long startOffset;

    public BsUTWEAMAI(C2187OooOOo0 oooOOo0, long j) {
        super(oooOOo0);
        C8253OooO0Oo.OooO0oo(oooOOo0.getPosition() >= j);
        this.startOffset = j;
    }

    public final long getLength() {
        return super.getLength() - this.startOffset;
    }

    public final long getPeekPosition() {
        return super.getPeekPosition() - this.startOffset;
    }

    public final long getPosition() {
        return super.getPosition() - this.startOffset;
    }
}
