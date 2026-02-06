package oOOO0O0O.ooo0o;

import java.nio.ByteBuffer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 extends C10005OooO0oO {
    @NotNull
    private final OooO00o idleState;
    @NotNull
    private final ByteBuffer readBuffer;
    @NotNull
    private final OooO0OO readingState;
    @NotNull
    private final C10003OooO0Oo readingWritingState;
    @NotNull
    private final ByteBuffer writeBuffer;
    @NotNull
    private final OooO0o writingState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(int i, ByteBuffer byteBuffer) {
        super(byteBuffer, new OooO(byteBuffer.capacity() - i));
        C8255OooO0o0.OooOOO0(byteBuffer, "backingBuffer");
        if (byteBuffer.position() != 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (byteBuffer.limit() == byteBuffer.capacity()) {
            ByteBuffer duplicate = byteBuffer.duplicate();
            C8255OooO0o0.OooOO0o(duplicate, "backingBuffer.duplicate()");
            this.writeBuffer = duplicate;
            ByteBuffer duplicate2 = byteBuffer.duplicate();
            C8255OooO0o0.OooOO0o(duplicate2, "backingBuffer.duplicate()");
            this.readBuffer = duplicate2;
            this.idleState = new OooO00o(this);
            this.readingState = new OooO0OO(this);
            this.writingState = new OooO0o(this);
            this.readingWritingState = new C10003OooO0Oo(this);
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final C10005OooO0oO BsUTWEAMAI() {
        return this.writingState;
    }

    public final C10005OooO0oO DxDJysLV5r() {
        return this.readingState;
    }

    public final boolean HISPj7KHQ7() {
        throw new IllegalStateException("Not available for initial state".toString());
    }

    public final C10003OooO0Oo OooO00o() {
        return this.readingWritingState;
    }

    public final OooO0o OooO0O0() {
        return this.writingState;
    }

    public final OooO0o OooO0OO() {
        return this.writingState;
    }

    public final OooO0OO OyIbF7L6XB() {
        return this.readingState;
    }

    public final OooO00o SJowARcXwM() {
        return this.idleState;
    }

    public final ByteBuffer Wja3o2vx62() {
        return this.readBuffer;
    }

    public final ByteBuffer eyd3OXAZgV() {
        return this.writeBuffer;
    }

    public final String toString() {
        return "Initial";
    }
}
