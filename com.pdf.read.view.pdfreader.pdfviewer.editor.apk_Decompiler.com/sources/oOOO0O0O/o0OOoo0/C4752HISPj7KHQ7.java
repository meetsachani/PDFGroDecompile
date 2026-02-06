package oOOO0O0O.o0OooO0;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: oOOO0O0O.o0OooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4752HISPj7KHQ7 extends TextureView implements TextureView.SurfaceTextureListener, C4755cWbN6pumKk {
    private C4756eyd3OXAZgV Is;
    private C4753R7N8DF4OVS vDE;

    public final void HISPj7KHQ7(C4756eyd3OXAZgV eyd3oxazgv) {
        this.Is = eyd3oxazgv;
        setSurfaceTextureListener(this);
    }

    public final void Is(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    public SurfaceHolder getHolder() {
        return null;
    }

    public View getView() {
        return this;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C4756eyd3OXAZgV eyd3oxazgv = this.Is;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.Is(surfaceTexture, i, i2);
        }
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C4756eyd3OXAZgV eyd3oxazgv = this.Is;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.Is(surfaceTexture);
        }
        return false;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(C4753R7N8DF4OVS r7n8df4ovs) {
    }
}
