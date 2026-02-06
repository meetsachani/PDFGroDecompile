package androidx.compose.animation;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0814OooOO0;
import oOOO0O0O.OoooOoo.C0822OooOOo0;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0860OooOoo;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class OooO00o extends C0814OooOO0 {
    private final C0860OooOoo lazyAnimation;
    private final o00000O slideIn;
    private final o00000O slideOut;
    private final Function1<C0862OooOooO, C0844OooOO0O> transitionSpec = new SlideModifier$transitionSpec$1(this);

    public OooO00o(C0860OooOoo oooOoo, o00000O o00000o, o00000O o00000o2) {
        C8255OooO0o0.OooOOO0(oooOoo, "lazyAnimation");
        C8255OooO0o0.OooOOO0(o00000o, "slideIn");
        C8255OooO0o0.OooOOO0(o00000o2, "slideOut");
        this.lazyAnimation = oooOoo;
        this.slideIn = o00000o;
        this.slideOut = o00000o2;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new SlideModifier$measure$1(this, cWbN6pumKk, C9591OooOO0o.eyd3OXAZgV(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO())));
    }

    public final o00000O OooO0O0() {
        return this.slideOut;
    }

    public final Function1 OooO0Oo() {
        return this.transitionSpec;
    }

    public final long OooO0o0(EnterExitState enterExitState) {
        C8255OooO0o0.OooOOO0(enterExitState, "targetState");
        C2371HISPj7KHQ7.OooOo00(this.slideIn.getValue());
        long HISPj7KHQ7 = C1492cWbN6pumKk.Zero;
        C2371HISPj7KHQ7.OooOo00(this.slideOut.getValue());
        long HISPj7KHQ72 = C1492cWbN6pumKk.Zero;
        int i = C0822OooOOo0.HISPj7KHQ7[enterExitState.ordinal()];
        if (i == 1) {
            return C1492cWbN6pumKk.Zero;
        }
        if (i == 2) {
            return HISPj7KHQ7;
        }
        if (i == 3) {
            return HISPj7KHQ72;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final C0860OooOoo R7N8DF4OVS() {
        return this.lazyAnimation;
    }

    public final o00000O SJowARcXwM() {
        return this.slideIn;
    }
}
