package oOOO0O0O.OooOooo;

import android.view.View;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOooo.OoooO00  reason: case insensitive filesystem */
public final class C0542OoooO00 implements Runnable {
    public final /* synthetic */ C0545OoooOOO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0542OoooO00(C0545OoooOOO ooooOOO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = ooooOOO;
    }

    public final void run() {
        C0545OoooOOO ooooOOO = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                View eyd3OXAZgV = ooooOOO.eyd3OXAZgV();
                if (eyd3OXAZgV != null && eyd3OXAZgV.getWindowToken() != null) {
                    ooooOOO.OooOO0();
                    return;
                }
                return;
            default:
                C0534Oooo0O0 oooo0O0 = ooooOOO.HISPj7KHQ7;
                if (oooo0O0 != null) {
                    int i = C0456R7N8DF4OVS.HISPj7KHQ7;
                    if (oooo0O0.isAttachedToWindow() && ooooOOO.HISPj7KHQ7.getCount() > ooooOOO.HISPj7KHQ7.getChildCount() && ooooOOO.HISPj7KHQ7.getChildCount() <= ooooOOO.eyd3OXAZgV) {
                        ooooOOO.DxDJysLV5r.setInputMethodMode(2);
                        ooooOOO.OooOO0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
