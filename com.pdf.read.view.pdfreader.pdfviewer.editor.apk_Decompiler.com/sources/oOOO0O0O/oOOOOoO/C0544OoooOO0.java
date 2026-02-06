package oOOO0O0O.OooOooo;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: oOOO0O0O.OooOooo.OoooOO0  reason: case insensitive filesystem */
public final class C0544OoooOO0 implements AbsListView.OnScrollListener {
    public final /* synthetic */ C0545OoooOOO HISPj7KHQ7;

    public C0544OoooOO0(C0545OoooOOO ooooOOO) {
        this.HISPj7KHQ7 = ooooOOO;
    }

    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            C0545OoooOOO ooooOOO = this.HISPj7KHQ7;
            if (ooooOOO.DxDJysLV5r.getInputMethodMode() != 2 && ooooOOO.DxDJysLV5r.getContentView() != null) {
                Handler handler = ooooOOO.Wja3o2vx62;
                C0542OoooO00 ooooO00 = ooooOOO.BsUTWEAMAI;
                handler.removeCallbacks(ooooO00);
                ooooO00.run();
            }
        }
    }
}
