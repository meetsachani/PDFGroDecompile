package oOOO0O0O.oO0oOo0;

import java.util.Collection;
import kotlin.time.DurationUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.oO0oOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8328eyd3OXAZgV {
    private static final long MAX_NANOS_IN_MILLIS = 4611686018426L;

    public static final long BsUTWEAMAI(String str) {
        int length = str.length();
        int i = (length <= 0 || !OooOO0.o0OO00O("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            C8301R7N8DF4OVS r7n8df4ovs = new C8301R7N8DF4OVS(i, OooOO0.o00000(str), 1);
            if (!(r7n8df4ovs instanceof Collection) || !((Collection) r7n8df4ovs).isEmpty()) {
                C8304cWbN6pumKk R7N8DF4OVS = r7n8df4ovs.iterator();
                while (R7N8DF4OVS.hasNext()) {
                    char charAt = str.charAt(R7N8DF4OVS.HISPj7KHQ7());
                    if ('0' <= charAt) {
                        if (charAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (C8337OooOOo0.o0ooOOo(str, Marker.ANY_NON_NULL_MARKER, false)) {
            str = OooOO0.o000OOo(1, str);
        }
        return Long.parseLong(str);
    }

    public static final long DxDJysLV5r(long j) {
        long j2 = j << 1;
        C8326HISPj7KHQ7.BsUTWEAMAI(j2);
        return j2;
    }

    public static final long HISPj7KHQ7(String str) {
        DurationUnit durationUnit;
        int length = str.length();
        if (length != 0) {
            long HISPj7KHQ7 = C8326HISPj7KHQ7.ZERO;
            char charAt = str.charAt(0);
            int i = (charAt == '+' || charAt == '-') ? 1 : 0;
            boolean z = (i > 0) && OooOO0.o0000OOO(str, '-');
            if (length <= i) {
                throw new IllegalArgumentException("No components");
            } else if (str.charAt(i) == 'P') {
                int i2 = i + 1;
                if (i2 != length) {
                    DurationUnit durationUnit2 = null;
                    boolean z2 = false;
                    while (i2 < length) {
                        if (str.charAt(i2) != 'T') {
                            int i3 = i2;
                            while (i3 < str.length() && (('0' <= (r10 = str.charAt(i3)) && r10 < ':') || OooOO0.o0OO00O("+-.", r10))) {
                                i3++;
                            }
                            String substring = str.substring(i2, i3);
                            C8255OooO0o0.OooOO0o(substring, "substring(...)");
                            if (substring.length() != 0) {
                                int length2 = substring.length() + i2;
                                if (length2 < 0 || length2 >= str.length()) {
                                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                                }
                                char charAt2 = str.charAt(length2);
                                int i4 = length2 + 1;
                                if (!z2) {
                                    if (charAt2 == 'D') {
                                        durationUnit = DurationUnit.DAYS;
                                    } else {
                                        throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Invalid or unsupported duration ISO non-time unit: ", charAt2));
                                    }
                                } else if (charAt2 == 'H') {
                                    durationUnit = DurationUnit.HOURS;
                                } else if (charAt2 == 'M') {
                                    durationUnit = DurationUnit.MINUTES;
                                } else if (charAt2 == 'S') {
                                    durationUnit = DurationUnit.SECONDS;
                                } else {
                                    throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Invalid duration ISO time unit: ", charAt2));
                                }
                                if (durationUnit2 == null || durationUnit2.compareTo(durationUnit) > 0) {
                                    int o00000OO = OooOO0.o00000OO(substring, '.', 0, false, 6);
                                    if (durationUnit != DurationUnit.SECONDS || o00000OO <= 0) {
                                        HISPj7KHQ7 = C8326HISPj7KHQ7.OyIbF7L6XB(HISPj7KHQ7, SJowARcXwM(BsUTWEAMAI(substring), durationUnit));
                                    } else {
                                        String substring2 = substring.substring(0, o00000OO);
                                        C8255OooO0o0.OooOO0o(substring2, "substring(...)");
                                        long OyIbF7L6XB = C8326HISPj7KHQ7.OyIbF7L6XB(HISPj7KHQ7, SJowARcXwM(BsUTWEAMAI(substring2), durationUnit));
                                        String substring3 = substring.substring(o00000OO);
                                        C8255OooO0o0.OooOO0o(substring3, "substring(...)");
                                        HISPj7KHQ7 = C8326HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB, R7N8DF4OVS(Double.parseDouble(substring3), durationUnit));
                                    }
                                    durationUnit2 = durationUnit;
                                    i2 = i4;
                                } else {
                                    throw new IllegalArgumentException("Unexpected order of duration components");
                                }
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else if (z2 || (i2 = i2 + 1) == length) {
                            throw new IllegalArgumentException();
                        } else {
                            z2 = true;
                        }
                    }
                    if (!z) {
                        return HISPj7KHQ7;
                    }
                    long j = ((-(HISPj7KHQ7 >> 1)) << 1) + ((long) (((int) HISPj7KHQ7) & 1));
                    C8326HISPj7KHQ7.BsUTWEAMAI(j);
                    return j;
                }
                throw new IllegalArgumentException();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IllegalArgumentException("The string is empty");
        }
    }

    public static final long R7N8DF4OVS(double d, DurationUnit durationUnit) {
        C8255OooO0o0.OooOOO0(durationUnit, "unit");
        double OooO0o = C8252OooO0OO.OooO0o(d, durationUnit, DurationUnit.NANOSECONDS);
        if (!(!Double.isNaN(OooO0o))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        } else if (!Double.isNaN(OooO0o)) {
            long round = Math.round(OooO0o);
            if (-4611686018426999999L <= round && round < 4611686018427000000L) {
                return DxDJysLV5r(round);
            }
            double OooO0o2 = C8252OooO0OO.OooO0o(d, durationUnit, DurationUnit.MILLISECONDS);
            if (!Double.isNaN(OooO0o2)) {
                return eyd3OXAZgV(Math.round(OooO0o2));
            }
            throw new IllegalArgumentException("Cannot round NaN value.");
        } else {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
    }

    public static final long SJowARcXwM(long j, DurationUnit durationUnit) {
        C8255OooO0o0.OooOOO0(durationUnit, "unit");
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long OooO0oO = C8252OooO0OO.OooO0oO(4611686018426999999L, durationUnit2, durationUnit);
        if ((-OooO0oO) <= j && j <= OooO0oO) {
            return DxDJysLV5r(C8252OooO0OO.OooO0oO(j, durationUnit, durationUnit2));
        }
        DurationUnit durationUnit3 = DurationUnit.MILLISECONDS;
        C8255OooO0o0.OooOOO0(durationUnit3, "targetUnit");
        return Wja3o2vx62(C6676OooO0o.OoooO0O(durationUnit3.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib()), -4611686018427387903L, 4611686018427387903L));
    }

    public static final long Wja3o2vx62(long j) {
        long j2 = (j << 1) + 1;
        C8326HISPj7KHQ7.BsUTWEAMAI(j2);
        return j2;
    }

    public static final long cWbN6pumKk(int i, DurationUnit durationUnit) {
        C8255OooO0o0.OooOOO0(durationUnit, "unit");
        return durationUnit.compareTo(DurationUnit.SECONDS) <= 0 ? DxDJysLV5r(C8252OooO0OO.OooO0oO((long) i, durationUnit, DurationUnit.NANOSECONDS)) : SJowARcXwM((long) i, durationUnit);
    }

    public static final long eyd3OXAZgV(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? Wja3o2vx62(C6676OooO0o.OoooO0O(j, -4611686018427387903L, 4611686018427387903L)) : DxDJysLV5r(j * ((long) 1000000));
    }
}
