package oOOO0O0O.o0O00;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;

public final class R7N8DF4OVS extends ByteArrayOutputStream {
    public final /* synthetic */ Closeable o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R7N8DF4OVS(Closeable closeable, int i, int i2) {
        super(i);
        this.o0000OO0 = i2;
        this.o0000OO = closeable;
    }

    public final String toString() {
        switch (this.o0000OO0) {
            case 0:
                int i = this.count;
                if (i > 0 && this.buf[i - 1] == 13) {
                    i--;
                }
                try {
                    return new String(this.buf, 0, i, ((cWbN6pumKk) this.o0000OO).charset.name());
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            default:
                int i2 = this.count;
                if (i2 > 0 && this.buf[i2 - 1] == 13) {
                    i2--;
                }
                try {
                    return new String(this.buf, 0, i2, ((oOOO0O0O.o0O0oOOO.R7N8DF4OVS) this.o0000OO).f4128b.name());
                } catch (UnsupportedEncodingException e2) {
                    throw new AssertionError(e2);
                }
        }
    }
}
