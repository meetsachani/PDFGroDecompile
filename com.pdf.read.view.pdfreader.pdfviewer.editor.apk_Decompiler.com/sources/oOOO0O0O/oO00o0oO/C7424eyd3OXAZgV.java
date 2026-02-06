package oOOO0O0O.oO00o0Oo;

import com.ironsource.d9;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oO00o0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7424eyd3OXAZgV implements Cloneable {
    private static final float MAX_FLOAT_VALUE = Float.MAX_VALUE;
    private float[] single;

    public C7424eyd3OXAZgV(AffineTransform affineTransform) {
        float[] fArr = new float[9];
        this.single = fArr;
        fArr[0] = (float) affineTransform.getScaleX();
        this.single[1] = (float) affineTransform.getShearY();
        this.single[3] = (float) affineTransform.getShearX();
        this.single[4] = (float) affineTransform.getScaleY();
        this.single[6] = (float) affineTransform.getTranslateX();
        this.single[7] = (float) affineTransform.getTranslateY();
        this.single[8] = 1.0f;
    }

    public final AffineTransform HISPj7KHQ7() {
        float[] fArr = this.single;
        return new AffineTransform(fArr[0], fArr[1], fArr[3], fArr[4], fArr[6], fArr[7]);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO00o0Oo.eyd3OXAZgV] */
    public final Object clone() {
        ? obj = new Object();
        obj.single = (float[]) this.single.clone();
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7424eyd3OXAZgV.class == obj.getClass()) {
            return Arrays.equals(this.single, ((C7424eyd3OXAZgV) obj).single);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.single);
    }

    public final String toString() {
        return d9.i.d + this.single[0] + "," + this.single[1] + "," + this.single[3] + "," + this.single[4] + "," + this.single[6] + "," + this.single[7] + d9.i.e;
    }
}
