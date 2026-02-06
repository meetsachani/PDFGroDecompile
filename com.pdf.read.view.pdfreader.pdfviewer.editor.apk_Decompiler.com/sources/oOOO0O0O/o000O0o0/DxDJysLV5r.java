package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o000O0.SJowARcXwM;
import oOOO0O0O.o000O0oO.OooO0OO;
import oOOO0O0O.o000O0oO.OyIbF7L6XB;

public final class DxDJysLV5r {
    private static final boolean ALLOW_BINARY = false;
    private static final int UNSET_GONE_MARGIN = Integer.MIN_VALUE;
    public int BsUTWEAMAI = Integer.MIN_VALUE;
    public int DxDJysLV5r = 0;
    public final R7N8DF4OVS HISPj7KHQ7;
    public SJowARcXwM R7N8DF4OVS;
    public final ConstraintAnchor$Type Wja3o2vx62;
    public DxDJysLV5r eyd3OXAZgV;
    private HashSet<DxDJysLV5r> mDependents = null;
    private int mFinalValue;
    private boolean mHasFinalValue;

    public DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, ConstraintAnchor$Type constraintAnchor$Type) {
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = constraintAnchor$Type;
    }

    public final int BsUTWEAMAI() {
        if (!this.mHasFinalValue) {
            return 0;
        }
        return this.mFinalValue;
    }

    public final HashSet DxDJysLV5r() {
        return this.mDependents;
    }

    public final void HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, int i) {
        Wja3o2vx62(dxDJysLV5r, i, Integer.MIN_VALUE, false);
    }

    public final boolean OooO00o() {
        return this.mHasFinalValue;
    }

    public final boolean OooO0O0() {
        return this.eyd3OXAZgV != null;
    }

    public final boolean OooO0OO(DxDJysLV5r dxDJysLV5r) {
        boolean z = false;
        if (dxDJysLV5r == null) {
            return false;
        }
        ConstraintAnchor$Type constraintAnchor$Type = this.Wja3o2vx62;
        R7N8DF4OVS r7n8df4ovs = dxDJysLV5r.HISPj7KHQ7;
        ConstraintAnchor$Type constraintAnchor$Type2 = dxDJysLV5r.Wja3o2vx62;
        if (constraintAnchor$Type2 == constraintAnchor$Type) {
            return constraintAnchor$Type != ConstraintAnchor$Type.BASELINE || (r7n8df4ovs.OooOOo() && this.HISPj7KHQ7.OooOOo());
        }
        switch (constraintAnchor$Type.ordinal()) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z2 = constraintAnchor$Type2 == ConstraintAnchor$Type.LEFT || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT;
                if (!(r7n8df4ovs instanceof OooO0O0)) {
                    return z2;
                }
                if (z2 || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_X) {
                    z = true;
                }
                return z;
            case 2:
            case 4:
                boolean z3 = constraintAnchor$Type2 == ConstraintAnchor$Type.TOP || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM;
                if (!(r7n8df4ovs instanceof OooO0O0)) {
                    return z3;
                }
                if (z3 || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_Y) {
                    z = true;
                }
                return z;
            case 5:
                return (constraintAnchor$Type2 == ConstraintAnchor$Type.LEFT || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT) ? false : true;
            case 6:
                return (constraintAnchor$Type2 == ConstraintAnchor$Type.BASELINE || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_X || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final void OooO0Oo() {
        HashSet<DxDJysLV5r> hashSet;
        DxDJysLV5r dxDJysLV5r = this.eyd3OXAZgV;
        if (!(dxDJysLV5r == null || (hashSet = dxDJysLV5r.mDependents) == null)) {
            hashSet.remove(this);
            if (this.eyd3OXAZgV.mDependents.size() == 0) {
                this.eyd3OXAZgV.mDependents = null;
            }
        }
        this.mDependents = null;
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = 0;
        this.BsUTWEAMAI = Integer.MIN_VALUE;
        this.mHasFinalValue = false;
        this.mFinalValue = 0;
    }

    public final void OooO0o() {
        SJowARcXwM sJowARcXwM = this.R7N8DF4OVS;
        if (sJowARcXwM == null) {
            this.R7N8DF4OVS = new SJowARcXwM(SolverVariable$Type.UNRESTRICTED);
        } else {
            sJowARcXwM.DxDJysLV5r();
        }
    }

    public final void OooO0o0() {
        this.mHasFinalValue = false;
        this.mFinalValue = 0;
    }

    public final void OooO0oO(int i) {
        this.mFinalValue = i;
        this.mHasFinalValue = true;
    }

    public final boolean OyIbF7L6XB() {
        HashSet<DxDJysLV5r> hashSet = this.mDependents;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = r3.eyd3OXAZgV;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int R7N8DF4OVS() {
        /*
            r3 = this;
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r3.HISPj7KHQ7
            int r0 = r0.OooOOO()
            r1 = 8
            if (r0 != r1) goto L_0x000c
            r0 = 0
            return r0
        L_0x000c:
            int r0 = r3.BsUTWEAMAI
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L_0x0021
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r3.eyd3OXAZgV
            if (r0 == 0) goto L_0x0021
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r0.HISPj7KHQ7
            int r0 = r0.OooOOO()
            if (r0 != r1) goto L_0x0021
            int r0 = r3.BsUTWEAMAI
            return r0
        L_0x0021:
            int r0 = r3.DxDJysLV5r
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0o0.DxDJysLV5r.R7N8DF4OVS():int");
    }

    public final boolean SJowARcXwM() {
        HashSet<DxDJysLV5r> hashSet = this.mDependents;
        if (hashSet == null) {
            return false;
        }
        Iterator<DxDJysLV5r> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (it2.next().cWbN6pumKk().OooO0O0()) {
                return true;
            }
        }
        return false;
    }

    public final boolean Wja3o2vx62(DxDJysLV5r dxDJysLV5r, int i, int i2, boolean z) {
        if (dxDJysLV5r == null) {
            OooO0Oo();
            return true;
        } else if (!z && !OooO0OO(dxDJysLV5r)) {
            return false;
        } else {
            this.eyd3OXAZgV = dxDJysLV5r;
            if (dxDJysLV5r.mDependents == null) {
                dxDJysLV5r.mDependents = new HashSet<>();
            }
            HashSet<DxDJysLV5r> hashSet = this.eyd3OXAZgV.mDependents;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.DxDJysLV5r = i;
            this.BsUTWEAMAI = i2;
            return true;
        }
    }

    public final DxDJysLV5r cWbN6pumKk() {
        ConstraintAnchor$Type constraintAnchor$Type = this.Wja3o2vx62;
        int ordinal = constraintAnchor$Type.ordinal();
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        switch (ordinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return r7n8df4ovs.OooOOOO;
            case 2:
                return r7n8df4ovs.OooOOOo;
            case 3:
                return r7n8df4ovs.OooOOO0;
            case 4:
                return r7n8df4ovs.OooOOO;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final void eyd3OXAZgV(int i, ArrayList arrayList, OooO0OO oooO0OO) {
        HashSet<DxDJysLV5r> hashSet = this.mDependents;
        if (hashSet != null) {
            Iterator<DxDJysLV5r> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                OyIbF7L6XB.HISPj7KHQ7(it2.next().HISPj7KHQ7, i, arrayList, oooO0OO);
            }
        }
    }

    public final String toString() {
        return this.HISPj7KHQ7.OooO0O0() + ":" + this.Wja3o2vx62.toString();
    }
}
