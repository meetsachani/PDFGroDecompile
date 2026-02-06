package oOOO0O0O.Ooooo00;

import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooO0Oo  reason: case insensitive filesystem */
public final class C0838OooO0Oo implements C0833HISPj7KHQ7 {
    private final C0871Oooo0oO animationSpec;
    private final long durationNanos;
    private final C0880OyIbF7L6XB endVelocity;
    private final Object initialValue;
    private final C0880OyIbF7L6XB initialValueVector;
    private final C0880OyIbF7L6XB initialVelocityVector;
    private final boolean isInfinite;
    private final Object targetValue;
    private final Oooo0 typeConverter;

    public C0838OooO0Oo(C0840OooO0o0 oooO0o0, Oooo0 oooo0, Object obj, C0880OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oooO0o0, "animationSpec");
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialVelocityVector");
        C0874OoooO0 HISPj7KHQ7 = ((C0839OooO0o) oooO0o0).HISPj7KHQ7(oooo0);
        this.animationSpec = HISPj7KHQ7;
        this.typeConverter = oooo0;
        this.initialValue = obj;
        C0867Oooo0O0 oooo0O0 = (C0867Oooo0O0) oooo0;
        C0880OyIbF7L6XB oyIbF7L6XB2 = (C0880OyIbF7L6XB) oooo0O0.Wja3o2vx62().invoke(obj);
        this.initialValueVector = oyIbF7L6XB2;
        this.initialVelocityVector = C3595DxDJysLV5r.OooOOOO(oyIbF7L6XB);
        this.targetValue = oooo0O0.HISPj7KHQ7().invoke(HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB2, oyIbF7L6XB));
        long Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(oyIbF7L6XB2, oyIbF7L6XB);
        this.durationNanos = Wja3o2vx62;
        C0880OyIbF7L6XB OooOOOO = C3595DxDJysLV5r.OooOOOO(HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx62, oyIbF7L6XB2, oyIbF7L6XB));
        this.endVelocity = OooOOOO;
        int Wja3o2vx622 = OooOOOO.Wja3o2vx62();
        for (int i = 0; i < Wja3o2vx622; i++) {
            C0880OyIbF7L6XB oyIbF7L6XB3 = this.endVelocity;
            oyIbF7L6XB3.BsUTWEAMAI(C6676OooO0o.Oooo(oyIbF7L6XB3.HISPj7KHQ7(i), -((C0874OoooO0) this.animationSpec).HISPj7KHQ7(), ((C0874OoooO0) this.animationSpec).HISPj7KHQ7()), i);
        }
    }

    public final Oooo0 BsUTWEAMAI() {
        return this.typeConverter;
    }

    public final long DxDJysLV5r() {
        return this.durationNanos;
    }

    public final boolean HISPj7KHQ7() {
        return this.isInfinite;
    }

    public final Object R7N8DF4OVS(long j) {
        if (eyd3OXAZgV(j)) {
            return this.targetValue;
        }
        return ((C0867Oooo0O0) this.typeConverter).HISPj7KHQ7().invoke(((C0874OoooO0) this.animationSpec).DxDJysLV5r(j, this.initialValueVector, this.initialVelocityVector));
    }

    public final C0880OyIbF7L6XB Wja3o2vx62(long j) {
        if (eyd3OXAZgV(j)) {
            return this.endVelocity;
        }
        return ((C0874OoooO0) this.animationSpec).BsUTWEAMAI(j, this.initialValueVector, this.initialVelocityVector);
    }

    public final Object cWbN6pumKk() {
        return this.targetValue;
    }
}
