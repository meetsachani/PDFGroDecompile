package oOOO0O0O.ooo0o;

import java.nio.ByteBuffer;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.C7734OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOO0 implements C7734OooO0oO {
    public static final OooOO0 Wja3o2vx62 = new Object();

    public final Object OooO(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be negative: ").toString());
        } else if (i <= 4088) {
            return Boolean.FALSE;
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be larger than max buffer size of 4088: ").toString());
        }
    }

    public final void OooOOoo(int i) {
        if (i > 0) {
            throw new IllegalStateException(OooOOO0.SJowARcXwM("Unable to mark ", i, " bytes consumed for already terminated channel"));
        }
    }

    public final ByteBuffer eyd3OXAZgV(int i, int i2) {
        return null;
    }
}
