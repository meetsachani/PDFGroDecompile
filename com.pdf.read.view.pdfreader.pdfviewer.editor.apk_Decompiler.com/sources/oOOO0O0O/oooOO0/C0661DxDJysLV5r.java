package oOOO0O0O.OoooO0;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: oOOO0O0O.OoooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0661DxDJysLV5r implements Runnable {
    public final /* synthetic */ ActionBarOverlayLayout o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0661DxDJysLV5r(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.o0000OO0 = i;
        this.o0000OO = actionBarOverlayLayout;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.o0000OO;
                actionBarOverlayLayout.OooO00o();
                actionBarOverlayLayout.o0000OOO = actionBarOverlayLayout.o0000OO0.animate().translationY(0.0f).setListener(actionBarOverlayLayout.o0000OOo);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.o0000OO;
                actionBarOverlayLayout2.OooO00o();
                actionBarOverlayLayout2.o0000OOO = actionBarOverlayLayout2.o0000OO0.animate().translationY((float) (-actionBarOverlayLayout2.o0000OO0.getHeight())).setListener(actionBarOverlayLayout2.o0000OOo);
                return;
        }
    }
}
