package oOOO0O0O.o00OoO;

import androidx.recyclerview.widget.OooO0OO;

/* renamed from: oOOO0O0O.o00OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2442Wja3o2vx62 implements C2422OoooO00 {
    private final OooO0OO mAdapter;

    public C2442Wja3o2vx62(OooO0OO oooO0OO) {
        this.mAdapter = oooO0OO;
    }

    public final void DxDJysLV5r(int i, int i2) {
        this.mAdapter.notifyItemMoved(i, i2);
    }

    public final void HISPj7KHQ7(int i, int i2) {
        this.mAdapter.notifyItemRangeInserted(i, i2);
    }

    public final void Wja3o2vx62(int i, int i2) {
        this.mAdapter.notifyItemRangeRemoved(i, i2);
    }

    public final void eyd3OXAZgV(int i, int i2) {
        this.mAdapter.notifyItemRangeChanged(i, i2, (Object) null);
    }
}
