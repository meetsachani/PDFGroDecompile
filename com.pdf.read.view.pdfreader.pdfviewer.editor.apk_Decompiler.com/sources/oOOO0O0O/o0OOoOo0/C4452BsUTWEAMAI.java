package oOOO0O0O.o0OOoOo0;

import com.google.android.exoplayer2.ParserException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4340OooOooO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4452BsUTWEAMAI implements C4316OooO0o {
    private static final int MAX_VERIFICATION_BYTES = 8;
    private C4319OooO0oo output;
    private C4457OooO0OO streamReader;
    private boolean streamReaderInitialized;

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        try {
            return HISPj7KHQ7(oooO0oO);
        } catch (ParserException unused) {
            return false;
        }
    }

    public final boolean HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        boolean z;
        C4464cWbN6pumKk cwbn6pumkk = new C4464cWbN6pumKk();
        if (cwbn6pumkk.HISPj7KHQ7(oooO0oO, true) && (cwbn6pumkk.HISPj7KHQ7 & 2) == 2) {
            int min = Math.min(cwbn6pumkk.BsUTWEAMAI, 8);
            C4643OooOoo0 oooOoo0 = new C4643OooOoo0(min);
            oooO0oO.peekFully(oooOoo0.DxDJysLV5r(), 0, min);
            oooOoo0.OooOoOO(0);
            if (oooOoo0.HISPj7KHQ7() >= 5 && oooOoo0.OooOOOo() == 127 && oooOoo0.OooOOo() == 1179402563) {
                this.streamReader = new C4457OooO0OO();
            } else {
                oooOoo0.OooOoOO(0);
                try {
                    z = C4340OooOooO.DxDJysLV5r(1, oooOoo0, true);
                } catch (ParserException unused) {
                    z = false;
                }
                if (z) {
                    this.streamReader = new C4457OooO0OO();
                } else {
                    oooOoo0.OooOoOO(0);
                    if (C4460OyIbF7L6XB.OooO0O0(oooOoo0)) {
                        this.streamReader = new C4457OooO0OO();
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.output = oooO0oo;
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        C3607eyd3OXAZgV.OooO0o0(this.output);
        if (this.streamReader == null) {
            if (HISPj7KHQ7(oooO0oO)) {
                oooO0oO.resetPeekPosition();
            } else {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", (Throwable) null);
            }
        }
        if (!this.streamReaderInitialized) {
            C4336OooOoO0 track = this.output.track(0, 1);
            this.output.endTracks();
            this.streamReader.eyd3OXAZgV(this.output, track);
            this.streamReaderInitialized = true;
        }
        return this.streamReader.R7N8DF4OVS(oooO0oO, oooOOoo);
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        C4457OooO0OO oooO0OO = this.streamReader;
        if (oooO0OO != null) {
            oooO0OO.OyIbF7L6XB(j, j2);
        }
    }
}
