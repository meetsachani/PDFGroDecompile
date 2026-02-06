package oOOO0O0O.o0000Oo0;

public final class BsUTWEAMAI extends C1219HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static BsUTWEAMAI instance;

    public final int[] DxDJysLV5r(int i) {
        int length = eyd3OXAZgV().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && eyd3OXAZgV().charAt(i - 1) == 10 && !cWbN6pumKk(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && !SJowARcXwM(i2)) {
            i2--;
        }
        return Wja3o2vx62(i2, i);
    }

    public final int[] HISPj7KHQ7(int i) {
        int length = eyd3OXAZgV().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && eyd3OXAZgV().charAt(i) == 10 && !SJowARcXwM(i)) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !cWbN6pumKk(i2)) {
            i2++;
        }
        return Wja3o2vx62(i, i2);
    }

    public final boolean SJowARcXwM(int i) {
        return eyd3OXAZgV().charAt(i) != 10 && (i == 0 || eyd3OXAZgV().charAt(i - 1) == 10);
    }

    public final boolean cWbN6pumKk(int i) {
        return i > 0 && eyd3OXAZgV().charAt(i + -1) != 10 && (i == eyd3OXAZgV().length() || eyd3OXAZgV().charAt(i) == 10);
    }
}
