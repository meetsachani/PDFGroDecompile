package com.bytedance.sdk.openadsdk.YWK;

import java.util.ArrayList;
import java.util.List;

public class vDE {
    public static int EM = 2;
    public static int Eq = 1;
    public static int Is = -1;
    public static int eV = 3;
    public static int vDE;
    private long Da = 0;
    private final List<Eq> VH = new ArrayList();
    private long bTR = 0;
    private long nO = 0;
    private int rJU = Is;

    public void EM(long j) {
        int i = this.rJU;
        if (i != Is && i == EM) {
            this.rJU = Eq;
            this.VH.add(new Eq(this.nO, j));
            this.nO = 0;
        }
    }

    public void Eq(long j) {
        int i;
        int i2 = this.rJU;
        if (i2 != Is && i2 != (i = EM) && i2 != eV) {
            this.rJU = i;
            this.nO = j;
        }
    }

    public void Is(long j) {
        this.rJU = vDE;
        this.bTR = j;
    }

    public void vDE(long j) {
        int i;
        int i2 = this.rJU;
        if (i2 != Is && i2 != (i = eV)) {
            this.rJU = i;
            this.Da = j;
        }
    }

    public long Is(long j, long j2) {
        long j3;
        long j4;
        long vDE2;
        long j5 = this.Da;
        if (j5 != 0 && j > j5) {
            return 0;
        }
        int i = 0;
        for (Eq next : this.VH) {
            if (next.vDE() > j) {
                if (j < next.Is()) {
                    j4 = (long) i;
                    vDE2 = next.vDE() - next.Is();
                } else {
                    j4 = (long) i;
                    vDE2 = next.vDE() - j;
                }
                i = (int) (vDE2 + j4);
            }
        }
        long j6 = this.bTR;
        if (j6 < j) {
            long j7 = this.nO;
            if (j7 == 0) {
                j7 = this.Da;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0;
            }
            return (j7 - j) - ((long) i);
        }
        long j8 = this.nO;
        if (j8 == 0) {
            j8 = this.Da;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0;
        }
        return (j8 - j6) - ((long) i);
        return j3 - ((long) i);
    }

    public int Is() {
        return this.rJU;
    }
}
