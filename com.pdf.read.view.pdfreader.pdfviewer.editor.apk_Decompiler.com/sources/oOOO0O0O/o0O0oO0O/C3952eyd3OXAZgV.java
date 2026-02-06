package oOOO0O0O.o0O0oo0o;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O00o0o.C3718BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O0oo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3952eyd3OXAZgV implements C3947DxDJysLV5r {
    private final C3947DxDJysLV5r bitmapBytesTranscoder;
    private final DxDJysLV5r bitmapPool;
    private final C3947DxDJysLV5r gifDrawableBytesTranscoder;

    public C3952eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, C3948HISPj7KHQ7 hISPj7KHQ7, C3711cWbN6pumKk cwbn6pumkk) {
        this.bitmapPool = dxDJysLV5r;
        this.bitmapBytesTranscoder = hISPj7KHQ7;
        this.gifDrawableBytesTranscoder = cwbn6pumkk;
    }

    public final C3627OooOoo SJowARcXwM(C3627OooOoo oooOoo, C4731SJowARcXwM sJowARcXwM) {
        Drawable drawable = (Drawable) oooOoo.get();
        if (drawable instanceof BitmapDrawable) {
            return this.bitmapBytesTranscoder.SJowARcXwM(C3718BsUTWEAMAI.Wja3o2vx62(((BitmapDrawable) drawable).getBitmap(), this.bitmapPool), sJowARcXwM);
        }
        if (drawable instanceof C4809R7N8DF4OVS) {
            return this.gifDrawableBytesTranscoder.SJowARcXwM(oooOoo, sJowARcXwM);
        }
        return null;
    }
}
