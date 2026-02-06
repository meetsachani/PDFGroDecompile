package androidx.compose.ui.layout;

import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements C1178OooOO0o {
    private final OooO0O0 measurable;
    private final MeasuringIntrinsics$IntrinsicMinMax minMax;
    private final MeasuringIntrinsics$IntrinsicWidthHeight widthHeight;

    public cWbN6pumKk(OooO0O0 oooO0O0, MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax, MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight) {
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        C8255OooO0o0.OooOOO0(measuringIntrinsics$IntrinsicMinMax, "minMax");
        C8255OooO0o0.OooOOO0(measuringIntrinsics$IntrinsicWidthHeight, "widthHeight");
        this.measurable = oooO0O0;
        this.minMax = measuringIntrinsics$IntrinsicMinMax;
        this.widthHeight = measuringIntrinsics$IntrinsicWidthHeight;
    }

    public final int BsUTWEAMAI(int i) {
        return this.measurable.BsUTWEAMAI(i);
    }

    public final int DxDJysLV5r(int i) {
        return this.measurable.DxDJysLV5r(i);
    }

    public final int HISPj7KHQ7(int i) {
        return this.measurable.HISPj7KHQ7(i);
    }

    public final Object Wja3o2vx62() {
        return this.measurable.Wja3o2vx62();
    }

    public final C1186OooOoO cWbN6pumKk(long j) {
        if (this.widthHeight == MeasuringIntrinsics$IntrinsicWidthHeight.Width) {
            return new OyIbF7L6XB(this.minMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? this.measurable.BsUTWEAMAI(C1483HISPj7KHQ7.SJowARcXwM(j)) : this.measurable.DxDJysLV5r(C1483HISPj7KHQ7.SJowARcXwM(j)), C1483HISPj7KHQ7.SJowARcXwM(j), 1);
        }
        return new OyIbF7L6XB(C1483HISPj7KHQ7.OyIbF7L6XB(j), this.minMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? this.measurable.HISPj7KHQ7(C1483HISPj7KHQ7.OyIbF7L6XB(j)) : this.measurable.eyd3OXAZgV(C1483HISPj7KHQ7.OyIbF7L6XB(j)), 1);
    }

    public final int eyd3OXAZgV(int i) {
        return this.measurable.eyd3OXAZgV(i);
    }
}
