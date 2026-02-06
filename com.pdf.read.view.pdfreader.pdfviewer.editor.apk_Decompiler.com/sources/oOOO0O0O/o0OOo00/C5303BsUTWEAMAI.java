package oOOO0O0O.o0Ooo00;

import android.util.Log;
import android.view.ViewGroup;
import oOOO0O0O.o0OoOo00.OooOo00;

/* renamed from: oOOO0O0O.o0Ooo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5303BsUTWEAMAI implements Runnable {
    public final /* synthetic */ C5308OooO0OO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5303BsUTWEAMAI(C5308OooO0OO oooO0OO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0OO;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C5308OooO0OO oooO0OO = this.o0000OO;
                if (oooO0OO.HISPj7KHQ7 != null && oooO0OO.context != null) {
                    int height = OooOo00.HISPj7KHQ7(oooO0OO.context).height();
                    int[] iArr = new int[2];
                    C5307OooO0O0 oooO0O0 = oooO0OO.HISPj7KHQ7;
                    oooO0O0.getLocationInWindow(iArr);
                    int height2 = (height - (oooO0O0.getHeight() + iArr[1])) + ((int) oooO0O0.getTranslationY());
                    if (height2 >= oooO0OO.extraBottomMarginGestureInset) {
                        oooO0OO.appliedBottomMarginGestureInset = oooO0OO.extraBottomMarginGestureInset;
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = oooO0O0.getLayoutParams();
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                        Log.w(C5308OooO0OO.TAG, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        return;
                    }
                    oooO0OO.appliedBottomMarginGestureInset = oooO0OO.extraBottomMarginGestureInset;
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = (oooO0OO.extraBottomMarginGestureInset - height2) + marginLayoutParams.bottomMargin;
                    oooO0O0.requestLayout();
                    return;
                }
                return;
            case 1:
                this.o0000OO.OooOO0();
                return;
            default:
                C5308OooO0OO oooO0OO2 = this.o0000OO;
                C5307OooO0O0 oooO0O02 = oooO0OO2.HISPj7KHQ7;
                if (oooO0O02 != null) {
                    if (oooO0O02.getParent() != null) {
                        oooO0OO2.HISPj7KHQ7.setVisibility(0);
                    }
                    if (oooO0OO2.HISPj7KHQ7.getAnimationMode() == 1) {
                        C5308OooO0OO.Wja3o2vx62(oooO0OO2);
                        return;
                    } else {
                        C5308OooO0OO.eyd3OXAZgV(oooO0OO2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
