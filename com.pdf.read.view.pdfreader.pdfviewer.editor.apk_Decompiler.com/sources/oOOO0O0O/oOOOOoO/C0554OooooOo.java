package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0o.C0459HISPj7KHQ7;
import oOOO0O0O.OooOoo0.C0485HISPj7KHQ7;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.OooOooo.OooooOo  reason: case insensitive filesystem */
public abstract class C0554OooooOo {
    boolean mAutoMeasure = false;
    C0527OooOoo mChildHelper;
    private int mHeight;
    private int mHeightMode;
    C0569o0ooOoO mHorizontalBoundCheck;
    private final o0ooOOo mHorizontalBoundCheckCallback;
    boolean mIsAttachedToWindow = false;
    private boolean mItemPrefetchEnabled = true;
    private boolean mMeasurementCacheEnabled = true;
    int mPrefetchMaxCountObserved;
    boolean mPrefetchMaxObservedInInitialPrefetch;
    o00O0O mRecyclerView;
    boolean mRequestedSimpleAnimations = false;
    C0558Ooooooo mSmoothScroller;
    C0569o0ooOoO mVerticalBoundCheck;
    private final o0ooOOo mVerticalBoundCheckCallback;
    private int mWidth;
    private int mWidthMode;

    public C0554OooooOo() {
        C0551Ooooo0o ooooo0o = new C0551Ooooo0o(this, 0);
        this.mHorizontalBoundCheckCallback = ooooo0o;
        C0551Ooooo0o ooooo0o2 = new C0551Ooooo0o(this, 1);
        this.mVerticalBoundCheckCallback = ooooo0o2;
        this.mHorizontalBoundCheck = new C0569o0ooOoO(ooooo0o);
        this.mVerticalBoundCheck = new C0569o0ooOoO(ooooo0o2);
    }

