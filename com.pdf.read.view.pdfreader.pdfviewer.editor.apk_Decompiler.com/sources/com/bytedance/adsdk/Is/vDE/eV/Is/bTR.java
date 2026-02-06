package com.bytedance.adsdk.Is.vDE.eV.Is;

import oOOO0O0O.o00oO0o.C3038OoooO;

public class bTR {
    private static Object Is(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(number.intValue() * i);
        }
        if (number instanceof Long) {
            return Long.valueOf(number.longValue() * ((long) i));
        } else if (number instanceof Float) {
            return Float.valueOf(number.floatValue() * ((float) i));
        } else if (number instanceof Double) {
            return Double.valueOf(number.doubleValue() * ((double) i));
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    private static Object Is(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Long.valueOf(j * ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Long.valueOf(number.longValue() * j);
        }
        if (number instanceof Float) {
            return Float.valueOf(number.floatValue() * ((float) j));
        } else if (number instanceof Double) {
            return Double.valueOf(number.doubleValue() * ((double) j));
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    private static Object Is(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Float.valueOf(f * ((float) number.intValue()));
        }
        if (number instanceof Long) {
            return Float.valueOf(f * ((float) number.longValue()));
        }
        if (number instanceof Float) {
            return Float.valueOf(number.floatValue() * f);
        }
        if (number instanceof Double) {
            return Double.valueOf(number.doubleValue() * ((double) f));
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    private static Object Is(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Double.valueOf(d * ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Double.valueOf(d * ((double) number.longValue()));
        }
        if (number instanceof Float) {
            return Double.valueOf(d * ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Double.valueOf(number.doubleValue() * d);
        }
        throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
    }

    public static Object Is(Number number, Number number2) {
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
