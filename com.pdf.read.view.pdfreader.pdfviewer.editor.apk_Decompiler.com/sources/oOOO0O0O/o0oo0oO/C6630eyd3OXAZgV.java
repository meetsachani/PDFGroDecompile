package oOOO0O0O.o0oo0oo;

/* renamed from: oOOO0O0O.o0oo0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6630eyd3OXAZgV implements C6624OooO0OO, Cloneable {
    public static boolean HISPj7KHQ7(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d3 - d;
        double d10 = d4 - d2;
        double d11 = d5 - d;
        double d12 = d6 - d2;
        double d13 = d7 - d;
        double d14 = d8 - d2;
        double d15 = (d9 * d12) - (d11 * d10);
        double d16 = (d9 * d14) - (d13 * d10);
        if (d15 == 0.0d && d16 == 0.0d) {
            int i = (d9 > 0.0d ? 1 : (d9 == 0.0d ? 0 : -1));
            if (i == 0) {
                int i2 = (d10 > 0.0d ? 1 : (d10 == 0.0d ? 0 : -1));
                if (i2 == 0) {
                    return false;
                }
                if (d14 * d12 <= 0.0d) {
                    return true;
                }
                if (d12 * d10 >= 0.0d) {
                    if (i2 > 0) {
                        if (d12 <= d10 || d14 <= d10) {
                            return true;
                        }
                    } else if (d12 >= d10 || d14 >= d10) {
                        return true;
                    }
                }
                return false;
            } else if (d13 * d11 <= 0.0d) {
                return true;
            } else {
                if (d11 * d9 >= 0.0d) {
                    if (i > 0) {
                        if (d11 <= d9 || d13 <= d9) {
                            return true;
                        }
                    } else if (d11 >= d9 || d13 >= d9) {
                        return true;
                    }
                }
                return false;
            }
        } else {
            double d17 = (d11 * d14) - (d13 * d12);
            return d15 * d16 <= 0.0d && ((d15 + d17) - d16) * d17 <= 0.0d;
        }
    }
}
