package oOOO0O0O.o00O0;

import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import com.facebook.OyIbF7L6XB;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00Oo.C1928OooO00o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00Oo.C1931SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class DxDJysLV5r extends C1928OooO00o implements R7N8DF4OVS {
    private final Wja3o2vx62 bitmapDecoder;

    public DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        super(new C1930R7N8DF4OVS[1], new HISPj7KHQ7[1]);
        this.bitmapDecoder = wja3o2vx62;
    }

    public final DecoderException BsUTWEAMAI(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    public final C1931SJowARcXwM DxDJysLV5r() {
        return new HISPj7KHQ7(this);
    }

    public final DecoderException R7N8DF4OVS(C1930R7N8DF4OVS r7n8df4ovs, C1931SJowARcXwM sJowARcXwM, boolean z) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) sJowARcXwM;
        try {
            ByteBuffer byteBuffer = r7n8df4ovs.o0000OOO;
            byteBuffer.getClass();
            C8253OooO0Oo.OooOOO0(byteBuffer.hasArray());
            C8253OooO0Oo.OooO0oo(byteBuffer.arrayOffset() == 0);
            hISPj7KHQ7.o0000OOO = ((OyIbF7L6XB) this.bitmapDecoder).HISPj7KHQ7(byteBuffer.remaining(), byteBuffer.array());
            hISPj7KHQ7.o0000OO0 = r7n8df4ovs.o0000Oo0;
            return null;
        } catch (ImageDecoderException e) {
            return e;
        }
    }

    public final C1930R7N8DF4OVS eyd3OXAZgV() {
        return new C1930R7N8DF4OVS(1);
    }
}
