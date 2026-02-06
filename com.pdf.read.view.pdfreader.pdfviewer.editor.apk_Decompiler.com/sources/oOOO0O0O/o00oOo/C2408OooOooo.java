package oOOO0O0O.o00OoO;

import android.graphics.Canvas;
import android.view.animation.Interpolator;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000o0O0.C1601R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00OoO.OooOooo  reason: case insensitive filesystem */
public abstract class C2408OooOooo {
    private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
    private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
    private static final Interpolator sDragScrollInterpolator = new C1601R7N8DF4OVS(1);
    private static final Interpolator sDragViewScrollCapInterpolator = new C1601R7N8DF4OVS(2);
    private int mCachedMaxScrollSpeed = -1;

    public static int Wja3o2vx62(int i, int i2) {
        int i3;
        int i4 = i & 3158064;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 >> 2;
        } else {
            int i6 = i4 >> 1;
            i5 |= -3158065 & i6;
            i3 = (i6 & 3158064) >> 2;
        }
        return i5 | i3;
    }

    public static int eyd3OXAZgV(int i, int i2) {
        int i3;
        int i4 = i & ABS_HORIZONTAL_DIR_FLAGS;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 << 2;
        } else {
            int i6 = i4 << 1;
            i5 |= -789517 & i6;
            i3 = (i6 & ABS_HORIZONTAL_DIR_FLAGS) << 2;
        }
        return i5 | i3;
    }

    public final int BsUTWEAMAI(RecyclerView recyclerView, int i, int i2, long j) {
        if (this.mCachedMaxScrollSpeed == -1) {
            this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        float f = 1.0f;
        int interpolation = (int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (((float) Math.abs(i2)) * 1.0f) / ((float) i))) * ((float) (((int) Math.signum((float) i2)) * this.mCachedMaxScrollSpeed)));
        if (j <= 2000) {
            f = ((float) j) / 2000.0f;
        }
        int interpolation2 = (int) (sDragScrollInterpolator.getInterpolation(f) * ((float) interpolation));
        return interpolation2 == 0 ? i2 > 0 ? 1 : -1 : interpolation2;
    }

    public abstract int DxDJysLV5r(RecyclerView recyclerView, C0372OooOO0o oooOO0o);

    public abstract void HISPj7KHQ7(RecyclerView recyclerView, C0372OooOO0o oooOO0o);

    public abstract void R7N8DF4OVS(Canvas canvas, RecyclerView recyclerView, C0372OooOO0o oooOO0o, float f, float f2, int i, boolean z);

    public abstract void SJowARcXwM(C0372OooOO0o oooOO0o);

    public abstract boolean cWbN6pumKk(RecyclerView recyclerView, C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2);
}
