package oOOO0O0O.o00OO0OO;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk {
    private static final int CAPTURE_PATTERN = 1332176723;
    private static final int CAPTURE_PATTERN_SIZE = 4;
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public final int[] R7N8DF4OVS = new int[255];
    public long Wja3o2vx62;
    public int eyd3OXAZgV;
    private final C1913OooOOOo scratch = new C1913OooOOOo(255);

    public final boolean HISPj7KHQ7(C2187OooOOo0 oooOOo0, boolean z) {
        boolean z2;
        boolean z3;
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = 0;
        this.eyd3OXAZgV = 0;
        this.DxDJysLV5r = 0;
        this.BsUTWEAMAI = 0;
        this.scratch.OooOoOO(27);
        try {
            z2 = oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (!z2 || this.scratch.OooOo00() != 1332176723) {
            return false;
        }
        if (this.scratch.OooOOo() == 0) {
            this.HISPj7KHQ7 = this.scratch.OooOOo();
            this.Wja3o2vx62 = this.scratch.OooO0oO();
            this.scratch.OooO();
            this.scratch.OooO();
            this.scratch.OooO();
            int OooOOo = this.scratch.OooOOo();
            this.eyd3OXAZgV = OooOOo;
            this.DxDJysLV5r = OooOOo + 27;
            this.scratch.OooOoOO(OooOOo);
            try {
                z3 = oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, this.eyd3OXAZgV, z);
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
                int OooOOo2 = this.scratch.OooOOo();
                this.R7N8DF4OVS[i] = OooOOo2;
                this.BsUTWEAMAI += OooOOo2;
            }
            return true;
        } else if (z) {
            return false;
        } else {
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
    }

    public final boolean Wja3o2vx62(C2187OooOOo0 oooOOo0, long j) {
        int i;
        boolean z;
        C8253OooO0Oo.OooO0oo(oooOOo0.getPosition() == oooOOo0.getPeekPosition());
        this.scratch.OooOoOO(4);
        while (true) {
            i = (j > -1 ? 1 : (j == -1 ? 0 : -1));
            if (i != 0 && oooOOo0.getPosition() + 4 >= j) {
                break;
            }
            try {
                z = oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            this.scratch.OooOooO(0);
            if (this.scratch.OooOo00() == 1332176723) {
                oooOOo0.resetPeekPosition();
                return true;
            }
            oooOOo0.skipFully(1);
        }
        do {
            if ((i != 0 && oooOOo0.getPosition() >= j) || oooOOo0.skip(1) == -1) {
                return false;
            }
            break;
        } while (oooOOo0.skip(1) == -1);
        return false;
    }
}
