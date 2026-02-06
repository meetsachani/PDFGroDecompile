package oOOO0O0O.o0O00oO0;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O0OO0O.OooO0o;

public final class HISPj7KHQ7 implements C3627OooOoo {
    private static final int ESTIMATED_NUMBER_OF_FRAMES = 2;
    private final AnimatedImageDrawable imageDrawable;

    public HISPj7KHQ7(AnimatedImageDrawable animatedImageDrawable) {
        this.imageDrawable = animatedImageDrawable;
    }

    public final void HISPj7KHQ7() {
        this.imageDrawable.stop();
        this.imageDrawable.clearAnimationCallbacks();
    }

    public final Class eyd3OXAZgV() {
        return Drawable.class;
    }

    public final Object get() {
        return this.imageDrawable;
    }

    public final int getSize() {
        return OooO0o.DxDJysLV5r(Bitmap.Config.ARGB_8888) * this.imageDrawable.getIntrinsicHeight() * this.imageDrawable.getIntrinsicWidth() * 2;
    }
}
