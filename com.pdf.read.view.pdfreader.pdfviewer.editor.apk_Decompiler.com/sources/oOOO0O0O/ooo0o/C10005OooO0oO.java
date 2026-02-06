package oOOO0O0O.ooo0o;

import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.ooo0o.OooO0oO  reason: case insensitive filesystem */
public abstract class C10005OooO0oO {
    public final ByteBuffer HISPj7KHQ7;
    public final OooO Wja3o2vx62;

    public C10005OooO0oO(ByteBuffer byteBuffer, OooO oooO) {
        this.HISPj7KHQ7 = byteBuffer;
        this.Wja3o2vx62 = oooO;
    }

    public C10005OooO0oO BsUTWEAMAI() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent writing is not supported").toString());
    }

    public C10005OooO0oO DxDJysLV5r() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent reading is not supported").toString());
    }

    public boolean HISPj7KHQ7() {
        return this instanceof OyIbF7L6XB;
    }

    public C10005OooO0oO R7N8DF4OVS() {
        throw new IllegalStateException(("Unable to stop reading in state " + this).toString());
    }

    public ByteBuffer Wja3o2vx62() {
        throw new IllegalStateException(("read buffer is not available in state " + this).toString());
    }

    public C10005OooO0oO cWbN6pumKk() {
        throw new IllegalStateException(("Unable to stop writing in state " + this).toString());
    }

    public ByteBuffer eyd3OXAZgV() {
        throw new IllegalStateException(("write buffer is not available in state " + this).toString());
    }
}
