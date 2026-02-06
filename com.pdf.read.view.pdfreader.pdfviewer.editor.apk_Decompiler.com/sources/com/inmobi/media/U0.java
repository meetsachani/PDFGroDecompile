package com.inmobi.media;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class U0 extends Animatable2.AnimationCallback {
    public final /* synthetic */ V0 a;

    public U0(V0 v0) {
        this.a = v0;
    }

    public final void onAnimationEnd(Drawable drawable) {
        C8255OooO0o0.OooOOO0(drawable, "drawable");
        super.onAnimationEnd(drawable);
        this.a.e();
    }

    public final void onAnimationStart(Drawable drawable) {
        C8255OooO0o0.OooOOO0(drawable, "drawable");
        super.onAnimationStart(drawable);
    }
}
