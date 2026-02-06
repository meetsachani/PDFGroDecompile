package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o000oOoo.OooO00o  reason: case insensitive filesystem */
public final class C1674OooO00o extends C1676OooO0OO {
    private final int limit;
    public final /* synthetic */ ByteString o0000OO0;
    private int position = 0;

    public C1674OooO00o(ByteString byteString) {
        this.o0000OO0 = byteString;
        this.limit = byteString.size();
    }

    public final boolean hasNext() {
        return this.position < this.limit;
    }

    public final byte nextByte() {
        int i = this.position;
        if (i < this.limit) {
            this.position = i + 1;
            return this.o0000OO0.internalByteAt(i);
        }
        throw new NoSuchElementException();
    }
}
