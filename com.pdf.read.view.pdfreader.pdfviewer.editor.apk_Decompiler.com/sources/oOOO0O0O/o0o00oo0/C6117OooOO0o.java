package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5688OooO0Oo;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o0o00oo0.OooOO0o  reason: case insensitive filesystem */
public final class C6117OooOO0o extends C5688OooO0Oo {
    private final ByteBuffer byteBuffer;
    private int initialPosition;

    public C6117OooOO0o(ByteBuffer byteBuffer2) {
        super(byteBuffer2.array(), byteBuffer2.position() + byteBuffer2.arrayOffset(), byteBuffer2.remaining());
        this.byteBuffer = byteBuffer2;
        this.initialPosition = byteBuffer2.position();
    }

    public void flush() {
        C6149OoooOoO.position(this.byteBuffer, getTotalBytesWritten() + this.initialPosition);
    }
}
