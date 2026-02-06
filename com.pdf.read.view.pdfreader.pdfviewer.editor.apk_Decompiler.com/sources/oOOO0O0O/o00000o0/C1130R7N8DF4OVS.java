package oOOO0O0O.o00000o0;

import androidx.compose.ui.graphics.colorspace.Wja3o2vx62;
import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o00000o0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1130R7N8DF4OVS extends C1133cWbN6pumKk {
    private final Wja3o2vx62 mDestination;
    private final Wja3o2vx62 mSource;
    private final float[] mTransform;

    public C1130R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622, int i) {
        super(wja3o2vx62, wja3o2vx622, wja3o2vx62, wja3o2vx622, i, (float[]) null);
        float[] fArr;
        this.mSource = wja3o2vx62;
        this.mDestination = wja3o2vx622;
        if (C8259OooOO0O.OooOO0(wja3o2vx62.OooO(), wja3o2vx622.OooO())) {
            fArr = C8259OooOO0O.OoooOo0(wja3o2vx622.OooO0o0(), wja3o2vx62.OooO0oo());
        } else {
            float[] OooO0oo = wja3o2vx62.OooO0oo();
            float[] OooO0o0 = wja3o2vx622.OooO0o0();
            float[] eyd3OXAZgV = wja3o2vx62.OooO().eyd3OXAZgV();
            float[] eyd3OXAZgV2 = wja3o2vx622.OooO().eyd3OXAZgV();
            if (!C8259OooOO0O.OooOO0(wja3o2vx62.OooO(), C1131SJowARcXwM.Wja3o2vx62())) {
                float[] Wja3o2vx62 = C1132Wja3o2vx62.Bradford.Wja3o2vx62();
                float[] eyd3OXAZgV3 = C1131SJowARcXwM.eyd3OXAZgV();
                float[] copyOf = Arrays.copyOf(eyd3OXAZgV3, eyd3OXAZgV3.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                OooO0oo = C8259OooOO0O.OoooOo0(C8259OooOO0O.OooO0oO(Wja3o2vx62, eyd3OXAZgV, copyOf), wja3o2vx62.OooO0oo());
            }
            if (!C8259OooOO0O.OooOO0(wja3o2vx622.OooO(), C1131SJowARcXwM.Wja3o2vx62())) {
                float[] Wja3o2vx622 = C1132Wja3o2vx62.Bradford.Wja3o2vx62();
                float[] eyd3OXAZgV4 = C1131SJowARcXwM.eyd3OXAZgV();
                float[] copyOf2 = Arrays.copyOf(eyd3OXAZgV4, eyd3OXAZgV4.length);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, size)");
                OooO0o0 = C8259OooOO0O.Oooo0oO(C8259OooOO0O.OoooOo0(C8259OooOO0O.OooO0oO(Wja3o2vx622, eyd3OXAZgV2, copyOf2), wja3o2vx622.OooO0oo()));
            }
            if (i == OooO0O0.Absolute) {
                OooO0oo = C8259OooOO0O.OoooOoO(new float[]{eyd3OXAZgV[0] / eyd3OXAZgV2[0], eyd3OXAZgV[1] / eyd3OXAZgV2[1], eyd3OXAZgV[2] / eyd3OXAZgV2[2]}, OooO0oo);
            }
            fArr = C8259OooOO0O.OoooOo0(OooO0o0, OooO0oo);
        }
        this.mTransform = fArr;
    }

    public final void HISPj7KHQ7(float[] fArr) {
        fArr[0] = (float) ((Number) this.mSource.OooO0OO().invoke(Double.valueOf((double) fArr[0]))).doubleValue();
        fArr[1] = (float) ((Number) this.mSource.OooO0OO().invoke(Double.valueOf((double) fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) this.mSource.OooO0OO().invoke(Double.valueOf((double) fArr[2]))).doubleValue();
        C8259OooOO0O.OoooOoo(this.mTransform, fArr);
        fArr[0] = (float) ((Number) this.mDestination.OooO0o().invoke(Double.valueOf((double) fArr[0]))).doubleValue();
        fArr[1] = (float) ((Number) this.mDestination.OooO0o().invoke(Double.valueOf((double) fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) this.mDestination.OooO0o().invoke(Double.valueOf((double) fArr[2]))).doubleValue();
    }
}
