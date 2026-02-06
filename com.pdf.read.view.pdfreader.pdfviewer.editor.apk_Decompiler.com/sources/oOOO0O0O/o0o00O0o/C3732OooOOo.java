package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.util.List;
import oOOO0O0O.o0O00O0o.C3610OooO0oO;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.OooO0OO;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00o0o.OooOOo  reason: case insensitive filesystem */
public final class C3732OooOOo implements OooOo00 {
    private final Wja3o2vx62 byteArrayPool;
    private final C3610OooO0oO dataRewinder;
    private final List<C4734eyd3OXAZgV> parsers;

    public C3732OooOOo(OooO0OO oooO0OO, List list, Wja3o2vx62 wja3o2vx62) {
        C8368OooOo0o.OooOOo0(wja3o2vx62, "Argument must not be null");
        this.byteArrayPool = wja3o2vx62;
        C8368OooOo0o.OooOOo0(list, "Argument must not be null");
        this.parsers = list;
        this.dataRewinder = new C3610OooO0oO(oooO0OO, wja3o2vx62);
    }

    public final ImageHeaderParser$ImageType DxDJysLV5r() {
        return C4725DxDJysLV5r.Wja3o2vx62(this.parsers, this.dataRewinder.HISPj7KHQ7(), this.byteArrayPool);
    }

    public final Bitmap HISPj7KHQ7(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(this.dataRewinder.HISPj7KHQ7(), (Rect) null, options);
    }

    public final void Wja3o2vx62() {
        this.dataRewinder.eyd3OXAZgV();
    }

    public final int eyd3OXAZgV() {
        return C4725DxDJysLV5r.HISPj7KHQ7(this.parsers, this.dataRewinder.HISPj7KHQ7(), this.byteArrayPool);
    }
}
