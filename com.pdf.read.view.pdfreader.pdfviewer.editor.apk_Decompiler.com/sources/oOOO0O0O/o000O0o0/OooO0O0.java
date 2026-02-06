package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import oOOO0O0O.o000O0.DxDJysLV5r;
import oOOO0O0O.o000O0.SJowARcXwM;
import oOOO0O0O.o000O0.Wja3o2vx62;

public final class OooO0O0 extends R7N8DF4OVS {
    public int OoooO0 = -1;
    public float OoooO00 = -1.0f;
    public int OoooO0O = -1;
    private DxDJysLV5r mAnchor = this.OooOOO;
    private int mMinimumPosition;
    private int mOrientation;
    private boolean mResolved;

    public OooO0O0() {
        this.mOrientation = 0;
        this.mMinimumPosition = 0;
        this.OooOo0O.clear();
        this.OooOo0O.add(this.mAnchor);
        int length = this.OooOo0.length;
        for (int i = 0; i < length; i++) {
            this.OooOo0[i] = this.mAnchor;
        }
    }

    public final boolean OooOooo() {
        return this.mResolved;
    }

    public final boolean Oooo000() {
        return this.mResolved;
    }

    public final void Ooooooo(DxDJysLV5r dxDJysLV5r, boolean z) {
        if (this.OooOo != null) {
            DxDJysLV5r dxDJysLV5r2 = this.mAnchor;
            dxDJysLV5r.getClass();
            int OooO0o0 = DxDJysLV5r.OooO0o0(dxDJysLV5r2);
            if (this.mOrientation == 1) {
                this.OooOoo = OooO0o0;
                this.OooOooO = 0;
                OoooOOO(this.OooOo.OooO0Oo());
                Oooooo0(0);
                return;
            }
            this.OooOoo = 0;
            this.OooOooO = OooO0o0;
            Oooooo0(this.OooOo.OooOOOO());
            OoooOOO(0);
        }
    }

    public final DxDJysLV5r OyIbF7L6XB(ConstraintAnchor$Type constraintAnchor$Type) {
        int i = OooO00o.HISPj7KHQ7[constraintAnchor$Type.ordinal()];
        if (i == 1 || i == 2) {
            if (this.mOrientation == 1) {
                return this.mAnchor;
            }
            return null;
        } else if ((i == 3 || i == 4) && this.mOrientation == 0) {
            return this.mAnchor;
        } else {
            return null;
        }
    }

    public final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r, boolean z) {
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.OooOo;
        if (cwbn6pumkk != null) {
            DxDJysLV5r OyIbF7L6XB = cwbn6pumkk.OyIbF7L6XB(ConstraintAnchor$Type.LEFT);
            DxDJysLV5r OyIbF7L6XB2 = cwbn6pumkk.OyIbF7L6XB(ConstraintAnchor$Type.RIGHT);
            R7N8DF4OVS r7n8df4ovs = this.OooOo;
            boolean z2 = true;
            boolean z3 = r7n8df4ovs != null && r7n8df4ovs.OooOo0o[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (this.mOrientation == 0) {
                OyIbF7L6XB = cwbn6pumkk.OyIbF7L6XB(ConstraintAnchor$Type.TOP);
                OyIbF7L6XB2 = cwbn6pumkk.OyIbF7L6XB(ConstraintAnchor$Type.BOTTOM);
                R7N8DF4OVS r7n8df4ovs2 = this.OooOo;
                if (r7n8df4ovs2 == null || r7n8df4ovs2.OooOo0o[1] != ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                    z2 = false;
                }
                z3 = z2;
            }
            if (this.mResolved && this.mAnchor.OooO00o()) {
                SJowARcXwM OooO0O0 = dxDJysLV5r.OooO0O0(this.mAnchor);
                dxDJysLV5r.DxDJysLV5r(OooO0O0, this.mAnchor.BsUTWEAMAI());
                if (this.OoooO0 != -1) {
                    if (z3) {
                        dxDJysLV5r.R7N8DF4OVS(dxDJysLV5r.OooO0O0(OyIbF7L6XB2), OooO0O0, 0, 5);
                    }
                } else if (this.OoooO0O != -1 && z3) {
                    SJowARcXwM OooO0O02 = dxDJysLV5r.OooO0O0(OyIbF7L6XB2);
                    dxDJysLV5r.R7N8DF4OVS(OooO0O0, dxDJysLV5r.OooO0O0(OyIbF7L6XB), 0, 5);
                    dxDJysLV5r.R7N8DF4OVS(OooO0O02, OooO0O0, 0, 5);
                }
                this.mResolved = false;
            } else if (this.OoooO0 != -1) {
                SJowARcXwM OooO0O03 = dxDJysLV5r.OooO0O0(this.mAnchor);
                dxDJysLV5r.BsUTWEAMAI(OooO0O03, dxDJysLV5r.OooO0O0(OyIbF7L6XB), this.OoooO0, 8);
                if (z3) {
                    dxDJysLV5r.R7N8DF4OVS(dxDJysLV5r.OooO0O0(OyIbF7L6XB2), OooO0O03, 0, 5);
                }
            } else if (this.OoooO0O != -1) {
                SJowARcXwM OooO0O04 = dxDJysLV5r.OooO0O0(this.mAnchor);
                SJowARcXwM OooO0O05 = dxDJysLV5r.OooO0O0(OyIbF7L6XB2);
                dxDJysLV5r.BsUTWEAMAI(OooO0O04, OooO0O05, -this.OoooO0O, 8);
                if (z3) {
                    dxDJysLV5r.R7N8DF4OVS(OooO0O04, dxDJysLV5r.OooO0O0(OyIbF7L6XB), 0, 5);
                    dxDJysLV5r.R7N8DF4OVS(OooO0O05, OooO0O04, 0, 5);
                }
            } else if (this.OoooO00 != -1.0f) {
                SJowARcXwM OooO0O06 = dxDJysLV5r.OooO0O0(this.mAnchor);
                SJowARcXwM OooO0O07 = dxDJysLV5r.OooO0O0(OyIbF7L6XB2);
                float f = this.OoooO00;
                Wja3o2vx62 OooO0OO = dxDJysLV5r.OooO0OO();
                OooO0OO.DxDJysLV5r.OooO00o(OooO0O06, -1.0f);
                OooO0OO.DxDJysLV5r.OooO00o(OooO0O07, f);
                dxDJysLV5r.eyd3OXAZgV(OooO0OO);
            }
        }
    }

    public final boolean eyd3OXAZgV() {
        return true;
    }

    public final void o00O0O(int i) {
        this.mAnchor.OooO0oO(i);
        this.mResolved = true;
    }

    public final void o00Oo0(int i) {
        if (this.mOrientation != i) {
            this.mOrientation = i;
            ArrayList arrayList = this.OooOo0O;
            arrayList.clear();
            if (this.mOrientation == 1) {
                this.mAnchor = this.OooOOO0;
            } else {
                this.mAnchor = this.OooOOO;
            }
            arrayList.add(this.mAnchor);
            DxDJysLV5r[] dxDJysLV5rArr = this.OooOo0;
            int length = dxDJysLV5rArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                dxDJysLV5rArr[i2] = this.mAnchor;
            }
        }
    }

    public final DxDJysLV5r o0OoOo0() {
        return this.mAnchor;
    }

    public final int ooOO() {
        return this.mOrientation;
    }
}
