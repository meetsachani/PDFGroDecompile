package oOOO0O0O.OoooO0;

import android.view.View;
import androidx.appcompat.widget.Wja3o2vx62;
import oOOO0O0O.OoooO00.C0744OooO0Oo;

/* renamed from: oOOO0O0O.OoooO0.OooO00o  reason: case insensitive filesystem */
public final class C0664OooO00o implements Runnable {
    private C0667OooO0Oo mPopup;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public C0664OooO00o(Wja3o2vx62 wja3o2vx62, C0667OooO0Oo oooO0Oo) {
        this.o0000OO0 = wja3o2vx62;
        this.mPopup = oooO0Oo;
    }

    public final void run() {
        Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        C0744OooO0Oo oooO0Oo = wja3o2vx62.o0000OOO;
        if (oooO0Oo != null) {
            oooO0Oo.DxDJysLV5r();
        }
        View view = (View) wja3o2vx62.o0000Oo0;
        if (!(view == null || view.getWindowToken() == null || !this.mPopup.OooO0O0())) {
            wja3o2vx62.o0000OoO = this.mPopup;
        }
        wja3o2vx62.o0000o0O = null;
    }
}
