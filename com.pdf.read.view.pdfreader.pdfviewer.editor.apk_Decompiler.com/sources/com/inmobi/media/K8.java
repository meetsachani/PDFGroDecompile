package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class K8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ L8 a;

    public K8(L8 l8) {
        this.a = l8;
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C8255OooO0o0.OooOOO0(surfaceTexture, "texture");
        this.a.f4378b = new Surface(surfaceTexture);
        this.a.e();
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C8255OooO0o0.OooOOO0(surfaceTexture, "texture");
        Surface surface = this.a.f4378b;
        if (surface != null) {
            surface.release();
        }
        L8 l8 = this.a;
        l8.f4378b = null;
        E8 e8 = l8.n;
        if (e8 != null) {
            e8.c();
        }
        this.a.g();
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C5828g8 g8Var;
        C8255OooO0o0.OooOOO0(surfaceTexture, "surface");
        C5828g8 mediaPlayer = this.a.getMediaPlayer();
        boolean z = false;
        boolean z2 = mediaPlayer != null && mediaPlayer.f4500b == 3;
        if (i > 0 && i2 > 0) {
            z = true;
        }
        if (z2 && z) {
            Object tag = this.a.getTag();
            if (tag instanceof C8) {
                Object obj = ((C8) tag).t.get("seekPosition");
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj).intValue();
                if (intValue != 0) {
                    L8 l8 = this.a;
                    if (l8.a() && (g8Var = l8.c) != null) {
                        g8Var.seekTo(intValue);
                    }
                }
            }
            this.a.start();
        }
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C8255OooO0o0.OooOOO0(surfaceTexture, "texture");
    }
}
