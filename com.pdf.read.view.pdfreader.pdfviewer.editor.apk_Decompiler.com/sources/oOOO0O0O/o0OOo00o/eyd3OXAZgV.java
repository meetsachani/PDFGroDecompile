package oOOO0O0O.o0OOo00O;

import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOoOo.OooO00o;
import oOOO0O0O.o0OOOoOo.OooOO0;

public final class eyd3OXAZgV {
    private final OooOO0 event;
    private final long id;
    private final C4099OooOOOo transportContext;

    public eyd3OXAZgV(long j, C4099OooOOOo oooOOOo, OooO00o oooO00o) {
        this.id = j;
        if (oooOOOo != null) {
            this.transportContext = oooOOOo;
            this.event = oooO00o;
            return;
        }
        throw new NullPointerException("Null transportContext");
    }

    public final OooOO0 HISPj7KHQ7() {
        return this.event;
    }

    public final long Wja3o2vx62() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.id == eyd3oxazgv.id && this.transportContext.equals(eyd3oxazgv.transportContext) && this.event.equals(eyd3oxazgv.event);
    }

    public final C4099OooOOOo eyd3OXAZgV() {
        return this.transportContext;
    }

    public final int hashCode() {
        long j = this.id;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.transportContext.hashCode()) * 1000003) ^ this.event.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.id + ", transportContext=" + this.transportContext + ", event=" + this.event + "}";
    }
}
