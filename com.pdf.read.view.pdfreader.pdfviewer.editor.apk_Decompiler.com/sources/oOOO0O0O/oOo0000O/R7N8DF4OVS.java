package oOOO0O0O.oOo0000O;

public final class R7N8DF4OVS implements Runnable {
    public final /* synthetic */ OooO00o o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ R7N8DF4OVS(OooO00o oooO00o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO00o;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                OooO00o oooO00o = this.o0000OO;
                if (!oooO00o.deframer.isClosed()) {
                    try {
                        oooO00o.deframer.request();
                        return;
                    } catch (Throwable th) {
                        oooO00o.appListener.eyd3OXAZgV(th);
                        oooO00o.deframer.close();
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                this.o0000OO.deframer.eyd3OXAZgV();
                return;
            default:
                this.o0000OO.deframer.close();
                return;
        }
    }
}
