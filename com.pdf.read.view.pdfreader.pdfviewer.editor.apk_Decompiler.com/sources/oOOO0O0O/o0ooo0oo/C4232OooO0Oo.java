package oOOO0O0O.o0OOo0Oo;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooO0Oo  reason: case insensitive filesystem */
public interface C4232OooO0Oo {
    public static final ByteBuffer HISPj7KHQ7 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    C4231OooO0OO HISPj7KHQ7(C4231OooO0OO oooO0OO);

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
