package oOOO0O0O.o000oo;

import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o000oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C1757eyd3OXAZgV {
    public int HISPj7KHQ7;
    public ByteBuffer Wja3o2vx62;
    private int vtable_size;
    private int vtable_start;

    public C1757eyd3OXAZgV() {
        C1754DxDJysLV5r.HISPj7KHQ7();
    }

    public final int HISPj7KHQ7(int i) {
        if (i < this.vtable_size) {
            return this.Wja3o2vx62.getShort(this.vtable_start + i);
        }
        return 0;
    }

    public final void Wja3o2vx62(int i, ByteBuffer byteBuffer) {
        this.Wja3o2vx62 = byteBuffer;
        if (byteBuffer != null) {
            this.HISPj7KHQ7 = i;
            int i2 = i - byteBuffer.getInt(i);
            this.vtable_start = i2;
            this.vtable_size = this.Wja3o2vx62.getShort(i2);
            return;
        }
        this.HISPj7KHQ7 = 0;
        this.vtable_start = 0;
        this.vtable_size = 0;
    }
}
