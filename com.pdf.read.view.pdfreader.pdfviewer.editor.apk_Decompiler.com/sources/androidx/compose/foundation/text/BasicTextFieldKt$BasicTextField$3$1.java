package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BasicTextFieldKt$BasicTextField$3$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ C3036Oooo0oO $lastTextValue$delegate;
    final /* synthetic */ Function1<String, Unit> $onValueChange;
    final /* synthetic */ C3036Oooo0oO $textFieldValueState$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$3$1(Function1<? super String, Unit> function1, C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2) {
        super(1);
        this.$onValueChange = function1;
        this.$textFieldValueState$delegate = oooo0oO;
        this.$lastTextValue$delegate = oooo0oO2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "newTextFieldValueState");
        this.$textFieldValueState$delegate.setValue(wja3o2vx62);
        boolean z = !C8255OooO0o0.OooO0o((String) this.$lastTextValue$delegate.getValue(), wja3o2vx62.R7N8DF4OVS());
        this.$lastTextValue$delegate.setValue(wja3o2vx62.R7N8DF4OVS());
        if (z) {
            this.$onValueChange.invoke(wja3o2vx62.R7N8DF4OVS());
        }
    }
}