    public static boolean HISPj7KHQ7(int i, int i2, int i3) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        if (r4 == 1073741824) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r3, int r4, int r5, int r6, boolean r7) {
        /*
            int r3 = r3 - r5
            r5 = 0
            int r3 = java.lang.Math.max(r5, r3)
            r0 = -1
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == 0) goto L_0x0019
            if (r6 < 0) goto L_0x0010
            goto L_0x001b
        L_0x0010:
            if (r6 != r0) goto L_0x002e
            if (r4 == r2) goto L_0x002b
            if (r4 == 0) goto L_0x002e
            if (r4 == r1) goto L_0x002b
            goto L_0x002e
        L_0x0019:
            if (r6 < 0) goto L_0x001d
        L_0x001b:
            r5 = r1
            goto L_0x002f
        L_0x001d:
            if (r6 != r0) goto L_0x0020
            goto L_0x002b
        L_0x0020:
            r7 = -2
            if (r6 != r7) goto L_0x002e
            if (r4 == r2) goto L_0x002a
            if (r4 != r1) goto L_0x0028
            goto L_0x002a
        L_0x0028:
            r4 = r5
            goto L_0x002b
        L_0x002a:
            r4 = r2
        L_0x002b:
            r6 = r3
            r5 = r4
            goto L_0x002f
        L_0x002e:
            r6 = r5
        L_0x002f:
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0554OooooOo.getChildMeasureSpec(int, int, int, int, boolean):int");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooOooo.OooooOO, java.lang.Object] */
    public static C0553OooooOO getProperties(Context context, AttributeSet attributeSet, int i, int i2) {
        ? obj = new Object();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0485HISPj7KHQ7.HISPj7KHQ7, i, i2);
        obtainStyledAttributes.getInt(0, 1);
        obtainStyledAttributes.getInt(9, 1);
        obtainStyledAttributes.getBoolean(8, false);
        obtainStyledAttributes.getBoolean(10, false);
        obtainStyledAttributes.recycle();
        return obj;
    }

    public void addDisappearingView(View view) {
        addDisappearingView(view, -1);
    }

    public void addView(View view) {
        addView(view, -1);
    }

    public void assertInLayoutOrScroll(String str) {
    }

    public void attachView(View view) {
        attachView(view, -1);
    }

    public void calculateItemDecorationsForChild(View view, Rect rect) {
        rect.set(0, 0, 0, 0);
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public boolean checkLayoutParams(C0556Oooooo0 oooooo0) {
        return oooooo0 != null;
    }

    public void detachAndScrapAttachedViews(C0557OoooooO ooooooO) {
        int childCount = getChildCount() - 1;
        if (childCount >= 0) {
            o00O0O.HISPj7KHQ7(getChildAt(childCount));
            throw null;
        }
    }

    public void detachAndScrapView(View view, C0557OoooooO ooooooO) {
        throw null;
    }

    public void detachAndScrapViewAt(int i, C0557OoooooO ooooooO) {
        o00O0O.HISPj7KHQ7(getChildAt(i));
        throw null;
    }

    public void detachView(View view) {
        throw null;
    }

    public void detachViewAt(int i) {
        getChildAt(i);
        throw null;
    }

    public void dispatchAttachedToWindow(o00O0O o00o0o) {
        this.mIsAttachedToWindow = true;
        onAttachedToWindow(o00o0o);
    }

    public void dispatchDetachedFromWindow(o00O0O o00o0o, C0557OoooooO ooooooO) {
        this.mIsAttachedToWindow = false;
        onDetachedFromWindow(o00o0o, ooooooO);
    }

    public void endAnimation(View view) {
        throw null;
    }

    public View findContainingItemView(View view) {
        return null;
    }

    public C0556Oooooo0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C0556Oooooo0(context, attributeSet);
    }

    public int getBaseline() {
        return -1;
    }

    public int getBottomDecorationHeight(View view) {
        return ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7.bottom;
    }

    public View getChildAt(int i) {
        return null;
    }

    public int getChildCount() {
        return 0;
    }

    public boolean getClipToPadding() {
        return false;
    }

    public int getColumnCountForAccessibility(C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        return 1;
    }

    public int getDecoratedBottom(View view) {
        return getBottomDecorationHeight(view) + view.getBottom();
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        int i = o00O0O.o0000OO0;
        C0556Oooooo0 oooooo0 = (C0556Oooooo0) view.getLayoutParams();
        Rect rect2 = oooooo0.HISPj7KHQ7;
        rect.set((view.getLeft() - rect2.left) - oooooo0.leftMargin, (view.getTop() - rect2.top) - oooooo0.topMargin, view.getRight() + rect2.right + oooooo0.rightMargin, view.getBottom() + rect2.bottom + oooooo0.bottomMargin);
    }

    public int getDecoratedLeft(View view) {
        return view.getLeft() - getLeftDecorationWidth(view);
    }

    public int getDecoratedMeasuredHeight(View view) {
        Rect rect = ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int getDecoratedMeasuredWidth(View view) {
        Rect rect = ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int getDecoratedRight(View view) {
        return getRightDecorationWidth(view) + view.getRight();
    }

    public int getDecoratedTop(View view) {
        return view.getTop() - getTopDecorationHeight(view);
    }

    public View getFocusedChild() {
        return null;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getHeightMode() {
        return this.mHeightMode;
    }

    public int getItemCount() {
        return 0;
    }

    public int getItemViewType(View view) {
        o00O0O.HISPj7KHQ7(view);
        throw null;
    }

    public int getLayoutDirection() {
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        throw null;
    }

    public int getLeftDecorationWidth(View view) {
        return ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7.left;
    }

    public int getMinimumHeight() {
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        throw null;
    }

    public int getMinimumWidth() {
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        throw null;
    }

    public int getPaddingBottom() {
        return 0;
    }

    public int getPaddingEnd() {
        return 0;
    }

    public int getPaddingLeft() {
        return 0;
    }

    public int getPaddingRight() {
        return 0;
    }

    public int getPaddingStart() {
        return 0;
    }

    public int getPaddingTop() {
        return 0;
    }

    public int getPosition(View view) {
        ((C0556Oooooo0) view.getLayoutParams()).getClass();
        throw null;
    }

    public int getRightDecorationWidth(View view) {
        return ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7.right;
    }

    public int getRowCountForAccessibility(C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        return 1;
    }

    public int getSelectionModeForAccessibility(C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        return 0;
    }

    public int getTopDecorationHeight(View view) {
        return ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7.top;
    }

    public void getTransformedBoundingBox(View view, boolean z, Rect rect) {
        if (z) {
            Rect rect2 = ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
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
        return false;
    }

    public void ignoreView(View view) {
        ViewParent parent = view.getParent();
        throw null;
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttachedToWindow;
    }

    public boolean isFocused() {
        return false;
    }

    public final boolean isItemPrefetchEnabled() {
        return this.mItemPrefetchEnabled;
    }

    public boolean isLayoutHierarchical(C0557OoooooO ooooooO, o0OoOo0 o0oooo0) {
        return false;
    }

    public boolean isMeasurementCacheEnabled() {
        return this.mMeasurementCacheEnabled;
    }

    public boolean isSmoothScrolling() {
        return false;
    }

    public boolean isViewPartiallyVisible(View view, boolean z, boolean z2) {
        boolean z3 = this.mHorizontalBoundCheck.Wja3o2vx62(view) && this.mVerticalBoundCheck.Wja3o2vx62(view);
        return z ? z3 : !z3;
    }

    public void layoutDecorated(View view, int i, int i2, int i3, int i4) {
        Rect rect = ((C0556Oooooo0) view.getLayoutParams()).HISPj7KHQ7;
        view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
    }

    public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
        C0556Oooooo0 oooooo0 = (C0556Oooooo0) view.getLayoutParams();
        Rect rect = oooooo0.HISPj7KHQ7;
        view.layout(i + rect.left + oooooo0.leftMargin, i2 + rect.top + oooooo0.topMargin, (i3 - rect.right) - oooooo0.rightMargin, (i4 - rect.bottom) - oooooo0.bottomMargin);
    }

    public void measureChild(View view, int i, int i2) {
        C0556Oooooo0 oooooo0 = (C0556Oooooo0) view.getLayoutParams();
        throw null;
    }

    public void measureChildWithMargins(View view, int i, int i2) {
        C0556Oooooo0 oooooo0 = (C0556Oooooo0) view.getLayoutParams();
        throw null;
    }

    public void moveView(int i, int i2) {
        View childAt = getChildAt(i);
        if (childAt != null) {
            detachViewAt(i);
            attachView(childAt, i2);
            return;
        }
        new StringBuilder("Cannot move a child from non-existing index:").append(i);
        throw null;
    }

    public void offsetChildrenHorizontal(int i) {
    }

    public void offsetChildrenVertical(int i) {
    }

    public void onAdapterChanged(C0548OoooOoO ooooOoO, C0548OoooOoO ooooOoO2) {
    }

    public boolean onAddFocusables(o00O0O o00o0o, ArrayList<View> arrayList, int i, int i2) {
        return false;
    }

    public void onAttachedToWindow(o00O0O o00o0o) {
    }

    @Deprecated
    public void onDetachedFromWindow(o00O0O o00o0o) {
    }

    public abstract void onDetachedFromWindow(o00O0O o00o0o, C0557OoooooO ooooooO);

    public void onInitializeAccessibilityEvent(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, AccessibilityEvent accessibilityEvent) {
    }

    public void onInitializeAccessibilityNodeInfo(C0459HISPj7KHQ7 hISPj7KHQ7) {
        throw null;
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, C0459HISPj7KHQ7 hISPj7KHQ7) {
        o00O0O.HISPj7KHQ7(view);
    }

    public View onInterceptFocusSearch(View view, int i) {
        return null;
    }

    public void onItemsAdded(o00O0O o00o0o, int i, int i2) {
    }

    public void onItemsChanged(o00O0O o00o0o) {
    }

    public void onItemsMoved(o00O0O o00o0o, int i, int i2, int i3) {
    }

    public void onItemsRemoved(o00O0O o00o0o, int i, int i2) {
    }

    public void onItemsUpdated(o00O0O o00o0o, int i, int i2) {
    }

    public void onMeasure(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, int i, int i2) {
        throw null;
    }

    @Deprecated
    public boolean onRequestChildFocus(o00O0O o00o0o, View view, View view2) {
        if (isSmoothScrolling()) {
            return true;
        }
        throw null;
    }

    public void onScrollStateChanged(int i) {
    }

    public void onSmoothScrollerStopped(C0558Ooooooo ooooooo) {
    }

    public boolean performAccessibilityAction(int i, Bundle bundle) {
        throw null;
    }

    public boolean performAccessibilityActionForItem(View view, int i, Bundle bundle) {
        throw null;
    }

    public void postOnAnimation(Runnable runnable) {
    }

    public void removeAllViews() {
        if (getChildCount() - 1 >= 0) {
            throw null;
        }
    }

    public void removeAndRecycleAllViews(C0557OoooooO ooooooO) {
        int childCount = getChildCount() - 1;
        if (childCount >= 0) {
            o00O0O.HISPj7KHQ7(getChildAt(childCount));
            throw null;
        }
    }

    public void removeAndRecycleScrapInt(C0557OoooooO ooooooO) {
        throw null;
    }

    public void removeAndRecycleView(View view, C0557OoooooO ooooooO) {
        removeView(view);
        throw null;
    }

    public void removeAndRecycleViewAt(int i, C0557OoooooO ooooooO) {
        getChildAt(i);
        removeViewAt(i);
        throw null;
    }

    public boolean removeCallbacks(Runnable runnable) {
        return false;
    }

    public void removeDetachedView(View view) {
        throw null;
    }

    public void removeView(View view) {
        throw null;
    }

    public void removeViewAt(int i) {
        if (getChildAt(i) != null) {
            throw null;
        }
    }

    public boolean requestChildRectangleOnScreen(o00O0O o00o0o, View view, Rect rect, boolean z) {
        return requestChildRectangleOnScreen(o00o0o, view, rect, z, false);
    }

    public void requestLayout() {
    }

    public void requestSimpleAnimationsInNextLayout() {
        this.mRequestedSimpleAnimations = true;
    }

    @Deprecated
    public void setAutoMeasureEnabled(boolean z) {
        this.mAutoMeasure = z;
    }

    public void setExactMeasureSpecsFrom(o00O0O o00o0o) {
        throw null;
    }

    public final void setItemPrefetchEnabled(boolean z) {
        if (z != this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = z;
            this.mPrefetchMaxCountObserved = 0;
        }
    }

    public void setMeasureSpecs(int i, int i2) {
        this.mWidth = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.mWidthMode = mode;
        if (mode == 0) {
            int i3 = o00O0O.o0000OO0;
        }
        this.mHeight = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.mHeightMode = mode2;
        if (mode2 == 0) {
            int i4 = o00O0O.o0000OO0;
        }
    }

    public void setMeasuredDimension(int i, int i2) {
        int i3 = o00O0O.o0000OO0;
        throw null;
    }

    public void setMeasuredDimensionFromChildren(int i, int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            throw null;
        } else if (childCount > 0) {
            getChildAt(0);
            throw null;
        } else {
            throw null;
        }
    }

    public void setMeasurementCacheEnabled(boolean z) {
        this.mMeasurementCacheEnabled = z;
    }

    public void setRecyclerView(o00O0O o00o0o) {
        this.mWidth = 0;
        this.mHeight = 0;
        this.mWidthMode = 1073741824;
        this.mHeightMode = 1073741824;
    }

    public boolean shouldMeasureChild(View view, int i, int i2, C0556Oooooo0 oooooo0) {
        return view.isLayoutRequested() || !this.mMeasurementCacheEnabled || !HISPj7KHQ7(view.getWidth(), i, oooooo0.width) || !HISPj7KHQ7(view.getHeight(), i2, oooooo0.height);
    }

    public boolean shouldReMeasureChild(View view, int i, int i2, C0556Oooooo0 oooooo0) {
        return !this.mMeasurementCacheEnabled || !HISPj7KHQ7(view.getMeasuredWidth(), i, oooooo0.width) || !HISPj7KHQ7(view.getMeasuredHeight(), i2, oooooo0.height);
    }

    public void startSmoothScroll(C0558Ooooooo ooooooo) {
        throw null;
    }

    public void stopIgnoringView(View view) {
        o00O0O.HISPj7KHQ7(view);
        throw null;
    }

    public void stopSmoothScroller() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        if (r3 >= 0) goto L_0x000f;
     */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
        /*
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L_0x000d
            if (r3 < 0) goto L_0x001d
            goto L_0x000f
        L_0x000d:
            if (r3 < 0) goto L_0x0011
        L_0x000f:
            r2 = r0
            goto L_0x001e
        L_0x0011:
            r4 = -1
            if (r3 != r4) goto L_0x0016
            r2 = r0
            goto L_0x001b
        L_0x0016:
            r4 = -2
            if (r3 != r4) goto L_0x001d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x001b:
            r3 = r1
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0554OooooOo.getChildMeasureSpec(int, int, int, boolean):int");
    }

    public void addDisappearingView(View view, int i) {
        o00O0O.HISPj7KHQ7(view);
        throw null;
    }

    public void addView(View view, int i) {
        o00O0O.HISPj7KHQ7(view);
        throw null;
    }

    public void attachView(View view, int i) {
        attachView(view, i, (C0556Oooooo0) view.getLayoutParams());
    }

    public C0556Oooooo0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0556Oooooo0) {
            return new C0556Oooooo0((C0556Oooooo0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0556Oooooo0((ViewGroup.MarginLayoutParams) layoutParams) : new C0556Oooooo0(layoutParams);
    }

    public void onInitializeAccessibilityNodeInfo(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, C0459HISPj7KHQ7 hISPj7KHQ7) {
        throw null;
    }

    public void onInitializeAccessibilityNodeInfoForItem(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, View view, C0459HISPj7KHQ7 hISPj7KHQ7) {
        int i = 0;
        int position = canScrollVertically() ? getPosition(view) : 0;
        if (canScrollHorizontally()) {
            i = getPosition(view);
        }
        hISPj7KHQ7.HISPj7KHQ7(new C9206OooO00o(AccessibilityNodeInfo.CollectionItemInfo.obtain(position, 1, i, 1, false, false)));
    }

    public void onItemsUpdated(o00O0O o00o0o, int i, int i2, Object obj) {
        onItemsUpdated(o00o0o, i, i2);
    }

    public boolean onRequestChildFocus(o00O0O o00o0o, o0OoOo0 o0oooo0, View view, View view2) {
        return onRequestChildFocus(o00o0o, view, view2);
    }

    public boolean performAccessibilityAction(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, int i, Bundle bundle) {
        return false;
    }

    public boolean performAccessibilityActionForItem(C0557OoooooO ooooooO, o0OoOo0 o0oooo0, View view, int i, Bundle bundle) {
        return false;
    }

    public boolean requestChildRectangleOnScreen(o00O0O o00o0o, View view, Rect rect, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth();
        int paddingRight = getPaddingRight();
        int height = getHeight();
        int paddingBottom = getPaddingBottom();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width2 = rect.width();
        int height2 = rect.height();
        int i = left - paddingLeft;
        int min = Math.min(0, i);
        int i2 = top - paddingTop;
        int min2 = Math.min(0, i2);
        int i3 = (width2 + left) - (width - paddingRight);
        int max = Math.max(0, i3);
        int max2 = Math.max(0, (height2 + top) - (height - paddingBottom));
        if (getLayoutDirection() == 1) {
            min = max != 0 ? max : Math.max(min, i3);
        } else if (min == 0) {
            min = Math.min(i, max);
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        int[] iArr = {min, min2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            throw null;
        } else if (i4 == 0 && i5 == 0) {
            return false;
        } else {
            throw null;
        }
    }

    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int width = rect.width();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int height = rect.height();
        int paddingTop = getPaddingTop();
        setMeasuredDimension(chooseSize(i, width + paddingLeft + paddingRight, getMinimumWidth()), chooseSize(i2, height + paddingTop + getPaddingBottom(), getMinimumHeight()));
    }

    public void attachView(View view, int i, C0556Oooooo0 oooooo0) {
        o00O0O.HISPj7KHQ7(view);
        throw null;
    }
}
