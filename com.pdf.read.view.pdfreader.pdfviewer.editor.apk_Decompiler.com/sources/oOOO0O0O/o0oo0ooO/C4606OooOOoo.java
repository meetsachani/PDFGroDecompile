package oOOO0O0O.o0Oo0OOo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOOoo  reason: case insensitive filesystem */
public final class C4606OooOOoo extends AnimatorListenerAdapter {
    public final /* synthetic */ C4607OooOo0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4606OooOOoo(C4607OooOo0 oooOo0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOo0;
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C4607OooOo0 oooOo0 = this.o0000OO;
                if (oooOo0.controlsBackground != null) {
                    oooOo0.controlsBackground.setVisibility(4);
                }
                if (oooOo0.centerControls != null) {
                    oooOo0.centerControls.setVisibility(4);
                }
                if (oooOo0.minimalControls != null) {
                    oooOo0.minimalControls.setVisibility(4);
                    return;
                }
                return;
            case 2:
                this.o0000OO.OooOoO(0);
                return;
            case 3:
                this.o0000OO.OooOoO(0);
                return;
            case 4:
                C4607OooOo0 oooOo02 = this.o0000OO;
                if (oooOo02.basicControls != null) {
                    oooOo02.basicControls.setVisibility(4);
                    return;
                }
                return;
            case 5:
                C4607OooOo0 oooOo03 = this.o0000OO;
                if (oooOo03.extraControlsScrollView != null) {
                    oooOo03.extraControlsScrollView.setVisibility(4);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C4607OooOo0 oooOo0 = this.o0000OO;
                if ((oooOo0.timeBar instanceof C4620R7N8DF4OVS) && !oooOo0.isMinimalMode) {
                    ((C4620R7N8DF4OVS) oooOo0.timeBar).DxDJysLV5r();
                    return;
                }
                return;
            case 1:
                C4607OooOo0 oooOo02 = this.o0000OO;
                int i = 0;
                if (oooOo02.controlsBackground != null) {
                    oooOo02.controlsBackground.setVisibility(0);
                }
                if (oooOo02.centerControls != null) {
                    oooOo02.centerControls.setVisibility(0);
                }
                if (oooOo02.minimalControls != null) {
                    ViewGroup OooO0OO = oooOo02.minimalControls;
                    if (!oooOo02.isMinimalMode) {
                        i = 4;
                    }
                    OooO0OO.setVisibility(i);
                }
                if ((oooOo02.timeBar instanceof C4620R7N8DF4OVS) && !oooOo02.isMinimalMode) {
                    ((C4620R7N8DF4OVS) oooOo02.timeBar).OyIbF7L6XB();
                    return;
                }
                return;
            case 2:
                this.o0000OO.OooOoO(4);
                return;
            case 3:
                this.o0000OO.OooOoO(4);
                return;
            case 4:
                C4607OooOo0 oooOo03 = this.o0000OO;
                if (oooOo03.extraControlsScrollView != null) {
                    oooOo03.extraControlsScrollView.setVisibility(0);
                    oooOo03.extraControlsScrollView.setTranslationX((float) oooOo03.extraControlsScrollView.getWidth());
                    oooOo03.extraControlsScrollView.scrollTo(oooOo03.extraControlsScrollView.getWidth(), 0);
                    return;
                }
                return;
            default:
                C4607OooOo0 oooOo04 = this.o0000OO;
                if (oooOo04.basicControls != null) {
                    oooOo04.basicControls.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
