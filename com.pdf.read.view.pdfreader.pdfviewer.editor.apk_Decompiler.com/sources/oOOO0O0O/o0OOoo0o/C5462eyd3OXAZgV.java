package oOOO0O0O.o0Oooo0o;

import com.google.common.hash.Wja3o2vx62;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o0Oooo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C5462eyd3OXAZgV extends C8253OooO0Oo {
    private final ByteBuffer buffer;
    private final int bufferSize;
    private final int chunkSize;

    public C5462eyd3OXAZgV(int i) {
        C5505OooOOO0.Oooo0o(i % i == 0);
        this.buffer = ByteBuffer.allocate(i + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.bufferSize = i;
        this.chunkSize = i;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        OoooO00();
        this.buffer.flip();
        if (this.buffer.remaining() > 0) {
            OoooO(this.buffer);
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.position(byteBuffer.limit());
        }
        return Oooo();
    }

    public final C5461cWbN6pumKk DxDJysLV5r(int i, int i2, byte[] bArr) {
        OoooOO0(ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    public final C5461cWbN6pumKk OooOooo(char c) {
        this.buffer.putChar(c);
        OoooO0();
        return this;
    }

    public abstract Wja3o2vx62 Oooo();

    public abstract void OoooO(ByteBuffer byteBuffer);

    public final void OoooO0() {
        if (this.buffer.remaining() < 8) {
            OoooO00();
        }
    }

    public final void OoooO00() {
        this.buffer.flip();
        while (this.buffer.remaining() >= this.chunkSize) {
            OoooO0O(this.buffer);
        }
        this.buffer.compact();
    }

    public abstract void OoooO0O(ByteBuffer byteBuffer);

    public final void OoooOO0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.buffer.remaining()) {
            this.buffer.put(byteBuffer);
            OoooO0();
            return;
        }
        int position = this.bufferSize - this.buffer.position();
        for (int i = 0; i < position; i++) {
            this.buffer.put(byteBuffer.get());
        }
        OoooO00();
        while (byteBuffer.remaining() >= this.chunkSize) {
            OoooO0O(byteBuffer);
        }
        this.buffer.put(byteBuffer);
    }

    /* JADX INFO: finally extract failed */
    public final C5461cWbN6pumKk cWbN6pumKk(ByteBuffer byteBuffer) {
        ByteOrder order = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            OoooOO0(byteBuffer);
            byteBuffer.order(order);
            return this;
        } catch (Throwable th) {
            byteBuffer.order(order);
            throw th;
        }
    }

    public final C5461cWbN6pumKk HISPj7KHQ7(int i) {
        this.buffer.putInt(i);
        OoooO0();
        return this;
    }

    public final C5461cWbN6pumKk Wja3o2vx62(long j) {
        this.buffer.putLong(j);
        OoooO0();
        return this;
    }
}
