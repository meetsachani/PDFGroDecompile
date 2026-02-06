package oOOO0O0O.o00OO0o;

import java.util.List;
import oOOO0O0O.o00O00Oo.C1931SJowARcXwM;

/* renamed from: oOOO0O0O.o00OO0o.OooO0Oo  reason: case insensitive filesystem */
public abstract class C2262OooO0Oo extends C1931SJowARcXwM implements C2271SJowARcXwM {
    private long subsampleOffsetUs;
    private C2271SJowARcXwM subtitle;

    public final void R7N8DF4OVS(long j, C2271SJowARcXwM sJowARcXwM, long j2) {
        this.o0000OO0 = j;
        this.subtitle = sJowARcXwM;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.subsampleOffsetUs = j;
    }

    public final void Wja3o2vx62() {
        super.Wja3o2vx62();
        this.subtitle = null;
    }

    public final List getCues(long j) {
        C2271SJowARcXwM sJowARcXwM = this.subtitle;
        sJowARcXwM.getClass();
        return sJowARcXwM.getCues(j - this.subsampleOffsetUs);
    }

    public final long getEventTime(int i) {
        C2271SJowARcXwM sJowARcXwM = this.subtitle;
        sJowARcXwM.getClass();
        return sJowARcXwM.getEventTime(i) + this.subsampleOffsetUs;
    }

    public final int getEventTimeCount() {
        C2271SJowARcXwM sJowARcXwM = this.subtitle;
        sJowARcXwM.getClass();
        return sJowARcXwM.getEventTimeCount();
    }

    public final int getNextEventTimeIndex(long j) {
        C2271SJowARcXwM sJowARcXwM = this.subtitle;
        sJowARcXwM.getClass();
        return sJowARcXwM.getNextEventTimeIndex(j - this.subsampleOffsetUs);
    }
}
