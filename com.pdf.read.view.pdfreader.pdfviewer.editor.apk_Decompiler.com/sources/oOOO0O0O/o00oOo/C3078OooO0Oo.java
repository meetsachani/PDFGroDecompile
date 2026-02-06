package oOOO0O0O.o00oOO;

import java.io.Closeable;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

/* renamed from: oOOO0O0O.o00oOO.OooO0Oo  reason: case insensitive filesystem */
public final class C3078OooO0Oo extends C3079OooO0o {
    private final Closeable closeable;
    private final String diskCacheKey;
    private final C8787OooOo file;
    private final C8768OooO fileSystem;
    private boolean isClosed;
    private final C3080OooO0o0 metadata = null;
    private C8770OooO0O0 source;

    public C3078OooO0Oo(C8787OooOo oooOo, C8768OooO oooO, String str, Closeable closeable2) {
        this.file = oooOo;
        this.fileSystem = oooO;
        this.diskCacheKey = str;
        this.closeable = closeable2;
    }

    public final String DxDJysLV5r() {
        return this.diskCacheKey;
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
            Closeable closeable2 = this.closeable;
            if (closeable2 != null) {
                C3167R7N8DF4OVS.HISPj7KHQ7(closeable2);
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
            C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(this.fileSystem.OooO0o(this.file));
            this.source = OooO0Oo;
            return OooO0Oo;
        }
        throw new IllegalStateException("closed".toString());
    }
}
