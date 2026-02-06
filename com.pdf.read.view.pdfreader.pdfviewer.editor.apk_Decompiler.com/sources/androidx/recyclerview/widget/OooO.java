package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

public final class OooO {
    private boolean mChanged = false;
    private int mConsecutiveUpdates = 0;
    private int mDuration = Integer.MIN_VALUE;
    private int mDx = 0;
    private int mDy = 0;
    private Interpolator mInterpolator = null;
    private int mJumpToPosition = -1;

    public final void DxDJysLV5r(int i, int i2, Interpolator interpolator, int i3) {
        this.mDx = i;
        this.mDy = i2;
        this.mDuration = i3;
        this.mInterpolator = interpolator;
        this.mChanged = true;
    }

    public final boolean HISPj7KHQ7() {
        return this.mJumpToPosition >= 0;
    }

    public final void Wja3o2vx62(int i) {
        this.mJumpToPosition = i;
    }

    public final void eyd3OXAZgV(RecyclerView recyclerView) {
        int i = this.mJumpToPosition;
        if (i >= 0) {
            this.mJumpToPosition = -1;
            recyclerView.jumpToPositionForSmoothScroller(i);
            this.mChanged = false;
        } else if (this.mChanged) {
            Interpolator interpolator = this.mInterpolator;
            if (interpolator == null || this.mDuration >= 1) {
                int i2 = this.mDuration;
                if (i2 >= 1) {
                    recyclerView.mViewFlinger.eyd3OXAZgV(this.mDx, this.mDy, interpolator, i2);
                    int i3 = this.mConsecutiveUpdates + 1;
                    this.mConsecutiveUpdates = i3;
                    if (i3 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.mChanged = false;
                    return;
                }
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        } else {
            this.mConsecutiveUpdates = 0;
        }
    }
}
