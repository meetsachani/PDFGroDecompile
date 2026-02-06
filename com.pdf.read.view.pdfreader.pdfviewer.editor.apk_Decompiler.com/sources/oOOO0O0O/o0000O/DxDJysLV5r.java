package oOOO0O0O.o0000O;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    private final List<Float> coefficients;
    private final float confidence;

    public DxDJysLV5r(ArrayList arrayList, float f) {
        this.coefficients = arrayList;
        this.confidence = f;
    }

    public final List HISPj7KHQ7() {
        return this.coefficients;
    }

    public final float Wja3o2vx62() {
        return this.confidence;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.coefficients, dxDJysLV5r.coefficients) && Float.valueOf(this.confidence).equals(Float.valueOf(dxDJysLV5r.confidence));
    }

    public final int hashCode() {
        return Float.hashCode(this.confidence) + (this.coefficients.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PolynomialFit(coefficients=");
        sb.append(this.coefficients);
        sb.append(", confidence=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.confidence, ')');
    }
}
