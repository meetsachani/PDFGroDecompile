package oOOO0O0O.o0O00o0o;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3750Wja3o2vx62 implements C4727OooO00o {
    private final DxDJysLV5r bitmapPool;
    private final C4727OooO00o encoder;

    public C3750Wja3o2vx62(DxDJysLV5r dxDJysLV5r, C3752eyd3OXAZgV eyd3oxazgv) {
        this.bitmapPool = dxDJysLV5r;
        this.encoder = eyd3oxazgv;
    }

    public final EncodeStrategy HISPj7KHQ7(C4731SJowARcXwM sJowARcXwM) {
        return this.encoder.HISPj7KHQ7(sJowARcXwM);
    }

    public final boolean Wja3o2vx62(Object obj, File file, C4731SJowARcXwM sJowARcXwM) {
        return this.encoder.Wja3o2vx62(new C3718BsUTWEAMAI(((BitmapDrawable) ((C3627OooOoo) obj).get()).getBitmap(), this.bitmapPool), file, sJowARcXwM);
    }
}
