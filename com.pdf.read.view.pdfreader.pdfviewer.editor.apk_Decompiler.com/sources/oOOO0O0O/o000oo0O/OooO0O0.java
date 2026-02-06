package oOOO0O0O.o000oo0O;

public final class OooO0O0 {
    private static final double UNSET = Double.MAX_VALUE;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5d;
    public double HISPj7KHQ7;
    public double Wja3o2vx62;
    private double mDampedFreq;
    private double mFinalPosition;
    private double mGammaMinus;
    private double mGammaPlus;
    private boolean mInitialized;
    private final cWbN6pumKk mMassState;
    private double mValueThreshold;
    private double mVelocityThreshold;

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.o000oo0O.cWbN6pumKk, java.lang.Object] */
    public OooO0O0() {
        this.HISPj7KHQ7 = Math.sqrt(1500.0d);
        this.Wja3o2vx62 = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new Object();
    }

    public final void BsUTWEAMAI(float f) {
        if (f > 0.0f) {
            this.HISPj7KHQ7 = Math.sqrt((double) f);
            this.mInitialized = false;
            return;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    public final void DxDJysLV5r(float f) {
        this.mFinalPosition = (double) f;
    }

    public final float HISPj7KHQ7() {
        return (float) this.mFinalPosition;
    }

    public final void R7N8DF4OVS(double d) {
        double abs = Math.abs(d);
        this.mValueThreshold = abs;
        this.mVelocityThreshold = abs * VELOCITY_THRESHOLD_MULTIPLIER;
    }

    public final boolean Wja3o2vx62(float f, float f2) {
        return ((double) Math.abs(f2)) < this.mVelocityThreshold && ((double) Math.abs(f - ((float) this.mFinalPosition))) < this.mValueThreshold;
    }

    public final cWbN6pumKk cWbN6pumKk(double d, double d2, long j) {
        double d3;
        double d4;
        if (!this.mInitialized) {
            if (this.mFinalPosition != UNSET) {
                double d5 = this.Wja3o2vx62;
                if (d5 > 1.0d) {
                    double d6 = this.HISPj7KHQ7;
                    this.mGammaPlus = (Math.sqrt((d5 * d5) - 1.0d) * d6) + ((-d5) * d6);
                    double d7 = this.Wja3o2vx62;
                    double d8 = this.HISPj7KHQ7;
                    this.mGammaMinus = ((-d7) * d8) - (Math.sqrt((d7 * d7) - 1.0d) * d8);
                } else if (d5 >= 0.0d && d5 < 1.0d) {
                    this.mDampedFreq = Math.sqrt(1.0d - (d5 * d5)) * this.HISPj7KHQ7;
                }
                this.mInitialized = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d9 = ((double) j) / 1000.0d;
        double d10 = d - this.mFinalPosition;
        double d11 = this.Wja3o2vx62;
        if (d11 > 1.0d) {
            double d12 = this.mGammaMinus;
            double d13 = this.mGammaPlus;
            double d14 = d10 - (((d12 * d10) - d2) / (d12 - d13));
            double d15 = ((d10 * d12) - d2) / (d12 - d13);
            d3 = (Math.pow(2.718281828459045d, this.mGammaPlus * d9) * d15) + (Math.pow(2.718281828459045d, d12 * d9) * d14);
            double d16 = this.mGammaMinus;
            double pow = Math.pow(2.718281828459045d, d16 * d9) * d14 * d16;
            double d17 = this.mGammaPlus;
            d4 = (Math.pow(2.718281828459045d, d17 * d9) * d15 * d17) + pow;
        } else if (d11 == 1.0d) {
            double d18 = this.HISPj7KHQ7;
            double d19 = (d18 * d10) + d2;
            double d20 = (d19 * d9) + d10;
            double pow2 = Math.pow(2.718281828459045d, (-d18) * d9) * d20;
            double pow3 = Math.pow(2.718281828459045d, (-this.HISPj7KHQ7) * d9) * d20;
            double d21 = this.HISPj7KHQ7;
            d4 = (Math.pow(2.718281828459045d, (-d21) * d9) * d19) + (pow3 * (-d21));
            d3 = pow2;
        } else {
            double d22 = 1.0d / this.mDampedFreq;
            double d23 = this.HISPj7KHQ7;
            double d24 = ((d11 * d23 * d10) + d2) * d22;
            double sin = ((Math.sin(this.mDampedFreq * d9) * d24) + (Math.cos(this.mDampedFreq * d9) * d10)) * Math.pow(2.718281828459045d, (-d11) * d23 * d9);
            double d25 = this.HISPj7KHQ7;
            double d26 = this.Wja3o2vx62;
            double d27 = (-d25) * sin * d26;
            double pow4 = Math.pow(2.718281828459045d, (-d26) * d25 * d9);
            double d28 = this.mDampedFreq;
            double d29 = sin;
            double d30 = (-d28) * d10;
            double d31 = this.mDampedFreq;
            d4 = (((Math.cos(d31 * d9) * d24 * d31) + (Math.sin(d28 * d9) * d30)) * pow4) + d27;
            d3 = d29;
        }
        cWbN6pumKk cwbn6pumkk = this.mMassState;
        cwbn6pumkk.HISPj7KHQ7 = (float) (d3 + this.mFinalPosition);
        cwbn6pumkk.Wja3o2vx62 = (float) d4;
        return cwbn6pumkk;
    }

    public final void eyd3OXAZgV() {
        this.Wja3o2vx62 = (double) 1.0f;
        this.mInitialized = false;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o000oo0O.cWbN6pumKk, java.lang.Object] */
    public OooO0O0(float f) {
        this.HISPj7KHQ7 = Math.sqrt(1500.0d);
        this.Wja3o2vx62 = 0.5d;
        this.mInitialized = false;
        this.mMassState = new Object();
        this.mFinalPosition = (double) f;
    }
}
