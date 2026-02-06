package oOOO0O0O.oOo00OOO;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00OOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9763eyd3OXAZgV {
    /* access modifiers changed from: private */
    @NotNull
    public static final ByteBuffer Empty;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private final ByteBuffer buffer;

    static {
        ByteBuffer order = ByteBuffer.allocate(0).order(ByteOrder.BIG_ENDIAN);
        C8255OooO0o0.OooOO0o(order, "allocate(0).order(ByteOrder.BIG_ENDIAN)");
        Empty = order;
    }

    public /* synthetic */ C9763eyd3OXAZgV(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    public static final void Wja3o2vx62(ByteBuffer byteBuffer, long j, long j2, long j3, ByteBuffer byteBuffer2) {
        C8255OooO0o0.OooOOO0(byteBuffer2, "destination");
        if (j < 2147483647L) {
            int i = (int) j;
            if (j2 < 2147483647L) {
                int i2 = (int) j2;
                if (j3 < 2147483647L) {
                    eyd3OXAZgV(byteBuffer, byteBuffer2, i, i2, (int) j3);
                } else {
                    C7747DxDJysLV5r.Wja3o2vx62(j3, "destinationOffset");
                    throw null;
                }
            } else {
                C7747DxDJysLV5r.Wja3o2vx62(j2, "length");
                throw null;
            }
        } else {
            C7747DxDJysLV5r.Wja3o2vx62(j, "offset");
            throw null;
        }
    }

    public static final void eyd3OXAZgV(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3) {
        C8255OooO0o0.OooOOO0(byteBuffer2, "destination");
        if (!byteBuffer.hasArray() || !byteBuffer2.hasArray() || byteBuffer.isReadOnly() || byteBuffer2.isReadOnly()) {
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.position(i);
            duplicate.limit(i + i2);
            ByteBuffer duplicate2 = byteBuffer2.duplicate();
            duplicate2.position(i3);
            duplicate2.put(duplicate);
            return;
        }
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i, byteBuffer2.array(), byteBuffer2.arrayOffset() + i3, i2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9763eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.buffer, ((C9763eyd3OXAZgV) obj).buffer);
    }

    public final int hashCode() {
        return this.buffer.hashCode();
    }

    public final String toString() {
        ByteBuffer byteBuffer = this.buffer;
        return "Memory(buffer=" + byteBuffer + ')';
    }
}
