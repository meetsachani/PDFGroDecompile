package oOOO0O0O.oO0OO0O;

import io.ktor.websocket.FrameType;
import java.nio.ByteBuffer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import org.jetbrains.annotations.NotNull;

public abstract class OooO0O0 {
    @NotNull
    private static final byte[] Empty = new byte[0];
    @NotNull
    private final ByteBuffer buffer;
    @NotNull
    private final byte[] data;
    @NotNull
    private final C8378Oooo000 disposableHandle;
    private final boolean fin;
    @NotNull
    private final FrameType frameType;
    private final boolean rsv1;
    private final boolean rsv2;
    private final boolean rsv3;

    public OooO0O0(boolean z, FrameType frameType2, byte[] bArr, C8378Oooo000 oooo000, boolean z2, boolean z3, boolean z4) {
        this.fin = z;
        this.frameType = frameType2;
        this.data = bArr;
        this.disposableHandle = oooo000;
        this.rsv1 = z2;
        this.rsv2 = z3;
        this.rsv3 = z4;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        C8255OooO0o0.OooOO0o(wrap, "wrap(data)");
        this.buffer = wrap;
    }

    public final boolean BsUTWEAMAI() {
        return this.rsv2;
    }

    public final boolean DxDJysLV5r() {
        return this.rsv1;
    }

    public final byte[] HISPj7KHQ7() {
        return this.data;
    }

    public final boolean R7N8DF4OVS() {
        return this.rsv3;
    }

    public final boolean Wja3o2vx62() {
        return this.fin;
    }

    public final FrameType eyd3OXAZgV() {
        return this.frameType;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame ");
        sb.append(this.frameType);
        sb.append(" (fin=");
        sb.append(this.fin);
        sb.append(", buffer len = ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.data.length, ')');
    }
}
