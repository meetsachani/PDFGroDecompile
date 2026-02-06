package oOOO0O0O.OooOooo;

import android.view.MotionEvent;
import android.view.View;

public final class o000oOoO implements View.OnTouchListener {
    public final /* synthetic */ C0545OoooOOO o0000OO0;

    public o000oOoO(C0545OoooOOO ooooOOO) {
        this.o0000OO0 = ooooOOO;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        OooOOO0 oooOOO0;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        C0545OoooOOO ooooOOO = this.o0000OO0;
        if (action == 0 && (oooOOO0 = ooooOOO.DxDJysLV5r) != null && oooOOO0.isShowing() && x >= 0 && x < ooooOOO.DxDJysLV5r.getWidth() && y >= 0 && y < ooooOOO.DxDJysLV5r.getHeight()) {
            ooooOOO.Wja3o2vx62.postDelayed(ooooOOO.BsUTWEAMAI, 250);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            ooooOOO.Wja3o2vx62.removeCallbacks(ooooOOO.BsUTWEAMAI);
            return false;
        }
    }
}
