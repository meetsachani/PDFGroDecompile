package oOOO0O0O.o00O00o0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import oOOO0O0O.o00O00oO.C2026OooOOO0;
import oOOO0O0O.o00O0O0.Wja3o2vx62;
import oOOO0O0O.o00O0OOO.cWbN6pumKk;
import oOOO0O0O.oo0oOO0.OooOo00;

public final class OooOo implements OooOo00, C2026OooOOO0, cWbN6pumKk, Wja3o2vx62, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, R7N8DF4OVS, eyd3OXAZgV, OooO {
    public final /* synthetic */ C1974OooOoOO o0000OO0;

    public OooOo(C1974OooOoOO oooOoOO) {
        this.o0000OO0 = oooOoOO;
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C1974OooOoOO oooOoOO = this.o0000OO0;
        oooOoOO.o00oO0O(surfaceTexture);
        oooOoOO.ooOO(i, i2);
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C1974OooOoOO oooOoOO = this.o0000OO0;
        oooOoOO.o0ooOO0((Surface) null);
        oooOoOO.ooOO(0, 0);
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.o0000OO0.ooOO(i, i2);
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.o0000OO0.ooOO(i2, i3);
    }

    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C1974OooOoOO oooOoOO = this.o0000OO0;
        if (oooOoOO.surfaceHolderSurfaceIsVideoOutput) {
            oooOoOO.o0ooOO0(surfaceHolder.getSurface());
        }
    }

    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C1974OooOoOO oooOoOO = this.o0000OO0;
        if (oooOoOO.surfaceHolderSurfaceIsVideoOutput) {
            oooOoOO.o0ooOO0((Surface) null);
        }
        oooOoOO.ooOO(0, 0);
    }
}
