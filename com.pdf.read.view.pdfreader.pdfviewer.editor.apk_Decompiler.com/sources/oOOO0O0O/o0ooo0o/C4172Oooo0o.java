package oOOO0O0O.o0OOo0O;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0O.Oooo0o  reason: case insensitive filesystem */
public final class C4172Oooo0o {
    /* access modifiers changed from: private */
    public long endPositionMs;
    /* access modifiers changed from: private */
    public boolean relativeToDefaultPosition;
    /* access modifiers changed from: private */
    public boolean relativeToLiveWindow;
    /* access modifiers changed from: private */
    public long startPositionMs;
    /* access modifiers changed from: private */
    public boolean startsAtKeyFrame;

    public C4172Oooo0o() {
        this.endPositionMs = Long.MIN_VALUE;
    }

    public final void OooO00o(boolean z) {
        this.startsAtKeyFrame = z;
    }

    public final void OyIbF7L6XB(long j) {
        C3607eyd3OXAZgV.OooO00o(j >= 0);
        this.startPositionMs = j;
    }

    public final void R7N8DF4OVS(long j) {
        C3607eyd3OXAZgV.OooO00o(j == Long.MIN_VALUE || j >= 0);
        this.endPositionMs = j;
    }

    public final void SJowARcXwM(boolean z) {
        this.relativeToLiveWindow = z;
    }

    public final void cWbN6pumKk(boolean z) {
        this.relativeToDefaultPosition = z;
    }

    public C4172Oooo0o(C4174Oooo0oO oooo0oO) {
        this.startPositionMs = oooo0oO.o0000OO0;
        this.endPositionMs = oooo0oO.o0000OO;
        this.relativeToLiveWindow = oooo0oO.o0000OOO;
        this.relativeToDefaultPosition = oooo0oO.o0000OOo;
        this.startsAtKeyFrame = oooo0oO.o0000Oo0;
    }
}
