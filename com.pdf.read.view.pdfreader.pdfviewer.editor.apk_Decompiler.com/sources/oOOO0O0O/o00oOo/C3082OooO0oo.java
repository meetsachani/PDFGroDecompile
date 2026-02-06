package oOOO0O0O.o00oOO;

import java.io.File;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8786OooOOoo;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

/* renamed from: oOOO0O0O.o00oOO.OooO0oo  reason: case insensitive filesystem */
public final class C3082OooO0oo extends C3079OooO0o {
    private final File cacheDirectory;
    private C8787OooOo file;
    private boolean isClosed;
    private final C3080OooO0o0 metadata;
    private C8770OooO0O0 source;

    public C3082OooO0oo(C8770OooO0O0 oooO0O0, File file2, C3080OooO0o0 oooO0o0) {
        this.cacheDirectory = file2;
        this.metadata = oooO0o0;
        this.source = oooO0O0;
        if (!file2.isDirectory()) {
            throw new IllegalArgumentException("cacheDirectory must be a directory.".toString());
        }
    }

    public final C3080OooO0o0 Wja3o2vx62() {
        return this.metadata;
    }

    public final synchronized void close() {
        try {
            this.isClosed = true;
            C8770OooO0O0 oooO0O0 = this.source;
            if (oooO0O0 != null) {
                C3167R7N8DF4OVS.HISPj7KHQ7(oooO0O0);
            }
            C8787OooOo oooOo = this.file;
            if (oooOo != null) {
                C8786OooOOoo oooOOoo = C8768OooO.HISPj7KHQ7;
                oooOOoo.getClass();
                oooOOoo.BsUTWEAMAI(oooOo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized C8770OooO0O0 eyd3OXAZgV() {
        if (!this.isClosed) {
            C8770OooO0O0 oooO0O0 = this.source;
            if (oooO0O0 != null) {
                return oooO0O0;
            }
            C8786OooOOoo oooOOoo = C8768OooO.HISPj7KHQ7;
            C8787OooOo oooOo = this.file;
            C8255OooO0o0.OooOO0(oooOo);
            C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(oooOOoo.OooO0o(oooOo));
            this.source = OooO0Oo;
            return OooO0Oo;
        }
        throw new IllegalStateException("closed".toString());
    }
}
