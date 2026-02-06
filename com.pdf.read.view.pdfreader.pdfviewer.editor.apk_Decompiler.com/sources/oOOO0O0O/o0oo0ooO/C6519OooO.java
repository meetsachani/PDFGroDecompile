package oOOO0O0O.o0oo0OOO;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.Mc;

/* renamed from: oOOO0O0O.o0oo0OOO.OooO  reason: case insensitive filesystem */
public final /* synthetic */ class C6519OooO implements Runnable {
    public final /* synthetic */ Mc o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ InMobiAdRequestStatus o0000OOO;

    public /* synthetic */ C6519OooO(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mc;
        this.o0000OOO = inMobiAdRequestStatus;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                Mc.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                Mc.b(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
