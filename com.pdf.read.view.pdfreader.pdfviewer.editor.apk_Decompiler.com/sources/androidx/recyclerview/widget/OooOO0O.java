package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public final class OooOO0O implements Runnable {
    private boolean mEatRunOnAnimationRequest = false;
    private int mLastFlingX;
    private int mLastFlingY;
    private boolean mReSchedulePostAnimationCallback = false;
    public Interpolator o0000OO;
    public OverScroller o0000OO0;
    public final /* synthetic */ RecyclerView o0000OOO;

    public OooOO0O(RecyclerView recyclerView) {
        this.o0000OOO = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.o0000OO = interpolator;
        this.o0000OO0 = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void HISPj7KHQ7(int i, int i2) {
        RecyclerView recyclerView = this.o0000OOO;
        recyclerView.setScrollState(2);
        this.mLastFlingY = 0;
        this.mLastFlingX = 0;
        Interpolator interpolator = this.o0000OO;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.o0000OO = interpolator2;
            this.o0000OO0 = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.o0000OO0.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        Wja3o2vx62();
    }

    public final void Wja3o2vx62() {
        if (this.mEatRunOnAnimationRequest) {
            this.mReSchedulePostAnimationCallback = true;
            return;
        }
        RecyclerView recyclerView = this.o0000OOO;
        recyclerView.removeCallbacks(this);
        int i = C1550OoooOo0.HISPj7KHQ7;
        recyclerView.postOnAnimation(this);
    }

    public final void eyd3OXAZgV(int i, int i2, Interpolator interpolator, int i3) {
        RecyclerView recyclerView = this.o0000OOO;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((((float) abs) / ((float) width)) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.o0000OO != interpolator) {
            this.o0000OO = interpolator;
            this.o0000OO0 = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.mLastFlingY = 0;
        this.mLastFlingX = 0;
        recyclerView.setScrollState(2);
        this.o0000OO0.startScroll(0, 0, i, i2, i4);
        Wja3o2vx62();
    }

    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.o0000OOO;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.o0000OO0.abortAnimation();
            return;
        }
        this.mReSchedulePostAnimationCallback = false;
        this.mEatRunOnAnimationRequest = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.o0000OO0;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            this.mLastFlingX = currX;
            this.mLastFlingY = currY;
            int consumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(currX - this.mLastFlingX);
            int consumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(currY - this.mLastFlingY);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr, (int[]) null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                consumeFlingInHorizontalStretch -= iArr2[0];
                consumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i5 = iArr4[0];
                int i6 = iArr4[1];
                int i7 = consumeFlingInHorizontalStretch - i5;
                int i8 = consumeFlingInVerticalStretch - i6;
                OooOO0 oooOO0 = recyclerView.mLayout.mSmoothScroller;
                if (oooOO0 != null && !oooOO0.isPendingInitialRun() && oooOO0.isRunning()) {
                    int Wja3o2vx62 = recyclerView.mState.Wja3o2vx62();
                    if (Wja3o2vx62 == 0) {
                        oooOO0.stop();
                    } else if (oooOO0.getTargetPosition() >= Wja3o2vx62) {
                        oooOO0.setTargetPosition(Wja3o2vx62 - 1);
                        oooOO0.onAnimation(i5, i6);
                    } else {
                        oooOO0.onAnimation(i5, i6);
                    }
                }
                i4 = i6;
                i3 = i5;
                i2 = i7;
                i = i8;
            } else {
                i2 = consumeFlingInHorizontalStretch;
                i = consumeFlingInVerticalStretch;
                i4 = 0;
                i3 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i3, i4, i2, i, (int[]) null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i9 = i2 - iArr6[0];
            int i10 = i - iArr6[1];
            if (!(i3 == 0 && i4 == 0)) {
                recyclerView.dispatchOnScrolled(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i9 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i10 != 0));
            OooOO0 oooOO02 = recyclerView.mLayout.mSmoothScroller;
            if ((oooOO02 == null || !oooOO02.isPendingInitialRun()) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i11 = i9 < 0 ? -currVelocity : i9 > 0 ? currVelocity : 0;
                    if (i10 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i10 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i11, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    BsUTWEAMAI bsUTWEAMAI = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = bsUTWEAMAI.eyd3OXAZgV;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    bsUTWEAMAI.DxDJysLV5r = 0;
                }
            } else {
                Wja3o2vx62();
                R7N8DF4OVS r7n8df4ovs = recyclerView.mGapWorker;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.HISPj7KHQ7(recyclerView, i3, i4);
                }
            }
        }
        OooOO0 oooOO03 = recyclerView.mLayout.mSmoothScroller;
        if (oooOO03 != null && oooOO03.isPendingInitialRun()) {
            oooOO03.onAnimation(0, 0);
        }
        this.mEatRunOnAnimationRequest = false;
        if (this.mReSchedulePostAnimationCallback) {
            recyclerView.removeCallbacks(this);
            int i12 = C1550OoooOo0.HISPj7KHQ7;
            recyclerView.postOnAnimation(this);
            return;
        }
        recyclerView.setScrollState(0);
        recyclerView.stopNestedScroll(1);
    }
}
