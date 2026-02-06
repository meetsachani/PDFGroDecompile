package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO0OO;
import io.grpc.internal.R7N8DF4OVS;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7571OooOo;
import oOOO0O0O.oO00ooo0.OooO;
import oOOO0O0O.oO00ooo0.OooO0O0;

public abstract class BsUTWEAMAI implements o000Oo0, OooO0O0 {
    private boolean allocated;
    private boolean deallocated;
    /* access modifiers changed from: private */
    public C9629Oooo0oo deframer;
    private int numSentBytesQueued;
    private final Object onReadyLock = new Object();
    private final OooO0OO rawDeframer;
    private final o00O0OOO statsTraceCtx;
    private final C9724o00O0o00 transportTracer;

    public BsUTWEAMAI(int i, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00) {
        this.statsTraceCtx = o00o0ooo;
        C5505OooOOO0.OoooO0O(o00o0o00, "transportTracer");
        this.transportTracer = o00o0o00;
        OooO0OO oooO0OO = new OooO0OO(this, i, o00o0ooo, o00o0o00);
        this.rawDeframer = oooO0OO;
        this.deframer = oooO0OO;
    }

    public static void BsUTWEAMAI(OooO0O0 oooO0O0, int i) {
        synchronized (oooO0O0.onReadyLock) {
            oooO0O0.numSentBytesQueued += i;
        }
    }

    public final void HISPj7KHQ7(C9720o00O0Oo0 o00o0oo0) {
        OooO0O0().HISPj7KHQ7(o00o0oo0);
    }

    public final void OooO(int i) {
        this.deframer.DxDJysLV5r(i);
    }

    public final boolean OooO00o() {
        boolean z;
        synchronized (this.onReadyLock) {
            try {
                z = this.allocated && this.numSentBytesQueued < 32768 && !this.deallocated;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public abstract C9620OooOooo OooO0O0();

    public final void OooO0OO(int i) {
        boolean z;
        boolean OooO00o;
        synchronized (this.onReadyLock) {
            C5505OooOOO0.OoooOoO(this.allocated, "onStreamAllocated was not called, but it seems the stream is active");
            int i2 = this.numSentBytesQueued;
            z = false;
            boolean z2 = i2 < 32768;
            int i3 = i2 - i;
            this.numSentBytesQueued = i3;
            boolean z3 = i3 < 32768;
            if (!z2 && z3) {
                z = true;
            }
        }
        if (z) {
            synchronized (this.onReadyLock) {
                OooO00o = OooO00o();
            }
            if (OooO00o) {
                OooO0O0().OooOOO0();
            }
        }
    }

    public void OooO0Oo() {
        boolean OooO00o;
        C5505OooOOO0.OoooOo0(OooO0O0() != null);
        synchronized (this.onReadyLock) {
            C5505OooOOO0.OoooOoO(!this.allocated, "Already allocated");
            this.allocated = true;
        }
        synchronized (this.onReadyLock) {
            OooO00o = OooO00o();
        }
        if (OooO00o) {
            OooO0O0().OooOOO0();
        }
    }

    public final void OooO0o() {
        this.rawDeframer.OooOo0o(this);
        this.deframer = this.rawDeframer;
    }

    public final void OooO0o0() {
        synchronized (this.onReadyLock) {
            this.deallocated = true;
        }
    }

    public final void OooO0oO(C7571OooOo oooOo) {
        this.deframer.OyIbF7L6XB(oooOo);
    }

    public final void OooO0oo(R7N8DF4OVS r7n8df4ovs) {
        this.rawDeframer.OooOOoo(r7n8df4ovs);
        this.deframer = new OooO00o(this, this, this.rawDeframer);
    }

    public final C9724o00O0o00 OyIbF7L6XB() {
        return this.transportTracer;
    }

    public final void SJowARcXwM(OooO oooO) {
        try {
            this.deframer.Wja3o2vx62(oooO);
        } catch (Throwable th) {
            ((OooO0O0) this).eyd3OXAZgV(th);
        }
    }

    public final void cWbN6pumKk(boolean z) {
        if (z) {
            this.deframer.close();
        } else {
            this.deframer.eyd3OXAZgV();
        }
    }
}
