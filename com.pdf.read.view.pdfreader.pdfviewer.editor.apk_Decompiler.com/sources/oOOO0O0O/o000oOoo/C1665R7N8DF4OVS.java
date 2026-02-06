package oOOO0O0O.o000oOoO;

import android.os.Bundle;

/* renamed from: oOOO0O0O.o000oOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1665R7N8DF4OVS implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Bundle o0000OOO;
    public final /* synthetic */ C1652OooO00o o0000OOo;

    public /* synthetic */ C1665R7N8DF4OVS(C1652OooO00o oooO00o, String str, Bundle bundle, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = oooO00o;
        this.o0000OO = str;
        this.o0000OOO = bundle;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOo.o0000OO0.extraCallback(this.o0000OO, this.o0000OOO);
                return;
            default:
                this.o0000OOo.o0000OO0.onPostMessage(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
