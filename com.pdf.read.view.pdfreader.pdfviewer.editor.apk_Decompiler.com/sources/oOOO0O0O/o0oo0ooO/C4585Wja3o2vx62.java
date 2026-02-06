package oOOO0O0O.o0Oo0OOO;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;

/* renamed from: oOOO0O0O.o0Oo0OOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4585Wja3o2vx62 implements OooO00o {
    public static final C4585Wja3o2vx62 o0000OO0 = new C4585Wja3o2vx62();
    private final List<C4567Wja3o2vx62> cues;

    public C4585Wja3o2vx62(C4567Wja3o2vx62 wja3o2vx62) {
        this.cues = Collections.singletonList(wja3o2vx62);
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

    public C4585Wja3o2vx62() {
        this.cues = Collections.emptyList();
    }
}
