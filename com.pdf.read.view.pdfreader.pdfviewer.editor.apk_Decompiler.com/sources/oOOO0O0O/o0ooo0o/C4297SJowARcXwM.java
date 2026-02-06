package oOOO0O0O.o0OOo0o;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.Wja3o2vx62;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0o.SJowARcXwM  reason: case insensitive filesystem */
public final class C4297SJowARcXwM implements C4272OooO {
    @Nullable
    private final C4277OooO0o eventDispatcher;
    private boolean isReleased;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;
    @Nullable
    private C4275OooO0OO session;

    public C4297SJowARcXwM(Wja3o2vx62 wja3o2vx62, C4277OooO0o oooO0o) {
        this.o0000OO0 = wja3o2vx62;
        this.eventDispatcher = oooO0o;
    }

    public static void HISPj7KHQ7(C4297SJowARcXwM sJowARcXwM, Oooo000 oooo000) {
        Wja3o2vx62 wja3o2vx62 = sJowARcXwM.o0000OO0;
        if (wja3o2vx62.prepareCallsCount != 0 && !sJowARcXwM.isReleased) {
            Looper OooO00o = wja3o2vx62.playbackLooper;
            OooO00o.getClass();
            sJowARcXwM.session = wja3o2vx62.OooO(OooO00o, sJowARcXwM.eventDispatcher, oooo000, false);
            wja3o2vx62.preacquiredSessionReferences.add(sJowARcXwM);
        }
    }

    public static /* synthetic */ void Wja3o2vx62(C4297SJowARcXwM sJowARcXwM) {
        if (!sJowARcXwM.isReleased) {
            C4275OooO0OO oooO0OO = sJowARcXwM.session;
            if (oooO0OO != null) {
                oooO0OO.BsUTWEAMAI(sJowARcXwM.eventDispatcher);
            }
            sJowARcXwM.o0000OO0.preacquiredSessionReferences.remove(sJowARcXwM);
            sJowARcXwM.isReleased = true;
        }
    }

    public final void release() {
        Handler OooO0o0 = this.o0000OO0.playbackHandler;
        OooO0o0.getClass();
        C4650Oooo0o0.OooOo0o(OooO0o0, new C4299cWbN6pumKk(this, 0));
    }
}
