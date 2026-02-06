package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldDefaults$indicatorLine$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ float $focusedIndicatorLineThickness;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ float $unfocusedIndicatorLineThickness;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$indicatorLine$2(boolean z, boolean z2, C0932OooO0O0 oooO0O0, C2610o00O0O o00o0o, float f, float f2) {
        super(3);
        this.$enabled = z;
        this.$isError = z2;
        this.$interactionSource = oooO0O0;
        this.$colors = o00o0o;
        this.$focusedIndicatorLineThickness = f;
        this.$unfocusedIndicatorLineThickness = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1398930845);
        C3036Oooo0oO OyIbF7L6XB = C6887OooO0oo.OyIbF7L6XB(this.$enabled, this.$isError, this.$interactionSource, this.$colors, this.$focusedIndicatorLineThickness, this.$unfocusedIndicatorLineThickness, dxDJysLV5r, 0);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        C0886BsUTWEAMAI bsUTWEAMAI = (C0886BsUTWEAMAI) OyIbF7L6XB.getValue();
        int i2 = C0337OoooOOo.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "indicatorBorder");
        OooO0O0 eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB, new TextFieldKt$drawIndicatorLine$1(bsUTWEAMAI.Wja3o2vx62(), bsUTWEAMAI));
        dxDJysLV5r.OooOo(false);
        return eyd3OXAZgV;
    }
}
