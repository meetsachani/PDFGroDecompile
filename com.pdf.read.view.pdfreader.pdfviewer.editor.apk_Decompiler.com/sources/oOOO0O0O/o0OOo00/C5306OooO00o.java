package oOOO0O0O.o0Ooo00;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: oOOO0O0O.o0Ooo00.OooO00o  reason: case insensitive filesystem */
public final class C5306OooO00o {
    private C5311OooO0oO managerCallback;

    public final void HISPj7KHQ7(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                OooO.eyd3OXAZgV().OooO00o(this.managerCallback);
            }
        } else if (coordinatorLayout.OooO0o((int) motionEvent.getX(), view, (int) motionEvent.getY())) {
            OooO.eyd3OXAZgV().OyIbF7L6XB(this.managerCallback);
        }
    }

    public final void Wja3o2vx62(C5308OooO0OO oooO0OO) {
        this.managerCallback = oooO0OO.Wja3o2vx62;
    }
}
