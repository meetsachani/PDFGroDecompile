package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class MenuKt$DropdownMenuContent$1$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ o00000O $alpha$delegate;
    final /* synthetic */ o00000O $scale$delegate;
    final /* synthetic */ C3036Oooo0oO $transformOriginState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MenuKt$DropdownMenuContent$1$1(C3036Oooo0oO oooo0oO, o00000O o00000o, o00000O o00000o2) {
        super(1);
        this.$transformOriginState = oooo0oO;
        this.$scale$delegate = o00000o;
        this.$alpha$delegate = o00000o2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$graphicsLayer");
        o00000O o00000o = this.$scale$delegate;
        int i = C0314OooOo0o.HISPj7KHQ7;
        C1111Oooo0O0 oooo0O0 = (C1111Oooo0O0) oooOOOO;
        oooo0O0.Ooooooo(((Number) o00000o.getValue()).floatValue());
        oooo0O0.o0OoOo0(((Number) this.$scale$delegate.getValue()).floatValue());
        oooo0O0.Oooo0OO(((Number) this.$alpha$delegate.getValue()).floatValue());
        oooo0O0.o00Ooo(((C1120OoooO0O) this.$transformOriginState.getValue()).eyd3OXAZgV());
    }
}
