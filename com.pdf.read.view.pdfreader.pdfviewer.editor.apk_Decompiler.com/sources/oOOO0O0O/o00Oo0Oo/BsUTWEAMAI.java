package oOOO0O0O.o00OO0OO;

import androidx.media3.common.ParserException;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.C2213OoooOOO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class BsUTWEAMAI implements C2185OooOOOo {
    private static final int MAX_VERIFICATION_BYTES = 8;
    private C2186OooOOo output;
    private OooO0O0 streamReader;
    private boolean streamReaderInitialized;

    public final boolean HISPj7KHQ7(C2187OooOOo0 oooOOo0) {
        boolean z;
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
        if (cwbn6pumkk.HISPj7KHQ7(oooOOo0, true) && (cwbn6pumkk.HISPj7KHQ7 & 2) == 2) {
            int min = Math.min(cwbn6pumkk.BsUTWEAMAI, 8);
            C1913OooOOOo oooOOOo = new C1913OooOOOo(min);
            oooOOo0.peekFully(oooOOOo.DxDJysLV5r(), 0, min);
            oooOOOo.OooOooO(0);
            if (oooOOOo.HISPj7KHQ7() >= 5 && oooOOOo.OooOOo() == 127 && oooOOOo.OooOo00() == 1179402563) {
                this.streamReader = new OooO0O0();
            } else {
                oooOOOo.OooOooO(0);
                try {
                    z = C2213OoooOOO.DxDJysLV5r(1, oooOOOo, true);
                } catch (ParserException unused) {
                    z = false;
                }
                if (z) {
                    this.streamReader = new OooO0O0();
                } else {
                    oooOOOo.OooOooO(0);
                    if (OyIbF7L6XB.OooO0O0(oooOOOo)) {
                        this.streamReader = new OooO0O0();
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        try {
            return HISPj7KHQ7(oooOOo0);
        } catch (ParserException unused) {
            return false;
        }
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        C8253OooO0Oo.OooOOOO(this.output);
        if (this.streamReader == null) {
            if (HISPj7KHQ7(oooOOo0)) {
                oooOOo0.resetPeekPosition();
            } else {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", (Throwable) null);
            }
        }
        if (!this.streamReaderInitialized) {
            C2210OoooO00 track = this.output.track(0, 1);
            this.output.endTracks();
            this.streamReader.eyd3OXAZgV(this.output, track);
            this.streamReaderInitialized = true;
        }
        return this.streamReader.R7N8DF4OVS(oooOOo0, oooo00o);
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.output = oooOOo;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        OooO0O0 oooO0O0 = this.streamReader;
        if (oooO0O0 != null) {
            oooO0O0.OyIbF7L6XB(j, j2);
        }
    }
}
