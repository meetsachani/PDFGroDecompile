package oOOO0O0O.o0O000oo;

import oOOO0O0O.o0ooO.HISPj7KHQ7;
import oOOO0O0O.o0ooO.eyd3OXAZgV;

public abstract class OooO0o implements Cloneable {
    private eyd3OXAZgV transitionFactory = HISPj7KHQ7.HISPj7KHQ7();

    /* renamed from: HISPj7KHQ7 */
    public final OooO0o clone() {
        try {
            return (OooO0o) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final eyd3OXAZgV Wja3o2vx62() {
        return this.transitionFactory;
    }

    public boolean equals(Object obj) {
        if (obj instanceof OooO0o) {
            return oOOO0O0O.o0O0OO0O.OooO0o.Wja3o2vx62(this.transitionFactory, ((OooO0o) obj).transitionFactory);
        }
        return false;
    }

    public int hashCode() {
        eyd3OXAZgV eyd3oxazgv = this.transitionFactory;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.hashCode();
        }
        return 0;
    }
}
