package oOOO0O0O.o0Oooo0o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o0Oooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5447HISPj7KHQ7 extends C8253OooO0Oo {
    private final ByteBuffer scratch = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    public final C5461cWbN6pumKk DxDJysLV5r(int i, int i2, byte[] bArr) {
        C5505OooOOO0.OoooOO0(i, i + i2, bArr.length);
        OoooO0(i, i2, bArr);
        return this;
    }

    public final C5461cWbN6pumKk OooOooO(byte[] bArr) {
        bArr.getClass();
        OoooO0(0, bArr.length, bArr);
        return this;
    }

    public final C5461cWbN6pumKk OooOooo(char c) {
        this.scratch.putChar(c);
        OoooO00(2);
        return this;
    }

    public abstract void Oooo(byte b2);

    public abstract void OoooO0(int i, int i2, byte[] bArr);

    public final void OoooO00(int i) {
        try {
            OoooO0(0, i, this.scratch.array());
        } finally {
            this.scratch.clear();
        }
    }

    public void OoooO0O(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            OoooO0(byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), byteBuffer.array());
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        for (int remaining = byteBuffer.remaining(); remaining > 0; remaining--) {
            Oooo(byteBuffer.get());
        }
    }

    public final C5461cWbN6pumKk cWbN6pumKk(ByteBuffer byteBuffer) {
        OoooO0O(byteBuffer);
        return this;
    }

    public final /* bridge */ /* synthetic */ C5455OooO0oO eyd3OXAZgV(byte[] bArr) {
        OooOooO(bArr);
        return this;
    }

    public final C5461cWbN6pumKk HISPj7KHQ7(int i) {
        this.scratch.putInt(i);
        OoooO00(4);
        return this;
    }

    public final C5461cWbN6pumKk Wja3o2vx62(long j) {
        this.scratch.putLong(j);
        OoooO00(8);
        return this;
    }
}
