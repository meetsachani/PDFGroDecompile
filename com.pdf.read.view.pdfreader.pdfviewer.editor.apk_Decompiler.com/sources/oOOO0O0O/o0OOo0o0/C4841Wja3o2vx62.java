package oOOO0O0O.o0oOo0o0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;

/* renamed from: oOOO0O0O.o0oOo0o0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4841Wja3o2vx62 implements OooO00o {
    private final List<C4567Wja3o2vx62> cues;

    public C4841Wja3o2vx62(ArrayList arrayList) {
        this.cues = Collections.unmodifiableList(arrayList);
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
