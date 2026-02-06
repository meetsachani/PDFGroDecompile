package oOOO0O0O.o0OoooO;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OoooO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C5472Wja3o2vx62 {
    private static final double LN_2 = Math.log(2.0d);
    private static final double MAX_INT_AS_DOUBLE = 2.147483647E9d;
    private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.223372036854776E18d;
    private static final double MIN_INT_AS_DOUBLE = -2.147483648E9d;
    private static final double MIN_LONG_AS_DOUBLE = -9.223372036854776E18d;

    public static boolean HISPj7KHQ7(double d) {
        if (C8255OooO0o0.Oooo0oO(d)) {
            if (d == 0.0d) {
                return true;
            }
            C5505OooOOO0.Oooo0oO(C8255OooO0o0.Oooo0oO(d), "not a normal value");
            int exponent = Math.getExponent(d);
            long doubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
            if (52 - Long.numberOfTrailingZeros(exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L) <= Math.getExponent(d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0067, code lost:
        r2 = (double) r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0086, code lost:
        if ((MIN_LONG_AS_DOUBLE - r2) >= 1.0d) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0088, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008a, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008f, code lost:
        if (r2 >= MAX_LONG_AS_DOUBLE_PLUS_ONE) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0092, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0094, code lost:
        if ((r0 & r1) == false) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0097, code lost:
        return (long) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b3, code lost:
        throw new java.lang.ArithmeticException("rounded value is out of range for input " + r8 + " and rounding mode " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002a, code lost:
        if (java.lang.Math.abs(r8 - r2) == 0.5d) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long Wja3o2vx62(double r8, java.math.RoundingMode r10) {
        /*
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo0oO(r8)
            if (r0 == 0) goto L_0x00bc
            int[] r0 = oOOO0O0O.o0OoooO.C5465HISPj7KHQ7.HISPj7KHQ7
            int r1 = r10.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 1
            r4 = 0
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            switch(r0) {
                case 1: goto L_0x0077;
                case 2: goto L_0x0069;
                case 3: goto L_0x005a;
                case 4: goto L_0x002c;
                case 5: goto L_0x0047;
                case 6: goto L_0x0042;
                case 7: goto L_0x002e;
                case 8: goto L_0x001e;
                default: goto L_0x0018;
            }
        L_0x0018:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L_0x001e:
            double r2 = java.lang.Math.rint(r8)
            double r4 = r8 - r2
            double r4 = java.lang.Math.abs(r4)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
        L_0x002c:
            r2 = r8
            goto L_0x007e
        L_0x002e:
            double r2 = java.lang.Math.rint(r8)
            double r4 = r8 - r2
            double r4 = java.lang.Math.abs(r4)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
            double r2 = java.lang.Math.copySign(r6, r8)
            double r2 = r2 + r8
            goto L_0x007e
        L_0x0042:
            double r2 = java.lang.Math.rint(r8)
            goto L_0x007e
        L_0x0047:
            boolean r0 = HISPj7KHQ7(r8)
            if (r0 == 0) goto L_0x004e
            goto L_0x002c
        L_0x004e:
            long r2 = (long) r8
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0055
            r0 = r1
            goto L_0x0056
        L_0x0055:
            r0 = -1
        L_0x0056:
            long r4 = (long) r0
            long r2 = r2 + r4
            double r2 = (double) r2
            goto L_0x007e
        L_0x005a:
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x002c
            boolean r0 = HISPj7KHQ7(r8)
            if (r0 == 0) goto L_0x0065
            goto L_0x002c
        L_0x0065:
            long r4 = (long) r8
            long r4 = r4 + r2
        L_0x0067:
            double r2 = (double) r4
            goto L_0x007e
        L_0x0069:
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x002c
            boolean r0 = HISPj7KHQ7(r8)
            if (r0 == 0) goto L_0x0074
            goto L_0x002c
        L_0x0074:
            long r4 = (long) r8
            long r4 = r4 - r2
            goto L_0x0067
        L_0x0077:
            boolean r0 = HISPj7KHQ7(r8)
            if (r0 == 0) goto L_0x00b4
            goto L_0x002c
        L_0x007e:
            r4 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            double r4 = r4 - r2
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r4 = 0
            if (r0 >= 0) goto L_0x008a
            r0 = r1
            goto L_0x008b
        L_0x008a:
            r0 = r4
        L_0x008b:
            r5 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r1 = r4
        L_0x0093:
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0098
            long r8 = (long) r2
            return r8
        L_0x0098:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "rounded value is out of range for input "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = " and rounding mode "
            r1.append(r8)
            r1.append(r10)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L_0x00b4:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "mode was UNNECESSARY, but rounding was necessary"
            r8.<init>(r9)
            throw r8
        L_0x00bc:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "input is infinite or NaN"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooO.C5472Wja3o2vx62.Wja3o2vx62(double, java.math.RoundingMode):long");
    }
}
