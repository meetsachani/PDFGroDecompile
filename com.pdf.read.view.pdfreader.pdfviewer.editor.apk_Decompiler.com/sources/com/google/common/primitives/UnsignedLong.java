package com.google.common.primitives;

import java.io.Serializable;
import java.math.BigInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOO.C5482OooO0OO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class UnsignedLong extends Number implements Comparable<UnsignedLong>, Serializable {
    public static final UnsignedLong MAX_VALUE = new UnsignedLong(-1);
    public static final UnsignedLong ONE = new UnsignedLong(1);
    private static final long UNSIGNED_MASK = Long.MAX_VALUE;
    public static final UnsignedLong ZERO = new UnsignedLong(0);
    private final long value;

    private UnsignedLong(long j) {
        this.value = j;
    }

    public static UnsignedLong fromLongBits(long j) {
        return new UnsignedLong(j);
    }

    public static UnsignedLong valueOf(long j) {
        C5505OooOOO0.Oooo0oo(j >= 0, "value (%s) is outside the range for an unsigned long value", j);
        return fromLongBits(j);
    }

    public BigInteger bigIntegerValue() {
        BigInteger valueOf = BigInteger.valueOf(this.value & Long.MAX_VALUE);
        return this.value < 0 ? valueOf.setBit(63) : valueOf;
    }

    public UnsignedLong dividedBy(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(C8368OooOo0o.OooOo(j, unsignedLong.value));
    }

    public double doubleValue() {
        long j = this.value;
        if (j >= 0) {
            return (double) j;
        }
        return ((double) ((j & 1) | (j >>> 1))) * 2.0d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.value == ((UnsignedLong) obj).value;
    }

    public float floatValue() {
        long j = this.value;
        if (j >= 0) {
            return (float) j;
        }
        return ((float) ((j & 1) | (j >>> 1))) * 2.0f;
    }

    public int hashCode() {
        return C8275HISPj7KHQ7.Oooo0(this.value);
    }

    public int intValue() {
        return (int) this.value;
    }

    public long longValue() {
        return this.value;
    }

    public UnsignedLong minus(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j - unsignedLong.value);
    }

    public UnsignedLong mod(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(C8368OooOo0o.OoooOOo(j, unsignedLong.value));
    }

    public UnsignedLong plus(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j + unsignedLong.value);
    }

    public UnsignedLong times(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j * unsignedLong.value);
    }

    public String toString() {
        return C8368OooOo0o.Oooooo0(10, this.value);
    }

    public int compareTo(UnsignedLong unsignedLong) {
        unsignedLong.getClass();
        return C8368OooOo0o.OooOo0(this.value, unsignedLong.value);
    }

    public static UnsignedLong valueOf(String str) {
        return valueOf(str, 10);
    }

    public String toString(int i) {
        return C8368OooOo0o.Oooooo0(i, this.value);
    }

    public static UnsignedLong valueOf(String str, int i) {
        int i2;
        str.getClass();
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        } else if (i < 2 || i > 36) {
            throw new NumberFormatException(C2371HISPj7KHQ7.cWbN6pumKk(i, "illegal radix: "));
        } else {
            int i3 = C5482OooO0OO.eyd3OXAZgV[i] - 1;
            int i4 = 0;
            long j = 0;
            while (i4 < str.length()) {
                int digit = Character.digit(str.charAt(i4), i);
                if (digit == -1) {
                    throw new NumberFormatException(str);
                } else if (i4 <= i3 || (j >= 0 && (j < C5482OooO0OO.HISPj7KHQ7[i] || (i2 <= 0 && digit <= C5482OooO0OO.Wja3o2vx62[i])))) {
                    j = (j * ((long) i)) + ((long) digit);
                    i4++;
                } else {
                    throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                }
            }
            return fromLongBits(j);
        }
    }

    public static UnsignedLong valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        C5505OooOOO0.Oooo0o0(bigInteger, "value (%s) is outside the range for an unsigned long value", bigInteger.signum() >= 0 && bigInteger.bitLength() <= 64);
        return fromLongBits(bigInteger.longValue());
    }
}
