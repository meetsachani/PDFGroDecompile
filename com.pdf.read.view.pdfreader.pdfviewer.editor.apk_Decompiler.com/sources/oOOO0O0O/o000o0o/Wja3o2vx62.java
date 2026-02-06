package oOOO0O0O.o000O0o;

public final class Wja3o2vx62 {
    /* access modifiers changed from: private */
    public static final float None = 0.0f;
    private static final float Subscript = -0.5f;
    private static final float Superscript = 0.5f;
    private final float multiplier;

    public /* synthetic */ Wja3o2vx62(float f) {
        this.multiplier = f;
    }

    public final /* synthetic */ float Wja3o2vx62() {
        return this.multiplier;
    }

    public final boolean equals(Object obj) {
        float f = this.multiplier;
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        return Float.valueOf(f).equals(Float.valueOf(((Wja3o2vx62) obj).multiplier));
    }

    public final int hashCode() {
        return Float.hashCode(this.multiplier);
    }

    public final String toString() {
        float f = this.multiplier;
        return "BaselineShift(multiplier=" + f + ')';
    }
}
