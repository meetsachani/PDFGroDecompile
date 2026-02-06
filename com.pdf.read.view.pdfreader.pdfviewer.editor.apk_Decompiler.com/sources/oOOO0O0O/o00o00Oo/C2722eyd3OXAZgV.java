package oOOO0O0O.o00o00Oo;

import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: oOOO0O0O.o00o00Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2722eyd3OXAZgV {
    private int mActualDraggedDistance;
    private long mFakeDragBeginTime;
    private int mMaximumVelocity;
    private final RecyclerView mRecyclerView;
    private float mRequestedDragDistance;
    private final C2718R7N8DF4OVS mScrollEventAdapter;
    private VelocityTracker mVelocityTracker;
    private final ViewPager2 mViewPager;

    public C2722eyd3OXAZgV(ViewPager2 viewPager2, C2718R7N8DF4OVS r7n8df4ovs, C2715OooO0oO oooO0oO) {
        this.mViewPager = viewPager2;
        this.mScrollEventAdapter = r7n8df4ovs;
        this.mRecyclerView = oooO0oO;
    }

    public final boolean HISPj7KHQ7() {
        return this.mScrollEventAdapter.DxDJysLV5r();
    }
}
