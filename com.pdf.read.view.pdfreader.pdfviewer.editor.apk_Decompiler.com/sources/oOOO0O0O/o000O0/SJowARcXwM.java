package oOOO0O0O.o000O0;

import androidx.constraintlayout.core.SolverVariable$Type;
import java.util.Arrays;

public final class SJowARcXwM implements Comparable {
    private static final boolean DO_NOT_USE = false;
    private static final boolean INTERNAL_DEBUG = false;
    private static final boolean VAR_USE_HASH = false;
    private static int sUniqueConstantId = 1;
    private static int sUniqueErrorId = 1;
    private static int sUniqueId = 1;
    private static int sUniqueSlackId = 1;
    private static int sUniqueUnrestrictedId = 1;
    private String mName;
    public int o0000OO = -1;
    public boolean o0000OO0;
    public int o0000OOO = -1;
    public int o0000OOo = 0;
    public boolean o0000Oo = false;
    public float o0000Oo0;
    public final float[] o0000OoO = new float[9];
    public int o0000o = 0;
    public final float[] o0000o0 = new float[9];
    public SolverVariable$Type o0000o0O;
    public Wja3o2vx62[] o0000o0o = new Wja3o2vx62[16];
    public int o0000oO0 = 0;

    public SJowARcXwM(SolverVariable$Type solverVariable$Type) {
        this.o0000o0O = solverVariable$Type;
    }

    public static void Wja3o2vx62() {
        sUniqueErrorId++;
    }

    public final void BsUTWEAMAI(DxDJysLV5r dxDJysLV5r, float f) {
        this.o0000Oo0 = f;
        this.o0000Oo = true;
        int i = this.o0000o;
        this.o0000OOO = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.o0000o0o[i2].SJowARcXwM(dxDJysLV5r, this, false);
        }
        this.o0000o = 0;
    }

    public final void DxDJysLV5r() {
        this.mName = null;
        this.o0000o0O = SolverVariable$Type.UNKNOWN;
        this.o0000OOo = 0;
        this.o0000OO = -1;
        this.o0000OOO = -1;
        this.o0000Oo0 = 0.0f;
        this.o0000Oo = false;
        int i = this.o0000o;
        for (int i2 = 0; i2 < i; i2++) {
            this.o0000o0o[i2] = null;
        }
        this.o0000o = 0;
        this.o0000oO0 = 0;
        this.o0000OO0 = false;
        Arrays.fill(this.o0000o0, 0.0f);
    }

    public final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        int i = 0;
        while (true) {
            int i2 = this.o0000o;
            if (i >= i2) {
                Wja3o2vx62[] wja3o2vx62Arr = this.o0000o0o;
                if (i2 >= wja3o2vx62Arr.length) {
                    this.o0000o0o = (Wja3o2vx62[]) Arrays.copyOf(wja3o2vx62Arr, wja3o2vx62Arr.length * 2);
                }
                Wja3o2vx62[] wja3o2vx62Arr2 = this.o0000o0o;
                int i3 = this.o0000o;
                wja3o2vx62Arr2[i3] = wja3o2vx62;
                this.o0000o = i3 + 1;
                return;
            } else if (this.o0000o0o[i] != wja3o2vx62) {
                i++;
            } else {
                return;
            }
        }
    }

    public final void R7N8DF4OVS(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        int i = this.o0000o;
        for (int i2 = 0; i2 < i; i2++) {
            this.o0000o0o[i2].OyIbF7L6XB(dxDJysLV5r, wja3o2vx62, false);
        }
        this.o0000o = 0;
    }

    public final int compareTo(Object obj) {
        return this.o0000OO - ((SJowARcXwM) obj).o0000OO;
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        int i = this.o0000o;
        int i2 = 0;
        while (i2 < i) {
            if (this.o0000o0o[i2] == wja3o2vx62) {
                while (i2 < i - 1) {
                    Wja3o2vx62[] wja3o2vx62Arr = this.o0000o0o;
                    int i3 = i2 + 1;
                    wja3o2vx62Arr[i2] = wja3o2vx62Arr[i3];
                    i2 = i3;
                }
                this.o0000o--;
                return;
            }
            i2++;
        }
    }

    public final String toString() {
        if (this.mName != null) {
            return "" + this.mName;
        }
        return "" + this.o0000OO;
    }
}
