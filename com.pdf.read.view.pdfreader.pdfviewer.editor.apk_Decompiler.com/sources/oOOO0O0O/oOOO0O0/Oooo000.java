package oOOO0O0O.Oooo0o0;

import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import oOOO0O0O.OoooO0.C0735o0000oO;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;

public final class Oooo000 implements C0735o0000oO, OooO0O0, OooOO0O {
    public final /* synthetic */ C0639Oooo00o o0000OO0;

    public /* synthetic */ Oooo000(C0639Oooo00o oooo00o) {
        this.o0000OO0 = oooo00o;
    }

    public boolean OooOO0o(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        return false;
    }

    public void R7N8DF4OVS(C0744OooO0Oo oooO0Oo) {
        C0639Oooo00o oooo00o = this.o0000OO0;
        boolean OooO = oooo00o.HISPj7KHQ7.HISPj7KHQ7.OooO();
        Window.Callback callback = oooo00o.Wja3o2vx62;
        if (OooO) {
            callback.onPanelClosed(108, oooO0Oo);
        } else if (callback.onPreparePanel(0, (View) null, oooO0Oo)) {
            callback.onMenuOpened(108, oooO0Oo);
        }
    }
}
