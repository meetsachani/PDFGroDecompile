package oOOO0O0O.o0O00OO;

import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O0OO.C3779BsUTWEAMAI;
import oOOO0O0O.o0O0OO.C3784cWbN6pumKk;
import oOOO0O0O.o0O0OO.C3785eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00OO.OooOoo0  reason: case insensitive filesystem */
public final class C3628OooOoo0 implements C3627OooOoo, C3785eyd3OXAZgV {
    private static final C1502DxDJysLV5r POOL = C3779BsUTWEAMAI.HISPj7KHQ7(20, new C2264OooO0o0(23));
    private boolean isLocked;
    private boolean isRecycled;
    private final C3784cWbN6pumKk stateVerifier = new Object();
    private C3627OooOoo toWrap;

    public static C3628OooOoo0 DxDJysLV5r(C3627OooOoo oooOoo) {
        C3628OooOoo0 oooOoo0 = (C3628OooOoo0) POOL.Wja3o2vx62();
        C8368OooOo0o.OooOOo0(oooOoo0, "Argument must not be null");
        oooOoo0.isRecycled = false;
        oooOoo0.isLocked = true;
        oooOoo0.toWrap = oooOoo;
        return oooOoo0;
    }

    public final synchronized void BsUTWEAMAI() {
        this.stateVerifier.Wja3o2vx62();
        if (this.isLocked) {
            this.isLocked = false;
            if (this.isRecycled) {
                HISPj7KHQ7();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    public final synchronized void HISPj7KHQ7() {
        this.stateVerifier.Wja3o2vx62();
        this.isRecycled = true;
        if (!this.isLocked) {
            this.toWrap.HISPj7KHQ7();
            this.toWrap = null;
            POOL.HISPj7KHQ7(this);
        }
    }

    public final C3784cWbN6pumKk Wja3o2vx62() {
        return this.stateVerifier;
    }

    public final Class eyd3OXAZgV() {
        return this.toWrap.eyd3OXAZgV();
    }

    public final Object get() {
        return this.toWrap.get();
    }

    public final int getSize() {
        return this.toWrap.getSize();
    }
}
