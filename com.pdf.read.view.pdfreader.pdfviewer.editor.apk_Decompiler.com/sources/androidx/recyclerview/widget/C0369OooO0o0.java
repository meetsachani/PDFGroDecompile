package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.R;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2433OooooOO;
import oOOO0O0O.o00OoO.C2434OooooOo;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2436Oooooo0;
import oOOO0O0O.o00OoO.C2445o000000o;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o00000;
import oOOO0O0O.o00OoO.o000000O;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: androidx.recyclerview.widget.OooO0o0  reason: case insensitive filesystem */
public abstract class C0369OooO0o0 {
    boolean mAutoMeasure = false;
    Wja3o2vx62 mChildHelper;
    private int mHeight;
    private int mHeightMode;
    C2445o000000o mHorizontalBoundCheck;
    private final o000000O mHorizontalBoundCheckCallback;
    boolean mIsAttachedToWindow = false;
    private boolean mItemPrefetchEnabled = true;
    private boolean mMeasurementCacheEnabled = true;
    int mPrefetchMaxCountObserved;
    boolean mPrefetchMaxObservedInInitialPrefetch;
    RecyclerView mRecyclerView;
    boolean mRequestedSimpleAnimations = false;
    OooOO0 mSmoothScroller;
    C2445o000000o mVerticalBoundCheck;
    private final o000000O mVerticalBoundCheckCallback;
    private int mWidth;
    private int mWidthMode;

    public C0369OooO0o0() {
        C2433OooooOO oooooOO = new C2433OooooOO(this, 0);
        this.mHorizontalBoundCheckCallback = oooooOO;
        C2433OooooOO oooooOO2 = new C2433OooooOO(this, 1);
        this.mVerticalBoundCheckCallback = oooooOO2;
        this.mHorizontalBoundCheck = new C2445o000000o(oooooOO);
        this.mVerticalBoundCheck = new C2445o000000o(oooooOO2);
    }

