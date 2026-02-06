package oOOO0O0O.oO0O000;

import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO0O000.OooO0o0  reason: case insensitive filesystem */
public final class C7667OooO0o0 {
    private volatile C7666OooO0Oo activeCallCounter = new C7666OooO0Oo();
    private OooO config;
    private int ejectionTimeMultiplier;
    /* access modifiers changed from: private */
    public Long ejectionTimeNanos;
    private C7666OooO0Oo inactiveCallCounter = new C7666OooO0Oo();
    private final Set<OooOOOO> subchannels = new HashSet();

    public C7667OooO0o0(OooO oooO) {
        this.config = oooO;
    }

    public final double BsUTWEAMAI() {
        return ((double) this.inactiveCallCounter.Wja3o2vx62.get()) / ((double) R7N8DF4OVS());
    }

    public final void DxDJysLV5r(long j) {
        this.ejectionTimeNanos = Long.valueOf(j);
        this.ejectionTimeMultiplier++;
        for (OooOOOO OooO0o0 : this.subchannels) {
            OooO0o0.OooO0o0();
        }
    }

    public final void OooO00o() {
        C7666OooO0Oo oooO0Oo = this.activeCallCounter;
        oooO0Oo.HISPj7KHQ7.set(0);
        oooO0Oo.Wja3o2vx62.set(0);
        C7666OooO0Oo oooO0Oo2 = this.inactiveCallCounter;
        oooO0Oo2.HISPj7KHQ7.set(0);
        oooO0Oo2.Wja3o2vx62.set(0);
    }

    public final void OooO0O0() {
        this.ejectionTimeMultiplier = 0;
    }

    public final void OooO0OO(OooO oooO) {
        this.config = oooO;
    }

    public final boolean OooO0Oo() {
        return this.ejectionTimeNanos != null;
    }

    public final void OooO0o() {
        C7666OooO0Oo oooO0Oo = this.inactiveCallCounter;
        oooO0Oo.HISPj7KHQ7.set(0);
        oooO0Oo.Wja3o2vx62.set(0);
        C7666OooO0Oo oooO0Oo2 = this.activeCallCounter;
        this.activeCallCounter = this.inactiveCallCounter;
        this.inactiveCallCounter = oooO0Oo2;
    }

    public final double OooO0o0() {
        return ((double) this.inactiveCallCounter.HISPj7KHQ7.get()) / ((double) R7N8DF4OVS());
    }

    public final void OooO0oO() {
        C5505OooOOO0.OoooOoO(this.ejectionTimeNanos != null, "not currently ejected");
        this.ejectionTimeNanos = null;
        for (OooOOOO OooO0oo : this.subchannels) {
            OooO0oo.OooO0oo();
        }
    }

    public final void OyIbF7L6XB(OooOOOO oooOOOO) {
        oooOOOO.OooO0Oo();
        this.subchannels.remove(oooOOOO);
    }

    public final long R7N8DF4OVS() {
        return this.inactiveCallCounter.Wja3o2vx62.get() + this.inactiveCallCounter.HISPj7KHQ7.get();
    }

    public final boolean SJowARcXwM(long j) {
        return j > Math.min(this.config.Wja3o2vx62.longValue() * ((long) this.ejectionTimeMultiplier), Math.max(this.config.Wja3o2vx62.longValue(), this.config.eyd3OXAZgV.longValue())) + this.ejectionTimeNanos.longValue();
    }

    public final void Wja3o2vx62(OooOOOO oooOOOO) {
        if (OooO0Oo() && !oooOOOO.OooO0o()) {
            oooOOOO.OooO0o0();
        } else if (!OooO0Oo() && oooOOOO.OooO0o()) {
            oooOOOO.OooO0oo();
        }
        oooOOOO.OooO0oO(this);
        this.subchannels.add(oooOOOO);
    }

    public final void cWbN6pumKk(boolean z) {
        OooO oooO = this.config;
        if (oooO.BsUTWEAMAI != null || oooO.R7N8DF4OVS != null) {
            if (z) {
                this.activeCallCounter.HISPj7KHQ7.getAndIncrement();
            } else {
                this.activeCallCounter.Wja3o2vx62.getAndIncrement();
            }
        }
    }

    public final void eyd3OXAZgV() {
        int i = this.ejectionTimeMultiplier;
        this.ejectionTimeMultiplier = i == 0 ? 0 : i - 1;
    }

    public final String toString() {
        return "AddressTracker{subchannels=" + this.subchannels + '}';
    }
}
