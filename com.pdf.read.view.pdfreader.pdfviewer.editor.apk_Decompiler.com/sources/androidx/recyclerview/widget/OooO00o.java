package androidx.recyclerview.widget;

public final class OooO00o implements Runnable {
    public final /* synthetic */ RecyclerView o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO00o(RecyclerView recyclerView, int i) {
        this.o0000OO0 = i;
        this.o0000OO = recyclerView;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                RecyclerView recyclerView = this.o0000OO;
                if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.mIsAttached) {
                        recyclerView.requestLayout();
                        return;
                    } else if (recyclerView.mLayoutSuppressed) {
                        recyclerView.mLayoutWasDefered = true;
                        return;
                    } else {
                        recyclerView.consumePendingUpdateOperations();
                        return;
                    }
                } else {
                    return;
                }
            default:
                RecyclerView recyclerView2 = this.o0000OO;
                C0368OooO0Oo oooO0Oo = recyclerView2.mItemAnimator;
                if (oooO0Oo != null) {
                    oooO0Oo.OooO0o0();
                }
                recyclerView2.mPostedAnimatorRunner = false;
                return;
        }
    }
}
