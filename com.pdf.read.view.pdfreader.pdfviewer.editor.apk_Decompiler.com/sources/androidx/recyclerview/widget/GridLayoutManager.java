package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2402OooOoO;
import oOOO0O0O.o00OoO.C2404OooOoOO;
import oOOO0O0O.o00OoO.C2406OooOoo0;
import oOOO0O0O.o00OoO.C2415Oooo0OO;
import oOOO0O0O.o00OoO.C2416Oooo0o;
import oOOO0O0O.o00OoO.C2417Oooo0o0;
import oOOO0O0O.o00OoO.C2434OooooOo;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    private static final String TAG = "GridLayoutManager";
    public final SparseIntArray BsUTWEAMAI = new SparseIntArray();
    public View[] DxDJysLV5r;
    public boolean HISPj7KHQ7 = false;
    public final SparseIntArray R7N8DF4OVS = new SparseIntArray();
    public final Rect SJowARcXwM = new Rect();
    public int Wja3o2vx62 = -1;
    public final C2402OooOoO cWbN6pumKk = new C2406OooOoo0();
    public int[] eyd3OXAZgV;
    private boolean mUsingSpansToEstimateScrollBarDimensions;

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o00OoO.OooOoO, oOOO0O0O.o00OoO.OooOoo0] */
    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        OooOOo(C0369OooO0o0.getProperties(context, attributeSet, i, i2).Wja3o2vx62);
    }

    public final void OooO(int i) {
        int i2;
        int[] iArr = this.eyd3OXAZgV;
        int i3 = this.Wja3o2vx62;
        if (!(iArr != null && iArr.length == i3 + 1 && iArr[iArr.length - 1] == i)) {
            iArr = new int[(i3 + 1)];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.eyd3OXAZgV = iArr;
    }

    public final int OooOO0(C2448o00o0O o00o0o) {
        if (!(getChildCount() == 0 || o00o0o.Wja3o2vx62() == 0)) {
            ensureLayoutState();
            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            boolean z = !isSmoothScrollbarEnabled;
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(z, true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(z, true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                int position = getPosition(findFirstVisibleChildClosestToStart);
                int i = this.Wja3o2vx62;
                C2402OooOoO oooOoO = this.cWbN6pumKk;
                int HISPj7KHQ72 = oooOoO.HISPj7KHQ7(position, i);
                int HISPj7KHQ73 = oooOoO.HISPj7KHQ7(getPosition(findFirstVisibleChildClosestToEnd), this.Wja3o2vx62);
                int max = this.mShouldReverseLayout ? Math.max(0, ((oooOoO.HISPj7KHQ7(o00o0o.Wja3o2vx62() - 1, this.Wja3o2vx62) + 1) - Math.max(HISPj7KHQ72, HISPj7KHQ73)) - 1) : Math.max(0, Math.min(HISPj7KHQ72, HISPj7KHQ73));
                if (!isSmoothScrollbarEnabled) {
                    return max;
                }
                return Math.round((((float) max) * (((float) Math.abs(this.mOrientationHelper.Wja3o2vx62(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.BsUTWEAMAI(findFirstVisibleChildClosestToStart))) / ((float) ((oooOoO.HISPj7KHQ7(getPosition(findFirstVisibleChildClosestToEnd), this.Wja3o2vx62) - oooOoO.HISPj7KHQ7(getPosition(findFirstVisibleChildClosestToStart), this.Wja3o2vx62)) + 1)))) + ((float) (this.mOrientationHelper.OooO0O0() - this.mOrientationHelper.BsUTWEAMAI(findFirstVisibleChildClosestToStart))));
            }
        }
        return 0;
    }

    public final int OooOO0O(C2448o00o0O o00o0o) {
        if (!(getChildCount() == 0 || o00o0o.Wja3o2vx62() == 0)) {
            ensureLayoutState();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
                C2402OooOoO oooOoO = this.cWbN6pumKk;
                if (!isSmoothScrollbarEnabled) {
                    return oooOoO.HISPj7KHQ7(o00o0o.Wja3o2vx62() - 1, this.Wja3o2vx62) + 1;
                }
                int Wja3o2vx622 = this.mOrientationHelper.Wja3o2vx62(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.BsUTWEAMAI(findFirstVisibleChildClosestToStart);
                int HISPj7KHQ72 = oooOoO.HISPj7KHQ7(getPosition(findFirstVisibleChildClosestToStart), this.Wja3o2vx62);
                return (int) ((((float) Wja3o2vx622) / ((float) ((oooOoO.HISPj7KHQ7(getPosition(findFirstVisibleChildClosestToEnd), this.Wja3o2vx62) - HISPj7KHQ72) + 1))) * ((float) (oooOoO.HISPj7KHQ7(o00o0o.Wja3o2vx62() - 1, this.Wja3o2vx62) + 1)));
            }
        }
        return 0;
    }

    public final void OooOO0o() {
        View[] viewArr = this.DxDJysLV5r;
        if (viewArr == null || viewArr.length != this.Wja3o2vx62) {
            this.DxDJysLV5r = new View[this.Wja3o2vx62];
        }
    }

    public final int OooOOO(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        boolean z = o00o0o.cWbN6pumKk;
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        if (!z) {
            return oooOoO.HISPj7KHQ7(i, this.Wja3o2vx62);
        }
        int Wja3o2vx622 = oooO0o.Wja3o2vx62(i);
        if (Wja3o2vx622 != -1) {
            return oooOoO.HISPj7KHQ7(Wja3o2vx622, this.Wja3o2vx62);
        }
        C2371HISPj7KHQ7.OooOOo0(i, "Cannot find span size for pre layout position. ", TAG);
        return 0;
    }

    public final int OooOOO0(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.eyd3OXAZgV;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.eyd3OXAZgV;
        int i3 = this.Wja3o2vx62;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int OooOOOO(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        boolean z = o00o0o.cWbN6pumKk;
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        if (!z) {
            return oooOoO.Wja3o2vx62(i, this.Wja3o2vx62);
        }
        int i2 = this.R7N8DF4OVS.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int Wja3o2vx622 = oooO0o.Wja3o2vx62(i);
        if (Wja3o2vx622 != -1) {
            return oooOoO.Wja3o2vx62(Wja3o2vx622, this.Wja3o2vx62);
        }
        C2371HISPj7KHQ7.OooOOo0(i, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:", TAG);
        return 0;
    }

    public final int OooOOOo(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        boolean z = o00o0o.cWbN6pumKk;
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        if (!z) {
            oooOoO.getClass();
            return 1;
        }
        int i2 = this.BsUTWEAMAI.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (oooO0o.Wja3o2vx62(i) == -1) {
            C2371HISPj7KHQ7.OooOOo0(i, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:", TAG);
            return 1;
        }
        oooOoO.getClass();
        return 1;
    }

    public final void OooOOo(int i) {
        if (i != this.Wja3o2vx62) {
            this.HISPj7KHQ7 = true;
            if (i >= 1) {
                this.Wja3o2vx62 = i;
                this.cWbN6pumKk.DxDJysLV5r();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Span count should be at least 1. Provided "));
        }
    }

    public final void OooOOo0(View view, int i, boolean z) {
        int i2;
        int i3;
        C2404OooOoOO oooOoOO = (C2404OooOoOO) view.getLayoutParams();
        Rect rect = oooOoOO.Wja3o2vx62;
        int i4 = rect.top + rect.bottom + oooOoOO.topMargin + oooOoOO.bottomMargin;
        int i5 = rect.left + rect.right + oooOoOO.leftMargin + oooOoOO.rightMargin;
        int OooOOO0 = OooOOO0(oooOoOO.BsUTWEAMAI, oooOoOO.R7N8DF4OVS);
        if (this.mOrientation == 1) {
            i2 = C0369OooO0o0.getChildMeasureSpec(OooOOO0, i, i5, oooOoOO.width, false);
            i3 = C0369OooO0o0.getChildMeasureSpec(this.mOrientationHelper.OooO0OO(), getHeightMode(), i4, oooOoOO.height, true);
        } else {
            int childMeasureSpec = C0369OooO0o0.getChildMeasureSpec(OooOOO0, i, i4, oooOoOO.height, false);
            int childMeasureSpec2 = C0369OooO0o0.getChildMeasureSpec(this.mOrientationHelper.OooO0OO(), getWidthMode(), i5, oooOoOO.width, true);
            i3 = childMeasureSpec;
            i2 = childMeasureSpec2;
        }
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        if (z ? shouldReMeasureChild(view, i2, i3, oooooo) : shouldMeasureChild(view, i2, i3, oooooo)) {
            view.measure(i2, i3);
        }
    }

    public final void OooOOoo() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        OooO(height - paddingTop);
    }

    public final boolean checkLayoutParams(C2435Oooooo oooooo) {
        return oooooo instanceof C2404OooOoOO;
    }

    public final void collectPrefetchPositionsForLayoutState(C2448o00o0O o00o0o, C2416Oooo0o oooo0o, C2434OooooOo oooooOo) {
        int i = this.Wja3o2vx62;
        for (int i2 = 0; i2 < this.Wja3o2vx62 && (r3 = oooo0o.DxDJysLV5r) >= 0 && r3 < o00o0o.Wja3o2vx62() && i > 0; i2++) {
            ((BsUTWEAMAI) oooooOo).HISPj7KHQ7(oooo0o.DxDJysLV5r, Math.max(0, oooo0o.cWbN6pumKk));
            this.cWbN6pumKk.getClass();
            i--;
            oooo0o.DxDJysLV5r += oooo0o.BsUTWEAMAI;
        }
    }

    public final int computeHorizontalScrollOffset(C2448o00o0O o00o0o) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? OooOO0(o00o0o) : super.computeHorizontalScrollOffset(o00o0o);
    }

    public final int computeHorizontalScrollRange(C2448o00o0O o00o0o) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? OooOO0O(o00o0o) : super.computeHorizontalScrollRange(o00o0o);
    }

    public final int computeVerticalScrollOffset(C2448o00o0O o00o0o) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? OooOO0(o00o0o) : super.computeVerticalScrollOffset(o00o0o);
    }

    public final int computeVerticalScrollRange(C2448o00o0O o00o0o) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? OooOO0O(o00o0o) : super.computeVerticalScrollRange(o00o0o);
    }

    public final View findReferenceChild(OooO0o oooO0o, C2448o00o0O o00o0o, boolean z, boolean z2) {
        int i;
        int i2;
        int childCount = getChildCount();
        int i3 = 1;
        if (z2) {
            i2 = getChildCount() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = childCount;
            i2 = 0;
        }
        int Wja3o2vx622 = o00o0o.Wja3o2vx62();
        ensureLayoutState();
        int OooO0O0 = this.mOrientationHelper.OooO0O0();
        int cWbN6pumKk2 = this.mOrientationHelper.cWbN6pumKk();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View childAt = getChildAt(i2);
            int position = getPosition(childAt);
            if (position >= 0 && position < Wja3o2vx622 && OooOOOO(position, oooO0o, o00o0o) == 0) {
                if (((C2435Oooooo) childAt.getLayoutParams()).HISPj7KHQ7.isRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.BsUTWEAMAI(childAt) < cWbN6pumKk2 && this.mOrientationHelper.Wja3o2vx62(childAt) >= OooO0O0) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2;
    }

    public final C2435Oooooo generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C2404OooOoOO(-2, -1) : new C2404OooOoOO(-1, -2);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00OoO.Oooooo, oOOO0O0O.o00OoO.OooOoOO] */
    public final C2435Oooooo generateLayoutParams(Context context, AttributeSet attributeSet) {
        ? oooooo = new C2435Oooooo(context, attributeSet);
        oooooo.BsUTWEAMAI = -1;
        oooooo.R7N8DF4OVS = 0;
        return oooooo;
    }

    public final int getColumnCountForAccessibility(OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (this.mOrientation == 1) {
            return this.Wja3o2vx62;
        }
        if (o00o0o.Wja3o2vx62() < 1) {
            return 0;
        }
        return OooOOO(o00o0o.Wja3o2vx62() - 1, oooO0o, o00o0o) + 1;
    }

    public final int getRowCountForAccessibility(OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (this.mOrientation == 0) {
            return this.Wja3o2vx62;
        }
        if (o00o0o.Wja3o2vx62() < 1) {
            return 0;
        }
        return OooOOO(o00o0o.Wja3o2vx62() - 1, oooO0o, o00o0o) + 1;
    }

    public final void layoutChunk(OooO0o oooO0o, C2448o00o0O o00o0o, C2416Oooo0o oooo0o, C2417Oooo0o0 oooo0o0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z;
        View Wja3o2vx622;
        OooO0o oooO0o2 = oooO0o;
        C2448o00o0O o00o0o2 = o00o0o;
        C2416Oooo0o oooo0o2 = oooo0o;
        C2417Oooo0o0 oooo0o02 = oooo0o0;
        int OooO00o = this.mOrientationHelper.OooO00o();
        boolean z2 = OooO00o != 1073741824;
        int i14 = getChildCount() > 0 ? this.eyd3OXAZgV[this.Wja3o2vx62] : 0;
        if (z2) {
            OooOOoo();
        }
        boolean z3 = oooo0o2.BsUTWEAMAI == 1;
        int i15 = this.Wja3o2vx62;
        if (!z3) {
            i15 = OooOOOO(oooo0o2.DxDJysLV5r, oooO0o2, o00o0o2) + OooOOOo(oooo0o2.DxDJysLV5r, oooO0o2, o00o0o2);
        }
        int i16 = 0;
        while (i16 < this.Wja3o2vx62 && (r14 = oooo0o2.DxDJysLV5r) >= 0 && r14 < o00o0o.Wja3o2vx62() && i15 > 0) {
            int i17 = oooo0o2.DxDJysLV5r;
            int OooOOOo = OooOOOo(i17, oooO0o2, o00o0o2);
            if (OooOOOo <= this.Wja3o2vx62) {
                i15 -= OooOOOo;
                if (i15 < 0 || (Wja3o2vx622 = oooo0o2.Wja3o2vx62(oooO0o2)) == null) {
                    break;
                }
                this.DxDJysLV5r[i16] = Wja3o2vx622;
                i16++;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(C8900eyd3OXAZgV.BsUTWEAMAI(i17, OooOOOo, "Item at position ", " requires ", " spans but GridLayoutManager has only "), this.Wja3o2vx62, " spans."));
            }
        }
        if (i16 == 0) {
            oooo0o02.Wja3o2vx62 = true;
            return;
        }
        if (z3) {
            i = 1;
            i2 = i16;
            i3 = 0;
        } else {
            i3 = i16 - 1;
            i2 = -1;
            i = -1;
        }
        int i18 = 0;
        while (i3 != i2) {
            View view = this.DxDJysLV5r[i3];
            C2404OooOoOO oooOoOO = (C2404OooOoOO) view.getLayoutParams();
            int OooOOOo2 = OooOOOo(getPosition(view), oooO0o2, o00o0o2);
            oooOoOO.R7N8DF4OVS = OooOOOo2;
            oooOoOO.BsUTWEAMAI = i18;
            i18 += OooOOOo2;
            i3 += i;
        }
        float f = 0.0f;
        int i19 = 0;
        for (int i20 = 0; i20 < i16; i20++) {
            View view2 = this.DxDJysLV5r[i20];
            if (oooo0o2.OooO0O0 != null) {
                z = false;
                if (z3) {
                    addDisappearingView(view2);
                } else {
                    addDisappearingView(view2, 0);
                }
            } else if (z3) {
                addView(view2);
                z = false;
            } else {
                z = false;
                addView(view2, 0);
            }
            calculateItemDecorationsForChild(view2, this.SJowARcXwM);
            OooOOo0(view2, OooO00o, z);
            int eyd3OXAZgV2 = this.mOrientationHelper.eyd3OXAZgV(view2);
            if (eyd3OXAZgV2 > i19) {
                i19 = eyd3OXAZgV2;
            }
            float DxDJysLV5r2 = (((float) this.mOrientationHelper.DxDJysLV5r(view2)) * 1.0f) / ((float) ((C2404OooOoOO) view2.getLayoutParams()).R7N8DF4OVS);
            if (DxDJysLV5r2 > f) {
                f = DxDJysLV5r2;
            }
        }
        if (z2) {
            OooO(Math.max(Math.round(f * ((float) this.Wja3o2vx62)), i14));
            i19 = 0;
            for (int i21 = 0; i21 < i16; i21++) {
                View view3 = this.DxDJysLV5r[i21];
                OooOOo0(view3, 1073741824, true);
                int eyd3OXAZgV3 = this.mOrientationHelper.eyd3OXAZgV(view3);
                if (eyd3OXAZgV3 > i19) {
                    i19 = eyd3OXAZgV3;
                }
            }
        }
        for (int i22 = 0; i22 < i16; i22++) {
            View view4 = this.DxDJysLV5r[i22];
            if (this.mOrientationHelper.eyd3OXAZgV(view4) != i19) {
                C2404OooOoOO oooOoOO2 = (C2404OooOoOO) view4.getLayoutParams();
                Rect rect = oooOoOO2.Wja3o2vx62;
                int i23 = rect.top + rect.bottom + oooOoOO2.topMargin + oooOoOO2.bottomMargin;
                int i24 = rect.left + rect.right + oooOoOO2.leftMargin + oooOoOO2.rightMargin;
                int OooOOO0 = OooOOO0(oooOoOO2.BsUTWEAMAI, oooOoOO2.R7N8DF4OVS);
                if (this.mOrientation == 1) {
                    i13 = C0369OooO0o0.getChildMeasureSpec(OooOOO0, 1073741824, i24, oooOoOO2.width, false);
                    i12 = View.MeasureSpec.makeMeasureSpec(i19 - i23, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i19 - i24, 1073741824);
                    i12 = C0369OooO0o0.getChildMeasureSpec(OooOOO0, 1073741824, i23, oooOoOO2.height, false);
                    i13 = makeMeasureSpec;
                }
                if (shouldReMeasureChild(view4, i13, i12, (C2435Oooooo) view4.getLayoutParams())) {
                    view4.measure(i13, i12);
                }
            }
        }
        int i25 = 0;
        oooo0o02.HISPj7KHQ7 = i19;
        if (this.mOrientation != 1) {
            if (oooo0o2.R7N8DF4OVS == -1) {
                int i26 = oooo0o2.Wja3o2vx62;
                i7 = i26 - i19;
                i6 = i26;
            } else {
                int i27 = oooo0o2.Wja3o2vx62;
                i6 = i27 + i19;
                i7 = i27;
            }
            i5 = 0;
            i4 = 0;
        } else if (oooo0o2.R7N8DF4OVS == -1) {
            i4 = oooo0o2.Wja3o2vx62;
            i5 = i4 - i19;
            i7 = 0;
            i6 = 0;
        } else {
            int i28 = oooo0o2.Wja3o2vx62;
            i5 = i28;
            i6 = 0;
            i4 = i28 + i19;
            i7 = 0;
        }
        while (i25 < i16) {
            View view5 = this.DxDJysLV5r[i25];
            C2404OooOoOO oooOoOO3 = (C2404OooOoOO) view5.getLayoutParams();
            if (this.mOrientation != 1) {
                int paddingTop = getPaddingTop() + this.eyd3OXAZgV[oooOoOO3.BsUTWEAMAI];
                i11 = i7;
                i10 = i6;
                i9 = paddingTop;
                i8 = this.mOrientationHelper.DxDJysLV5r(view5) + paddingTop;
            } else if (isLayoutRTL()) {
                int paddingLeft = getPaddingLeft() + this.eyd3OXAZgV[this.Wja3o2vx62 - oooOoOO3.BsUTWEAMAI];
                i10 = paddingLeft;
                i9 = i5;
                i8 = i4;
                i11 = paddingLeft - this.mOrientationHelper.DxDJysLV5r(view5);
            } else {
                int paddingLeft2 = getPaddingLeft() + this.eyd3OXAZgV[oooOoOO3.BsUTWEAMAI];
                i10 = this.mOrientationHelper.DxDJysLV5r(view5) + paddingLeft2;
                i9 = i5;
                i8 = i4;
                i11 = paddingLeft2;
            }
            layoutDecoratedWithMargins(view5, i11, i9, i10, i8);
            if (oooOoOO3.HISPj7KHQ7.isRemoved() || oooOoOO3.HISPj7KHQ7.isUpdated()) {
                oooo0o02.eyd3OXAZgV = true;
            }
            oooo0o02.DxDJysLV5r |= view5.hasFocusable();
            i25++;
            i7 = i11;
            i6 = i10;
            i5 = i9;
            i4 = i8;
        }
        Arrays.fill(this.DxDJysLV5r, (Object) null);
    }

    public final void onAnchorReady(OooO0o oooO0o, C2448o00o0O o00o0o, C2415Oooo0OO oooo0OO, int i) {
        super.onAnchorReady(oooO0o, o00o0o, oooo0OO, i);
        OooOOoo();
        if (o00o0o.Wja3o2vx62() > 0 && !o00o0o.cWbN6pumKk) {
            boolean z = i == 1;
            int OooOOOO = OooOOOO(oooo0OO.Wja3o2vx62, oooO0o, o00o0o);
            if (z) {
                while (OooOOOO > 0) {
                    int i2 = oooo0OO.Wja3o2vx62;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    oooo0OO.Wja3o2vx62 = i3;
                    OooOOOO = OooOOOO(i3, oooO0o, o00o0o);
                }
            } else {
                int Wja3o2vx622 = o00o0o.Wja3o2vx62() - 1;
                int i4 = oooo0OO.Wja3o2vx62;
                while (i4 < Wja3o2vx622) {
                    int i5 = i4 + 1;
                    int OooOOOO2 = OooOOOO(i5, oooO0o, o00o0o);
                    if (OooOOOO2 <= OooOOOO) {
                        break;
                    }
                    i4 = i5;
                    OooOOOO = OooOOOO2;
                }
                oooo0OO.Wja3o2vx62 = i4;
            }
        }
        OooOO0o();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d1, code lost:
        if (r13 == (r2 > r15)) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00f1, code lost:
        if (r13 == r10) goto L_0x00f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.OooO0o r26, oOOO0O0O.o00OoO.C2448o00o0O r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = r27
            android.view.View r3 = r23.findContainingItemView(r24)
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            oOOO0O0O.o00OoO.OooOoOO r5 = (oOOO0O0O.o00OoO.C2404OooOoOO) r5
            int r6 = r5.BsUTWEAMAI
            int r5 = r5.R7N8DF4OVS
            int r5 = r5 + r6
            android.view.View r7 = super.onFocusSearchFailed(r24, r25, r26, r27)
            if (r7 != 0) goto L_0x0020
            return r4
        L_0x0020:
            r7 = r25
            int r7 = r0.convertFocusDirectionToLayoutDirection(r7)
            r9 = 1
            if (r7 != r9) goto L_0x002b
            r7 = r9
            goto L_0x002c
        L_0x002b:
            r7 = 0
        L_0x002c:
            boolean r10 = r0.mShouldReverseLayout
            r11 = -1
            if (r7 == r10) goto L_0x0039
            int r7 = r23.getChildCount()
            int r7 = r7 - r9
            r10 = r11
            r12 = r10
            goto L_0x0040
        L_0x0039:
            int r7 = r23.getChildCount()
            r10 = r7
            r12 = r9
            r7 = 0
        L_0x0040:
            int r13 = r0.mOrientation
            if (r13 != r9) goto L_0x004c
            boolean r13 = r23.isLayoutRTL()
            if (r13 == 0) goto L_0x004c
            r13 = r9
            goto L_0x004d
        L_0x004c:
            r13 = 0
        L_0x004d:
            int r14 = r0.OooOOO(r7, r1, r2)
            r15 = r11
            r16 = r15
            r8 = 0
            r17 = 0
            r11 = r7
            r7 = r4
        L_0x0059:
            if (r11 == r10) goto L_0x0065
            int r9 = r0.OooOOO(r11, r1, r2)
            android.view.View r1 = r0.getChildAt(r11)
            if (r1 != r3) goto L_0x0069
        L_0x0065:
            r21 = r7
            goto L_0x0137
        L_0x0069:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0082
            if (r9 == r14) goto L_0x0082
            if (r4 == 0) goto L_0x0074
            goto L_0x0065
        L_0x0074:
            r18 = r3
            r21 = r7
        L_0x0078:
            r19 = r8
            r20 = r10
        L_0x007c:
            r7 = r16
            r8 = r17
            goto L_0x0123
        L_0x0082:
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            oOOO0O0O.o00OoO.OooOoOO r9 = (oOOO0O0O.o00OoO.C2404OooOoOO) r9
            int r2 = r9.BsUTWEAMAI
            r18 = r3
            int r3 = r9.R7N8DF4OVS
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x009a
            if (r2 != r6) goto L_0x009a
            if (r3 != r5) goto L_0x009a
            return r1
        L_0x009a:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00a2
            if (r4 == 0) goto L_0x00aa
        L_0x00a2:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00b5
            if (r7 != 0) goto L_0x00b5
        L_0x00aa:
            r21 = r7
        L_0x00ac:
            r19 = r8
            r20 = r10
            r7 = r16
            r8 = r17
            goto L_0x00f3
        L_0x00b5:
            int r19 = java.lang.Math.max(r2, r6)
            int r20 = java.lang.Math.min(r3, r5)
            r21 = r7
            int r7 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00d4
            if (r7 <= r8) goto L_0x00ca
        L_0x00c9:
            goto L_0x00ac
        L_0x00ca:
            if (r7 != r8) goto L_0x0078
            if (r2 <= r15) goto L_0x00d0
            r7 = 1
            goto L_0x00d1
        L_0x00d0:
            r7 = 0
        L_0x00d1:
            if (r13 != r7) goto L_0x0078
            goto L_0x00c9
        L_0x00d4:
            if (r4 != 0) goto L_0x0078
            r19 = r8
            r20 = r10
            r8 = 0
            r10 = 1
            boolean r22 = r0.isViewPartiallyVisible(r1, r8, r10)
            if (r22 == 0) goto L_0x007c
            r8 = r17
            if (r7 <= r8) goto L_0x00e9
            r7 = r16
            goto L_0x00f3
        L_0x00e9:
            if (r7 != r8) goto L_0x0121
            r7 = r16
            if (r2 <= r7) goto L_0x00f0
            goto L_0x00f1
        L_0x00f0:
            r10 = 0
        L_0x00f1:
            if (r13 != r10) goto L_0x0123
        L_0x00f3:
            boolean r10 = r1.hasFocusable()
            if (r10 == 0) goto L_0x010f
            int r4 = r9.BsUTWEAMAI
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r2 = r3 - r2
            r15 = r4
            r16 = r7
            r17 = r8
            r7 = r21
            r4 = r1
            r8 = r2
            goto L_0x012b
        L_0x010f:
            int r7 = r9.BsUTWEAMAI
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r17 = r3 - r2
            r16 = r7
            r8 = r19
            r7 = r1
            goto L_0x012b
        L_0x0121:
            r7 = r16
        L_0x0123:
            r16 = r7
            r17 = r8
            r8 = r19
            r7 = r21
        L_0x012b:
            int r11 = r11 + r12
            r1 = r26
            r2 = r27
            r3 = r18
            r10 = r20
            r9 = 1
            goto L_0x0059
        L_0x0137:
            if (r4 == 0) goto L_0x013a
            goto L_0x013c
        L_0x013a:
            r4 = r21
        L_0x013c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.OooO0o, oOOO0O0O.o00OoO.o00o0O):android.view.View");
    }

    public final void onInitializeAccessibilityNodeInfo(OooO0o oooO0o, C2448o00o0O o00o0o, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(oooO0o, o00o0o, r7n8df4ovs);
        r7n8df4ovs.OooOoOO(GridView.class.getName());
    }

    public final void onInitializeAccessibilityNodeInfoForItem(OooO0o oooO0o, C2448o00o0O o00o0o, View view, R7N8DF4OVS r7n8df4ovs) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C2404OooOoOO)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, r7n8df4ovs);
            return;
        }
        C2404OooOoOO oooOoOO = (C2404OooOoOO) layoutParams;
        int OooOOO = OooOOO(oooOoOO.HISPj7KHQ7.getLayoutPosition(), oooO0o, o00o0o);
        if (this.mOrientation == 0) {
            r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(oooOoOO.BsUTWEAMAI, oooOoOO.R7N8DF4OVS, OooOOO, 1, false, false));
            return;
        }
        r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(OooOOO, 1, oooOoOO.BsUTWEAMAI, oooOoOO.R7N8DF4OVS, false, false));
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        oooOoO.DxDJysLV5r();
        oooOoO.Wja3o2vx62.clear();
    }

    public final void onItemsChanged(RecyclerView recyclerView) {
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        oooOoO.DxDJysLV5r();
        oooOoO.Wja3o2vx62.clear();
    }

    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        oooOoO.DxDJysLV5r();
        oooOoO.Wja3o2vx62.clear();
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        oooOoO.DxDJysLV5r();
        oooOoO.Wja3o2vx62.clear();
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        C2402OooOoO oooOoO = this.cWbN6pumKk;
        oooOoO.DxDJysLV5r();
        oooOoO.Wja3o2vx62.clear();
    }

    public final void onLayoutChildren(OooO0o oooO0o, C2448o00o0O o00o0o) {
        boolean z = o00o0o.cWbN6pumKk;
        SparseIntArray sparseIntArray = this.R7N8DF4OVS;
        SparseIntArray sparseIntArray2 = this.BsUTWEAMAI;
        if (z) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C2404OooOoOO oooOoOO = (C2404OooOoOO) getChildAt(i).getLayoutParams();
                int layoutPosition = oooOoOO.HISPj7KHQ7.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, oooOoOO.R7N8DF4OVS);
                sparseIntArray.put(layoutPosition, oooOoOO.BsUTWEAMAI);
            }
        }
        super.onLayoutChildren(oooO0o, o00o0o);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public final void onLayoutCompleted(C2448o00o0O o00o0o) {
        super.onLayoutCompleted(o00o0o);
        this.HISPj7KHQ7 = false;
    }

    public final int scrollHorizontallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        OooOOoo();
        OooOO0o();
        return super.scrollHorizontallyBy(i, oooO0o, o00o0o);
    }

    public final int scrollVerticallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        OooOOoo();
        OooOO0o();
        return super.scrollVerticallyBy(i, oooO0o, o00o0o);
    }

    public final void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.eyd3OXAZgV == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            i4 = C0369OooO0o0.chooseSize(i2, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.eyd3OXAZgV;
            i3 = C0369OooO0o0.chooseSize(i, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            i3 = C0369OooO0o0.chooseSize(i, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.eyd3OXAZgV;
            i4 = C0369OooO0o0.chooseSize(i2, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    public final void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.HISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o00OoO.Oooooo, oOOO0O0O.o00OoO.OooOoOO] */
    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o00OoO.Oooooo, oOOO0O0O.o00OoO.OooOoOO] */
    public final C2435Oooooo generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ? oooooo = new C2435Oooooo((ViewGroup.MarginLayoutParams) layoutParams);
            oooooo.BsUTWEAMAI = -1;
            oooooo.R7N8DF4OVS = 0;
            return oooooo;
        }
        ? oooooo2 = new C2435Oooooo(layoutParams);
        oooooo2.BsUTWEAMAI = -1;
        oooooo2.R7N8DF4OVS = 0;
        return oooooo2;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o00OoO.OooOoO, oOOO0O0O.o00OoO.OooOoo0] */
    public GridLayoutManager(int i) {
        OooOOo(i);
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [oOOO0O0O.o00OoO.OooOoO, oOOO0O0O.o00OoO.OooOoo0] */
    public GridLayoutManager(int i, int i2) {
        super(1, false);
        OooOOo(i);
    }
}
