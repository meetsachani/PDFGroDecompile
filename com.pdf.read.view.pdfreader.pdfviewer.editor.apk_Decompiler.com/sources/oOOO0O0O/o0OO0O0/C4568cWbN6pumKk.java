package oOOO0O0O.o0Oo0O0;

import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0Oo0O0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4568cWbN6pumKk implements OooO00o {
    private final ImmutableList<C4567Wja3o2vx62> cues;
    private final long timeUs;

    public C4568cWbN6pumKk(long j, ImmutableList immutableList) {
        this.timeUs = j;
        this.cues = immutableList;
    }

    public final List getCues(long j) {
        return j >= this.timeUs ? this.cues : ImmutableList.of();
    }

    public final long getEventTime(int i) {
        C3607eyd3OXAZgV.OooO00o(i == 0);
        return this.timeUs;
    }

    public final int getEventTimeCount() {
        return 1;
    }

    public final int getNextEventTimeIndex(long j) {
        return this.timeUs > j ? 0 : -1;
    }
}
