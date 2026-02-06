package oOOO0O0O.o0oO0O00;

import android.view.View;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o0oO0O00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5579BsUTWEAMAI {
    private boolean horizontalOffsetEnabled = true;
    private int layoutLeft;
    private int layoutTop;
    private int offsetLeft;
    private int offsetTop;
    private boolean verticalOffsetEnabled = true;
    private final View view;

    public C5579BsUTWEAMAI(View view2) {
        this.view = view2;
    }

    public final boolean DxDJysLV5r(int i) {
        if (!this.verticalOffsetEnabled || this.offsetTop == i) {
            return false;
        }
        this.offsetTop = i;
        HISPj7KHQ7();
        return true;
    }

    public final void HISPj7KHQ7() {
        View view2 = this.view;
        int top = this.offsetTop - (view2.getTop() - this.layoutTop);
        int i = C1550OoooOo0.HISPj7KHQ7;
        view2.offsetTopAndBottom(top);
        View view3 = this.view;
        view3.offsetLeftAndRight(this.offsetLeft - (view3.getLeft() - this.layoutLeft));
    }

    public final void Wja3o2vx62() {
        this.layoutTop = this.view.getTop();
        this.layoutLeft = this.view.getLeft();
    }

    public final void eyd3OXAZgV(int i) {
        if (this.horizontalOffsetEnabled && this.offsetLeft != i) {
            this.offsetLeft = i;
            HISPj7KHQ7();
        }
    }
}
