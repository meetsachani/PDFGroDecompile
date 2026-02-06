package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.C0368OooO0Oo;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.OyIbF7L6XB;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o00OoO.C2427OoooOo0;
import oOOO0O0O.o00o00.C2646HISPj7KHQ7;
import oOOO0O0O.o00o00O0.C2699OooO00o;
import oOOO0O0O.o00o00O0.C2702SJowARcXwM;
import oOOO0O0O.o00o00Oo.C2707DxDJysLV5r;
import oOOO0O0O.o00o00Oo.C2709OooO00o;
import oOOO0O0O.o00o00Oo.C2710OooO0O0;
import oOOO0O0O.o00o00Oo.C2712OooO0Oo;
import oOOO0O0O.o00o00Oo.C2713OooO0o;
import oOOO0O0O.o00o00Oo.C2714OooO0o0;
import oOOO0O0O.o00o00Oo.C2715OooO0oO;
import oOOO0O0O.o00o00Oo.C2716OooO0oo;
import oOOO0O0O.o00o00Oo.C2718R7N8DF4OVS;
import oOOO0O0O.o00o00Oo.C2719SJowARcXwM;
import oOOO0O0O.o00o00Oo.C2720Wja3o2vx62;
import oOOO0O0O.o00o00Oo.C2721cWbN6pumKk;
import oOOO0O0O.o00o00Oo.C2722eyd3OXAZgV;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public final class ViewPager2 extends ViewGroup {
    private C2427OoooOo0 mCurrentItemDataSetChangeObserver = new C2721cWbN6pumKk(this, 0);
    private C2720Wja3o2vx62 mExternalPageChangeCallbacks = new C2720Wja3o2vx62();
    private C2722eyd3OXAZgV mFakeDragger;
    private int mOffscreenPageLimit = -1;
    private C2720Wja3o2vx62 mPageChangeEventDispatcher;
    private C2707DxDJysLV5r mPageTransformerAdapter;
    private OyIbF7L6XB mPagerSnapHelper;
    private Parcelable mPendingAdapterState;
    private int mPendingCurrentItem = -1;
    private C0368OooO0Oo mSavedItemAnimator = null;
    private boolean mSavedItemAnimatorPresent = false;
    private final Rect mTmpChildRect = new Rect();
    private final Rect mTmpContainerRect = new Rect();
    private boolean mUserInputEnabled = true;
    public boolean o0000OO = false;
    public int o0000OO0;
    public final C2709OooO00o o0000OOO;
    public final C2715OooO0oO o0000OOo;
    public final C2712OooO0Oo o0000Oo = new C2712OooO0Oo(this);
    public final C2718R7N8DF4OVS o0000Oo0;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public int o0000OO0;
        public Parcelable o0000OOO;

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO0);
            parcel.writeInt(this.o0000OO);
            parcel.writeParcelable(this.o0000OOO, i);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r12v2, types: [java.lang.Object, oOOO0O0O.o00OoO.OoooooO] */
    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2715OooO0oO oooO0oO = new C2715OooO0oO(this, context);
        this.o0000OOo = oooO0oO;
        int i = C1550OoooOo0.HISPj7KHQ7;
        oooO0oO.setId(View.generateViewId());
        this.o0000OOo.setDescendantFocusability(131072);
        C2709OooO00o oooO00o = new C2709OooO00o(this);
        this.o0000OOO = oooO00o;
        this.o0000OOo.setLayoutManager(oooO00o);
        this.o0000OOo.setScrollingTouchSlop(1);
        int[] iArr = C2646HISPj7KHQ7.HISPj7KHQ7;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C1550OoooOo0.OooO0Oo(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.o0000OOo.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.o0000OOo.addOnChildAttachStateChangeListener(new Object());
            C2718R7N8DF4OVS r7n8df4ovs = new C2718R7N8DF4OVS(this);
            this.o0000Oo0 = r7n8df4ovs;
            this.mFakeDragger = new C2722eyd3OXAZgV(this, r7n8df4ovs, this.o0000OOo);
            C2713OooO0o oooO0o = new C2713OooO0o(this);
            this.mPagerSnapHelper = oooO0o;
            oooO0o.attachToRecyclerView(this.o0000OOo);
            this.o0000OOo.addOnScrollListener(this.o0000Oo0);
            C2720Wja3o2vx62 wja3o2vx62 = new C2720Wja3o2vx62();
            this.mPageChangeEventDispatcher = wja3o2vx62;
            this.o0000Oo0.OyIbF7L6XB(wja3o2vx62);
            C2719SJowARcXwM sJowARcXwM = new C2719SJowARcXwM(this, 0);
            C2719SJowARcXwM sJowARcXwM2 = new C2719SJowARcXwM(this, 1);
            this.mPageChangeEventDispatcher.DxDJysLV5r(sJowARcXwM);
            this.mPageChangeEventDispatcher.DxDJysLV5r(sJowARcXwM2);
            this.o0000Oo.eyd3OXAZgV(this.o0000OOo);
            this.mPageChangeEventDispatcher.DxDJysLV5r(this.mExternalPageChangeCallbacks);
            C2707DxDJysLV5r dxDJysLV5r = new C2707DxDJysLV5r(this.o0000OOO);
            this.mPageTransformerAdapter = dxDJysLV5r;
            this.mPageChangeEventDispatcher.DxDJysLV5r(dxDJysLV5r);
            C2715OooO0oO oooO0oO2 = this.o0000OOo;
            attachViewToParent(oooO0oO2, 0, oooO0oO2.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void BsUTWEAMAI(int i, boolean z) {
        if (!this.mFakeDragger.HISPj7KHQ7()) {
            R7N8DF4OVS(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    public final void DxDJysLV5r() {
        OooO0OO adapter;
        if (this.mPendingCurrentItem != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.mPendingAdapterState;
            if (parcelable != null) {
                if (adapter instanceof C2699OooO00o) {
                    ((C2702SJowARcXwM) ((C2699OooO00o) adapter)).SJowARcXwM(parcelable);
                }
                this.mPendingAdapterState = null;
            }
            int max = Math.max(0, Math.min(this.mPendingCurrentItem, adapter.getItemCount() - 1));
            this.o0000OO0 = max;
            this.mPendingCurrentItem = -1;
            this.o0000OOo.scrollToPosition(max);
            this.o0000Oo.DxDJysLV5r();
        }
    }

    public final boolean HISPj7KHQ7() {
        return this.mFakeDragger.HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(int i, boolean z) {
        OooO0OO adapter = getAdapter();
        if (adapter == null) {
            if (this.mPendingCurrentItem != -1) {
                this.mPendingCurrentItem = Math.max(i, 0);
            }
        } else if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
            if (min != this.o0000OO0 || !this.o0000Oo0.BsUTWEAMAI()) {
                int i2 = this.o0000OO0;
                if (min != i2 || !z) {
                    double d = (double) i2;
                    this.o0000OO0 = min;
                    this.o0000Oo.DxDJysLV5r();
                    if (!this.o0000Oo0.BsUTWEAMAI()) {
                        d = this.o0000Oo0.Wja3o2vx62();
                    }
                    this.o0000Oo0.cWbN6pumKk(min, z);
                    if (!z) {
                        this.o0000OOo.scrollToPosition(min);
                        return;
                    }
                    double d2 = (double) min;
                    if (Math.abs(d2 - d) > 3.0d) {
                        this.o0000OOo.scrollToPosition(d2 > d ? min - 3 : min + 3);
                        C2715OooO0oO oooO0oO = this.o0000OOo;
                        oooO0oO.post(new C2716OooO0oo(min, oooO0oO));
                        return;
                    }
                    this.o0000OOo.smoothScrollToPosition(min);
                }
            }
        }
    }

    public final void SJowARcXwM() {
        OyIbF7L6XB oyIbF7L6XB = this.mPagerSnapHelper;
        if (oyIbF7L6XB != null) {
            View findSnapView = oyIbF7L6XB.findSnapView(this.o0000OOO);
            if (findSnapView != null) {
                int position = this.o0000OOO.getPosition(findSnapView);
                if (position != this.o0000OO0 && getScrollState() == 0) {
                    this.mPageChangeEventDispatcher.eyd3OXAZgV(position);
                }
                this.o0000OO = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final boolean Wja3o2vx62() {
        return this.mUserInputEnabled;
    }

    public final void cWbN6pumKk(C2710OooO0O0 oooO0O0) {
        this.mExternalPageChangeCallbacks.BsUTWEAMAI(oooO0O0);
    }

    public final boolean canScrollHorizontally(int i) {
        return this.o0000OOo.canScrollHorizontally(i);
    }

    public final boolean canScrollVertically(int i) {
        return this.o0000OOo.canScrollVertically(i);
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).o0000OO0;
            sparseArray.put(this.o0000OOo.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        DxDJysLV5r();
    }

    public final void eyd3OXAZgV(C2710OooO0O0 oooO0O0) {
        this.mExternalPageChangeCallbacks.DxDJysLV5r(oooO0O0);
    }

    public CharSequence getAccessibilityClassName() {
        this.o0000Oo.getClass();
        this.o0000Oo.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public OooO0OO getAdapter() {
        return this.o0000OOo.getAdapter();
    }

    public int getCurrentItem() {
        return this.o0000OO0;
    }

    public int getItemDecorationCount() {
        return this.o0000OOo.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getOrientation() {
        return this.o0000OOO.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        C2715OooO0oO oooO0oO = this.o0000OOo;
        if (getOrientation() == 0) {
            height = oooO0oO.getWidth() - oooO0oO.getPaddingLeft();
            paddingBottom = oooO0oO.getPaddingRight();
        } else {
            height = oooO0oO.getHeight() - oooO0oO.getPaddingTop();
            paddingBottom = oooO0oO.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.o0000Oo0.eyd3OXAZgV();
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        int i2;
        int itemCount;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2712OooO0Oo oooO0Oo = this.o0000Oo;
        oooO0Oo.getClass();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(accessibilityNodeInfo);
        ViewPager2 viewPager2 = oooO0Oo.HISPj7KHQ7;
        if (viewPager2.getAdapter() == null) {
            i2 = 0;
            i = 0;
        } else if (viewPager2.getOrientation() == 1) {
            i2 = viewPager2.getAdapter().getItemCount();
            i = 1;
        } else {
            i = viewPager2.getAdapter().getItemCount();
            i2 = 1;
        }
        r7n8df4ovs.OooOoo(C9206OooO00o.Wja3o2vx62(i2, i, 0, false));
        OooO0OO adapter = viewPager2.getAdapter();
        if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && viewPager2.mUserInputEnabled) {
            if (viewPager2.o0000OO0 > 0) {
                r7n8df4ovs.HISPj7KHQ7(8192);
            }
            if (viewPager2.o0000OO0 < itemCount - 1) {
                r7n8df4ovs.HISPj7KHQ7(4096);
            }
            r7n8df4ovs.Ooooo00(true);
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.o0000OOo.getMeasuredWidth();
        int measuredHeight = this.o0000OOo.getMeasuredHeight();
        this.mTmpContainerRect.left = getPaddingLeft();
        this.mTmpContainerRect.right = (i3 - i) - getPaddingRight();
        this.mTmpContainerRect.top = getPaddingTop();
        this.mTmpContainerRect.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.mTmpContainerRect, this.mTmpChildRect);
        C2715OooO0oO oooO0oO = this.o0000OOo;
        Rect rect = this.mTmpChildRect;
        oooO0oO.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.o0000OO) {
            SJowARcXwM();
        }
    }

    public final void onMeasure(int i, int i2) {
        measureChild(this.o0000OOo, i, i2);
        int measuredWidth = this.o0000OOo.getMeasuredWidth();
        int measuredHeight = this.o0000OOo.getMeasuredHeight();
        int measuredState = this.o0000OOo.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingTop = getPaddingTop();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(getPaddingBottom() + paddingTop + measuredHeight, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mPendingCurrentItem = savedState.o0000OO;
        this.mPendingAdapterState = savedState.o0000OOO;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, androidx.viewpager2.widget.ViewPager2$SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.o0000OO0 = this.o0000OOo.getId();
        int i = this.mPendingCurrentItem;
        if (i == -1) {
            i = this.o0000OO0;
        }
        baseSavedState.o0000OO = i;
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            baseSavedState.o0000OOO = parcelable;
        } else {
            OooO0OO adapter = this.o0000OOo.getAdapter();
            if (adapter instanceof C2699OooO00o) {
                baseSavedState.o0000OOO = ((C2702SJowARcXwM) ((C2699OooO00o) adapter)).OyIbF7L6XB();
            }
        }
        return baseSavedState;
    }

    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.o0000Oo.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        C2712OooO0Oo oooO0Oo = this.o0000Oo;
        oooO0Oo.getClass();
        if (i == 8192 || i == 4096) {
            ViewPager2 viewPager2 = oooO0Oo.HISPj7KHQ7;
            int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
            if (viewPager2.Wja3o2vx62()) {
                viewPager2.R7N8DF4OVS(currentItem, true);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    public void setAdapter(OooO0OO oooO0OO) {
        OooO0OO adapter = this.o0000OOo.getAdapter();
        this.o0000Oo.Wja3o2vx62(adapter);
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
        this.o0000OOo.setAdapter(oooO0OO);
        this.o0000OO0 = 0;
        DxDJysLV5r();
        this.o0000Oo.HISPj7KHQ7(oooO0OO);
        if (oooO0OO != null) {
            oooO0OO.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    public void setCurrentItem(int i) {
        BsUTWEAMAI(i, true);
    }

    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.o0000Oo.DxDJysLV5r();
    }

    public void setOffscreenPageLimit(int i) {
        if (i >= 1 || i == -1) {
            this.mOffscreenPageLimit = i;
            this.o0000OOo.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i) {
        this.o0000OOO.setOrientation(i);
        this.o0000Oo.DxDJysLV5r();
    }

    public void setPageTransformer(C2714OooO0o0 oooO0o0) {
        if (oooO0o0 != null) {
            if (!this.mSavedItemAnimatorPresent) {
                this.mSavedItemAnimator = this.o0000OOo.getItemAnimator();
                this.mSavedItemAnimatorPresent = true;
            }
            this.o0000OOo.setItemAnimator((C0368OooO0Oo) null);
        } else if (this.mSavedItemAnimatorPresent) {
            this.o0000OOo.setItemAnimator(this.mSavedItemAnimator);
            this.mSavedItemAnimator = null;
            this.mSavedItemAnimatorPresent = false;
        }
        this.mPageTransformerAdapter.getClass();
        if (oooO0o0 != null) {
            this.mPageTransformerAdapter.getClass();
            this.mPageTransformerAdapter.getClass();
        }
    }

    public void setUserInputEnabled(boolean z) {
        this.mUserInputEnabled = z;
        this.o0000Oo.DxDJysLV5r();
    }
}
