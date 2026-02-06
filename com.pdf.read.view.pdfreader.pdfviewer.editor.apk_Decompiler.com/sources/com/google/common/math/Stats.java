package com.google.common.math;

import com.applovin.sdk.AppLovinMediationProvider;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooO.C5468OooO0OO;
import oOOO0O0O.o0OoooOO.C5479HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public Stats(long j, double d, double d2, double d3, double d4) {
        this.count = j;
        this.mean = d;
        this.sumOfSquaresOfDeltas = d2;
        this.min = d3;
        this.max = d4;
    }

    public static Stats fromByteArray(byte[] bArr) {
        bArr.getClass();
        C5505OooOOO0.Oooo0O0(40, bArr.length, "Expected Stats.BYTES = %s remaining , got %s", bArr.length == 40);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    public static Stats of(Iterable<? extends Number> iterable) {
        C5468OooO0OO oooO0OO = new C5468OooO0OO();
        for (Number doubleValue : iterable) {
            oooO0OO.HISPj7KHQ7(doubleValue.doubleValue());
        }
        return oooO0OO.eyd3OXAZgV();
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C5505OooOOO0.Oooo0O0(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public long count() {
        return this.count;
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max)});
    }

    public double max() {
        C5505OooOOO0.OoooOo0(this.count != 0);
        return this.max;
    }

    public double mean() {
        C5505OooOOO0.OoooOo0(this.count != 0);
        return this.mean;
    }

    public double min() {
        C5505OooOOO0.OoooOo0(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        C5505OooOOO0.OoooOo0(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        double d = this.sumOfSquaresOfDeltas;
        C5505OooOOO0.Oooo0o(!Double.isNaN(d));
        return Math.max(d, 0.0d) / ((double) count());
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        C5505OooOOO0.OoooOo0(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        double d = this.sumOfSquaresOfDeltas;
        C5505OooOOO0.Oooo0o(!Double.isNaN(d));
        return Math.max(d, 0.0d) / ((double) (this.count - 1));
    }

    public double sum() {
        return this.mean * ((double) this.count);
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer order = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(order);
        return order.array();
    }

    public String toString() {
        if (count() > 0) {
            C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
            o000oOoO.Wja3o2vx62(this.count, "count");
            o000oOoO.DxDJysLV5r("mean", this.mean);
            o000oOoO.DxDJysLV5r("populationStandardDeviation", populationStandardDeviation());
            o000oOoO.DxDJysLV5r("min", this.min);
            o000oOoO.DxDJysLV5r(AppLovinMediationProvider.MAX, this.max);
            return o000oOoO.toString();
        }
        C5376OooOOO0 o000oOoO2 = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO2.Wja3o2vx62(this.count, "count");
        return o000oOoO2.toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C5505OooOOO0.Oooo0O0(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterator<? extends Number> it2) {
        C5505OooOOO0.Oooo0o(it2.hasNext());
        double doubleValue = ((Number) it2.next()).doubleValue();
        long j = 1;
        while (it2.hasNext()) {
            double doubleValue2 = ((Number) it2.next()).doubleValue();
            j++;
            if (!C5479HISPj7KHQ7.o0ooOOo(doubleValue2) || !C5479HISPj7KHQ7.o0ooOOo(doubleValue)) {
                doubleValue = C5468OooO0OO.Wja3o2vx62(doubleValue, doubleValue2);
            } else {
                doubleValue = ((doubleValue2 - doubleValue) / ((double) j)) + doubleValue;
            }
        }
        return doubleValue;
    }

    public static Stats of(Iterator<? extends Number> it2) {
        C5468OooO0OO oooO0OO = new C5468OooO0OO();
        while (it2.hasNext()) {
            oooO0OO.HISPj7KHQ7(((Number) it2.next()).doubleValue());
        }
        return oooO0OO.eyd3OXAZgV();
    }

    public static double meanOf(double... dArr) {
        C5505OooOOO0.Oooo0o(dArr.length > 0);
        double d = dArr[0];
        for (int i = 1; i < dArr.length; i++) {
            double d2 = dArr[i];
            if (!C5479HISPj7KHQ7.o0ooOOo(d2) || !C5479HISPj7KHQ7.o0ooOOo(d)) {
                d = C5468OooO0OO.Wja3o2vx62(d, d2);
            } else {
                d = ((d2 - d) / ((double) (i + 1))) + d;
            }
        }
        return d;
    }

    public static Stats of(double... dArr) {
        C5468OooO0OO oooO0OO = new C5468OooO0OO();
        for (double HISPj7KHQ7 : dArr) {
            oooO0OO.HISPj7KHQ7(HISPj7KHQ7);
        }
        return oooO0OO.eyd3OXAZgV();
    }

    public static Stats of(int... iArr) {
        C5468OooO0OO oooO0OO = new C5468OooO0OO();
        for (int i : iArr) {
            oooO0OO.HISPj7KHQ7((double) i);
        }
        return oooO0OO.eyd3OXAZgV();
    }

    public static double meanOf(int... iArr) {
        C5505OooOOO0.Oooo0o(iArr.length > 0);
        double d = (double) iArr[0];
        for (int i = 1; i < iArr.length; i++) {
            double d2 = (double) iArr[i];
            if (!C5479HISPj7KHQ7.o0ooOOo(d2) || !C5479HISPj7KHQ7.o0ooOOo(d)) {
                d = C5468OooO0OO.Wja3o2vx62(d, d2);
            } else {
                d = ((d2 - d) / ((double) (i + 1))) + d;
            }
        }
        return d;
    }

    public static Stats of(long... jArr) {
        C5468OooO0OO oooO0OO = new C5468OooO0OO();
        for (long j : jArr) {
            oooO0OO.HISPj7KHQ7((double) j);
        }
        return oooO0OO.eyd3OXAZgV();
    }

    public static double meanOf(long... jArr) {
        C5505OooOOO0.Oooo0o(jArr.length > 0);
        double d = (double) jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            double d2 = (double) jArr[i];
            if (!C5479HISPj7KHQ7.o0ooOOo(d2) || !C5479HISPj7KHQ7.o0ooOOo(d)) {
                d = C5468OooO0OO.Wja3o2vx62(d, d2);
            } else {
                d = ((d2 - d) / ((double) (i + 1))) + d;
            }
        }
        return d;
    }
}
