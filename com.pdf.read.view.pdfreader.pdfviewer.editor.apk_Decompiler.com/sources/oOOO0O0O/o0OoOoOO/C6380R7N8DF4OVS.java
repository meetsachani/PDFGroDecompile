package oOOO0O0O.o0oOoOOo;

import android.view.View;
import android.view.animation.Animation;
import oOOO0O0O.o000Oooo.C1531OooOoo0;

/* renamed from: oOOO0O0O.o0oOoOOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6380R7N8DF4OVS implements Animation.AnimationListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6380R7N8DF4OVS(int i, View view) {
        this.o0000OO0 = i;
        this.o0000OO = view;
    }

    private final void DxDJysLV5r(Animation animation) {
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
                return;
            case 1:
                this.o0000OO.setVisibility(4);
                return;
            default:
                View view = this.o0000OO;
                view.post(new C1531OooOoo0(3, view));
                return;
        }
    }

    public final void onAnimationRepeat(Animation animation) {
        switch (this.o0000OO0) {
            case 0:
            case 1:
                return;
            default:
                if (!this.o0000OO.isAttachedToWindow() && animation != null) {
                    animation.cancel();
                    return;
                }
                return;
        }
    }

    public final void onAnimationStart(Animation animation) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.setVisibility(0);
                return;
            case 1:
                return;
            default:
                if (!this.o0000OO.isAttachedToWindow() && animation != null) {
                    animation.cancel();
                    return;
                }
                return;
        }
    }
}
