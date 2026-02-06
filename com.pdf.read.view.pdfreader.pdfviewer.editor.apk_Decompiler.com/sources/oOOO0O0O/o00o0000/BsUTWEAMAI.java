package oOOO0O0O.o00o0000;

import android.graphics.PointF;
import android.view.View;

public final class BsUTWEAMAI {
    private int mBottom;
    private int mBottomRightCalls;
    private int mLeft;
    private int mRight;
    private int mTop;
    private int mTopLeftCalls;
    private final View mView;

    public BsUTWEAMAI(View view) {
        this.mView = view;
    }

    public final void HISPj7KHQ7(PointF pointF) {
        this.mRight = Math.round(pointF.x);
        int round = Math.round(pointF.y);
        this.mBottom = round;
        int i = this.mBottomRightCalls + 1;
        this.mBottomRightCalls = i;
        if (this.mTopLeftCalls == i) {
            C2678OooOoO.DxDJysLV5r(this.mView, this.mLeft, this.mTop, this.mRight, round);
            this.mTopLeftCalls = 0;
            this.mBottomRightCalls = 0;
        }
    }

    public final void Wja3o2vx62(PointF pointF) {
        this.mLeft = Math.round(pointF.x);
        int round = Math.round(pointF.y);
        this.mTop = round;
        int i = this.mTopLeftCalls + 1;
        this.mTopLeftCalls = i;
        if (i == this.mBottomRightCalls) {
            C2678OooOoO.DxDJysLV5r(this.mView, this.mLeft, round, this.mRight, this.mBottom);
            this.mTopLeftCalls = 0;
            this.mBottomRightCalls = 0;
        }
    }
}
