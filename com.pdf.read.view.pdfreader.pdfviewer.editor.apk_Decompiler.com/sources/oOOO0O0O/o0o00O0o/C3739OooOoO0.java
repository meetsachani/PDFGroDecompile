package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7;
import java.io.IOException;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00o0o.OooOoO0  reason: case insensitive filesystem */
public final class C3739OooOoO0 implements C3721OooO {
    private final HISPj7KHQ7 bufferedStream;
    private final BsUTWEAMAI exceptionStream;

    public C3739OooOoO0(HISPj7KHQ7 hISPj7KHQ7, BsUTWEAMAI bsUTWEAMAI) {
        this.bufferedStream = hISPj7KHQ7;
        this.exceptionStream = bsUTWEAMAI;
    }

    public final void OooO0oO(Bitmap bitmap, DxDJysLV5r dxDJysLV5r) {
        IOException Wja3o2vx62 = this.exceptionStream.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            if (bitmap != null) {
                dxDJysLV5r.DxDJysLV5r(bitmap);
            }
            throw Wja3o2vx62;
        }
    }

    public final void OooO0oo() {
        this.bufferedStream.eyd3OXAZgV();
    }
}
