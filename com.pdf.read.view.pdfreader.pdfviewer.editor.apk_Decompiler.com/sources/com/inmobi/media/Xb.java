package com.inmobi.media;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

public final class Xb extends ByteArrayOutputStream {
    public final /* synthetic */ Yb a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Xb(Yb yb, int i) {
        super(i);
        this.a = yb;
    }

    public final synchronized String toString() {
        int i;
        i = this.count;
        if (i > 0) {
            int i2 = i - 1;
            if (this.buf[i2] == 13) {
                i = i2;
            }
        }
        try {
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
        return new String(this.buf, 0, i, this.a.f4448b.name());
    }
}
