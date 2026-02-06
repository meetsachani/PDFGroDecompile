package oOOO0O0O.o00o00Oo;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: oOOO0O0O.o00o00Oo.OooO0oo  reason: case insensitive filesystem */
public final class C2716OooO0oo implements Runnable {
    private final int mPosition;
    private final RecyclerView mRecyclerView;

    public C2716OooO0oo(int i, C2715OooO0oO oooO0oO) {
        this.mPosition = i;
        this.mRecyclerView = oooO0oO;
    }

    public final void run() {
        this.mRecyclerView.smoothScrollToPosition(this.mPosition);
    }
}
