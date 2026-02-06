package oOOO0O0O.o00OO0oO;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O00.Wja3o2vx62;
import oOOO0O0O.o00OO0o.C2271SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0oO.OooO0O0  reason: case insensitive filesystem */
public final class C2280OooO0O0 implements C2271SJowARcXwM {
    private final List<Wja3o2vx62> cues;

    public C2280OooO0O0(List list) {
        this.cues = list;
    }

    public final List getCues(long j) {
        return j >= 0 ? this.cues : Collections.emptyList();
    }

    public final long getEventTime(int i) {
        C8253OooO0Oo.OooO0oo(i == 0);
        return 0;
    }

    public final int getEventTimeCount() {
        return 1;
    }

    public final int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
