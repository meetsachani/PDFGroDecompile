package androidx.recyclerview.widget;

import android.util.Log;
import oOOO0O0O.o00OoO.C2377HISPj7KHQ7;

public final class OooO0O0 {
    public final /* synthetic */ RecyclerView HISPj7KHQ7;

    public OooO0O0(RecyclerView recyclerView) {
        this.HISPj7KHQ7 = recyclerView;
    }

    public final void HISPj7KHQ7(C2377HISPj7KHQ7 hISPj7KHQ7) {
        int i = hISPj7KHQ7.HISPj7KHQ7;
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (i == 1) {
            recyclerView.mLayout.onItemsAdded(recyclerView, hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.DxDJysLV5r);
        } else if (i == 2) {
            recyclerView.mLayout.onItemsRemoved(recyclerView, hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.DxDJysLV5r);
        } else if (i == 4) {
            recyclerView.mLayout.onItemsUpdated(recyclerView, hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.DxDJysLV5r, hISPj7KHQ7.eyd3OXAZgV);
        } else if (i == 8) {
            recyclerView.mLayout.onItemsMoved(recyclerView, hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.DxDJysLV5r, 1);
        }
    }

    public final C0372OooOO0o Wja3o2vx62(int i) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        C0372OooOO0o findViewHolderForPosition = recyclerView.findViewHolderForPosition(i, true);
        if (findViewHolderForPosition == null) {
            return null;
        }
        if (!recyclerView.mChildHelper.OooO0O0(findViewHolderForPosition.itemView)) {
            return findViewHolderForPosition;
        }
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
        }
        return null;
    }
}
