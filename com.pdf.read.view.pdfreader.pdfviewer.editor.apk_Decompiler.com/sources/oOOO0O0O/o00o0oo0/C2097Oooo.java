package oOOO0O0O.o00O0OO0;

import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;

/* renamed from: oOOO0O0O.o00O0OO0.Oooo  reason: case insensitive filesystem */
public final class C2097Oooo implements C2117Ooooo0o {
    public final /* synthetic */ C2109OoooO0O o0000OO0;
    /* access modifiers changed from: private */
    public final int track;

    public C2097Oooo(C2109OoooO0O ooooO0O, int i) {
        this.o0000OO0 = ooooO0O;
        this.track = i;
    }

    public final int OooO00o(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        return this.o0000OO0.OooOoO0(this.track, oooo0, r7n8df4ovs, i);
    }

    public final boolean isReady() {
        return this.o0000OO0.OooOOo0(this.track);
    }

    public final void maybeThrowError() {
        this.o0000OO0.OooOo0(this.track);
    }

    public final int skipData(long j) {
        return this.o0000OO0.OooOoOO(this.track, j);
    }
}
