package androidx.compose.foundation.text;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldState$onValueChange$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ OooO0o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldState$onValueChange$1(OooO0o oooO0o) {
        super(1);
        this.this$0 = oooO0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "it");
        if (!C8255OooO0o0.OooO0o(wja3o2vx62.R7N8DF4OVS(), this.this$0.OooO0oo().OyIbF7L6XB().BsUTWEAMAI())) {
            this.this$0.OooO(HandleState.None);
        }
        this.this$0.onValueChangeOriginal.invoke(wja3o2vx62);
        ((C0346OooO0Oo) this.this$0.OooO0O0()).OooO0oo();
    }
}
