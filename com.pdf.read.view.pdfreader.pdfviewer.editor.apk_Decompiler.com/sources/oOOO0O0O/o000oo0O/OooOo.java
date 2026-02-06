package oOOO0O0O.o000oo0o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class OooOo {
    private final ByteBuffer mByteBuffer;

    public OooOo(ByteBuffer byteBuffer) {
        this.mByteBuffer = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public final void BsUTWEAMAI(int i) {
        ByteBuffer byteBuffer = this.mByteBuffer;
        byteBuffer.position(byteBuffer.position() + i);
    }

    public final int DxDJysLV5r() {
        return this.mByteBuffer.getShort() & 65535;
    }

    public final long HISPj7KHQ7() {
        return (long) this.mByteBuffer.position();
    }

    public final int Wja3o2vx62() {
        return this.mByteBuffer.getInt();
    }

    public final long eyd3OXAZgV() {
        return ((long) this.mByteBuffer.getInt()) & 4294967295L;
    }
}
