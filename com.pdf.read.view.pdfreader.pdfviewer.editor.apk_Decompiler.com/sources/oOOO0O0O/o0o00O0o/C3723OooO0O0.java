package oOOO0O0O.o0O00o0o;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.o0O00o0o.OooO0O0  reason: case insensitive filesystem */
public final class C3723OooO0O0 implements C3725OooO0Oo {
    private final ByteBuffer byteBuffer;

    public C3723OooO0O0(ByteBuffer byteBuffer2) {
        this.byteBuffer = byteBuffer2;
        byteBuffer2.order(ByteOrder.BIG_ENDIAN);
    }

    public final int HISPj7KHQ7() {
        return (eyd3OXAZgV() << 8) | eyd3OXAZgV();
    }

    public final int Wja3o2vx62(int i, byte[] bArr) {
        int min = Math.min(i, this.byteBuffer.remaining());
        if (min == 0) {
            return -1;
        }
        this.byteBuffer.get(bArr, 0, min);
        return min;
    }

    public final short eyd3OXAZgV() {
        if (this.byteBuffer.remaining() >= 1) {
            return (short) (this.byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    public final long skip(long j) {
        int min = (int) Math.min((long) this.byteBuffer.remaining(), j);
        ByteBuffer byteBuffer2 = this.byteBuffer;
        byteBuffer2.position(byteBuffer2.position() + min);
        return (long) min;
    }
}
