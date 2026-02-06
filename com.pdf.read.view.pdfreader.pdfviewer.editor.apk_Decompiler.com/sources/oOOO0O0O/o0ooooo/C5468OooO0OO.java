package oOOO0O0O.o0OoooO;

import com.google.common.math.Stats;
import oOOO0O0O.o0OoooOO.C5479HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoooO.OooO0OO  reason: case insensitive filesystem */
public final class C5468OooO0OO {
    private long count = 0;
    private double max = Double.NaN;
    private double mean = 0.0d;
    private double min = Double.NaN;
    private double sumOfSquaresOfDeltas = 0.0d;

    public static double Wja3o2vx62(double d, double d2) {
        if (C5479HISPj7KHQ7.o0ooOOo(d)) {
            return d2;
        }
        if (C5479HISPj7KHQ7.o0ooOOo(d2) || d == d2) {
            return d;
        }
        return Double.NaN;
    }

    public final void HISPj7KHQ7(double d) {
        long j = this.count;
        if (j == 0) {
            this.count = 1;
            this.mean = d;
            this.min = d;
            this.max = d;
            if (!C5479HISPj7KHQ7.o0ooOOo(d)) {
                this.sumOfSquaresOfDeltas = Double.NaN;
                return;
            }
            return;
        }
        this.count = j + 1;
        if (!C5479HISPj7KHQ7.o0ooOOo(d) || !C5479HISPj7KHQ7.o0ooOOo(this.mean)) {
            this.mean = Wja3o2vx62(this.mean, d);
            this.sumOfSquaresOfDeltas = Double.NaN;
        } else {
            double d2 = this.mean;
            double d3 = d - d2;
            double d4 = (d3 / ((double) this.count)) + d2;
            this.mean = d4;
            this.sumOfSquaresOfDeltas = ((d - d4) * d3) + this.sumOfSquaresOfDeltas;
        }
        this.min = Math.min(this.min, d);
        this.max = Math.max(this.max, d);
    }

    public final Stats eyd3OXAZgV() {
        return new Stats(this.count, this.mean, this.sumOfSquaresOfDeltas, this.min, this.max);
    }
}
