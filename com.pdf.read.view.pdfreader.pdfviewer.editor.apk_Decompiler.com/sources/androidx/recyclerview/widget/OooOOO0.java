package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

public final class OooOOO0 extends RecyclerView.OnScrollListener {
    public boolean HISPj7KHQ7 = false;
    public final /* synthetic */ OooOOO Wja3o2vx62;

    public OooOOO0(OooOOO oooOOO) {
        this.Wja3o2vx62 = oooOOO;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && this.HISPj7KHQ7) {
            this.HISPj7KHQ7 = false;
            this.Wja3o2vx62.snapToTargetExistingView();
        }
    }

    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i != 0 || i2 != 0) {
            this.HISPj7KHQ7 = true;
        }
    }
}
