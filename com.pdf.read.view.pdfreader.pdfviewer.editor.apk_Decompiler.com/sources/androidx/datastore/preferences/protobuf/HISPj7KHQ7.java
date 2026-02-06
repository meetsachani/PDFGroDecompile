package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;

public final class HISPj7KHQ7 {
    private final byte[] buffer;
    private final OooO0O0 output;

    public HISPj7KHQ7(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        int i2 = OooO0O0.Wja3o2vx62;
        this.output = new OyIbF7L6XB(bArr, i);
    }

    public final ByteString HISPj7KHQ7() {
        if (this.output.OooOo0() == 0) {
            return new ByteString.LiteralByteString(this.buffer);
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public final OooO0O0 Wja3o2vx62() {
        return this.output;
    }
}
