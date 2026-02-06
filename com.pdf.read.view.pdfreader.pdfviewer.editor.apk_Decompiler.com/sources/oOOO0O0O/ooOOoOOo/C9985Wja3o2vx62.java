package oOOO0O0O.ooOOoOOo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.hash.Funnel;
import com.ping.comed.hash.Wja3o2vx62;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.ooOOoOOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9985Wja3o2vx62 extends C8368OooOo0o {
    private final ByteBuffer buffer;
    private final int bufferSize;
    private final int chunkSize;

    public C9985Wja3o2vx62(int i) {
        C6887OooO0oo.OooO(i % i == 0);
        this.buffer = ByteBuffer.allocate(i + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.bufferSize = i;
        this.chunkSize = i;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        o00O0O();
        this.buffer.flip();
        if (this.buffer.remaining() > 0) {
            o00o0O(this.buffer);
        }
        return ooOO();
    }

    public final C9983R7N8DF4OVS DxDJysLV5r(int i, int i2, byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN);
        if (order.remaining() <= this.buffer.remaining()) {
            this.buffer.put(order);
            o00Oo0();
        } else {
            int i3 = this.bufferSize;
            int position = this.buffer.position();
            for (int i4 = 0; i4 < i3 - position; i4++) {
                this.buffer.put(order.get());
            }
            o00O0O();
            while (order.remaining() >= this.chunkSize) {
                o00Ooo(order);
            }
            this.buffer.put(order);
        }
        return this;
    }

    public final C9983R7N8DF4OVS HISPj7KHQ7(int i) {
        this.buffer.putInt(i);
        o00Oo0();
        return this;
    }

    public final C9983R7N8DF4OVS R7N8DF4OVS(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); i++) {
            cWbN6pumKk(charSequence.charAt(i));
        }
        return this;
    }

    public final C9983R7N8DF4OVS SJowARcXwM(Object obj, Funnel funnel) {
        funnel.funnel(obj, this);
        return this;
    }

    public final C9983R7N8DF4OVS Wja3o2vx62(long j) {
        this.buffer.putLong(j);
        o00Oo0();
        return this;
    }

    public final C9983R7N8DF4OVS cWbN6pumKk(char c) {
        this.buffer.putChar(c);
        o00Oo0();
        return this;
    }

    /* renamed from: eyd3OXAZgV  reason: collision with other method in class */
    public final C9983R7N8DF4OVS m4456eyd3OXAZgV(byte[] bArr) {
        DxDJysLV5r(0, bArr.length, bArr);
        return this;
    }

    public final void o00O0O() {
        this.buffer.flip();
        while (this.buffer.remaining() >= this.chunkSize) {
            o00Ooo(this.buffer);
        }
        this.buffer.compact();
    }

    public final void o00Oo0() {
        if (this.buffer.remaining() < 8) {
            o00O0O();
        }
    }

    public abstract void o00Ooo(ByteBuffer byteBuffer);

    public abstract void o00o0O(ByteBuffer byteBuffer);

    public abstract Wja3o2vx62 ooOO();

    public final C9980OooO00o eyd3OXAZgV(byte[] bArr) {
        DxDJysLV5r(0, bArr.length, bArr);
        return this;
    }
}
