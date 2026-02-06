package oOOO0O0O.OooOoO0;

import android.view.View;
import android.widget.PopupWindow;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO extends C8255OooO0o0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ OooO0OO(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public void HISPj7KHQ7() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((OooO00o) this.Wja3o2vx62).o0000OO.o0000OOO.setVisibility(0);
                return;
            default:
                return;
        }
    }

    public final void eyd3OXAZgV() {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                OooO00o oooO00o = (OooO00o) obj;
                oooO00o.o0000OO.o0000OOO.setAlpha(1.0f);
                OooOO0O oooOO0O = oooO00o.o0000OO;
                oooOO0O.o0000OoO.eyd3OXAZgV((SJowARcXwM) null);
                oooOO0O.o0000OoO = null;
                return;
            default:
                C0465OooO0o0 oooO0o0 = (C0465OooO0o0) obj;
                oooO0o0.HISPj7KHQ7.o0000OOO.setVisibility(8);
                OooOO0O oooOO0O2 = oooO0o0.HISPj7KHQ7;
                PopupWindow popupWindow = oooOO0O2.o0000OO;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (oooOO0O2.o0000OOO.getParent() instanceof View) {
                    int i = C0456R7N8DF4OVS.HISPj7KHQ7;
                    ((View) oooOO0O2.o0000OOO.getParent()).requestApplyInsets();
                }
                oooOO0O2.o0000OOO.removeAllViews();
                oooOO0O2.o0000OoO.eyd3OXAZgV((SJowARcXwM) null);
                oooOO0O2.o0000OoO = null;
                return;
        }
    }
}
