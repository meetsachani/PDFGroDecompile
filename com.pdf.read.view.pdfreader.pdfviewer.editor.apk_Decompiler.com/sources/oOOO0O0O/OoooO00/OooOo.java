package oOOO0O0O.Ooooo00;

public final class OooOo {
    private double dampedFreq;
    private float dampingRatio = 1.0f;
    private float finalPosition = 1.0f;
    private double gammaMinus;
    private double gammaPlus;
    private boolean initialized;
    private double naturalFreq = Math.sqrt(50.0d);

    public final void BsUTWEAMAI(float f) {
        double d = this.naturalFreq;
        if (((float) (d * d)) > 0.0f) {
            this.naturalFreq = Math.sqrt((double) f);
            this.initialized = false;
            return;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    public final void DxDJysLV5r(float f) {
        this.finalPosition = f;
    }

    public final float HISPj7KHQ7() {
        return this.dampingRatio;
    }

    public final long R7N8DF4OVS(float f, float f2, long j) {
        double d;
        double d2;
        float f3 = f2;
        if (!this.initialized) {
            if (this.finalPosition != C0858OooOoO0.HISPj7KHQ7()) {
                float f4 = this.dampingRatio;
                double d3 = (double) f4;
                double d4 = d3 * d3;
                if (f4 > 1.0f) {
                    double d5 = this.naturalFreq;
                    double d6 = d4 - ((double) 1);
                    this.gammaPlus = (Math.sqrt(d6) * d5) + (((double) (-f4)) * d5);
                    double d7 = this.naturalFreq;
                    this.gammaMinus = (((double) (-this.dampingRatio)) * d7) - (Math.sqrt(d6) * d7);
                } else if (f4 >= 0.0f && f4 < 1.0f) {
                    this.dampedFreq = Math.sqrt(((double) 1) - d4) * this.naturalFreq;
                }
                this.initialized = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        float f5 = f - this.finalPosition;
        double d8 = ((double) j) / 1000.0d;
        float f6 = this.dampingRatio;
        if (f6 > 1.0f) {
            double d9 = (double) f5;
            double d10 = this.gammaMinus;
            double d11 = (double) f3;
            double d12 = this.gammaPlus;
            double d13 = d9 - (((d10 * d9) - d11) / (d10 - d12));
            double d14 = ((d9 * d10) - d11) / (d10 - d12);
            d = (Math.exp(this.gammaPlus * d8) * d14) + (Math.exp(d10 * d8) * d13);
            double d15 = this.gammaMinus;
            double exp = Math.exp(d15 * d8) * d13 * d15;
            double d16 = this.gammaPlus;
            d2 = (Math.exp(d16 * d8) * d14 * d16) + exp;
        } else if (f6 == 1.0f) {
            double d17 = (double) f3;
            double d18 = this.naturalFreq;
            double d19 = (double) f5;
            double d20 = (d18 * d19) + d17;
            double d21 = (d20 * d8) + d19;
            d = Math.exp((-d18) * d8) * d21;
            double exp2 = Math.exp((-this.naturalFreq) * d8) * d21;
            double d22 = this.naturalFreq;
            d2 = (Math.exp((-d22) * d8) * d20) + (exp2 * (-d22));
        } else {
            double d23 = ((double) 1) / this.dampedFreq;
            double d24 = this.naturalFreq;
            double d25 = (double) f5;
            double d26 = ((((double) f6) * d24 * d25) + ((double) f3)) * d23;
            double exp3 = Math.exp(((double) (-f6)) * d24 * d8) * ((Math.sin(this.dampedFreq * d8) * d26) + (Math.cos(this.dampedFreq * d8) * d25));
            double d27 = this.naturalFreq;
            float f7 = this.dampingRatio;
            double d28 = (-d27) * exp3 * ((double) f7);
            double exp4 = Math.exp(((double) (-f7)) * d27 * d8);
            double d29 = this.dampedFreq;
            double d30 = exp3;
            double sin = Math.sin(d29 * d8) * (-d29) * d25;
            double d31 = this.dampedFreq;
            d2 = (((Math.cos(d31 * d8) * d26 * d31) + sin) * exp4) + d28;
            d = d30;
        }
        long floatToIntBits = (long) Float.floatToIntBits((float) (d + ((double) this.finalPosition)));
        return (((long) Float.floatToIntBits((float) d2)) & 4294967295L) | (floatToIntBits << 32);
    }

    public final float Wja3o2vx62() {
        double d = this.naturalFreq;
        return (float) (d * d);
    }

    public final void eyd3OXAZgV(float f) {
        if (f >= 0.0f) {
            this.dampingRatio = f;
            this.initialized = false;
            return;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }
}
