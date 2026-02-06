package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import oOOO0O0O.o000O0.DxDJysLV5r;
import oOOO0O0O.o000O0.SJowARcXwM;
import oOOO0O0O.o000O0.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000O0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1407HISPj7KHQ7 extends OooO0OO {
    private static final boolean USE_RELAX_GONE = false;
    private static final boolean USE_RESOLUTION = true;
    public boolean OoooO0O = false;
    private boolean mAllowsGoneWidget = true;
    private int mBarrierType = 0;
    private int mMargin = 0;

    public final boolean OooOooo() {
        return this.OoooO0O;
    }

    public final boolean Oooo000() {
        return this.OoooO0O;
    }

    public final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r, boolean z) {
        boolean z2;
        int i;
        int i2;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        DxDJysLV5r[] dxDJysLV5rArr = this.OooOo0;
        DxDJysLV5r dxDJysLV5r3 = this.OooOOO0;
        dxDJysLV5rArr[0] = dxDJysLV5r3;
        DxDJysLV5r dxDJysLV5r4 = this.OooOOO;
        int i3 = 2;
        dxDJysLV5rArr[2] = dxDJysLV5r4;
        DxDJysLV5r dxDJysLV5r5 = this.OooOOOO;
        dxDJysLV5rArr[1] = dxDJysLV5r5;
        DxDJysLV5r dxDJysLV5r6 = this.OooOOOo;
        dxDJysLV5rArr[3] = dxDJysLV5r6;
        for (DxDJysLV5r dxDJysLV5r7 : dxDJysLV5rArr) {
            dxDJysLV5r7.R7N8DF4OVS = dxDJysLV5r2.OooO0O0(dxDJysLV5r7);
        }
        int i4 = this.mBarrierType;
        if (i4 >= 0 && i4 < 4) {
            DxDJysLV5r dxDJysLV5r8 = dxDJysLV5rArr[i4];
            if (!this.OoooO0O) {
                o00O0O();
            }
            if (this.OoooO0O) {
                this.OoooO0O = false;
                int i5 = this.mBarrierType;
                if (i5 == 0 || i5 == 1) {
                    dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r3.R7N8DF4OVS, this.OooOoo);
                    dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r5.R7N8DF4OVS, this.OooOoo);
                } else if (i5 == 2 || i5 == 3) {
                    dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r4.R7N8DF4OVS, this.OooOooO);
                    dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r6.R7N8DF4OVS, this.OooOooO);
                }
            } else {
                int i6 = 0;
                while (true) {
                    if (i6 >= this.OoooO0) {
                        z2 = false;
                        break;
                    }
                    R7N8DF4OVS r7n8df4ovs = this.OoooO00[i6];
                    if ((this.mAllowsGoneWidget || r7n8df4ovs.eyd3OXAZgV()) && ((((i2 = this.mBarrierType) == 0 || i2 == 1) && r7n8df4ovs.OooOo0o[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && r7n8df4ovs.OooOOO0.eyd3OXAZgV != null && r7n8df4ovs.OooOOOO.eyd3OXAZgV != null) || ((i2 == 2 || i2 == 3) && r7n8df4ovs.OooOo0o[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && r7n8df4ovs.OooOOO.eyd3OXAZgV != null && r7n8df4ovs.OooOOOo.eyd3OXAZgV != null))) {
                        z2 = true;
                    } else {
                        i6++;
                    }
                }
                z2 = true;
                boolean z3 = dxDJysLV5r3.SJowARcXwM() || dxDJysLV5r5.SJowARcXwM();
                boolean z4 = dxDJysLV5r4.SJowARcXwM() || dxDJysLV5r6.SJowARcXwM();
                int i7 = (z2 || (((i = this.mBarrierType) != 0 || !z3) && ((i != 2 || !z4) && ((i != 1 || !z3) && (i != 3 || !z4))))) ? 4 : 5;
                int i8 = 0;
                while (i8 < this.OoooO0) {
                    R7N8DF4OVS r7n8df4ovs2 = this.OoooO00[i8];
                    if (this.mAllowsGoneWidget || r7n8df4ovs2.eyd3OXAZgV()) {
                        SJowARcXwM OooO0O0 = dxDJysLV5r2.OooO0O0(r7n8df4ovs2.OooOo0[this.mBarrierType]);
                        int i9 = this.mBarrierType;
                        DxDJysLV5r dxDJysLV5r9 = r7n8df4ovs2.OooOo0[i9];
                        dxDJysLV5r9.R7N8DF4OVS = OooO0O0;
                        DxDJysLV5r dxDJysLV5r10 = dxDJysLV5r9.eyd3OXAZgV;
                        int i10 = (dxDJysLV5r10 == null || dxDJysLV5r10.HISPj7KHQ7 != this) ? 0 : dxDJysLV5r9.DxDJysLV5r;
                        if (i9 == 0 || i9 == i3) {
                            Wja3o2vx62 OooO0OO = dxDJysLV5r.OooO0OO();
                            SJowARcXwM OooO0Oo = dxDJysLV5r.OooO0Oo();
                            OooO0Oo.o0000OOo = 0;
                            OooO0OO.BsUTWEAMAI(dxDJysLV5r8.R7N8DF4OVS, OooO0O0, OooO0Oo, this.mMargin - i10);
                            dxDJysLV5r2.eyd3OXAZgV(OooO0OO);
                        } else {
                            Wja3o2vx62 OooO0OO2 = dxDJysLV5r.OooO0OO();
                            SJowARcXwM OooO0Oo2 = dxDJysLV5r.OooO0Oo();
                            OooO0Oo2.o0000OOo = 0;
                            OooO0OO2.DxDJysLV5r(dxDJysLV5r8.R7N8DF4OVS, OooO0O0, OooO0Oo2, this.mMargin + i10);
                            dxDJysLV5r2.eyd3OXAZgV(OooO0OO2);
                        }
                        dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r8.R7N8DF4OVS, OooO0O0, this.mMargin + i10, i7);
                    }
                    i8++;
                    i3 = 2;
                }
                int i11 = this.mBarrierType;
                if (i11 == 0) {
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r5.R7N8DF4OVS, dxDJysLV5r3.R7N8DF4OVS, 0, 8);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r3.R7N8DF4OVS, this.OooOo.OooOOOO.R7N8DF4OVS, 0, 4);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r3.R7N8DF4OVS, this.OooOo.OooOOO0.R7N8DF4OVS, 0, 0);
                } else if (i11 == 1) {
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r3.R7N8DF4OVS, dxDJysLV5r5.R7N8DF4OVS, 0, 8);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r3.R7N8DF4OVS, this.OooOo.OooOOO0.R7N8DF4OVS, 0, 4);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r3.R7N8DF4OVS, this.OooOo.OooOOOO.R7N8DF4OVS, 0, 0);
                } else if (i11 == 2) {
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r6.R7N8DF4OVS, dxDJysLV5r4.R7N8DF4OVS, 0, 8);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r4.R7N8DF4OVS, this.OooOo.OooOOOo.R7N8DF4OVS, 0, 4);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r4.R7N8DF4OVS, this.OooOo.OooOOO.R7N8DF4OVS, 0, 0);
                } else if (i11 == 3) {
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r4.R7N8DF4OVS, dxDJysLV5r6.R7N8DF4OVS, 0, 8);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r4.R7N8DF4OVS, this.OooOo.OooOOO.R7N8DF4OVS, 0, 4);
                    dxDJysLV5r2.BsUTWEAMAI(dxDJysLV5r4.R7N8DF4OVS, this.OooOo.OooOOOo.R7N8DF4OVS, 0, 0);
                }
            }
        }
    }

    public final boolean eyd3OXAZgV() {
        return true;
    }

    public final boolean o00O0O() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.OoooO0;
            if (i4 >= i) {
                break;
            }
            R7N8DF4OVS r7n8df4ovs = this.OoooO00[i4];
            if ((this.mAllowsGoneWidget || r7n8df4ovs.eyd3OXAZgV()) && ((((i2 = this.mBarrierType) == 0 || i2 == 1) && !r7n8df4ovs.OooOooo()) || (((i3 = this.mBarrierType) == 2 || i3 == 3) && !r7n8df4ovs.Oooo000()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.OoooO0; i6++) {
            R7N8DF4OVS r7n8df4ovs2 = this.OoooO00[i6];
            if (this.mAllowsGoneWidget || r7n8df4ovs2.eyd3OXAZgV()) {
                if (!z2) {
                    int i7 = this.mBarrierType;
                    if (i7 == 0) {
                        i5 = r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.LEFT).BsUTWEAMAI();
                    } else if (i7 == 1) {
                        i5 = r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.RIGHT).BsUTWEAMAI();
                    } else if (i7 == 2) {
                        i5 = r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.TOP).BsUTWEAMAI();
                    } else if (i7 == 3) {
                        i5 = r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.BOTTOM).BsUTWEAMAI();
                    }
                    z2 = true;
                }
                int i8 = this.mBarrierType;
                if (i8 == 0) {
                    i5 = Math.min(i5, r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.LEFT).BsUTWEAMAI());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.RIGHT).BsUTWEAMAI());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.TOP).BsUTWEAMAI());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, r7n8df4ovs2.OyIbF7L6XB(ConstraintAnchor$Type.BOTTOM).BsUTWEAMAI());
                }
            }
        }
        int i9 = i5 + this.mMargin;
        int i10 = this.mBarrierType;
        if (i10 == 0 || i10 == 1) {
            OoooO(i9, i9);
        } else {
            OoooOO0(i9, i9);
        }
        this.OoooO0O = true;
        return true;
    }

    public final boolean o00Oo0() {
        return this.mAllowsGoneWidget;
    }

    public final int o00Ooo() {
        return this.mBarrierType;
    }

    public final int o00o0O() {
        return this.mMargin;
    }

    public final void o00oO0O(int i) {
        this.mBarrierType = i;
    }

    public final void o00oO0o(boolean z) {
        this.mAllowsGoneWidget = z;
    }

    public final int o00ooo() {
        int i = this.mBarrierType;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public final void o0ooOO0(int i) {
        this.mMargin = i;
    }

    public final void oo000o() {
        for (int i = 0; i < this.OoooO0; i++) {
            R7N8DF4OVS r7n8df4ovs = this.OoooO00[i];
            if (this.mAllowsGoneWidget || r7n8df4ovs.eyd3OXAZgV()) {
                int i2 = this.mBarrierType;
                if (i2 == 0 || i2 == 1) {
                    r7n8df4ovs.OoooOo0(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    r7n8df4ovs.OoooOo0(1, true);
                }
            }
        }
    }

    public final String toString() {
        String str = "[Barrier] " + OooO0O0() + " {";
        for (int i = 0; i < this.OoooO0; i++) {
            R7N8DF4OVS r7n8df4ovs = this.OoooO00[i];
            if (i > 0) {
                str = C2371HISPj7KHQ7.OyIbF7L6XB(str, ", ");
            }
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(r7n8df4ovs.OooO0O0());
            str = OooOO0O.toString();
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(str, "}");
    }
}
