package oOOO0O0O.o00OoO;

import android.util.SparseArray;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00OoO.o00o0O  reason: case insensitive filesystem */
public final class C2448o00o0O {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public boolean OooO00o;
    public boolean OooO0O0;
    public int OooO0OO;
    public long OooO0Oo;
    public int OooO0o0;
    public boolean OyIbF7L6XB;
    public boolean R7N8DF4OVS;
    public boolean SJowARcXwM;
    public int Wja3o2vx62;
    public boolean cWbN6pumKk;
    public int eyd3OXAZgV;
    private SparseArray<Object> mData;

    public final void HISPj7KHQ7(int i) {
        if ((this.DxDJysLV5r & i) == 0) {
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.DxDJysLV5r));
        }
    }

    public final int Wja3o2vx62() {
        return this.cWbN6pumKk ? this.Wja3o2vx62 - this.eyd3OXAZgV : this.BsUTWEAMAI;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State{mTargetPosition=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", mData=");
        sb.append(this.mData);
        sb.append(", mItemCount=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", mIsMeasuring=");
        sb.append(this.OyIbF7L6XB);
        sb.append(", mPreviousLayoutItemCount=");
        sb.append(this.Wja3o2vx62);
        sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", mStructureChanged=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", mInPreLayout=");
        sb.append(this.cWbN6pumKk);
        sb.append(", mRunSimpleAnimations=");
        sb.append(this.OooO00o);
        sb.append(", mRunPredictiveAnimations=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.OooO0O0, '}');
    }
}
