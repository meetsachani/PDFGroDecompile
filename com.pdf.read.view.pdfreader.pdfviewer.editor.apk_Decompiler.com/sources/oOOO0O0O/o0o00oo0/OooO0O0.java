package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import java.util.NoSuchElementException;

public final class OooO0O0 extends C6113OooO0Oo {
    private final int limit;
    private int position = 0;
    final /* synthetic */ ByteString this$0;

    public OooO0O0(ByteString byteString) {
        this.this$0 = byteString;
        this.limit = byteString.size();
    }

    public boolean hasNext() {
        return this.position < this.limit;
    }

    public byte nextByte() {
        int i = this.position;
        if (i < this.limit) {
            this.position = i + 1;
            return this.this$0.internalByteAt(i);
        }
        throw new NoSuchElementException();
    }
}
