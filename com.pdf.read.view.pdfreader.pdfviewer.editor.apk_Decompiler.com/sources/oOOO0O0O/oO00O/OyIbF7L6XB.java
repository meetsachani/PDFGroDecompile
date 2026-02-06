package oOOO0O0O.oo00o;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;

public final class OyIbF7L6XB implements OooOO0O {
    private final C3523OooO0oo eventDispatcher;
    private boolean isReleased;
    public final /* synthetic */ OooO0OO o0000OO0;
    private C3521OooO0o0 session;

    public OyIbF7L6XB(OooO0OO oooO0OO, C3523OooO0oo oooO0oo) {
        this.o0000OO0 = oooO0OO;
        this.eventDispatcher = oooO0oo;
    }

    public static void HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB, Wja3o2vx62 wja3o2vx62) {
        OooO0OO oooO0OO = oyIbF7L6XB.o0000OO0;
        if (oooO0OO.prepareCallsCount != 0 && !oyIbF7L6XB.isReleased) {
            Looper OooO00o = oooO0OO.playbackLooper;
            OooO00o.getClass();
            oyIbF7L6XB.session = oooO0OO.OooO(OooO00o, oyIbF7L6XB.eventDispatcher, wja3o2vx62, false);
            oooO0OO.preacquiredSessionReferences.add(oyIbF7L6XB);
        }
    }

    public static /* synthetic */ void Wja3o2vx62(OyIbF7L6XB oyIbF7L6XB) {
        if (!oyIbF7L6XB.isReleased) {
            C3521OooO0o0 oooO0o0 = oyIbF7L6XB.session;
            if (oooO0o0 != null) {
                oooO0o0.BsUTWEAMAI(oyIbF7L6XB.eventDispatcher);
            }
            oyIbF7L6XB.o0000OO0.preacquiredSessionReferences.remove(oyIbF7L6XB);
            oyIbF7L6XB.isReleased = true;
        }
    }

    public final void release() {
        Handler OooO0o0 = this.o0000OO0.playbackHandler;
        OooO0o0.getClass();
        C1919OooOo0o.OooOoO0(OooO0o0, new C6600OooOo00((Object) this, 28));
    }
}
