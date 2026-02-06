package oOOO0O0O.o0Oo0oOo;

import android.graphics.SurfaceTexture;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C4712OooO0OO implements SurfaceTexture.OnFrameAvailableListener {
    public final /* synthetic */ C4713OooO0Oo o0000OO0;

    public /* synthetic */ C4712OooO0OO(C4713OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0Oo;
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.o0000OO0.frameAvailable.set(true);
    }
}
