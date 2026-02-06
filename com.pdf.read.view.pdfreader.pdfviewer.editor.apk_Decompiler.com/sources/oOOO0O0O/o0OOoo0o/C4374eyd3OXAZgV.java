package oOOO0O0O.o0OOoO0o;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4325OooOOOO;

/* renamed from: oOOO0O0O.o0OOoO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4374eyd3OXAZgV extends C4325OooOOOO {
    private final long startOffset;

    public C4374eyd3OXAZgV(C4318OooO0oO oooO0oO, long j) {
        super(oooO0oO);
        C3607eyd3OXAZgV.OooO00o(oooO0oO.getPosition() >= j);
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
