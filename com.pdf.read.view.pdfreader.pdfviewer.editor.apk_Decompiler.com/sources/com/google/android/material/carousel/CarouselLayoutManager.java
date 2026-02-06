package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.OooO0o;
import androidx.recyclerview.widget.RecyclerView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6931OooOO0o;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o00Ooo;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OoO.BsUTWEAMAI;
import oOOO0O0O.o0OoO.C5007HISPj7KHQ7;
import oOOO0O0O.o0OoO.C5008Wja3o2vx62;
import oOOO0O0O.o0OoO.C5009eyd3OXAZgV;
import oOOO0O0O.o0OoO.DxDJysLV5r;
import oOOO0O0O.o0OoO.OyIbF7L6XB;
import oOOO0O0O.o0OoO.R7N8DF4OVS;
import oOOO0O0O.o0OoO.SJowARcXwM;
import oOOO0O0O.o0OoO.cWbN6pumKk;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class CarouselLayoutManager extends C0369OooO0o0 implements o00Ooo {
    private static final String TAG = "CarouselLayoutManager";
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    private int carouselAlignment;
    @NonNull
    private BsUTWEAMAI carouselStrategy;
    private int currentEstimatedPosition;
    private int currentFillStartPosition;
    @Nullable
    private cWbN6pumKk currentKeylineState;
    private final C5008Wja3o2vx62 debugItemDecoration;
    public int eyd3OXAZgV;
    private boolean isDebuggingEnabled;
    /* access modifiers changed from: private */
    @Nullable
    public SJowARcXwM keylineStateList;
    @Nullable
    private Map<Integer, cWbN6pumKk> keylineStatePositionMap;
    private int lastItemCount;
    private DxDJysLV5r orientationHelper;
    private final View.OnLayoutChangeListener recyclerViewSizeChangeListener;

    public CarouselLayoutManager() {
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB();
        this.isDebuggingEnabled = false;
        this.debugItemDecoration = new C5008Wja3o2vx62();
        this.currentFillStartPosition = 0;
        this.recyclerViewSizeChangeListener = new C6931OooOO0o(this, 3);
        this.currentEstimatedPosition = -1;
        this.carouselAlignment = 0;
        this.carouselStrategy = oyIbF7L6XB;
        OooOO0();
        setOrientation(0);
    }

    public static int BsUTWEAMAI(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.cWbN6pumKk();
    }

    public static C4456OooO0O0 OooO0oO(List list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((R7N8DF4OVS) list.get(i5)).getClass();
            float abs = Math.abs(0.0f - f);
            if (0.0f <= f && abs <= f2) {
                i = i5;
                f2 = abs;
            }
            if (0.0f > f && abs <= f4) {
                i3 = i5;
                f4 = abs;
            }
            if (0.0f <= f5) {
                f5 = 0.0f;
                i2 = i5;
            }
            if (0.0f > f3) {
                f3 = 0.0f;
                i4 = i5;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new C4456OooO0O0((R7N8DF4OVS) list.get(i), (R7N8DF4OVS) list.get(i3));
    }

    public static int R7N8DF4OVS(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.Wja3o2vx62();
    }

    public static int SJowARcXwM(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.BsUTWEAMAI();
    }

    public static int cWbN6pumKk(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.DxDJysLV5r();
    }

    public final boolean OooO() {
        return OooO0oo() && getLayoutDirection() == 1;
    }

    public final void OooO00o(OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (getChildCount() > 0) {
            OooO0oO(this.currentKeylineState.BsUTWEAMAI(), OooO0OO(getChildAt(0)), true).getClass();
            throw null;
        } else if (getChildCount() - 1 < 0) {
            if (getChildCount() == 0) {
                int i = this.currentFillStartPosition - 1;
                OyIbF7L6XB(i);
                if (i < 0) {
                    int i2 = this.currentFillStartPosition;
                    OyIbF7L6XB(i2);
                    if (i2 < o00o0o.Wja3o2vx62()) {
                        measureChildWithMargins(oooO0o.OooO0o0(i2, Long.MAX_VALUE).itemView, 0, 0);
                        throw null;
                    }
                } else {
                    measureChildWithMargins(oooO0o.OooO0o0(i, Long.MAX_VALUE).itemView, 0, 0);
                    throw null;
                }
            } else {
                int position = getPosition(getChildAt(0));
                int position2 = getPosition(getChildAt(getChildCount() - 1));
                int i3 = position - 1;
                OyIbF7L6XB(i3);
                if (i3 < 0) {
                    int i4 = position2 + 1;
                    OyIbF7L6XB(i4);
                    if (i4 < o00o0o.Wja3o2vx62()) {
                        measureChildWithMargins(oooO0o.OooO0o0(i4, Long.MAX_VALUE).itemView, 0, 0);
                        throw null;
                    }
                } else {
                    measureChildWithMargins(oooO0o.OooO0o0(i3, Long.MAX_VALUE).itemView, 0, 0);
                    throw null;
                }
            }
            OooOOO0();
        } else {
            OooO0oO(this.currentKeylineState.BsUTWEAMAI(), OooO0OO(getChildAt(getChildCount() - 1)), true).getClass();
            throw null;
        }
    }

    public final int OooO0O0() {
        return OooO0oo() ? getWidth() : getHeight();
    }

    public final float OooO0OO(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return (float) (OooO0oo() ? rect.centerX() : rect.centerY());
    }

    public final cWbN6pumKk OooO0Oo(int i) {
        Map<Integer, cWbN6pumKk> map = this.keylineStatePositionMap;
        if (map != null) {
            cWbN6pumKk cwbn6pumkk = map.get(Integer.valueOf(C8252OooO0OO.OooO0O0(i, 0, Math.max(0, getItemCount() - 1))));
        }
        return this.keylineStateList.HISPj7KHQ7();
    }

    public final int OooO0o(int i, cWbN6pumKk cwbn6pumkk) {
        int i2;
        int i3 = Integer.MAX_VALUE;
        for (R7N8DF4OVS r7n8df4ovs : cwbn6pumkk.eyd3OXAZgV()) {
            float DxDJysLV5r = (cwbn6pumkk.DxDJysLV5r() / 2.0f) + (cwbn6pumkk.DxDJysLV5r() * ((float) i));
            if (OooO()) {
                r7n8df4ovs.getClass();
                i2 = (int) ((((float) OooO0O0()) - 0.0f) - DxDJysLV5r);
            } else {
                r7n8df4ovs.getClass();
                i2 = (int) (DxDJysLV5r - 0.0f);
            }
            int i4 = i2 - this.HISPj7KHQ7;
            if (Math.abs(i3) > Math.abs(i4)) {
                i3 = i4;
            }
        }
        return i3;
    }

    public final int OooO0o0(int i, cWbN6pumKk cwbn6pumkk) {
        if (OooO()) {
            cwbn6pumkk.R7N8DF4OVS().getClass();
            return (int) (((((float) OooO0O0()) - 0.0f) - (cwbn6pumkk.DxDJysLV5r() * ((float) i))) - (cwbn6pumkk.DxDJysLV5r() / 2.0f));
        }
        float DxDJysLV5r = cwbn6pumkk.DxDJysLV5r() * ((float) i);
        cwbn6pumkk.HISPj7KHQ7().getClass();
        return (int) ((cwbn6pumkk.DxDJysLV5r() / 2.0f) + (DxDJysLV5r - 0.0f));
    }

    public final boolean OooO0oo() {
        return this.orientationHelper.HISPj7KHQ7 == 0;
    }

    public final void OooOO0() {
        requestLayout();
    }

    public final int OooOO0O(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        measureChildWithMargins(oooO0o.OooO0o0(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    public final void OooOO0o(SJowARcXwM sJowARcXwM) {
        int i = this.eyd3OXAZgV;
        int i2 = this.Wja3o2vx62;
        if (i > i2) {
            sJowARcXwM.DxDJysLV5r((float) this.HISPj7KHQ7, (float) i2, (float) i);
        } else if (OooO()) {
            sJowARcXwM.Wja3o2vx62();
        } else {
            sJowARcXwM.BsUTWEAMAI();
        }
        this.debugItemDecoration.R7N8DF4OVS(this.currentKeylineState.BsUTWEAMAI());
    }

    public final void OooOOO0() {
        if (this.isDebuggingEnabled && getChildCount() >= 1) {
            int i = 0;
            while (i < getChildCount() - 1) {
                int position = getPosition(getChildAt(i));
                int i2 = i + 1;
                int position2 = getPosition(getChildAt(i2));
                if (position > position2) {
                    if (this.isDebuggingEnabled && Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "internal representation of views on the screen");
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            Log.d(TAG, "item position " + getPosition(childAt) + ", center:" + OooO0OO(childAt) + ", child index:" + i3);
                        }
                        Log.d(TAG, "==============");
                    }
                    StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, position, "Detected invalid child order. Child at index [", "] had adapter position [", "] and child at index [");
                    BsUTWEAMAI.append(i2);
                    BsUTWEAMAI.append("] had adapter position [");
                    BsUTWEAMAI.append(position2);
                    BsUTWEAMAI.append("].");
                    throw new IllegalStateException(BsUTWEAMAI.toString());
                }
                i = i2;
            }
        }
    }

    public final float OyIbF7L6XB(int i) {
        float R7N8DF4OVS = (float) (this.orientationHelper.R7N8DF4OVS() - this.HISPj7KHQ7);
        float DxDJysLV5r = this.currentKeylineState.DxDJysLV5r() * ((float) i);
        return OooO() ? R7N8DF4OVS - DxDJysLV5r : R7N8DF4OVS + DxDJysLV5r;
    }

    public final boolean canScrollHorizontally() {
        return OooO0oo();
    }

    public final boolean canScrollVertically() {
        return !OooO0oo();
    }

    public final int computeHorizontalScrollExtent(C2448o00o0O o00o0o) {
        getChildCount();
        return 0;
    }

    public final int computeHorizontalScrollOffset(C2448o00o0O o00o0o) {
        return this.HISPj7KHQ7;
    }

    public final int computeHorizontalScrollRange(C2448o00o0O o00o0o) {
        return this.eyd3OXAZgV - this.Wja3o2vx62;
    }

    public final PointF computeScrollVectorForPosition(int i) {
        return null;
    }

    public final int computeVerticalScrollExtent(C2448o00o0O o00o0o) {
        getChildCount();
        return 0;
    }

    public final int computeVerticalScrollOffset(C2448o00o0O o00o0o) {
        return this.HISPj7KHQ7;
    }

    public final int computeVerticalScrollRange(C2448o00o0O o00o0o) {
        return this.eyd3OXAZgV - this.Wja3o2vx62;
    }

    public final C2435Oooooo generateDefaultLayoutParams() {
        return new C2435Oooooo(-2, -2);
    }

    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float centerY = (float) rect.centerY();
        if (OooO0oo()) {
            centerY = (float) rect.centerX();
        }
        OooO0oO(this.currentKeylineState.BsUTWEAMAI(), centerY, true).getClass();
        throw null;
    }

    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public final void measureChildWithMargins(View view, int i, int i2) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.carouselStrategy.HISPj7KHQ7(recyclerView.getContext());
        OooOO0();
        recyclerView.addOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    public final void onDetachedFromWindow(RecyclerView recyclerView, OooO0o oooO0o) {
        onDetachedFromWindow(recyclerView);
        recyclerView.removeOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        if (r10 == 1) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0043, code lost:
        if (OooO() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (r10 == 1) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
        if (OooO() != false) goto L_0x0051;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0056 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onFocusSearchFailed(android.view.View r7, int r8, androidx.recyclerview.widget.OooO0o r9, oOOO0O0O.o00OoO.C2448o00o0O r10) {
        /*
            r6 = this;
            int r10 = r6.getChildCount()
            r0 = 0
            if (r10 != 0) goto L_0x0008
            return r0
        L_0x0008:
            oOOO0O0O.o0OoO.DxDJysLV5r r10 = r6.orientationHelper
            int r10 = r10.HISPj7KHQ7
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = -1
            r3 = 1
            if (r8 == r3) goto L_0x0053
            r4 = 2
            if (r8 == r4) goto L_0x0051
            r4 = 17
            if (r8 == r4) goto L_0x0049
            r4 = 33
            if (r8 == r4) goto L_0x0046
            r4 = 66
            if (r8 == r4) goto L_0x003d
            r4 = 130(0x82, float:1.82E-43)
            if (r8 == r4) goto L_0x003a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r4 = "Unknown focus request:"
            r10.<init>(r4)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            java.lang.String r10 = "CarouselLayoutManager"
            android.util.Log.d(r10, r8)
        L_0x0038:
            r8 = r1
            goto L_0x0054
        L_0x003a:
            if (r10 != r3) goto L_0x0038
            goto L_0x0051
        L_0x003d:
            if (r10 != 0) goto L_0x0038
            boolean r8 = r6.OooO()
            if (r8 == 0) goto L_0x0051
            goto L_0x0053
        L_0x0046:
            if (r10 != r3) goto L_0x0038
            goto L_0x0053
        L_0x0049:
            if (r10 != 0) goto L_0x0038
            boolean r8 = r6.OooO()
            if (r8 == 0) goto L_0x0053
        L_0x0051:
            r8 = r3
            goto L_0x0054
        L_0x0053:
            r8 = r2
        L_0x0054:
            if (r8 != r1) goto L_0x0057
            return r0
        L_0x0057:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            if (r8 != r2) goto L_0x0096
            int r7 = r6.getPosition(r7)
            if (r7 != 0) goto L_0x0066
            return r0
        L_0x0066:
            android.view.View r7 = r6.getChildAt(r10)
            int r7 = r6.getPosition(r7)
            int r7 = r7 - r3
            if (r7 < 0) goto L_0x0085
            int r8 = r6.getItemCount()
            if (r7 < r8) goto L_0x0078
            goto L_0x0085
        L_0x0078:
            r6.OyIbF7L6XB(r7)
            androidx.recyclerview.widget.OooOO0o r7 = r9.OooO0o0(r7, r4)
            android.view.View r7 = r7.itemView
            r6.measureChildWithMargins(r7, r10, r10)
            throw r0
        L_0x0085:
            boolean r7 = r6.OooO()
            if (r7 == 0) goto L_0x0091
            int r7 = r6.getChildCount()
            int r10 = r7 + -1
        L_0x0091:
            android.view.View r7 = r6.getChildAt(r10)
            goto L_0x00d7
        L_0x0096:
            int r7 = r6.getPosition(r7)
            int r8 = r6.getItemCount()
            int r8 = r8 - r3
            if (r7 != r8) goto L_0x00a2
            return r0
        L_0x00a2:
            int r7 = r6.getChildCount()
            int r7 = r7 - r3
            android.view.View r7 = r6.getChildAt(r7)
            int r7 = r6.getPosition(r7)
            int r7 = r7 + r3
            if (r7 < 0) goto L_0x00c6
            int r8 = r6.getItemCount()
            if (r7 < r8) goto L_0x00b9
            goto L_0x00c6
        L_0x00b9:
            r6.OyIbF7L6XB(r7)
            androidx.recyclerview.widget.OooOO0o r7 = r9.OooO0o0(r7, r4)
            android.view.View r7 = r7.itemView
            r6.measureChildWithMargins(r7, r10, r10)
            throw r0
        L_0x00c6:
            boolean r7 = r6.OooO()
            if (r7 == 0) goto L_0x00cd
            goto L_0x00d3
        L_0x00cd:
            int r7 = r6.getChildCount()
            int r10 = r7 + -1
        L_0x00d3:
            android.view.View r7 = r6.getChildAt(r10)
        L_0x00d7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.OooO0o, oOOO0O0O.o00OoO.o00o0O):android.view.View");
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        getItemCount();
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        getItemCount();
    }

    public final void onLayoutChildren(OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (o00o0o.Wja3o2vx62() <= 0 || ((float) OooO0O0()) <= 0.0f) {
            removeAndRecycleAllViews(oooO0o);
            this.currentFillStartPosition = 0;
            return;
        }
        OooO();
        measureChildWithMargins(oooO0o.OooO0o0(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    public final void onLayoutCompleted(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            this.currentFillStartPosition = 0;
        } else {
            this.currentFillStartPosition = getPosition(getChildAt(0));
        }
        OooOOO0();
    }

    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    public final int scrollHorizontallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (OooO0oo()) {
            return OooOO0O(i, oooO0o, o00o0o);
        }
        return 0;
    }

    public final void scrollToPosition(int i) {
        this.currentEstimatedPosition = i;
    }

    public final int scrollVerticallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (canScrollVertically()) {
            return OooOO0O(i, oooO0o, o00o0o);
        }
        return 0;
    }

    public final void setOrientation(int i) {
        C5009eyd3OXAZgV eyd3oxazgv;
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll((String) null);
            DxDJysLV5r dxDJysLV5r = this.orientationHelper;
            if (dxDJysLV5r == null || i != dxDJysLV5r.HISPj7KHQ7) {
                if (i == 0) {
                    eyd3oxazgv = new C5009eyd3OXAZgV(this, 1);
                } else if (i == 1) {
                    eyd3oxazgv = new C5009eyd3OXAZgV(this, 0);
                } else {
                    throw new IllegalArgumentException("invalid orientation");
                }
                this.orientationHelper = eyd3oxazgv;
                OooOO0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "invalid orientation:"));
    }

    public final void smoothScrollToPosition(RecyclerView recyclerView, C2448o00o0O o00o0o, int i) {
        C5007HISPj7KHQ7 hISPj7KHQ7 = new C5007HISPj7KHQ7(this, recyclerView.getContext());
        hISPj7KHQ7.setTargetPosition(i);
        startSmoothScroll(hISPj7KHQ7);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.isDebuggingEnabled = false;
        this.debugItemDecoration = new C5008Wja3o2vx62();
        this.currentFillStartPosition = 0;
        this.recyclerViewSizeChangeListener = new C6931OooOO0o(this, 3);
        this.currentEstimatedPosition = -1;
        this.carouselAlignment = 0;
        this.carouselStrategy = new OyIbF7L6XB();
        OooOO0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.BsUTWEAMAI);
            this.carouselAlignment = obtainStyledAttributes.getInt(0, 0);
            OooOO0();
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
