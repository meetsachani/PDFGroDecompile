package oOOO0O0O.o0O00o0o;

import com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7;
import java.io.InputStream;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.BsUTWEAMAI;
import oOOO0O0O.o0O0OO0O.OooO0OO;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.OooOoO  reason: case insensitive filesystem */
public final class C3738OooOoO implements C4729OyIbF7L6XB {
    private final Wja3o2vx62 byteArrayPool;
    private final OooOO0 downsampler;

    public C3738OooOoO(OooOO0 oooOO0, Wja3o2vx62 wja3o2vx62) {
        this.downsampler = oooOO0;
        this.byteArrayPool = wja3o2vx62;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        HISPj7KHQ7 hISPj7KHQ7;
        boolean z;
        InputStream inputStream = (InputStream) obj;
        if (inputStream instanceof HISPj7KHQ7) {
            hISPj7KHQ7 = (HISPj7KHQ7) inputStream;
            z = false;
        } else {
            z = true;
            hISPj7KHQ7 = new HISPj7KHQ7(inputStream, this.byteArrayPool);
        }
        BsUTWEAMAI eyd3OXAZgV = BsUTWEAMAI.eyd3OXAZgV(hISPj7KHQ7);
        try {
            return this.downsampler.DxDJysLV5r(new OooO0OO(eyd3OXAZgV), i, i2, sJowARcXwM, new C3739OooOoO0(hISPj7KHQ7, eyd3OXAZgV));
        } finally {
            eyd3OXAZgV.release();
            if (z) {
                hISPj7KHQ7.release();
            }
        }
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        InputStream inputStream = (InputStream) obj;
        this.downsampler.getClass();
        return true;
    }
}
