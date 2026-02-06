package oOOO0O0O.OoooO00;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.CancellationException;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0oOoOoo.C5629OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

public final class DxDJysLV5r implements View.OnAttachStateChangeListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ DxDJysLV5r(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    private final void HISPj7KHQ7(View view) {
    }

    private final void Wja3o2vx62(View view) {
    }

    private final void eyd3OXAZgV(View view) {
    }

    public final void onViewAttachedToWindow(View view) {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
            case 1:
                return;
            case 2:
                C8255OooO0o0.OooOOO0(view, "view");
                return;
            case 3:
                C8255OooO0o0.OooOOO0(view, "v");
                return;
            case 4:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                int i = C1550OoooOo0.HISPj7KHQ7;
                C1542Oooo0oo.eyd3OXAZgV(view2);
                return;
            default:
                ((C5629OooO0Oo) obj).DxDJysLV5r();
                return;
        }
    }

    public final void onViewDetachedFromWindow(View view) {
        switch (this.o0000OO0) {
            case 0:
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO;
                ViewTreeObserver viewTreeObserver = cwbn6pumkk.o0000Oo0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        cwbn6pumkk.o0000Oo0 = view.getViewTreeObserver();
                    }
                    cwbn6pumkk.o0000Oo0.removeGlobalOnLayoutListener(cwbn6pumkk.o0000OOO);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 1:
                C0753OooOo0 oooOo0 = (C0753OooOo0) this.o0000OO;
                ViewTreeObserver viewTreeObserver2 = oooOo0.o0000OOo;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        oooOo0.o0000OOo = view.getViewTreeObserver();
                    }
                    oooOo0.o0000OOo.removeGlobalOnLayoutListener(oooOo0.o0000OO);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
                C8255OooO0o0.OooOOO0(view, "view");
                androidx.compose.ui.platform.DxDJysLV5r dxDJysLV5r = (androidx.compose.ui.platform.DxDJysLV5r) this.o0000OO;
                dxDJysLV5r.handler.removeCallbacks(dxDJysLV5r.semanticsChangeChecker);
                return;
            case 3:
                C8255OooO0o0.OooOOO0(view, "v");
                view.removeOnAttachStateChangeListener(this);
                ((C8395OoooOoO) this.o0000OO).Wja3o2vx62((CancellationException) null);
                return;
            case 4:
                return;
            default:
                ((C5629OooO0Oo) this.o0000OO).OooOo0();
                return;
        }
    }
}
