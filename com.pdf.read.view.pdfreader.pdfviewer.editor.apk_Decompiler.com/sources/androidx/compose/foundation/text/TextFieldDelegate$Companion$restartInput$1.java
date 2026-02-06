package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1368DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldDelegate$Companion$restartInput$1 extends Lambda implements Function1<List<? extends C1368DxDJysLV5r>, Unit> {
    final /* synthetic */ C1367BsUTWEAMAI $editProcessor;
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $onValueChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldDelegate$Companion$restartInput$1(C1367BsUTWEAMAI bsUTWEAMAI, Function1<? super Wja3o2vx62, Unit> function1) {
        super(1);
        this.$editProcessor = bsUTWEAMAI;
        this.$onValueChange = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<? extends C1368DxDJysLV5r>) (List) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends C1368DxDJysLV5r> list) {
        C8255OooO0o0.OooOOO0(list, "it");
        this.$onValueChange.invoke(this.$editProcessor.HISPj7KHQ7(list));
    }
}
