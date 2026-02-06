package oOOO0O0O.o00o0oOO;

import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;

/* renamed from: oOOO0O0O.o00o0oOO.OooO0oo  reason: case insensitive filesystem */
public final class C2926OooO0oo implements Runnable {
    private C2841OooOo0 mRuntimeExtras;
    private OooOOO0 mWorkManagerImpl;
    private C2809OooO0o0 mWorkSpecId;

    public C2926OooO0oo(OooOOO0 oooOOO0, C2809OooO0o0 oooO0o0, C2841OooOo0 oooOo0) {
        this.mWorkManagerImpl = oooOOO0;
        this.mWorkSpecId = oooO0o0;
        this.mRuntimeExtras = oooOo0;
    }

    public final void run() {
        this.mWorkManagerImpl.ooOO().OooO0O0(this.mWorkSpecId, this.mRuntimeExtras);
    }
}
