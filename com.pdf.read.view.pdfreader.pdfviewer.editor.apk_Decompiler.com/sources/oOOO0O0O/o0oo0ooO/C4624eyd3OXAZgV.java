package oOOO0O0O.o0Oo0OOo;

import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;

/* renamed from: oOOO0O0O.o0Oo0OOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4624eyd3OXAZgV implements Runnable {
    private boolean aspectRatioMismatch;
    private boolean isScheduled;
    private float naturalAspectRatio;
    public final /* synthetic */ AspectRatioFrameLayout o0000OO0;
    private float targetAspectRatio;

    public C4624eyd3OXAZgV(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.o0000OO0 = aspectRatioFrameLayout;
    }

    public final void HISPj7KHQ7(float f, float f2, boolean z) {
        this.targetAspectRatio = f;
        this.naturalAspectRatio = f2;
        this.aspectRatioMismatch = z;
        if (!this.isScheduled) {
            this.isScheduled = true;
            this.o0000OO0.post(this);
        }
    }

    public final void run() {
        this.isScheduled = false;
        int i = AspectRatioFrameLayout.o0000OO0;
        this.o0000OO0.getClass();
    }
}
