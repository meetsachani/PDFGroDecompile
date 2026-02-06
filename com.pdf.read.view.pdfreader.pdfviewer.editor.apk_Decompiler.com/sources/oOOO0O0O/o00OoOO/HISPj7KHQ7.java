package oOOO0O0O.o00OOOO;

import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2204Oooo0o;

public final class HISPj7KHQ7 implements C2185OooOOOo {
    private static final int FILE_SIGNATURE_SEGMENT_LENGTH = 4;
    private static final int RIFF_FILE_SIGNATURE = 1380533830;
    private static final int WEBP_FILE_SIGNATURE = 1464156752;
    private final C2204Oooo0o imageExtractor = new C2204Oooo0o(-1, -1, "image/webp");
    private final C1913OooOOOo scratch = new C1913OooOOOo(4);

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        this.scratch.OooOoOO(4);
        C2178OooO0oo oooO0oo = (C2178OooO0oo) oooOOo0;
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        if (this.scratch.OooOo00() != 1380533830) {
            return false;
        }
        oooO0oo.advancePeekPosition(4, false);
        this.scratch.OooOoOO(4);
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        return this.scratch.OooOo00() == 1464156752;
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
