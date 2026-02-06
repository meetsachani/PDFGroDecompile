package oOOO0O0O.oO0OO00;

import com.ironsource.m5;
import io.ktor.utils.io.pool.HISPj7KHQ7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends HISPj7KHQ7 {
    private final int bufferSize = 4098;

    public eyd3OXAZgV() {
        super(2048);
    }

    public final Object DxDJysLV5r(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    public final Object OooO0oo() {
        ByteBuffer allocate = ByteBuffer.allocate(this.bufferSize);
        C8255OooO0o0.OooOO0(allocate);
        return allocate;
    }

    public final void OooOOOo(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C8255OooO0o0.OooOOO0(byteBuffer, m5.p);
        if (byteBuffer.capacity() != this.bufferSize) {
            throw new IllegalStateException("Check failed.".toString());
        } else if (!(!byteBuffer.isDirect())) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
}
