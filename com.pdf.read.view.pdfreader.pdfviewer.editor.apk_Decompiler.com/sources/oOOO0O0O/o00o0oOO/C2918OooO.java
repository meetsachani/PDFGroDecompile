package oOOO0O0O.o00o0oOO;

import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

/* renamed from: oOOO0O0O.o00o0oOO.OooO  reason: case insensitive filesystem */
public final class C2918OooO implements Runnable {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("StopWorkRunnable");
    private final boolean mStopInForeground;
    private final C2809OooO0o0 mToken;
    private final OooOOO0 mWorkManagerImpl;

    public C2918OooO(OooOOO0 oooOOO0, C2809OooO0o0 oooO0o0, boolean z) {
        this.mWorkManagerImpl = oooOOO0;
        this.mToken = oooO0o0;
        this.mStopInForeground = z;
    }

    public final void run() {
        boolean OooO0o = this.mStopInForeground ? this.mWorkManagerImpl.ooOO().OooO0o(this.mToken) : this.mWorkManagerImpl.ooOO().OooO0oO(this.mToken);
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "StopWorkRunnable for " + this.mToken.HISPj7KHQ7().Wja3o2vx62() + "; Processor.stopWork = " + OooO0o);
    }
}
