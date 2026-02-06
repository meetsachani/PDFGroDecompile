package oOOO0O0O.o0O00oO0;

import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O00o0O.C3716Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;

public final class DxDJysLV5r {
    private final Wja3o2vx62 arrayPool;
    private final List<C4734eyd3OXAZgV> imageHeaderParsers;

    public DxDJysLV5r(List list, Wja3o2vx62 wja3o2vx62) {
        this.imageHeaderParsers = list;
        this.arrayPool = wja3o2vx62;
    }

    public static HISPj7KHQ7 HISPj7KHQ7(ImageDecoder.Source source, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(source, new C3716Wja3o2vx62(i, i2, sJowARcXwM));
        if (decodeDrawable instanceof AnimatedImageDrawable) {
            return new HISPj7KHQ7((AnimatedImageDrawable) decodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    public final boolean Wja3o2vx62(InputStream inputStream) {
        ImageHeaderParser$ImageType Wja3o2vx62 = C4725DxDJysLV5r.Wja3o2vx62(this.imageHeaderParsers, inputStream, this.arrayPool);
        return Wja3o2vx62 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && Wja3o2vx62 == ImageHeaderParser$ImageType.ANIMATED_AVIF);
    }

    public final boolean eyd3OXAZgV(ByteBuffer byteBuffer) {
        ImageHeaderParser$ImageType eyd3OXAZgV = C4725DxDJysLV5r.eyd3OXAZgV(this.imageHeaderParsers, byteBuffer);
        return eyd3OXAZgV == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && eyd3OXAZgV == ImageHeaderParser$ImageType.ANIMATED_AVIF);
    }
}
