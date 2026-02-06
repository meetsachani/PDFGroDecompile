package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOoOO  reason: case insensitive filesystem */
public final class C6720OooOoOO extends C6711OooOOo0 {
    private static final long serialVersionUID = -6571835680819282746L;
    private float gray;

    static {
        new C6720OooOoOO(0.0f);
        new C6720OooOoOO(1.0f);
    }

    public C6720OooOoOO() {
        this(((float) 0) / 255.0f);
    }

    public final float SJowARcXwM() {
        return this.gray;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6720OooOoOO) && ((C6720OooOoOO) obj).gray == this.gray;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.gray);
    }

    public C6720OooOoOO(float f) {
        super(1, f, f, f);
        this.gray = C6711OooOOo0.cWbN6pumKk(f);
    }
}
