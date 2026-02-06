package oOOO0O0O.oOo0000O;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00ooOo.C7550DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.o000O0oO  reason: case insensitive filesystem */
public final class C9673o000O0oO extends C7550DxDJysLV5r {
    public boolean HISPj7KHQ7;
    public C9639OoooOoo Wja3o2vx62;
    private final C7611OyIbF7L6XB callOptions;
    private final C7573OooOo00 ctx;
    private final C9672o000O0o0 listener;
    private final Object lock = new Object();
    private final o000OOo method;
    private final o0OO00O origHeaders;
    private C9619OooOooO returnedStream;
    private final C7562OooOO0O[] tracers;
    private final Oooo000 transport;

    public C9673o000O0oO(Oooo000 oooo000, o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, C9672o000O0o0 o000o0o0, C7562OooOO0O[] oooOO0OArr) {
        this.transport = oooo000;
        this.method = o000ooo;
        this.origHeaders = o0oo00o;
        this.callOptions = oyIbF7L6XB;
        this.ctx = C7573OooOo00.Wja3o2vx62();
        this.listener = o000o0o0;
        this.tracers = oooOO0OArr;
    }

    public final void HISPj7KHQ7(C7622o0000oO o0000oo) {
        boolean z;
        boolean z2 = true;
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "Cannot fail with OK status");
        C5505OooOOO0.OoooOoO(!this.HISPj7KHQ7, "apply() or fail() already called");
        C9645Oooooo oooooo = new C9645Oooooo(oo000o.OyIbF7L6XB(o0000oo), this.tracers);
        C5505OooOOO0.OoooOoO(!this.HISPj7KHQ7, "already finalized");
        this.HISPj7KHQ7 = true;
        synchronized (this.lock) {
            try {
                if (this.returnedStream == null) {
                    this.returnedStream = oooooo;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z) {
            OooOOOO oooOOOO = (OooOOOO) ((C3471R7N8DF4OVS) this.listener).o0000OO;
            if (oooOOOO.pendingApplier.decrementAndGet() == 0) {
                OooOOOO.OooO00o(oooOOOO);
                return;
            }
            return;
        }
        if (this.Wja3o2vx62 == null) {
            z2 = false;
        }
        C5505OooOOO0.OoooOoO(z2, "delayedStream is null");
        C9636OoooOOo OooO0o0 = this.Wja3o2vx62.OooO0o0(oooooo);
        if (OooO0o0 != null) {
            OooO0o0.run();
        }
        OooOOOO oooOOOO2 = (OooOOOO) ((C3471R7N8DF4OVS) this.listener).o0000OO;
        if (oooOOOO2.pendingApplier.decrementAndGet() == 0) {
            OooOOOO.OooO00o(oooOOOO2);
        }
    }

    public final C9619OooOooO Wja3o2vx62() {
        synchronized (this.lock) {
            try {
                C9619OooOooO oooOooO = this.returnedStream;
                if (oooOooO != null) {
                    return oooOooO;
                }
                C9639OoooOoo ooooOoo = new C9639OoooOoo();
                this.Wja3o2vx62 = ooooOoo;
                this.returnedStream = ooooOoo;
                return ooooOoo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
