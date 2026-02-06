package oOOO0O0O.oOOOOo0o;

import java.io.IOException;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

public final class OooOO0O extends C8779OooOO0o {
    public final /* synthetic */ C9268OooOO0o o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0O(C9268OooOO0o oooOO0o, C8770OooO0O0 oooO0O0) {
        super(oooO0O0);
        this.o0000OO0 = oooOO0o;
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        try {
            return super.read(oyIbF7L6XB, j);
        } catch (IOException e) {
            this.o0000OO0.o0000OO0 = e;
            throw e;
        }
    }
}
