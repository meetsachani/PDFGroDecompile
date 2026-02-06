package oOOO0O0O.o0o0Oo0o;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0o0OoOO.C6315DxDJysLV5r;
import oOOO0O0O.o0oOO0Oo.C5588OooO00o;
import oOOO0O0O.o0oOO0Oo.C5600cWbN6pumKk;
import oOOO0O0O.oO000o.C7234Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0o0Oo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6299BsUTWEAMAI implements C5600cWbN6pumKk {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C6299BsUTWEAMAI(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    private final void DxDJysLV5r(C5588OooO00o oooO00o) {
    }

    public final void HISPj7KHQ7(C5588OooO00o oooO00o) {
        View BsUTWEAMAI;
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (oooO00o != null && (BsUTWEAMAI = oooO00o.BsUTWEAMAI()) != null) {
                    C6315DxDJysLV5r HISPj7KHQ72 = C6315DxDJysLV5r.HISPj7KHQ7(BsUTWEAMAI);
                    int i = CallEndActivity.o0000OO;
                    ((CallEndActivity) obj).OooOO0O(HISPj7KHQ72, true);
                    return;
                }
                return;
            default:
                C8255OooO0o0.OooOOO0(oooO00o, "tab");
                C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
                C7234Wja3o2vx62 wja3o2vx62 = (C7234Wja3o2vx62) obj;
                View OooO = wja3o2vx62.OooO(oooO00o.cWbN6pumKk());
                View cWbN6pumKk = wja3o2vx62.previousTabView;
                if (cWbN6pumKk != null) {
                    cWbN6pumKk.setBackground((Drawable) null);
                }
                if (OooO != null) {
                    OooO.setBackground(Wja3o2vx62.getDrawable(wja3o2vx62.requireActivity(), R.drawable.select_second));
                    wja3o2vx62.previousTabView = OooO;
                }
                C7234Wja3o2vx62.BsUTWEAMAI(wja3o2vx62, oooO00o.cWbN6pumKk());
                if (wja3o2vx62.currentPosition != oooO00o.cWbN6pumKk()) {
                    wja3o2vx62.currentPosition = oooO00o.cWbN6pumKk();
                    wja3o2vx62.OooOOO0(oooO00o.cWbN6pumKk());
                    wja3o2vx62.OooOOOO(oooO00o.cWbN6pumKk());
                    wja3o2vx62.OooOOOo(oooO00o.cWbN6pumKk());
                    return;
                }
                return;
        }
    }

    public final void Wja3o2vx62(C5588OooO00o oooO00o) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return;
            default:
                C8255OooO0o0.OooOOO0(oooO00o, "tab");
                return;
        }
    }

    public final void eyd3OXAZgV(C5588OooO00o oooO00o) {
        View BsUTWEAMAI;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (oooO00o != null && (BsUTWEAMAI = oooO00o.BsUTWEAMAI()) != null) {
                    C6315DxDJysLV5r HISPj7KHQ72 = C6315DxDJysLV5r.HISPj7KHQ7(BsUTWEAMAI);
                    int i = CallEndActivity.o0000OO;
                    ((CallEndActivity) this.Wja3o2vx62).OooOO0O(HISPj7KHQ72, false);
                    return;
                }
                return;
            default:
                C8255OooO0o0.OooOOO0(oooO00o, "tab");
                return;
        }
    }
}
