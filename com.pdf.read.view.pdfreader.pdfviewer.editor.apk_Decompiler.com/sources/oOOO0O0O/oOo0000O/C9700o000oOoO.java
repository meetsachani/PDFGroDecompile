package oOOO0O0O.oOo0000O;

import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7606OooooOo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

/* renamed from: oOOO0O0O.oOo0000O.o000oOoO  reason: case insensitive filesystem */
public final class C9700o000oOoO extends C9639OoooOoo {
    /* access modifiers changed from: private */
    public final C7606OooooOo args;
    private final C7573OooOo00 context = C7573OooOo00.Wja3o2vx62();
    public final /* synthetic */ C9635OoooOOO o0000OO0;
    /* access modifiers changed from: private */
    public final C7562OooOO0O[] tracers;

    public C9700o000oOoO(C9635OoooOOO ooooOOO, C9687o000Oooo o000oooo, C7562OooOO0O[] oooOO0OArr) {
        this.o0000OO0 = ooooOOO;
        this.args = o000oooo;
        this.tracers = oooOO0OArr;
    }

    /* JADX INFO: finally extract failed */
    public static C9636OoooOOo OooO0oo(C9700o000oOoO o000oooo, Oooo000 oooo000) {
        C7573OooOo00 HISPj7KHQ7 = o000oooo.context.HISPj7KHQ7();
        try {
            C9619OooOooO R7N8DF4OVS = oooo000.R7N8DF4OVS(o000oooo.args.eyd3OXAZgV(), o000oooo.args.Wja3o2vx62(), o000oooo.args.HISPj7KHQ7(), o000oooo.tracers);
            o000oooo.context.eyd3OXAZgV(HISPj7KHQ7);
            return o000oooo.OooO0o0(R7N8DF4OVS);
        } catch (Throwable th) {
            o000oooo.context.eyd3OXAZgV(HISPj7KHQ7);
            throw th;
        }
    }

    public final void OooO00o(o0Oo0oo o0oo0oo) {
        if (this.args.HISPj7KHQ7().OooO00o()) {
            o0oo0oo.HISPj7KHQ7("wait_for_ready");
        }
        super.OooO00o(o0oo0oo);
    }

    public final void OooO0Oo(C7622o0000oO o0000oo) {
        for (C7562OooOO0O OyIbF7L6XB : this.tracers) {
            OyIbF7L6XB.OyIbF7L6XB(o0000oo);
        }
    }

    public final void SJowARcXwM(C7622o0000oO o0000oo) {
        super.SJowARcXwM(o0000oo);
        synchronized (this.o0000OO0.lock) {
            try {
                if (this.o0000OO0.reportTransportTerminated != null) {
                    boolean remove = this.o0000OO0.pendingStreams.remove(this);
                    if (!this.o0000OO0.OooO0oo() && remove) {
                        this.o0000OO0.syncContext.Wja3o2vx62(this.o0000OO0.reportTransportNotInUse);
                        if (this.o0000OO0.shutdownStatus != null) {
                            this.o0000OO0.syncContext.Wja3o2vx62(this.o0000OO0.reportTransportTerminated);
                            this.o0000OO0.reportTransportTerminated = null;
                        }
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.o0000OO0.syncContext.HISPj7KHQ7();
    }
}
