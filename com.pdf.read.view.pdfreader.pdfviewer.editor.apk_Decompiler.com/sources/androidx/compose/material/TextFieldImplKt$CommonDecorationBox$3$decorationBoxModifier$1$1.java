package androidx.compose.material;

import androidx.compose.ui.semantics.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class TextFieldImplKt$CommonDecorationBox$3$decorationBoxModifier$1$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ String $defaultErrorMessage;
    final /* synthetic */ boolean $isError;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$decorationBoxModifier$1$1(boolean z, String str) {
        super(1);
        this.$isError = z;
        this.$defaultErrorMessage = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        if (this.$isError) {
            String str = this.$defaultErrorMessage;
            KProperty[] kPropertyArr = OooO0OO.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(str, "description");
            ((cWbN6pumKk) oooO0Oo).OooO0Oo(BsUTWEAMAI.R7N8DF4OVS(), str);
        }
    }
}
