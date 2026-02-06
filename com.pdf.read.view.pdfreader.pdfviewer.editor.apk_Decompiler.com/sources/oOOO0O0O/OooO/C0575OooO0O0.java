package oOOO0O0O.Oooo;

import android.view.View;
import oOOO0O0O.o000Oooo.C1553Ooooo00;
import oOOO0O0O.o000Oooo.C1554Ooooo0o;

/* renamed from: oOOO0O0O.Oooo.OooO0O0  reason: case insensitive filesystem */
public final class C0575OooO0O0 extends C1554Ooooo0o {
    public final /* synthetic */ C0576OooO0OO HISPj7KHQ7;
    private int mProxyEndCount = 0;
    private boolean mProxyStarted = false;

    public C0575OooO0O0(C0576OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = oooO0OO;
    }

    public final void HISPj7KHQ7() {
        if (!this.mProxyStarted) {
            this.mProxyStarted = true;
            C1553Ooooo00 ooooo00 = this.HISPj7KHQ7.Wja3o2vx62;
            if (ooooo00 != null) {
                ooooo00.HISPj7KHQ7();
            }
        }
    }

    public final void eyd3OXAZgV(View view) {
        int i = this.mProxyEndCount + 1;
        this.mProxyEndCount = i;
        C0576OooO0OO oooO0OO = this.HISPj7KHQ7;
        if (i == oooO0OO.HISPj7KHQ7.size()) {
            C1553Ooooo00 ooooo00 = oooO0OO.Wja3o2vx62;
            if (ooooo00 != null) {
                ooooo00.eyd3OXAZgV((View) null);
            }
            this.mProxyEndCount = 0;
            this.mProxyStarted = false;
            oooO0OO.Wja3o2vx62();
        }
    }
}
