package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.MutatePriority;
import java.util.concurrent.CancellationException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

/* renamed from: oOOO0O0O.Ooooo00.OooOo0O  reason: case insensitive filesystem */
public final class C0855OooOo0O {
    private final C8395OoooOoO job;
    private final MutatePriority priority;

    public C0855OooOo0O(MutatePriority mutatePriority, C8395OoooOoO ooooOoO) {
        C8255OooO0o0.OooOOO0(mutatePriority, "priority");
        this.priority = mutatePriority;
        this.job = ooooOoO;
    }

    public final boolean HISPj7KHQ7(C0855OooOo0O oooOo0O) {
        return this.priority.compareTo(oooOo0O.priority) >= 0;
    }

    public final void Wja3o2vx62() {
        this.job.Wja3o2vx62((CancellationException) null);
    }
}
