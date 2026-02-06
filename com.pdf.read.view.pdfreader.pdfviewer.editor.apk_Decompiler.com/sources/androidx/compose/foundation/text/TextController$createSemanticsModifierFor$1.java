package androidx.compose.foundation.text;

import androidx.compose.ui.semantics.BsUTWEAMAI;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class TextController$createSemanticsModifierFor$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ DxDJysLV5r $text;
    final /* synthetic */ OooO0OO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextController$createSemanticsModifierFor$1(DxDJysLV5r dxDJysLV5r, OooO0OO oooO0OO) {
        super(1);
        this.$text = dxDJysLV5r;
        this.this$0 = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        DxDJysLV5r dxDJysLV5r = this.$text;
        KProperty[] kPropertyArr = OooO0OO.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "value");
        ((cWbN6pumKk) oooO0Oo).OooO0Oo(BsUTWEAMAI.OooOOOO(), C8368OooOo0o.Oooo0o0(dxDJysLV5r));
        final OooO0OO oooO0OO = this.this$0;
        OooO0OO.BsUTWEAMAI(oooO0Oo, new Function1<List<OooOO0O>, Boolean>() {
            public final Boolean invoke(List<OooOO0O> list) {
                boolean z;
                C8255OooO0o0.OooOOO0(list, "it");
                if (oooO0OO.SJowARcXwM().eyd3OXAZgV() != null) {
                    OooOO0O eyd3OXAZgV = oooO0OO.SJowARcXwM().eyd3OXAZgV();
                    C8255OooO0o0.OooOO0(eyd3OXAZgV);
                    list.add(eyd3OXAZgV);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
