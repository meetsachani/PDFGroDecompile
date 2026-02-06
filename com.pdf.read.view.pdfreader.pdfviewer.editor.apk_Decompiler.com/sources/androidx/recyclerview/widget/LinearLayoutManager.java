package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2413Oooo00o;
import oOOO0O0O.o00OoO.C2415Oooo0OO;
import oOOO0O0O.o00OoO.C2416Oooo0o;
import oOOO0O0O.o00OoO.C2417Oooo0o0;
import oOOO0O0O.o00OoO.C2418Oooo0oO;
import oOOO0O0O.o00OoO.C2424OoooOO0;
import oOOO0O0O.o00OoO.C2434OooooOo;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2436Oooooo0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o00Ooo;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class LinearLayoutManager extends C0369OooO0o0 implements C2413Oooo00o, o00Ooo {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C2415Oooo0OO mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C2417Oooo0o0 mLayoutChunkResult;
    private C2416Oooo0o mLayoutState;
    int mOrientation;
    C2424OoooOO0 mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public int o0000OO0;
        public boolean o0000OOO;

        public final int describeContents() {
            return 0;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0000OO0);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO ? 1 : 0);
        }
    }

    public LinearLayoutManager() {
        this(1, false);
    }

    public final int BsUTWEAMAI(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        C2424OoooOO0 ooooOO0 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C3607eyd3OXAZgV.OooOO0(o00o0o, ooooOO0, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public final int DxDJysLV5r(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        C2424OoooOO0 ooooOO0 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C3607eyd3OXAZgV.OooO(o00o0o, ooooOO0, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final View OooO00o() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public final void OooO0O0() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.BsUTWEAMAI(childAt));
        }
        Log.d(TAG, "==============");
    }

    public final void OooO0OO(OooO0o oooO0o, C2416Oooo0o oooo0o) {
        if (oooo0o.HISPj7KHQ7 && !oooo0o.OooO0OO) {
            int i = oooo0o.cWbN6pumKk;
            int i2 = oooo0o.OyIbF7L6XB;
            if (oooo0o.R7N8DF4OVS == -1) {
                int childCount = getChildCount();
                if (i >= 0) {
                    int R7N8DF4OVS = (this.mOrientationHelper.R7N8DF4OVS() - i) + i2;
                    if (this.mShouldReverseLayout) {
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = getChildAt(i3);
                            if (this.mOrientationHelper.BsUTWEAMAI(childAt) < R7N8DF4OVS || this.mOrientationHelper.OooO0o(childAt) < R7N8DF4OVS) {
                                OooO0Oo(oooO0o, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = childCount - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View childAt2 = getChildAt(i5);
                        if (this.mOrientationHelper.BsUTWEAMAI(childAt2) < R7N8DF4OVS || this.mOrientationHelper.OooO0o(childAt2) < R7N8DF4OVS) {
                            OooO0Oo(oooO0o, i4, i5);
                            return;
                        }
                    }
                }
            } else if (i >= 0) {
                int i6 = i - i2;
                int childCount2 = getChildCount();
                if (this.mShouldReverseLayout) {
                    int i7 = childCount2 - 1;
                    for (int i8 = i7; i8 >= 0; i8--) {
                        View childAt3 = getChildAt(i8);
                        if (this.mOrientationHelper.Wja3o2vx62(childAt3) > i6 || this.mOrientationHelper.OooO0o0(childAt3) > i6) {
                            OooO0Oo(oooO0o, i7, i8);
                            return;
                        }
                    }
                    return;
                }
                for (int i9 = 0; i9 < childCount2; i9++) {
                    View childAt4 = getChildAt(i9);
                    if (this.mOrientationHelper.Wja3o2vx62(childAt4) > i6 || this.mOrientationHelper.OooO0o0(childAt4) > i6) {
                        OooO0Oo(oooO0o, 0, i9);
                        return;
                    }
                }
            }
        }
    }

    public final void OooO0Oo(OooO0o oooO0o, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    removeAndRecycleViewAt(i3, oooO0o);
                }
                return;
            }
            while (i > i2) {
                removeAndRecycleViewAt(i, oooO0o);
                i--;
            }
        }
    }

    public final void OooO0o(int i, int i2, boolean z, C2448o00o0O o00o0o) {
        int i3;
        this.mLayoutState.OooO0OO = resolveIsInfinite();
        this.mLayoutState.R7N8DF4OVS = i;
        int[] iArr = this.mReusableIntPair;
        boolean z2 = false;
        iArr[0] = 0;
        int i4 = 1;
        iArr[1] = 0;
        calculateExtraLayoutSpace(o00o0o, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i == 1) {
            z2 = true;
        }
        C2416Oooo0o oooo0o = this.mLayoutState;
        int i5 = z2 ? max2 : max;
        oooo0o.SJowARcXwM = i5;
        if (!z2) {
            max = max2;
        }
        oooo0o.OyIbF7L6XB = max;
        if (z2) {
            oooo0o.SJowARcXwM = this.mOrientationHelper.SJowARcXwM() + i5;
            View OyIbF7L6XB = OyIbF7L6XB();
            C2416Oooo0o oooo0o2 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = -1;
            }
            oooo0o2.BsUTWEAMAI = i4;
            int position = getPosition(OyIbF7L6XB);
            C2416Oooo0o oooo0o3 = this.mLayoutState;
            oooo0o2.DxDJysLV5r = position + oooo0o3.BsUTWEAMAI;
            oooo0o3.Wja3o2vx62 = this.mOrientationHelper.Wja3o2vx62(OyIbF7L6XB);
            i3 = this.mOrientationHelper.Wja3o2vx62(OyIbF7L6XB) - this.mOrientationHelper.cWbN6pumKk();
        } else {
            View OooO00o = OooO00o();
            C2416Oooo0o oooo0o4 = this.mLayoutState;
            oooo0o4.SJowARcXwM = this.mOrientationHelper.OooO0O0() + oooo0o4.SJowARcXwM;
            C2416Oooo0o oooo0o5 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = -1;
            }
            oooo0o5.BsUTWEAMAI = i4;
            int position2 = getPosition(OooO00o);
            C2416Oooo0o oooo0o6 = this.mLayoutState;
            oooo0o5.DxDJysLV5r = position2 + oooo0o6.BsUTWEAMAI;
            oooo0o6.Wja3o2vx62 = this.mOrientationHelper.BsUTWEAMAI(OooO00o);
            i3 = (-this.mOrientationHelper.BsUTWEAMAI(OooO00o)) + this.mOrientationHelper.OooO0O0();
        }
        C2416Oooo0o oooo0o7 = this.mLayoutState;
        oooo0o7.eyd3OXAZgV = i2;
        if (z) {
            oooo0o7.eyd3OXAZgV = i2 - i3;
        }
        oooo0o7.cWbN6pumKk = i3;
    }

    public final void OooO0o0() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public final void OooO0oO(int i, int i2) {
        this.mLayoutState.eyd3OXAZgV = this.mOrientationHelper.cWbN6pumKk() - i2;
        C2416Oooo0o oooo0o = this.mLayoutState;
        oooo0o.BsUTWEAMAI = this.mShouldReverseLayout ? -1 : 1;
        oooo0o.DxDJysLV5r = i;
        oooo0o.R7N8DF4OVS = 1;
        oooo0o.Wja3o2vx62 = i2;
        oooo0o.cWbN6pumKk = Integer.MIN_VALUE;
    }

    public final void OooO0oo(int i, int i2) {
        this.mLayoutState.eyd3OXAZgV = i2 - this.mOrientationHelper.OooO0O0();
        C2416Oooo0o oooo0o = this.mLayoutState;
        oooo0o.DxDJysLV5r = i;
        oooo0o.BsUTWEAMAI = this.mShouldReverseLayout ? 1 : -1;
        oooo0o.R7N8DF4OVS = -1;
        oooo0o.Wja3o2vx62 = i2;
        oooo0o.cWbN6pumKk = Integer.MIN_VALUE;
    }

    public final View OyIbF7L6XB() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public final int R7N8DF4OVS(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        C2424OoooOO0 ooooOO0 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C3607eyd3OXAZgV.OooOO0O(o00o0o, ooooOO0, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int SJowARcXwM(int i, OooO0o oooO0o, C2448o00o0O o00o0o, boolean z) {
        int OooO0O0;
        int OooO0O02 = i - this.mOrientationHelper.OooO0O0();
        if (OooO0O02 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(OooO0O02, oooO0o, o00o0o);
        int i3 = i + i2;
        if (!z || (OooO0O0 = i3 - this.mOrientationHelper.OooO0O0()) <= 0) {
            return i2;
        }
        this.mOrientationHelper.OooO0oO(-OooO0O0);
        return i2 - OooO0O0;
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final int cWbN6pumKk(int i, OooO0o oooO0o, C2448o00o0O o00o0o, boolean z) {
        int cWbN6pumKk;
        int cWbN6pumKk2 = this.mOrientationHelper.cWbN6pumKk() - i;
        if (cWbN6pumKk2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(-cWbN6pumKk2, oooO0o, o00o0o);
        int i3 = i + i2;
        if (!z || (cWbN6pumKk = this.mOrientationHelper.cWbN6pumKk() - i3) <= 0) {
            return i2;
        }
        this.mOrientationHelper.OooO0oO(cWbN6pumKk);
        return cWbN6pumKk + i2;
    }

    public void calculateExtraLayoutSpace(C2448o00o0O o00o0o, int[] iArr) {
        int i;
        int extraLayoutSpace = getExtraLayoutSpace(o00o0o);
        if (this.mLayoutState.R7N8DF4OVS == -1) {
            i = 0;
        } else {
            i = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i;
    }

    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public void collectAdjacentPrefetchPositions(int i, int i2, C2448o00o0O o00o0o, C2434OooooOo oooooOo) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            OooO0o(i > 0 ? 1 : -1, Math.abs(i), true, o00o0o);
            collectPrefetchPositionsForLayoutState(o00o0o, this.mLayoutState, oooooOo);
        }
    }

    public void collectInitialPrefetchPositions(int i, C2434OooooOo oooooOo) {
        int i2;
        boolean z;
        SavedState savedState = this.mPendingSavedState;
        int i3 = -1;
        if (savedState == null || (i2 = savedState.o0000OO0) < 0) {
            OooO0o0();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = savedState.o0000OOO;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            ((BsUTWEAMAI) oooooOo).HISPj7KHQ7(i2, 0);
            i2 += i3;
        }
    }

    public void collectPrefetchPositionsForLayoutState(C2448o00o0O o00o0o, C2416Oooo0o oooo0o, C2434OooooOo oooooOo) {
        int i = oooo0o.DxDJysLV5r;
        if (i >= 0 && i < o00o0o.Wja3o2vx62()) {
            ((BsUTWEAMAI) oooooOo).HISPj7KHQ7(i, Math.max(0, oooo0o.cWbN6pumKk));
        }
    }

    public int computeHorizontalScrollExtent(C2448o00o0O o00o0o) {
        return DxDJysLV5r(o00o0o);
    }

    public int computeHorizontalScrollOffset(C2448o00o0O o00o0o) {
        return BsUTWEAMAI(o00o0o);
    }

    public int computeHorizontalScrollRange(C2448o00o0O o00o0o) {
        return R7N8DF4OVS(o00o0o);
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

    public int computeVerticalScrollExtent(C2448o00o0O o00o0o) {
        return DxDJysLV5r(o00o0o);
    }

    public int computeVerticalScrollOffset(C2448o00o0O o00o0o) {
        return BsUTWEAMAI(o00o0o);
    }

    public int computeVerticalScrollRange(C2448o00o0O o00o0o) {
        return R7N8DF4OVS(o00o0o);
    }

    public int convertFocusDirectionToLayoutDirection(int i) {
        if (i == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i != 130) {
            return Integer.MIN_VALUE;
        }
        return this.mOrientation == 1 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00OoO.Oooo0o, java.lang.Object] */
    public C2416Oooo0o createLayoutState() {
        ? obj = new Object();
        obj.HISPj7KHQ7 = true;
        obj.SJowARcXwM = 0;
        obj.OyIbF7L6XB = 0;
        obj.OooO0O0 = null;
        return obj;
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(OooO0o oooO0o, C2416Oooo0o oooo0o, C2448o00o0O o00o0o, boolean z) {
        int i;
        int i2 = oooo0o.eyd3OXAZgV;
        int i3 = oooo0o.cWbN6pumKk;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                oooo0o.cWbN6pumKk = i3 + i2;
            }
            OooO0OO(oooO0o, oooo0o);
        }
        int i4 = oooo0o.eyd3OXAZgV + oooo0o.SJowARcXwM;
        C2417Oooo0o0 oooo0o0 = this.mLayoutChunkResult;
        while (true) {
            if ((!oooo0o.OooO0OO && i4 <= 0) || (i = oooo0o.DxDJysLV5r) < 0 || i >= o00o0o.Wja3o2vx62()) {
                break;
            }
            oooo0o0.HISPj7KHQ7 = 0;
            oooo0o0.Wja3o2vx62 = false;
            oooo0o0.eyd3OXAZgV = false;
            oooo0o0.DxDJysLV5r = false;
            layoutChunk(oooO0o, o00o0o, oooo0o, oooo0o0);
            if (!oooo0o0.Wja3o2vx62) {
                int i5 = oooo0o.Wja3o2vx62;
                int i6 = oooo0o0.HISPj7KHQ7;
                oooo0o.Wja3o2vx62 = (oooo0o.R7N8DF4OVS * i6) + i5;
                if (!oooo0o0.eyd3OXAZgV || oooo0o.OooO0O0 != null || !o00o0o.cWbN6pumKk) {
                    oooo0o.eyd3OXAZgV -= i6;
                    i4 -= i6;
                }
                int i7 = oooo0o.cWbN6pumKk;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    oooo0o.cWbN6pumKk = i8;
                    int i9 = oooo0o.eyd3OXAZgV;
                    if (i9 < 0) {
                        oooo0o.cWbN6pumKk = i8 + i9;
                    }
                    OooO0OO(oooO0o, oooo0o);
                }
                if (z && oooo0o0.DxDJysLV5r) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - oooo0o.eyd3OXAZgV;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z, z2) : findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    public View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z, z2) : findOneVisibleChild(0, getChildCount(), z, z2);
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
        if (this.mOrientationHelper.BsUTWEAMAI(getChildAt(i)) < this.mOrientationHelper.OooO0O0()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.HISPj7KHQ7(i, i2, i4, i3) : this.mVerticalBoundCheck.HISPj7KHQ7(i, i2, i4, i3);
    }

    public View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        ensureLayoutState();
        int i3 = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.HISPj7KHQ7(i, i2, i4, i3) : this.mVerticalBoundCheck.HISPj7KHQ7(i, i2, i4, i3);
    }

    public View findReferenceChild(OooO0o oooO0o, C2448o00o0O o00o0o, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        ensureLayoutState();
        int childCount = getChildCount();
        if (z2) {
            i3 = getChildCount() - 1;
            i2 = -1;
            i = -1;
        } else {
            i2 = childCount;
            i3 = 0;
            i = 1;
        }
        int Wja3o2vx62 = o00o0o.Wja3o2vx62();
        int OooO0O0 = this.mOrientationHelper.OooO0O0();
        int cWbN6pumKk = this.mOrientationHelper.cWbN6pumKk();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i3 != i2) {
            View childAt = getChildAt(i3);
            int position = getPosition(childAt);
            int BsUTWEAMAI = this.mOrientationHelper.BsUTWEAMAI(childAt);
            int Wja3o2vx622 = this.mOrientationHelper.Wja3o2vx62(childAt);
            if (position >= 0 && position < Wja3o2vx62) {
                if (!((C2435Oooooo) childAt.getLayoutParams()).HISPj7KHQ7.isRemoved()) {
                    boolean z3 = Wja3o2vx622 <= OooO0O0 && BsUTWEAMAI < OooO0O0;
                    boolean z4 = BsUTWEAMAI >= cWbN6pumKk && Wja3o2vx622 > cWbN6pumKk;
                    if (!z3 && !z4) {
                        return childAt;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                    } else if (!z3) {
                        if (view != null) {
                        }
                        view = childAt;
                    }
                    view2 = childAt;
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i3 += i;
        }
        return view != null ? view : view2 != null ? view2 : view3;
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
        return super.findViewByPosition(i);
    }

    public C2435Oooooo generateDefaultLayoutParams() {
        return new C2435Oooooo(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(C2448o00o0O o00o0o) {
        if (o00o0o.HISPj7KHQ7 != -1) {
            return this.mOrientationHelper.OooO0OO();
        }
        return 0;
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

    public void layoutChunk(OooO0o oooO0o, C2448o00o0O o00o0o, C2416Oooo0o oooo0o, C2417Oooo0o0 oooo0o0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View Wja3o2vx62 = oooo0o.Wja3o2vx62(oooO0o);
        if (Wja3o2vx62 == null) {
            oooo0o0.Wja3o2vx62 = true;
            return;
        }
        C2435Oooooo oooooo = (C2435Oooooo) Wja3o2vx62.getLayoutParams();
        if (oooo0o.OooO0O0 == null) {
            if (this.mShouldReverseLayout == (oooo0o.R7N8DF4OVS == -1)) {
                addView(Wja3o2vx62);
            } else {
                addView(Wja3o2vx62, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (oooo0o.R7N8DF4OVS == -1)) {
                addDisappearingView(Wja3o2vx62);
            } else {
                addDisappearingView(Wja3o2vx62, 0);
            }
        }
        measureChildWithMargins(Wja3o2vx62, 0, 0);
        oooo0o0.HISPj7KHQ7 = this.mOrientationHelper.eyd3OXAZgV(Wja3o2vx62);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i5 = getWidth() - getPaddingRight();
                i4 = i5 - this.mOrientationHelper.DxDJysLV5r(Wja3o2vx62);
            } else {
                i4 = getPaddingLeft();
                i5 = this.mOrientationHelper.DxDJysLV5r(Wja3o2vx62) + i4;
            }
            if (oooo0o.R7N8DF4OVS == -1) {
                int i6 = oooo0o.Wja3o2vx62;
                i = i6;
                i2 = i5;
                i3 = i6 - oooo0o0.HISPj7KHQ7;
            } else {
                int i7 = oooo0o.Wja3o2vx62;
                i3 = i7;
                i2 = i5;
                i = oooo0o0.HISPj7KHQ7 + i7;
            }
        } else {
            int paddingTop = getPaddingTop();
            int DxDJysLV5r = this.mOrientationHelper.DxDJysLV5r(Wja3o2vx62) + paddingTop;
            if (oooo0o.R7N8DF4OVS == -1) {
                int i8 = oooo0o.Wja3o2vx62;
                i2 = i8;
                i3 = paddingTop;
                i = DxDJysLV5r;
                i4 = i8 - oooo0o0.HISPj7KHQ7;
            } else {
                int i9 = oooo0o.Wja3o2vx62;
                i3 = paddingTop;
                i2 = oooo0o0.HISPj7KHQ7 + i9;
                i = DxDJysLV5r;
                i4 = i9;
            }
        }
        layoutDecoratedWithMargins(Wja3o2vx62, i4, i3, i2, i);
        if (oooooo.HISPj7KHQ7.isRemoved() || oooooo.HISPj7KHQ7.isUpdated()) {
            oooo0o0.eyd3OXAZgV = true;
        }
        oooo0o0.DxDJysLV5r = Wja3o2vx62.hasFocusable();
    }

    public void onAnchorReady(OooO0o oooO0o, C2448o00o0O o00o0o, C2415Oooo0OO oooo0OO, int i) {
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, OooO0o oooO0o) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(oooO0o);
            oooO0o.HISPj7KHQ7.clear();
            oooO0o.SJowARcXwM();
        }
    }

    public View onFocusSearchFailed(View view, int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        int convertFocusDirectionToLayoutDirection;
        OooO0o0();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        OooO0o(convertFocusDirectionToLayoutDirection, (int) (((float) this.mOrientationHelper.OooO0OO()) * MAX_SCROLL_FACTOR), false, o00o0o);
        C2416Oooo0o oooo0o = this.mLayoutState;
        oooo0o.cWbN6pumKk = Integer.MIN_VALUE;
        oooo0o.HISPj7KHQ7 = false;
        fill(oooO0o, oooo0o, o00o0o, true);
        View findOnePartiallyOrCompletelyInvisibleChild = convertFocusDirectionToLayoutDirection == -1 ? this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
        View OooO00o = convertFocusDirectionToLayoutDirection == -1 ? OooO00o() : OyIbF7L6XB();
        if (!OooO00o.hasFocusable()) {
            return findOnePartiallyOrCompletelyInvisibleChild;
        }
        if (findOnePartiallyOrCompletelyInvisibleChild == null) {
            return null;
        }
        return OooO00o;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    public void onLayoutChildren(OooO0o oooO0o, C2448o00o0O o00o0o) {
        int i;
        int i2;
        int i3;
        int i4;
        int cWbN6pumKk;
        int i5;
        View findViewByPosition;
        int BsUTWEAMAI;
        int i6;
        View findReferenceChild;
        int i7;
        int i8;
        int i9 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && o00o0o.Wja3o2vx62() == 0) {
            removeAndRecycleAllViews(oooO0o);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && (i8 = savedState.o0000OO0) >= 0) {
            this.mPendingScrollPosition = i8;
        }
        ensureLayoutState();
        this.mLayoutState.HISPj7KHQ7 = false;
        OooO0o0();
        View focusedChild = getFocusedChild();
        C2415Oooo0OO oooo0OO = this.mAnchorInfo;
        if (!oooo0OO.BsUTWEAMAI || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            oooo0OO.DxDJysLV5r();
            C2415Oooo0OO oooo0OO2 = this.mAnchorInfo;
            oooo0OO2.DxDJysLV5r = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (!o00o0o.cWbN6pumKk && (i7 = this.mPendingScrollPosition) != -1) {
                if (i7 < 0 || i7 >= o00o0o.Wja3o2vx62()) {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                } else {
                    int i10 = this.mPendingScrollPosition;
                    oooo0OO2.Wja3o2vx62 = i10;
                    SavedState savedState2 = this.mPendingSavedState;
                    if (savedState2 == null || savedState2.o0000OO0 < 0) {
                        if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                            View findViewByPosition2 = findViewByPosition(i10);
                            if (findViewByPosition2 == null) {
                                if (getChildCount() > 0) {
                                    oooo0OO2.DxDJysLV5r = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                                }
                                oooo0OO2.HISPj7KHQ7();
                            } else if (this.mOrientationHelper.eyd3OXAZgV(findViewByPosition2) > this.mOrientationHelper.OooO0OO()) {
                                oooo0OO2.HISPj7KHQ7();
                            } else if (this.mOrientationHelper.BsUTWEAMAI(findViewByPosition2) - this.mOrientationHelper.OooO0O0() < 0) {
                                oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.OooO0O0();
                                oooo0OO2.DxDJysLV5r = false;
                            } else if (this.mOrientationHelper.cWbN6pumKk() - this.mOrientationHelper.Wja3o2vx62(findViewByPosition2) < 0) {
                                oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.cWbN6pumKk();
                                oooo0OO2.DxDJysLV5r = true;
                            } else {
                                oooo0OO2.eyd3OXAZgV = oooo0OO2.DxDJysLV5r ? this.mOrientationHelper.OooO0Oo() + this.mOrientationHelper.Wja3o2vx62(findViewByPosition2) : this.mOrientationHelper.BsUTWEAMAI(findViewByPosition2);
                            }
                        } else {
                            boolean z = this.mShouldReverseLayout;
                            oooo0OO2.DxDJysLV5r = z;
                            if (z) {
                                oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.cWbN6pumKk() - this.mPendingScrollPositionOffset;
                            } else {
                                oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.OooO0O0() + this.mPendingScrollPositionOffset;
                            }
                        }
                        this.mAnchorInfo.BsUTWEAMAI = true;
                    } else {
                        boolean z2 = savedState2.o0000OOO;
                        oooo0OO2.DxDJysLV5r = z2;
                        if (z2) {
                            oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.cWbN6pumKk() - this.mPendingSavedState.o0000OO;
                        } else {
                            oooo0OO2.eyd3OXAZgV = this.mOrientationHelper.OooO0O0() + this.mPendingSavedState.o0000OO;
                        }
                        this.mAnchorInfo.BsUTWEAMAI = true;
                    }
                }
            }
            if (getChildCount() != 0) {
                View focusedChild2 = getFocusedChild();
                if (focusedChild2 != null) {
                    C2435Oooooo oooooo = (C2435Oooooo) focusedChild2.getLayoutParams();
                    if (!oooooo.HISPj7KHQ7.isRemoved() && oooooo.HISPj7KHQ7.getLayoutPosition() >= 0 && oooooo.HISPj7KHQ7.getLayoutPosition() < o00o0o.Wja3o2vx62()) {
                        oooo0OO2.eyd3OXAZgV(getPosition(focusedChild2), focusedChild2);
                        this.mAnchorInfo.BsUTWEAMAI = true;
                    }
                }
                boolean z3 = this.mLastStackFromEnd;
                boolean z4 = this.mStackFromEnd;
                if (z3 == z4 && (findReferenceChild = findReferenceChild(oooO0o, o00o0o, oooo0OO2.DxDJysLV5r, z4)) != null) {
                    oooo0OO2.Wja3o2vx62(getPosition(findReferenceChild), findReferenceChild);
                    if (!o00o0o.cWbN6pumKk && supportsPredictiveItemAnimations()) {
                        int BsUTWEAMAI2 = this.mOrientationHelper.BsUTWEAMAI(findReferenceChild);
                        int Wja3o2vx62 = this.mOrientationHelper.Wja3o2vx62(findReferenceChild);
                        int OooO0O0 = this.mOrientationHelper.OooO0O0();
                        int cWbN6pumKk2 = this.mOrientationHelper.cWbN6pumKk();
                        boolean z5 = Wja3o2vx62 <= OooO0O0 && BsUTWEAMAI2 < OooO0O0;
                        boolean z6 = BsUTWEAMAI2 >= cWbN6pumKk2 && Wja3o2vx62 > cWbN6pumKk2;
                        if (z5 || z6) {
                            if (oooo0OO2.DxDJysLV5r) {
                                OooO0O0 = cWbN6pumKk2;
                            }
                            oooo0OO2.eyd3OXAZgV = OooO0O0;
                        }
                    }
                    this.mAnchorInfo.BsUTWEAMAI = true;
                }
            }
            oooo0OO2.HISPj7KHQ7();
            oooo0OO2.Wja3o2vx62 = this.mStackFromEnd ? o00o0o.Wja3o2vx62() - 1 : 0;
            this.mAnchorInfo.BsUTWEAMAI = true;
        } else if (focusedChild != null && (this.mOrientationHelper.BsUTWEAMAI(focusedChild) >= this.mOrientationHelper.cWbN6pumKk() || this.mOrientationHelper.Wja3o2vx62(focusedChild) <= this.mOrientationHelper.OooO0O0())) {
            this.mAnchorInfo.eyd3OXAZgV(getPosition(focusedChild), focusedChild);
        }
        C2416Oooo0o oooo0o = this.mLayoutState;
        oooo0o.R7N8DF4OVS = oooo0o.OooO00o >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(o00o0o, iArr);
        int OooO0O02 = this.mOrientationHelper.OooO0O0() + Math.max(0, this.mReusableIntPair[0]);
        int SJowARcXwM = this.mOrientationHelper.SJowARcXwM() + Math.max(0, this.mReusableIntPair[1]);
        if (!(!o00o0o.cWbN6pumKk || (i5 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i5)) == null)) {
            if (this.mShouldReverseLayout) {
                i6 = this.mOrientationHelper.cWbN6pumKk() - this.mOrientationHelper.Wja3o2vx62(findViewByPosition);
                BsUTWEAMAI = this.mPendingScrollPositionOffset;
            } else {
                BsUTWEAMAI = this.mOrientationHelper.BsUTWEAMAI(findViewByPosition) - this.mOrientationHelper.OooO0O0();
                i6 = this.mPendingScrollPositionOffset;
            }
            int i11 = i6 - BsUTWEAMAI;
            if (i11 > 0) {
                OooO0O02 += i11;
            } else {
                SJowARcXwM -= i11;
            }
        }
        C2415Oooo0OO oooo0OO3 = this.mAnchorInfo;
        if (!oooo0OO3.DxDJysLV5r ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i9 = 1;
        }
        onAnchorReady(oooO0o, o00o0o, oooo0OO3, i9);
        detachAndScrapAttachedViews(oooO0o);
        this.mLayoutState.OooO0OO = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.OyIbF7L6XB = 0;
        C2415Oooo0OO oooo0OO4 = this.mAnchorInfo;
        if (oooo0OO4.DxDJysLV5r) {
            OooO0oo(oooo0OO4.Wja3o2vx62, oooo0OO4.eyd3OXAZgV);
            C2416Oooo0o oooo0o2 = this.mLayoutState;
            oooo0o2.SJowARcXwM = OooO0O02;
            fill(oooO0o, oooo0o2, o00o0o, false);
            C2416Oooo0o oooo0o3 = this.mLayoutState;
            i2 = oooo0o3.Wja3o2vx62;
            int i12 = oooo0o3.DxDJysLV5r;
            int i13 = oooo0o3.eyd3OXAZgV;
            if (i13 > 0) {
                SJowARcXwM += i13;
            }
            C2415Oooo0OO oooo0OO5 = this.mAnchorInfo;
            OooO0oO(oooo0OO5.Wja3o2vx62, oooo0OO5.eyd3OXAZgV);
            C2416Oooo0o oooo0o4 = this.mLayoutState;
            oooo0o4.SJowARcXwM = SJowARcXwM;
            oooo0o4.DxDJysLV5r += oooo0o4.BsUTWEAMAI;
            fill(oooO0o, oooo0o4, o00o0o, false);
            C2416Oooo0o oooo0o5 = this.mLayoutState;
            i = oooo0o5.Wja3o2vx62;
            int i14 = oooo0o5.eyd3OXAZgV;
            if (i14 > 0) {
                OooO0oo(i12, i2);
                C2416Oooo0o oooo0o6 = this.mLayoutState;
                oooo0o6.SJowARcXwM = i14;
                fill(oooO0o, oooo0o6, o00o0o, false);
                i2 = this.mLayoutState.Wja3o2vx62;
            }
        } else {
            OooO0oO(oooo0OO4.Wja3o2vx62, oooo0OO4.eyd3OXAZgV);
            C2416Oooo0o oooo0o7 = this.mLayoutState;
            oooo0o7.SJowARcXwM = SJowARcXwM;
            fill(oooO0o, oooo0o7, o00o0o, false);
            C2416Oooo0o oooo0o8 = this.mLayoutState;
            i = oooo0o8.Wja3o2vx62;
            int i15 = oooo0o8.DxDJysLV5r;
            int i16 = oooo0o8.eyd3OXAZgV;
            if (i16 > 0) {
                OooO0O02 += i16;
            }
            C2415Oooo0OO oooo0OO6 = this.mAnchorInfo;
            OooO0oo(oooo0OO6.Wja3o2vx62, oooo0OO6.eyd3OXAZgV);
            C2416Oooo0o oooo0o9 = this.mLayoutState;
            oooo0o9.SJowARcXwM = OooO0O02;
            oooo0o9.DxDJysLV5r += oooo0o9.BsUTWEAMAI;
            fill(oooO0o, oooo0o9, o00o0o, false);
            C2416Oooo0o oooo0o10 = this.mLayoutState;
            int i17 = oooo0o10.Wja3o2vx62;
            int i18 = oooo0o10.eyd3OXAZgV;
            if (i18 > 0) {
                OooO0oO(i15, i);
                C2416Oooo0o oooo0o11 = this.mLayoutState;
                oooo0o11.SJowARcXwM = i18;
                fill(oooO0o, oooo0o11, o00o0o, false);
                i = this.mLayoutState.Wja3o2vx62;
            }
            i2 = i17;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int cWbN6pumKk3 = cWbN6pumKk(i, oooO0o, o00o0o, true);
                i3 = i2 + cWbN6pumKk3;
                i4 = i + cWbN6pumKk3;
                cWbN6pumKk = SJowARcXwM(i3, oooO0o, o00o0o, false);
            } else {
                int SJowARcXwM2 = SJowARcXwM(i2, oooO0o, o00o0o, true);
                i3 = i2 + SJowARcXwM2;
                i4 = i + SJowARcXwM2;
                cWbN6pumKk = cWbN6pumKk(i4, oooO0o, o00o0o, false);
            }
            i2 = i3 + cWbN6pumKk;
            i = i4 + cWbN6pumKk;
        }
        if (o00o0o.OooO0O0 && getChildCount() != 0 && !o00o0o.cWbN6pumKk && supportsPredictiveItemAnimations()) {
            List DxDJysLV5r = oooO0o.DxDJysLV5r();
            int size = DxDJysLV5r.size();
            int position = getPosition(getChildAt(0));
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 0; i21 < size; i21++) {
                C0372OooOO0o oooOO0o = (C0372OooOO0o) DxDJysLV5r.get(i21);
                if (!oooOO0o.isRemoved()) {
                    if ((oooOO0o.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        i19 += this.mOrientationHelper.eyd3OXAZgV(oooOO0o.itemView);
                    } else {
                        i20 += this.mOrientationHelper.eyd3OXAZgV(oooOO0o.itemView);
                    }
                }
            }
            this.mLayoutState.OooO0O0 = DxDJysLV5r;
            if (i19 > 0) {
                OooO0oo(getPosition(OooO00o()), i2);
                C2416Oooo0o oooo0o12 = this.mLayoutState;
                oooo0o12.SJowARcXwM = i19;
                oooo0o12.eyd3OXAZgV = 0;
                oooo0o12.HISPj7KHQ7((View) null);
                fill(oooO0o, this.mLayoutState, o00o0o, false);
            }
            if (i20 > 0) {
                OooO0oO(getPosition(OyIbF7L6XB()), i);
                C2416Oooo0o oooo0o13 = this.mLayoutState;
                oooo0o13.SJowARcXwM = i20;
                oooo0o13.eyd3OXAZgV = 0;
                oooo0o13.HISPj7KHQ7((View) null);
                fill(oooO0o, this.mLayoutState, o00o0o, false);
            }
            this.mLayoutState.OooO0O0 = null;
        }
        if (!o00o0o.cWbN6pumKk) {
            this.mOrientationHelper.OooO0oo();
        } else {
            this.mAnchorInfo.DxDJysLV5r();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    public void onLayoutCompleted(C2448o00o0O o00o0o) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.DxDJysLV5r();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.o0000OO0 = -1;
            }
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v9, types: [android.os.Parcelable, androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            ? obj = new Object();
            obj.o0000OO0 = savedState.o0000OO0;
            obj.o0000OO = savedState.o0000OO;
            obj.o0000OOO = savedState.o0000OOO;
            return obj;
        }
        ? obj2 = new Object();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            obj2.o0000OOO = z;
            if (z) {
                View OyIbF7L6XB = OyIbF7L6XB();
                obj2.o0000OO = this.mOrientationHelper.cWbN6pumKk() - this.mOrientationHelper.Wja3o2vx62(OyIbF7L6XB);
                obj2.o0000OO0 = getPosition(OyIbF7L6XB);
            } else {
                View OooO00o = OooO00o();
                obj2.o0000OO0 = getPosition(OooO00o);
                obj2.o0000OO = this.mOrientationHelper.BsUTWEAMAI(OooO00o) - this.mOrientationHelper.OooO0O0();
            }
        } else {
            obj2.o0000OO0 = -1;
        }
        return obj2;
    }

    public void prepareForDrop(View view, View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        OooO0o0();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        boolean z = position < position2 ? true : true;
        if (this.mShouldReverseLayout) {
            if (z) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.cWbN6pumKk() - (this.mOrientationHelper.eyd3OXAZgV(view) + this.mOrientationHelper.BsUTWEAMAI(view2)));
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.cWbN6pumKk() - this.mOrientationHelper.Wja3o2vx62(view2));
            }
        } else if (z) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.BsUTWEAMAI(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.Wja3o2vx62(view2) - this.mOrientationHelper.eyd3OXAZgV(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.OyIbF7L6XB() == 0 && this.mOrientationHelper.R7N8DF4OVS() == 0;
    }

    public int scrollBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.HISPj7KHQ7 = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        OooO0o(i2, abs, true, o00o0o);
        C2416Oooo0o oooo0o = this.mLayoutState;
        int fill = fill(oooO0o, oooo0o, o00o0o, false) + oooo0o.cWbN6pumKk;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i = i2 * fill;
        }
        this.mOrientationHelper.OooO0oO(-i);
        this.mLayoutState.OooO00o = i;
        return i;
    }

    public int scrollHorizontallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, oooO0o, o00o0o);
    }

    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.o0000OO0 = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.o0000OO0 = -1;
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, oooO0o, o00o0o);
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i != this.mOrientation || this.mOrientationHelper == null) {
                C2424OoooOO0 HISPj7KHQ7 = C2424OoooOO0.HISPj7KHQ7(this, i);
                this.mOrientationHelper = HISPj7KHQ7;
                this.mAnchorInfo.HISPj7KHQ7 = HISPj7KHQ7;
                this.mOrientation = i;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "invalid orientation:"));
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

    public void smoothScrollToPosition(RecyclerView recyclerView, C2448o00o0O o00o0o, int i) {
        C2418Oooo0oO oooo0oO = new C2418Oooo0oO(recyclerView.getContext());
        oooo0oO.setTargetPosition(i);
        startSmoothScroll(oooo0oO);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean z = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int BsUTWEAMAI = this.mOrientationHelper.BsUTWEAMAI(getChildAt(0));
            if (this.mShouldReverseLayout) {
                int i = 1;
                while (i < getChildCount()) {
                    View childAt = getChildAt(i);
                    int position2 = getPosition(childAt);
                    int BsUTWEAMAI2 = this.mOrientationHelper.BsUTWEAMAI(childAt);
                    if (position2 < position) {
                        OooO0O0();
                        StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                        if (BsUTWEAMAI2 >= BsUTWEAMAI) {
                            z = false;
                        }
                        sb.append(z);
                        throw new RuntimeException(sb.toString());
                    } else if (BsUTWEAMAI2 <= BsUTWEAMAI) {
                        i++;
                    } else {
                        OooO0O0();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            int i2 = 1;
            while (i2 < getChildCount()) {
                View childAt2 = getChildAt(i2);
                int position3 = getPosition(childAt2);
                int BsUTWEAMAI3 = this.mOrientationHelper.BsUTWEAMAI(childAt2);
                if (position3 < position) {
                    OooO0O0();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    if (BsUTWEAMAI3 >= BsUTWEAMAI) {
                        z = false;
                    }
                    sb2.append(z);
                    throw new RuntimeException(sb2.toString());
                } else if (BsUTWEAMAI3 >= BsUTWEAMAI) {
                    i2++;
                } else {
                    OooO0O0();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.o00OoO.Oooo0o0] */
    public LinearLayoutManager(int i, boolean z) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C2415Oooo0OO();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i);
        setReverseLayout(z);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.o00OoO.Oooo0o0] */
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C2415Oooo0OO();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        C2436Oooooo0 properties = C0369OooO0o0.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.HISPj7KHQ7);
        setReverseLayout(properties.eyd3OXAZgV);
        setStackFromEnd(properties.DxDJysLV5r);
    }
}
