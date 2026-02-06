package oOOO0O0O.o00O0OO0;

import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;

public final class o00Oo0 implements C2117Ooooo0o {
    private final C2117Ooooo0o sampleStream;
    private final long timeOffsetUs;

    public o00Oo0(C2117Ooooo0o ooooo0o, long j) {
        this.sampleStream = ooooo0o;
        this.timeOffsetUs = j;
    }

    public final C2117Ooooo0o HISPj7KHQ7() {
        return this.sampleStream;
    }

    public final int OooO00o(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        int OooO00o = this.sampleStream.OooO00o(oooo0, r7n8df4ovs, i);
        if (OooO00o == -4) {
            r7n8df4ovs.o0000Oo0 += this.timeOffsetUs;
        }
        return OooO00o;
    }

    public final boolean isReady() {
        return this.sampleStream.isReady();
    }

    public final void maybeThrowError() {
        this.sampleStream.maybeThrowError();
    }

    public final int skipData(long j) {
        return this.sampleStream.skipData(j - this.timeOffsetUs);
    }
}
