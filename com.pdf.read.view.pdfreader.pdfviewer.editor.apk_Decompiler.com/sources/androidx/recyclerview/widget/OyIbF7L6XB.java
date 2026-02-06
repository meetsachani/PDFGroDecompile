package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import oOOO0O0O.o00OoO.C2420OoooO;
import oOOO0O0O.o00OoO.C2424OoooOO0;
import oOOO0O0O.o00OoO.o00Ooo;

public class OyIbF7L6XB extends OooOOO {
    private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    private C2424OoooOO0 mHorizontalHelper;
    private C2424OoooOO0 mVerticalHelper;

    public static int HISPj7KHQ7(View view, C2424OoooOO0 ooooOO0) {
        return ((ooooOO0.eyd3OXAZgV(view) / 2) + ooooOO0.BsUTWEAMAI(view)) - ((ooooOO0.OooO0OO() / 2) + ooooOO0.OooO0O0());
    }

    public static View Wja3o2vx62(C0369OooO0o0 oooO0o0, C2424OoooOO0 ooooOO0) {
        int childCount = oooO0o0.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int OooO0OO = (ooooOO0.OooO0OO() / 2) + ooooOO0.OooO0O0();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = oooO0o0.getChildAt(i2);
            int abs = Math.abs(((ooooOO0.eyd3OXAZgV(childAt) / 2) + ooooOO0.BsUTWEAMAI(childAt)) - OooO0OO);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    public final C2424OoooOO0 DxDJysLV5r(C0369OooO0o0 oooO0o0) {
        C2424OoooOO0 ooooOO0 = this.mVerticalHelper;
        if (ooooOO0 == null || ooooOO0.HISPj7KHQ7 != oooO0o0) {
            this.mVerticalHelper = new C2420OoooO(oooO0o0, 1);
        }
        return this.mVerticalHelper;
    }

    public final int[] calculateDistanceToFinalSnap(C0369OooO0o0 oooO0o0, View view) {
        int[] iArr = new int[2];
        if (oooO0o0.canScrollHorizontally()) {
            iArr[0] = HISPj7KHQ7(view, eyd3OXAZgV(oooO0o0));
        } else {
            iArr[0] = 0;
        }
        if (oooO0o0.canScrollVertically()) {
            iArr[1] = HISPj7KHQ7(view, DxDJysLV5r(oooO0o0));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final OooOO0 createScroller(C0369OooO0o0 oooO0o0) {
        if (!(oooO0o0 instanceof o00Ooo)) {
            return null;
        }
        return new SJowARcXwM(this, this.mRecyclerView.getContext(), 0);
    }

    public final C2424OoooOO0 eyd3OXAZgV(C0369OooO0o0 oooO0o0) {
        C2424OoooOO0 ooooOO0 = this.mHorizontalHelper;
        if (ooooOO0 == null || ooooOO0.HISPj7KHQ7 != oooO0o0) {
            this.mHorizontalHelper = new C2420OoooO(oooO0o0, 0);
        }
        return this.mHorizontalHelper;
    }

    public View findSnapView(C0369OooO0o0 oooO0o0) {
        if (oooO0o0.canScrollVertically()) {
            return Wja3o2vx62(oooO0o0, DxDJysLV5r(oooO0o0));
        }
        if (oooO0o0.canScrollHorizontally()) {
            return Wja3o2vx62(oooO0o0, eyd3OXAZgV(oooO0o0));
        }
        return null;
    }

    public final int findTargetSnapPosition(C0369OooO0o0 oooO0o0, int i, int i2) {
        PointF computeScrollVectorForPosition;
        int itemCount = oooO0o0.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        C2424OoooOO0 DxDJysLV5r = oooO0o0.canScrollVertically() ? DxDJysLV5r(oooO0o0) : oooO0o0.canScrollHorizontally() ? eyd3OXAZgV(oooO0o0) : null;
        if (DxDJysLV5r == null) {
            return -1;
        }
        int childCount = oooO0o0.getChildCount();
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = oooO0o0.getChildAt(i5);
            if (childAt != null) {
                int HISPj7KHQ7 = HISPj7KHQ7(childAt, DxDJysLV5r);
                if (HISPj7KHQ7 <= 0 && HISPj7KHQ7 > i4) {
                    view2 = childAt;
                    i4 = HISPj7KHQ7;
                }
                if (HISPj7KHQ7 >= 0 && HISPj7KHQ7 < i3) {
                    view = childAt;
                    i3 = HISPj7KHQ7;
                }
            }
        }
        int i6 = 1;
        boolean z2 = !oooO0o0.canScrollHorizontally() ? i2 > 0 : i > 0;
        if (z2 && view != null) {
            return oooO0o0.getPosition(view);
        }
        if (!z2 && view2 != null) {
            return oooO0o0.getPosition(view2);
        }
        if (z2) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = oooO0o0.getPosition(view);
        int itemCount2 = oooO0o0.getItemCount();
        if ((oooO0o0 instanceof o00Ooo) && (computeScrollVectorForPosition = ((o00Ooo) oooO0o0).computeScrollVectorForPosition(itemCount2 - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        if (z == z2) {
            i6 = -1;
        }
        int i7 = position + i6;
        if (i7 < 0 || i7 >= itemCount) {
            return -1;
        }
        return i7;
    }
}
