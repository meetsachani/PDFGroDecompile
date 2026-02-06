package oOOO0O0O.o0O00o0o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.o0O00o0o.OooO0OO  reason: case insensitive filesystem */
public final class C3724OooO0OO {
    private final ByteBuffer data;

    public C3724OooO0OO(byte[] bArr, int i) {
        this.data = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
    }

    public final void DxDJysLV5r(ByteOrder byteOrder) {
        this.data.order(byteOrder);
    }

    public final short HISPj7KHQ7(int i) {
        if (this.data.remaining() - i >= 2) {
            return this.data.getShort(i);
        }
        return -1;
    }

    public final int Wja3o2vx62(int i) {
        if (this.data.remaining() - i >= 4) {
            return this.data.getInt(i);
        }
        return -1;
    }

    public final int eyd3OXAZgV() {
        return this.data.remaining();
    }
}
