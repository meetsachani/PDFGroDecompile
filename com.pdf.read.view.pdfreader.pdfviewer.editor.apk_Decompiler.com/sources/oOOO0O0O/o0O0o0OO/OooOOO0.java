package oOOO0O0O.o0O0O0Oo;

import io.grpc.internal.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.oOo0000O.C9639OoooOoo;
import oOOO0O0O.oOo0000O.C9642OooooO0;
import oOOO0O0O.oOo0000O.OooO0OO;

public final class OooOOO0 implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OooOOO0(int i, Object obj, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = z;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                OooOOO oooOOO = (OooOOO) this.o0000OOO;
                oooOOO.getClass();
                OooO0o.HISPj7KHQ7();
                OooOOOO oooOOOO = (OooOOOO) oooOOO.Wja3o2vx62;
                boolean z = oooOOOO.HISPj7KHQ7;
                boolean z2 = this.o0000OO;
                oooOOOO.HISPj7KHQ7 = z2;
                if (z != z2) {
                    oooOOOO.Wja3o2vx62.HISPj7KHQ7(z2);
                    return;
                }
                return;
            case 1:
                ((OooO0OO) this.o0000OOO).storedListener.DxDJysLV5r(this.o0000OO);
                return;
            case 2:
                ((C9639OoooOoo) this.o0000OOO).realStream.OooO0OO(this.o0000OO);
                return;
            default:
                boolean z3 = this.o0000OO;
                C9642OooooO0 oooooO0 = (C9642OooooO0) this.o0000OOO;
                if (z3) {
                    DxDJysLV5r dxDJysLV5r = oooooO0.o0000OO0;
                    dxDJysLV5r.eyd3OXAZgV = true;
                    if (dxDJysLV5r.cacheTtlNanos > 0) {
                        C5386OooOo0o OooO00o = oooooO0.o0000OO0.stopwatch;
                        OooO00o.Wja3o2vx62();
                        OooO00o.eyd3OXAZgV();
                    }
                }
                oooooO0.o0000OO0.resolving = false;
                return;
        }
    }
}
