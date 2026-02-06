package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.Wja3o2vx62;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public abstract class SJowARcXwM {
    private boolean disposed;
    private int id;
    private Wja3o2vx62 invalid;
    /* access modifiers changed from: private */
    public int pinningTrackingHandle;

    public SJowARcXwM(int i, Wja3o2vx62 wja3o2vx62) {
        this.invalid = wja3o2vx62;
        this.id = i;
        this.pinningTrackingHandle = i != 0 ? eyd3OXAZgV.OooOoOO(i, cWbN6pumKk()) : -1;
    }

    public static void OooOO0(SJowARcXwM sJowARcXwM) {
        eyd3OXAZgV.threadSnapshot.Wja3o2vx62(sJowARcXwM);
    }

    public final boolean BsUTWEAMAI() {
        return this.disposed;
    }

    public void DxDJysLV5r() {
        this.disposed = true;
        synchronized (eyd3OXAZgV.OooOOO()) {
            OooO0oo();
            Unit unit = Unit.INSTANCE;
        }
    }

    public void OooO() {
        OooO0oo();
    }

    public int OooO00o() {
        return 0;
    }

    public abstract Function1 OooO0O0();

    public final SJowARcXwM OooO0OO() {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7();
        eyd3OXAZgV.threadSnapshot.Wja3o2vx62(this);
        return sJowARcXwM;
    }

    public abstract void OooO0Oo();

    public abstract void OooO0o();

    public abstract void OooO0o0();

    public abstract void OooO0oO(C1073OooOOo oooOOo);

    public final void OooO0oo() {
        int i = this.pinningTrackingHandle;
        if (i >= 0) {
            eyd3OXAZgV.OooOoO0(i);
            this.pinningTrackingHandle = -1;
        }
    }

    public final void OooOO0O() {
        this.disposed = true;
    }

    public void OooOO0o(int i) {
        this.id = i;
    }

    public void OooOOO(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public void OooOOO0(Wja3o2vx62 wja3o2vx62) {
        this.invalid = wja3o2vx62;
    }

    public abstract SJowARcXwM OooOOOO(Function1 function1);

    public final int OooOOOo() {
        int i = this.pinningTrackingHandle;
        this.pinningTrackingHandle = -1;
        return i;
    }

    public final void OooOOo0() {
        if (!(!this.disposed)) {
            oOOO0O0O.o00O0O.SJowARcXwM.Oooo00O("Cannot use a disposed snapshot");
            throw null;
        }
    }

    public abstract boolean OyIbF7L6XB();

    public int R7N8DF4OVS() {
        return this.id;
    }

    public abstract Function1 SJowARcXwM();

    public final void Wja3o2vx62() {
        synchronized (eyd3OXAZgV.OooOOO()) {
            eyd3OXAZgV();
            OooO();
            Unit unit = Unit.INSTANCE;
        }
    }

    public Wja3o2vx62 cWbN6pumKk() {
        return this.invalid;
    }

    public void eyd3OXAZgV() {
        eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO00o(R7N8DF4OVS());
    }
}
