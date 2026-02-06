package androidx.recyclerview.widget;

import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2427OoooOo0;

/* renamed from: androidx.recyclerview.widget.OooO0oO  reason: case insensitive filesystem */
public final class C0370OooO0oO extends C2427OoooOo0 {
    public final /* synthetic */ RecyclerView HISPj7KHQ7;

    public C0370OooO0oO(RecyclerView recyclerView) {
        this.HISPj7KHQ7 = recyclerView;
    }

    public final void HISPj7KHQ7() {
        boolean z = RecyclerView.POST_UPDATES_ON_ANIMATION;
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (!z || !recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
            return;
        }
        Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
        int i = C1550OoooOo0.HISPj7KHQ7;
        recyclerView.postOnAnimation(runnable);
    }

    public final void onChanged() {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        recyclerView.mState.R7N8DF4OVS = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (!recyclerView.mAdapterHelper.SJowARcXwM()) {
            recyclerView.requestLayout();
        }
    }

    public final void onItemRangeChanged(int i, int i2, Object obj) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        if (recyclerView.mAdapterHelper.OooO00o(i, i2, obj)) {
            HISPj7KHQ7();
        }
    }

    public final void onItemRangeInserted(int i, int i2) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        if (recyclerView.mAdapterHelper.OooO0O0(i, i2)) {
            HISPj7KHQ7();
        }
    }

    public final void onItemRangeMoved(int i, int i2, int i3) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        if (recyclerView.mAdapterHelper.OooO0OO(i, i2)) {
            HISPj7KHQ7();
        }
    }

    public final void onItemRangeRemoved(int i, int i2) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        if (recyclerView.mAdapterHelper.OooO0Oo(i, i2)) {
            HISPj7KHQ7();
        }
    }

    public final void onStateRestorationPolicyChanged() {
        OooO0OO oooO0OO;
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (recyclerView.mPendingSavedState != null && (oooO0OO = recyclerView.mAdapter) != null && oooO0OO.canRestoreState()) {
            recyclerView.requestLayout();
        }
    }
}
