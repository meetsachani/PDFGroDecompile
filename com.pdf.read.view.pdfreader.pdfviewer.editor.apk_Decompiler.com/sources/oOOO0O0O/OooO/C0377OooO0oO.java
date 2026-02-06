package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: oOOO0O0O.OooO.OooO0oO  reason: case insensitive filesystem */
public final class C0377OooO0oO extends AnimatorListenerAdapter {
    public final /* synthetic */ BitmapDrawable o0000OO;
    public final /* synthetic */ ViewGroup o0000OO0;
    public final /* synthetic */ View o0000OOO;
    public final /* synthetic */ float o0000OOo;

    public C0377OooO0oO(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
        this.o0000OO0 = viewGroup;
        this.o0000OO = bitmapDrawable;
        this.o0000OOO = view;
        this.o0000OOo = f;
    }

    public final void onAnimationEnd(Animator animator) {
        Wja3o2vx62 wja3o2vx62 = eyd3OXAZgV.HISPj7KHQ7;
        new HISPj7KHQ7(this.o0000OO0).Wja3o2vx62(this.o0000OO);
        eyd3OXAZgV.HISPj7KHQ7(this.o0000OOO, this.o0000OOo);
    }
}
