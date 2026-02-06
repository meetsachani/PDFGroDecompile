package oOOO0O0O.oOo0000O;

import java.util.logging.Level;

/* renamed from: oOOO0O0O.oOo0000O.OooO0Oo  reason: case insensitive filesystem */
public final class C9602OooO0Oo {
    public final /* synthetic */ C9603OooO0o0 HISPj7KHQ7;
    private final long savedValue;

    public C9602OooO0Oo(C9603OooO0o0 oooO0o0, long j) {
        this.HISPj7KHQ7 = oooO0o0;
        this.savedValue = j;
    }

    public final void HISPj7KHQ7() {
        long j = this.savedValue;
        long max = Math.max(2 * j, j);
        C9603OooO0o0 oooO0o0 = this.HISPj7KHQ7;
        if (oooO0o0.value.compareAndSet(this.savedValue, max)) {
            C9603OooO0o0.log.log(Level.WARNING, "Increased {0} to {1}", new Object[]{oooO0o0.name, Long.valueOf(max)});
        }
    }

    public final long Wja3o2vx62() {
        return this.savedValue;
    }
}
