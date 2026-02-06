package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000Ooo.C1282OooO0OO;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RadioButtonKt$RadioButton$2$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $dotRadius;
    final /* synthetic */ o00000O $radioColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RadioButtonKt$RadioButton$2$1(o00000O o00000o, o00000O o00000o2) {
        super(1);
        this.$radioColor = o00000o;
        this.$dotRadius = o00000o2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        float Oooo = sJowARcXwM.Oooo(C0320OooOooO.RadioStrokeWidth);
        float f = Oooo / ((float) 2);
        C1286SJowARcXwM.OooO0o0(sJowARcXwM, ((OooOO0O) this.$radioColor.getValue()).OooO0oo(), sJowARcXwM.Oooo(C0320OooOooO.RadioRadius) - f, 0, new C1283OooO0Oo(0, 0, Oooo, 0.0f, 30), 108);
        if (Float.compare(((C1482DxDJysLV5r) this.$dotRadius.getValue()).BsUTWEAMAI(), (float) 0) > 0) {
            C1286SJowARcXwM.OooO0o0(sJowARcXwM, ((OooOO0O) this.$radioColor.getValue()).OooO0oo(), sJowARcXwM.Oooo(((C1482DxDJysLV5r) this.$dotRadius.getValue()).BsUTWEAMAI()) - f, 0, C1282OooO0OO.HISPj7KHQ7, 108);
        }
    }
}
