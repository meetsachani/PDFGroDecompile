package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import oOOO0O0O.o000O.cWbN6pumKk;
import oOOO0O0O.o000O0oO.Wja3o2vx62;
import oOOO0O0O.o000O0oO.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000O0o0.OooO0o0  reason: case insensitive filesystem */
public abstract class C1409OooO0o0 extends OooO0OO {
    public eyd3OXAZgV OoooO = null;
    public final Wja3o2vx62 OoooO0O = new Object();
    private int mMeasuredHeight = 0;
    private int mMeasuredWidth = 0;
    private boolean mNeedsCallFromSolver = false;
    private int mPaddingBottom = 0;
    private int mPaddingEnd = 0;
    private int mPaddingLeft = 0;
    private int mPaddingRight = 0;
    private int mPaddingStart = 0;
    private int mPaddingTop = 0;
    private int mResolvedPaddingLeft = 0;
    private int mResolvedPaddingRight = 0;

    public final void o000000(int i) {
        this.mPaddingStart = i;
        this.mResolvedPaddingLeft = i;
        this.mResolvedPaddingRight = i;
    }

    public final void o000000O(int i) {
        this.mPaddingTop = i;
    }

    public final void o000OOo(int i) {
        this.mPaddingRight = i;
        this.mResolvedPaddingRight = i;
    }

    public final void o00O0O(boolean z) {
        int i = this.mPaddingStart;
        if (i <= 0 && this.mPaddingEnd <= 0) {
            return;
        }
        if (z) {
            this.mResolvedPaddingLeft = this.mPaddingEnd;
            this.mResolvedPaddingRight = i;
            return;
        }
        this.mResolvedPaddingLeft = i;
        this.mResolvedPaddingRight = this.mPaddingEnd;
    }

    public final int o00Oo0() {
        return this.mMeasuredHeight;
    }

    public final int o00Ooo() {
        return this.mMeasuredWidth;
    }

    public final int o00o0O() {
        return this.mPaddingBottom;
    }

    public abstract void o00oO0O(int i, int i2, int i3, int i4);

    public final int o00oO0o() {
        return this.mPaddingTop;
    }

    public final int o00ooo() {
        return this.mResolvedPaddingLeft;
    }

    public final void o0O0O00(int i) {
        this.mPaddingLeft = i;
        this.mResolvedPaddingLeft = i;
    }

    public final void o0OO00O(int i) {
        this.mPaddingBottom = i;
    }

    public final void o0OOO0o(int i, int i2) {
        this.mMeasuredWidth = i;
        this.mMeasuredHeight = i2;
    }

    public final void o0Oo0oo(int i) {
        this.mPaddingLeft = i;
        this.mPaddingTop = i;
        this.mPaddingRight = i;
        this.mPaddingBottom = i;
        this.mPaddingStart = i;
        this.mPaddingEnd = i;
    }

    public final void o0ooOO0(R7N8DF4OVS r7n8df4ovs, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i2) {
        eyd3OXAZgV eyd3oxazgv;
        R7N8DF4OVS r7n8df4ovs2;
        while (true) {
            eyd3oxazgv = this.OoooO;
            if (eyd3oxazgv != null || (r7n8df4ovs2 = this.OooOo) == null) {
                Wja3o2vx62 wja3o2vx62 = this.OoooO0O;
                wja3o2vx62.HISPj7KHQ7 = constraintWidget$DimensionBehaviour;
                wja3o2vx62.Wja3o2vx62 = constraintWidget$DimensionBehaviour2;
                wja3o2vx62.eyd3OXAZgV = i;
                wja3o2vx62.DxDJysLV5r = i2;
                ((cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx62);
                r7n8df4ovs.Oooooo0(wja3o2vx62.BsUTWEAMAI);
                r7n8df4ovs.OoooOOO(wja3o2vx62.R7N8DF4OVS);
                r7n8df4ovs.o000oOoO(wja3o2vx62.SJowARcXwM);
                r7n8df4ovs.Oooo(wja3o2vx62.cWbN6pumKk);
            } else {
                this.OoooO = ((cWbN6pumKk) r7n8df4ovs2).OoooO;
            }
        }
        Wja3o2vx62 wja3o2vx622 = this.OoooO0O;
        wja3o2vx622.HISPj7KHQ7 = constraintWidget$DimensionBehaviour;
        wja3o2vx622.Wja3o2vx62 = constraintWidget$DimensionBehaviour2;
        wja3o2vx622.eyd3OXAZgV = i;
        wja3o2vx622.DxDJysLV5r = i2;
        ((cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx622);
        r7n8df4ovs.Oooooo0(wja3o2vx622.BsUTWEAMAI);
        r7n8df4ovs.OoooOOO(wja3o2vx622.R7N8DF4OVS);
        r7n8df4ovs.o000oOoO(wja3o2vx622.SJowARcXwM);
        r7n8df4ovs.Oooo(wja3o2vx622.cWbN6pumKk);
    }

    public final boolean o0ooOOo() {
        return this.mNeedsCallFromSolver;
    }

    public final void o0ooOoO(boolean z) {
        this.mNeedsCallFromSolver = z;
    }

    public final int oo000o() {
        return this.mResolvedPaddingRight;
    }

    public final void oo0o0Oo(int i) {
        this.mPaddingEnd = i;
    }

    public final void ooOO() {
        for (int i = 0; i < this.OoooO0; i++) {
            R7N8DF4OVS r7n8df4ovs = this.OoooO00[i];
            if (r7n8df4ovs != null) {
                r7n8df4ovs.OoooOoO();
            }
        }
    }
}
