package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o0000oo0.C1384OooOOOO;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class CoreTextFieldKt$CoreTextField$pointerModifier$1 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    final /* synthetic */ OooO0o $focusRequester;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ OooO0o $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$pointerModifier$1(OooO0o oooO0o, OooO0o oooO0o2, boolean z, SJowARcXwM sJowARcXwM, C1377OooO0oO oooO0oO) {
        super(1);
        this.$state = oooO0o;
        this.$focusRequester = oooO0o2;
        this.$readOnly = z;
        this.$manager = sJowARcXwM;
        this.$offsetMapping = oooO0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m111invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
    public final void m111invokek4lQ0M(long j) {
        C1384OooOOOO BsUTWEAMAI;
        OooO0o oooO0o = this.$state;
        OooO0o oooO0o2 = this.$focusRequester;
        boolean z = !this.$readOnly;
        if (!oooO0o.DxDJysLV5r()) {
            oooO0o2.eyd3OXAZgV();
        } else if (z && (BsUTWEAMAI = oooO0o.BsUTWEAMAI()) != null) {
            BsUTWEAMAI.Wja3o2vx62();
        }
        if (!this.$state.DxDJysLV5r()) {
            return;
        }
        if (this.$state.eyd3OXAZgV() != HandleState.Selection) {
            OooO cWbN6pumKk = this.$state.cWbN6pumKk();
            if (cWbN6pumKk != null) {
                OooO0o oooO0o3 = this.$state;
                C1377OooO0oO oooO0oO = this.$offsetMapping;
                C1367BsUTWEAMAI OooO00o = oooO0o3.OooO00o();
                Function1 OyIbF7L6XB = oooO0o3.OyIbF7L6XB();
                C8255OooO0o0.OooOOO0(OooO00o, "editProcessor");
                C8255OooO0o0.OooOOO0(oooO0oO, "offsetMapping");
                C8255OooO0o0.OooOOO0(OyIbF7L6XB, "onValueChange");
                int R7N8DF4OVS = cWbN6pumKk.R7N8DF4OVS(j, true);
                OyIbF7L6XB.invoke(Wja3o2vx62.Wja3o2vx62(OooO00o.eyd3OXAZgV(), (DxDJysLV5r) null, C8368OooOo0o.OooO0o0(R7N8DF4OVS, R7N8DF4OVS), 5));
                if (oooO0o3.OooO0oo().OyIbF7L6XB().length() > 0) {
                    oooO0o3.OooO(HandleState.Cursor);
                    return;
                }
                return;
            }
            return;
        }
        this.$manager.OooO0Oo(new eyd3OXAZgV(j));
    }
}
