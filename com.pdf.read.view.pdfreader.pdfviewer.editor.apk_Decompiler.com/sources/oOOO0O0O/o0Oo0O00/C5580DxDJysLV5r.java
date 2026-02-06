package oOOO0O0O.o0oO0O00;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oO0O00.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C5580DxDJysLV5r extends C3464Wja3o2vx62 {
    private int tempLeftRightOffset = 0;
    private int tempTopBottomOffset = 0;
    private C5579BsUTWEAMAI viewOffsetHelper;

    public C5580DxDJysLV5r() {
    }

    public boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        OooOOO0(coordinatorLayout, view, i);
        if (this.viewOffsetHelper == null) {
            this.viewOffsetHelper = new C5579BsUTWEAMAI(view);
        }
        this.viewOffsetHelper.Wja3o2vx62();
        this.viewOffsetHelper.HISPj7KHQ7();
        int i2 = this.tempTopBottomOffset;
        if (i2 != 0) {
            this.viewOffsetHelper.DxDJysLV5r(i2);
            this.tempTopBottomOffset = 0;
        }
        int i3 = this.tempLeftRightOffset;
        if (i3 == 0) {
            return true;
        }
        this.viewOffsetHelper.eyd3OXAZgV(i3);
        this.tempLeftRightOffset = 0;
        return true;
    }

    public void OooOOO0(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.OooO0oo(i, view);
    }

    public C5580DxDJysLV5r(int i) {
    }
}
