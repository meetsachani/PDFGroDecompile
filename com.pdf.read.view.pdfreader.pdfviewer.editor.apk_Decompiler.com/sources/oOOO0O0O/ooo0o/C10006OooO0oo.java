package oOOO0O0O.ooo0o;

import java.nio.ByteBuffer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooo0o.OooO0oo  reason: case insensitive filesystem */
public abstract class C10006OooO0oo {
    @NotNull
    private static final ByteBuffer EmptyByteBuffer;
    @NotNull
    private static final OooO EmptyCapacity = new OooO(0);

    static {
        ByteBuffer allocate = ByteBuffer.allocate(0);
        C8255OooO0o0.OooOO0o(allocate, "allocate(0)");
        EmptyByteBuffer = allocate;
    }

    public static final ByteBuffer HISPj7KHQ7() {
        return EmptyByteBuffer;
    }

    public static final OooO Wja3o2vx62() {
        return EmptyCapacity;
    }
}
