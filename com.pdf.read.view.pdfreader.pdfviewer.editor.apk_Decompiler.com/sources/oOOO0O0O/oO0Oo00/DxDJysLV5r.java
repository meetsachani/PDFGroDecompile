package oOOO0O0O.oO0OO00;

import com.ironsource.m5;
import io.ktor.utils.io.pool.HISPj7KHQ7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r extends HISPj7KHQ7 {
    private final int bufferSize;

    public DxDJysLV5r(int i, int i2) {
        super(i);
        this.bufferSize = i2;
    }

    public final Object DxDJysLV5r(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    public final Object OooO0oo() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.bufferSize);
        C8255OooO0o0.OooOO0(allocateDirect);
        return allocateDirect;
    }

    public final void OooOOOo(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C8255OooO0o0.OooOOO0(byteBuffer, m5.p);
        if (byteBuffer.capacity() != this.bufferSize) {
            throw new IllegalStateException("Check failed.".toString());
        } else if (!byteBuffer.isDirect()) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
}
