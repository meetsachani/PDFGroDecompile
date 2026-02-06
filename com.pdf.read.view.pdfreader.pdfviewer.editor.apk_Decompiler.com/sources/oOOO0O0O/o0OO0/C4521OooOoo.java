package oOOO0O0O.o0Oo0;

import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;

/* renamed from: oOOO0O0O.o0Oo0.OooOoo  reason: case insensitive filesystem */
public final class C4521OooOoo implements C4541OoooOo0 {
    private final C4541OoooOo0 sampleStream;
    private final long timeOffsetUs;

    public C4521OooOoo(C4541OoooOo0 ooooOo0, long j) {
        this.sampleStream = ooooOo0;
        this.timeOffsetUs = j;
    }

    public final int BsUTWEAMAI(C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i) {
        int BsUTWEAMAI = this.sampleStream.BsUTWEAMAI(oooo00O, cwbn6pumkk, i);
        if (BsUTWEAMAI == -4) {
            cwbn6pumkk.o0000OOo = Math.max(0, cwbn6pumkk.o0000OOo + this.timeOffsetUs);
        }
        return BsUTWEAMAI;
    }

    public final C4541OoooOo0 HISPj7KHQ7() {
        return this.sampleStream;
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
