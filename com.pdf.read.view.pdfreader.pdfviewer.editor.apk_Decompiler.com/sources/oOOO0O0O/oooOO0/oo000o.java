package oOOO0O0O.OoooO0;

import android.view.MotionEvent;
import android.view.View;

public final class oo000o implements View.OnTouchListener {
    public final /* synthetic */ C0738o00oO0o o0000OO0;

    public oo000o(C0738o00oO0o o00oo0o) {
        this.o0000OO0 = o00oo0o;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0685OooOo0O oooOo0O;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        C0738o00oO0o o00oo0o = this.o0000OO0;
        if (action == 0 && (oooOo0O = o00oo0o.o0000Oo0) != null && oooOo0O.isShowing() && x >= 0 && x < o00oo0o.o0000Oo0.getWidth() && y >= 0 && y < o00oo0o.o0000Oo0.getHeight()) {
            o00oo0o.o0000OOo.postDelayed(o00oo0o.o0000OOO, 250);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            o00oo0o.o0000OOo.removeCallbacks(o00oo0o.o0000OOO);
            return false;
        }
    }
}
