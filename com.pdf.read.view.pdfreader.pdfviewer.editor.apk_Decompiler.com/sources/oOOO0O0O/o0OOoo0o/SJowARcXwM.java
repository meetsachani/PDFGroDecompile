package oOOO0O0O.o0OOoo0O;

import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;

public final class SJowARcXwM implements OooO0O0 {
    private static final int MODE_DEFAULT = 0;
    private static final int MODE_DISABLED = 2;
    private static final int MODE_ENABLED = 1;
    private static final String TAG = "DMCodecAdapterFactory";
    private int asynchronousMode = 0;
    private boolean enableSynchronizeCodecInteractionsWithQueueing;

    public final OooO0OO DxDJysLV5r(OooO00o oooO00o) {
        int i;
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        if (i2 < 23 || ((i = this.asynchronousMode) != 1 && (i != 0 || i2 < 31))) {
            return new C4456OooO0O0(2).DxDJysLV5r(oooO00o);
        }
        int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooO00o.eyd3OXAZgV.o0000oO0);
        C4632OooOOOo.BsUTWEAMAI(TAG, "Creating an asynchronous MediaCodec adapter for track type " + C4650Oooo0o0.OooOOOO(R7N8DF4OVS));
        return new C4475HISPj7KHQ7(R7N8DF4OVS, this.enableSynchronizeCodecInteractionsWithQueueing).DxDJysLV5r(oooO00o);
    }
}
