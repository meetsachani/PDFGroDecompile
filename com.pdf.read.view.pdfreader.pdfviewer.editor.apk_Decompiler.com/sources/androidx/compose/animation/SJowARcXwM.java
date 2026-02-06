package androidx.compose.animation;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0809OooO0Oo;
import oOOO0O0O.OoooOoo.C0814OooOO0;
import oOOO0O0O.OoooOoo.C0829cWbN6pumKk;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0860OooOoo;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class SJowARcXwM extends C0814OooOO0 {
    private final o00000O alignment;
    private DxDJysLV5r currentAlignment;
    private final o00000O expand;
    private final C0860OooOoo offsetAnimation;
    private final o00000O shrink;
    private final C0860OooOoo sizeAnimation;
    private final Function1<C0862OooOooO, C0844OooOO0O> sizeTransitionSpec = new ExpandShrinkModifier$sizeTransitionSpec$1(this);

    public SJowARcXwM(C0860OooOoo oooOoo, C0860OooOoo oooOoo2, o00000O o00000o, o00000O o00000o2, C3036Oooo0oO oooo0oO) {
        C8255OooO0o0.OooOOO0(oooOoo, "sizeAnimation");
        C8255OooO0o0.OooOOO0(oooOoo2, "offsetAnimation");
        C8255OooO0o0.OooOOO0(o00000o, "expand");
        C8255OooO0o0.OooOOO0(o00000o2, "shrink");
        this.sizeAnimation = oooOoo;
        this.offsetAnimation = oooOoo2;
        this.expand = o00000o;
        this.shrink = o00000o2;
        this.alignment = oooo0oO;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        long HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        long eyd3OXAZgV = C9591OooOO0o.eyd3OXAZgV(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO());
        long DxDJysLV5r = ((C1488OyIbF7L6XB) this.sizeAnimation.HISPj7KHQ7(this.sizeTransitionSpec, new ExpandShrinkModifier$measure$currentSize$1(this, eyd3OXAZgV)).getValue()).DxDJysLV5r();
        long DxDJysLV5r2 = ((C1492cWbN6pumKk) this.offsetAnimation.HISPj7KHQ7(ExpandShrinkModifier$measure$offsetDelta$1.INSTANCE, new ExpandShrinkModifier$measure$offsetDelta$2(this, eyd3OXAZgV)).getValue()).DxDJysLV5r();
        DxDJysLV5r dxDJysLV5r = this.currentAlignment;
        if (dxDJysLV5r != null) {
            HISPj7KHQ7 = ((cWbN6pumKk) dxDJysLV5r).HISPj7KHQ7(eyd3OXAZgV, DxDJysLV5r, LayoutDirection.Ltr);
        } else {
            HISPj7KHQ7 = C1492cWbN6pumKk.Zero;
        }
        return oooOOOo.OooOooo((int) (DxDJysLV5r >> 32), (int) (DxDJysLV5r & 4294967295L), HISPj7KHQ7.BsUTWEAMAI(), new ExpandShrinkModifier$measure$1(cWbN6pumKk, HISPj7KHQ7, DxDJysLV5r2));
    }

    public final o00000O OooO0O0() {
        return this.shrink;
    }

    public final void OooO0Oo(DxDJysLV5r dxDJysLV5r) {
        this.currentAlignment = dxDJysLV5r;
    }

    public final long OooO0o(EnterExitState enterExitState, long j) {
        C8255OooO0o0.OooOOO0(enterExitState, "targetState");
        if (this.currentAlignment == null) {
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            return C1492cWbN6pumKk.Zero;
        } else if (this.alignment.getValue() == null) {
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            return C1492cWbN6pumKk.Zero;
        } else if (C8255OooO0o0.OooO0o(this.currentAlignment, this.alignment.getValue())) {
            int i3 = C1492cWbN6pumKk.HISPj7KHQ7;
            return C1492cWbN6pumKk.Zero;
        } else {
            int i4 = C0809OooO0Oo.HISPj7KHQ7[enterExitState.ordinal()];
            if (i4 == 1) {
                int i5 = C1492cWbN6pumKk.HISPj7KHQ7;
                return C1492cWbN6pumKk.Zero;
            } else if (i4 == 2) {
                int i6 = C1492cWbN6pumKk.HISPj7KHQ7;
                return C1492cWbN6pumKk.Zero;
            } else if (i4 == 3) {
                C0829cWbN6pumKk cwbn6pumkk = (C0829cWbN6pumKk) this.shrink.getValue();
                if (cwbn6pumkk != null) {
                    long DxDJysLV5r = ((C1488OyIbF7L6XB) cwbn6pumkk.DxDJysLV5r().invoke(new C1488OyIbF7L6XB(j))).DxDJysLV5r();
                    Object value = this.alignment.getValue();
                    C8255OooO0o0.OooOO0(value);
                    long j2 = j;
                    long j3 = DxDJysLV5r;
                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                    long HISPj7KHQ7 = ((cWbN6pumKk) ((DxDJysLV5r) value)).HISPj7KHQ7(j2, j3, layoutDirection);
                    DxDJysLV5r dxDJysLV5r = this.currentAlignment;
                    C8255OooO0o0.OooOO0(dxDJysLV5r);
                    long HISPj7KHQ72 = ((cWbN6pumKk) dxDJysLV5r).HISPj7KHQ7(j2, j3, layoutDirection);
                    int i7 = C1492cWbN6pumKk.HISPj7KHQ7;
                    return Wja3o2vx62.HISPj7KHQ7(((int) (HISPj7KHQ7 >> 32)) - ((int) (HISPj7KHQ72 >> 32)), ((int) (HISPj7KHQ7 & 4294967295L)) - ((int) (HISPj7KHQ72 & 4294967295L)));
                }
                int i8 = C1492cWbN6pumKk.HISPj7KHQ7;
                return C1492cWbN6pumKk.Zero;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final long OooO0o0(EnterExitState enterExitState, long j) {
        C8255OooO0o0.OooOOO0(enterExitState, "targetState");
        C0829cWbN6pumKk cwbn6pumkk = (C0829cWbN6pumKk) this.expand.getValue();
        long DxDJysLV5r = cwbn6pumkk != null ? ((C1488OyIbF7L6XB) cwbn6pumkk.DxDJysLV5r().invoke(new C1488OyIbF7L6XB(j))).DxDJysLV5r() : j;
        C0829cWbN6pumKk cwbn6pumkk2 = (C0829cWbN6pumKk) this.shrink.getValue();
        long DxDJysLV5r2 = cwbn6pumkk2 != null ? ((C1488OyIbF7L6XB) cwbn6pumkk2.DxDJysLV5r().invoke(new C1488OyIbF7L6XB(j))).DxDJysLV5r() : j;
        int i = C0809OooO0Oo.HISPj7KHQ7[enterExitState.ordinal()];
        if (i == 1) {
            return j;
        }
        if (i == 2) {
            return DxDJysLV5r;
        }
        if (i == 3) {
            return DxDJysLV5r2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final DxDJysLV5r R7N8DF4OVS() {
        return this.currentAlignment;
    }

    public final o00000O SJowARcXwM() {
        return this.expand;
    }
}
