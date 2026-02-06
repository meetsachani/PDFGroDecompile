package oOOO0O0O.o0Oo0O0O;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;

public final class OooO0O0 implements OooO00o {
    private final List<C4567Wja3o2vx62> cues;

    public OooO0O0(List list) {
        this.cues = list;
    }

    public final List getCues(long j) {
        return j >= 0 ? this.cues : Collections.emptyList();
    }

    public final long getEventTime(int i) {
        C3607eyd3OXAZgV.OooO00o(i == 0);
        return 0;
    }

    public final int getEventTimeCount() {
        return 1;
    }

    public final int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
