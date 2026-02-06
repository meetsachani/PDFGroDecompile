package oOOO0O0O.o00o000;

import android.graphics.drawable.Drawable;

/* renamed from: oOOO0O0O.o00o000.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2648DxDJysLV5r implements Drawable.Callback {
    public final /* synthetic */ C2662cWbN6pumKk o0000OO0;

    public C2648DxDJysLV5r(C2662cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void invalidateDrawable(Drawable drawable) {
        this.o0000OO0.invalidateSelf();
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.o0000OO0.scheduleSelf(runnable, j);
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.o0000OO0.unscheduleSelf(runnable);
    }
}
