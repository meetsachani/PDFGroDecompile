package oOOO0O0O.o0oOoOOo;

import android.view.View;
import android.view.animation.Animation;

/* renamed from: oOOO0O0O.o0oOoOOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6376BsUTWEAMAI implements Animation.AnimationListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ View o0000OOO;

    public C6376BsUTWEAMAI(View view) {
        this.o0000OO = view;
        this.o0000OOO = null;
    }

    private final void HISPj7KHQ7(Animation animation) {
    }

    private final void Wja3o2vx62(Animation animation) {
    }

    private final void eyd3OXAZgV(Animation animation) {
    }

    public final void onAnimationEnd(Animation animation) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.setVisibility(4);
                View view = this.o0000OOO;
                if (view != null) {
                    view.setVisibility(4);
                    return;
                }
                return;
            default:
                View view2 = this.o0000OOO;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
        }
    }

    public final void onAnimationRepeat(Animation animation) {
        int i = this.o0000OO0;
    }

    public final void onAnimationStart(Animation animation) {
        switch (this.o0000OO0) {
            case 0:
                return;
            default:
                this.o0000OO.setVisibility(0);
                return;
        }
    }

    public C6376BsUTWEAMAI(View view, View view2) {
        this.o0000OO = view;
        this.o0000OOO = view2;
    }
}
