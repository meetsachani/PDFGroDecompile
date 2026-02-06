package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import oOOO0O0O.o00OoO.C2418Oooo0oO;
import oOOO0O0O.o00OoO.C2448o00o0O;

public final class SJowARcXwM extends C2418Oooo0oO {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ OooOOO Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SJowARcXwM(OooOOO oooOOO, Context context, int i) {
        super(context);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOOO;
    }

    private final void HISPj7KHQ7(View view, C2448o00o0O o00o0o, OooO oooO) {
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.Wja3o2vx62;
        int[] calculateDistanceToFinalSnap = oyIbF7L6XB.calculateDistanceToFinalSnap(oyIbF7L6XB.mRecyclerView.getLayoutManager(), view);
        int i = calculateDistanceToFinalSnap[0];
        int i2 = calculateDistanceToFinalSnap[1];
        int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
        if (calculateTimeForDeceleration > 0) {
            oooO.DxDJysLV5r(i, i2, this.mDecelerateInterpolator, calculateTimeForDeceleration);
        }
    }

    private final void Wja3o2vx62(View view, C2448o00o0O o00o0o, OooO oooO) {
        OooOOO oooOOO = this.Wja3o2vx62;
        RecyclerView recyclerView = oooOOO.mRecyclerView;
        if (recyclerView != null) {
            int[] calculateDistanceToFinalSnap = oooOOO.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
            int i = calculateDistanceToFinalSnap[0];
            int i2 = calculateDistanceToFinalSnap[1];
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (calculateTimeForDeceleration > 0) {
                oooO.DxDJysLV5r(i, i2, this.mDecelerateInterpolator, calculateTimeForDeceleration);
            }
        }
    }

    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return 100.0f / ((float) displayMetrics.densityDpi);
            default:
                return 100.0f / ((float) displayMetrics.densityDpi);
        }
    }

    public int calculateTimeForScrolling(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Math.min(100, super.calculateTimeForScrolling(i));
            default:
                return super.calculateTimeForScrolling(i);
        }
    }

    public final void onTargetFound(View view, C2448o00o0O o00o0o, OooO oooO) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(view, o00o0o, oooO);
                return;
            default:
                Wja3o2vx62(view, o00o0o, oooO);
                return;
        }
    }
}
