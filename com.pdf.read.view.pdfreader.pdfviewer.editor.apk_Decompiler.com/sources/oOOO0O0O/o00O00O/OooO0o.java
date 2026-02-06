package oOOO0O0O.o00O00O;

import oOOO0O0O.o00O000.OooO;
import oOOO0O0O.o00O000.OooOO0;

public final class OooO0o {
    public final Object HISPj7KHQ7;
    private OooO flagsBuilder = new OooO();
    private boolean needsIterationFinishedEvent;
    private boolean released;

    public OooO0o(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final void HISPj7KHQ7(int i, C1908OooO0Oo oooO0Oo) {
        if (!this.released) {
            if (i != -1) {
                this.flagsBuilder.HISPj7KHQ7(i);
            }
            this.needsIterationFinishedEvent = true;
            oooO0Oo.invoke(this.HISPj7KHQ7);
        }
    }

    public final void Wja3o2vx62(C1909OooO0o0 oooO0o0) {
        if (!this.released && this.needsIterationFinishedEvent) {
            OooOO0 Wja3o2vx62 = this.flagsBuilder.Wja3o2vx62();
            this.flagsBuilder = new OooO();
            this.needsIterationFinishedEvent = false;
            oooO0o0.BsUTWEAMAI(this.HISPj7KHQ7, Wja3o2vx62);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO0o.class != obj.getClass()) {
            return false;
        }
        return this.HISPj7KHQ7.equals(((OooO0o) obj).HISPj7KHQ7);
    }

    public final void eyd3OXAZgV(C1909OooO0o0 oooO0o0) {
        this.released = true;
        if (this.needsIterationFinishedEvent) {
            this.needsIterationFinishedEvent = false;
            oooO0o0.BsUTWEAMAI(this.HISPj7KHQ7, this.flagsBuilder.Wja3o2vx62());
        }
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode();
    }
}
