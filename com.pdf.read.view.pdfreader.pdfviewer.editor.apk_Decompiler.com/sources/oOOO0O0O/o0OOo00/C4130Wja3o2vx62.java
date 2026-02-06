package oOOO0O0O.o0OOo00;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4130Wja3o2vx62 {
    private Long delta;
    private Set<SchedulerConfig$Flag> flags;
    private Long maxAllowedDelay;

    public final void DxDJysLV5r() {
        this.maxAllowedDelay = Long.valueOf(SignalManager.TWENTY_FOUR_HOURS_MILLIS);
    }

    public final eyd3OXAZgV HISPj7KHQ7() {
        String str = this.delta == null ? " delta" : "";
        if (this.maxAllowedDelay == null) {
            str = str.concat(" maxAllowedDelay");
        }
        if (this.flags == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " flags");
        }
        if (str.isEmpty()) {
            return new eyd3OXAZgV(this.delta.longValue(), this.maxAllowedDelay.longValue(), this.flags);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void Wja3o2vx62(long j) {
        this.delta = Long.valueOf(j);
    }

    public final void eyd3OXAZgV(Set set) {
        if (set != null) {
            this.flags = set;
            return;
        }
        throw new NullPointerException("Null flags");
    }
}
