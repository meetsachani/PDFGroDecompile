package oOOO0O0O.o0Oo0O0;

import androidx.annotation.Nullable;
import java.util.List;
import oOOO0O0O.o0OOo0o0.OyIbF7L6XB;

public abstract class OooO0o extends OyIbF7L6XB implements OooO00o {
    private long subsampleOffsetUs;
    @Nullable
    private OooO00o subtitle;

    public final void Wja3o2vx62() {
        super.Wja3o2vx62();
        this.subtitle = null;
    }

    public final void cWbN6pumKk(long j, OooO00o oooO00o, long j2) {
        this.o0000OO0 = j;
        this.subtitle = oooO00o;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.subsampleOffsetUs = j;
    }

    public final List getCues(long j) {
        OooO00o oooO00o = this.subtitle;
        oooO00o.getClass();
        return oooO00o.getCues(j - this.subsampleOffsetUs);
    }

    public final long getEventTime(int i) {
        OooO00o oooO00o = this.subtitle;
        oooO00o.getClass();
        return oooO00o.getEventTime(i) + this.subsampleOffsetUs;
    }

    public final int getEventTimeCount() {
        OooO00o oooO00o = this.subtitle;
        oooO00o.getClass();
        return oooO00o.getEventTimeCount();
    }

    public final int getNextEventTimeIndex(long j) {
        OooO00o oooO00o = this.subtitle;
        oooO00o.getClass();
        return oooO00o.getNextEventTimeIndex(j - this.subsampleOffsetUs);
    }
}
