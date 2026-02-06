package oOOO0O0O.o00000o0;

public final class OooO0OO {
    private final double a;

    /* renamed from: b  reason: collision with root package name */
    private final double f3637b;
    private final double c;
    private final double d;
    private final double e = 0.0d;
    private final double f = 0.0d;
    private final double gamma;

    public OooO0OO(double d2, double d3, double d4, double d5, double d6) {
        this.gamma = d2;
        this.a = d3;
        this.f3637b = d4;
        this.c = d5;
        this.d = d6;
        if (Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(0.0d) || Double.isNaN(0.0d) || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        } else if (d6 < 0.0d || d6 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d6);
        } else if (d6 == 0.0d && (d3 == 0.0d || d2 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        } else if (d6 < 1.0d || d5 != 0.0d) {
            int i = (d3 > 0.0d ? 1 : (d3 == 0.0d ? 0 : -1));
            if ((i == 0 || d2 == 0.0d) && d5 == 0.0d) {
                throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
            } else if (d5 < 0.0d) {
                throw new IllegalArgumentException("The transfer function must be increasing");
            } else if (i < 0 || d2 < 0.0d) {
                throw new IllegalArgumentException("The transfer function must be positive or increasing");
            }
        } else {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
    }

    public final double BsUTWEAMAI() {
        return this.e;
    }

    public final double DxDJysLV5r() {
        return this.d;
    }

    public final double HISPj7KHQ7() {
        return this.a;
    }

    public final double R7N8DF4OVS() {
        return this.f;
    }

    public final double Wja3o2vx62() {
        return this.f3637b;
    }

    public final double cWbN6pumKk() {
        return this.gamma;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return Double.valueOf(this.gamma).equals(Double.valueOf(oooO0OO.gamma)) && Double.valueOf(this.a).equals(Double.valueOf(oooO0OO.a)) && Double.valueOf(this.f3637b).equals(Double.valueOf(oooO0OO.f3637b)) && Double.valueOf(this.c).equals(Double.valueOf(oooO0OO.c)) && Double.valueOf(this.d).equals(Double.valueOf(oooO0OO.d)) && Double.valueOf(this.e).equals(Double.valueOf(oooO0OO.e)) && Double.valueOf(this.f).equals(Double.valueOf(oooO0OO.f));
    }

    public final double eyd3OXAZgV() {
        return this.c;
    }

    public final int hashCode() {
        int hashCode = Double.hashCode(this.a);
        int hashCode2 = Double.hashCode(this.f3637b);
        int hashCode3 = Double.hashCode(this.c);
        int hashCode4 = Double.hashCode(this.d);
        int hashCode5 = Double.hashCode(this.e);
        return Double.hashCode(this.f) + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (Double.hashCode(this.gamma) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.gamma + ", a=" + this.a + ", b=" + this.f3637b + ", c=" + this.c + ", d=" + this.d + ", e=" + this.e + ", f=" + this.f + ')';
    }
}
