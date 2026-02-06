package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ClickableTextKt$ClickableText$2$1 extends Lambda implements Function1<OooOO0O, Unit> {
    final /* synthetic */ C3036Oooo0oO $layoutResult;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$2$1(C3036Oooo0oO oooo0oO, Function1<? super OooOO0O, Unit> function1) {
        super(1);
        this.$layoutResult = oooo0oO;
        this.$onTextLayout = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOO0O) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "it");
        this.$layoutResult.setValue(oooOO0O);
        this.$onTextLayout.invoke(oooOO0O);
    }
}
