package oOOO0O0O.oO0oOo0;

import kotlin.time.DurationUnit;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import okhttp3.internal.http2.Http2Connection;

/* renamed from: oOOO0O0O.oO0oOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8326HISPj7KHQ7 implements Comparable {
    private static final long INFINITE = C8328eyd3OXAZgV.Wja3o2vx62(4611686018427387903L);
    private static final long NEG_INFINITE = C8328eyd3OXAZgV.Wja3o2vx62(-4611686018427387903L);
    /* access modifiers changed from: private */
    public static final long ZERO = 0;
    public static final /* synthetic */ int o0000OO0 = 0;
    private final long rawValue;

    static {
        BsUTWEAMAI(0);
    }

    public /* synthetic */ C8326HISPj7KHQ7(long j) {
        this.rawValue = j;
    }

    public static void BsUTWEAMAI(long j) {
        if (C8327Wja3o2vx62.HISPj7KHQ7()) {
            if ((((int) j) & 1) == 0) {
                long j2 = j >> 1;
                if (-4611686018426999999L > j2 || j2 >= 4611686018427000000L) {
                    throw new AssertionError(j2 + " ns is out of nanoseconds range");
                }
                return;
            }
            long j3 = j >> 1;
            if (-4611686018427387903L > j3 || j3 >= 4611686018427387904L) {
                throw new AssertionError(j3 + " ms is out of milliseconds range");
            } else if (-4611686018426L <= j3 && j3 < 4611686018427L) {
                throw new AssertionError(j3 + " ms is denormalized");
            }
        }
    }

    public static int DxDJysLV5r(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return C8255OooO0o0.OooOOoo(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long OooO00o(long j, DurationUnit durationUnit) {
        C8255OooO0o0.OooOOO0(durationUnit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        DurationUnit durationUnit2 = (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        C8255OooO0o0.OooOOO0(durationUnit2, "sourceUnit");
        return durationUnit.getTimeUnit$kotlin_stdlib().convert(j2, durationUnit2.getTimeUnit$kotlin_stdlib());
    }

    public static String OooO0O0(long j) {
        int i;
        long j2 = j;
        int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
        if (i2 == 0) {
            return "0s";
        }
        if (j2 == INFINITE) {
            return "Infinity";
        }
        if (j2 == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean z = i2 < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (i2 < 0) {
            j2 = ((long) (((int) j2) & 1)) + ((-(j2 >> 1)) << 1);
            BsUTWEAMAI(j2);
        }
        long OooO00o = OooO00o(j2, DurationUnit.DAYS);
        int OooO00o2 = SJowARcXwM(j2) ? 0 : (int) (OooO00o(j2, DurationUnit.HOURS) % ((long) 24));
        int OooO00o3 = SJowARcXwM(j2) ? 0 : (int) (OooO00o(j2, DurationUnit.MINUTES) % ((long) 60));
        int OooO00o4 = SJowARcXwM(j2) ? 0 : (int) (OooO00o(j2, DurationUnit.SECONDS) % ((long) 60));
        int cWbN6pumKk = cWbN6pumKk(j2);
        boolean z2 = OooO00o != 0;
        boolean z3 = OooO00o2 != 0;
        boolean z4 = OooO00o3 != 0;
        boolean z5 = (OooO00o4 == 0 && cWbN6pumKk == 0) ? false : true;
        if (z2) {
            sb.append(OooO00o);
            sb.append('d');
            i = 1;
        } else {
            i = 0;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(OooO00o2);
            sb.append('h');
            i = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(OooO00o3);
            sb.append('m');
            i = i4;
        }
        if (z5) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (OooO00o4 != 0 || z2 || z3 || z4) {
                eyd3OXAZgV(sb, OooO00o4, cWbN6pumKk, 9, "s", false);
            } else if (cWbN6pumKk >= 1000000) {
                eyd3OXAZgV(sb, cWbN6pumKk / 1000000, cWbN6pumKk % 1000000, 6, "ms", false);
            } else if (cWbN6pumKk >= 1000) {
                eyd3OXAZgV(sb, cWbN6pumKk / 1000, cWbN6pumKk % 1000, 3, "us", false);
            } else {
                sb.append(cWbN6pumKk);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long OyIbF7L6XB(long j, long j2) {
        if (SJowARcXwM(j)) {
            if ((!SJowARcXwM(j2)) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        } else if (SJowARcXwM(j2)) {
            return j2;
        } else {
            int i = ((int) j) & 1;
            if (i != (((int) j2) & 1)) {
                return i == 1 ? Wja3o2vx62(j >> 1, j2 >> 1) : Wja3o2vx62(j2 >> 1, j >> 1);
            }
            long j3 = (j >> 1) + (j2 >> 1);
            return i == 0 ? (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? C8328eyd3OXAZgV.Wja3o2vx62(j3 / ((long) 1000000)) : C8328eyd3OXAZgV.DxDJysLV5r(j3) : C8328eyd3OXAZgV.eyd3OXAZgV(j3);
        }
    }

    public static final long R7N8DF4OVS(long j) {
        return ((((int) j) & 1) != 1 || !(SJowARcXwM(j) ^ true)) ? OooO00o(j, DurationUnit.MILLISECONDS) : j >> 1;
    }

    public static final boolean SJowARcXwM(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    public static final long Wja3o2vx62(long j, long j2) {
        long j3 = (long) 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return C8328eyd3OXAZgV.Wja3o2vx62(C6676OooO0o.OoooO0O(j5, -4611686018427387903L, 4611686018427387903L));
        }
        return C8328eyd3OXAZgV.DxDJysLV5r((j5 * j3) + (j2 - (j4 * j3)));
    }

    public static final int cWbN6pumKk(long j) {
        boolean z = false;
        if (SJowARcXwM(j)) {
            return 0;
        }
        if ((((int) j) & 1) == 1) {
            z = true;
        }
        return (int) (z ? ((j >> 1) % ((long) 1000)) * ((long) 1000000) : (j >> 1) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    public static final void eyd3OXAZgV(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String o0000O00 = OooOO0.o0000O00(i3, String.valueOf(i2));
            int i4 = -1;
            int length = o0000O00.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (o0000O00.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append(o0000O00, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append(o0000O00, 0, i6);
            }
        }
        sb.append(str);
    }

    public final /* synthetic */ long OooO0OO() {
        return this.rawValue;
    }

    public final int compareTo(Object obj) {
        return DxDJysLV5r(this.rawValue, ((C8326HISPj7KHQ7) obj).rawValue);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8326HISPj7KHQ7) && this.rawValue == ((C8326HISPj7KHQ7) obj).rawValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.rawValue);
    }

    public final String toString() {
        return OooO0O0(this.rawValue);
    }
}
