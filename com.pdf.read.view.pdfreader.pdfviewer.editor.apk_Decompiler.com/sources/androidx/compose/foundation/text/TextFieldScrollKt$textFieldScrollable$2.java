package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.OooO0OO;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.cWbN6pumKk;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.unit.LayoutDirection;
import com.ironsource.d9;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldScrollKt$textFieldScrollable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ C0300OooO0o0 $scrollerPosition;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldScrollKt$textFieldScrollable$2(C0300OooO0o0 oooO0o0, boolean z, C0933OooO0OO oooO0OO) {
        super(3);
        this.$scrollerPosition = oooO0o0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(805428266);
        boolean z = this.$scrollerPosition.BsUTWEAMAI() == Orientation.Vertical || !(dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o()) == LayoutDirection.Rtl);
        C0918OooOO0O OooO0O0 = cWbN6pumKk.OooO0O0(new TextFieldScrollKt$textFieldScrollable$2$controller$1(this.$scrollerPosition), dxDJysLV5r);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        Orientation BsUTWEAMAI = this.$scrollerPosition.BsUTWEAMAI();
        boolean z2 = this.$enabled && this.$scrollerPosition.Wja3o2vx62() != 0.0f;
        C0933OooO0OO oooO0OO = this.$interactionSource;
        int i2 = OooO0OO.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(OooO0O0, "state");
        C8255OooO0o0.OooOOO0(BsUTWEAMAI, d9.h.n);
        OooO0O0 DxDJysLV5r = OooO0OO.DxDJysLV5r(oyIbF7L6XB, OooO0O0, BsUTWEAMAI, (OooOOO) null, z2, z, (C0911OooO0OO) null, oooO0OO);
        dxDJysLV5r.OooOo(false);
        return DxDJysLV5r;
    }
}
