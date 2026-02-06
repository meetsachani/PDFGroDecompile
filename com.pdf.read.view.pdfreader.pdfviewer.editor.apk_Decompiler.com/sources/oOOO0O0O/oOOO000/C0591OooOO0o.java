package oOOO0O0O.Oooo000;

import android.view.View;
import android.view.Window;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooOO0o  reason: case insensitive filesystem */
public class C0591OooOO0o extends OooOO0 {
    public void HISPj7KHQ7(C0602OooOoo0 oooOoo0, C0602OooOoo0 oooOoo02, Window window, View view, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(oooOoo0, "statusBarStyle");
        C8255OooO0o0.OooOOO0(oooOoo02, "navigationBarStyle");
        C8255OooO0o0.OooOOO0(window, "window");
        C8255OooO0o0.OooOOO0(view, "view");
        boolean z3 = false;
        DxDJysLV5r.OooOoOO(window, false);
        window.setStatusBarColor(oooOoo0.DxDJysLV5r(z));
        window.setNavigationBarColor(oooOoo02.DxDJysLV5r(z2));
        window.setStatusBarContrastEnforced(false);
        if (oooOoo02.Wja3o2vx62() == 0) {
            z3 = true;
        }
        window.setNavigationBarContrastEnforced(z3);
        o00000 o00000 = new o00000(view, window);
        o00000.DxDJysLV5r(!z);
        o00000.eyd3OXAZgV(true ^ z2);
    }
}
