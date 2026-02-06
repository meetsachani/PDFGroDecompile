package oOOO0O0O.Ooooo00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OoooOOO  reason: case insensitive filesystem */
public final class C0878OoooOOO implements C0872Oooo0oo {
    private final C0875OoooO00 anim;
    private final int delayMillis;
    private final int durationMillis;
    private final C0842OooO0oo easing;

    public C0878OoooOOO(int i, int i2, C0842OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "easing");
        this.durationMillis = i;
        this.delayMillis = i2;
        this.easing = oooO0oo;
        this.anim = new C0875OoooO00((C0845OooOO0o) new C0846OooOOO(i, i2, oooO0oo));
    }

    public final int BsUTWEAMAI() {
        return this.delayMillis;
    }

    public final C0880OyIbF7L6XB DxDJysLV5r(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        return this.anim.DxDJysLV5r(j, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB3);
    }

    public final int R7N8DF4OVS() {
        return this.durationMillis;
    }

    public final C0880OyIbF7L6XB cWbN6pumKk(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        return this.anim.cWbN6pumKk(j, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB3);
    }
}
