package oOOO0O0O.ooOOoOOo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.hash.Funnel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.ooOOoOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9979HISPj7KHQ7 extends C8368OooOo0o {
    private final ByteBuffer scratch = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    public final C9983R7N8DF4OVS DxDJysLV5r(int i, int i2, byte[] bArr) {
        C6887OooO0oo.OooOOOo(i, i + i2, bArr.length);
        o00O0O(i, i2, bArr);
        return this;
    }

    public final C9983R7N8DF4OVS HISPj7KHQ7(int i) {
        this.scratch.putInt(i);
        ooOO(4);
        return this;
    }

    public final C9983R7N8DF4OVS SJowARcXwM(Object obj, Funnel funnel) {
        funnel.funnel(obj, this);
        return this;
    }

    public final C9983R7N8DF4OVS Wja3o2vx62(long j) {
        this.scratch.putLong(j);
        ooOO(8);
        return this;
    }

    public final C9983R7N8DF4OVS cWbN6pumKk(char c) {
        this.scratch.putChar(c);
        ooOO(2);
        return this;
    }

    public final C9983R7N8DF4OVS eyd3OXAZgV(byte[] bArr) {
        bArr.getClass();
        o00Oo0(bArr);
        return this;
    }

    public abstract void o00O0O(int i, int i2, byte[] bArr);

    public void o00Oo0(byte[] bArr) {
        o00O0O(0, bArr.length, bArr);
    }

    public final void ooOO(int i) {
        try {
            o00O0O(0, i, this.scratch.array());
        } finally {
            this.scratch.clear();
        }
    }
}
