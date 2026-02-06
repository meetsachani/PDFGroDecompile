package kotlin.random;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOo0.C8291HISPj7KHQ7;
import oOOO0O0O.oO0oOOo0.C8294eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOooo.C9943HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public abstract class HISPj7KHQ7 {
    @NotNull
    public static final Random$Default Default = new Random$Default((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final HISPj7KHQ7 defaultRandom;

    static {
        Integer num = C9943HISPj7KHQ7.HISPj7KHQ7;
        defaultRandom = (num == null || num.intValue() >= 34) ? new C8291HISPj7KHQ7() : new C8294eyd3OXAZgV();
    }

    public static /* synthetic */ byte[] nextBytes$default(HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return hISPj7KHQ7.nextBytes(bArr, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
    }

    public abstract int nextBits(int i);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        if (i < 0 || i > bArr.length || i2 < 0 || i2 > bArr.length) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0Oo(C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "fromIndex (", ") or toIndex (", ") are out of range: 0.."), bArr.length, '.').toString());
        } else if (i <= i2) {
            int i3 = (i2 - i) / 4;
            for (int i4 = 0; i4 < i3; i4++) {
                int nextInt = nextInt();
                bArr[i] = (byte) nextInt;
                bArr[i + 1] = (byte) (nextInt >>> 8);
                bArr[i + 2] = (byte) (nextInt >>> 16);
                bArr[i + 3] = (byte) (nextInt >>> 24);
                i += 4;
            }
            int i5 = i2 - i;
            int nextBits = nextBits(i5 * 8);
            for (int i6 = 0; i6 < i5; i6++) {
                bArr[i + i6] = (byte) (nextBits >>> (i6 * 8));
            }
            return bArr;
        } else {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "fromIndex (", ") must be not greater than toIndex (", ").").toString());
        }
    }

    public double nextDouble() {
        return ((double) ((((long) nextBits(26)) << 27) + ((long) nextBits(27)))) / 9.007199254740992E15d;
    }

    public float nextFloat() {
        return ((float) nextBits(24)) / 1.6777216E7f;
    }

    public abstract int nextInt();

    public int nextInt(int i) {
        return nextInt(0, i);
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public double nextDouble(double d) {
        return nextDouble(0.0d, d);
    }

    public int nextInt(int i, int i2) {
        int i3;
        int nextInt;
        int i4;
        if (i2 > i) {
            int i5 = i2 - i;
            if (i5 > 0 || i5 == Integer.MIN_VALUE) {
                if (((-i5) & i5) == i5) {
                    i3 = nextBits(31 - Integer.numberOfLeadingZeros(i5));
                } else {
                    do {
                        nextInt = nextInt() >>> 1;
                        i4 = nextInt % i5;
                    } while ((i5 - 1) + (nextInt - i4) < 0);
                    i3 = i4;
                }
                return i + i3;
            }
            while (true) {
                int nextInt2 = nextInt();
                if (i <= nextInt2 && nextInt2 < i2) {
                    return nextInt2;
                }
            }
        } else {
            throw new IllegalArgumentException(C5505OooOOO0.Oooo0(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public long nextLong(long j) {
        return nextLong(0, j);
    }

    public double nextDouble(double d, double d2) {
        double d3;
        if (d2 > d) {
            double d4 = d2 - d;
            if (!Double.isInfinite(d4) || Double.isInfinite(d) || Double.isNaN(d) || Double.isInfinite(d2) || Double.isNaN(d2)) {
                d3 = d + (nextDouble() * d4);
            } else {
                double d5 = (double) 2;
                double nextDouble = ((d2 / d5) - (d / d5)) * nextDouble();
                d3 = d + nextDouble + nextDouble;
            }
            return d3 >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : d3;
        }
        throw new IllegalArgumentException(C5505OooOOO0.Oooo0(Double.valueOf(d), Double.valueOf(d2)).toString());
    }

    public long nextLong(long j, long j2) {
        long j3;
        long nextLong;
        long j4;
        int nextInt;
        if (j2 > j) {
            long j5 = j2 - j;
            if (j5 > 0) {
                if (((-j5) & j5) == j5) {
                    int i = (int) j5;
                    int i2 = (int) (j5 >>> 32);
                    if (i != 0) {
                        nextInt = nextBits(31 - Integer.numberOfLeadingZeros(i));
                    } else if (i2 == 1) {
                        nextInt = nextInt();
                    } else {
                        j3 = (((long) nextBits(31 - Integer.numberOfLeadingZeros(i2))) << 32) + (((long) nextInt()) & 4294967295L);
                    }
                    j3 = ((long) nextInt) & 4294967295L;
                } else {
                    do {
                        nextLong = nextLong() >>> 1;
                        j4 = nextLong % j5;
                    } while ((j5 - 1) + (nextLong - j4) < 0);
                    j3 = j4;
                }
                return j + j3;
            }
            while (true) {
                long nextLong2 = nextLong();
                if (j <= nextLong2 && nextLong2 < j2) {
                    return nextLong2;
                }
            }
        } else {
            throw new IllegalArgumentException(C5505OooOOO0.Oooo0(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        return nextBytes(bArr, 0, bArr.length);
    }

    @NotNull
    public byte[] nextBytes(int i) {
        return nextBytes(new byte[i]);
    }
}
