package androidx.recyclerview.widget;

import java.util.Arrays;
import oOOO0O0O.o00OoO.C2434OooooOo;

public final class BsUTWEAMAI implements C2434OooooOo {
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public int[] eyd3OXAZgV;

    public final void HISPj7KHQ7(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        } else if (i2 >= 0) {
            int i3 = this.DxDJysLV5r;
            int i4 = i3 * 2;
            int[] iArr = this.eyd3OXAZgV;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.eyd3OXAZgV = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[(i3 * 4)];
                this.eyd3OXAZgV = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.eyd3OXAZgV;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.DxDJysLV5r++;
        } else {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
    }

    public final void Wja3o2vx62(RecyclerView recyclerView, boolean z) {
        this.DxDJysLV5r = 0;
        int[] iArr = this.eyd3OXAZgV;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        C0369OooO0o0 oooO0o0 = recyclerView.mLayout;
        if (recyclerView.mAdapter != null && oooO0o0 != null && oooO0o0.isItemPrefetchEnabled()) {
            if (z) {
                if (!recyclerView.mAdapterHelper.SJowARcXwM()) {
                    oooO0o0.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oooO0o0.collectAdjacentPrefetchPositions(this.HISPj7KHQ7, this.Wja3o2vx62, recyclerView.mState, this);
            }
            int i = this.DxDJysLV5r;
            if (i > oooO0o0.mPrefetchMaxCountObserved) {
                oooO0o0.mPrefetchMaxCountObserved = i;
                oooO0o0.mPrefetchMaxObservedInInitialPrefetch = z;
                recyclerView.mRecycler.OooO0oO();
            }
        }
    }
}
