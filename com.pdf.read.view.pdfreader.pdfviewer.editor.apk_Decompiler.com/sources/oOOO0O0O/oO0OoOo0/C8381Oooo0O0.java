package oOOO0O0O.oO0oOoO0;

import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo0O0  reason: case insensitive filesystem */
public abstract class C8381Oooo0O0 extends eyd3OXAZgV {
    public static final /* synthetic */ int o0000OO0 = 0;
    private boolean shared;
    @Nullable
    private OooO0o unconfinedQueue;
    private long useCount;

    public final void OooO0O0(boolean z) {
        long j = this.useCount - (z ? 4294967296L : 1);
        this.useCount = j;
        if (j <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void OooOoOO(C8373OooOoo0 oooOoo0) {
        OooO0o oooO0o = this.unconfinedQueue;
        if (oooO0o == null) {
            oooO0o = new OooO0o();
            this.unconfinedQueue = oooO0o;
        }
        oooO0o.addLast(oooOoo0);
    }

    public long Oooo0o() {
        OooO0o oooO0o = this.unconfinedQueue;
        return (oooO0o != null && !oooO0o.isEmpty()) ? 0 : Long.MAX_VALUE;
    }

    public final void OoooO00(boolean z) {
        this.useCount = (z ? 4294967296L : 1) + this.useCount;
        if (!z) {
            this.shared = true;
        }
    }

    public final eyd3OXAZgV limitedParallelism(int i) {
        C8553HISPj7KHQ7.HISPj7KHQ7(i);
        return this;
    }

    public final boolean o000oOoO() {
        return this.useCount >= 4294967296L;
    }

    public final boolean o00ooo() {
        OooO0o oooO0o = this.unconfinedQueue;
        if (oooO0o != null) {
            return oooO0o.isEmpty();
        }
        return true;
    }

    public final boolean o0O0O00() {
        OooO0o oooO0o = this.unconfinedQueue;
        if (oooO0o == null) {
            return false;
        }
        C8373OooOoo0 oooOoo0 = (C8373OooOoo0) (oooO0o.isEmpty() ? null : oooO0o.removeFirst());
        if (oooOoo0 == null) {
            return false;
        }
        oooOoo0.run();
        return true;
    }

    public abstract long o0OOO0o();

    public abstract void shutdown();
}
