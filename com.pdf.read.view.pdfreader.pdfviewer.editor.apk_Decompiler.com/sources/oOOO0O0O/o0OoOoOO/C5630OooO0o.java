package oOOO0O0O.o0oOoOoo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0o  reason: case insensitive filesystem */
public final class C5630OooO0o extends AnimatorListenerAdapter {
    public final /* synthetic */ TextView o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ TextView o0000OOo;
    public final /* synthetic */ C5633OooO0oo o0000Oo0;

    public C5630OooO0o(C5633OooO0oo oooO0oo, int i, TextView textView, int i2, TextView textView2) {
        this.o0000Oo0 = oooO0oo;
        this.o0000OO0 = i;
        this.o0000OO = textView;
        this.o0000OOO = i2;
        this.o0000OOo = textView2;
    }

    public final void onAnimationEnd(Animator animator) {
        C5633OooO0oo oooO0oo = this.o0000Oo0;
        oooO0oo.captionDisplayed = this.o0000OO0;
        oooO0oo.captionAnimator = null;
        TextView textView = this.o0000OO;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.o0000OOO == 1 && oooO0oo.errorView != null) {
                oooO0oo.errorView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.o0000OOo;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    public final void onAnimationStart(Animator animator) {
        TextView textView = this.o0000OOo;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
