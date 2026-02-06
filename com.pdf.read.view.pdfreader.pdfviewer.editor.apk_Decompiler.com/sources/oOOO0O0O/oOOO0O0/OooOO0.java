package oOOO0O0O.Oooo0o0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1553Ooooo00;
import oOOO0O0O.o000Oooo.C1554Ooooo0o;

public final class OooOO0 extends C1554Ooooo0o {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ OooOO0(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public void HISPj7KHQ7() {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                ((C0622OooO0oo) obj).o0000OO.o0000o0O.setVisibility(0);
                return;
            case 1:
                OooOo oooOo = (OooOo) obj;
                oooOo.o0000o0O.setVisibility(0);
                if (oooOo.o0000o0O.getParent() instanceof View) {
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    C1542Oooo0oo.eyd3OXAZgV((View) oooOo.o0000o0O.getParent());
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void eyd3OXAZgV(View view) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                C0622OooO0oo oooO0oo = (C0622OooO0oo) obj;
                oooO0oo.o0000OO.o0000o0O.setAlpha(1.0f);
                OooOo oooOo = oooO0oo.o0000OO;
                oooOo.o0000oO0.OyIbF7L6XB((C1553Ooooo00) null);
                oooOo.o0000oO0 = null;
                return;
            case 1:
                OooOo oooOo2 = (OooOo) obj;
                oooOo2.o0000o0O.setAlpha(1.0f);
                oooOo2.o0000oO0.OyIbF7L6XB((C1553Ooooo00) null);
                oooOo2.o0000oO0 = null;
                return;
            default:
                OooOOO0 oooOOO0 = (OooOOO0) obj;
                oooOOO0.o0000OO0.o0000o0O.setVisibility(8);
                OooOo oooOo3 = oooOOO0.o0000OO0;
                PopupWindow popupWindow = oooOo3.o0000o0o;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (oooOo3.o0000o0O.getParent() instanceof View) {
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    C1542Oooo0oo.eyd3OXAZgV((View) oooOo3.o0000o0O.getParent());
                }
                oooOo3.o0000o0O.OooO00o();
                oooOo3.o0000oO0.OyIbF7L6XB((C1553Ooooo00) null);
                oooOo3.o0000oO0 = null;
                ViewGroup viewGroup = oooOo3.o0000oOO;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                C1542Oooo0oo.eyd3OXAZgV(viewGroup);
                return;
        }
    }
}
