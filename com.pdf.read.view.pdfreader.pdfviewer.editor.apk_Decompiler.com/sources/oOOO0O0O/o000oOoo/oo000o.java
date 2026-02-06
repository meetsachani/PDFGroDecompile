package oOOO0O0O.o000Oooo;

import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class oo000o {
    public eyd3OXAZgV[] HISPj7KHQ7;
    private final oo0o0Oo mInsets;

    public oo000o() {
        this(new oo0o0Oo());
    }

    public abstract void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv);

    public void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
    }

    public final void HISPj7KHQ7() {
        eyd3OXAZgV[] eyd3oxazgvArr = this.HISPj7KHQ7;
        if (eyd3oxazgvArr != null) {
            eyd3OXAZgV eyd3oxazgv = eyd3oxazgvArr[0];
            eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgvArr[1];
            if (eyd3oxazgv2 == null) {
                eyd3oxazgv2 = this.mInsets.R7N8DF4OVS(2);
            }
            if (eyd3oxazgv == null) {
                eyd3oxazgv = this.mInsets.R7N8DF4OVS(1);
            }
            cWbN6pumKk(eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv, eyd3oxazgv2));
            eyd3OXAZgV eyd3oxazgv3 = this.HISPj7KHQ7[4];
            if (eyd3oxazgv3 != null) {
                R7N8DF4OVS(eyd3oxazgv3);
            }
            eyd3OXAZgV eyd3oxazgv4 = this.HISPj7KHQ7[5];
            if (eyd3oxazgv4 != null) {
                DxDJysLV5r(eyd3oxazgv4);
            }
            eyd3OXAZgV eyd3oxazgv5 = this.HISPj7KHQ7[6];
            if (eyd3oxazgv5 != null) {
                SJowARcXwM(eyd3oxazgv5);
            }
        }
    }

    public void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
    }

    public void SJowARcXwM(eyd3OXAZgV eyd3oxazgv) {
    }

    public abstract oo0o0Oo Wja3o2vx62();

    public abstract void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv);

    public void eyd3OXAZgV(int i, eyd3OXAZgV eyd3oxazgv) {
        char c;
        if (this.HISPj7KHQ7 == null) {
            this.HISPj7KHQ7 = new eyd3OXAZgV[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                eyd3OXAZgV[] eyd3oxazgvArr = this.HISPj7KHQ7;
                if (i2 != 1) {
                    c = 2;
                    if (i2 == 2) {
                        c = 1;
                    } else if (i2 != 4) {
                        c = 8;
                        if (i2 == 8) {
                            c = 3;
                        } else if (i2 == 16) {
                            c = 4;
                        } else if (i2 == 32) {
                            c = 5;
                        } else if (i2 == 64) {
                            c = 6;
                        } else if (i2 == 128) {
                            c = 7;
                        } else if (i2 != 256) {
                            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "type needs to be >= FIRST and <= LAST, type="));
                        }
                    }
                } else {
                    c = 0;
                }
                eyd3oxazgvArr[c] = eyd3oxazgv;
            }
        }
    }

    public oo000o(oo0o0Oo oo0o0oo) {
        this.mInsets = oo0o0oo;
    }
}
