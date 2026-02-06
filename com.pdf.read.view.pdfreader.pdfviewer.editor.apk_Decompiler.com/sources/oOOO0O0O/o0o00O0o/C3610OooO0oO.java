package oOOO0O0O.o0O00O0o;

import com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7;
import java.io.InputStream;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O00O0o.OooO0oO  reason: case insensitive filesystem */
public final class C3610OooO0oO implements cWbN6pumKk {
    private static final int MARK_READ_LIMIT = 5242880;
    private final HISPj7KHQ7 bufferedStream;

    public C3610OooO0oO(InputStream inputStream, Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(inputStream, wja3o2vx62);
        this.bufferedStream = hISPj7KHQ7;
        hISPj7KHQ7.mark(MARK_READ_LIMIT);
    }

    /* renamed from: DxDJysLV5r */
    public final HISPj7KHQ7 HISPj7KHQ7() {
        this.bufferedStream.reset();
        return this.bufferedStream;
    }

    public final void Wja3o2vx62() {
        this.bufferedStream.release();
    }

    public final void eyd3OXAZgV() {
        this.bufferedStream.eyd3OXAZgV();
    }
}
