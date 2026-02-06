package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo00O.BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1382OooOOO;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CoreTextFieldKt$CoreTextField$4 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C1371OooO00o $imeOptions;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ C1382OooOOO $textInputService;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$4(C1382OooOOO oooOOO, OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, C1371OooO00o oooO00o) {
        super(1);
        this.$textInputService = oooOOO;
        this.$state = oooO0o;
        this.$value = wja3o2vx62;
        this.$imeOptions = oooO00o;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        if (this.$textInputService != null && this.$state.DxDJysLV5r()) {
            OooO0o oooO0o = this.$state;
            C1382OooOOO oooOOO = this.$textInputService;
            Wja3o2vx62 wja3o2vx62 = this.$value;
            C1367BsUTWEAMAI OooO00o = oooO0o.OooO00o();
            C1371OooO00o oooO00o = this.$imeOptions;
            Function1 OyIbF7L6XB = this.$state.OyIbF7L6XB();
            Function1 SJowARcXwM = this.$state.SJowARcXwM();
            C8255OooO0o0.OooOOO0(oooOOO, "textInputService");
            C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
            C8255OooO0o0.OooOOO0(OooO00o, "editProcessor");
            C8255OooO0o0.OooOOO0(oooO00o, "imeOptions");
            C8255OooO0o0.OooOOO0(OyIbF7L6XB, "onValueChange");
            C8255OooO0o0.OooOOO0(SJowARcXwM, "onImeActionPerformed");
            oooO0o.OooOO0O(oooOOO.Wja3o2vx62(wja3o2vx62, oooO00o, new TextFieldDelegate$Companion$restartInput$1(OooO00o, OyIbF7L6XB), SJowARcXwM));
        }
        return new BsUTWEAMAI(1);
    }
}
