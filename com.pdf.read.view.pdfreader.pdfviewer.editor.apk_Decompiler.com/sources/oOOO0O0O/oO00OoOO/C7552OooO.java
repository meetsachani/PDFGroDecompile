package oOOO0O0O.oO00ooOo;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OooO  reason: case insensitive filesystem */
public final class C7552OooO {
    private C7611OyIbF7L6XB callOptions = C7611OyIbF7L6XB.HISPj7KHQ7;
    private boolean isTransparentRetry;
    private int previousAttempts;

    public final void DxDJysLV5r(int i) {
        this.previousAttempts = i;
    }

    public final C7561OooOO0 HISPj7KHQ7() {
        return new C7561OooOO0(this.callOptions, this.previousAttempts, this.isTransparentRetry);
    }

    public final void Wja3o2vx62(C7611OyIbF7L6XB oyIbF7L6XB) {
        C5505OooOOO0.OoooO0O(oyIbF7L6XB, "callOptions cannot be null");
        this.callOptions = oyIbF7L6XB;
    }

    public final void eyd3OXAZgV(boolean z) {
        this.isTransparentRetry = z;
    }
}
