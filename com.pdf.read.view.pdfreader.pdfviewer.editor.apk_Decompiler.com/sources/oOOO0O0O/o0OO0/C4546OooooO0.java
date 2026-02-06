package oOOO0O0O.o0Oo0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.OooOo00;

/* renamed from: oOOO0O0O.o0Oo0.OooooO0  reason: case insensitive filesystem */
public final class C4546OooooO0 implements C4541OoooOo0 {
    private static final int STREAM_STATE_END_OF_STREAM = 2;
    private static final int STREAM_STATE_SEND_FORMAT = 0;
    private static final int STREAM_STATE_SEND_SAMPLE = 1;
    private boolean notifiedDownstreamFormat;
    public final /* synthetic */ C4548OooooOo o0000OO0;
    private int streamState;

    public C4546OooooO0(C4548OooooOo oooooOo) {
        this.o0000OO0 = oooooOo;
    }

    public final int BsUTWEAMAI(C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7();
        C4548OooooOo oooooOo = this.o0000OO0;
        boolean z = oooooOo.o0000OOo;
        if (z && oooooOo.o0000Oo0 == null) {
            this.streamState = 2;
        }
        int i2 = this.streamState;
        if (i2 == 2) {
            cwbn6pumkk.HISPj7KHQ7(4);
            return -4;
        } else if ((i & 2) != 0 || i2 == 0) {
            oooo00O.Wja3o2vx62 = oooooOo.o0000OO;
            this.streamState = 1;
            return -5;
        } else if (!z) {
            return -3;
        } else {
            oooooOo.o0000Oo0.getClass();
            cwbn6pumkk.HISPj7KHQ7(1);
            cwbn6pumkk.o0000OOo = 0;
            if ((i & 4) == 0) {
                cwbn6pumkk.cWbN6pumKk(oooooOo.o0000Oo);
                cwbn6pumkk.o0000OO.put(oooooOo.o0000Oo0, 0, oooooOo.o0000Oo);
            }
            if ((i & 1) == 0) {
                this.streamState = 2;
            }
            return -4;
        }
    }

    public final void HISPj7KHQ7() {
        if (!this.notifiedDownstreamFormat) {
            C4548OooooOo oooooOo = this.o0000OO0;
            C4519OooOoO0 BsUTWEAMAI = oooooOo.eventDispatcher;
            int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooooOo.o0000OO.o0000oO0);
            BsUTWEAMAI.eyd3OXAZgV(new C2087OooOo0(oooooOo.o0000OO, BsUTWEAMAI.Wja3o2vx62(0), C.TIME_UNSET, 1, R7N8DF4OVS));
            this.notifiedDownstreamFormat = true;
        }
    }

    public final void Wja3o2vx62() {
        if (this.streamState == 2) {
            this.streamState = 1;
        }
    }

    public final boolean isReady() {
        return this.o0000OO0.o0000OOo;
    }

    public final void maybeThrowError() {
        C4548OooooOo oooooOo = this.o0000OO0;
        if (!oooooOo.o0000OOO) {
            oooooOo.o0000OO0.OyIbF7L6XB(Integer.MIN_VALUE);
        }
    }

    public final int skipData(long j) {
        HISPj7KHQ7();
        if (j <= 0 || this.streamState == 2) {
            return 0;
        }
        this.streamState = 2;
        return 1;
    }
}
