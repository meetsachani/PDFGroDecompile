package oOOO0O0O.oO0o000O;

import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public abstract class OooO00o implements OooO0OO {
    public abstract void HISPj7KHQ7(C8081OooO0Oo oooO0Oo);

    public final void subscribe(C8081OooO0Oo oooO0Oo) {
        Objects.requireNonNull(oooO0Oo, "observer is null");
        try {
            HISPj7KHQ7(oooO0Oo);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            C8252OooO0OO.OooOo00(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
