package oOOO0O0O.o00OoO;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public final class o000oOoO implements o00000O0, C2430Ooooo00 {
    public final /* synthetic */ RecyclerView HISPj7KHQ7;

    public /* synthetic */ o000oOoO(RecyclerView recyclerView) {
        this.HISPj7KHQ7 = recyclerView;
    }

    public void HISPj7KHQ7(int i) {
        RecyclerView recyclerView = this.HISPj7KHQ7;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
