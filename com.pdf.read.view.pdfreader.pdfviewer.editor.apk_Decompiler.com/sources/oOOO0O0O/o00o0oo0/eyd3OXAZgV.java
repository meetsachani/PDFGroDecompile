package oOOO0O0O.o00O0OO0;

import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;

public final class eyd3OXAZgV implements C2117Ooooo0o {
    public final /* synthetic */ DxDJysLV5r o0000OO;
    public final C2117Ooooo0o o0000OO0;
    private boolean sentEos;

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, C2117Ooooo0o ooooo0o) {
        this.o0000OO = dxDJysLV5r;
        this.o0000OO0 = ooooo0o;
    }

    public final void HISPj7KHQ7() {
        this.sentEos = false;
    }

    public final int OooO00o(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        DxDJysLV5r dxDJysLV5r = this.o0000OO;
        if (dxDJysLV5r.cWbN6pumKk()) {
            return -3;
        }
        if (this.sentEos) {
            r7n8df4ovs.DxDJysLV5r(4);
            return -4;
        }
        long bufferedPositionUs = dxDJysLV5r.getBufferedPositionUs();
        int OooO00o = this.o0000OO0.OooO00o(oooo0, r7n8df4ovs, i);
        if (OooO00o == -5) {
            Wja3o2vx62 wja3o2vx62 = oooo0.Wja3o2vx62;
            wja3o2vx62.getClass();
            int i2 = wja3o2vx62.OooOo0o;
            int i3 = wja3o2vx62.OooOo0O;
            if (!(i3 == 0 && i2 == 0)) {
                if (dxDJysLV5r.o0000OO != 0) {
                    i3 = 0;
                }
                if (dxDJysLV5r.o0000OOO != Long.MIN_VALUE) {
                    i2 = 0;
                }
                OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
                oooOO0O.Oooo0o(i3);
                oooOO0O.Oooo0oO(i2);
                oooo0.Wja3o2vx62 = new Wja3o2vx62(oooOO0O);
            }
            return -5;
        }
        long j = dxDJysLV5r.o0000OOO;
        if (j == Long.MIN_VALUE || ((OooO00o != -4 || r7n8df4ovs.o0000Oo0 < j) && (OooO00o != -3 || bufferedPositionUs != Long.MIN_VALUE || r7n8df4ovs.o0000OOo))) {
            return OooO00o;
        }
        r7n8df4ovs.Wja3o2vx62();
        r7n8df4ovs.DxDJysLV5r(4);
        this.sentEos = true;
        return -4;
    }

    public final boolean isReady() {
        return !this.o0000OO.cWbN6pumKk() && this.o0000OO0.isReady();
    }

    public final void maybeThrowError() {
        this.o0000OO0.maybeThrowError();
    }

    public final int skipData(long j) {
        if (this.o0000OO.cWbN6pumKk()) {
            return -3;
        }
        return this.o0000OO0.skipData(j);
    }
}
