package oOOO0O0O.o0OOOoO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoO.OooOo0  reason: case insensitive filesystem */
public final class C4074OooOo0 extends Oooo000 {
    private final long nextRequestWaitMillis;

    public C4074OooOo0(long j) {
        this.nextRequestWaitMillis = j;
    }

    public final long Wja3o2vx62() {
        return this.nextRequestWaitMillis;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Oooo000) {
            return this.nextRequestWaitMillis == ((C4074OooOo0) ((Oooo000) obj)).nextRequestWaitMillis;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.nextRequestWaitMillis;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0o(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.nextRequestWaitMillis, "}");
    }
}
