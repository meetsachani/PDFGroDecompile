package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.math.BigInteger;
import oOOO0O0O.oO00OOoO.C7317R7N8DF4OVS;

public final class UnsignedLong extends Number implements Serializable, Comparable<UnsignedLong> {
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
        C6887OooO0oo.OooOO0O(j >= 0, "value (%s) is outside the range for an unsigned long value", Long.valueOf(j));
        return fromLongBits(j);
    }

    public BigInteger bigIntegerValue() {
        BigInteger valueOf = BigInteger.valueOf(this.value & Long.MAX_VALUE);
        return this.value < 0 ? valueOf.setBit(63) : valueOf;
    }

    public int compareTo(UnsignedLong unsignedLong) {
        unsignedLong.getClass();
        return C7317R7N8DF4OVS.HISPj7KHQ7(this.value, unsignedLong.value);
    }

    public UnsignedLong dividedBy(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(C7317R7N8DF4OVS.Wja3o2vx62(j, unsignedLong.value));
    }

    public double doubleValue() {
        long j = this.value;
        double d = (double) (Long.MAX_VALUE & j);
        if (j >= 0) {
            return d;
        }
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        return d + 9.223372036854776E18d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.value == ((UnsignedLong) obj).value;
    }

    public float floatValue() {
        long j = this.value;
        float f = (float) (Long.MAX_VALUE & j);
        return j < 0 ? f + 9.223372E18f : f;
    }

    public int hashCode() {
        long j = this.value;
        return (int) (j ^ (j >>> 32));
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
        return fromLongBits(C7317R7N8DF4OVS.DxDJysLV5r(j, unsignedLong.value));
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
        return C7317R7N8DF4OVS.BsUTWEAMAI(10, this.value);
    }

    public static UnsignedLong valueOf(String str) {
        return valueOf(str, 10);
    }

    public String toString(int i) {
        return C7317R7N8DF4OVS.BsUTWEAMAI(i, this.value);
    }

    public static UnsignedLong valueOf(String str, int i) {
        return fromLongBits(C7317R7N8DF4OVS.eyd3OXAZgV(i, str));
    }

    public static UnsignedLong valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        C6887OooO0oo.OooOO0O(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", bigInteger);
        return fromLongBits(bigInteger.longValue());
    }
}
