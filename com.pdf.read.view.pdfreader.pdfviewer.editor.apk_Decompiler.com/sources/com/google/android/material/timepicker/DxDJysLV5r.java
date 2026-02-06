package com.google.android.material.timepicker;

import android.animation.ValueAnimator;

public final /* synthetic */ class DxDJysLV5r implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ClockHandView o0000OO0;

    public /* synthetic */ DxDJysLV5r(ClockHandView clockHandView) {
        this.o0000OO0 = clockHandView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = ClockHandView.o0000OO0;
        ClockHandView clockHandView = this.o0000OO0;
        clockHandView.getClass();
        clockHandView.cWbN6pumKk(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }
}
