package oOOO0O0O.o000Ooo;

/* renamed from: oOOO0O0O.o000Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1482DxDJysLV5r implements Comparable {
    /* access modifiers changed from: private */
    public static final float Hairline = 0.0f;
    private static final float Infinity = Float.POSITIVE_INFINITY;
    /* access modifiers changed from: private */
    public static final float Unspecified = Float.NaN;
    private final float value;

    public /* synthetic */ C1482DxDJysLV5r(float f) {
        this.value = f;
    }

    public static String DxDJysLV5r(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    public static final boolean eyd3OXAZgV(float f, float f2) {
        return Float.valueOf(f).equals(Float.valueOf(f2));
    }

    public final /* synthetic */ float BsUTWEAMAI() {
        return this.value;
    }

    public final int compareTo(Object obj) {
        return Float.compare(this.value, ((C1482DxDJysLV5r) obj).value);
    }

    public final boolean equals(Object obj) {
        float f = this.value;
        if (!(obj instanceof C1482DxDJysLV5r)) {
            return false;
        }
        return Float.valueOf(f).equals(Float.valueOf(((C1482DxDJysLV5r) obj).value));
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public final String toString() {
        return DxDJysLV5r(this.value);
    }
}
