package oOOO0O0O.o0OOo0O;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import oOOO0O0O.o0OOo0Oo.OooO;
import oOOO0O0O.o0OOoo0o.C4485BsUTWEAMAI;
import oOOO0O0O.o0Oo0O0.C4563OooO0oO;
import oOOO0O0O.o0Oo0OoO.C4695OooOOO;

public final class OooOo00 implements C4695OooOOO, OooO, C4563OooO0oO, C4485BsUTWEAMAI, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C4196R7N8DF4OVS, C4200eyd3OXAZgV, o00000, C4151OooOO0O {
    public final /* synthetic */ C4159OooOo0o o0000OO0;

    public OooOo00(C4159OooOo0o oooOo0o) {
        this.o0000OO0 = oooOo0o;
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C4159OooOo0o oooOo0o = this.o0000OO0;
        oooOo0o.o0000oO(surfaceTexture);
        oooOo0o.o000000(i, i2);
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C4159OooOo0o oooOo0o = this.o0000OO0;
        oooOo0o.o0000O0O((Object) null);
        oooOo0o.o000000(0, 0);
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.o0000OO0.o000000(i, i2);
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.o0000OO0.o000000(i2, i3);
    }

    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C4159OooOo0o oooOo0o = this.o0000OO0;
        if (oooOo0o.surfaceHolderSurfaceIsVideoOutput) {
            oooOo0o.o0000O0O(surfaceHolder.getSurface());
        }
    }

    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C4159OooOo0o oooOo0o = this.o0000OO0;
        if (oooOo0o.surfaceHolderSurfaceIsVideoOutput) {
            oooOo0o.o0000O0O((Object) null);
        }
        oooOo0o.o000000(0, 0);
    }
}
