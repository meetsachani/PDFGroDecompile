package oOOO0O0O.o00oOO;

import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3086Wja3o2vx62 extends C8779OooOO0o {
    private Exception exception;

    public final Exception Wja3o2vx62() {
        return this.exception;
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        try {
            return super.read(oyIbF7L6XB, j);
        } catch (Exception e) {
            this.exception = e;
            throw e;
        }
    }
}
