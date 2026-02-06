package oOOO0O0O.o00OO0o0;

import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2204Oooo0o;

/* renamed from: oOOO0O0O.o00OO0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2275HISPj7KHQ7 implements C2185OooOOOo {
    private static final int PNG_FILE_SIGNATURE = 35152;
    private static final int PNG_FILE_SIGNATURE_LENGTH = 2;
    private final C2204Oooo0o imageExtractor = new C2204Oooo0o(PNG_FILE_SIGNATURE, 2, "image/png");

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return this.imageExtractor.R7N8DF4OVS(oooOOo0);
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        return this.imageExtractor.Wja3o2vx62(oooOOo0, oooo00o);
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.imageExtractor.eyd3OXAZgV(oooOOo);
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.imageExtractor.seek(j, j2);
    }
}
