package oOOO0O0O.o000o0OO;

/* renamed from: oOOO0O0O.o000o0OO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1607DxDJysLV5r extends OooOOO0 {
    private final int hashCode;
    private final Object value;

    public C1607DxDJysLV5r(Object obj, int i, int i2) {
        super(i2);
        this.value = obj;
        this.hashCode = i;
    }

    public final void Wja3o2vx62() {
        Object obj = this.value;
        if ((obj != null ? obj.hashCode() : 0) != this.hashCode) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
    }

    public final Object eyd3OXAZgV() {
        return this.value;
    }
}
