package oOOO0O0O.o0OOoOo0;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4464cWbN6pumKk {
    private static final int CAPTURE_PATTERN = 1332176723;
    private static final int CAPTURE_PATTERN_SIZE = 4;
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public final int[] R7N8DF4OVS = new int[255];
    public long Wja3o2vx62;
    public int eyd3OXAZgV;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(255);

    public final boolean HISPj7KHQ7(C4318OooO0oO oooO0oO, boolean z) {
        boolean z2;
        boolean z3;
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = 0;
        this.eyd3OXAZgV = 0;
        this.DxDJysLV5r = 0;
        this.BsUTWEAMAI = 0;
        this.scratch.OooOo(27);
        try {
            z2 = oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (!z2 || this.scratch.OooOOo() != 1332176723) {
            return false;
        }
        if (this.scratch.OooOOOo() == 0) {
            this.HISPj7KHQ7 = this.scratch.OooOOOo();
            this.Wja3o2vx62 = this.scratch.OooO0o0();
            this.scratch.OooO0oO();
            this.scratch.OooO0oO();
            this.scratch.OooO0oO();
            int OooOOOo = this.scratch.OooOOOo();
            this.eyd3OXAZgV = OooOOOo;
            this.DxDJysLV5r = OooOOOo + 27;
            this.scratch.OooOo(OooOOOo);
            try {
                z3 = oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, this.eyd3OXAZgV, z);
            } catch (EOFException e2) {
                if (z) {
                    z3 = false;
                } else {
                    throw e2;
                }
            }
            if (!z3) {
                return false;
            }
            for (int i = 0; i < this.eyd3OXAZgV; i++) {
                int OooOOOo2 = this.scratch.OooOOOo();
                this.R7N8DF4OVS[i] = OooOOOo2;
                this.BsUTWEAMAI += OooOOOo2;
            }
            return true;
        } else if (z) {
            return false;
        } else {
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
    }

    public final boolean Wja3o2vx62(C4318OooO0oO oooO0oO, long j) {
        int i;
        boolean z;
        C3607eyd3OXAZgV.OooO00o(oooO0oO.getPosition() == oooO0oO.getPeekPosition());
        this.scratch.OooOo(4);
        while (true) {
            i = (j > -1 ? 1 : (j == -1 ? 0 : -1));
            if (i != 0 && oooO0oO.getPosition() + 4 >= j) {
                break;
            }
            try {
                z = oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            this.scratch.OooOoOO(0);
            if (this.scratch.OooOOo() == 1332176723) {
                oooO0oO.resetPeekPosition();
                return true;
            }
            oooO0oO.skipFully(1);
        }
        do {
            if ((i != 0 && oooO0oO.getPosition() >= j) || oooO0oO.skip(1) == -1) {
                return false;
            }
            break;
        } while (oooO0oO.skip(1) == -1);
        return false;
    }
}
