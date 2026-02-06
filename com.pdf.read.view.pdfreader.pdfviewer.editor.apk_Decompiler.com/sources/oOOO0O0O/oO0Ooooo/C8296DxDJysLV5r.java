package oOOO0O0O.oO0oOOoO;

/* renamed from: oOOO0O0O.oO0oOOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8296DxDJysLV5r implements C8295BsUTWEAMAI {
    private final float _endInclusive;
    private final float _start;

    public C8296DxDJysLV5r(float f, float f2) {
        this._start = f;
        this._endInclusive = f2;
    }

    public final boolean BsUTWEAMAI(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean DxDJysLV5r() {
        return this._start > this._endInclusive;
    }

    public final boolean HISPj7KHQ7(Comparable comparable) {
        float floatValue = ((Number) comparable).floatValue();
        return floatValue >= this._start && floatValue <= this._endInclusive;
    }

    public final Comparable Wja3o2vx62() {
        return Float.valueOf(this._endInclusive);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8296DxDJysLV5r) {
            if (!DxDJysLV5r() || !((C8296DxDJysLV5r) obj).DxDJysLV5r()) {
                C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) obj;
                if (!(this._start == dxDJysLV5r._start && this._endInclusive == dxDJysLV5r._endInclusive)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final Comparable eyd3OXAZgV() {
        return Float.valueOf(this._start);
    }

    public final int hashCode() {
        if (DxDJysLV5r()) {
            return -1;
        }
        return (Float.hashCode(this._start) * 31) + Float.hashCode(this._endInclusive);
    }

    public final String toString() {
        return this._start + ".." + this._endInclusive;
    }
}
