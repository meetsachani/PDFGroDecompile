package com.google.common.math;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooO.C5463BsUTWEAMAI;
import oOOO0O0O.o0OoooO.C5469OyIbF7L6XB;
import oOOO0O0O.o0OoooO.C5470R7N8DF4OVS;
import oOOO0O0O.o0OoooO.C5471SJowARcXwM;
import oOOO0O0O.o0OoooO.C5473cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class PairedStats implements Serializable {
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    public PairedStats(Stats stats, Stats stats2, double d) {
        this.xStats = stats;
        this.yStats = stats2;
        this.sumOfProductsOfDeltas = d;
    }

    private static double ensureInUnitRange(double d) {
        if (d >= 1.0d) {
            return 1.0d;
        }
        if (d <= -1.0d) {
            return -1.0d;
        }
        return d;
    }

    private static double ensurePositive(double d) {
        if (d > 0.0d) {
            return d;
        }
        return Double.MIN_VALUE;
    }

    public static PairedStats fromByteArray(byte[] bArr) {
        bArr.getClass();
        C5505OooOOO0.Oooo0O0(88, bArr.length, "Expected PairedStats.BYTES = %s, got %s", bArr.length == 88);
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(order), Stats.readFrom(order), order.getDouble());
    }

    public long count() {
        return this.xStats.count();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.xStats.equals(pairedStats.xStats) && this.yStats.equals(pairedStats.yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(pairedStats.sumOfProductsOfDeltas);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas)});
    }

    public C5469OyIbF7L6XB leastSquaresFit() {
        boolean z = false;
        C5505OooOOO0.OoooOo0(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return C5470R7N8DF4OVS.HISPj7KHQ7;
        }
        double sumOfSquaresOfDeltas = this.xStats.sumOfSquaresOfDeltas();
        if (sumOfSquaresOfDeltas <= 0.0d) {
            if (this.yStats.sumOfSquaresOfDeltas() > 0.0d) {
                z = true;
            }
            C5505OooOOO0.OoooOo0(z);
            double mean = this.xStats.mean();
            C5505OooOOO0.Oooo0o(C8255OooO0o0.Oooo0oO(mean));
            return new C5471SJowARcXwM(mean);
        } else if (this.yStats.sumOfSquaresOfDeltas() > 0.0d) {
            double mean2 = this.xStats.mean();
            double mean3 = this.yStats.mean();
            if (C8255OooO0o0.Oooo0oO(mean2) && C8255OooO0o0.Oooo0oO(mean3)) {
                z = true;
            }
            C5505OooOOO0.Oooo0o(z);
            return new C5463BsUTWEAMAI(mean2, mean3).HISPj7KHQ7(this.sumOfProductsOfDeltas / sumOfSquaresOfDeltas);
        } else {
            double mean4 = this.yStats.mean();
            C5505OooOOO0.Oooo0o(C8255OooO0o0.Oooo0oO(mean4));
            return new C5473cWbN6pumKk(0.0d, mean4);
        }
    }

    public double pearsonsCorrelationCoefficient() {
        boolean z = false;
        C5505OooOOO0.OoooOo0(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return Double.NaN;
        }
        double sumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
        double sumOfSquaresOfDeltas2 = yStats().sumOfSquaresOfDeltas();
        C5505OooOOO0.OoooOo0(sumOfSquaresOfDeltas > 0.0d);
        if (sumOfSquaresOfDeltas2 > 0.0d) {
            z = true;
        }
        C5505OooOOO0.OoooOo0(z);
        return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(ensurePositive(sumOfSquaresOfDeltas * sumOfSquaresOfDeltas2)));
    }

    public double populationCovariance() {
        C5505OooOOO0.OoooOo0(count() != 0);
        return this.sumOfProductsOfDeltas / ((double) count());
    }

    public double sampleCovariance() {
        C5505OooOOO0.OoooOo0(count() > 1);
        return this.sumOfProductsOfDeltas / ((double) (count() - 1));
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer order = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(order);
        this.yStats.writeTo(order);
        order.putDouble(this.sumOfProductsOfDeltas);
        return order.array();
    }

    public String toString() {
        if (count() > 0) {
            C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
            o000oOoO.eyd3OXAZgV(this.xStats, "xStats");
            o000oOoO.eyd3OXAZgV(this.yStats, "yStats");
            o000oOoO.DxDJysLV5r("populationCovariance", populationCovariance());
            return o000oOoO.toString();
        }
        C5376OooOOO0 o000oOoO2 = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO2.eyd3OXAZgV(this.xStats, "xStats");
        o000oOoO2.eyd3OXAZgV(this.yStats, "yStats");
        return o000oOoO2.toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}
