package oOOO0O0O.o00O0OO0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;

/* renamed from: oOOO0O0O.o00O0OO0.Oooooo  reason: case insensitive filesystem */
public final class C2121Oooooo implements C2117Ooooo0o {
    private static final int STREAM_STATE_END_OF_STREAM = 2;
    private static final int STREAM_STATE_SEND_FORMAT = 0;
    private static final int STREAM_STATE_SEND_SAMPLE = 1;
    private boolean notifiedDownstreamFormat;
    public final /* synthetic */ C2124Ooooooo o0000OO0;
    private int streamState;

    public C2121Oooooo(C2124Ooooooo ooooooo) {
        this.o0000OO0 = ooooooo;
    }

    public final void HISPj7KHQ7() {
        if (!this.notifiedDownstreamFormat) {
            C2124Ooooooo ooooooo = this.o0000OO0;
            C2095OooOooO SJowARcXwM = ooooooo.eventDispatcher;
            int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(ooooooo.o0000OO.OooO0o0);
            SJowARcXwM.getClass();
            SJowARcXwM.Wja3o2vx62(new C2087OooOo0(ooooooo.o0000OO, C1919OooOo0o.Oooo000(0), C.TIME_UNSET, 1, BsUTWEAMAI));
            this.notifiedDownstreamFormat = true;
        }
    }

    public final int OooO00o(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        HISPj7KHQ7();
        C2124Ooooooo ooooooo = this.o0000OO0;
        boolean z = ooooooo.o0000OOo;
        if (z && ooooooo.o0000Oo0 == null) {
            this.streamState = 2;
        }
        int i2 = this.streamState;
        if (i2 == 2) {
            r7n8df4ovs.HISPj7KHQ7(4);
            return -4;
        } else if ((i & 2) != 0 || i2 == 0) {
            oooo0.Wja3o2vx62 = ooooooo.o0000OO;
            this.streamState = 1;
            return -5;
        } else if (!z) {
            return -3;
        } else {
            ooooooo.o0000Oo0.getClass();
            r7n8df4ovs.HISPj7KHQ7(1);
            r7n8df4ovs.o0000Oo0 = 0;
            if ((i & 4) == 0) {
                r7n8df4ovs.R7N8DF4OVS(ooooooo.o0000Oo);
                r7n8df4ovs.o0000OOO.put(ooooooo.o0000Oo0, 0, ooooooo.o0000Oo);
            }
            if ((i & 1) == 0) {
                this.streamState = 2;
            }
            return -4;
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
        C2124Ooooooo ooooooo = this.o0000OO0;
        if (!ooooooo.o0000OOO) {
            ooooooo.o0000OO0.OyIbF7L6XB(Integer.MIN_VALUE);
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
