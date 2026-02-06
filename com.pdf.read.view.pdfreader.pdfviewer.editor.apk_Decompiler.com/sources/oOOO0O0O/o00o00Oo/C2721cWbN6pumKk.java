package oOOO0O0O.o00o00Oo;

import androidx.viewpager2.widget.ViewPager2;
import oOOO0O0O.o00OoO.C2427OoooOo0;

/* renamed from: oOOO0O0O.o00o00Oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2721cWbN6pumKk extends C2427OoooOo0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C2721cWbN6pumKk(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onChanged() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.Wja3o2vx62;
                viewPager2.o0000OO = true;
                viewPager2.o0000Oo0.R7N8DF4OVS();
                return;
            default:
                ((C2712OooO0Oo) this.Wja3o2vx62).DxDJysLV5r();
                return;
        }
    }

    public final void onItemRangeChanged(int i, int i2) {
        onChanged();
    }

    public final void onItemRangeInserted(int i, int i2) {
        onChanged();
    }

    public final void onItemRangeMoved(int i, int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeRemoved(int i, int i2) {
        onChanged();
    }

    public final void onItemRangeChanged(int i, int i2, Object obj) {
        onChanged();
    }
}