    public static boolean Wja3o2vx62(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static int chooseSize(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        if (r3 >= 0) goto L_0x000c;
     */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
        /*
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L_0x0010
            if (r3 < 0) goto L_0x000e
        L_0x000c:
            r2 = r0
            goto L_0x001e
        L_0x000e:
            r3 = r2
            goto L_0x001e
        L_0x0010:
            if (r3 < 0) goto L_0x0013
            goto L_0x000c
        L_0x0013:
            r4 = -1
            if (r3 != r4) goto L_0x0018
            r3 = r1
            goto L_0x000c
        L_0x0018:
            r4 = -2
            if (r3 != r4) goto L_0x000e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1
        L_0x001e:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0369OooO0o0.getChildMeasureSpec(int, int, int, boolean):int");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o00OoO.Oooooo0] */
    public static C2436Oooooo0 getProperties(Context context, AttributeSet attributeSet, int i, int i2) {
        ? obj = new Object();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RecyclerView, i, i2);
        obj.HISPj7KHQ7 = obtainStyledAttributes.getInt(R.styleable.RecyclerView_android_orientation, 1);
        obj.Wja3o2vx62 = obtainStyledAttributes.getInt(R.styleable.RecyclerView_spanCount, 1);
        obj.eyd3OXAZgV = obtainStyledAttributes.getBoolean(R.styleable.RecyclerView_reverseLayout, false);
        obj.DxDJysLV5r = obtainStyledAttributes.getBoolean(R.styleable.RecyclerView_stackFromEnd, false);
        obtainStyledAttributes.recycle();
        return obj;
    }

    public final void HISPj7KHQ7(View view, int i, boolean z) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z || childViewHolderInt.isRemoved()) {
            C0787OooOOo oooOOo = this.mRecyclerView.mViewInfoStore.HISPj7KHQ7;
            o00000 o00000 = (o00000) oooOOo.get(childViewHolderInt);
            if (o00000 == null) {
                o00000 = o00000.HISPj7KHQ7();
                oooOOo.put(childViewHolderInt, o00000);
            }
            o00000.HISPj7KHQ7 |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.eyd3OXAZgV(childViewHolderInt);
        }
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.mChildHelper.Wja3o2vx62(view, i, view.getLayoutParams(), false);
        } else if (view.getParent() == this.mRecyclerView) {
            int OooO00o = this.mChildHelper.OooO00o(view);
            if (i == -1) {
                i = this.mChildHelper.BsUTWEAMAI();
            }
            if (OooO00o == -1) {
                StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb.append(this.mRecyclerView.indexOfChild(view));
                throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this.mRecyclerView, sb));
            } else if (OooO00o != i) {
                this.mRecyclerView.mLayout.moveView(OooO00o, i);
            }
        } else {
            this.mChildHelper.HISPj7KHQ7(view, i, false);
            oooooo.eyd3OXAZgV = true;
            OooOO0 oooOO0 = this.mSmoothScroller;
            if (oooOO0 != null && oooOO0.isRunning()) {
                this.mSmoothScroller.onChildAttachedToWindow(view);
            }
        }
        if (oooooo.DxDJysLV5r) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + oooooo.HISPj7KHQ7);
            }
            childViewHolderInt.itemView.invalidate();
            oooooo.DxDJysLV5r = false;
        }
    }

    public void addDisappearingView(View view) {
        addDisappearingView(view, -1);
    }

    public void addView(View view) {
        addView(view, -1);
    }

    public void assertInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertInLayoutOrScroll(str);
        }
    }

    public void assertNotInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertNotInLayoutOrScroll(str);
        }
    }

    public void attachView(View view, int i, C2435Oooooo oooooo) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.isRemoved()) {
            C0787OooOOo oooOOo = this.mRecyclerView.mViewInfoStore.HISPj7KHQ7;
            o00000 o00000 = (o00000) oooOOo.get(childViewHolderInt);
            if (o00000 == null) {
                o00000 = o00000.HISPj7KHQ7();
                oooOOo.put(childViewHolderInt, o00000);
            }
            o00000.HISPj7KHQ7 |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.eyd3OXAZgV(childViewHolderInt);
        }
        this.mChildHelper.Wja3o2vx62(view, i, oooooo, childViewHolderInt.isRemoved());
    }

    public void calculateItemDecorationsForChild(View view, Rect rect) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public boolean checkLayoutParams(C2435Oooooo oooooo) {
        return oooooo != null;
    }

    public void collectAdjacentPrefetchPositions(int i, int i2, C2448o00o0O o00o0o, C2434OooooOo oooooOo) {
    }

    public void collectInitialPrefetchPositions(int i, C2434OooooOo oooooOo) {
    }

    public abstract int computeHorizontalScrollExtent(C2448o00o0O o00o0o);

    public abstract int computeHorizontalScrollOffset(C2448o00o0O o00o0o);

    public abstract int computeHorizontalScrollRange(C2448o00o0O o00o0o);

    public abstract int computeVerticalScrollExtent(C2448o00o0O o00o0o);

    public abstract int computeVerticalScrollOffset(C2448o00o0O o00o0o);

    public abstract int computeVerticalScrollRange(C2448o00o0O o00o0o);

    public void detachAndScrapAttachedViews(OooO0o oooO0o) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            eyd3OXAZgV(oooO0o, childCount, getChildAt(childCount));
        }
    }

    public void detachAndScrapView(View view, OooO0o oooO0o) {
        eyd3OXAZgV(oooO0o, this.mChildHelper.OooO00o(view), view);
    }

    public void detachAndScrapViewAt(int i, OooO0o oooO0o) {
        eyd3OXAZgV(oooO0o, i, getChildAt(i));
    }

    public void detachView(View view) {
        int OooO00o = this.mChildHelper.OooO00o(view);
        if (OooO00o >= 0) {
            this.mChildHelper.eyd3OXAZgV(OooO00o);
        }
    }

    public void detachViewAt(int i) {
        getChildAt(i);
        this.mChildHelper.eyd3OXAZgV(i);
    }

    public void dispatchAttachedToWindow(RecyclerView recyclerView) {
        this.mIsAttachedToWindow = true;
        onAttachedToWindow(recyclerView);
    }

    public void dispatchDetachedFromWindow(RecyclerView recyclerView, OooO0o oooO0o) {
        this.mIsAttachedToWindow = false;
        onDetachedFromWindow(recyclerView, oooO0o);
    }

    public void endAnimation(View view) {
        C0368OooO0Oo oooO0Oo = this.mRecyclerView.mItemAnimator;
        if (oooO0Oo != null) {
            oooO0Oo.cWbN6pumKk(RecyclerView.getChildViewHolderInt(view));
        }
    }

    public final void eyd3OXAZgV(OooO0o oooO0o, int i, View view) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.shouldIgnore()) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "ignoring view " + childViewHolderInt);
            }
        } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.mRecyclerView.mAdapter.hasStableIds()) {
            detachViewAt(i);
            oooO0o.OooO0OO(view);
            this.mRecyclerView.mViewInfoStore.eyd3OXAZgV(childViewHolderInt);
        } else {
            removeViewAt(i);
            oooO0o.OooO0O0(childViewHolderInt);
        }
    }

    public View findContainingItemView(View view) {
        View findContainingItemView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (findContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.OooO0O0(findContainingItemView)) {
            return null;
        }
        return findContainingItemView;
    }

    public View findViewByPosition(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.cWbN6pumKk || !childViewHolderInt.isRemoved())) {
                return childAt;
            }
        }
        return null;
    }

    public abstract C2435Oooooo generateDefaultLayoutParams();

    public C2435Oooooo generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C2435Oooooo) {
            return new C2435Oooooo((C2435Oooooo) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2435Oooooo((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C2435Oooooo(layoutParams);
    }

    public int getBaseline() {
        return -1;
    }

    public int getBottomDecorationHeight(View view) {
        return ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62.bottom;
    }

    public View getChildAt(int i) {
        Wja3o2vx62 wja3o2vx62 = this.mChildHelper;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.DxDJysLV5r(i);
        }
        return null;
    }

    public int getChildCount() {
        Wja3o2vx62 wja3o2vx62 = this.mChildHelper;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.BsUTWEAMAI();
        }
        return 0;
    }

    public boolean getClipToPadding() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.mClipToPadding;
    }

    public int getColumnCountForAccessibility(OooO0o oooO0o, C2448o00o0O o00o0o) {
        return -1;
    }

    public int getDecoratedBottom(View view) {
        return getBottomDecorationHeight(view) + view.getBottom();
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public int getDecoratedLeft(View view) {
        return view.getLeft() - getLeftDecorationWidth(view);
    }

    public int getDecoratedMeasuredHeight(View view) {
        Rect rect = ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int getDecoratedMeasuredWidth(View view) {
        Rect rect = ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int getDecoratedRight(View view) {
        return getRightDecorationWidth(view) + view.getRight();
    }

    public int getDecoratedTop(View view) {
        return view.getTop() - getTopDecorationHeight(view);
    }

    public View getFocusedChild() {
        View focusedChild;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.OooO0O0(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getHeightMode() {
        return this.mHeightMode;
    }

    public int getItemCount() {
        RecyclerView recyclerView = this.mRecyclerView;
        OooO0OO adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public int getItemViewType(View view) {
        return RecyclerView.getChildViewHolderInt(view).getItemViewType();
    }

    public int getLayoutDirection() {
        RecyclerView recyclerView = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        return recyclerView.getLayoutDirection();
    }

    public int getLeftDecorationWidth(View view) {
        return ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62.left;
    }

    public int getMinimumHeight() {
        RecyclerView recyclerView = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        return recyclerView.getMinimumHeight();
    }

    public int getMinimumWidth() {
        RecyclerView recyclerView = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        return recyclerView.getMinimumWidth();
    }

    public int getPaddingBottom() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int getPaddingEnd() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        return recyclerView.getPaddingEnd();
    }

    public int getPaddingLeft() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int getPaddingRight() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int getPaddingStart() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        return recyclerView.getPaddingStart();
    }

    public int getPaddingTop() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int getPosition(View view) {
        return ((C2435Oooooo) view.getLayoutParams()).HISPj7KHQ7.getLayoutPosition();
    }

    public int getRightDecorationWidth(View view) {
        return ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62.right;
    }

    public int getRowCountForAccessibility(OooO0o oooO0o, C2448o00o0O o00o0o) {
        return -1;
    }

    public int getSelectionModeForAccessibility(OooO0o oooO0o, C2448o00o0O o00o0o) {
        return 0;
    }

    public int getTopDecorationHeight(View view) {
        return ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62.top;
    }

    public void getTransformedBoundingBox(View view, boolean z, Rect rect) {
        Matrix matrix;
        if (z) {
            Rect rect2 = ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (!(this.mRecyclerView == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
            RectF rectF = this.mRecyclerView.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getWidthMode() {
        return this.mWidthMode;
    }

    public boolean hasFlexibleChildInBothOrientations() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasFocus() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.hasFocus();
    }

    public void ignoreView(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.mRecyclerView;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(this.mRecyclerView, new StringBuilder("View should be fully attached to be ignored")));
        }
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.addFlags(128);
        this.mRecyclerView.mViewInfoStore.DxDJysLV5r(childViewHolderInt);
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttachedToWindow;
    }

    public abstract boolean isAutoMeasureEnabled();

    public boolean isFocused() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.isFocused();
    }

    public final boolean isItemPrefetchEnabled() {
        return this.mItemPrefetchEnabled;
    }

    public boolean isLayoutHierarchical(OooO0o oooO0o, C2448o00o0O o00o0o) {
        return false;
    }

    public boolean isMeasurementCacheEnabled() {
        return this.mMeasurementCacheEnabled;
    }

    public boolean isSmoothScrolling() {
        OooOO0 oooOO0 = this.mSmoothScroller;
        return oooOO0 != null && oooOO0.isRunning();
    }

    public boolean isViewPartiallyVisible(View view, boolean z, boolean z2) {
        boolean z3 = this.mHorizontalBoundCheck.Wja3o2vx62(view) && this.mVerticalBoundCheck.Wja3o2vx62(view);
        return z ? z3 : !z3;
    }

    public void layoutDecorated(View view, int i, int i2, int i3, int i4) {
        Rect rect = ((C2435Oooooo) view.getLayoutParams()).Wja3o2vx62;
        view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
    }

    public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        Rect rect = oooooo.Wja3o2vx62;
        view.layout(i + rect.left + oooooo.leftMargin, i2 + rect.top + oooooo.topMargin, (i3 - rect.right) - oooooo.rightMargin, (i4 - rect.bottom) - oooooo.bottomMargin);
    }

    public void measureChild(View view, int i, int i2) {
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i3 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i;
        int i4 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i2;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + i3, oooooo.width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + i4, oooooo.height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, oooooo)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void measureChildWithMargins(View view, int i, int i2) {
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i3 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i;
        int i4 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i2;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + oooooo.leftMargin + oooooo.rightMargin + i3, oooooo.width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + oooooo.topMargin + oooooo.bottomMargin + i4, oooooo.height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, oooooo)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void moveView(int i, int i2) {
        View childAt = getChildAt(i);
        if (childAt != null) {
            detachViewAt(i);
            attachView(childAt, i2);
            return;
        }
        StringBuilder OooO = C2371HISPj7KHQ7.OooO(i, "Cannot move a child from non-existing index:");
        OooO.append(this.mRecyclerView.toString());
        throw new IllegalArgumentException(OooO.toString());
    }

    public void offsetChildrenHorizontal(int i) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i);
        }
    }

    public void offsetChildrenVertical(int i) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i);
        }
    }

    public void onAdapterChanged(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
    }

    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        return false;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
    }

    @Deprecated
    public void onDetachedFromWindow(RecyclerView recyclerView) {
    }

    public abstract void onDetachedFromWindow(RecyclerView recyclerView, OooO0o oooO0o);

    public abstract View onFocusSearchFailed(View view, int i, OooO0o oooO0o, C2448o00o0O o00o0o);

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(R7N8DF4OVS r7n8df4ovs) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, r7n8df4ovs);
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, R7N8DF4OVS r7n8df4ovs) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && !this.mChildHelper.OooO0O0(childViewHolderInt.itemView)) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, r7n8df4ovs);
        }
    }

    public View onInterceptFocusSearch(View view, int i) {
        return null;
    }

    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
    }

    public void onItemsChanged(RecyclerView recyclerView) {
    }

    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
    }

    public abstract void onLayoutChildren(OooO0o oooO0o, C2448o00o0O o00o0o);

    public abstract void onLayoutCompleted(C2448o00o0O o00o0o);

    public void onMeasure(OooO0o oooO0o, C2448o00o0O o00o0o, int i, int i2) {
        this.mRecyclerView.defaultOnMeasure(i, i2);
    }

    @Deprecated
    public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        return isSmoothScrolling() || recyclerView.isComputingLayout();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public Parcelable onSaveInstanceState() {
        return null;
    }

    public void onScrollStateChanged(int i) {
    }

    public void onSmoothScrollerStopped(OooOO0 oooOO0) {
        if (this.mSmoothScroller == oooOO0) {
            this.mSmoothScroller = null;
        }
    }

    public boolean performAccessibilityAction(int i, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i, bundle);
    }

    public boolean performAccessibilityActionForItem(View view, int i, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i, bundle);
    }

    public void postOnAnimation(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            recyclerView.postOnAnimation(runnable);
        }
    }

    public void removeAllViews() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            this.mChildHelper.OooO0Oo(childCount);
        }
    }

    public void removeAndRecycleAllViews(OooO0o oooO0o) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                removeAndRecycleViewAt(childCount, oooO0o);
            }
        }
    }

    public void removeAndRecycleScrapInt(OooO0o oooO0o) {
        ArrayList arrayList;
        int size = oooO0o.HISPj7KHQ7.size();
        int i = size - 1;
        while (true) {
            arrayList = oooO0o.HISPj7KHQ7;
            if (i < 0) {
                break;
            }
            View view = ((C0372OooOO0o) arrayList.get(i)).itemView;
            C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.mRecyclerView.removeDetachedView(view, false);
                }
                C0368OooO0Oo oooO0Oo = this.mRecyclerView.mItemAnimator;
                if (oooO0Oo != null) {
                    oooO0Oo.cWbN6pumKk(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                C0372OooOO0o childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                oooO0o.OooO0O0(childViewHolderInt2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = oooO0o.Wja3o2vx62;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.mRecyclerView.invalidate();
        }
    }

    public void removeAndRecycleView(View view, OooO0o oooO0o) {
        removeView(view);
        oooO0o.OooO00o(view);
    }

    public void removeAndRecycleViewAt(int i, OooO0o oooO0o) {
        View childAt = getChildAt(i);
        removeViewAt(i);
        oooO0o.OooO00o(childAt);
    }

    public boolean removeCallbacks(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.removeCallbacks(runnable);
        }
        return false;
    }

    public void removeDetachedView(View view) {
        this.mRecyclerView.removeDetachedView(view, false);
    }

    public void removeView(View view) {
        this.mChildHelper.OooO0OO(view);
    }

    public void removeViewAt(int i) {
        if (getChildAt(i) != null) {
            this.mChildHelper.OooO0Oo(i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00b3, code lost:
        if ((r5.bottom - r10) > r2) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.getPaddingLeft()
            int r1 = r8.getPaddingTop()
            int r2 = r8.getWidth()
            int r3 = r8.getPaddingRight()
            int r2 = r2 - r3
            int r3 = r8.getHeight()
            int r4 = r8.getPaddingBottom()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.getLayoutDirection()
            r7 = 1
            if (r3 != r7) goto L_0x0060
            if (r2 == 0) goto L_0x005b
            goto L_0x0068
        L_0x005b:
            int r2 = java.lang.Math.max(r6, r10)
            goto L_0x0068
        L_0x0060:
            if (r6 == 0) goto L_0x0063
            goto L_0x0067
        L_0x0063:
            int r6 = java.lang.Math.min(r4, r2)
        L_0x0067:
            r2 = r6
        L_0x0068:
            if (r1 == 0) goto L_0x006b
            goto L_0x006f
        L_0x006b:
            int r1 = java.lang.Math.min(r5, r11)
        L_0x006f:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto L_0x00b6
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L_0x0080
            goto L_0x00bb
        L_0x0080:
            int r1 = r8.getPaddingLeft()
            int r2 = r8.getPaddingTop()
            int r3 = r8.getWidth()
            int r4 = r8.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r8.getHeight()
            int r5 = r8.getPaddingBottom()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.mRecyclerView
            android.graphics.Rect r5 = r5.mTempRect
            r8.getDecoratedBoundsWithMargins(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto L_0x00bb
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto L_0x00bb
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto L_0x00bb
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto L_0x00b6
            goto L_0x00bb
        L_0x00b6:
            if (r11 != 0) goto L_0x00bc
            if (r10 == 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            return r0
        L_0x00bc:
            if (r12 == 0) goto L_0x00c2
            r9.scrollBy(r11, r10)
            goto L_0x00c5
        L_0x00c2:
            r9.smoothScrollBy(r11, r10)
        L_0x00c5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0369OooO0o0.requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public void requestLayout() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public void requestSimpleAnimationsInNextLayout() {
        this.mRequestedSimpleAnimations = true;
    }

    public abstract int scrollHorizontallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o);

    public abstract void scrollToPosition(int i);

    public abstract int scrollVerticallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o);

    @Deprecated
    public void setAutoMeasureEnabled(boolean z) {
        this.mAutoMeasure = z;
    }

    public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
        setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final void setItemPrefetchEnabled(boolean z) {
        if (z != this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = z;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.mRecycler.OooO0oO();
            }
        }
    }

    public void setMeasureSpecs(int i, int i2) {
        this.mWidth = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.mWidthMode = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.mWidth = 0;
        }
        this.mHeight = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.mHeightMode = mode2;
        if (mode2 == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.mHeight = 0;
        }
    }

    public void setMeasuredDimension(Rect rect, int i, int i2) {
        setMeasuredDimension(chooseSize(i, getPaddingRight() + getPaddingLeft() + rect.width(), getMinimumWidth()), chooseSize(i2, getPaddingBottom() + getPaddingTop() + rect.height(), getMinimumHeight()));
    }

    public void setMeasuredDimensionFromChildren(int i, int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mRecyclerView.defaultOnMeasure(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(childAt, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.mRecyclerView.mTempRect.set(i6, i4, i3, i5);
        setMeasuredDimension(this.mRecyclerView.mTempRect, i, i2);
    }

    public void setMeasurementCacheEnabled(boolean z) {
        this.mMeasurementCacheEnabled = z;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.mRecyclerView = null;
            this.mChildHelper = null;
            this.mWidth = 0;
            this.mHeight = 0;
        } else {
            this.mRecyclerView = recyclerView;
            this.mChildHelper = recyclerView.mChildHelper;
            this.mWidth = recyclerView.getWidth();
            this.mHeight = recyclerView.getHeight();
        }
        this.mWidthMode = 1073741824;
        this.mHeightMode = 1073741824;
    }

    public boolean shouldMeasureChild(View view, int i, int i2, C2435Oooooo oooooo) {
        return view.isLayoutRequested() || !this.mMeasurementCacheEnabled || !Wja3o2vx62(view.getWidth(), i, oooooo.width) || !Wja3o2vx62(view.getHeight(), i2, oooooo.height);
    }

    public boolean shouldMeasureTwice() {
        return false;
    }

    public boolean shouldReMeasureChild(View view, int i, int i2, C2435Oooooo oooooo) {
        return !this.mMeasurementCacheEnabled || !Wja3o2vx62(view.getMeasuredWidth(), i, oooooo.width) || !Wja3o2vx62(view.getMeasuredHeight(), i2, oooooo.height);
    }

    public abstract void smoothScrollToPosition(RecyclerView recyclerView, C2448o00o0O o00o0o, int i);

    public void startSmoothScroll(OooOO0 oooOO0) {
        OooOO0 oooOO02 = this.mSmoothScroller;
        if (!(oooOO02 == null || oooOO0 == oooOO02 || !oooOO02.isRunning())) {
            this.mSmoothScroller.stop();
        }
        this.mSmoothScroller = oooOO0;
        oooOO0.start(this.mRecyclerView, this);
    }

    public void stopIgnoringView(View view) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.stopIgnoring();
        childViewHolderInt.resetInternal();
        childViewHolderInt.addFlags(4);
    }

    public void stopSmoothScroller() {
        OooOO0 oooOO0 = this.mSmoothScroller;
        if (oooOO0 != null) {
            oooOO0.stop();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public void addDisappearingView(View view, int i) {
        HISPj7KHQ7(view, i, true);
    }

    public void addView(View view, int i) {
        HISPj7KHQ7(view, i, false);
    }

    public void onInitializeAccessibilityEvent(OooO0o oooO0o, C2448o00o0O o00o0o, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && accessibilityEvent != null) {
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            OooO0OO oooO0OO = this.mRecyclerView.mAdapter;
            if (oooO0OO != null) {
                accessibilityEvent.setItemCount(oooO0OO.getItemCount());
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(OooO0o oooO0o, C2448o00o0O o00o0o, R7N8DF4OVS r7n8df4ovs) {
        if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
            r7n8df4ovs.HISPj7KHQ7(8192);
            r7n8df4ovs.Ooooo00(true);
        }
        if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
            r7n8df4ovs.HISPj7KHQ7(4096);
            r7n8df4ovs.Ooooo00(true);
        }
        r7n8df4ovs.OooOoo(C9206OooO00o.Wja3o2vx62(getRowCountForAccessibility(oooO0o, o00o0o), getColumnCountForAccessibility(oooO0o, o00o0o), getSelectionModeForAccessibility(oooO0o, o00o0o), isLayoutHierarchical(oooO0o, o00o0o)));
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        onItemsUpdated(recyclerView, i, i2);
    }

    public boolean onRequestChildFocus(RecyclerView recyclerView, C2448o00o0O o00o0o, View view, View view2) {
        return onRequestChildFocus(recyclerView, view, view2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0094 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean performAccessibilityAction(androidx.recyclerview.widget.OooO0o r9, oOOO0O0O.o00OoO.C2448o00o0O r10, int r11, android.os.Bundle r12) {
        /*
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r9 = r8.mRecyclerView
            r10 = 0
            if (r9 != 0) goto L_0x0006
            return r10
        L_0x0006:
            int r9 = r8.getHeight()
            int r12 = r8.getWidth()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            androidx.recyclerview.widget.RecyclerView r1 = r8.mRecyclerView
            android.graphics.Matrix r1 = r1.getMatrix()
            boolean r1 = r1.isIdentity()
            if (r1 == 0) goto L_0x002f
            androidx.recyclerview.widget.RecyclerView r1 = r8.mRecyclerView
            boolean r1 = r1.getGlobalVisibleRect(r0)
            if (r1 == 0) goto L_0x002f
            int r9 = r0.height()
            int r12 = r0.width()
        L_0x002f:
            r0 = 4096(0x1000, float:5.74E-42)
            r1 = 1
            if (r11 == r0) goto L_0x006a
            r0 = 8192(0x2000, float:1.14794E-41)
            if (r11 == r0) goto L_0x003b
            r3 = r10
            r4 = r3
            goto L_0x0092
        L_0x003b:
            androidx.recyclerview.widget.RecyclerView r11 = r8.mRecyclerView
            r0 = -1
            boolean r11 = r11.canScrollVertically(r0)
            if (r11 == 0) goto L_0x0050
            int r11 = r8.getPaddingTop()
            int r9 = r9 - r11
            int r11 = r8.getPaddingBottom()
            int r9 = r9 - r11
            int r9 = -r9
            goto L_0x0051
        L_0x0050:
            r9 = r10
        L_0x0051:
            androidx.recyclerview.widget.RecyclerView r11 = r8.mRecyclerView
            boolean r11 = r11.canScrollHorizontally(r0)
            if (r11 == 0) goto L_0x0067
            int r11 = r8.getPaddingLeft()
            int r12 = r12 - r11
            int r11 = r8.getPaddingRight()
            int r12 = r12 - r11
            int r11 = -r12
        L_0x0064:
            r4 = r9
            r3 = r11
            goto L_0x0092
        L_0x0067:
            r4 = r9
            r3 = r10
            goto L_0x0092
        L_0x006a:
            androidx.recyclerview.widget.RecyclerView r11 = r8.mRecyclerView
            boolean r11 = r11.canScrollVertically(r1)
            if (r11 == 0) goto L_0x007d
            int r11 = r8.getPaddingTop()
            int r9 = r9 - r11
            int r11 = r8.getPaddingBottom()
            int r9 = r9 - r11
            goto L_0x007e
        L_0x007d:
            r9 = r10
        L_0x007e:
            androidx.recyclerview.widget.RecyclerView r11 = r8.mRecyclerView
            boolean r11 = r11.canScrollHorizontally(r1)
            if (r11 == 0) goto L_0x0067
            int r11 = r8.getPaddingLeft()
            int r12 = r12 - r11
            int r11 = r8.getPaddingRight()
            int r11 = r12 - r11
            goto L_0x0064
        L_0x0092:
            if (r4 != 0) goto L_0x0097
            if (r3 != 0) goto L_0x0097
            return r10
        L_0x0097:
            androidx.recyclerview.widget.RecyclerView r2 = r8.mRecyclerView
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 1
            r5 = 0
            r2.smoothScrollBy(r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0369OooO0o0.performAccessibilityAction(androidx.recyclerview.widget.OooO0o, oOOO0O0O.o00OoO.o00o0O, int, android.os.Bundle):boolean");
    }

    public boolean performAccessibilityActionForItem(OooO0o oooO0o, C2448o00o0O o00o0o, View view, int i, Bundle bundle) {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r5 == 1073741824) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L_0x001d
            if (r7 < 0) goto L_0x0012
        L_0x0010:
            r5 = r3
            goto L_0x0030
        L_0x0012:
            if (r7 != r1) goto L_0x001a
            if (r5 == r2) goto L_0x0022
            if (r5 == 0) goto L_0x001a
            if (r5 == r3) goto L_0x0022
        L_0x001a:
            r5 = r6
            r7 = r5
            goto L_0x0030
        L_0x001d:
            if (r7 < 0) goto L_0x0020
            goto L_0x0010
        L_0x0020:
            if (r7 != r1) goto L_0x0024
        L_0x0022:
            r7 = r4
            goto L_0x0030
        L_0x0024:
            if (r7 != r0) goto L_0x001a
            if (r5 == r2) goto L_0x002e
            if (r5 != r3) goto L_0x002b
            goto L_0x002e
        L_0x002b:
            r7 = r4
            r5 = r6
            goto L_0x0030
        L_0x002e:
            r7 = r4
            r5 = r2
        L_0x0030:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0369OooO0o0.getChildMeasureSpec(int, int, int, int, boolean):int");
    }

    public void onInitializeAccessibilityNodeInfoForItem(OooO0o oooO0o, C2448o00o0O o00o0o, View view, R7N8DF4OVS r7n8df4ovs) {
    }

    public C2435Oooooo generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C2435Oooooo(context, attributeSet);
    }

    public void setMeasuredDimension(int i, int i2) {
        this.mRecyclerView.setMeasuredDimension(i, i2);
    }

    public void attachView(View view, int i) {
        attachView(view, i, (C2435Oooooo) view.getLayoutParams());
    }

    public void attachView(View view) {
        attachView(view, -1);
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return requestChildRectangleOnScreen(recyclerView, view, rect, z, false);
    }
}
