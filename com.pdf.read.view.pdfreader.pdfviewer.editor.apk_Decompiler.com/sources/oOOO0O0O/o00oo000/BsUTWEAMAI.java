package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import java.io.OutputStream;

public final class BsUTWEAMAI implements OooO0OO {
    public final /* synthetic */ OutputStream o0000OO;
    public final /* synthetic */ C3242OooO0o0 o0000OO0;

    public BsUTWEAMAI(C3242OooO0o0 oooO0o0, OutputStream outputStream) {
        this.o0000OO0 = oooO0o0;
        this.o0000OO = outputStream;
    }

    public final void OooOoO0(HISPj7KHQ7 hISPj7KHQ7, long j) {
        OooO0o.HISPj7KHQ7(hISPj7KHQ7.o0000OO, 0, j);
        while (j > 0) {
            this.o0000OO0.HISPj7KHQ7();
            OooO00o oooO00o = hISPj7KHQ7.o0000OO0;
            int min = (int) Math.min(j, (long) (oooO00o.eyd3OXAZgV - oooO00o.Wja3o2vx62));
            this.o0000OO.write(oooO00o.HISPj7KHQ7, oooO00o.Wja3o2vx62, min);
            int i = oooO00o.Wja3o2vx62 + min;
            oooO00o.Wja3o2vx62 = i;
            long j2 = (long) min;
            j -= j2;
            hISPj7KHQ7.o0000OO -= j2;
            if (i == oooO00o.eyd3OXAZgV) {
                hISPj7KHQ7.o0000OO0 = oooO00o.DxDJysLV5r();
                OooO0O0.R7N8DF4OVS(oooO00o);
            }
        }
    }

    public final void close() {
        this.o0000OO.close();
    }

    public final void flush() {
        this.o0000OO.flush();
    }

    public final String toString() {
        return "sink(" + this.o0000OO + ")";
    }
}
