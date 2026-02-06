package androidx.concurrent.futures;

import oOOO0O0O.o000O00O.OooO00o;
import oOOO0O0O.o000O00O.OooO0O0;

public final class Wja3o2vx62 {
    public Object HISPj7KHQ7;
    public OooO00o Wja3o2vx62;
    private boolean attemptedSetting;
    private OooO0O0 cancellationFuture = new Object();

    public final void DxDJysLV5r(Throwable th) {
        this.attemptedSetting = true;
        OooO00o oooO00o = this.Wja3o2vx62;
        if (oooO00o != null && oooO00o.DxDJysLV5r(th)) {
            this.HISPj7KHQ7 = null;
            this.Wja3o2vx62 = null;
            this.cancellationFuture = null;
        }
    }

    public final void HISPj7KHQ7() {
        this.HISPj7KHQ7 = null;
        this.Wja3o2vx62 = null;
        this.cancellationFuture.set((Object) null);
    }

    public final void Wja3o2vx62(Object obj) {
        this.attemptedSetting = true;
        OooO00o oooO00o = this.Wja3o2vx62;
        if (oooO00o != null && oooO00o.eyd3OXAZgV(obj)) {
            this.HISPj7KHQ7 = null;
            this.Wja3o2vx62 = null;
            this.cancellationFuture = null;
        }
    }

    public final void eyd3OXAZgV() {
        this.attemptedSetting = true;
        OooO00o oooO00o = this.Wja3o2vx62;
        if (oooO00o != null && oooO00o.Wja3o2vx62()) {
            this.HISPj7KHQ7 = null;
            this.Wja3o2vx62 = null;
            this.cancellationFuture = null;
        }
    }

    public final void finalize() {
        OooO0O0 oooO0O0;
        OooO00o oooO00o = this.Wja3o2vx62;
        if (oooO00o != null && !oooO00o.isDone()) {
            oooO00o.DxDJysLV5r(new CallbackToFutureAdapter$FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.HISPj7KHQ7));
        }
        if (!this.attemptedSetting && (oooO0O0 = this.cancellationFuture) != null) {
            oooO0O0.set((Object) null);
        }
    }
}
