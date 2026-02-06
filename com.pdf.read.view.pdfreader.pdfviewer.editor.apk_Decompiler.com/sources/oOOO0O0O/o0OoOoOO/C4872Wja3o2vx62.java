package oOOO0O0O.o0ooOOOO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0ooOOOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4872Wja3o2vx62 implements OooO00o {
    private final long[] cueTimesUs;
    private final C4567Wja3o2vx62[] cues;

    public C4872Wja3o2vx62(C4567Wja3o2vx62[] wja3o2vx62Arr, long[] jArr) {
        this.cues = wja3o2vx62Arr;
        this.cueTimesUs = jArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = r2.cues[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List getCues(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.cueTimesUs
            r1 = 0
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.R7N8DF4OVS(r0, r3, r1)
            r4 = -1
            if (r3 == r4) goto L_0x0018
            oOOO0O0O.o0Oo0O0.Wja3o2vx62[] r4 = r2.cues
            r3 = r4[r3]
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r4 = oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62.o000O000
            if (r3 != r4) goto L_0x0013
            goto L_0x0018
        L_0x0013:
            java.util.List r3 = java.util.Collections.singletonList(r3)
            return r3
        L_0x0018:
            java.util.List r3 = java.util.Collections.emptyList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooOOOO.C4872Wja3o2vx62.getCues(long):java.util.List");
    }

    public final long getEventTime(int i) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(i >= 0);
        if (i < this.cueTimesUs.length) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        return this.cueTimesUs[i];
    }

    public final int getEventTimeCount() {
        return this.cueTimesUs.length;
    }

    public final int getNextEventTimeIndex(long j) {
        int Wja3o2vx62 = C4650Oooo0o0.Wja3o2vx62(this.cueTimesUs, j, false);
        if (Wja3o2vx62 < this.cueTimesUs.length) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
