package oOOO0O0O.Ooooo00;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;

/* renamed from: oOOO0O0O.Ooooo00.OoooO00  reason: case insensitive filesystem */
public final class C0875OoooO00 implements C0864Oooo {
    private final C0835OooO00o anims;
    private C0880OyIbF7L6XB endVelocityVector;
    private C0880OyIbF7L6XB valueVector;
    private C0880OyIbF7L6XB velocityVector;

    public C0875OoooO00(C0835OooO00o oooO00o) {
        this.anims = oooO00o;
    }

    public final C0880OyIbF7L6XB DxDJysLV5r(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C0880OyIbF7L6XB oyIbF7L6XB4 = oyIbF7L6XB;
        C0880OyIbF7L6XB oyIbF7L6XB5 = oyIbF7L6XB2;
        C0880OyIbF7L6XB oyIbF7L6XB6 = oyIbF7L6XB3;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB4, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB5, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB6, "initialVelocity");
        if (this.velocityVector == null) {
            this.velocityVector = oyIbF7L6XB3.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB7 = this.velocityVector;
        if (oyIbF7L6XB7 != null) {
            int Wja3o2vx62 = oyIbF7L6XB7.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB8 = this.velocityVector;
                if (oyIbF7L6XB8 != null) {
                    oyIbF7L6XB8.BsUTWEAMAI(this.anims.get(i).Wja3o2vx62(oyIbF7L6XB4.HISPj7KHQ7(i), oyIbF7L6XB5.HISPj7KHQ7(i), oyIbF7L6XB6.HISPj7KHQ7(i), j), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("velocityVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB9 = this.velocityVector;
            if (oyIbF7L6XB9 != null) {
                return oyIbF7L6XB9;
            }
            C8255OooO0o0.Ooooo00("velocityVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("velocityVector");
        throw null;
    }

    public final long Wja3o2vx62(C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        C8304cWbN6pumKk R7N8DF4OVS = C6676OooO0o.o0000oo(0, oyIbF7L6XB.Wja3o2vx62()).iterator();
        long j = 0;
        while (R7N8DF4OVS.hasNext()) {
            int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
            j = Math.max(j, this.anims.get(HISPj7KHQ7).DxDJysLV5r(oyIbF7L6XB.HISPj7KHQ7(HISPj7KHQ7), oyIbF7L6XB2.HISPj7KHQ7(HISPj7KHQ7), oyIbF7L6XB3.HISPj7KHQ7(HISPj7KHQ7)));
        }
        return j;
    }

    public final C0880OyIbF7L6XB cWbN6pumKk(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C0880OyIbF7L6XB oyIbF7L6XB4 = oyIbF7L6XB;
        C0880OyIbF7L6XB oyIbF7L6XB5 = oyIbF7L6XB2;
        C0880OyIbF7L6XB oyIbF7L6XB6 = oyIbF7L6XB3;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB4, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB5, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB6, "initialVelocity");
        if (this.valueVector == null) {
            this.valueVector = oyIbF7L6XB.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB7 = this.valueVector;
        if (oyIbF7L6XB7 != null) {
            int Wja3o2vx62 = oyIbF7L6XB7.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB8 = this.valueVector;
                if (oyIbF7L6XB8 != null) {
                    oyIbF7L6XB8.BsUTWEAMAI(this.anims.get(i).BsUTWEAMAI(oyIbF7L6XB4.HISPj7KHQ7(i), oyIbF7L6XB5.HISPj7KHQ7(i), oyIbF7L6XB6.HISPj7KHQ7(i), j), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("valueVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB9 = this.valueVector;
            if (oyIbF7L6XB9 != null) {
                return oyIbF7L6XB9;
            }
            C8255OooO0o0.Ooooo00("valueVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("valueVector");
        throw null;
    }

    public final C0880OyIbF7L6XB eyd3OXAZgV(C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        if (this.endVelocityVector == null) {
            this.endVelocityVector = oyIbF7L6XB3.eyd3OXAZgV();
        }
        C0880OyIbF7L6XB oyIbF7L6XB4 = this.endVelocityVector;
        if (oyIbF7L6XB4 != null) {
            int Wja3o2vx62 = oyIbF7L6XB4.Wja3o2vx62();
            int i = 0;
            while (i < Wja3o2vx62) {
                C0880OyIbF7L6XB oyIbF7L6XB5 = this.endVelocityVector;
                if (oyIbF7L6XB5 != null) {
                    oyIbF7L6XB5.BsUTWEAMAI(this.anims.get(i).eyd3OXAZgV(oyIbF7L6XB.HISPj7KHQ7(i), oyIbF7L6XB2.HISPj7KHQ7(i), oyIbF7L6XB3.HISPj7KHQ7(i)), i);
                    i++;
                } else {
                    C8255OooO0o0.Ooooo00("endVelocityVector");
                    throw null;
                }
            }
            C0880OyIbF7L6XB oyIbF7L6XB6 = this.endVelocityVector;
            if (oyIbF7L6XB6 != null) {
                return oyIbF7L6XB6;
            }
            C8255OooO0o0.Ooooo00("endVelocityVector");
            throw null;
        }
        C8255OooO0o0.Ooooo00("endVelocityVector");
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0875OoooO00(C0845OooOO0o oooOO0o) {
        this((C0835OooO00o) new eyd3OXAZgV(oooOO0o, 10));
        C8255OooO0o0.OooOOO0(oooOO0o, "anim");
    }
}
