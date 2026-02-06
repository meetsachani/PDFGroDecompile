package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

public final class Wja3o2vx62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView o0000OO0;

    public Wja3o2vx62(ClockFaceView clockFaceView) {
        this.o0000OO0 = clockFaceView;
    }

    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.o0000OO0;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        clockFaceView.OooO0o(((clockFaceView.getHeight() / 2) - clockFaceView.clockHandView.DxDJysLV5r()) - clockFaceView.clockHandPadding);
        return true;
    }
}
