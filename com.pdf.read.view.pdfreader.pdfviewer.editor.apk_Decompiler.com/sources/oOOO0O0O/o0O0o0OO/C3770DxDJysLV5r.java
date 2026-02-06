package oOOO0O0O.o0O0O0oo;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import oOOO0O0O.o0ooO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O0O0oo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C3770DxDJysLV5r extends C3772OooO00o {
    @Nullable
    private Animatable animatable;

    public abstract void HISPj7KHQ7(Object obj);

    public final void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable2 = this.animatable;
        if (animatable2 != null) {
            animatable2.stop();
        }
        HISPj7KHQ7((Object) null);
        this.animatable = null;
        ((ImageView) this.o0000OO0).setImageDrawable(drawable);
    }

    public final void onLoadFailed(Drawable drawable) {
        HISPj7KHQ7((Object) null);
        this.animatable = null;
        ((ImageView) this.o0000OO0).setImageDrawable(drawable);
    }

    public final void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        HISPj7KHQ7((Object) null);
        this.animatable = null;
        ((ImageView) this.o0000OO0).setImageDrawable(drawable);
    }

    public final void onResourceReady(Object obj, Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7(obj);
        if (obj instanceof Animatable) {
            Animatable animatable2 = (Animatable) obj;
            this.animatable = animatable2;
            animatable2.start();
            return;
        }
        this.animatable = null;
    }

    public final void onStart() {
        Animatable animatable2 = this.animatable;
        if (animatable2 != null) {
            animatable2.start();
        }
    }

    public final void onStop() {
        Animatable animatable2 = this.animatable;
        if (animatable2 != null) {
            animatable2.stop();
        }
    }
}
