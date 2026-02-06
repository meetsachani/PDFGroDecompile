package oOOO0O0O.oOo0000O;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.Oooo000;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooo0.C7646OooO00o;
import oOOO0O0O.oO00ooo0.C7651OooOO0o;
import oOOO0O0O.oO00ooo0.OooO0O0;
import oOOO0O0O.oO00ooo0.OooO0OO;
import oOOO0O0O.oO00ooo0.OooOOO0;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

public abstract class eyd3OXAZgV extends o00O0O00 implements C9619OooOooO, o000OO0O {
    /* access modifiers changed from: private */
    public static final Logger log = Logger.getLogger(eyd3OXAZgV.class.getName());
    private volatile boolean cancelled;
    private final o00O0O framer;
    private o0OO00O headers;
    private boolean shouldBeCountedForInUse;
    private final C9724o00O0o00 transportTracer;
    private boolean useGet;

    public eyd3OXAZgV(OooOOO0 oooOOO0, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, boolean z) {
        C5505OooOOO0.OoooO0O(o0oo00o, "headers");
        C5505OooOOO0.OoooO0O(o00o0o00, "transportTracer");
        this.transportTracer = o00o0o00;
        this.shouldBeCountedForInUse = !Boolean.TRUE.equals(oyIbF7L6XB.SJowARcXwM(oo000o.OooO0OO));
        this.useGet = z;
        if (!z) {
            this.framer = new o000O0O0(this, oooOOO0, o00o0ooo);
            this.headers = o0oo00o;
            return;
        }
        this.framer = new C9601HISPj7KHQ7(this, o0oo00o, o00o0ooo);
    }

    public final void DxDJysLV5r(int i) {
        OooOOo0().OooO(i);
    }

    public final void OooO00o(o0Oo0oo o0oo0oo) {
        o0oo0oo.Wja3o2vx62("remote_addr", ((OooO0OO) this).OooOoO().Wja3o2vx62(Oooo000.HISPj7KHQ7));
    }

    public final void OooO0OO(boolean z) {
        C9649Wja3o2vx62.OooOO0(OooOOo0(), z);
    }

    public abstract C7646OooO00o OooO0oO();

    public final void OooOO0(C7575OooOo0o oooOo0o) {
        o0OO00O o0oo00o = this.headers;
        o00oO0O o00oo0o = oo000o.HISPj7KHQ7;
        o0oo00o.Wja3o2vx62(o00oo0o);
        this.headers.cWbN6pumKk(o00oo0o, Long.valueOf(Math.max(0, oooOo0o.R7N8DF4OVS(TimeUnit.NANOSECONDS))));
    }

    public final void OooOO0O() {
        if (!OooOOo0().OooOOo0()) {
            C9649Wja3o2vx62.OooOO0o(OooOOo0());
            this.framer.close();
        }
    }

    public final void OooOO0o(C7576OooOoO oooOoO) {
        C9649Wja3o2vx62.OooOO0O(OooOOo0(), oooOoO);
    }

    public final void OooOOO0(o00oOOo o00oooo, boolean z, boolean z2, int i) {
        C8803OyIbF7L6XB oyIbF7L6XB;
        C5505OooOOO0.Oooo0oO(o00oooo != null || z, "null frame before EOS");
        C7646OooO00o OooO0oO = OooO0oO();
        OooO0oO.getClass();
        C7767Wja3o2vx62.SJowARcXwM();
        if (o00oooo == null) {
            try {
                oyIbF7L6XB = OooO0OO.EMPTY_BUFFER;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            oyIbF7L6XB = ((C7651OooOO0o) o00oooo).HISPj7KHQ7();
            int o000oOoO = (int) oyIbF7L6XB.o000oOoO();
            if (o000oOoO > 0) {
                BsUTWEAMAI.BsUTWEAMAI(OooO0oO.HISPj7KHQ7.OooO0o0(), o000oOoO);
            }
        }
        synchronized (OooO0oO.HISPj7KHQ7.state.lock) {
            OooO0O0.OooOoo0(OooO0oO.HISPj7KHQ7.state, oyIbF7L6XB, z, z2);
            OooO0oO.HISPj7KHQ7.transportTracer.BsUTWEAMAI(i);
        }
        C7767Wja3o2vx62.cWbN6pumKk();
        return;
        throw th;
    }

    public final C9724o00O0o00 OooOOOO() {
        return this.transportTracer;
    }

    public final boolean OooOOOo() {
        return this.shouldBeCountedForInUse;
    }

    public abstract OooO0O0 OooOOo0();

    public final void R7N8DF4OVS(int i) {
        this.framer.R7N8DF4OVS(i);
    }

    public final void SJowARcXwM(C7622o0000oO o0000oo) {
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "Should not cancel with OK status");
        this.cancelled = true;
        C7646OooO00o OooO0oO = OooO0oO();
        OooO0oO.getClass();
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            synchronized (OooO0oO.HISPj7KHQ7.state.lock) {
                OooO0oO.HISPj7KHQ7.state.OooOoo(o0000oo, (o0OO00O) null, true);
            }
            C7767Wja3o2vx62.cWbN6pumKk();
        } catch (Throwable th) {
            try {
                C7767Wja3o2vx62.cWbN6pumKk();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final o00O0O Wja3o2vx62() {
        return this.framer;
    }

    public final void cWbN6pumKk(C9620OooOooo oooOooo) {
        OooOOo0().OooOOo(oooOooo);
        if (!this.useGet) {
            OooO0oO().HISPj7KHQ7(this.headers, (byte[]) null);
            this.headers = null;
        }
    }

    public final boolean isReady() {
        return OooO0o0().OooO00o() && !this.cancelled;
    }
}
