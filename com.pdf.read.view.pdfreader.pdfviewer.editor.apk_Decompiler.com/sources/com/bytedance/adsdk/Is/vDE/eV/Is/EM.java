package com.bytedance.adsdk.Is.vDE.eV.Is;

import oOOO0O0O.o00oO0o.C3038OoooO;

public class EM {
    private static Object Is(int i, Number number) {
        boolean z = false;
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            if (i < number.intValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Long) {
            if (((long) i) < number.longValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Float) {
            if (((float) i) < number.floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Double) {
            if (((double) i) < number.doubleValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    private static Object Is(long j, Number number) {
        boolean z = false;
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            if (j < ((long) number.intValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Long) {
            if (j < number.longValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Float) {
            if (((float) j) < number.floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Double) {
            if (((double) j) < number.doubleValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    private static Object Is(float f, Number number) {
        boolean z = false;
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            if (f < ((float) number.intValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Long) {
            if (f < ((float) number.longValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Float) {
            if (f < number.floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Double) {
            if (((double) f) < number.doubleValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    private static Object Is(double d, Number number) {
        boolean z = false;
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            if (d < ((double) number.intValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Long) {
            if (d < ((double) number.longValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Float) {
            if (d < ((double) number.floatValue())) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (number instanceof Double) {
            if (d < number.doubleValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else {
            throw new UnsupportedOperationException(C3038OoooO.OooO0o0("This type of addition operation is not supported", number));
        }
    }

    public static Object Is(Object obj, Number number) {
        if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
            return Is(((Number) obj).intValue(), number);
        }
        if (obj instanceof Long) {
            return Is(((Long) obj).longValue(), number);
        }
        if (obj instanceof Float) {
            return Is(((Float) obj).floatValue(), number);
        }
        if (obj instanceof Double) {
            return Is(((Double) obj).doubleValue(), number);
        }
        if (obj instanceof String) {
            try {
                return Is(Float.parseFloat((String) obj), number);
            } catch (NumberFormatException unused) {
                throw new UnsupportedOperationException(obj.getClass().getName().concat("This type of addition operation is not supported"));
            }
        } else {
            throw new UnsupportedOperationException(obj.getClass().getName().concat("This type of addition operation is not supported"));
        }
    }
}
