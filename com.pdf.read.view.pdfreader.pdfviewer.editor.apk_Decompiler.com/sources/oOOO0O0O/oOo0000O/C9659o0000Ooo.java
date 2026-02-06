package oOOO0O0O.oOo0000O;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooO.C5467OooO0O0;

/* renamed from: oOOO0O0O.oOo0000O.o0000Ooo  reason: case insensitive filesystem */
public abstract class C9659o0000Ooo {
    private static final long DURATION_SECONDS_MAX = 315576000000L;
    private static final long DURATION_SECONDS_MIN = -315576000000L;
    private static final long NANOS_PER_SECOND = TimeUnit.SECONDS.toNanos(1);

    public static Double BsUTWEAMAI(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", new Object[]{obj, str}));
            }
        } else {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", new Object[]{obj, str, map}));
        }
    }

    public static List DxDJysLV5r(String str, Map map) {
        List eyd3OXAZgV = eyd3OXAZgV(str, map);
        if (eyd3OXAZgV == null) {
            return null;
        }
        int i = 0;
        while (i < eyd3OXAZgV.size()) {
            if (eyd3OXAZgV.get(i) instanceof String) {
                i++;
            } else {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", new Object[]{eyd3OXAZgV.get(i), Integer.valueOf(i), eyd3OXAZgV}));
            }
        }
        return eyd3OXAZgV;
    }

    public static void HISPj7KHQ7(List list) {
        int i = 0;
        while (i < list.size()) {
            if (list.get(i) instanceof Map) {
                i++;
            } else {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", new Object[]{list.get(i), Integer.valueOf(i), list}));
            }
        }
    }

    public static long OooO00o(int i, long j) {
        int i2;
        long j2 = (long) i;
        long j3 = NANOS_PER_SECOND;
        if (j2 <= (-j3) || j2 >= j3) {
            j = C5467OooO0O0.HISPj7KHQ7(j, j2 / j3);
            i = (int) (j2 % j3);
        }
        if (j > 0 && i < 0) {
            i = (int) (((long) i) + j3);
            j--;
        }
        if (j < 0 && i > 0) {
            i = (int) (((long) i) - j3);
            j++;
        }
        if (j >= DURATION_SECONDS_MIN && j <= DURATION_SECONDS_MAX) {
            long j4 = (long) i;
            if (j4 >= -999999999 && j4 < j3 && ((j >= 0 && i >= 0) || (i2 <= 0 && i <= 0))) {
                long nanos = TimeUnit.SECONDS.toNanos(j);
                long j5 = (long) i;
                long j6 = nanos + j5;
                int i3 = ((j5 ^ nanos) > 0 ? 1 : ((j5 ^ nanos) == 0 ? 0 : -1));
                boolean z = false;
                boolean z2 = i3 < 0;
                if ((nanos ^ j6) >= 0) {
                    z = true;
                }
                return z2 | z ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
            }
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + j + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + i + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }

    public static long OooO0O0(String str) {
        boolean z;
        String str2;
        int i;
        if (str.isEmpty() || str.charAt(str.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        if (str.charAt(0) == '-') {
            str = str.substring(1);
            z = true;
        } else {
            z = false;
        }
        String SJowARcXwM = C0810OooO0o.SJowARcXwM(1, 0, str);
        int indexOf = SJowARcXwM.indexOf(46);
        if (indexOf != -1) {
            str2 = SJowARcXwM.substring(indexOf + 1);
            SJowARcXwM = SJowARcXwM.substring(0, indexOf);
        } else {
            str2 = "";
        }
        long parseLong = Long.parseLong(SJowARcXwM);
        if (str2.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (int i2 = 0; i2 < 9; i2++) {
                i *= 10;
                if (i2 < str2.length()) {
                    if (str2.charAt(i2) < '0' || str2.charAt(i2) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    i = (str2.charAt(i2) - '0') + i;
                }
            }
        }
        if (parseLong >= 0) {
            if (z) {
                parseLong = -parseLong;
                i = -i;
            }
            try {
                return OooO00o(i, parseLong);
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        } else {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
    }

    public static Long OyIbF7L6XB(String str, Map map) {
        String SJowARcXwM = SJowARcXwM(str, map);
        if (SJowARcXwM == null) {
            return null;
        }
        try {
            return Long.valueOf(OooO0O0(SJowARcXwM));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static Integer R7N8DF4OVS(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            Double d = (Double) obj;
            int intValue = d.intValue();
            if (((double) intValue) == d.doubleValue()) {
                return Integer.valueOf(intValue);
            }
            throw new ClassCastException("Number expected to be integer: " + d);
        } else if (obj instanceof String) {
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{obj, str}));
            }
        } else {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{obj, str}));
        }
    }

    public static String SJowARcXwM(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", new Object[]{obj, str, map}));
    }

    public static Boolean Wja3o2vx62(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", new Object[]{obj, str, map}));
    }

    public static Map cWbN6pumKk(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", new Object[]{obj, str, map}));
    }

    public static List eyd3OXAZgV(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", new Object[]{obj, str, map}));
    }
}
