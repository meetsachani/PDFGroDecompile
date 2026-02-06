package oOOO0O0O.o0000Oo0;

import android.view.MotionEvent;
import androidx.compose.ui.platform.eyd3OXAZgV;

public final class OooO implements Runnable {
    public final /* synthetic */ eyd3OXAZgV o0000OO0;

    public OooO(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
    }

    public final void run() {
        eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        eyd3oxazgv.removeCallbacks(this);
        MotionEvent DxDJysLV5r = eyd3oxazgv.previousMotionEvent;
        if (DxDJysLV5r != null) {
            boolean z = false;
            if (DxDJysLV5r.getToolType(0) == 3) {
                z = true;
            }
            int actionMasked = DxDJysLV5r.getActionMasked();
            if (z) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i = 7;
            if (!(actionMasked == 7 || actionMasked == 9)) {
                i = 2;
            }
            eyd3OXAZgV eyd3oxazgv2 = this.o0000OO0;
            eyd3oxazgv2.Oooo0O0(DxDJysLV5r, i, eyd3oxazgv2.relayoutTime, false);
        }
    }
}
