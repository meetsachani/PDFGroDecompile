package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Oooo000 implements o00000O {
    private final C3036Oooo0oO animation$delegate;
    private final C3036Oooo0oO animationSpec$delegate;
    private final C0844OooOO0O interruptionSpec;
    private final C3036Oooo0oO isFinished$delegate;
    private final String label;
    private final C3036Oooo0oO needsReset$delegate;
    public final /* synthetic */ cWbN6pumKk o0000OO0;
    private final C3036Oooo0oO offsetTimeNanos$delegate;
    private final C3036Oooo0oO targetValue$delegate;
    private final Oooo0 typeConverter;
    private final C3036Oooo0oO value$delegate;
    private C0880OyIbF7L6XB velocityVector;

    public Oooo000(cWbN6pumKk cwbn6pumkk, Object obj, C0880OyIbF7L6XB oyIbF7L6XB, Oooo0 oooo0, String str) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialVelocityVector");
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        C8255OooO0o0.OooOOO0(str, "label");
        this.o0000OO0 = cwbn6pumkk;
        this.typeConverter = oooo0;
        this.label = str;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        ParcelableSnapshotMutableState cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.targetValue$delegate = cWbN6pumKk;
        Object obj2 = null;
        ParcelableSnapshotMutableState cWbN6pumKk2 = BsUTWEAMAI.cWbN6pumKk(OooO0O0.OooOoo(0.0f, (Object) null, 7), oooo00o);
        this.animationSpec$delegate = cWbN6pumKk2;
        this.animation$delegate = BsUTWEAMAI.cWbN6pumKk(new C0859OooOoOO((C0844OooOO0O) cWbN6pumKk2.getValue(), oooo0, obj, cWbN6pumKk.getValue(), oyIbF7L6XB), oooo00o);
        this.isFinished$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
        this.offsetTimeNanos$delegate = BsUTWEAMAI.cWbN6pumKk(0L, oooo00o);
        this.needsReset$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.velocityVector = oyIbF7L6XB;
        Float f = (Float) C0879OoooOOo.Wja3o2vx62().get(oooo0);
        if (f != null) {
            float floatValue = f.floatValue();
            C0880OyIbF7L6XB oyIbF7L6XB2 = (C0880OyIbF7L6XB) ((C0867Oooo0O0) oooo0).Wja3o2vx62().invoke(obj);
            int Wja3o2vx62 = oyIbF7L6XB2.Wja3o2vx62();
            for (int i = 0; i < Wja3o2vx62; i++) {
                oyIbF7L6XB2.BsUTWEAMAI(floatValue, i);
            }
            obj2 = ((C0867Oooo0O0) this.typeConverter).HISPj7KHQ7().invoke(oyIbF7L6XB2);
        }
        this.interruptionSpec = OooO0O0.OooOoo(0.0f, obj2, 3);
    }

    public static void cWbN6pumKk(Oooo000 oooo000, Object obj, boolean z, int i) {
        if ((i & 1) != 0) {
            obj = oooo000.value$delegate.getValue();
        }
        Object obj2 = obj;
        if ((i & 2) != 0) {
            z = false;
        }
        oooo000.animation$delegate.setValue(new C0859OooOoOO(z ? ((C0844OooOO0O) oooo000.animationSpec$delegate.getValue()) instanceof C0857OooOoO ? (C0844OooOO0O) oooo000.animationSpec$delegate.getValue() : oooo000.interruptionSpec : (C0844OooOO0O) oooo000.animationSpec$delegate.getValue(), oooo000.typeConverter, obj2, oooo000.targetValue$delegate.getValue(), oooo000.velocityVector));
        cWbN6pumKk.eyd3OXAZgV(oooo000.o0000OO0);
    }

    public final void BsUTWEAMAI(long j) {
        this.value$delegate.setValue(Wja3o2vx62().R7N8DF4OVS(j));
        this.velocityVector = Wja3o2vx62().Wja3o2vx62(j);
    }

    public final void DxDJysLV5r(long j, float f) {
        long DxDJysLV5r = f == 0.0f ? Wja3o2vx62().DxDJysLV5r() : (long) (((float) (j - ((Number) this.offsetTimeNanos$delegate.getValue()).longValue())) / f);
        this.value$delegate.setValue(Wja3o2vx62().R7N8DF4OVS(DxDJysLV5r));
        this.velocityVector = Wja3o2vx62().Wja3o2vx62(DxDJysLV5r);
        if (Wja3o2vx62().eyd3OXAZgV(DxDJysLV5r)) {
            this.isFinished$delegate.setValue(Boolean.TRUE);
            this.offsetTimeNanos$delegate.setValue(0L);
        }
    }

    public final void OooO00o(Object obj, C0844OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "animationSpec");
        if (!C8255OooO0o0.OooO0o(this.targetValue$delegate.getValue(), obj) || ((Boolean) this.needsReset$delegate.getValue()).booleanValue()) {
            this.targetValue$delegate.setValue(obj);
            this.animationSpec$delegate.setValue(oooOO0O);
            cWbN6pumKk(this, (Object) null, !eyd3OXAZgV(), 1);
            this.isFinished$delegate.setValue(Boolean.FALSE);
            this.offsetTimeNanos$delegate.setValue(Long.valueOf(this.o0000OO0.OooO00o()));
            R7N8DF4OVS(false);
        }
    }

    public final void OyIbF7L6XB(Object obj, Object obj2, C0844OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "animationSpec");
        this.targetValue$delegate.setValue(obj2);
        this.animationSpec$delegate.setValue(oooOO0O);
        if (!C8255OooO0o0.OooO0o(Wja3o2vx62().SJowARcXwM(), obj) || !C8255OooO0o0.OooO0o(Wja3o2vx62().cWbN6pumKk(), obj2)) {
            cWbN6pumKk(this, obj, false, 2);
        }
    }

    public final void R7N8DF4OVS(boolean z) {
        this.needsReset$delegate.setValue(Boolean.valueOf(z));
    }

    public final C0859OooOoOO Wja3o2vx62() {
        return (C0859OooOoOO) this.animation$delegate.getValue();
    }

    public final boolean eyd3OXAZgV() {
        return ((Boolean) this.isFinished$delegate.getValue()).booleanValue();
    }

    public final Object getValue() {
        return this.value$delegate.getValue();
    }
}
