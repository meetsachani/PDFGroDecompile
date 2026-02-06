package oOOO0O0O.o00O0O00;

import android.content.Context;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;

public final class OyIbF7L6XB implements OooO0O0 {
    private static final int MODE_DEFAULT = 0;
    private static final int MODE_DISABLED = 2;
    private static final int MODE_ENABLED = 1;
    private static final String TAG = "DMCodecAdapterFactory";
    private boolean asyncCryptoFlagEnabled = true;
    private int asynchronousMode = 0;
    private final Context context;

    public OyIbF7L6XB(Context context2) {
        this.context = context2;
    }

    public final C2066OooO0Oo OooO0OO(OooO00o oooO00o) {
        int i;
        Context context2;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        if (i2 < 23 || ((i = this.asynchronousMode) != 1 && (i != 0 || (i2 < 31 && ((context2 = this.context) == null || i2 < 28 || !context2.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))))) {
            return new C1303OooOO0o(23).OooO0OO(oooO00o);
        }
        int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(oooO00o.eyd3OXAZgV.OooO0o0);
        OooO.BsUTWEAMAI(TAG, "Creating an asynchronous MediaCodec adapter for track type " + C1919OooOo0o.OooOOOo(BsUTWEAMAI));
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(BsUTWEAMAI);
        eyd3oxazgv.Wja3o2vx62(this.asyncCryptoFlagEnabled);
        return eyd3oxazgv.OooO0OO(oooO00o);
    }
}
