package oOOO0O0O.o0oO0O00;

import android.graphics.Rect;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0oO0O00.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C5583eyd3OXAZgV extends C5580DxDJysLV5r {
    private int overlayTop;
    private int verticalLayoutGap = 0;

    public C5583eyd3OXAZgV() {
        new Rect();
        new Rect();
    }

    public final boolean OooO0OO(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        int i4 = view.getLayoutParams().height;
        if (i4 != -1 && i4 != -2) {
            return false;
        }
        AppBarLayout$ScrollingViewBehavior.OooOOo0(coordinatorLayout.OooO0O0(view));
        return false;
    }

    public final int OooOOO() {
        int i = this.overlayTop;
        if (i == 0) {
            return 0;
        }
        return C8252OooO0OO.OooO0O0((int) (0.0f * ((float) i)), 0, i);
    }

    public final void OooOOO0(CoordinatorLayout coordinatorLayout, View view, int i) {
        AppBarLayout$ScrollingViewBehavior.OooOOo0(coordinatorLayout.OooO0O0(view));
        coordinatorLayout.OooO0oo(i, view);
        this.verticalLayoutGap = 0;
    }

    public final int OooOOOO() {
        return this.verticalLayoutGap;
    }

    public final void OooOOOo(int i) {
        this.overlayTop = i;
    }

    public C5583eyd3OXAZgV(int i) {
        super(0);
        new Rect();
        new Rect();
    }
}
