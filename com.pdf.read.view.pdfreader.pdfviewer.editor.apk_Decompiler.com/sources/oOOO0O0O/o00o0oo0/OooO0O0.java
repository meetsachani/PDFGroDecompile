package oOOO0O0O.o00O0OO0;

import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;

public final class OooO0O0 implements C2118OooooO0 {
    private final C2118OooooO0 loader;
    private final ImmutableList<Integer> trackTypes;

    public OooO0O0(C2118OooooO0 oooooO0, List list) {
        this.loader = oooooO0;
        this.trackTypes = ImmutableList.copyOf(list);
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        return this.loader.HISPj7KHQ7(oooo0oO);
    }

    public final ImmutableList eyd3OXAZgV() {
        return this.trackTypes;
    }

    public final long getBufferedPositionUs() {
        return this.loader.getBufferedPositionUs();
    }

    public final long getNextLoadPositionUs() {
        return this.loader.getNextLoadPositionUs();
    }

    public final boolean isLoading() {
        return this.loader.isLoading();
    }

    public final void reevaluateBuffer(long j) {
        this.loader.reevaluateBuffer(j);
    }
}
