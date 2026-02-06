package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.HISPj7KHQ7;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O00o0o.OooOOo0  reason: case insensitive filesystem */
public final class C3733OooOOo0 implements OooOo00 {
    private final ByteBuffer buffer;
    private final Wja3o2vx62 byteArrayPool;
    private final List<C4734eyd3OXAZgV> parsers;

    public C3733OooOOo0(ByteBuffer byteBuffer, List list, Wja3o2vx62 wja3o2vx62) {
        this.buffer = byteBuffer;
        this.parsers = list;
        this.byteArrayPool = wja3o2vx62;
    }

    public final ImageHeaderParser$ImageType DxDJysLV5r() {
        return C4725DxDJysLV5r.eyd3OXAZgV(this.parsers, oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(this.buffer));
    }

    public final Bitmap HISPj7KHQ7(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(new HISPj7KHQ7(oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(this.buffer)), (Rect) null, options);
    }

    public final void Wja3o2vx62() {
    }

    public final int eyd3OXAZgV() {
        List<C4734eyd3OXAZgV> list = this.parsers;
        ByteBuffer eyd3OXAZgV = oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(this.buffer);
        Wja3o2vx62 wja3o2vx62 = this.byteArrayPool;
        if (eyd3OXAZgV == null) {
            return -1;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            try {
                int eyd3OXAZgV2 = list.get(i).eyd3OXAZgV(eyd3OXAZgV, wja3o2vx62);
                if (eyd3OXAZgV2 != -1) {
                    return eyd3OXAZgV2;
                }
                i++;
            } finally {
                oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(eyd3OXAZgV);
            }
        }
        return -1;
    }
}
