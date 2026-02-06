package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BasicTextFieldKt$BasicTextField$7$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $onValueChange;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$7$1(Wja3o2vx62 wja3o2vx62, Function1<? super Wja3o2vx62, Unit> function1) {
        super(1);
        this.$value = wja3o2vx62;
        this.$onValueChange = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "it");
        if (!C8255OooO0o0.OooO0o(this.$value, wja3o2vx62)) {
            this.$onValueChange.invoke(wja3o2vx62);
        }
    }
}
