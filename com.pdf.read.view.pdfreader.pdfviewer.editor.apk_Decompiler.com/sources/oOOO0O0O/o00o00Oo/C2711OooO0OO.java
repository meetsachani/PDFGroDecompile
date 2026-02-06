package oOOO0O0O.o00o00Oo;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import oOOO0O0O.o000o000.OooO0o;

/* renamed from: oOOO0O0O.o00o00Oo.OooO0OO  reason: case insensitive filesystem */
public final class C2711OooO0OO implements OooO0o {
    public final /* synthetic */ C2712OooO0Oo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2711OooO0OO(C2712OooO0Oo oooO0Oo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0Oo;
    }

    public final boolean OooO0O0(View view) {
        switch (this.o0000OO0) {
            case 0:
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = this.o0000OO.HISPj7KHQ7;
                if (viewPager2.Wja3o2vx62()) {
                    viewPager2.R7N8DF4OVS(currentItem, true);
                }
                return true;
            default:
                int currentItem2 = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager22 = this.o0000OO.HISPj7KHQ7;
                if (viewPager22.Wja3o2vx62()) {
                    viewPager22.R7N8DF4OVS(currentItem2, true);
                }
                return true;
        }
    }
}
