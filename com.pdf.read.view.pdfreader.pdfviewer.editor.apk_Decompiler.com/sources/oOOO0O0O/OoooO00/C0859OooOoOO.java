package oOOO0O0O.Ooooo00;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOoOO  reason: case insensitive filesystem */
public final class C0859OooOoOO implements C0833HISPj7KHQ7 {
    private final C0868Oooo0OO animationSpec;
    private final long durationNanos;
    private final C0880OyIbF7L6XB endVelocity;
    private final Object initialValue;
    private final C0880OyIbF7L6XB initialValueVector;
    private final C0880OyIbF7L6XB initialVelocityVector;
    private final Object targetValue;
    private final C0880OyIbF7L6XB targetValueVector;
    private final Oooo0 typeConverter;

    public C0859OooOoOO(C0832DxDJysLV5r dxDJysLV5r, Oooo0 oooo0, Object obj, Object obj2, C0880OyIbF7L6XB oyIbF7L6XB) {
        C0880OyIbF7L6XB oyIbF7L6XB2;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        C0868Oooo0OO HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7(oooo0);
        this.animationSpec = HISPj7KHQ7;
        this.typeConverter = oooo0;
        this.initialValue = obj;
        this.targetValue = obj2;
        C0867Oooo0O0 oooo0O0 = (C0867Oooo0O0) oooo0;
        C0880OyIbF7L6XB oyIbF7L6XB3 = (C0880OyIbF7L6XB) oooo0O0.Wja3o2vx62().invoke(obj);
        this.initialValueVector = oyIbF7L6XB3;
        C0880OyIbF7L6XB oyIbF7L6XB4 = (C0880OyIbF7L6XB) oooo0O0.Wja3o2vx62().invoke(obj2);
        this.targetValueVector = oyIbF7L6XB4;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB2 = C3595DxDJysLV5r.OooOOOO(oyIbF7L6XB);
        } else {
            C0880OyIbF7L6XB oyIbF7L6XB5 = (C0880OyIbF7L6XB) oooo0O0.Wja3o2vx62().invoke(obj);
            C8255OooO0o0.OooOOO0(oyIbF7L6XB5, "<this>");
            oyIbF7L6XB2 = oyIbF7L6XB5.eyd3OXAZgV();
        }
        this.initialVelocityVector = oyIbF7L6XB2;
        this.durationNanos = HISPj7KHQ7.Wja3o2vx62(oyIbF7L6XB3, oyIbF7L6XB4, oyIbF7L6XB2);
        this.endVelocity = HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB3, oyIbF7L6XB4, oyIbF7L6XB2);
    }

    public final Oooo0 BsUTWEAMAI() {
        return this.typeConverter;
    }

    public final long DxDJysLV5r() {
        return this.durationNanos;
    }

    public final boolean HISPj7KHQ7() {
        return this.animationSpec.HISPj7KHQ7();
    }

    public final Object R7N8DF4OVS(long j) {
        if (eyd3OXAZgV(j)) {
            return this.targetValue;
        }
        return ((C0867Oooo0O0) this.typeConverter).HISPj7KHQ7().invoke(this.animationSpec.cWbN6pumKk(j, this.initialValueVector, this.targetValueVector, this.initialVelocityVector));
    }

    public final Object SJowARcXwM() {
        return this.initialValue;
    }

    public final C0880OyIbF7L6XB Wja3o2vx62(long j) {
        if (eyd3OXAZgV(j)) {
            return this.endVelocity;
        }
        return this.animationSpec.DxDJysLV5r(j, this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
    }

    public final Object cWbN6pumKk() {
        return this.targetValue;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TargetBasedAnimation: ");
        sb.append(this.initialValue);
        sb.append(" -> ");
        sb.append(this.targetValue);
        sb.append(",initial velocity: ");
        sb.append(this.initialVelocityVector);
        sb.append(", duration: ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.durationNanos / 1000000, " ms");
    }
}
