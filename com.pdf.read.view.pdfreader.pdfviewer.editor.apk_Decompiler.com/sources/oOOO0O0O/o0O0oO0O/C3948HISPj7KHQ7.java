package oOOO0O0O.o0O0oo0o;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00o.C3714Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O0oo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3948HISPj7KHQ7 implements C3947DxDJysLV5r {
    private final Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
    private final int quality = 100;

    public final C3627OooOoo SJowARcXwM(C3627OooOoo oooOoo, C4731SJowARcXwM sJowARcXwM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) oooOoo.get()).compress(this.compressFormat, this.quality, byteArrayOutputStream);
        oooOoo.HISPj7KHQ7();
        return new C3714Wja3o2vx62(byteArrayOutputStream.toByteArray());
    }
}
