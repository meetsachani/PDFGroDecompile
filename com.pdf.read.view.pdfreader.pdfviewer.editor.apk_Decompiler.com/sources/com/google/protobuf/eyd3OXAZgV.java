package com.google.protobuf;

import com.google.protobuf.ByteString;
import oOOO0O0O.o0o00oo0.OooO0O0;

public final class eyd3OXAZgV {
    private final byte[] buffer;
    private final OooO output;

    public /* synthetic */ eyd3OXAZgV(int i, OooO0O0 oooO0O0) {
        this(i);
    }

    public ByteString build() {
        this.output.checkNoSpaceLeft();
        return new ByteString.LiteralByteString(this.buffer);
    }

    public OooO getCodedOutput() {
        return this.output;
    }

    private eyd3OXAZgV(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        this.output = OooO.newInstance(bArr);
    }
}
