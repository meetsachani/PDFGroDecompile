package oOOO0O0O.OooOooo;

import android.graphics.PointF;
import android.os.Parcelable;
import android.supportv1.v7.widget.LinearLayoutManager$SavedState;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.Oooo  reason: case insensitive filesystem */
public abstract class C0531Oooo extends C0554OooooOo {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C0536Oooo0o mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C0538Oooo0oO mLayoutChunkResult;
    private C0539Oooo0oo mLayoutState;
    int mOrientation = 1;
    C0547OoooOo0 mOrientationHelper;
    LinearLayoutManager$SavedState mPendingSavedState = null;
    int mPendingScrollPosition = -1;
    int mPendingScrollPositionOffset = Integer.MIN_VALUE;
    private boolean mRecycleChildrenOnDetach;
    private boolean mReverseLayout = false;
    boolean mShouldReverseLayout = false;
    private boolean mSmoothScrollbarEnabled = true;
    private boolean mStackFromEnd = false;

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.OooOooo.Oooo0o, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OooOooo.Oooo0oO, java.lang.Object] */
    public C0531Oooo(int i) {
        ? obj = new Object();
        obj.eyd3OXAZgV = -1;
        obj.HISPj7KHQ7 = Integer.MIN_VALUE;
        obj.Wja3o2vx62 = false;
        this.mAnchorInfo = obj;
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        setOrientation(i);
        setReverseLayout(false);
    }

    public final void BsUTWEAMAI(boolean z) {
        int i;
        int i2;
        if (this.mShouldReverseLayout) {
            i2 = getChildCount();
            i = 0;
        } else {
            i = getChildCount() - 1;
            i2 = -1;
        }
        findOneVisibleChild(i, i2, z, true);
    }

    public final void DxDJysLV5r() {
        if (getChildCount() != 0) {
            ensureLayoutState();
            R7N8DF4OVS(!this.mSmoothScrollbarEnabled);
            BsUTWEAMAI(!this.mSmoothScrollbarEnabled);
            if (getChildCount() != 0) {
                throw null;
            }
        }
    }

    public final void OooO00o(int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                while (true) {
                    i2--;
                    if (i2 >= i) {
                        removeAndRecycleViewAt(i2, (C0557OoooooO) null);
                    } else {
                        return;
                    }
                }
            } else {
                while (i > i2) {
                    removeAndRecycleViewAt(i, (C0557OoooooO) null);
                    i--;
                }
            }
        }
    }

    public final void OooO0O0() {
        this.mShouldReverseLayout = (this.mOrientation == 1 || !isLayoutRTL()) ? this.mReverseLayout : !this.mReverseLayout;
    }

    public final void OooO0OO(int i, int i2, boolean z) {
        int i3;
        this.mLayoutState.DxDJysLV5r = resolveIsInfinite();
        this.mLayoutState.eyd3OXAZgV = getExtraLayoutSpace((o0OoOo0) null);
        C0539Oooo0oo oooo0oo = this.mLayoutState;
        oooo0oo.R7N8DF4OVS = i;
        int i4 = -1;
        if (i == 1) {
            oooo0oo.eyd3OXAZgV = this.mOrientationHelper.R7N8DF4OVS() + oooo0oo.eyd3OXAZgV;
            View cWbN6pumKk = cWbN6pumKk();
            C0539Oooo0oo oooo0oo2 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = 1;
            }
            oooo0oo2.BsUTWEAMAI = i4;
            oooo0oo2.Wja3o2vx62 = getPosition(cWbN6pumKk) + this.mLayoutState.BsUTWEAMAI;
            this.mOrientationHelper.HISPj7KHQ7(cWbN6pumKk);
            i3 = this.mOrientationHelper.HISPj7KHQ7(cWbN6pumKk) - this.mOrientationHelper.BsUTWEAMAI();
        } else {
            View SJowARcXwM = SJowARcXwM();
            C0539Oooo0oo oooo0oo3 = this.mLayoutState;
            oooo0oo3.eyd3OXAZgV = this.mOrientationHelper.SJowARcXwM() + oooo0oo3.eyd3OXAZgV;
            C0539Oooo0oo oooo0oo4 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = 1;
            }
            oooo0oo4.BsUTWEAMAI = i4;
            oooo0oo4.Wja3o2vx62 = getPosition(SJowARcXwM) + this.mLayoutState.BsUTWEAMAI;
            this.mOrientationHelper.eyd3OXAZgV(SJowARcXwM);
            i3 = (-this.mOrientationHelper.eyd3OXAZgV(SJowARcXwM)) + this.mOrientationHelper.SJowARcXwM();
        }
        C0539Oooo0oo oooo0oo5 = this.mLayoutState;
        oooo0oo5.HISPj7KHQ7 = i2;
        if (z) {
            oooo0oo5.HISPj7KHQ7 = i2 - i3;
        }
        oooo0oo5.SJowARcXwM = i3;
    }

    public final void OyIbF7L6XB() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.eyd3OXAZgV(childAt));
        }
        Log.d(TAG, "==============");
    }

    public final void R7N8DF4OVS(boolean z) {
        int i;
        int i2;
        if (this.mShouldReverseLayout) {
            i2 = getChildCount() - 1;
            i = -1;
        } else {
            i = getChildCount();
            i2 = 0;
        }
        findOneVisibleChild(i2, i, z, true);
    }

    public final View SJowARcXwM() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public final void Wja3o2vx62() {
        if (getChildCount() != 0) {
            ensureLayoutState();
            R7N8DF4OVS(!this.mSmoothScrollbarEnabled);
            BsUTWEAMAI(!this.mSmoothScrollbarEnabled);
            if (getChildCount() != 0) {
                throw null;
            }
        }
    }

    public void assertNotInLayoutOrScroll(String str) {
    }

    public final View cWbN6pumKk() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public void collectAdjacentPrefetchPositions(int i, int i2, o0OoOo0 o0oooo0, C0552OooooO0 oooooO0) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            OooO0OO(i > 0 ? 1 : -1, Math.abs(i), true);
            collectPrefetchPositionsForLayoutState(o0oooo0, this.mLayoutState, oooooO0);
        }
    }

    public void collectInitialPrefetchPositions(int i, C0552OooooO0 oooooO0) {
        int i2;
        boolean z;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.mPendingSavedState;
        int i3 = -1;
        if (linearLayoutManager$SavedState == null || (i2 = linearLayoutManager$SavedState.o0000OOO) < 0) {
            OooO0O0();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = linearLayoutManager$SavedState.o0000OO0;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            oooooO0.HISPj7KHQ7();
            i2 += i3;
        }
    }

    public void collectPrefetchPositionsForLayoutState(o0OoOo0 o0oooo0, C0539Oooo0oo oooo0oo, C0552OooooO0 oooooO0) {
        if (oooo0oo.Wja3o2vx62 >= 0) {
            throw null;
        }
    }

    public int computeHorizontalScrollExtent(o0OoOo0 o0oooo0) {
        Wja3o2vx62();
        return 0;
    }

    public int computeHorizontalScrollOffset(o0OoOo0 o0oooo0) {
        eyd3OXAZgV();
        return 0;
    }

    public int computeHorizontalScrollRange(o0OoOo0 o0oooo0) {
        DxDJysLV5r();
        return 0;
    }

    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.mShouldReverseLayout) {
            i2 = -1;
        }
        return this.mOrientation == 0 ? new PointF((float) i2, 0.0f) : new PointF(0.0f, (float) i2);
    }

    public int computeVerticalScrollExtent(o0OoOo0 o0oooo0) {
        Wja3o2vx62();
        return 0;
    }

    public int computeVerticalScrollOffset(o0OoOo0 o0oooo0) {
        eyd3OXAZgV();
        return 0;
    }

    public int computeVerticalScrollRange(o0OoOo0 o0oooo0) {
        DxDJysLV5r();
        return 0;
    }

    public int convertFocusDirectionToLayoutDirection(int i) {
        if (i == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.mOrientation == 1 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i != 2) {
            return Integer.MIN_VALUE;
        }
        return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooOooo.Oooo0oo, java.lang.Object] */
    public C0539Oooo0oo createLayoutState() {
        ? obj = new Object();
        obj.cWbN6pumKk = true;
        obj.eyd3OXAZgV = 0;
        return obj;
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public final void eyd3OXAZgV() {
        if (getChildCount() != 0) {
            ensureLayoutState();
            R7N8DF4OVS(!this.mSmoothScrollbarEnabled);
            BsUTWEAMAI(!this.mSmoothScrollbarEnabled);
            if (getChildCount() != 0) {
                throw null;
            }
        }
    }

    public int fill(C0557OoooooO ooooooO, C0539Oooo0oo oooo0oo, o0OoOo0 o0oooo0, boolean z) {
        int i = oooo0oo.HISPj7KHQ7;
        int i2 = oooo0oo.SJowARcXwM;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                oooo0oo.SJowARcXwM = i2 + i;
            }
            if (oooo0oo.cWbN6pumKk && !oooo0oo.DxDJysLV5r) {
                int i3 = oooo0oo.R7N8DF4OVS;
                int i4 = oooo0oo.SJowARcXwM;
                if (i3 == -1) {
                    int childCount = getChildCount();
                    if (i4 >= 0) {
                        int DxDJysLV5r = this.mOrientationHelper.DxDJysLV5r() - i4;
                        if (this.mShouldReverseLayout) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= childCount) {
                                    break;
                                }
                                View childAt = getChildAt(i5);
                                if (this.mOrientationHelper.eyd3OXAZgV(childAt) < DxDJysLV5r || this.mOrientationHelper.OooO0O0(childAt) < DxDJysLV5r) {
                                    OooO00o(0, i5);
                                } else {
                                    i5++;
                                }
                            }
                            OooO00o(0, i5);
                        } else {
                            int i6 = childCount - 1;
                            int i7 = i6;
                            while (true) {
                                if (i7 < 0) {
                                    break;
                                }
                                View childAt2 = getChildAt(i7);
                                if (this.mOrientationHelper.eyd3OXAZgV(childAt2) < DxDJysLV5r || this.mOrientationHelper.OooO0O0(childAt2) < DxDJysLV5r) {
                                    OooO00o(i6, i7);
                                } else {
                                    i7--;
                                }
                            }
                            OooO00o(i6, i7);
                        }
                    }
                } else if (i4 >= 0) {
                    int childCount2 = getChildCount();
                    if (!this.mShouldReverseLayout) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= childCount2) {
                                break;
                            }
                            View childAt3 = getChildAt(i8);
                            if (this.mOrientationHelper.HISPj7KHQ7(childAt3) > i4 || this.mOrientationHelper.OooO00o(childAt3) > i4) {
                                OooO00o(0, i8);
                            } else {
                                i8++;
                            }
                        }
                    } else {
                        int i9 = childCount2 - 1;
                        int i10 = i9;
                        while (true) {
                            if (i10 < 0) {
                                break;
                            }
                            View childAt4 = getChildAt(i10);
                            if (this.mOrientationHelper.HISPj7KHQ7(childAt4) > i4 || this.mOrientationHelper.OooO00o(childAt4) > i4) {
                                OooO00o(i9, i10);
                            } else {
                                i10--;
                            }
                        }
                    }
                }
            }
        }
        int i11 = oooo0oo.HISPj7KHQ7;
        int i12 = oooo0oo.eyd3OXAZgV + i11;
        if ((!oooo0oo.DxDJysLV5r && i12 <= 0) || oooo0oo.Wja3o2vx62 < 0) {
            return i - i11;
        }
        throw null;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if (i2 <= i && i2 >= i) {
            return getChildAt(i);
        }
        if (this.mOrientationHelper.eyd3OXAZgV(getChildAt(i)) < this.mOrientationHelper.SJowARcXwM()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).HISPj7KHQ7(i, i2, i4, i3);
    }

    public View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        ensureLayoutState();
        int i3 = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).HISPj7KHQ7(i, i2, i4, i3);
    }

    public View findReferenceChild(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, int i, int i2, int i3) {
        ensureLayoutState();
        this.mOrientationHelper.SJowARcXwM();
        this.mOrientationHelper.BsUTWEAMAI();
        int i4 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position < 0 || position >= i3) {
                i += i4;
            } else {
                ((C0556Oooooo0) childAt.getLayoutParams()).getClass();
                throw null;
            }
        }
        return null;
    }

    public View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i) {
                return childAt;
            }
        }
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            o00O0O.HISPj7KHQ7(getChildAt(i2));
        }
        return null;
    }

    public C0556Oooooo0 generateDefaultLayoutParams() {
        return new C0556Oooooo0();
    }

    public int getExtraLayoutSpace(o0OoOo0 o0oooo0) {
        throw null;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, C0539Oooo0oo oooo0oo, C0538Oooo0oO oooo0oO) {
        oooo0oo.getClass();
        throw null;
    }

    public void onAnchorReady(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, C0536Oooo0o oooo0o, int i) {
    }

    public void onDetachedFromWindow(o00O0O o00o0o, C0557OoooooO ooooooO) {
        onDetachedFromWindow(o00o0o);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(ooooooO);
            throw null;
        }
    }

    public View onFocusSearchFailed(View view, int i, C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        int convertFocusDirectionToLayoutDirection;
        OooO0O0();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        ensureLayoutState();
        OooO0OO(convertFocusDirectionToLayoutDirection, (int) (((float) this.mOrientationHelper.OyIbF7L6XB()) * MAX_SCROLL_FACTOR), false);
        C0539Oooo0oo oooo0oo = this.mLayoutState;
        oooo0oo.SJowARcXwM = Integer.MIN_VALUE;
        oooo0oo.cWbN6pumKk = false;
        fill(ooooooO, oooo0oo, o0oooo0, true);
        View findOnePartiallyOrCompletelyInvisibleChild = convertFocusDirectionToLayoutDirection == -1 ? this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
        View SJowARcXwM = convertFocusDirectionToLayoutDirection == -1 ? SJowARcXwM() : cWbN6pumKk();
        if (!SJowARcXwM.hasFocusable()) {
            return findOnePartiallyOrCompletelyInvisibleChild;
        }
        if (findOnePartiallyOrCompletelyInvisibleChild == null) {
            return null;
        }
        return SJowARcXwM;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        throw null;
    }

    public void onLayoutChildren(C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        int i;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.mPendingSavedState;
        if (linearLayoutManager$SavedState == null && this.mPendingScrollPosition == -1) {
            if (linearLayoutManager$SavedState != null && (i = linearLayoutManager$SavedState.o0000OOO) >= 0) {
                this.mPendingScrollPosition = i;
            }
            ensureLayoutState();
            this.mLayoutState.cWbN6pumKk = false;
            OooO0O0();
            getFocusedChild();
            C0536Oooo0o oooo0o = this.mAnchorInfo;
            oooo0o.getClass();
            oooo0o.eyd3OXAZgV = -1;
            oooo0o.HISPj7KHQ7 = Integer.MIN_VALUE;
            oooo0o.Wja3o2vx62 = false;
            this.mAnchorInfo.Wja3o2vx62 = this.mShouldReverseLayout ^ this.mStackFromEnd;
            throw null;
        }
        throw null;
    }

    public void onLayoutCompleted(o0OoOo0 o0oooo0) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        C0536Oooo0o oooo0o = this.mAnchorInfo;
        oooo0o.eyd3OXAZgV = -1;
        oooo0o.HISPj7KHQ7 = Integer.MIN_VALUE;
        oooo0o.Wja3o2vx62 = false;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof LinearLayoutManager$SavedState) {
            this.mPendingSavedState = (LinearLayoutManager$SavedState) parcelable;
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, java.lang.Object, android.supportv1.v7.widget.LinearLayoutManager$SavedState] */
    /* JADX WARNING: type inference failed for: r1v9, types: [android.os.Parcelable, java.lang.Object, android.supportv1.v7.widget.LinearLayoutManager$SavedState] */
    public Parcelable onSaveInstanceState() {
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.mPendingSavedState;
        if (linearLayoutManager$SavedState != null) {
            ? obj = new Object();
            obj.o0000OOO = linearLayoutManager$SavedState.o0000OOO;
            obj.o0000OO = linearLayoutManager$SavedState.o0000OO;
            obj.o0000OO0 = linearLayoutManager$SavedState.o0000OO0;
            return obj;
        }
        ? obj2 = new Object();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            obj2.o0000OO0 = z;
            if (z) {
                View cWbN6pumKk = cWbN6pumKk();
                obj2.o0000OO = this.mOrientationHelper.BsUTWEAMAI() - this.mOrientationHelper.HISPj7KHQ7(cWbN6pumKk);
                obj2.o0000OOO = getPosition(cWbN6pumKk);
            } else {
                View SJowARcXwM = SJowARcXwM();
                obj2.o0000OOO = getPosition(SJowARcXwM);
                obj2.o0000OO = this.mOrientationHelper.eyd3OXAZgV(SJowARcXwM) - this.mOrientationHelper.SJowARcXwM();
            }
        } else {
            obj2.o0000OOO = -1;
        }
        return obj2;
    }

    public void prepareForDrop(View view, View view2, int i, int i2) {
        int i3;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        OooO0O0();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        boolean z = position < position2 ? true : true;
        if (this.mShouldReverseLayout) {
            if (z) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.BsUTWEAMAI() - (this.mOrientationHelper.Wja3o2vx62(view) + this.mOrientationHelper.eyd3OXAZgV(view2)));
                return;
            }
            i3 = this.mOrientationHelper.BsUTWEAMAI() - this.mOrientationHelper.HISPj7KHQ7(view2);
        } else if (z) {
            i3 = this.mOrientationHelper.eyd3OXAZgV(view2);
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.HISPj7KHQ7(view2) - this.mOrientationHelper.Wja3o2vx62(view));
            return;
        }
        scrollToPositionWithOffset(position2, i3);
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.cWbN6pumKk() == 0 && this.mOrientationHelper.DxDJysLV5r() == 0;
    }

    public int scrollBy(int i, C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.mLayoutState.cWbN6pumKk = true;
        ensureLayoutState();
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        OooO0OO(i2, abs, true);
        C0539Oooo0oo oooo0oo = this.mLayoutState;
        int fill = fill(ooooooO, oooo0oo, o0oooo0, false) + oooo0oo.SJowARcXwM;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i = i2 * fill;
        }
        this.mOrientationHelper.OooO0OO(-i);
        this.mLayoutState.getClass();
        return i;
    }

    public int scrollHorizontallyBy(int i, C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, ooooooO, o0oooo0);
    }

    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.mPendingSavedState;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.o0000OOO = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.mPendingSavedState;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.o0000OOO = -1;
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i, C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, ooooooO, o0oooo0);
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public void setOrientation(int i) {
        C0546OoooOOo ooooOOo;
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i != this.mOrientation || this.mOrientationHelper == null) {
                if (i == 0) {
                    ooooOOo = new C0546OoooOOo(this, 0);
                } else if (i == 1) {
                    ooooOOo = new C0546OoooOOo(this, 1);
                } else {
                    throw new IllegalArgumentException("invalid orientation");
                }
                this.mOrientationHelper = ooooOOo;
                this.mAnchorInfo.getClass();
                this.mOrientation = i;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO(i, "invalid orientation:").toString());
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll((String) null);
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll((String) null);
        if (this.mStackFromEnd != z) {
            this.mStackFromEnd = z;
            requestLayout();
        }
    }

    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    public void smoothScrollToPosition(o00O0O o00o0o, o0OoOo0 o0oooo0, int i) {
        throw null;
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean z = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int eyd3OXAZgV = this.mOrientationHelper.eyd3OXAZgV(getChildAt(0));
            if (this.mShouldReverseLayout) {
                int i = 1;
                while (i < getChildCount()) {
                    View childAt = getChildAt(i);
                    int position2 = getPosition(childAt);
                    int eyd3OXAZgV2 = this.mOrientationHelper.eyd3OXAZgV(childAt);
                    if (position2 < position) {
                        OyIbF7L6XB();
                        StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                        if (eyd3OXAZgV2 >= eyd3OXAZgV) {
                            z = false;
                        }
                        sb.append(z);
                        throw new RuntimeException(sb.toString());
                    } else if (eyd3OXAZgV2 <= eyd3OXAZgV) {
                        i++;
                    } else {
                        OyIbF7L6XB();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            int i2 = 1;
            while (i2 < getChildCount()) {
                View childAt2 = getChildAt(i2);
                int position3 = getPosition(childAt2);
                int eyd3OXAZgV3 = this.mOrientationHelper.eyd3OXAZgV(childAt2);
                if (position3 < position) {
                    OyIbF7L6XB();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    if (eyd3OXAZgV3 >= eyd3OXAZgV) {
                        z = false;
                    }
                    sb2.append(z);
                    throw new RuntimeException(sb2.toString());
                } else if (eyd3OXAZgV3 >= eyd3OXAZgV) {
                    i2++;
                } else {
                    OyIbF7L6XB();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }
}
