package androidx.compose.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EnterExitTransitionKt$createModifier$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ o00000O $alpha$delegate;
    final /* synthetic */ o00000O $scale$delegate;
    final /* synthetic */ o00000O $transformOrigin$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$createModifier$1(o00000O o00000o, o00000O o00000o2, o00000O o00000o3) {
        super(1);
        this.$alpha$delegate = o00000o;
        this.$scale$delegate = o00000o2;
        this.$transformOrigin$delegate = o00000o3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$graphicsLayer");
        o00000O o00000o = this.$alpha$delegate;
        int i = cWbN6pumKk.HISPj7KHQ7;
        C1111Oooo0O0 oooo0O0 = (C1111Oooo0O0) oooOOOO;
        oooo0O0.Oooo0OO(((Number) o00000o.getValue()).floatValue());
        oooo0O0.Ooooooo(((Number) this.$scale$delegate.getValue()).floatValue());
        oooo0O0.o0OoOo0(((Number) this.$scale$delegate.getValue()).floatValue());
        oooo0O0.o00Ooo(((C1120OoooO0O) this.$transformOrigin$delegate.getValue()).eyd3OXAZgV());
    }
}
