package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Ooooooo.C1062DxDJysLV5r;
import oOOO0O0O.o00000O.OooO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o0000oo0.C1382OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class CoreTextFieldKt$CoreTextField$focusModifier$1 extends Lambda implements Function1<OooO, Unit> {
    final /* synthetic */ C1062DxDJysLV5r $bringIntoViewRequester;
    final /* synthetic */ C8365OooOo0 $coroutineScope;
    final /* synthetic */ C1371OooO00o $imeOptions;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ C1382OooOOO $textInputService;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$focusModifier$1(OooO0o oooO0o, C1382OooOOO oooOOO, Wja3o2vx62 wja3o2vx62, C1371OooO00o oooO00o, SJowARcXwM sJowARcXwM, C8365OooOo0 oooOo0, C1062DxDJysLV5r dxDJysLV5r, C1377OooO0oO oooO0oO) {
        super(1);
        this.$state = oooO0o;
        this.$textInputService = oooOOO;
        this.$value = wja3o2vx62;
        this.$imeOptions = oooO00o;
        this.$manager = sJowARcXwM;
        this.$coroutineScope = oooOo0;
        this.$bringIntoViewRequester = dxDJysLV5r;
        this.$offsetMapping = oooO0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooO oooO) {
        oOOO0O0O.o00O0O.OooO cWbN6pumKk;
        C8255OooO0o0.OooOOO0(oooO, "it");
        if (this.$state.DxDJysLV5r() != oooO.isFocused()) {
            this.$state.OooOO0(oooO.isFocused());
            C1382OooOOO oooOOO = this.$textInputService;
            if (oooOOO != null) {
                OooO0o oooO0o = this.$state;
                Wja3o2vx62 wja3o2vx62 = this.$value;
                C1371OooO00o oooO00o = this.$imeOptions;
                if (oooO0o.DxDJysLV5r()) {
                    C1367BsUTWEAMAI OooO00o = oooO0o.OooO00o();
                    Function1 OyIbF7L6XB = oooO0o.OyIbF7L6XB();
                    Function1 SJowARcXwM = oooO0o.SJowARcXwM();
                    C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
                    C8255OooO0o0.OooOOO0(OooO00o, "editProcessor");
                    C8255OooO0o0.OooOOO0(oooO00o, "imeOptions");
                    C8255OooO0o0.OooOOO0(OyIbF7L6XB, "onValueChange");
                    C8255OooO0o0.OooOOO0(SJowARcXwM, "onImeActionPerformed");
                    oooO0o.OooOO0O(oooOOO.Wja3o2vx62(wja3o2vx62, oooO00o, new TextFieldDelegate$Companion$restartInput$1(OooO00o, OyIbF7L6XB), SJowARcXwM));
                } else {
                    Wja3o2vx62.OooO0Oo(oooO0o);
                }
                if (oooO.isFocused() && (cWbN6pumKk = this.$state.cWbN6pumKk()) != null) {
                    HISPj7KHQ7.SJowARcXwM(this.$coroutineScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(this.$bringIntoViewRequester, this.$value, this.$state, cWbN6pumKk, this.$offsetMapping, (C9872eyd3OXAZgV<? super CoreTextFieldKt$CoreTextField$focusModifier$1$1$1>) null), 3);
                }
            }
            if (!oooO.isFocused()) {
                this.$manager.OooO0Oo((eyd3OXAZgV) null);
            }
        }
    }
}
