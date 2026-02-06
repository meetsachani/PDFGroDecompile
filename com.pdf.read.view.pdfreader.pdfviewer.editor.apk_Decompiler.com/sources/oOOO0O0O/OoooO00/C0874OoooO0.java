package oOOO0O0O.Ooooo00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OoooO0  reason: case insensitive filesystem */
public final class C0874OoooO0 implements C0871Oooo0oO {
    private final float absVelocityThreshold = 0.0f;
    private final C0847OooOOO0 floatDecaySpec;
    private C0880OyIbF7L6XB targetVector;
    private C0880OyIbF7L6XB valueVector;
    private C0880OyIbF7L6XB velocityVector;

    public C0874OoooO0(C0847OooOOO0 oooOOO0) {
        C8255OooO0o0.OooOOO0(oooOOO0, "floatDecaySpec");
        this.floatDecaySpec = oooOOO0;
    }

    public final C0880OyIbF7L6XB BsUTWEAMAI(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "initialVelocity");
        if (this.velocityVector == null) {
            this.velocityVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB3 = this.velocityVector;
        if (oyIbF7L6XB3 != null) {
            int Wja3o2vx62 = oyIbF7L6XB3.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB4 = this.velocityVector;
                if (oyIbF7L6XB4 != null) {
                    oyIbF7L6XB4.BsUTWEAMAI(this.floatDecaySpec.DxDJysLV5r(j, oyIbF7L6XB2.HISPj7KHQ7(i)), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("velocityVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB5 = this.velocityVector;
            if (oyIbF7L6XB5 != null) {
                return oyIbF7L6XB5;
            }
            C8255OooO0o0.Ooooo00("velocityVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("velocityVector");
        throw null;
    }

    public final C0880OyIbF7L6XB DxDJysLV5r(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "initialVelocity");
        if (this.valueVector == null) {
            this.valueVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB3 = this.valueVector;
        if (oyIbF7L6XB3 != null) {
            int Wja3o2vx62 = oyIbF7L6XB3.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB4 = this.valueVector;
                if (oyIbF7L6XB4 != null) {
                    oyIbF7L6XB4.BsUTWEAMAI(this.floatDecaySpec.HISPj7KHQ7(oyIbF7L6XB.HISPj7KHQ7(i), oyIbF7L6XB2.HISPj7KHQ7(i), j), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("valueVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB5 = this.valueVector;
            if (oyIbF7L6XB5 != null) {
                return oyIbF7L6XB5;
            }
            C8255OooO0o0.Ooooo00("valueVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("valueVector");
        throw null;
    }

    public final float HISPj7KHQ7() {
        return this.absVelocityThreshold;
    }

    public final long Wja3o2vx62(C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "initialVelocity");
        if (this.velocityVector == null) {
            this.velocityVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB3 = this.velocityVector;
        if (oyIbF7L6XB3 != null) {
            int Wja3o2vx62 = oyIbF7L6XB3.Wja3o2vx62();
            long j = 0;
            for (int i = 0; i < Wja3o2vx62; i++) {
                j = Math.max(j, this.floatDecaySpec.Wja3o2vx62(oyIbF7L6XB2.HISPj7KHQ7(i)));
            }
            return j;
        }
        C8255OooO0o0.Ooooo00("velocityVector");
        throw null;
    }

    public final C0880OyIbF7L6XB eyd3OXAZgV(C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "initialVelocity");
        if (this.targetVector == null) {
            this.targetVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB3 = this.targetVector;
        if (oyIbF7L6XB3 != null) {
            int Wja3o2vx62 = oyIbF7L6XB3.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB4 = this.targetVector;
                if (oyIbF7L6XB4 != null) {
                    oyIbF7L6XB4.BsUTWEAMAI(this.floatDecaySpec.eyd3OXAZgV(oyIbF7L6XB.HISPj7KHQ7(i), oyIbF7L6XB2.HISPj7KHQ7(i)), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("targetVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB5 = this.targetVector;
            if (oyIbF7L6XB5 != null) {
                return oyIbF7L6XB5;
            }
            C8255OooO0o0.Ooooo00("targetVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("targetVector");
        throw null;
    }
}
