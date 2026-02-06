package oOOO0O0O.o0Oo0Oo;

public final class OooOOO0 {
    public final Object HISPj7KHQ7;
    private C4627OooO0Oo flagsBuilder = new C4627OooO0Oo();
    private boolean needsIterationFinishedEvent;
    private boolean released;

    public OooOOO0(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final void HISPj7KHQ7(int i, OooOO0O oooOO0O) {
        if (!this.released) {
            if (i != -1) {
                this.flagsBuilder.HISPj7KHQ7(i);
            }
            this.needsIterationFinishedEvent = true;
            oooOO0O.invoke(this.HISPj7KHQ7);
        }
    }

    public final void Wja3o2vx62(C4631OooOO0o oooOO0o) {
        if (!this.released && this.needsIterationFinishedEvent) {
            C4628OooO0o0 Wja3o2vx62 = this.flagsBuilder.Wja3o2vx62();
            this.flagsBuilder = new C4627OooO0Oo();
            this.needsIterationFinishedEvent = false;
            oooOO0o.R7N8DF4OVS(this.HISPj7KHQ7, Wja3o2vx62);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooOOO0.class != obj.getClass()) {
            return false;
        }
        return this.HISPj7KHQ7.equals(((OooOOO0) obj).HISPj7KHQ7);
    }

    public final void eyd3OXAZgV(C4631OooOO0o oooOO0o) {
        this.released = true;
        if (this.needsIterationFinishedEvent) {
            this.needsIterationFinishedEvent = false;
            oooOO0o.R7N8DF4OVS(this.HISPj7KHQ7, this.flagsBuilder.Wja3o2vx62());
        }
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode();
    }
}
