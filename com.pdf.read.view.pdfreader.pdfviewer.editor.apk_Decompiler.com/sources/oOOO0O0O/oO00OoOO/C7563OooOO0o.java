package oOOO0O0O.oO00ooOo;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import oOOO0O0O.oOo0000O.C9691o000o00o;
import oOOO0O0O.oOo0000O.o000O0;

/* renamed from: oOOO0O0O.oO00ooOo.OooOO0o  reason: case insensitive filesystem */
public final class C7563OooOO0o implements C7566OooOOOO, C7571OooOo {
    public static final C7563OooOO0o Wja3o2vx62 = new C7563OooOO0o(0);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C7563OooOO0o(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final String HISPj7KHQ7() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return "identity";
            default:
                return "gzip";
        }
    }

    public final InputStream Wja3o2vx62(C9691o000o00o o000o00o) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return o000o00o;
            default:
                return new GZIPInputStream(o000o00o);
        }
    }

    public final OutputStream eyd3OXAZgV(o000O0 o000o0) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return o000o0;
            default:
                return new GZIPOutputStream(o000o0);
        }
    }
}
