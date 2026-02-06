package oOOO0O0O.Ooooo00;

/* renamed from: oOOO0O0O.Ooooo00.OooO0O0  reason: case insensitive filesystem */
public final class C0836OooO0O0 {
    /* access modifiers changed from: private */
    public double _imaginary;
    /* access modifiers changed from: private */
    public double _real;

    public C0836OooO0O0(double d, double d2) {
        this._real = d;
        this._imaginary = d2;
    }

    public final double BsUTWEAMAI() {
        return this._imaginary;
    }

    public final double R7N8DF4OVS() {
        return this._real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0836OooO0O0)) {
            return false;
        }
        C0836OooO0O0 oooO0O0 = (C0836OooO0O0) obj;
        return Double.valueOf(this._real).equals(Double.valueOf(oooO0O0._real)) && Double.valueOf(this._imaginary).equals(Double.valueOf(oooO0O0._imaginary));
    }

    public final int hashCode() {
        return Double.hashCode(this._imaginary) + (Double.hashCode(this._real) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this._real + ", _imaginary=" + this._imaginary + ')';
    }
}
