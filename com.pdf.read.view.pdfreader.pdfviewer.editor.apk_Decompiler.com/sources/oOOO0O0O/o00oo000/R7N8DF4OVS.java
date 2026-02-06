package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import java.io.IOException;
import java.io.InputStream;

public final class R7N8DF4OVS implements C3241OooO0Oo {
    public final /* synthetic */ InputStream o0000OO;
    public final /* synthetic */ C3242OooO0o0 o0000OO0;

    public R7N8DF4OVS(C3242OooO0o0 oooO0o0, InputStream inputStream) {
        this.o0000OO0 = oooO0o0;
        this.o0000OO = inputStream;
    }

    public final void close() {
        this.o0000OO.close();
    }

    public final long o00000OO(HISPj7KHQ7 hISPj7KHQ7, long j) {
        try {
            this.o0000OO0.HISPj7KHQ7();
            OooO00o OooO0O0 = hISPj7KHQ7.OooO0O0();
            int read = this.o0000OO.read(OooO0O0.HISPj7KHQ7, OooO0O0.eyd3OXAZgV, (int) Math.min(8192, (long) (8192 - OooO0O0.eyd3OXAZgV)));
            if (read == -1) {
                return -1;
            }
            OooO0O0.eyd3OXAZgV += read;
            long j2 = (long) read;
            hISPj7KHQ7.o0000OO += j2;
            return j2;
        } catch (AssertionError e) {
            if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    public final String toString() {
        return "source(" + this.o0000OO + ")";
    }
}
