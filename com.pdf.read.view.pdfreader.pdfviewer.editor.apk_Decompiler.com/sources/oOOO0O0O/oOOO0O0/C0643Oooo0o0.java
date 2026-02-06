package oOOO0O0O.Oooo0o0;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1554Ooooo0o;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo0o0  reason: case insensitive filesystem */
public final class C0643Oooo0o0 extends C1554Ooooo0o {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C0645Oooo0oo Wja3o2vx62;

    public /* synthetic */ C0643Oooo0o0(C0645Oooo0oo oooo0oo, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooo0oo;
    }

    public final void eyd3OXAZgV(View view) {
        View view2;
        C0645Oooo0oo oooo0oo = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (oooo0oo.OooO00o && (view2 = oooo0oo.R7N8DF4OVS) != null) {
                    view2.setTranslationY(0.0f);
                    oooo0oo.eyd3OXAZgV.setTranslationY(0.0f);
                }
                oooo0oo.eyd3OXAZgV.setVisibility(8);
                oooo0oo.eyd3OXAZgV.setTransitioning(false);
                oooo0oo.OooO0OO = null;
                C0583Wja3o2vx62 wja3o2vx62 = oooo0oo.OyIbF7L6XB;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.Wja3o2vx62(oooo0oo.SJowARcXwM);
                    oooo0oo.SJowARcXwM = null;
                    oooo0oo.OyIbF7L6XB = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = oooo0oo.Wja3o2vx62;
                if (actionBarOverlayLayout != null) {
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    C1542Oooo0oo.eyd3OXAZgV(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                oooo0oo.OooO0OO = null;
                oooo0oo.eyd3OXAZgV.requestLayout();
                return;
        }
    }
}
