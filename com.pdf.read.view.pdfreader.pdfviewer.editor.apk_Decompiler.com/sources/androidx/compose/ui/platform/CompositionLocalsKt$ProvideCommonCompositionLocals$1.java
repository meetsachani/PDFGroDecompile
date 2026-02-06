package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000Oo0.C1264Oooooo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CompositionLocalsKt$ProvideCommonCompositionLocals$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C1208OooOo0O $owner;
    final /* synthetic */ C1264Oooooo0 $uriHandler;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CompositionLocalsKt$ProvideCommonCompositionLocals$1(C1208OooOo0O oooOo0O, C1264Oooooo0 oooooo0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$owner = oooOo0O;
        this.$uriHandler = oooooo0;
        this.$content = function2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0.HISPj7KHQ7(this.$owner, this.$uriHandler, this.$content, cwbn6pumkk, this.$$changed | 1);
    }
}
