package oOOO0O0O.oO0oOoO0;

import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.TimeoutCancellationException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class oo0o0Oo extends C8567OooOOO0 implements Runnable {
    public final long o0000OOO;

    public oo0o0Oo(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv, eyd3oxazgv.getContext());
        this.o0000OOO = j;
    }

    public final String OoooOo0() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.OoooOo0());
        sb.append("(timeMillis=");
        return C0810OooO0o.OooO(sb, this.o0000OOO, ')');
    }

    public final void run() {
        HISPj7KHQ7.BsUTWEAMAI(getContext());
        OooOOo(new TimeoutCancellationException("Timed out waiting for " + this.o0000OOO + " ms", this));
    }
}
