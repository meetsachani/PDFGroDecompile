package oOOO0O0O.o00O0oO;

import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2204Oooo0o;

/* renamed from: oOOO0O0O.o00O0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2236HISPj7KHQ7 implements C2185OooOOOo {
    private static final int JPEG_FILE_SIGNATURE = 65496;
    private static final int JPEG_FILE_SIGNATURE_LENGTH = 2;
    private final C2185OooOOOo extractor;

    public C2236HISPj7KHQ7(int i) {
        if ((i & 1) != 0) {
            this.extractor = new C2204Oooo0o(JPEG_FILE_SIGNATURE, 2, "image/jpeg");
        } else {
            this.extractor = new C2237Wja3o2vx62();
        }
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return this.extractor.R7N8DF4OVS(oooOOo0);
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        return this.extractor.Wja3o2vx62(oooOOo0, oooo00o);
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractor.eyd3OXAZgV(oooOOo);
    }

    public final void release() {
        this.extractor.release();
    }

    public final void seek(long j, long j2) {
        this.extractor.seek(j, j2);
    }
}
