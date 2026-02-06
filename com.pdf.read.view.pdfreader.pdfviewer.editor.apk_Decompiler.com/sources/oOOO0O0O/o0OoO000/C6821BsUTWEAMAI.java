package oOOO0O0O.o0ooo000;

import com.ironsource.d9;

/* renamed from: oOOO0O0O.o0ooo000.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6821BsUTWEAMAI {
    private static final C6822DxDJysLV5r NUMBER_COMPARATOR = new Object();
    public Number HISPj7KHQ7;
    public Number Wja3o2vx62;
    public Number eyd3OXAZgV;

    public static boolean HISPj7KHQ7(C6821BsUTWEAMAI bsUTWEAMAI, C6821BsUTWEAMAI bsUTWEAMAI2, double d) {
        double doubleValue = bsUTWEAMAI.HISPj7KHQ7.doubleValue() - bsUTWEAMAI2.HISPj7KHQ7.doubleValue();
        double doubleValue2 = bsUTWEAMAI.Wja3o2vx62.doubleValue() - bsUTWEAMAI2.Wja3o2vx62.doubleValue();
        return (doubleValue2 * doubleValue2) + (doubleValue * doubleValue) <= d;
    }

    public static double Wja3o2vx62(C6821BsUTWEAMAI bsUTWEAMAI, C6821BsUTWEAMAI bsUTWEAMAI2, C6821BsUTWEAMAI bsUTWEAMAI3) {
        double doubleValue = bsUTWEAMAI2.Wja3o2vx62.doubleValue() - bsUTWEAMAI3.Wja3o2vx62.doubleValue();
        double doubleValue2 = bsUTWEAMAI3.HISPj7KHQ7.doubleValue();
        Number number = bsUTWEAMAI2.HISPj7KHQ7;
        double doubleValue3 = doubleValue2 - number.doubleValue();
        double doubleValue4 = ((bsUTWEAMAI.Wja3o2vx62.doubleValue() * doubleValue3) + (bsUTWEAMAI.HISPj7KHQ7.doubleValue() * doubleValue)) - ((bsUTWEAMAI2.Wja3o2vx62.doubleValue() * doubleValue3) + (number.doubleValue() * doubleValue));
        return (doubleValue4 * doubleValue4) / ((doubleValue3 * doubleValue3) + (doubleValue * doubleValue));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6821BsUTWEAMAI)) {
            return false;
        }
        C6821BsUTWEAMAI bsUTWEAMAI = (C6821BsUTWEAMAI) obj;
        C6822DxDJysLV5r dxDJysLV5r = NUMBER_COMPARATOR;
        dxDJysLV5r.getClass();
        if (((Comparable) this.HISPj7KHQ7).compareTo(bsUTWEAMAI.HISPj7KHQ7) != 0) {
            return false;
        }
        dxDJysLV5r.getClass();
        return ((Comparable) this.Wja3o2vx62).compareTo(bsUTWEAMAI.Wja3o2vx62) == 0;
    }

    public final String toString() {
        return "Point [x=" + this.HISPj7KHQ7 + ", y=" + this.Wja3o2vx62 + ", z=" + this.eyd3OXAZgV + d9.i.e;
    }
}
