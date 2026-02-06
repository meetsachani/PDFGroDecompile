package com.bytedance.adsdk.Is.vDE.eV.Is;

import oOOO0O0O.o00oO0o.C3038OoooO;

public class vDE {
    private static boolean Is(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return i == number.intValue();
        }
        if (number instanceof Long) {
            return ((long) i) == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) i) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) i) == number.doubleValue();
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    private static boolean Is(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return j == ((long) number.intValue());
        }
        if (number instanceof Long) {
            return j == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) j) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) j) == number.doubleValue();
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    private static boolean Is(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return f == ((float) number.intValue());
        }
        if (number instanceof Long) {
            return f == ((float) number.longValue());
        }
        if (number instanceof Float) {
            return f == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) f) == number.doubleValue();
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    private static boolean Is(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return d == ((double) number.intValue());
        }
        if (number instanceof Long) {
            return d == ((double) number.longValue());
        }
        if (number instanceof Float) {
            return d == ((double) number.floatValue());
        }
        if (number instanceof Double) {
            return d == number.doubleValue();
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    public static boolean Is(Number number, Number number2) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Is(number.intValue(), number2);
        }
        if (number instanceof Long) {
            return Is(number.longValue(), number2);
        }
        if (number instanceof Float) {
            return Is(number.floatValue(), number2);
        }
        if (number instanceof Double) {
            return Is(number.doubleValue(), number2);
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }
}
