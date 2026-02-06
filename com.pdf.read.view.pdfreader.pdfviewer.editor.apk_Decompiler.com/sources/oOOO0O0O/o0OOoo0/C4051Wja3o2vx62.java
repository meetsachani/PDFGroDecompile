package oOOO0O0O.o0OOOo0;

import android.graphics.drawable.Drawable;
import com.google.accompanist.drawablepainter.HISPj7KHQ7;
import com.google.accompanist.drawablepainter.Wja3o2vx62;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OOOo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4051Wja3o2vx62 implements Drawable.Callback {
    public final /* synthetic */ HISPj7KHQ7 o0000OO0;

    public C4051Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = hISPj7KHQ7;
    }

    public final void invalidateDrawable(Drawable drawable) {
        C8255OooO0o0.OooOOO0(drawable, "d");
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        HISPj7KHQ7.OooO00o(hISPj7KHQ7, hISPj7KHQ7.OooO0OO() + 1);
        Drawable OooO0Oo = hISPj7KHQ7.OooO0Oo();
        int i = Wja3o2vx62.HISPj7KHQ7;
        HISPj7KHQ7.OooO0O0(hISPj7KHQ7, (OooO0Oo.getIntrinsicWidth() < 0 || OooO0Oo.getIntrinsicHeight() < 0) ? R7N8DF4OVS.Unspecified : oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM((float) OooO0Oo.getIntrinsicWidth(), (float) OooO0Oo.getIntrinsicHeight()));
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(drawable, "d");
        C8255OooO0o0.OooOOO0(runnable, "what");
        Wja3o2vx62.HISPj7KHQ7().postAtTime(runnable, j);
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C8255OooO0o0.OooOOO0(drawable, "d");
        C8255OooO0o0.OooOOO0(runnable, "what");
        Wja3o2vx62.HISPj7KHQ7().removeCallbacks(runnable);
    }
}
