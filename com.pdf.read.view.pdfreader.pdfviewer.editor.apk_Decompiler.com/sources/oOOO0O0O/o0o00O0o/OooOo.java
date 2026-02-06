package oOOO0O0O.o0O00o0o;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00oO0.R7N8DF4OVS;
import oOOO0O0O.o0O00oO0.cWbN6pumKk;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

public final class OooOo implements C4729OyIbF7L6XB {
    private final DxDJysLV5r bitmapPool;
    private final cWbN6pumKk drawableDecoder;

    public OooOo(cWbN6pumKk cwbn6pumkk, DxDJysLV5r dxDJysLV5r) {
        this.drawableDecoder = cwbn6pumkk;
        this.bitmapPool = dxDJysLV5r;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        C3627OooOoo eyd3OXAZgV = this.drawableDecoder.eyd3OXAZgV((Uri) obj, sJowARcXwM);
        if (eyd3OXAZgV == null) {
            return null;
        }
        return C3730OooOO0o.HISPj7KHQ7(this.bitmapPool, (Drawable) ((R7N8DF4OVS) eyd3OXAZgV).get(), i, i2);
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        return "android.resource".equals(((Uri) obj).getScheme());
    }
}
