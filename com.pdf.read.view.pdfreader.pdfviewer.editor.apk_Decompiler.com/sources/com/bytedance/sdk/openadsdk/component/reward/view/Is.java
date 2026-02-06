package com.bytedance.sdk.openadsdk.component.reward.view;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooO;
import androidx.recyclerview.widget.OooOO0;
import androidx.recyclerview.widget.OooOOO;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o00OoO.C2418Oooo0oO;
import oOOO0O0O.o00OoO.C2420OoooO;
import oOOO0O0O.o00OoO.C2424OoooOO0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o00Ooo;

public class Is extends OooOOO {
    /* access modifiers changed from: private */
    public RecyclerView Eq;
    private C2424OoooOO0 Is;
    private C2424OoooOO0 vDE;

    private C2424OoooOO0 vDE(C0369OooO0o0 oooO0o0) {
        C2424OoooOO0 ooooOO0 = this.vDE;
        if (ooooOO0 == null || ooooOO0.HISPj7KHQ7 != oooO0o0) {
            this.vDE = new C2420OoooO(oooO0o0, 0);
        }
        return this.vDE;
    }

    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.Eq = recyclerView;
        super.attachToRecyclerView(recyclerView);
    }

    @NonNull
    public int[] calculateDistanceToFinalSnap(@NonNull C0369OooO0o0 oooO0o0, @NonNull View view) {
        int[] iArr = {0, 0};
        if (oooO0o0.canScrollHorizontally()) {
            iArr[0] = Is(view, vDE(oooO0o0));
        } else if (oooO0o0.canScrollVertically()) {
            iArr[1] = Is(view, Is(oooO0o0));
        }
        return iArr;
    }

    @Nullable
    public OooOO0 createScroller(@NonNull C0369OooO0o0 oooO0o0) {
        if (!(oooO0o0 instanceof o00Ooo)) {
            return null;
        }
        return new C2418Oooo0oO(this.Eq.getContext()) {
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 100.0f / ((float) displayMetrics.densityDpi);
            }

            public int calculateTimeForScrolling(int i) {
                return Math.min(100, super.calculateTimeForScrolling(i));
            }

            public void onTargetFound(View view, C2448o00o0O o00o0o, OooO oooO) {
                Is is = Is.this;
                int[] calculateDistanceToFinalSnap = is.calculateDistanceToFinalSnap(is.Eq.getLayoutManager(), view);
                int i = calculateDistanceToFinalSnap[0];
                int i2 = calculateDistanceToFinalSnap[1];
                int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (calculateTimeForDeceleration > 0) {
                    oooO.DxDJysLV5r(i, i2, this.mDecelerateInterpolator, calculateTimeForDeceleration);
                }
            }
        };
    }

    @Nullable
    public View findSnapView(@NonNull C0369OooO0o0 oooO0o0) {
        int childCount = oooO0o0.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) oooO0o0;
        if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
            return null;
        }
        C2424OoooOO0 Is2 = Is(oooO0o0);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayoutManager.getChildAt(i2);
            int abs = Math.abs(Is2.BsUTWEAMAI(childAt));
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    public int findTargetSnapPosition(C0369OooO0o0 oooO0o0, int i, int i2) {
        View findSnapView = findSnapView(oooO0o0);
        int i3 = -1;
        if (findSnapView == null) {
            return -1;
        }
        int position = oooO0o0.getPosition(findSnapView);
        if (oooO0o0.canScrollVertically()) {
            i3 = i2 < 0 ? position - 1 : position + 1;
        }
        return Math.min(oooO0o0.getItemCount() - 1, Math.max(i3, 0));
    }

    private int Is(View view, @NonNull C2424OoooOO0 ooooOO0) {
        int BsUTWEAMAI = ooooOO0.BsUTWEAMAI(view);
        return BsUTWEAMAI >= ooooOO0.OooO0O0() / 2 ? BsUTWEAMAI - ooooOO0.OooO0O0() : BsUTWEAMAI;
    }

    private C2424OoooOO0 Is(C0369OooO0o0 oooO0o0) {
        C2424OoooOO0 ooooOO0 = this.Is;
        if (ooooOO0 == null || ooooOO0.HISPj7KHQ7 != oooO0o0) {
            this.Is = new C2420OoooO(oooO0o0, 1);
        }
        return this.Is;
    }
}
