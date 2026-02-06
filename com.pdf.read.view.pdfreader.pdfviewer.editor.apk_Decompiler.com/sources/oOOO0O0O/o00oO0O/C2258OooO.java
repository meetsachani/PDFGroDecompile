package oOOO0O0O.o00OO0o;

import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;

/* renamed from: oOOO0O0O.o00OO0o.OooO  reason: case insensitive filesystem */
public final class C2258OooO implements C2185OooOOOo {
    private final C2185OooOOOo delegate;
    private final C2263OooO0o subtitleParserFactory;
    private C2267OooOO0 transcodingExtractorOutput;

    public C2258OooO(C2185OooOOOo oooOOOo, C2263OooO0o oooO0o) {
        this.delegate = oooOOOo;
        this.subtitleParserFactory = oooO0o;
    }

    public final C2185OooOOOo DxDJysLV5r() {
        return this.delegate;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return this.delegate.R7N8DF4OVS(oooOOo0);
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        return this.delegate.Wja3o2vx62(oooOOo0, oooo00o);
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        C2267OooOO0 oooOO0 = new C2267OooOO0(oooOOo, this.subtitleParserFactory);
        this.transcodingExtractorOutput = oooOO0;
        this.delegate.eyd3OXAZgV(oooOO0);
    }

    public final void release() {
        this.delegate.release();
    }

    public final void seek(long j, long j2) {
        C2267OooOO0 oooOO0 = this.transcodingExtractorOutput;
        if (oooOO0 != null) {
            oooOO0.HISPj7KHQ7();
        }
        this.delegate.seek(j, j2);
    }
}
